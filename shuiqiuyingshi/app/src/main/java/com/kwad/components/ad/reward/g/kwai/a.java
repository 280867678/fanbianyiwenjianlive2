package com.kwad.components.ad.reward.g.kwai;

import com.kwad.components.ad.reward.g.c;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.utils.r;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.g.a {
    private b c = new b();
    private final C0253a d = new C0253a(d.R());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.ad.reward.g.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0253a extends com.kwad.components.ad.reward.g.b {
        public C0253a(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.f1948a = String.format("进阶奖励：浏览详情页 %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.f1949b = String.format("进阶奖励：浏览详情页 %ss", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends com.kwad.components.ad.reward.g.b {
        public b() {
            this.f1948a = "基础奖励：观看视频";
            this.f1949b = "基础奖励：需再观看%ss视频";
        }
    }

    private void k() {
        if (this.d.g()) {
            c();
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final List<c> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.c);
        arrayList.add(this.d);
        return arrayList;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final int b() {
        int i = 0;
        for (c cVar : a()) {
            if (!cVar.g()) {
                i++;
            }
        }
        return i;
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.components.ad.reward.g.c
    public final boolean g() {
        return this.d.g();
    }

    public final void h() {
        com.kwad.sdk.core.d.b.a("LandPageOpenTask", "markWatchVideoCompleted");
        this.c.c();
        k();
    }

    public final void i() {
        com.kwad.sdk.core.d.b.a("LandPageOpenTask", "markOpenNsCompleted");
        this.d.c();
        k();
    }

    public final boolean j() {
        return this.c.g();
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        try {
            this.c.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.d.parseJson(jSONObject.optJSONObject("mOpenNsTask"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "mWatchVideoTask", this.c);
        r.a(jSONObject, "mOpenNsTask", this.d);
        return jSONObject;
    }
}
