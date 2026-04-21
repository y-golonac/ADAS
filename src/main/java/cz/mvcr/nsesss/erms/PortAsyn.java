package cz.mvcr.nsesss.erms;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

/**
 * Asynchronous port interface for eRMS web services.
 * Defines all asynchronous operations according to VMV č. 85 specification.
 */
@WebService(
    name = "PortAsyn",
    targetNamespace = "http://www.mvcr.cz/nsesss/2024/api"
)
public interface PortAsyn {

    /**
     * Main asynchronous operation for batch processing.
     * @param request Asynchronous request containing batch data
     * @return Asynchronous response with operation status
     */
    @WebMethod(operationName = "ermsAsyn")
    ErmsAsynResponse ermsAsyn(
        @WebParam(name = "ermsAsynRequest") ErmsAsynRequest request);

    /**
     * Test method for verifying service availability.
     * @param request Test request
     * @return Test response
     */
    @WebMethod(operationName = "WsTest")
    WsTestResponse wsTest(
        @WebParam(name = "WsTestRequest") WsTestRequest request);
}
