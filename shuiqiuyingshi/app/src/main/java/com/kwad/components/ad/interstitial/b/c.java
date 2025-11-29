package com.kwad.components.ad.interstitial.b;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.video.a;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.y;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends com.kwad.sdk.mvp.a {

    /* renamed from: a  reason: collision with root package name */
    public AdTemplate f1682a;

    /* renamed from: b  reason: collision with root package name */
    public KsInterstitialAd.AdInteractionListener f1683b;
    public Dialog c;
    public com.kwad.components.core.c.a.b d;
    public com.kwad.components.ad.interstitial.widget.f e;
    public boolean f;
    public boolean g;
    public boolean h;
    public a i;
    public KsAdVideoPlayConfig j;
    public com.kwad.sdk.core.video.videoview.a l;
    private Handler p = new Handler(Looper.getMainLooper());
    public volatile boolean m = false;
    public int n = -1;
    public List<a.b> k = new CopyOnWriteArrayList();
    private List<AbstractC0240c> o = new CopyOnWriteArrayList();

    /* renamed from: com.kwad.components.ad.interstitial.b.c$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass4 implements ImageLoadingListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f1689a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f1690b;

        AnonymousClass4(Context context, View view) {
            this.f1689a = context;
            this.f1690b = view;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
            return false;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingCancelled(String str, View view) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, final DecodedResult decodedResult) {
            com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.ad.interstitial.b.c.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmap = decodedResult.mBitmap;
                    com.kwad.sdk.core.d.b.a("InterstitialCallerContext", "onLoadingComplete before blur");
                    Bitmap stackBlur = BlurUtils.stackBlur(bitmap, 50, false);
                    com.kwad.sdk.core.d.b.a("InterstitialCallerContext", "onLoadingComplete after blur");
                    float dimension = AnonymousClass4.this.f1689a.getResources().getDimension(R.dimen.ksad_interstitial_icon_radius);
                    final RoundedBitmapDrawable create = RoundedBitmapDrawableFactory.create(AnonymousClass4.this.f1689a.getResources(), stackBlur);
                    create.setCornerRadius(dimension);
                    AnonymousClass4.this.f1690b.post(new Runnable() { // from class: com.kwad.components.ad.interstitial.b.c.4.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass4.this.f1690b.setBackground(create);
                        }
                    });
                }
            });
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingStarted(String str, View view) {
        }
    }

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public double f1695a;

        /* renamed from: b  reason: collision with root package name */
        private final Context f1696b;
        private int c;
        private boolean d;
        private int e;
        private boolean f;
        private y.a g;

        public b(Context context) {
            this.f1696b = context;
        }

        public final Context a() {
            return this.f1696b;
        }

        public final b a(double d) {
            this.f1695a = d;
            return this;
        }

        public final b a(int i) {
            this.c = i;
            return this;
        }

        public final b a(y.a aVar) {
            this.g = aVar;
            return this;
        }

        public final b a(boolean z) {
            this.d = z;
            return this;
        }

        public final int b() {
            return this.c;
        }

        public final b b(int i) {
            this.e = i;
            return this;
        }

        public final b b(boolean z) {
            this.f = true;
            return this;
        }

        public final boolean c() {
            return this.d;
        }

        public final boolean d() {
            return this.f;
        }

        public final int e() {
            return this.e;
        }

        public final y.a f() {
            return this.g;
        }

        public final double g() {
            return this.f1695a;
        }
    }

    /* renamed from: com.kwad.components.ad.interstitial.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    interface AbstractC0240c {
        void a();
    }

    private static long a(com.kwad.sdk.core.video.videoview.a aVar) {
        if (aVar == null) {
            return -1L;
        }
        return aVar.getCurrentPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        KsInterstitialAd.AdInteractionListener adInteractionListener;
        com.kwad.sdk.core.report.a.a(this.f1682a, new com.kwad.sdk.core.report.f().e(i).a(i2).a(), (JSONObject) null);
        if (!this.h && (adInteractionListener = this.f1683b) != null) {
            adInteractionListener.onAdClicked();
        }
        this.f = true;
        if (!this.h) {
            c();
        }
    }

    public static boolean a(Context context, AdInfo adInfo) {
        return com.kwad.sdk.core.response.a.a.R(adInfo) && !ae.e(context);
    }

    private static int b(com.kwad.sdk.core.video.videoview.a aVar) {
        if (aVar == null) {
            return -1;
        }
        long duration = aVar.getDuration();
        long currentPosition = aVar.getCurrentPosition();
        if (duration == 0) {
            return -1;
        }
        return Math.round((((float) currentPosition) / ((float) duration)) * 100.0f);
    }

    @Override // com.kwad.sdk.mvp.a
    public final void a() {
        this.p.removeCallbacksAndMessages(null);
        this.k.clear();
        this.o.clear();
    }

    public final void a(Context context, final int i, int i2, int i3) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(context).a(this.f1682a).a(this.d).a(false).a(2).a(new a.b() { // from class: com.kwad.components.ad.interstitial.b.c.3
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                c.this.a(r2, i);
            }
        }));
    }

    public final void a(Context context, AdInfo adInfo, AdTemplate adTemplate, View view) {
        if (view == null) {
            return;
        }
        String a2 = com.kwad.sdk.core.response.a.a.ae(adInfo).a();
        if (at.a(a2)) {
            return;
        }
        KSImageLoader.loadImage(a2, adTemplate, KSImageLoader.IMGOPTION_NORMAL, new AnonymousClass4(context, view));
    }

    public final void a(Context context, AdTemplate adTemplate) {
        if (this.m) {
            return;
        }
        com.kwad.components.core.page.a.a(context, adTemplate);
        this.m = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(final b bVar) {
        boolean z = true;
        if (bVar.b() != 1) {
            z = false;
        }
        if ((com.kwad.components.ad.interstitial.kwai.b.d() || z || bVar.d()) && com.kwad.components.core.c.a.a.a(new a.C0278a(bVar.a()).a(this.f1682a).a(this.d).a(z).a(bVar.b()).a(new a.b() { // from class: com.kwad.components.ad.interstitial.b.c.1
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                c.this.b(bVar);
            }
        })) == 0 && this.c != null && com.kwad.components.ad.interstitial.kwai.b.g()) {
            this.p.postDelayed(new Runnable() { // from class: com.kwad.components.ad.interstitial.b.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.c.dismiss();
                }
            }, 500L);
        }
    }

    public final void a(AbstractC0240c abstractC0240c) {
        this.o.add(abstractC0240c);
    }

    public final void a(a.b bVar) {
        if (!this.k.contains(bVar)) {
            this.k.add(bVar);
        }
    }

    public final void a(boolean z, com.kwad.sdk.core.video.videoview.a aVar) {
        com.kwad.sdk.core.report.a.a(this.f1682a, z ? 14 : 1, a(aVar), b(aVar), null);
    }

    public final boolean a(Context context) {
        AdTemplate adTemplate = this.f1682a;
        if (adTemplate == null || context == null) {
            com.kwad.sdk.core.d.b.d("InterstitialCallerContext", "isPlayable illegal params: " + this.f1682a + ", context: " + context);
            return false;
        }
        return com.kwad.sdk.core.response.a.a.ar(com.kwad.sdk.core.response.a.d.i(adTemplate));
    }

    public final void b() {
        List<AbstractC0240c> list = this.o;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (AbstractC0240c abstractC0240c : this.o) {
            if (abstractC0240c != null) {
                abstractC0240c.a();
            }
        }
    }

    public final void b(b bVar) {
        KsInterstitialAd.AdInteractionListener adInteractionListener;
        com.kwad.sdk.core.report.f fVar = new com.kwad.sdk.core.report.f();
        fVar.a(bVar.f());
        if (!bVar.c() && !bVar.f) {
            bVar.b(153);
        }
        com.kwad.sdk.core.report.a.a(this.f1682a, new com.kwad.sdk.core.report.f().a(bVar.e()).a(bVar.f()).a(bVar.g()), (JSONObject) null);
        com.kwad.sdk.core.video.videoview.a aVar = this.l;
        if (aVar != null) {
            long a2 = a(aVar);
            int b2 = b(this.l);
            fVar.a(a2);
            fVar.f(b2);
        }
        if (!this.h && (adInteractionListener = this.f1683b) != null) {
            adInteractionListener.onAdClicked();
        }
        this.f = true;
        if (!this.h) {
            c();
        }
    }

    public final void b(a.b bVar) {
        this.k.remove(bVar);
    }

    public final void c() {
        a aVar = this.i;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final boolean d() {
        com.kwad.components.ad.interstitial.widget.f fVar = this.e;
        boolean z = fVar == null || fVar.getParent() == null;
        com.kwad.sdk.core.d.b.a("InterstitialCallerContext", "isH5Interstitial :" + z);
        return z;
    }
}
