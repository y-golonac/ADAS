# eRMS Web Services

JAX-WS implementation of eRMS (Elektronický Registrátor孟 Spisové Služby) web services according to VMV č. 85 specification.

## Project Structure

```
erms-web-services/
├── pom.xml                          # Maven build configuration
├── README.md                        # This file
├── spec-doc/                        # Original specification documents
└── src/
    ├── main/
    │   ├── java/
    │   │   └── cz/mvcr/nsesss/erms/
    │   │       ├── ErmsServiceImpl.java      # Synchronous service implementation
    │   │       ├── ErmsAsyncServiceImpl.java # Asynchronous service implementation
    │   │       ├── PortSyn.java              # Synchronous port interface
    │   │       └── PortAsyn.java             # Asynchronous port interface
    │   ├── resources/
    │   │   └── wsdl/
    │   │       ├── ermsAPI.wsdl              # Main WSDL definition
    │   │       ├── ermsIFSyn.xsd             # Synchronous interface schema
    │   │       ├── ermsIFAsyn.xsd            # Asynchronous interface schema
    │   │       ├── ermsTypes.xsd             # Common types schema
    │   │       ├── ermsAsynU.xsd             # Async utility types schema
    │   │       └── dmBaseTypes.xsd           # ISDS base types schema
    │   └── webapp/
    │       └── WEB-INF/
    │           └── web.xml                   # Web application descriptor
    └── test/
        ├── java/
        └── resources/
```

## Web Services

### Synchronous Service (ServiceSyn)

Endpoint: `/ermsAPI`

Operations:
- `DokumentZalozeni` - Register a new document
- `SpisZalozeni` - Create a new file
- `Udalosti` - Get events
- `DokumentPostoupeniZadost` - Request document forwarding
- `ProfilDokumentuZadost` - Get document profile
- `ProfilSpisuZadost` - Get file profile
- `SouborZadost` - Get file attachment
- `CiselnikZadost` - Get dictionary
- `DavkaZadost` - Get batch information
- `DavkySeznam` - Get list of batches
- `FunkcniMista` - Get functional places
- `PrideleneSeznam` - Get assigned items list
- `SpisPostoupeniZadost` - Request file forwarding
- `ProfilTypovehoSpisuZadost` - Get template file profile
- `ProfilOsobyZadost` - Get person profile
- `OsobaZalozeni` - Create person
- `OsobaUprava` - Update person
- `OsobySeznam` - Get persons list
- `CiselnikySeznam` - Get dictionaries list
- `DokumentVraceniZadost` - Request document return
- `SpisVraceniZadost` - Request file return
- `TypovySpisZalozeni` - Create template file
- `UzivateleSeznam` - Get users list

### Asynchronous Service (ServiceAsyn)

Endpoint: `/ermsAPIAsync`

Operations:
- `ermsAsyn` - Main asynchronous batch operation
- `WsTest` - Test operation

## Building the Project

```bash
mvn clean install
```

This will:
1. Generate Java classes from WSDL/XSD files
2. Compile the source code
3. Package as WAR file

## Deploying

Deploy the generated WAR file (`target/erms-web-services-1.0.0-SNAPSHOT.war`) to a JAX-WS compatible application server such as:
- Apache TomEE
- WildFly/JBoss
- GlassFish
- WebLogic

## Configuration

The service endpoints can be configured in:
1. `web.xml` - URL mappings
2. Application server configuration - actual host and port

Default endpoint URLs after deployment:
- Synchronous: `http://server:port/context/ermsAPI`
- Asynchronous: `http://server:port/context/ermsAPIAsync`

## Namespace

Target namespace: `http://www.mvcr.cz/nsesss/2024/api`

## References

- VMV č. 85 - National standard for electronic records management systems
- JAX-WS Specification: https://jakarta.ee/specifications/xml-web-services/
- Specification documents in `spec-doc/` directory
