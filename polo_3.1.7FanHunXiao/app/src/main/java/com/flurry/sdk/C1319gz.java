package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gz */
/* loaded from: classes.dex */
public final class C1319gz extends AbstractC1393jm {

    /* renamed from: a */
    public final EnumC1049bd f3005a;

    /* renamed from: b */
    public final long f3006b;

    /* renamed from: c */
    public final long f3007c;

    /* renamed from: d */
    public final long f3008d;

    /* renamed from: e */
    public final EnumC1048bc f3009e;

    /* renamed from: f */
    public final boolean f3010f;

    public C1319gz(C1039ba baVar) {
        this.f3005a = baVar.f2342a;
        this.f3006b = baVar.f2343b;
        this.f3007c = baVar.f2344c;
        this.f3008d = baVar.f2345d;
        this.f3009e = baVar.f2346e;
        this.f3010f = baVar.f2347f;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.session.timestamp", this.f3006b);
        a.put("fl.initial.timestamp", this.f3007c);
        a.put("fl.continue.session.millis", this.f3008d);
        a.put("fl.session.state", this.f3005a.f2375d);
        a.put("fl.session.event", this.f3009e.name());
        a.put("fl.session.manual", this.f3010f);
        return a;
    }
}
