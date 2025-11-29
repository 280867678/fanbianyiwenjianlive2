package d.l.c;

import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h1 {

    /* renamed from: a  reason: collision with root package name */
    public long f10264a;

    /* renamed from: b  reason: collision with root package name */
    public int f10265b;

    /* renamed from: c  reason: collision with root package name */
    public String f10266c;

    /* renamed from: d  reason: collision with root package name */
    public int f10267d;

    /* renamed from: e  reason: collision with root package name */
    public int f10268e;

    /* renamed from: f  reason: collision with root package name */
    public long f10269f;

    /* renamed from: g  reason: collision with root package name */
    public int f10270g;

    /* renamed from: h  reason: collision with root package name */
    public int f10271h;

    /* renamed from: i  reason: collision with root package name */
    private String f10272i;

    public h1() {
    }

    public h1(h1 h1Var) {
        this.f10264a = h1Var.f10264a;
        this.f10265b = h1Var.f10265b;
        this.f10266c = h1Var.f10266c;
        this.f10267d = h1Var.f10267d;
        this.f10268e = h1Var.f10268e;
        this.f10269f = h1Var.f10269f;
        this.f10270g = h1Var.f10270g;
        this.f10272i = h1Var.f10272i;
        this.f10271h = h1Var.f10271h;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putLong("id", this.f10264a);
        bundle.putInt("showType", this.f10265b);
        bundle.putInt("nonsense", this.f10267d);
        bundle.putInt("receiveUpperBound", this.f10268e);
        bundle.putLong("lastShowTime", this.f10269f);
        bundle.putInt("multi", this.f10271h);
        return bundle;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5713a() {
        return this.f10272i;
    }

    public void a(String str) {
        this.f10272i = str;
    }

    public void a(JSONObject jSONObject) {
        this.f10264a = jSONObject.optLong("id");
        this.f10265b = jSONObject.optInt("showType");
        this.f10267d = jSONObject.optInt("nonsense");
        this.f10268e = jSONObject.optInt("receiveUpperBound");
        this.f10269f = jSONObject.optLong("lastShowTime");
        this.f10271h = jSONObject.optInt("multi");
    }

    public String toString() {
        return "";
    }
}
