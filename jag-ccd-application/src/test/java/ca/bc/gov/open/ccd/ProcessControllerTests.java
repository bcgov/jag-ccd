package ca.bc.gov.open.ccd;

import static org.mockito.Mockito.when;

import ca.bc.gov.open.ccd.common.process.results.*;
import ca.bc.gov.open.ccd.controllers.CourtController;
import ca.bc.gov.open.ccd.controllers.ProcessController;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.Collections;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.client.RestTemplate;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ProcessControllerTests {

    private static final String VALUE = "A";
    @Mock private ObjectMapper objectMapper;
    @Mock private RestTemplate restTemplate;
    @Mock private ProcessController processController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        processController = Mockito.spy(new ProcessController(restTemplate, objectMapper));
    }

    @Test
    public void processVariationTest() throws JsonProcessingException {

        var req = new ProcessVariation();
        var var = new VariationType();
        var.setCourtAgencyIdentifierCode(VALUE);
        var.setCourtRoomCode(VALUE);
        var.setCourtProceedingDate(Instant.now());
        var.setCreationTime(Instant.now());
        var.setEnterUserId(VALUE);
        var.setEventTime(Instant.now());
        var.setEventTypeCode(VALUE);
        var.setEventLogText(VALUE);
        var.setSourceEventSeqNo(VALUE);
        var.setSourcePackageId(VALUE);

        var vdt = new VariationDetailType();
        vdt.setVariationType(VALUE);
        vdt.setDocmId(VALUE);
        vdt.setDocmTypeDsc(VALUE);
        vdt.setVariationDetailText(VALUE);
        var af = new ApplyToFileVariationType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);

        vdt.getApplyToFile().add(af);
        var.getVariationDetail().add(vdt);

        var out = new ProcessVariationResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessVariationResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessVariationResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processVariation(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processSpeakerTest() throws JsonProcessingException {
        var req = new ProcessSpeaker();
        var sp = new Speaker();

        sp.setTerminateExistingYN(VALUE);
        var app = new ApplyToFileSpeakerType();
        app.setAppearanceId(VALUE);
        app.setFileNumber(VALUE);
        app.setFileCourtDivisionCd(VALUE);

        sp.getApplyToFile().add(app);

        var sd = new SpeakerDetailsType();
        sd.setSpeakerId(VALUE);
        sd.setSpeakerTypeCd(VALUE);
        sd.setSpeakerSeqNo(VALUE);
        sd.setSpeakerName(VALUE);
        sd.setVoirDireSeqNo(VALUE);
        sd.setSpeakerStatusDsc(VALUE);
        sd.setAttendanceMethodCd(VALUE);
        var se = new SpeakerEventsType();
        se.setSpeakerEventDate(Instant.now());
        se.setSpeakerEventTime(VALUE);
        se.setSpeakerEventText(VALUE);

        sd.getSpeakerEvent().add(se);

        req.setSpeaker(sp);

        var out = new ProcessSpeakerResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessSpeakerResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessSpeakerResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processSpeaker(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processCivilResultsTest() throws JsonProcessingException {
        var req = new ProcessCivilResults();
        var cr = new CivilResultType();
        cr.setCourtAgencyIdentifierCode(VALUE);
        cr.setCourtRoomCode(VALUE);
        cr.setCourtProceedingDate(Instant.now());
        cr.setCreationTime(VALUE);
        cr.setEnterUserId(VALUE);
        cr.setEventTime(VALUE);
        cr.setEventTypeCode(VALUE);
        cr.setEventLogText(VALUE);
        cr.setSourceEventSeqNo(VALUE);
        cr.setSourcePackageId(VALUE);

        var cd = new CivilResultDetailType();
        cd.setAppearanceId(VALUE);
        cd.setDocumentId(VALUE);
        cd.setDocumentResultCd(VALUE);
        cd.setWarrantTypeCd(VALUE);
        cd.setWithNoticeImmediateCd(VALUE);
        cd.setWarrantPartyId(VALUE);
        cd.setWarrantPartyName(VALUE);
        cd.setWarrantReasonForArrestCd(VALUE);
        cd.setWarrantReasonForArrestText(VALUE);
        IssueType is = new IssueType();
        is.setConcludedYN(VALUE);
        is.setIssueNumber(VALUE);
        is.setIssueResultCd(VALUE);

        var ni = new NextAppearanceType();
        ni.setAppearanceDate(Instant.now());
        ni.setAppearanceId(VALUE);
        ni.setAppearanceReason(VALUE);
        ni.setCourtAgencyIdentifier(VALUE);
        ni.setCourtRoom(VALUE);
        ni.setAppearanceTime(VALUE);

        var af = new ApplyToFileCivilResultType();
        af.setAppearanceId(VALUE);
        af.setDocumentId(VALUE);
        af.setFileNumber(VALUE);
        af.setFileSeqNo(VALUE);

        ni.getApplyToFile().add(af);

        PartyType pt = new PartyType();
        pt.setPartyId(VALUE);
        pt.setIntepreterLanguageCd(VALUE);
        pt.setAttendanceMethodCd(VALUE);
        pt.setPhoneNumber(VALUE);
        pt.setInstruction(VALUE);

        ni.getParty().add(pt);

        var nd = new NewDocumentFiledType();
        nd.setAppearanceId(VALUE);
        nd.setFilingPartyId(VALUE);
        nd.setFilingPartyName(VALUE);
        nd.setFilingPartyRole(VALUE);
        nd.setDocumentDescription(VALUE);
        nd.setDocumentResultCd(VALUE);
        nd.setDocumentTypeCd(VALUE);
        nd.setAccessLevelCd(VALUE);

        var or = new OralApplicationType();
        or.setAppearanceId(VALUE);
        or.setIssueDescription(VALUE);
        or.setIssueResultCd(VALUE);
        or.setRaisedByPartyId(VALUE);
        or.setRaisedByPartyRole(VALUE);
        or.setRaisedByPartyName(VALUE);
        or.setIssueTypeCd(VALUE);

        var jc = new JudgeCommentType();
        jc.setAppearanceId(VALUE);
        jc.setJudgeCommentText(VALUE);

        var hr = new HearingRestrictionType();
        hr.setHearingRestrictionType(VALUE);
        hr.setJudgePartId(VALUE);

        var at = new ApplyToFileCivilResultType();
        at.setAppearanceId(VALUE);
        at.setFileSeqNo(VALUE);
        at.setDocumentId(VALUE);
        at.setFileNumber(VALUE);

        hr.getApplyToFile().add(at);

        cr.getJudgeComment().add(jc);

        cr.getOralApplication().add(or);

        cr.getNewDocumentFiled().add(nd);

        cr.getNextAppearance().add(ni);
        cd.getIssues().add(is);
        cr.getCivilResultDetail().add(cd);

        req.setCivilResult(cr);

        var out = new ProcessCivilResultsResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessCivilResultsResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessCivilResultsResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processCivilResults(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processAppearanceMethodTest() throws JsonProcessingException {
        var req = new ProcessAppearanceMethod();
        var one = new AppearanceMethod();

        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var at = new AppearanceMethodDetailType();
        at.setJuryTrialYN(VALUE);
        var af = new ApplyToFileAppearanceMethodType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        at.getApplyToFileAppearanceMethod().add(af);
        var pa = new PartyAppearanceMethodType();
        pa.setPartyName(VALUE);
        pa.setPartyRole(VALUE);
        pa.setPartyId(VALUE);
        pa.setPartyAppearanceMethod(VALUE);
        pa.setActionCd(VALUE);
        pa.setAttendingPartyType(VALUE);
        pa.setRemoteAttendanceYN(VALUE);
        pa.setRemoteAttendanceYN(VALUE);
        pa.setRemoteAgencyIdentifierId(VALUE);
        pa.setRemoteCourtRoomAgencyIdentifierId(VALUE);
        pa.setRemoteCourtRoomCd(VALUE);
        at.getPartyAppearanceMethod().add(pa);
        one.getAppearanceMethodDetail().add(at);

        req.setAppearanceMethod(one);

        var out = new ProcessAppearanceMethodResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessAppearanceMethodResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessAppearanceMethodResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processAppearanceMethod(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processPleaTest() throws JsonProcessingException {
        var req = new ProcessPlea();
        var one = new Plea();

        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var pd = new PleaDetails();
        pd.setActionCd(VALUE);
        pd.setPleaCd(VALUE);
        pd.setSectionOtherStatuteId(VALUE);
        pd.setSectionOther(VALUE);
        pd.setJudgeStrikePleaYN(VALUE);
        var ap = new ApplyToFilePleaType();
        ap.setAppearanceId(VALUE);
        ap.setCountId(VALUE);
        ap.setFileNumber(VALUE);
        ap.setCountNumber(VALUE);

        pd.getApplyToFile().add(ap);
        one.getPleaDetail().add(pd);
        req.setPlea(one);

        var out = new ProcessPleaResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessPleaResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessPleaResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processPlea(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processElectionTest() throws JsonProcessingException {
        var req = new ProcessElection();
        var one = new Election();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var ed = new ElectionDetailType();
        ed.setElection(VALUE);
        ed.setCrownProceed(VALUE);
        var ad = new ApplyToFileElectionType();
        ad.setAppearanceId(VALUE);
        ad.setFileNumber(VALUE);
        ad.setCountId(VALUE);
        ad.setCountNumber(VALUE);
        ed.getApplyToFileElection().add(ad);
        one.getElectionDetails().add(ed);

        req.setElection(one);
        var out = new ProcessElectionResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessElectionResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessElectionResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processElection(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processBailTest() throws JsonProcessingException {
        var req = new ProcessBail();
        var one = new BailDoc();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var bt = new BailDetailType();
        bt.setBailOrderedTypeCd(VALUE);
        bt.setResponsiblePersonName(VALUE);
        bt.setRecogTypeCd(VALUE);
        bt.setRecogAmount(VALUE);
        bt.setRecogDeposit(VALUE);
        bt.getAlternateBailText().add(VALUE);
        bt.setBdpcYN(VALUE);
        bt.setDetainedUnderSec524YN(VALUE);
        bt.setSuretyQty(VALUE);
        bt.setMoreSuretiesAllowedYn(VALUE);
        var st = new SuretyType();
        st.setRecogSurety(VALUE);
        st.setRecogNamedSurety(VALUE);
        st.setSuretyAddress(VALUE);
        st.setSuretyDeclaration(VALUE);
        st.setSuretyDeposit(VALUE);
        bt.getSurety().add(st);
        var af = new ApplyToFileBailType();
        af.setAppearanceId(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);
        af.setFileNumber(VALUE);
        bt.getApplyToFile().add(af);

        one.getBailDetail().add(bt);
        req.setBailDocInput(one);

        var out = new ProcessBailResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessBailResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessBailResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processBail(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processCriminalResultTest() throws JsonProcessingException {
        var req = new ProcessCriminalResult();
        var one = new CriminalResult();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(VALUE);
        one.setEnterUserId(VALUE);
        one.setEventTime(VALUE);
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var cd = new CriminalResultsDetail();
        cd.setAppearanceResult(VALUE);
        cd.setJudgeSeizedName(VALUE);
        cd.setJudgeSeizedPartId(VALUE);
        cd.setJudgeDisqualifiedPartId(VALUE);
        cd.setJudgeDisqualifiedName(VALUE);
        cd.setTrialProceededYN(VALUE);
        var af = new ApplyToFileCRType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);

        var nc = new NextAppearanceCRType();
        nc.setAppearanceDate(Instant.now());
        nc.setAppearanceTime(VALUE);
        nc.setAppearanceReason(VALUE);
        nc.setCourtAgencyIdentifier(VALUE);
        nc.setCourtRoom(VALUE);
        nc.setInterpreter(VALUE);
        nc.setInterpreterForAllAppr(VALUE);
        nc.setLanguage(VALUE);
        nc.setAppearanceId(VALUE);
        nc.setNotifySchedulerOnlyYN(VALUE);

        var nct = new NextAppearanceMethodCRType();
        nct.setPartyName(VALUE);
        nct.setPartyRole(VALUE);
        nct.setAppearanceMethodCd(VALUE);
        nct.setPhoneNumber(VALUE);
        nct.setInstruction(VALUE);

        nc.getNextAppMethod().add(nct);
        cd.getApplyToFile().add(af);

        var gd = new GenerateDocumentCRType();
        gd.setFormTypeCd(VALUE);
        gd.setNextAppearanceDate(Instant.now());
        gd.setRegistryToCreateYN(VALUE);
        gd.setReferralTo(VALUE);
        gd.setReferralReason(VALUE);
        gd.setReferralComment(VALUE);

        cd.getGenerateDocument().add(gd);
        one.getCriminalResultsDetail().add(cd);
        req.setCriminalResult(one);

        var out = new ProcessCriminalResultResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessCriminalResultResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessCriminalResultResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processCriminalResult(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processAgeNoticeTest() throws JsonProcessingException {
        var req = new ProcessAgeNotice();
        var one = new AgeNotice();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var an = new AgeNoticeDetailType();
        var af = new ApplyToFileTypeAgeNotice();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);

        one.getAgeNoticeDetail().add(an);

        var ag = new AgeNoticeEventType();
        ag.setEventType(VALUE);
        ag.setDetailText(VALUE);
        ag.setDOB(VALUE);
        ag.setRelationship(VALUE);
        ag.setProvenBy(VALUE);
        ag.setNoticeTo(VALUE);

        an.getAgeNoticeEvent().add(ag);
        an.getApplyToFileAgeNotice().add(af);

        req.setAgeNotice(one);

        var out = new ProcessAgeNoticeResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessAgeNoticeResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessAgeNoticeResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processAgeNotice(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processMatterCallTest() throws JsonProcessingException {
        var req = new ProcessMatterCall();
        var one = new MatterCall();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var mc = new MatterCallDetails();
        mc.setActionCd(VALUE);
        mc.setPreviousSourceEventSeqNo(VALUE);
        var cf = new CalledFile();
        cf.setAppearanceId(VALUE);
        cf.setMdocJustinNo(VALUE);
        cf.setPartId(VALUE);
        cf.setProfSeqNo(VALUE);
        cf.setCivilPhysicalFileId(VALUE);
        cf.setFileNumber(VALUE);
        cf.setFileCourtDivisionCd(VALUE);
        mc.getCalledFile().add(cf);
        one.getMatterCallDetails().add(mc);

        req.setMatterCall(one);

        var out = new ProcessMatterCallResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessMatterCallResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessMatterCallResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processMatterCall(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processSentenceTest() throws JsonProcessingException {
        var req = new ProcessSentence();
        var one = new Sentence();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);
        var sd = new SentencetDetailType();

        one.getSentencetDetail().add(sd);
        var af = new SentenceApplyToFileType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);

        var mt = new MonetaryTermType();
        mt.setSentenceTypeCd(VALUE);
        mt.setAmount(VALUE);
        mt.setVictimSurchargeTypeCd(VALUE);
        mt.setDueDate(Instant.now());
        mt.setPaymentScheduleText(VALUE);
        mt.setJailYN(VALUE);
        mt.setSameAsFineYN(VALUE);
        mt.setName(VALUE);
        mt.setSuretyText(VALUE);

        var dt = new DurationType();
        dt.setDurationLength(VALUE);
        dt.setDurationUnitCd(VALUE);
        mt.getDuration().add(dt);

        var nt = new NonMonetaryTermType();
        nt.setSentenceTypeCd(VALUE);
        nt.setTimeServedYN(VALUE);
        nt.setIntermittentYN(VALUE);
        nt.setConcurrentText(VALUE);
        nt.setConsecutiveText(VALUE);
        nt.setTermText(VALUE);
        nt.setSectionText(VALUE);
        nt.setReportingDate(Instant.now());
        nt.setReportingTime(Instant.now());
        nt.setReportingLocationText(VALUE);

        var tt = new TermType();
        tt.setTermTypeCd(VALUE);
        tt.getDuration().add(dt);
        nt.getTerm().add(tt);

        sd.getNonMonetaryTerm().add(nt);
        sd.getMonetaryTerm().add(mt);
        sd.getApplyToFile().add(af);

        req.setSentence(one);

        var out = new ProcessSentenceResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessSentenceResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessSentenceResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processSentence(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processBanTest() throws JsonProcessingException {
        var req = new ProcessBan();
        var one = new Ban();

        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var bt = new BanDetailType();
        var af = new ApplyToFileBanType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);

        var bi = new BanInfoType();
        bi.setBanStatusCd(VALUE);
        bi.setBanStatusCd(VALUE);
        bi.setBanStatusComment(VALUE);
        bi.setBanStatusDate(VALUE);
        bi.setBanStatuteId(VALUE);
        bi.setBanTypeCd(VALUE);


        bt.getBanInfo().add(bi);
        bt.getApplyToFileBan().add(af);
        one.getBanDetail().add(bt);
        req.setBan(one);

        var out = new ProcessBanResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessBanResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessBanResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processBan(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processNoteTest() throws JsonProcessingException {
        var req = new ProcessNote();
        var one = new NoteType();

        one.setSourcePackageId(VALUE);
        one.setEnterUserId(VALUE);

        var af = new ApplyToFileType();

        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setFileCourtDivisionCd(VALUE);
        one.getApplyToFile().add(af);

        var nd = new NoteDetailType();
        nd.setNoteText(VALUE);
        nd.setNoteSeqNo(VALUE);
        nd.setNoteTypeCd(VALUE);

        one.getNoteDetail().add(nd);
        req.setNote(one);

        var out = new ProcessNoteResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessNoteResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessNoteResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processNote(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processArraignmentTest() throws JsonProcessingException {
        var req = new ProcessArraignment();
        var one = new Arraignment();

        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var ad = new ArraignmentDetailType();
        var af = new ApplyToFileArraignmentType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        ad.getApplyToFileArraignment().add(af);

        var ae = new ArraignmentEventType();
        ae.setEventType(VALUE);
        ae.setDetailText(VALUE);

        ad.getArraignmentEvent().add(ae);
        one.getArraignmentDetail().add(ad);
        req.setArraignment(one);

        var out = new ProcessArraignmentResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessArraignmentResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessArraignmentResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processArraignment(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processEndorsementTest() throws JsonProcessingException {

        var req = new ProcessEndorsement();
        var one = new Endorsement();

        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var ad = new EndorsementDetailType();
        var af = new ApplyToFileEndorsementType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        ad.getApplyToFileEndorsement().add(af);

        var ae = new EndorsementEventType();
        ae.setEventType(VALUE);
        ae.setDetailText(VALUE);

        ad.getEndorsementEvent().add(ae);
        one.getEndorsementDetail().add(ad);
        req.setEndorsement(one);

        var out = new ProcessEndorsementResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessEndorsementResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                Mockito.any(String.class),
                Mockito.eq(HttpMethod.POST),
                Mockito.<HttpEntity<String>>any(),
                Mockito.<Class<ProcessEndorsementResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processEndorsement(req);

        Assertions.assertNotNull(resp);

    }

    @Test
    public void processMoveTest() throws JsonProcessingException {
        var req = new ProcessMove();
        var one = new Move();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        var md = new MoveDetailType();
        md.setCourtAgencyIdentifier(VALUE);
        md.setCourtRoom(VALUE);

        var af = new ApplyToFileMoveType();
        af.setAppearanceId(VALUE);
        af.setFileCourtDivisionCd(VALUE);
        af.setFileNumber(VALUE);
        md.getApplyToFileMove().add(af);
        one.getMoveDetail().add(md);
        req.setMove(one);

        var out = new ProcessMoveResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessMoveResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessMoveResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processMove(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processFindingTest() throws JsonProcessingException {
        var req = new ProcessFinding();
        var one = new Finding();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var fd = new FindingDetailType();
        fd.setFinding(VALUE);
        fd.setSectionOtherStatuteId(VALUE);
        fd.setSectionOther(VALUE);

        one.getFindingDetails().add(fd);

        var af = new ApplyToFileFindingType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);

        fd.getApplyToFileFinding().add(af);

        var out = new ProcessFindingResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessFindingResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessFindingResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processFinding(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processGenericResultTest() throws JsonProcessingException {
        var req = new ProcessGenericResult();
        var one = new GenericResult();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var rd = new ResultDetail();
        rd.setEventSubType(VALUE);
        rd.setEventValue(VALUE);
        var af = new ApplyToFileGenericResults();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setCountId(VALUE);
        af.setCountNumber(VALUE);

        rd.getApplyToFileGenericResults().add(af);

        one.getResultDetail().add(rd);

        req.setGenericResult(one);

        var out = new ProcessGenericResultResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessGenericResultResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessGenericResultResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processGenericResult(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processCivilAppearanceMethodTest() throws JsonProcessingException {
        var req = new ProcessCivilAppearanceMethod();
        var one = new CivilAppearanceMethod();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var cd = new CivilAppearanceMethodDetailType();
        cd.setJuryTrialYN(VALUE);
        var af = new ApplyToFileCivilAppMethodType();
        af.setFileNumber(VALUE);
        af.setAppearanceId(VALUE);

        cd.getApplyToFile().add(af);

        var cm = new CivilPartyAppearanceMethodType();
        cm.setPartyName(VALUE);
        cm.setPartyRole(VALUE);
        cm.setPartyId(VALUE);
        cm.setPartyTypeCd(VALUE);
        cm.setPartyAppearanceMethod(VALUE);

        var ct = new CounselType();
        ct.setCounselFullName(VALUE);
        ct.setPartyId(VALUE);
        ct.setAttendanceMethodCd(VALUE);
        cm.getCounsel().add(ct);

        var rt = new RepresentativeType();
        rt.setRepresentativeFullName(VALUE);
        rt.setAttendanceMethodCd(VALUE);
        rt.setPartyId(VALUE);

        cm.getRepresentative().add(rt);

        cd.getPartyAppearanceMethod().add(cm);

        one.getCivilAppearanceMethodDetail().add(cd);
        req.setCivilAppearanceMethod(one);

        var out = new ProcessCivilAppearanceMethodResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessCivilAppearanceMethodResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessCivilAppearanceMethodResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processCivilAppearanceMethod(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processOrderTest() throws JsonProcessingException {
        var req = new ProcessOrder();
        var one = new OrderType();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var od = new OrderDetailType();
        var af = new ApplyToFileOrderType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        od.getApplyToFile().add(af);

        var oe = new OrderEventType();
        oe.setOrderDetailText(VALUE);
        oe.setDueDate(Instant.now());
        oe.setDisclosureAuthorizedTo(VALUE);
        oe.setOrderUnderSection(VALUE);
        oe.setPurposeOfReport(VALUE);
        oe.setCustody(VALUE);
        var oct = new OrderTypeCdType();
        oct.setOrderTypeCd(VALUE);
        oe.getOrderTypeCds().add(oct);

        one.getOrderDetail().add(od);
        req.setOrder(one);

        var out = new ProcessOrderResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessOrderResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessOrderResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processOrder(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processCivilOrderResultTest() throws JsonProcessingException {
        var req = new ProcessCivilOrderResult();
        var one = new CivilOrderType();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var co = new CivilOrderDetailType();
        co.setOrderTypeCd(VALUE);
        co.setAdjudicatorPartId(VALUE);
        co.setEnteredDate(Instant.now());
        co.setExpiryDate(Instant.now());
        co.setRegistryToDraftYN(VALUE);
        co.setNoticeRequiredYN(VALUE);
        co.setFinalYN(VALUE);
        co.setInterimYN(VALUE);
        co.setByConsentYN(VALUE);
        co.setExParteYN(VALUE);
        co.setSealedYN(VALUE);
        co.setBanYN(VALUE);
        co.setFirearmYN(VALUE);
        co.setVaryDocumentId(VALUE);
        co.setCancelDocumentId(VALUE);

        var af = new ApplyToFileCivilOrderType();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);
        af.setDocumentId(VALUE);
        af.setFileSeqNo(VALUE);
        co.getApplyToFile().add(af);

        var ot = new OrderTermType();
        ot.setOrderTermSeqNo(VALUE);
        ot.setOrderTermEventTime(Instant.now());
        ot.setOrderTermText(VALUE);
        ot.setOrderTermLogNoteText(VALUE);
        co.getOrderTerm().add(ot);

        var op = new CivilOrderPartyType();
        op.setOrderRoleCd(VALUE);
        op.setPartyFullName(VALUE);
        op.setPartyId(VALUE);
        op.setBirthDate(Instant.now());
        co.getParty().add(op);

        one.getCivilOrderDetail().add(co);

        req.setCivilOrderResult(one);

        var ao = new AdminOrderDetailType();
        ao.getApplyToFile().add(af);
        ao.getOrderTerm().add(ot);

        one.getAdminOrderDetail().add(ao);

        var jc = new JudgeCommentType2();
        jc.setAppearanceId(VALUE);
        jc.setJudgeCommentText(VALUE);

        one.getJudgeComment().add(jc);

        var out = new ProcessCivilOrderResultResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessCivilOrderResultResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessCivilOrderResultResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processCivilOrderResult(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processExhibitTest() throws JsonProcessingException {
        var req = new ProcessExhibit();

        var one = new Exhibit();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var ed = new ExhibitDetail();

        ed.setExhibitCardNo(VALUE);
        ed.setExhibitType(VALUE);

        var af = new ApplyToFile();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);

        ed.getApplyToFile().add(af);

        var ei = new ExhibitItem();
        ei.setExhibitNo(VALUE);
        ei.setSubmittedBy(VALUE);
        ei.setExhibitDescription(VALUE);
        ei.setOwnedBy(VALUE);

        ed.getExhibitItem().add(ei);
        one.getExhibitDetail().add(ed);

        req.setExhibitRequest(one);

        var out = new ProcessExhibitResponse();
        out.setXMLMessageID(VALUE);

        ResponseEntity<ProcessExhibitResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessExhibitResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processExhibit(req);

        Assertions.assertNotNull(resp);
    }

    @Test
    public void processSpecialCourtTest() throws JsonProcessingException {
        var req = new ProcessSpecialCourt();
        var one = new SpecialCourt();
        one.setCourtAgencyIdentifierCode(VALUE);
        one.setCourtRoomCode(VALUE);
        one.setCourtProceedingDate(Instant.now());
        one.setCreationTime(Instant.now());
        one.setEnterUserId(VALUE);
        one.setEventTime(Instant.now());
        one.setEventTypeCode(VALUE);
        one.setEventLogText(VALUE);
        one.setSourceEventSeqNo(VALUE);
        one.setSourcePackageId(VALUE);

        var sp = new SpecialCourtDetail();

        var af = new ApplyToFile2();
        af.setAppearanceId(VALUE);
        af.setFileNumber(VALUE);

        sp.getApplyToFile().add(af);

        SpecialCourtNeeds specialCourtNeeds = new SpecialCourtNeeds();
        specialCourtNeeds.setActionCd(VALUE);
        specialCourtNeeds.setSpecialCourtType(VALUE);
        sp.getSpecialCourtNeeds().add(specialCourtNeeds);
        
        req.setSpecialCourt(one);
        var out = new ProcessSpecialCourtResponse();
        out.setStatus(VALUE);

        ResponseEntity<ProcessSpecialCourtResponse> responseEntity =
                new ResponseEntity<>(out, HttpStatus.OK);

        // Set up to mock ords response
        when(restTemplate.exchange(
                        Mockito.any(String.class),
                        Mockito.eq(HttpMethod.POST),
                        Mockito.<HttpEntity<String>>any(),
                        Mockito.<Class<ProcessSpecialCourtResponse>>any()))
                .thenReturn(responseEntity);

        var resp = processController.processSpecialCourt(req);

        Assertions.assertNotNull(resp);
    }
}
