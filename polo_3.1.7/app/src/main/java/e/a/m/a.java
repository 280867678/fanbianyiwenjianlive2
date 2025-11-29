package e.a.m;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.AWSRequestMetrics;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import e.a.b;
import e.a.d;
import e.a.g;
import e.a.o.c;
import e.a.p.f;
import e.a.w.n;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* compiled from: AmazonHttpClient.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e  reason: collision with root package name */
    public static final c f7599e = LogFactory.a("com.amazonaws.request");

    /* renamed from: f  reason: collision with root package name */
    public static final c f7600f = LogFactory.a(a.class);

    /* renamed from: a  reason: collision with root package name */
    public final c f7601a;

    /* renamed from: b  reason: collision with root package name */
    public final d f7602b;

    /* renamed from: d  reason: collision with root package name */
    public final e f7604d = new e();

    /* renamed from: c  reason: collision with root package name */
    public final f f7603c = null;

    public a(d dVar, c cVar) {
        this.f7602b = dVar;
        this.f7601a = cVar;
    }

    public <T> g<T> a(e.a.f<?> fVar, g<e.a.c<T>> gVar, g<AmazonServiceException> gVar2, b bVar) {
        if (bVar != null) {
            List<e.a.l.c> a2 = a(fVar, bVar);
            AWSRequestMetrics a3 = bVar.a();
            g<T> gVar3 = null;
            try {
                gVar3 = b(fVar, gVar, gVar2, bVar);
                a(fVar, a2, gVar3, a3.a().a());
                return gVar3;
            } catch (AmazonClientException e2) {
                a(fVar, (g<?>) gVar3, a2, e2);
                throw e2;
            }
        } else {
            throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x034b A[Catch: all -> 0x03d6, TRY_ENTER, TryCatch #34 {all -> 0x03d6, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0341, B:163:0x034b, B:164:0x0363, B:166:0x03a9, B:176:0x03d5), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a9 A[Catch: all -> 0x03d6, TRY_LEAVE, TryCatch #34 {all -> 0x03d6, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0341, B:163:0x034b, B:164:0x0363, B:166:0x03a9, B:176:0x03d5), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e3 A[Catch: IOException -> 0x03eb, TRY_LEAVE, TryCatch #12 {IOException -> 0x03eb, blocks: (B:181:0x03dd, B:183:0x03e3), top: B:196:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> e.a.g<T> b(e.a.f<?> r28, e.a.m.g<e.a.c<T>> r29, e.a.m.g<com.amazonaws.AmazonServiceException> r30, e.a.m.b r31) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a.m.a.b(e.a.f, e.a.m.g, e.a.m.g, e.a.m.b):e.a.g");
    }

    public void finalize() throws Throwable {
        b();
        super.finalize();
    }

    public void a(e.a.f<?> fVar, g<?> gVar, List<e.a.l.c> list, AmazonClientException amazonClientException) {
        for (e.a.l.c cVar : list) {
            cVar.a(fVar, gVar, amazonClientException);
        }
    }

    public <T> void a(e.a.f<?> fVar, List<e.a.l.c> list, g<T> gVar, n nVar) {
        for (e.a.l.c cVar : list) {
            cVar.a(fVar, gVar);
        }
    }

    public List<e.a.l.c> a(e.a.f<?> fVar, b bVar) {
        List<e.a.l.c> d2 = bVar.d();
        if (d2 == null) {
            return Collections.emptyList();
        }
        for (e.a.l.c cVar : d2) {
            if (cVar instanceof e.a.l.a) {
                ((e.a.l.a) cVar).a(bVar.c());
            }
            cVar.a(fVar);
        }
        return d2;
    }

    public final <T extends Throwable> T a(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.b(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.a(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    public void a(e.a.f<?> fVar, Exception exc) {
        if (fVar.g() != null) {
            if (fVar.g().markSupported()) {
                try {
                    fVar.g().reset();
                } catch (IOException unused) {
                    throw new AmazonClientException("Encountered an exception and couldn't reset the stream to retry", exc);
                }
            } else {
                throw new AmazonClientException("Encountered an exception and stream is not resettable", exc);
            }
        }
    }

    public void a(e.a.f<?> fVar) {
        RequestClientOptions requestClientOptions;
        String a2;
        String str = d.k;
        b d2 = fVar.d();
        if (!(d2 == null || (requestClientOptions = d2.getRequestClientOptions()) == null || (a2 = requestClientOptions.a(RequestClientOptions.Marker.USER_AGENT)) == null)) {
            str = a(str, a2);
        }
        if (!d.k.equals(this.f7602b.h())) {
            str = a(str, this.f7602b.h());
        }
        fVar.b("User-Agent", str);
    }

    public static String a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str.trim() + ConstantUtils.PLACEHOLDER_STR_ONE + str2.trim();
    }

    public final boolean a(b bVar, InputStream inputStream, AmazonClientException amazonClientException, int i2, e.a.t.b bVar2) {
        int i3 = i2 - 1;
        int b2 = this.f7602b.b();
        if (b2 < 0 || !bVar2.d()) {
            b2 = bVar2.b();
        }
        if (i3 >= b2) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported()) {
            return bVar2.c().a(bVar, amazonClientException, i3);
        }
        if (f7600f.a()) {
            f7600f.a("Content not repeatable");
        }
        return false;
    }

    public final boolean a(f fVar) {
        int d2 = fVar.d();
        return d2 >= 200 && d2 < 300;
    }

    public <T> T a(e.a.f<?> fVar, g<e.a.c<T>> gVar, f fVar2, b bVar) throws IOException {
        try {
            AWSRequestMetrics a2 = bVar.a();
            a2.c(AWSRequestMetrics.Field.ResponseProcessingTime);
            try {
                e.a.c<T> a3 = gVar.a(fVar2);
                if (a3 != null) {
                    if (f7599e.a()) {
                        c cVar = f7599e;
                        cVar.a("Received successful response: " + fVar2.d() + ", AWS Request ID: " + a3.a());
                    }
                    a2.a(AWSRequestMetrics.Field.AWSRequestID, a3.a());
                    return a3.b();
                }
                throw new RuntimeException("Unable to unmarshall response metadata. Response Code: " + fVar2.d() + ", Response Text: " + fVar2.e());
            } finally {
                a2.a(AWSRequestMetrics.Field.ResponseProcessingTime);
            }
        } catch (CRC32MismatchException e2) {
            throw e2;
        } catch (IOException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new AmazonClientException("Unable to unmarshall response (" + e4.getMessage() + "). Response Code: " + fVar2.d() + ", Response Text: " + fVar2.e(), e4);
        }
    }

    public AmazonServiceException a(e.a.f<?> fVar, g<AmazonServiceException> gVar, f fVar2) throws IOException {
        AmazonServiceException amazonServiceException;
        int d2 = fVar2.d();
        try {
            amazonServiceException = gVar.a(fVar2);
            c cVar = f7599e;
            cVar.a("Received error response: " + amazonServiceException.toString());
        } catch (Exception e2) {
            if (d2 == 413) {
                amazonServiceException = new AmazonServiceException("Request entity too large");
                amazonServiceException.setServiceName(fVar.b());
                amazonServiceException.setStatusCode(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Client);
                amazonServiceException.setErrorCode("Request entity too large");
            } else if (d2 == 503 && "Service Unavailable".equalsIgnoreCase(fVar2.e())) {
                amazonServiceException = new AmazonServiceException("Service unavailable");
                amazonServiceException.setServiceName(fVar.b());
                amazonServiceException.setStatusCode(503);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Service);
                amazonServiceException.setErrorCode("Service unavailable");
            } else if (e2 instanceof IOException) {
                throw ((IOException) e2);
            } else {
                throw new AmazonClientException("Unable to unmarshall error response (" + e2.getMessage() + "). Response Code: " + d2 + ", Response Text: " + fVar2.e() + ", Response Headers: " + fVar2.b(), e2);
            }
        }
        amazonServiceException.setStatusCode(d2);
        amazonServiceException.setServiceName(fVar.b());
        amazonServiceException.fillInStackTrace();
        return amazonServiceException;
    }

    public final long a(b bVar, AmazonClientException amazonClientException, int i2, e.a.t.b bVar2) {
        int i3 = (i2 - 1) - 1;
        long a2 = bVar2.a().a(bVar, amazonClientException, i3);
        if (f7600f.a()) {
            f7600f.a("Retriable error detected, will retry in " + a2 + "ms, attempt number: " + i3);
        }
        try {
            Thread.sleep(a2);
            return a2;
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw new AmazonClientException(e2.getMessage(), e2);
        }
    }

    public final String a(String str) {
        int i2;
        int indexOf = str.indexOf("(");
        if (str.contains(" + 15")) {
            i2 = str.indexOf(" + 15");
        } else {
            i2 = str.indexOf(" - 15");
        }
        return str.substring(indexOf + 1, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    public int a(f fVar, AmazonServiceException amazonServiceException) {
        RuntimeException e2;
        Date c2;
        Date date = new Date();
        String str = fVar.b().get("Date");
        str = 0;
        try {
            if (str != 0) {
                try {
                    if (!str.isEmpty()) {
                        c2 = e.a.w.f.c(str);
                        str = (int) ((date.getTime() - c2.getTime()) / 1000);
                        return str;
                    }
                } catch (RuntimeException e3) {
                    e2 = e3;
                    c cVar = f7600f;
                    cVar.b("Unable to parse clock skew offset from response: " + str, e2);
                    return 0;
                }
            }
            c2 = e.a.w.f.b(a(amazonServiceException.getMessage()));
            str = (int) ((date.getTime() - c2.getTime()) / 1000);
            return str;
        } catch (RuntimeException e4) {
            e2 = e4;
        }
    }

    public void b() {
        this.f7601a.shutdown();
    }

    public static boolean b(f fVar) {
        int d2 = fVar.d();
        String str = fVar.b().get(HttpHeaders.HEAD_KEY_LOCATION);
        return d2 == 307 && str != null && !str.isEmpty();
    }

    public f a() {
        return this.f7603c;
    }
}
