package cz.mvcr.nsesss.erms;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/**
 * Implementation of eRMS web services according to VMV č. 85 specification.
 * This class serves as the main entry point for synchronous operations.
 */
@WebService(
    serviceName = "ServiceSyn",
    portName = "Syn",
    targetNamespace = "http://www.mvcr.cz/nsesss/2024/api",
    endpointInterface = "cz.mvcr.nsesss.erms.PortSyn"
)
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.WRAPPED)
public class ErmsServiceImpl {

    /**
     * Test method for verifying service availability.
     * @return confirmation message
     */
    @WebMethod
    public String test() {
        return "eRMS Web Service is running";
    }
}
