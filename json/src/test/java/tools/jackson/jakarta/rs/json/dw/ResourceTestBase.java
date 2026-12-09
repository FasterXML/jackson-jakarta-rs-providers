package tools.jackson.jakarta.rs.json.dw;

import java.util.HashSet;
import java.util.Set;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.Servlet;
import jakarta.ws.rs.core.Application;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.server.handler.ContextHandlerCollection;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.json.JsonMapper;

import tools.jackson.jakarta.rs.json.JacksonJsonProvider;
import tools.jackson.jakarta.rs.json.JakartaRSTestBase;

/**
 * Intermediate base for tests that run actual full JAX-RS resource.
 */
public abstract class ResourceTestBase extends JakartaRSTestBase
{
    protected static abstract class JsonApplication extends Application
    {
        protected final Object _jsonProvider;
        protected final Object _resource;

        protected JsonApplication(Object jsonProvider, Object resource) {
            _jsonProvider = jsonProvider;
            _resource = resource;
        }
        
        @Override
        public Set<Object> getSingletons() {
            HashSet<Object> singletons = new HashSet<Object>();
            singletons.add(_jsonProvider);
            singletons.add(_resource);
            return singletons;
        }
    }

    protected static abstract class JsonApplicationWithJackson extends JsonApplication
    {
        public JsonApplicationWithJackson(Object resource) {
            super(new JacksonJsonProvider(createMapper()), resource);
        }

        static JsonMapper createMapper() {
            // 17-Jan-2024, tatu: Need to configure slightly to change Jackson 3.0
            //   defaults wrt:
            //
            //   - View handling (not to fail on properties missing from view)

            return JsonMapper.builder()
                    .disable(DeserializationFeature.FAIL_ON_UNEXPECTED_VIEW_PROPERTIES)
                    .build();
        }
    }

    /*
    /**********************************************************
    /* Abstract and overridable config methods
    /**********************************************************
     */

    protected abstract Class<? extends Servlet> servletContainerClass();

    /*
    /**********************************************************
    /* Starting actual JAX-RS container
    /**********************************************************
     */
    
    protected Server startServer(Class<? extends Application> appClass) {
        return startServer(appClass, null);
    }

    protected Server startServer(Class<? extends Application> appClass,
            Class<? extends Filter> filterClass)
    {
        // Bind to an ephemeral port (instead of fixed one) so that test classes
        // and modules may run concurrently without "Address already in use"
        Server server = new Server(0);
        final ContextHandlerCollection contexts = new ContextHandlerCollection();
        server.setHandler(contexts);
        ServletHolder servlets = new ServletHolder(servletContainerClass());
        servlets.setInitParameter("jakarta.ws.rs.Application", appClass.getName());
        final ServletContextHandler mainHandler = new ServletContextHandler(contexts, "/", true, false);
        mainHandler.addServlet(servlets, "/*");

        if (filterClass != null) {
            mainHandler.addFilter(filterClass, "/*", java.util.EnumSet.allOf(DispatcherType.class));
        }
        
        server.setHandler(mainHandler);
        try {
            server.start();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return server;
    }

    /**
     * Returns base URL ({@code http://localhost:PORT}) of given started server,
     * port being the ephemeral port the server bound to.
     */
    protected static String baseUrl(Server server) {
        return "http://localhost:" + ((ServerConnector) server.getConnectors()[0]).getLocalPort();
    }
}
