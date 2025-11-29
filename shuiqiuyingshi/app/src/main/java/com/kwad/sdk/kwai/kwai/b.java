package com.kwad.sdk.kwai.kwai;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.af;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.g;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static b f3642a;

    /* renamed from: b  reason: collision with root package name */
    private c f3643b;
    private final Map<String, Integer> c = new HashMap();
    private final Map<String, Integer> d = new HashMap();
    private final Stack<AdTemplate> e = new Stack<>();

    private b() {
    }

    public static b a() {
        if (f3642a == null) {
            synchronized (b.class) {
                if (f3642a == null) {
                    f3642a = new b();
                }
            }
        }
        return f3642a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final AdTemplate adTemplate, final boolean z) {
        az.a(new Runnable() { // from class: com.kwad.sdk.kwai.kwai.b.3
            @Override // java.lang.Runnable
            public final void run() {
                int r = d.r();
                boolean z2 = z;
                if (!z2 || r != 2) {
                    b.this.a(adTemplate, z2, r);
                } else {
                    b.this.f(adTemplate);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdTemplate adTemplate, boolean z, int i) {
        if (this.f3643b != null || com.kwad.components.core.c.kwai.b.a()) {
            return;
        }
        boolean z2 = true;
        if (!z || i != 1) {
            z2 = false;
        }
        a(adTemplate, z, z2);
    }

    private void a(AdTemplate adTemplate, boolean z, boolean z2) {
        Context a2;
        Context wrapContextIfNeed;
        com.kwad.sdk.core.lifecycle.a.c();
        Activity e = com.kwad.sdk.core.lifecycle.a.e();
        if (e == null || (a2 = ((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a()) == null || (wrapContextIfNeed = Wrapper.wrapContextIfNeed(a2)) == null) {
            return;
        }
        c cVar = new c(wrapContextIfNeed, adTemplate, z, z2);
        View findViewById = e.getWindow().getDecorView().findViewById(16908290);
        if (!(findViewById instanceof FrameLayout)) {
            return;
        }
        cVar.a((FrameLayout) findViewById);
        this.f3643b = cVar;
        b(adTemplate, z);
    }

    private static void a(Map<String, Integer> map, String str) {
        map.put(str, map.containsKey(str) ? Integer.valueOf(map.get(str).intValue() + 1) : 1);
    }

    private void b(AdTemplate adTemplate, boolean z) {
        String valueOf = String.valueOf(com.kwad.sdk.core.response.a.d.t(adTemplate));
        if (z) {
            a(this.c, valueOf);
            com.kwad.sdk.core.report.a.c(adTemplate, 92, (JSONObject) null);
            return;
        }
        com.kwad.sdk.core.report.a.d(adTemplate, 93, null);
        a(this.d, valueOf);
    }

    private static boolean e(AdTemplate adTemplate) {
        String a2;
        if (adTemplate == null) {
            return false;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        Context context = KsAdSDKImpl.get().getContext();
        if (context == null || af.a(context, com.kwad.sdk.core.response.a.a.C(i)) || (a2 = com.kwad.sdk.core.download.a.a(i)) == null || TextUtils.isEmpty(a2)) {
            return false;
        }
        return new File(a2).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(AdTemplate adTemplate) {
        if (a.b()) {
            return;
        }
        com.kwad.sdk.core.lifecycle.a.c();
        Activity e = com.kwad.sdk.core.lifecycle.a.e();
        if (e == null || !a.a(e, adTemplate, null, null)) {
            return;
        }
        b(adTemplate, true);
    }

    public final void a(AdTemplate adTemplate) {
        if (e(adTemplate)) {
            this.e.add(adTemplate);
        }
    }

    public final AdTemplate b() {
        AdTemplate adTemplate = null;
        while (!this.e.isEmpty()) {
            AdTemplate pop = this.e.pop();
            if (e(pop)) {
                adTemplate = pop;
            }
        }
        if (adTemplate != null) {
            this.e.add(0, adTemplate);
        }
        return adTemplate;
    }

    public final void b(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        this.e.remove(adTemplate);
    }

    public final void c() {
        this.f3643b = null;
    }

    public final void c(final AdTemplate adTemplate) {
        int q = d.q();
        if (adTemplate == null || q <= 0) {
            return;
        }
        final AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (adTemplate.mAdScene.getAdStyle() == 0) {
            return;
        }
        String valueOf = String.valueOf(com.kwad.sdk.core.response.a.d.t(adTemplate));
        int i2 = 0;
        if (this.c.containsKey(valueOf)) {
            i2 = this.c.get(valueOf).intValue();
            this.c.put(valueOf, Integer.valueOf(i2));
        }
        if (i2 > 0) {
            return;
        }
        g.a(new Runnable() { // from class: com.kwad.sdk.kwai.kwai.b.1
            @Override // java.lang.Runnable
            public final void run() {
                if (i.status == 12 || i.status == 10) {
                    return;
                }
                b.this.a(adTemplate, true);
            }
        }, q, TimeUnit.SECONDS);
    }

    public final void d() {
        a.c();
        c cVar = this.f3643b;
        if (cVar != null) {
            cVar.a();
            this.f3643b = null;
        }
    }

    public final void d(final AdTemplate adTemplate) {
        int F = d.F();
        if (F < 0) {
            return;
        }
        final AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        String valueOf = String.valueOf(i.adBaseInfo.creativeId);
        int i2 = 0;
        if (this.d.containsKey(valueOf)) {
            i2 = this.d.get(valueOf).intValue();
            this.d.put(valueOf, Integer.valueOf(i2));
        }
        if (i2 > 0) {
            return;
        }
        g.a(new Runnable() { // from class: com.kwad.sdk.kwai.kwai.b.2
            @Override // java.lang.Runnable
            public final void run() {
                boolean z = true;
                if (af.b(KsAdSDK.getContext(), com.kwad.sdk.core.response.a.a.C(i)) != 1) {
                    z = false;
                }
                if (!z) {
                    b.this.a(adTemplate, false);
                }
            }
        }, F, TimeUnit.SECONDS);
    }
}
