package tools.jackson.jakarta.rs.yaml.dw;

import java.util.HashSet;
import java.util.Set;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.Servlet;
import jakarta.ws.rs.core.Application;
import tools.jackson.jakarta.rs.yaml.JacksonYAMLProvider;
import tools.jackson.jakarta.rs.yaml.JakartaRSTestBase;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;
import org.eclipse.jetty.server.handler.ContextHandlerCollection;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;

/**
 * Intermediate base for tests that run actual full JAX-RS resource.
 */
public abstract class ResourceTestBase extends JakartaRSTestBase
{
    protected static abstract class YAMLApplication extends Application
    {
        protected final Object[] _providers;
        protected final Object _resource;

        protected YAMLApplication(Object resource, Object... providers) {
            _providers = providers;
            _resource = resource;
        }
        
        @Override
        public Set<Object> getSingletons() {
            HashSet<Object> singletons = new HashSet<Object>();
            for(Object provider : _providers) {
                singletons.add(provider);
            }
            singletons.add(_resource);
            return singletons;
        }
    }

    protected static abstract class YAMLApplicationWithJackson extends YAMLApplication
    {
        public YAMLApplicationWithJackson(Object resource) {
            super(resource, new JacksonYAMLProvider());
        }
    }

    /*
    /**********************************************************************
    /* Abstract and overridable config methods
    /**********************************************************************
     */

    protected abstract Class<? extends Servlet> servletContainerClass();

    /*
    /**********************************************************************
    /* Starting actual JAX-RS container
    /**********************************************************************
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
