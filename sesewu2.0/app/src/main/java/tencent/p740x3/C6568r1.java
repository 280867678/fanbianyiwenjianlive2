package tencent.p740x3;

import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HttpsURLConnection;
import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6654y0;

/* renamed from: tencent.x3.r1 */
/* loaded from: classes.dex */
public class C6568r1 extends AbstractC6493m2 {

    /* renamed from: e */
    public String f24580e;

    /* renamed from: f */
    public EnumC6570b f24581f;

    /* renamed from: j */
    public AbstractC6571c f24585j;

    /* renamed from: k */
    public HttpURLConnection f24586k;

    /* renamed from: l */
    public boolean f24587l;

    /* renamed from: m */
    public boolean f24588m;

    /* renamed from: b */
    public final C6432h1<String, String> f24577b = new C6432h1<>();

    /* renamed from: c */
    public final C6432h1<String, String> f24578c = new C6432h1<>();

    /* renamed from: d */
    public final Object f24579d = new Object();

    /* renamed from: g */
    public int f24582g = 10000;

    /* renamed from: h */
    public int f24583h = 15000;

    /* renamed from: i */
    public boolean f24584i = true;

    /* renamed from: n */
    public long f24589n = -1;

    /* renamed from: o */
    public int f24590o = -1;

    /* renamed from: p */
    public int f24591p = 25000;

    /* renamed from: q */
    public boolean f24592q = false;

    /* renamed from: r */
    public C6553q1 f24593r = new C6553q1(this);

    /* renamed from: tencent.x3.r1$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6569a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24594a;

        static {
            EnumC6570b.values();
            int[] iArr = new int[6];
            f24594a = iArr;
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24594a[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24594a[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24594a[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24594a[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: tencent.x3.r1$b */
    /* loaded from: classes.dex */
    public enum EnumC6570b {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public final String toString() {
            int i = C6569a.f24594a[ordinal()];
            if (i == 1) {
                return "POST";
            }
            if (i == 2) {
                return "PUT";
            }
            if (i == 3) {
                return "DELETE";
            }
            if (i == 4) {
                return "HEAD";
            }
            if (i != 5) {
                return null;
            }
            return "GET";
        }
    }

    /* renamed from: tencent.x3.r1$c */
    /* loaded from: classes.dex */
    public interface AbstractC6571c {
    }

    /* renamed from: b */
    public final void m1525b() {
        if (this.f24585j != null && !m1524c()) {
            C6540p1 p1Var = C6540p1.this;
            if (p1Var.f24528s != null && !p1Var.m1524c()) {
                Object obj = p1Var.f24528s;
                ResponseObjectType responseobjecttype = p1Var.f24530u;
                AbstractC6654y0.C6658d dVar = (AbstractC6654y0.C6658d) obj;
                Objects.requireNonNull(dVar);
                String str = (String) responseobjecttype;
                int i = p1Var.f24590o;
                if (i != 200) {
                    AbstractC6654y0.this.mo1542e(new AbstractC6654y0.C6658d.C6659a(i, str));
                }
                if ((i < 200 || i >= 300) && i != 400) {
                    String str2 = AbstractC6654y0.this.f24820i;
                    C6483l1.m1574a(5, str2, "Analytics report sent with error " + dVar.f24834b);
                    AbstractC6654y0 y0Var = AbstractC6654y0.this;
                    y0Var.mo1542e(new AbstractC6654y0.C6661f(dVar.f24833a));
                    return;
                }
                String str3 = AbstractC6654y0.this.f24820i;
                C6483l1.m1574a(5, str3, "Analytics report sent to " + dVar.f24834b);
                String str4 = AbstractC6654y0.this.f24820i;
                AbstractC6654y0.m1481j(str);
                if (str != null) {
                    String str5 = AbstractC6654y0.this.f24820i;
                    "HTTP response: ".concat(str);
                }
                AbstractC6654y0 y0Var2 = AbstractC6654y0.this;
                y0Var2.mo1542e(new AbstractC6654y0.C6660e(i, dVar.f24833a, dVar.f24835c));
                AbstractC6654y0.this.m1480k();
            }
        }
    }

    /* renamed from: c */
    public final boolean m1524c() {
        boolean z;
        synchronized (this.f24579d) {
            z = this.f24588m;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v16, types: [tencent.x3.d2<ResponseObjectType>, tencent.x3.d2] */
    /* JADX WARN: Type inference failed for: r3v17, types: [ResponseObjectType, java.lang.Object] */
    /* renamed from: d */
    public final void m1523d() {
        OutputStream outputStream;
        Throwable th;
        OutputStream bufferedOutputStream;
        C6540p1 p1Var;
        Object obj;
        AbstractC6380d2 d2Var;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2;
        ?? bufferedInputStream;
        C6540p1 p1Var2;
        ?? r3;
        EnumC6570b bVar = EnumC6570b.kGet;
        EnumC6570b bVar2 = EnumC6570b.kPost;
        if (!this.f24588m) {
            String str = this.f24580e;
            if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() == null) {
                str = "http://".concat(String.valueOf(str));
            }
            this.f24580e = str;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f24580e).openConnection();
                this.f24586k = httpURLConnection;
                httpURLConnection.setConnectTimeout(this.f24582g);
                this.f24586k.setReadTimeout(this.f24583h);
                this.f24586k.setRequestMethod(this.f24581f.toString());
                this.f24586k.setInstanceFollowRedirects(this.f24584i);
                this.f24586k.setDoOutput(bVar2.equals(this.f24581f));
                this.f24586k.setDoInput(true);
                TrafficStats.setThreadStatsTag(1234);
                Iterator it = ((ArrayList) this.f24577b.m1596a()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    this.f24586k.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (!bVar.equals(this.f24581f) && !bVar2.equals(this.f24581f)) {
                    this.f24586k.setRequestProperty("Accept-Encoding", "");
                }
                if (!this.f24588m) {
                    if (this.f24592q) {
                        HttpURLConnection httpURLConnection2 = this.f24586k;
                        if (httpURLConnection2 instanceof HttpsURLConnection) {
                            httpURLConnection2.connect();
                            C6585s1.m1520a((HttpsURLConnection) this.f24586k);
                        }
                    }
                    OutputStream outputStream2 = null;
                    if (bVar2.equals(this.f24581f)) {
                        try {
                            outputStream = this.f24586k.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            outputStream = null;
                        }
                        try {
                            if (!(this.f24585j == null || m1524c() || (obj = (p1Var = C6540p1.this).f24529t) == null || (d2Var = p1Var.f24531v) == null)) {
                                d2Var.mo1468a(bufferedOutputStream, obj);
                            }
                            C5708a.m2891i(bufferedOutputStream);
                            C5708a.m2891i(outputStream);
                        } catch (Throwable th5) {
                            th = th5;
                            outputStream2 = bufferedOutputStream;
                            C5708a.m2891i(outputStream2);
                            C5708a.m2891i(outputStream);
                            throw th;
                        }
                    }
                    this.f24590o = this.f24586k.getResponseCode();
                    this.f24593r.m1530a();
                    for (Map.Entry<String, List<String>> entry2 : this.f24586k.getHeaderFields().entrySet()) {
                        for (String str2 : entry2.getValue()) {
                            this.f24578c.m1594c(entry2.getKey(), str2);
                        }
                    }
                    if (!(bVar.equals(this.f24581f) || bVar2.equals(this.f24581f))) {
                        return;
                    }
                    if (!this.f24588m) {
                        try {
                            if (this.f24590o == 200) {
                                inputStream2 = this.f24586k.getInputStream();
                            } else {
                                inputStream2 = this.f24586k.getErrorStream();
                            }
                            try {
                                bufferedInputStream = new BufferedInputStream(inputStream2);
                            } catch (Throwable th6) {
                                th2 = th6;
                                inputStream = inputStream2;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            inputStream = null;
                        }
                        try {
                            if (!(this.f24585j == null || m1524c() || (r3 = (p1Var2 = C6540p1.this).f24532w) == 0)) {
                                p1Var2.f24530u = r3.mo1467b(bufferedInputStream);
                            }
                            C5708a.m2891i(bufferedInputStream);
                            C5708a.m2891i(inputStream2);
                        } catch (Throwable th8) {
                            th2 = th8;
                            outputStream2 = bufferedInputStream;
                            inputStream = inputStream2;
                            C5708a.m2891i(outputStream2);
                            C5708a.m2891i(inputStream);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                e.getLocalizedMessage();
            } finally {
                m1522e();
            }
        }
    }

    /* renamed from: e */
    public final void m1522e() {
        if (!this.f24587l) {
            this.f24587l = true;
            HttpURLConnection httpURLConnection = this.f24586k;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }
}
