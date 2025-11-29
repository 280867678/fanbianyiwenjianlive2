package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.o;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.at;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h extends com.kwad.sdk.mvp.a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2432a;

    /* renamed from: b  reason: collision with root package name */
    public KsVideoPlayConfig f2433b;
    public AdTemplate c;
    public AdBaseFrameLayout d;
    public com.kwad.components.ad.splashscreen.c.a e;
    public com.kwad.components.core.c.a.b f;
    public KsScene g;
    public com.kwad.sdk.core.g.a h;
    private KsSplashScreenAd.SplashScreenAdInteractionListener i;
    private List<g> j = new CopyOnWriteArrayList();
    private String k;
    private boolean l;

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.sdk.core.report.f fVar);
    }

    private static boolean i() {
        com.kwad.sdk.components.c.a(DevelopMangerComponents.class);
        return false;
    }

    private void j() {
        for (g gVar : this.j) {
            gVar.e();
        }
    }

    @Override // com.kwad.sdk.mvp.a
    public final void a() {
        com.kwad.components.ad.splashscreen.c.a aVar = this.e;
        if (aVar != null) {
            if (this.k != null) {
                aVar.i();
            } else {
                aVar.h();
            }
        }
    }

    public final void a(int i, String str) {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.i;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowError(0, str);
        }
        j();
    }

    public final void a(Context context, int i, int i2) {
        a(context, i, i2, null);
    }

    public final void a(Context context, final int i, int i2, final a aVar) {
        final AdInfo i3 = com.kwad.sdk.core.response.a.d.i(this.c);
        com.kwad.components.core.c.a.a.a(new a.C0278a(context).a(this.c).a(this.f).a(i2).a(false).a(new a.b() { // from class: com.kwad.components.ad.splashscreen.h.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                String d;
                if (h.this.i != null) {
                    h.this.i.onAdClicked();
                }
                if (!com.kwad.sdk.core.response.a.a.I(i3) && (d = h.this.d()) != null) {
                    h.this.f2432a = true;
                    h.this.c.mMiniWindowId = d;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (h.this.e != null) {
                        jSONObject.put("duration", h.this.e.e());
                    }
                } catch (JSONException e) {
                    com.kwad.sdk.core.d.b.a(e);
                }
                com.kwad.sdk.core.report.f a2 = new com.kwad.sdk.core.report.f().a(i).a(h.this.d.getTouchCoords());
                com.kwad.sdk.core.report.a.a(h.this.c, a2, jSONObject);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(a2);
                }
            }
        }));
    }

    public final void a(g gVar) {
        this.j.add(gVar);
    }

    public final void a(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.i = splashScreenAdInteractionListener;
    }

    public final void b(g gVar) {
        this.j.remove(gVar);
    }

    public final boolean b() {
        if (i()) {
            return false;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.c);
        boolean W = com.kwad.sdk.core.response.a.a.W(i);
        KsScene ksScene = this.g;
        return W && (ksScene instanceof SceneImpl ? ((SceneImpl) ksScene).needShowMiniWindow : false) && com.kwad.sdk.core.response.a.a.c(i) > 5;
    }

    public final String c() {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.c);
        boolean b2 = b();
        String b3 = com.kwad.sdk.core.response.a.a.b(i);
        if (!b2 || at.a(b3)) {
            return null;
        }
        return String.valueOf(b3.hashCode());
    }

    public final String d() {
        if (this.l) {
            return this.k;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.c);
        boolean b2 = b();
        String b3 = com.kwad.sdk.core.response.a.a.b(i);
        if (!b2 || at.a(b3) || this.e == null) {
            return null;
        }
        String c = c();
        final ImageView imageView = (ImageView) this.d.findViewById(R.id.ksad_splash_foreground);
        Bitmap createBitmap = Bitmap.createBitmap(this.d.getWidth(), this.d.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Bitmap bitmap = this.e.c().getBitmap();
        imageView.setVisibility(0);
        imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmap));
        this.d.invalidate();
        this.d.draw(canvas);
        this.e.f2419a = createBitmap;
        SplashPlayModuleCache.a().a(c, this.e);
        this.k = c;
        this.l = true;
        imageView.post(new o(new Runnable() { // from class: com.kwad.components.ad.splashscreen.h.1
            @Override // java.lang.Runnable
            public final void run() {
                imageView.setVisibility(4);
            }
        }));
        return c;
    }

    public final void e() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.i;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdClicked();
        }
    }

    public final void f() {
        com.kwad.components.ad.splashscreen.monitor.a.a().a(this.c, SystemClock.elapsedRealtime() - this.c.showStartTime);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.i;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
    }

    public final void g() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.i;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
        j();
    }

    public final void h() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.i;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onSkippedAd();
        }
        j();
    }
}
