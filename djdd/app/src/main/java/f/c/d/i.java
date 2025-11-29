package f.c.d;

import e.a.a.c.b;
import f.b.c.d;
import f.b.c.e;
import f.c.j.g;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MtopResponse.java */
/* loaded from: classes.dex */
public class i implements Serializable, e {
    private static final long p = 1566423746968673499L;
    private static final String q = "mtopsdk.MtopResponse";
    private static final String r = "::";

    /* renamed from: b  reason: collision with root package name */
    private String f11534b;

    /* renamed from: c  reason: collision with root package name */
    private String f11535c;

    /* renamed from: d  reason: collision with root package name */
    private String f11536d;

    /* renamed from: e  reason: collision with root package name */
    private String f11537e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    private String[] f11538f;

    /* renamed from: g  reason: collision with root package name */
    private JSONObject f11539g;
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    private byte[] f11540h;

    /* renamed from: i  reason: collision with root package name */
    private byte[] f11541i;

    /* renamed from: j  reason: collision with root package name */
    private Map<String, List<String>> f11542j;

    /* renamed from: k  reason: collision with root package name */
    private int f11543k;
    private g l;
    public String n;
    public String o;

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f11533a = false;
    private a m = a.NETWORK_REQUEST;

    /* compiled from: MtopResponse.java */
    /* loaded from: classes.dex */
    public enum a {
        FRESH_CACHE,
        EXPIRED_CACHE,
        NETWORK_REQUEST
    }

    public i() {
    }

    @Deprecated
    public boolean A() {
        return f.c.j.a.n(l());
    }

    public void B() {
        String[] split;
        if (!this.f11533a) {
            synchronized (this) {
                if (!this.f11533a) {
                    if (this.f11541i == null || this.f11541i.length == 0) {
                        if (e.a(e.a.ErrorEnable)) {
                            e.b(q, "[parseJsonByte]MtopResponse bytedata is blank,api=" + this.f11536d + ",v=" + this.f11537e);
                        }
                        if (d.a(this.f11534b)) {
                            this.f11534b = f.c.j.a.ERRCODE_JSONDATA_BLANK;
                        }
                        if (d.a(this.f11535c)) {
                            this.f11535c = f.c.j.a.ERRMSG_JSONDATA_BLANK;
                        }
                        this.f11533a = true;
                        return;
                    }
                    String str = new String(this.f11541i);
                    if (e.a(e.a.DebugEnable)) {
                        e.a(q, "[parseJsonByte]MtopResponse bytedata : " + str);
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.f11536d == null) {
                        this.f11536d = jSONObject.getString("api");
                    }
                    if (this.f11537e == null) {
                        this.f11537e = jSONObject.getString("v");
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray("ret");
                    int length = jSONArray.length();
                    this.f11538f = new String[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        this.f11538f[i2] = jSONArray.getString(i2);
                    }
                    if (length > 0) {
                        String str2 = this.f11538f[0];
                        if (d.c(str2) && (split = str2.split(r)) != null && split.length > 1) {
                            if (d.a(this.f11534b)) {
                                this.f11534b = split[0];
                            }
                            if (d.a(this.f11535c)) {
                                this.f11535c = split[1];
                            }
                        }
                    }
                    this.f11539g = jSONObject.optJSONObject("data");
                    this.f11533a = true;
                }
            }
        }
    }

    public String a() {
        if (this.f11536d == null && !this.f11533a) {
            B();
        }
        return this.f11536d;
    }

    public void b(String str) {
        this.f11534b = str;
    }

    public void c(String str) {
        this.f11535c = str;
    }

    public void d(String str) {
        this.f11537e = str;
    }

    public String e() {
        if (d.a(this.f11536d) || d.a(this.f11537e)) {
            return null;
        }
        return d.b(this.f11536d, this.f11537e);
    }

    public Map<String, List<String>> f() {
        return this.f11542j;
    }

    public String g() {
        return this.n;
    }

    public g h() {
        return this.l;
    }

    public int i() {
        return this.f11543k;
    }

    public String j() {
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.f11536d);
            sb.append(",v=");
            sb.append(this.f11537e);
            sb.append(",retCode=");
            sb.append(this.f11534b);
            sb.append(",retMsg=");
            sb.append(this.f11535c);
            sb.append(",mappingCode=");
            sb.append(this.n);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.o);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.f11538f));
            sb.append(",responseCode=");
            sb.append(this.f11543k);
            sb.append(",headerFields=");
            sb.append(this.f11542j);
            sb.append("]");
            return sb.toString();
        } catch (Throwable unused) {
            if (e.a(e.a.ErrorEnable)) {
                e.b(q, "[getResponseLog]MtopResponse get log error, api=" + this.f11536d + ",v=" + this.f11537e);
            }
            return super.toString();
        }
    }

    @Deprecated
    public String[] k() {
        if (this.f11538f == null && !this.f11533a) {
            B();
        }
        return this.f11538f;
    }

    public String l() {
        return this.f11534b;
    }

    public String m() {
        if (this.f11535c == null && !this.f11533a) {
            B();
        }
        return this.f11535c;
    }

    public a n() {
        return this.m;
    }

    public String o() {
        if (this.f11537e == null && !this.f11533a) {
            B();
        }
        return this.f11537e;
    }

    public boolean p() {
        return f.c.j.a.d(l());
    }

    public boolean q() {
        return 420 == this.f11543k && f.c.j.a.ERRCODE_FAIL_SYS_REQUEST_QUEUED.equalsIgnoreCase(l());
    }

    public boolean r() {
        return 420 == this.f11543k || f.c.j.a.e(l());
    }

    public boolean s() {
        return f.c.j.a.m(l()) && b() != null;
    }

    public boolean t() {
        return f.c.j.a.f(l());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.f11536d);
            sb.append(",v=");
            sb.append(this.f11537e);
            sb.append(",retCode=");
            sb.append(this.f11534b);
            sb.append(",retMsg=");
            sb.append(this.f11535c);
            sb.append(",mappingCode=");
            sb.append(this.n);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.o);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.f11538f));
            sb.append(",data=");
            sb.append(this.f11539g);
            sb.append(",responseCode=");
            sb.append(this.f11543k);
            sb.append(",headerFields=");
            sb.append(this.f11542j);
            sb.append(",bytedata=");
            sb.append(this.f11541i == null ? null : new String(this.f11541i));
            sb.append("]");
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return super.toString();
        }
    }

    @Deprecated
    public boolean u() {
        return f.c.j.a.g(l());
    }

    public boolean v() {
        return f.c.j.a.h(l());
    }

    public boolean w() {
        return f.c.j.a.i(l());
    }

    public boolean x() {
        return f.c.j.a.j(l());
    }

    public boolean y() {
        return f.c.j.a.k(l());
    }

    public boolean z() {
        return f.c.j.a.l(l());
    }

    @Deprecated
    public void b(byte[] bArr) {
        this.f11540h = bArr;
    }

    @Deprecated
    public byte[] c() {
        return this.f11540h;
    }

    public JSONObject d() {
        if (this.f11539g == null && !this.f11533a) {
            B();
        }
        return this.f11539g;
    }

    public byte[] b() {
        return this.f11541i;
    }

    public i(String str, String str2) {
        this.f11534b = str;
        this.f11535c = str2;
    }

    public void a(String str) {
        this.f11536d = str;
    }

    @Deprecated
    public void a(String[] strArr) {
        this.f11538f = strArr;
    }

    public void a(JSONObject jSONObject) {
        this.f11539g = jSONObject;
    }

    public void a(byte[] bArr) {
        this.f11541i = bArr;
    }

    public void a(Map<String, List<String>> map) {
        this.f11542j = map;
    }

    public i(String str, String str2, String str3, String str4) {
        this.f11536d = str;
        this.f11537e = str2;
        this.f11534b = str3;
        this.f11535c = str4;
    }

    public void a(int i2) {
        this.f11543k = i2;
    }

    public void a(g gVar) {
        this.l = gVar;
    }

    public void a(a aVar) {
        this.m = aVar;
    }
}
