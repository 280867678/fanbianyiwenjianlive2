package com.flurry.sdk;

import android.support.annotation.NonNull;
import com.flurry.sdk.ac;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jj extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2260a = 3;

    /* renamed from: b  reason: collision with root package name */
    public final int f2261b = TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02;

    /* renamed from: c  reason: collision with root package name */
    public final String f2262c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2263d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2264e;

    /* renamed from: f  reason: collision with root package name */
    public final ac.a f2265f;

    public jj(@NonNull String str, int i2, boolean z, @NonNull ac.a aVar) {
        this.f2262c = str;
        this.f2263d = i2;
        this.f2264e = z;
        this.f2265f = aVar;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.agent.version", this.f2261b);
        a2.put("fl.agent.platform", this.f2260a);
        a2.put("fl.apikey", this.f2262c);
        a2.put("fl.agent.report.key", this.f2263d);
        a2.put("fl.background.session.metrics", this.f2264e);
        a2.put("fl.play.service.availability", this.f2265f.f1432i);
        return a2;
    }
}
