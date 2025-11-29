package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gz extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final bd f2185a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2186b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2187c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2188d;

    /* renamed from: e  reason: collision with root package name */
    public final bc f2189e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2190f;

    public gz(ba baVar) {
        this.f2185a = baVar.f1574a;
        this.f2186b = baVar.f1575b;
        this.f2187c = baVar.f1576c;
        this.f2188d = baVar.f1577d;
        this.f2189e = baVar.f1578e;
        this.f2190f = baVar.f1579f;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.session.timestamp", this.f2186b);
        a2.put("fl.initial.timestamp", this.f2187c);
        a2.put("fl.continue.session.millis", this.f2188d);
        a2.put("fl.session.state", this.f2185a.f1607d);
        a2.put("fl.session.event", this.f2189e.name());
        a2.put("fl.session.manual", this.f2190f);
        return a2;
    }
}
