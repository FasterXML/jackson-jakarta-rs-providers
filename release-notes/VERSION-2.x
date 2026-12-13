Project: jackson-jakarta-rs-providers
Sub-modules:
  jackson-jakarta-rs-cbor-provider
  jackson-jakarta-rs-json-provider
  jackson-jakarta-rs-smile-provider
  jackson-jakarta-rs-xml-provider
  jackson-jakarta-rs-yaml-provider

------------------------------------------------------------------------
=== Releases ===
------------------------------------------------------------------------

2.23.1 (12-Dec-2026)
2.23.0 (07-Nov-2026)

No changes since 2.22

2.22.4 (17-Oct-2026)

#74: Widen jakarta.ws.rs OSGi import range for Jakarta EE 11 / Jakarta REST 4.x

2.22.3 (21-Sep-2026)
2.22.2 (16-Aug-2026)
2.22.1 (07-Jul-2026)
2.22.0 (31-May-2026)

No changes since 2.21

2.21.10 (12-Dec-2026)
2.21.9 (24-Nov-2026)

No changes since 2.21.8

2.21.8 (17-Oct-2026)

#74: Widen jakarta.ws.rs OSGi import range for Jakarta EE 11 / Jakarta REST 4.x

2.21.7 (21-Sep-2026)
2.21.6 (14-Aug-2026)
2.21.5 (06-Jul-2026)
2.21.4 (28-May-2026)
2.21.3 (28-Apr-2026)
2.21.2 (20-Mar-2026)
2.21.1 (22-Feb-2026)
2.21.0 (18-Jan-2026)

No changes since 2.20

2.20.2 (19-Jan-2026)
2.20.1 (30-Oct-2025)

No changes since 2.20.0

2.20.0 (28-Aug-2025)

- Generate SBOMs [JSTEP-14]

2.19.4 (29-Oct-2025)
2.19.3 (29-Oct-2025)

No changes since 2.19.2

2.19.2 (18-Jul-2025)

#41: `UTF8JsonGenerator` copies the static singleton of DEFAULT_PRETTY_PRINTER,
   then uses it during the JSON serialization.
 (reported by Amir A)

2.19.1 (13-Jun-2025)

- Add explicit version for Woodstox, stax2-api (no longer managed via jackson-bom)

2.19.0 (24-Apr-2025)

#36: Narrow types to format specific (e.g. CBORMapper) when resolving
  via JAX-RS Providers
 (suggested by Kevin W)
#41: Configure `PrettyPrinter` not correctly propagated to underlying
  `JsonGenerator`
#45: Unify testing structure/tools [JSTEP-10]
* Woodstox dependency now 7.1.0

2.18.13 (12-Dec-2026)
2.18.12 (17-Oct-2026)
2.18.11 (20-Sep-2026)
2.18.10 (15-Aug-2026)
2.18.9 (07-Jul-2026)
2.18.8 (28-May-2026)
2.18.7 (24-Apr-2026)
2.18.6 (22-Feb-2026)
2.18.5 (27-Oct-2025)
2.18.4 (06-May-2025)
2.18.3 (28-Feb-2025)
2.18.2 (27-Nov-2024)
2.18.1 (28-Oct-2024)

No changes since 2.18.0

2.18.0 (26-Sep-2024)

#30: `JacksonJaxbJsonProvider` has @Produces(MediaType.WILDCARD) but
  hasMatchingMediaType(MediaType.WILDCARD) return false
* Woodstox dependency now 7.0.0

2.17.3 (01-Nov-2024)

No changes since 2.17.2

2.17.2 (05-Jul-2024)

* Woodstox dependency now 6.7.0

2.17.1 (04-May-2024)

#26: Replace synchronized blocks with `ReentrantLock`s
 (contributed by @pjfanning)
#28: Mark variables as volatile for safe concurrent access
 (contributed by @pjfanning)

2.17.0 (12-Mar-2024)

* Upgrade Woodstox to 6.6.1

2.16.2 (09-Mar-2024)

No changes since 2.16.1

2.16.1 (24-Dec-2023)

#23: Deprecate local `LRUMap`, use `jackson-databind` provided one instead

2.16.0 (15-Nov-2023)

No changes since 2.15

2.15.4 (15-Feb-2024)
2.15.3 (12-Oct-2023)
2.15.2 (30-May-2023)
2.15.1 (16-May-2023)

No changes since 2.15.0

2.15.0 (23-Apr-2023)

#16: Add `JakartaRsFeature.READ_FULL_STREAM` to consume all content, on by default
 (contributed by Steven S)
* Upgrade Woodstox to 6.5.1

2.14.3 (05-May-2023)

No changes since 2.14.2

2.14.2 (28-Jan-2023)

#12: Remove unnecessary synchronization from endpoint reader/writer caches
 (contributed by @pjfanning)
* Upgrade Woodstox to 6.5.0 for a fix to OSGi metadata

2.14.1 (21-Nov-2022)

No changes since 2.14.0

2.14.0 (05-Nov-2022)

* (xml) Woodstox dependency -> 6.4.0

2.13.4 (03-Sep-2022)

* (xml) Woodstox dependency -> 6.3.1

2.13.3 (14-May-2022)
2.13.2 (06-Mar-2022)
2.13.1 (19-Dec-2021)

No changes since 2.13.1

2.13.0 (30-Sep-2021)

* First publicly released version!
