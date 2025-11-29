package d.k.a.b.b.c;

import a.b.a.g0;
import d.k.a.a.a.c.d;
import org.json.JSONObject;

/* compiled from: NativeDownloadModel.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private long f9734a;

    /* renamed from: b  reason: collision with root package name */
    private long f9735b;

    /* renamed from: c  reason: collision with root package name */
    private String f9736c;

    /* renamed from: d  reason: collision with root package name */
    private int f9737d;

    /* renamed from: e  reason: collision with root package name */
    private String f9738e;

    /* renamed from: f  reason: collision with root package name */
    private int f9739f;

    /* renamed from: g  reason: collision with root package name */
    private String f9740g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9741h;

    /* renamed from: i  reason: collision with root package name */
    private long f9742i;

    /* renamed from: j  reason: collision with root package name */
    private JSONObject f9743j;

    /* renamed from: k  reason: collision with root package name */
    private long f9744k;
    private boolean l;

    public a() {
        this.f9737d = 1;
        this.f9741h = true;
    }

    public long a() {
        return this.f9734a;
    }

    public long b() {
        return this.f9735b;
    }

    public int c() {
        return this.f9737d;
    }

    public String d() {
        return this.f9738e;
    }

    public long e() {
        return this.f9742i;
    }

    public String f() {
        return this.f9736c;
    }

    public boolean g() {
        return this.f9741h;
    }

    public JSONObject h() {
        return this.f9743j;
    }

    public int i() {
        return this.f9739f;
    }

    public String j() {
        return this.f9740g;
    }

    public long k() {
        return this.f9744k;
    }

    public boolean l() {
        return this.l;
    }

    public JSONObject m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mId", this.f9734a);
            jSONObject.put("mExtValue", this.f9735b);
            jSONObject.put("mLogExtra", this.f9736c);
            jSONObject.put("mDownloadStatus", this.f9737d);
            jSONObject.put("mPackageName", this.f9738e);
            jSONObject.put("mIsAd", this.f9741h);
            jSONObject.put("mTimeStamp", this.f9742i);
            jSONObject.put("mExtras", this.f9743j);
            jSONObject.put("mVersionCode", this.f9739f);
            jSONObject.put("mVersionName", this.f9740g);
            jSONObject.put("mDownloadId", this.f9744k);
            jSONObject.put("mIsV3Event", this.l);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public void a(long j2) {
        this.f9734a = j2;
    }

    public void b(long j2) {
        this.f9735b = j2;
    }

    public void c(long j2) {
        this.f9742i = j2;
    }

    public void d(long j2) {
        this.f9744k = j2;
    }

    public void a(int i2) {
        this.f9737d = i2;
    }

    public void b(String str) {
        this.f9736c = str;
    }

    public void c(String str) {
        this.f9740g = str;
    }

    public a(@g0 d dVar, boolean z, long j2) {
        this.f9737d = 1;
        this.f9741h = true;
        this.f9734a = dVar.b();
        this.f9735b = dVar.c();
        this.f9736c = dVar.o();
        this.f9738e = dVar.p();
        this.f9742i = System.currentTimeMillis();
        this.f9743j = dVar.s();
        this.f9741h = dVar.n();
        this.f9739f = dVar.l();
        this.f9740g = dVar.m();
        this.f9744k = j2;
        this.l = z;
    }

    public void a(String str) {
        this.f9738e = str;
    }

    public void b(int i2) {
        this.f9739f = i2;
    }

    public void a(boolean z) {
        this.f9741h = z;
    }

    public void b(boolean z) {
        this.l = z;
    }

    public static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        try {
            aVar.a(d.k.a.a.a.e.a.a(jSONObject, "mId"));
            aVar.b(d.k.a.a.a.e.a.a(jSONObject, "mExtValue"));
            aVar.b(jSONObject.optString("mLogExtra"));
            aVar.a(jSONObject.optInt("mDownloadStatus"));
            aVar.a(jSONObject.optString("mPackageName"));
            aVar.a(jSONObject.optBoolean("mIsAd"));
            aVar.c(d.k.a.a.a.e.a.a(jSONObject, "mTimeStamp"));
            aVar.b(jSONObject.optInt("mVersionCode"));
            aVar.c(jSONObject.optString("mVersionName"));
            aVar.d(d.k.a.a.a.e.a.a(jSONObject, "mDownloadId"));
            aVar.b(jSONObject.getBoolean("mIsV3Event"));
            try {
                aVar.a(jSONObject.optJSONObject("mExtras"));
            } catch (Exception unused) {
                aVar.a((JSONObject) null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return aVar;
    }

    public void a(JSONObject jSONObject) {
        this.f9743j = jSONObject;
    }

    public static JSONObject a(a aVar) {
        if (aVar == null || aVar.h() == null) {
            return new JSONObject();
        }
        return aVar.h();
    }
}
