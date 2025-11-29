package p067e.p068a.p089u.p090a.p093f.p094r;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.AmazonS3Exception;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadResult;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Date;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;
import p067e.p068a.p075o.Log;
import p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;
import p067e.p068a.p089u.p090a.p091d.S3VersionResult;
import p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionResult;
import p067e.p068a.p089u.p090a.p091d.ServiceUtils;
import p067e.p068a.p089u.p090a.p093f.InitiateMultipartUploadResult;

/* renamed from: e.a.u.a.f.r.i */
/* loaded from: classes.dex */
public class XmlResponsesSaxParser {

    /* renamed from: b */
    public static final Log f12065b = LogFactory.m21444a(XmlResponsesSaxParser.class);

    /* renamed from: a */
    public XMLReader f12066a;

    /* compiled from: XmlResponsesSaxParser.java */
    /* renamed from: e.a.u.a.f.r.i$b */
    /* loaded from: classes.dex */
    public static class C3950b extends AbstractHandler {

        /* renamed from: d */
        public final InitiateMultipartUploadResult f12072d = new InitiateMultipartUploadResult();

        @Override // p067e.p068a.p089u.p090a.p093f.p094r.AbstractHandler
        /* renamed from: a */
        public void mo10530a(String str, String str2, String str3) {
            if (!m10543a("InitiateMultipartUploadResult")) {
                return;
            }
            if (str2.equals("Bucket")) {
                this.f12072d.setBucketName(m10542b());
            } else if (str2.equals("Key")) {
                this.f12072d.setKey(m10542b());
            } else if (str2.equals("UploadId")) {
                this.f12072d.m10566a(m10542b());
            }
        }

        @Override // p067e.p068a.p089u.p090a.p093f.p094r.AbstractHandler
        /* renamed from: a */
        public void mo10529a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public InitiateMultipartUploadResult m10528c() {
            return this.f12072d;
        }
    }

    public XmlResponsesSaxParser() throws AmazonClientException {
        this.f12066a = null;
        try {
            this.f12066a = XMLReaderFactory.createXMLReader();
        } catch (SAXException e) {
            System.setProperty("org.xml.sax.driver", "org.xmlpull.v1.sax2.Driver");
            try {
                this.f12066a = XMLReaderFactory.createXMLReader();
            } catch (SAXException unused) {
                throw new AmazonClientException("Couldn't initialize a sax driver for the XMLReader", e);
            }
        }
    }

    /* renamed from: a */
    public void m10535a(DefaultHandler defaultHandler, InputStream inputStream) throws IOException {
        try {
            if (f12065b.mo10793a()) {
                Log cVar = f12065b;
                cVar.mo10792a("Parsing XML response document with handler: " + defaultHandler.getClass());
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            this.f12066a.setContentHandler(defaultHandler);
            this.f12066a.setErrorHandler(defaultHandler);
            this.f12066a.parse(new InputSource(bufferedReader));
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                if (f12065b.mo10790b()) {
                    f12065b.mo10785c("Unable to close response InputStream up after XML parse failure", e2);
                }
            }
            throw new AmazonClientException("Failed to parse XML document with handler " + defaultHandler.getClass(), th);
        }
    }

    /* renamed from: b */
    public C3950b m10534b(InputStream inputStream) throws IOException {
        C3950b bVar = new C3950b();
        m10535a(bVar, inputStream);
        return bVar;
    }

    /* compiled from: XmlResponsesSaxParser.java */
    /* renamed from: e.a.u.a.f.r.i$a */
    /* loaded from: classes.dex */
    public static class C3949a extends AbstractSSEHandler implements ObjectExpirationResult, S3VersionResult, S3RequesterChargedResult {

        /* renamed from: d */
        public CompleteMultipartUploadResult f12067d;

        /* renamed from: e */
        public AmazonS3Exception f12068e;

        /* renamed from: f */
        public String f12069f;

        /* renamed from: g */
        public String f12070g;

        /* renamed from: h */
        public String f12071h;

        @Override // p067e.p068a.p089u.p090a.p093f.p094r.AbstractHandler
        /* renamed from: a */
        public void mo10529a(String str, String str2, String str3, Attributes attributes) {
            if (m10544a() && str2.equals("CompleteMultipartUploadResult")) {
                this.f12067d = new CompleteMultipartUploadResult();
            }
        }

        @Override // p067e.p068a.p089u.p090a.p093f.p094r.AbstractSSEHandler
        /* renamed from: c */
        public ServerSideEncryptionResult mo10533c() {
            return this.f12067d;
        }

        /* renamed from: d */
        public AmazonS3Exception m10532d() {
            return this.f12068e;
        }

        /* renamed from: e */
        public CompleteMultipartUploadResult m10531e() {
            return this.f12067d;
        }

        @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
        public void setExpirationTime(Date date) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f12067d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTime(date);
            }
        }

        @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
        public void setExpirationTimeRuleId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f12067d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTimeRuleId(str);
            }
        }

        @Override // p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult
        public void setRequesterCharged(boolean z) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f12067d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setRequesterCharged(z);
            }
        }

        @Override // p067e.p068a.p089u.p090a.p091d.S3VersionResult
        public void setVersionId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f12067d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setVersionId(str);
            }
        }

        @Override // p067e.p068a.p089u.p090a.p093f.p094r.AbstractHandler
        /* renamed from: a */
        public void mo10530a(String str, String str2, String str3) {
            AmazonS3Exception amazonS3Exception;
            if (m10544a()) {
                if (str2.equals("Error") && (amazonS3Exception = this.f12068e) != null) {
                    amazonS3Exception.setErrorCode(this.f12071h);
                    this.f12068e.setRequestId(this.f12070g);
                    this.f12068e.setExtendedRequestId(this.f12069f);
                }
            } else if (m10543a("CompleteMultipartUploadResult")) {
                if (str2.equals(HttpHeaders.HEAD_KEY_LOCATION)) {
                    this.f12067d.setLocation(m10542b());
                } else if (str2.equals("Bucket")) {
                    this.f12067d.setBucketName(m10542b());
                } else if (str2.equals("Key")) {
                    this.f12067d.setKey(m10542b());
                } else if (str2.equals(HttpHeaders.HEAD_KEY_E_TAG)) {
                    this.f12067d.setETag(ServiceUtils.m10604c(m10542b()));
                }
            } else if (!m10543a("Error")) {
            } else {
                if (str2.equals("Code")) {
                    this.f12071h = m10542b();
                } else if (str2.equals("Message")) {
                    this.f12068e = new AmazonS3Exception(m10542b());
                } else if (str2.equals("RequestId")) {
                    this.f12070g = m10542b();
                } else if (str2.equals("HostId")) {
                    this.f12069f = m10542b();
                }
            }
        }
    }

    /* renamed from: a */
    public C3949a m10536a(InputStream inputStream) throws IOException {
        C3949a aVar = new C3949a();
        m10535a(aVar, inputStream);
        return aVar;
    }
}
