package d.l.c;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class s1 {

    /* renamed from: a  reason: collision with root package name */
    private int f10808a;

    /* renamed from: b  reason: collision with root package name */
    private long f10809b;

    /* renamed from: c  reason: collision with root package name */
    private long f10810c;

    /* renamed from: d  reason: collision with root package name */
    private String f10811d;

    /* renamed from: e  reason: collision with root package name */
    private long f10812e;

    public s1() {
        this(0, 0L, 0L, null);
    }

    public s1(int i2, long j2, long j3, Exception exc) {
        this.f10808a = i2;
        this.f10809b = j2;
        this.f10812e = j3;
        this.f10810c = System.currentTimeMillis();
        if (exc != null) {
            this.f10811d = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.f10808a;
    }

    public s1 a(JSONObject jSONObject) {
        this.f10809b = jSONObject.getLong("cost");
        this.f10812e = jSONObject.getLong("size");
        this.f10810c = jSONObject.getLong("ts");
        this.f10808a = jSONObject.getInt("wt");
        this.f10811d = jSONObject.optString("expt");
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public JSONObject m5896a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f10809b);
        jSONObject.put("size", this.f10812e);
        jSONObject.put("ts", this.f10810c);
        jSONObject.put("wt", this.f10808a);
        jSONObject.put("expt", this.f10811d);
        return jSONObject;
    }
}
