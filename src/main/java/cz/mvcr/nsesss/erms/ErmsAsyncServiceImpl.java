package cz.mvcr.nsesss.erms;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

/**
 * Implementation of eRMS asynchronous web services according to VMV č. 85 specification.
 * This class serves as the main entry point for asynchronous operations.
 */
@WebService(
    serviceName = "ServiceAsyn",
    portName = "Asyn",
    targetNamespace = "http://www.mvcr.cz/nsesss/2024/api",
    endpointInterface = "cz.mvcr.nsesss.erms.PortAsyn"
)
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.WRAPPED)
public class ErmsAsyncServiceImpl {

    /**
     * Test method for verifying service availability.
     * @param request test request
     * @return confirmation message
     */
    @WebMethod(operationName = "WsTest")
    public WsTestResponse wsTest(WsTestRequest request) {
        WsTestResponse response = new WsTestResponse();
        response.setMessage("eRMS Async Web Service is running");
        return response;
    }
}
