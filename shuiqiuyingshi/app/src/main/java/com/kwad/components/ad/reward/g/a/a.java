package com.kwad.components.ad.reward.g.a;

import android.content.Context;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.af;
import com.kwad.sdk.utils.r;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.reward.g.a {
    private c c = new c();
    private C0252a d = new C0252a();
    private final b e = new b(com.kwad.components.ad.reward.kwai.b.d());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.ad.reward.g.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0252a extends com.kwad.components.ad.reward.g.b {
        public C0252a() {
            this.f1948a = "安装应用";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends com.kwad.components.ad.reward.g.b {
        public b(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            this.f1948a = String.format("进阶奖励：安装并激活APP %ss", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            this.f1949b = String.format("进阶奖励：安装并激活APP %ss", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c extends com.kwad.components.ad.reward.g.b {
        public c() {
            this.f1948a = "基础奖励：观看视频";
            this.f1949b = "基础奖励：需再观看%ss视频";
        }
    }

    public static void a(a aVar, Context context, AdTemplate adTemplate) {
        if (af.a(context, com.kwad.sdk.core.response.a.a.C(d.i(adTemplate)))) {
            aVar.i();
        } else {
            aVar.m();
        }
    }

    private void m() {
        com.kwad.sdk.core.d.b.a("LaunchAppTask", "markInstallUncompleted");
        this.d.d();
        n();
    }

    private void n() {
        if (this.c.g() && this.d.g() && this.e.g()) {
            c();
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final List<com.kwad.components.ad.reward.g.c> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.c);
        arrayList.add(this.e);
        return arrayList;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final int b() {
        int i = 0;
        for (com.kwad.components.ad.reward.g.c cVar : a()) {
            if (!cVar.g()) {
                i++;
            }
        }
        return i;
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.components.ad.reward.g.c
    public final boolean g() {
        return this.d.g() && this.e.g();
    }

    public final void h() {
        com.kwad.sdk.core.d.b.a("LaunchAppTask", "markWatchVideoCompleted");
        this.c.c();
        n();
    }

    public final void i() {
        com.kwad.sdk.core.d.b.a("LaunchAppTask", "markInstallCompleted");
        this.d.c();
        n();
    }

    public final void j() {
        com.kwad.sdk.core.d.b.a("LaunchAppTask", "markUseAppCompleted");
        this.e.c();
        n();
    }

    public final boolean k() {
        com.kwad.sdk.core.d.b.a("LaunchAppTask", "isInstallCompleted");
        return this.d.g();
    }

    public final boolean l() {
        return this.c.g();
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        try {
            this.c.parseJson(jSONObject.optJSONObject("mWatchVideoTask"));
            this.e.parseJson(jSONObject.optJSONObject("mUseAppTask"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.ad.reward.g.b, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "mWatchVideoTask", this.c);
        r.a(jSONObject, "mInstallAppTask", this.d);
        r.a(jSONObject, "mUseAppTask", this.e);
        return jSONObject;
    }
}
