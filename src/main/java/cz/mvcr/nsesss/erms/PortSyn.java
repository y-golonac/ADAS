package cz.mvcr.nsesss.erms;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

/**
 * Synchronous port interface for eRMS web services.
 * Defines all synchronous operations according to VMV č. 85 specification.
 */
@WebService(
    name = "PortSyn",
    targetNamespace = "http://www.mvcr.cz/nsesss/2024/api"
)
public interface PortSyn {

    /**
     * Register a new document created in ISSD.
     * @param request Document registration request
     * @return Document registration response with assigned evidence number
     */
    @WebMethod(operationName = "DokumentZalozeni")
    DokumentZalozeniResponse dokumentZalozeni(
        @WebParam(name = "DokumentZalozeniRequest") DokumentZalozeniRequest request);

    /**
     * Create a new file (spis).
     * @param request File creation request
     * @return File creation response
     */
    @WebMethod(operationName = "SpisZalozeni")
    SpisZalozeniResponse spisZalozeni(
        @WebParam(name = "SpisZalozeniRequest") SpisZalozeniRequest request);

    /**
     * Get events from the system.
     * @param request Events request
     * @return Events response
     */
    @WebMethod(operationName = "Udalosti")
    UdalostiResponse udalosti(
        @WebParam(name = "UdalostiRequest") UdalostiRequest request);

    /**
     * Request document forwarding.
     * @param request Document forwarding request
     * @return Document forwarding response
     */
    @WebMethod(operationName = "DokumentPostoupeniZadost")
    DokumentPostoupeniZadostResponse dokumentPostoupeniZadost(
        @WebParam(name = "DokumentPostoupeniZadostRequest") DokumentPostoupeniZadostRequest request);

    /**
     * Get document profile.
     * @param request Document profile request
     * @return Document profile response
     */
    @WebMethod(operationName = "ProfilDokumentuZadost")
    ProfilDokumentuZadostResponse profilDokumentuZadost(
        @WebParam(name = "ProfilDokumentuZadostRequest") ProfilDokumentuZadostRequest request);

    /**
     * Get file profile.
     * @param request File profile request
     * @return File profile response
     */
    @WebMethod(operationName = "ProfilSpisuZadost")
    ProfilSpisuZadostResponse profilSpisuZadost(
        @WebParam(name = "ProfilSpisuZadostRequest") ProfilSpisuZadostRequest request);

    /**
     * Get file attachment.
     * @param request Attachment request
     * @return Attachment response
     */
    @WebMethod(operationName = "SouborZadost")
    SouborZadostResponse souborZadost(
        @WebParam(name = "SouborZadostRequest") SouborZadostRequest request);

    /**
     * Get dictionary/code list.
     * @param request Dictionary request
     * @return Dictionary response
     */
    @WebMethod(operationName = "CiselnikZadost")
    CiselnikZadostResponse ciselnikZadost(
        @WebParam(name = "CiselnikZadostRequest") CiselnikZadostRequest request);

    /**
     * Get batch information.
     * @param request Batch request
     * @return Batch response
     */
    @WebMethod(operationName = "DavkaZadost")
    DavkaZadostResponse davkaZadost(
        @WebParam(name = "DavkaZadostRequest") DavkaZadostRequest request);

    /**
     * Get list of batches.
     * @param request Batch list request
     * @return Batch list response
     */
    @WebMethod(operationName = "DavkySeznam")
    DavkySeznamResponse davkySeznam(
        @WebParam(name = "DavkySeznamRequest") DavkySeznamRequest request);

    /**
     * Get functional places.
     * @param request Functional places request
     * @return Functional places response
     */
    @WebMethod(operationName = "FunkcniMista")
    FunkcniMistaResponse funkcniMista(
        @WebParam(name = "FunkcniMistaRequest") FunkcniMistaRequest request);

    /**
     * Get list of assigned items.
     * @param request Assigned list request
     * @return Assigned list response
     */
    @WebMethod(operationName = "PrideleneSeznam")
    PrideleneSeznamResponse prideleneSeznam(
        @WebParam(name = "PrideleneSeznamRequest") PrideleneSeznamRequest request);

    /**
     * Request file forwarding.
     * @param request File forwarding request
     * @return File forwarding response
     */
    @WebMethod(operationName = "SpisPostoupeniZadost")
    SpisPostoupeniZadostResponse spisPostoupeniZadost(
        @WebParam(name = "SpisPostoupeniZadostRequest") SpisPostoupeniZadostRequest request);

    /**
     * Get template file profile.
     * @param request Template file profile request
     * @return Template file profile response
     */
    @WebMethod(operationName = "ProfilTypovehoSpisuZadost")
    ProfilTypovehoSpisuZadostResponse profilTypovehoSpisuZadost(
        @WebParam(name = "ProfilTypovehoSpisuZadostRequest") ProfilTypovehoSpisuZadostRequest request);

    /**
     * Get person profile.
     * @param request Person profile request
     * @return Person profile response
     */
    @WebMethod(operationName = "ProfilOsobyZadost")
    ProfilOsobyZadostResponse profilOsobyZadost(
        @WebParam(name = "ProfilOsobyZadostRequest") ProfilOsobyZadostRequest request);

    /**
     * Create a new person.
     * @param request Person creation request
     * @return Person creation response
     */
    @WebMethod(operationName = "OsobaZalozeni")
    OsobaZalozeniResponse osobaZalozeni(
        @WebParam(name = "OsobaZalozeniRequest") OsobaZalozeniRequest request);

    /**
     * Update person data.
     * @param request Person update request
     * @return Person update response
     */
    @WebMethod(operationName = "OsobaUprava")
    OsobaUpravaResponse osobaUprava(
        @WebParam(name = "OsobaUpravaRequest") OsobaUpravaRequest request);

    /**
     * Get list of persons.
     * @param request Persons list request
     * @return Persons list response
     */
    @WebMethod(operationName = "OsobySeznam")
    OsobySeznamResponse osobySeznam(
        @WebParam(name = "OsobySeznamRequest") OsobySeznamRequest request);

    /**
     * Get list of dictionaries.
     * @param request Dictionaries list request
     * @return Dictionaries list response
     */
    @WebMethod(operationName = "CiselnikySeznam")
    CiselnikySeznamResponse ciselnikySeznam(
        @WebParam(name = "CiselnikySeznamRequest") CiselnikySeznamRequest request);

    /**
     * Request document return.
     * @param request Document return request
     * @return Document return response
     */
    @WebMethod(operationName = "DokumentVraceniZadost")
    DokumentVraceniZadostResponse dokumentVraceniZadost(
        @WebParam(name = "DokumentVraceniZadostRequest") DokumentVraceniZadostRequest request);

    /**
     * Request file return.
     * @param request File return request
     * @return File return response
     */
    @WebMethod(operationName = "SpisVraceniZadost")
    SpisVraceniZadostResponse spisVraceniZadost(
        @WebParam(name = "SpisVraceniZadostRequest") SpisVraceniZadostRequest request);

    /**
     * Create a new template file.
     * @param request Template file creation request
     * @return Template file creation response
     */
    @WebMethod(operationName = "TypovySpisZalozeni")
    TypovySpisZalozeniResponse typovySpisZalozeni(
        @WebParam(name = "TypovySpisZalozeniRequest") TypovySpisZalozeniRequest request);

    /**
     * Get list of users.
     * @param request Users list request
     * @return Users list response
     */
    @WebMethod(operationName = "UzivateleSeznam")
    UzivateleSeznamResponse uzivateleSeznam(
        @WebParam(name = "UzivateleSeznamRequest") UzivateleSeznamRequest request);
}
