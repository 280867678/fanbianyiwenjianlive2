package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.sdk.C0979ac;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jj */
/* loaded from: classes.dex */
public final class C1389jj extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3087a = 3;

    /* renamed from: b */
    public final int f3088b = TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02;

    /* renamed from: c */
    public final String f3089c;

    /* renamed from: d */
    public final int f3090d;

    /* renamed from: e */
    public final boolean f3091e;

    /* renamed from: f */
    public final C0979ac.EnumC0984a f3092f;

    public C1389jj(@NonNull String str, int i, boolean z, @NonNull C0979ac.EnumC0984a aVar) {
        this.f3089c = str;
        this.f3090d = i;
        this.f3091e = z;
        this.f3092f = aVar;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.agent.version", this.f3088b);
        a.put("fl.agent.platform", this.f3087a);
        a.put("fl.apikey", this.f3089c);
        a.put("fl.agent.report.key", this.f3090d);
        a.put("fl.background.session.metrics", this.f3091e);
        a.put("fl.play.service.availability", this.f3092f.f2191i);
        return a;
    }
}
