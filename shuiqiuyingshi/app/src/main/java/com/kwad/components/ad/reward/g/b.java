package com.kwad.components.ad.reward.g;

import com.kwad.sdk.utils.r;
import java.util.Observable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class b extends Observable implements c, com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    protected String f1948a;

    /* renamed from: b  reason: collision with root package name */
    protected String f1949b;
    private boolean c = false;

    private boolean a() {
        return this.c;
    }

    private void b() {
        setChanged();
        notifyObservers(Boolean.valueOf(this.c));
    }

    public final void c() {
        if (!this.c) {
            this.c = true;
            b();
        }
    }

    public final void d() {
        if (this.c) {
            this.c = false;
            b();
        }
    }

    @Override // com.kwad.components.ad.reward.g.c
    public final String e() {
        return this.f1948a;
    }

    @Override // com.kwad.components.ad.reward.g.c
    public final String f() {
        return this.f1949b;
    }

    public boolean g() {
        return a();
    }

    public void parseJson(JSONObject jSONObject) {
        try {
            this.c = jSONObject.optBoolean("selfCompleted");
        } catch (Throwable unused) {
        }
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "selfCompleted", this.c);
        return jSONObject;
    }
}
