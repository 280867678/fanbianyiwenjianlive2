package e.a.u.a.f.r;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.lzy.okgo.model.HttpHeaders;
import e.a.o.c;
import e.a.u.a.d.c0;
import e.a.u.a.d.d0;
import e.a.u.a.d.v;
import e.a.u.a.d.y;
import e.a.u.a.f.e;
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

/* compiled from: XmlResponsesSaxParser.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    public static final c f7823b = LogFactory.a(i.class);

    /* renamed from: a  reason: collision with root package name */
    public XMLReader f7824a;

    /* compiled from: XmlResponsesSaxParser.java */
    /* loaded from: classes.dex */
    public static class b extends e.a.u.a.f.r.a {

        /* renamed from: d  reason: collision with root package name */
        public final e f7830d = new e();

        @Override // e.a.u.a.f.r.a
        public void a(String str, String str2, String str3) {
            if (!a("InitiateMultipartUploadResult")) {
                return;
            }
            if (str2.equals("Bucket")) {
                this.f7830d.setBucketName(b());
            } else if (str2.equals("Key")) {
                this.f7830d.setKey(b());
            } else if (str2.equals("UploadId")) {
                this.f7830d.a(b());
            }
        }

        @Override // e.a.u.a.f.r.a
        public void a(String str, String str2, String str3, Attributes attributes) {
        }

        public e c() {
            return this.f7830d;
        }
    }

    public i() throws AmazonClientException {
        this.f7824a = null;
        try {
            this.f7824a = XMLReaderFactory.createXMLReader();
        } catch (SAXException e2) {
            System.setProperty("org.xml.sax.driver", "org.xmlpull.v1.sax2.Driver");
            try {
                this.f7824a = XMLReaderFactory.createXMLReader();
            } catch (SAXException unused) {
                throw new AmazonClientException("Couldn't initialize a sax driver for the XMLReader", e2);
            }
        }
    }

    public void a(DefaultHandler defaultHandler, InputStream inputStream) throws IOException {
        try {
            if (f7823b.a()) {
                c cVar = f7823b;
                cVar.a("Parsing XML response document with handler: " + defaultHandler.getClass());
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            this.f7824a.setContentHandler(defaultHandler);
            this.f7824a.setErrorHandler(defaultHandler);
            this.f7824a.parse(new InputSource(bufferedReader));
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e3) {
                if (f7823b.b()) {
                    f7823b.c("Unable to close response InputStream up after XML parse failure", e3);
                }
            }
            throw new AmazonClientException("Failed to parse XML document with handler " + defaultHandler.getClass(), th);
        }
    }

    public b b(InputStream inputStream) throws IOException {
        b bVar = new b();
        a(bVar, inputStream);
        return bVar;
    }

    /* compiled from: XmlResponsesSaxParser.java */
    /* loaded from: classes.dex */
    public static class a extends e.a.u.a.f.r.b implements e.a.u.a.d.i, y, v {

        /* renamed from: d  reason: collision with root package name */
        public CompleteMultipartUploadResult f7825d;

        /* renamed from: e  reason: collision with root package name */
        public AmazonS3Exception f7826e;

        /* renamed from: f  reason: collision with root package name */
        public String f7827f;

        /* renamed from: g  reason: collision with root package name */
        public String f7828g;

        /* renamed from: h  reason: collision with root package name */
        public String f7829h;

        @Override // e.a.u.a.f.r.a
        public void a(String str, String str2, String str3, Attributes attributes) {
            if (a() && str2.equals("CompleteMultipartUploadResult")) {
                this.f7825d = new CompleteMultipartUploadResult();
            }
        }

        @Override // e.a.u.a.f.r.b
        public c0 c() {
            return this.f7825d;
        }

        public AmazonS3Exception d() {
            return this.f7826e;
        }

        public CompleteMultipartUploadResult e() {
            return this.f7825d;
        }

        @Override // e.a.u.a.d.i
        public void setExpirationTime(Date date) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f7825d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTime(date);
            }
        }

        @Override // e.a.u.a.d.i
        public void setExpirationTimeRuleId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f7825d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTimeRuleId(str);
            }
        }

        @Override // e.a.u.a.d.v
        public void setRequesterCharged(boolean z) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f7825d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setRequesterCharged(z);
            }
        }

        @Override // e.a.u.a.d.y
        public void setVersionId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f7825d;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setVersionId(str);
            }
        }

        @Override // e.a.u.a.f.r.a
        public void a(String str, String str2, String str3) {
            AmazonS3Exception amazonS3Exception;
            if (a()) {
                if (str2.equals("Error") && (amazonS3Exception = this.f7826e) != null) {
                    amazonS3Exception.setErrorCode(this.f7829h);
                    this.f7826e.setRequestId(this.f7828g);
                    this.f7826e.setExtendedRequestId(this.f7827f);
                }
            } else if (a("CompleteMultipartUploadResult")) {
                if (str2.equals(HttpHeaders.HEAD_KEY_LOCATION)) {
                    this.f7825d.setLocation(b());
                } else if (str2.equals("Bucket")) {
                    this.f7825d.setBucketName(b());
                } else if (str2.equals("Key")) {
                    this.f7825d.setKey(b());
                } else if (str2.equals(HttpHeaders.HEAD_KEY_E_TAG)) {
                    this.f7825d.setETag(d0.c(b()));
                }
            } else if (!a("Error")) {
            } else {
                if (str2.equals("Code")) {
                    this.f7829h = b();
                } else if (str2.equals("Message")) {
                    this.f7826e = new AmazonS3Exception(b());
                } else if (str2.equals("RequestId")) {
                    this.f7828g = b();
                } else if (str2.equals("HostId")) {
                    this.f7827f = b();
                }
            }
        }
    }

    public a a(InputStream inputStream) throws IOException {
        a aVar = new a();
        a(aVar, inputStream);
        return aVar;
    }
}
