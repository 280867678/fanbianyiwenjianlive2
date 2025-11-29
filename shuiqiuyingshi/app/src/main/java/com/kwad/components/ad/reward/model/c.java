package com.kwad.components.ad.reward.model;

import android.content.Intent;
import android.text.TextUtils;
import com.kwad.components.ad.reward.KSRewardVideoActivityProxy;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.r;
import java.io.File;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public int f2075a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f2076b;
    private AdInfo c;
    private KsVideoPlayConfig d;
    private int e = 1;
    private JSONObject f;

    public static c a(Intent intent) {
        AdTemplate adTemplate;
        Serializable serializableExtra = intent.getSerializableExtra("key_video_play_config");
        if (!(serializableExtra instanceof KsVideoPlayConfig)) {
            com.kwad.sdk.core.d.b.e("RewardActivityModel", "data is not instanceof VideoPlayConfigImpl:" + serializableExtra);
            return null;
        }
        KsVideoPlayConfig ksVideoPlayConfig = (KsVideoPlayConfig) serializableExtra;
        int intExtra = intent.getIntExtra(KSRewardVideoActivityProxy.KEY_REWARD_TYPE, 1);
        String stringExtra = intent.getStringExtra("key_template_json");
        try {
            AdTemplate adTemplate2 = new AdTemplate();
            adTemplate2.parseJson(new JSONObject(stringExtra));
            String stringExtra2 = intent.getStringExtra(KSRewardVideoActivityProxy.KEY_TEMPLATE_PLAY_AGAIN);
            if (stringExtra2 != null) {
                adTemplate = new AdTemplate();
                adTemplate.parseJson(new JSONObject(stringExtra2));
            } else {
                adTemplate = null;
            }
            return a(adTemplate2, adTemplate, intExtra, ksVideoPlayConfig);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
            return null;
        }
    }

    private static c a(AdTemplate adTemplate, AdTemplate adTemplate2, int i, KsVideoPlayConfig ksVideoPlayConfig) {
        File b2;
        c cVar = new c();
        AdInfo i2 = d.i(adTemplate);
        String b3 = com.kwad.sdk.core.response.a.a.b(i2);
        if (com.kwad.sdk.core.config.d.J() >= 0 || ((b2 = com.kwad.sdk.core.diskcache.a.a.a().b(b3)) != null && b2.exists())) {
            boolean isShowLandscape = ksVideoPlayConfig.isShowLandscape();
            adTemplate.mInitVoiceStatus = ksVideoPlayConfig.isVideoSoundEnable() ? 2 : 1;
            if (!TextUtils.isEmpty(ksVideoPlayConfig.getShowScene())) {
                JSONObject jSONObject = new JSONObject();
                r.a(jSONObject, "ext_showscene", ksVideoPlayConfig.getShowScene());
                cVar.f = jSONObject;
            }
            cVar.d = ksVideoPlayConfig;
            cVar.f2076b = adTemplate;
            cVar.c = i2;
            cVar.f2075a = isShowLandscape ? 1 : 0;
            cVar.e = i;
            adTemplate.mPlayAgain = adTemplate2;
            return cVar;
        }
        return null;
    }

    public final void a(AdTemplate adTemplate) {
        this.f2076b = adTemplate;
        this.c = d.i(adTemplate);
    }

    public final boolean a() {
        return d.a(d(), com.kwad.components.ad.reward.kwai.b.d(e()));
    }

    public final boolean b() {
        return d.q(d());
    }

    public final boolean c() {
        return d.w(this.f2076b);
    }

    public final AdTemplate d() {
        return this.f2076b;
    }

    public final AdInfo e() {
        return this.c;
    }

    public final KsVideoPlayConfig f() {
        return this.d;
    }

    public final int g() {
        return this.e;
    }

    public final int h() {
        return this.f2075a;
    }

    public final JSONObject i() {
        return this.f;
    }
}
