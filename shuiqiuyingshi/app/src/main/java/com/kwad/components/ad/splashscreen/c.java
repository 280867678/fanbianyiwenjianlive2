package com.kwad.components.ad.splashscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.o;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.az;
import com.kwad.sdk.utils.y;
import java.io.PrintStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    private Context f2403a;

    /* renamed from: b */
    private WindowManager f2404b;
    private ImageView c;
    private com.kwad.components.ad.splashscreen.c.a d;
    private KsSplashScreenAd.SplashScreenAdInteractionListener e;
    private ViewGroup f;
    private FrameLayout g;
    private View h;
    private ImageView i;
    private boolean j;
    private long k;
    private boolean l;
    private long m;
    private boolean n;
    private final WindowManager.LayoutParams o = new WindowManager.LayoutParams();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.ad.splashscreen.c$3 */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ Rect f2410a;

        AnonymousClass3(Rect rect) {
            c.this = r1;
            this.f2410a = rect;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.o.x = this.f2410a.left - com.kwad.sdk.b.kwai.a.a(c.this.f2403a, 6.0f);
            c.this.o.y = this.f2410a.top - com.kwad.sdk.b.kwai.a.a(c.this.f2403a, 6.0f);
            c.this.o.width = (this.f2410a.right - this.f2410a.left) + com.kwad.sdk.b.kwai.a.a(c.this.f2403a, 12.0f);
            c.this.o.height = (this.f2410a.bottom - this.f2410a.top) + com.kwad.sdk.b.kwai.a.a(c.this.f2403a, 12.0f);
            c.this.c.animate().cancel();
            c.this.i.setImageDrawable(new BitmapDrawable(c.this.f2403a.getResources(), c.this.d.f2419a));
            ViewParent parent = c.this.d.c().getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c.this.d.c());
            }
            c.this.g.addView(c.this.d.c(), new ViewGroup.MarginLayoutParams(-1, -1));
            if (c.this.f2404b != null) {
                try {
                    c.this.f2404b.addView(c.this.f, c.this.o);
                } catch (Exception e) {
                    com.kwad.components.core.b.a.a(e);
                    com.kwad.sdk.core.d.b.b(e);
                }
            }
            c.this.d.f();
            c.this.d.a(new com.kwad.components.core.video.g() { // from class: com.kwad.components.ad.splashscreen.c.3.1

                /* renamed from: b */
                private boolean f2413b = false;

                {
                    AnonymousClass3.this = this;
                }

                @Override // com.kwad.components.core.video.g
                public final void a() {
                }

                @Override // com.kwad.components.core.video.g
                public final void a(int i, int i2) {
                }

                @Override // com.kwad.components.core.video.g
                public final void a(long j, long j2) {
                    c.this.b();
                    c.this.c();
                }

                @Override // com.kwad.components.core.video.g
                public final void b() {
                }

                @Override // com.kwad.components.core.video.g
                public final void c() {
                }

                @Override // com.kwad.components.core.video.g
                public final void d() {
                    if (this.f2413b) {
                        return;
                    }
                    this.f2413b = true;
                    if (c.this.e != null) {
                        c.this.e.onAdShowEnd();
                    }
                    az.a(new Runnable() { // from class: com.kwad.components.ad.splashscreen.c.3.1.1
                        {
                            AnonymousClass1.this = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            c.this.d.h();
                        }
                    }, 0L);
                    if (c.this.f2404b == null) {
                        return;
                    }
                    try {
                        if (Build.VERSION.SDK_INT < 19) {
                            c.this.f2404b.removeView(c.this.f);
                        } else if (!c.this.f.isAttachedToWindow()) {
                        } else {
                            c.this.f2404b.removeView(c.this.f);
                        }
                    } catch (Exception e2) {
                        com.kwad.components.core.b.a.a(e2);
                    }
                }

                @Override // com.kwad.components.core.video.g
                public final void e() {
                }

                @Override // com.kwad.components.core.video.g
                public final void f() {
                }

                @Override // com.kwad.components.core.video.g
                public final void g() {
                }

                @Override // com.kwad.components.core.video.g
                public final void h() {
                }
            });
            c.this.c.postDelayed(new o(new Runnable() { // from class: com.kwad.components.ad.splashscreen.c.3.2
                {
                    AnonymousClass3.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.l = true;
                    c.this.a();
                }
            }), 100L);
            c.this.m = System.currentTimeMillis() + 100;
            c.this.i.postDelayed(new o(new Runnable() { // from class: com.kwad.components.ad.splashscreen.c.3.3
                {
                    AnonymousClass3.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.i.setVisibility(8);
                    c.this.j = true;
                }
            }), 200L);
            c.this.k = System.currentTimeMillis() + 200;
        }
    }

    /* loaded from: classes6.dex */
    public static class a extends ViewOutlineProvider {

        /* renamed from: a */
        private float f2418a;

        a(float f) {
            this.f2418a = f;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            float f = this.f2418a;
            int i = (int) f;
            int i2 = (int) f;
            outline.setRoundRect(new Rect(i, i2, (rect.right - rect.left) - i, (rect.bottom - rect.top) - i2), this.f2418a);
        }
    }

    public c(Context context, String str, boolean z, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        if (context == null) {
            return;
        }
        Context wrapContextIfNeed = Wrapper.wrapContextIfNeed(context);
        this.f2403a = wrapContextIfNeed;
        this.e = splashScreenAdInteractionListener;
        this.n = z;
        this.f2404b = (WindowManager) wrapContextIfNeed.getSystemService("window");
        com.kwad.components.ad.splashscreen.c.a a2 = SplashPlayModuleCache.a().a(str);
        this.d = a2;
        if (a2 == null || this.f2404b == null) {
            return;
        }
        ImageView imageView = new ImageView(this.f2403a);
        this.c = imageView;
        imageView.setImageDrawable(new BitmapDrawable(this.f2403a.getResources(), this.d.f2419a));
        final AdTemplate d = this.d.d();
        final com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(d);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.f2403a).inflate(R.layout.ksad_splash_vplush, (ViewGroup) null);
        this.f = viewGroup;
        this.i = (ImageView) viewGroup.findViewById(R.id.ksad_splash_frame);
        this.g = (FrameLayout) this.f.findViewById(R.id.ksad_splash_texture);
        this.h = this.f.findViewById(R.id.ksad_splash_close_btn);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.c.1
            {
                c.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (!c.this.n) {
                    return;
                }
                com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(d).a(bVar).a(false).a(2).a(new a.b() { // from class: com.kwad.components.ad.splashscreen.c.1.1
                    {
                        AnonymousClass1.this = this;
                    }

                    @Override // com.kwad.components.core.c.a.a.b
                    public final void a() {
                        if (c.this.e != null) {
                            c.this.e.onAdClicked();
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", c.this.d.e());
                        } catch (JSONException e) {
                            com.kwad.sdk.core.d.b.b(e);
                        }
                        com.kwad.sdk.core.report.a.a(d, 114, (y.a) null, jSONObject);
                    }
                }));
                if (c.this.f2404b == null) {
                    return;
                }
                try {
                    c.this.f2404b.removeView(c.this.f);
                } catch (Exception e) {
                    com.kwad.components.core.b.a.a(e);
                    com.kwad.sdk.core.d.b.b(e);
                }
            }
        });
        this.g.setClickable(true);
        this.g.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.splashscreen.c.2

            /* renamed from: a */
            float f2408a = 0.0f;

            /* renamed from: b */
            float f2409b = 0.0f;
            float c = 0.0f;
            float d = 0.0f;
            long e = 0;

            {
                c.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (c.this.o == null) {
                    return false;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f2408a = motionEvent.getRawX();
                    this.f2409b = motionEvent.getRawY();
                    this.d = c.this.o.x;
                    this.c = c.this.o.y;
                    this.e = SystemClock.elapsedRealtime();
                    PrintStream printStream = System.out;
                    printStream.println(" actionDownX " + this.f2408a + " actionDownX " + this.f2408a);
                } else if (motionEvent.getActionMasked() == 2) {
                    float rawX = motionEvent.getRawX() - this.f2408a;
                    float rawY = motionEvent.getRawY() - this.f2409b;
                    if (Math.sqrt((rawX * rawX) + (rawY * rawY)) > 15.0d) {
                        c.this.o.x = (int) (this.d + rawX);
                        c.this.o.y = (int) (this.c + rawY);
                        if (c.this.f2404b != null) {
                            try {
                                c.this.f2404b.updateViewLayout(c.this.f, c.this.o);
                            } catch (Exception e) {
                                com.kwad.components.core.b.a.a(e);
                                com.kwad.sdk.core.d.b.b(e);
                            }
                        }
                    }
                    return true;
                } else if (motionEvent.getActionMasked() == 1) {
                    float rawX2 = motionEvent.getRawX() - this.f2408a;
                    float rawY2 = motionEvent.getRawY() - this.f2409b;
                    float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.e);
                    if (Math.sqrt((rawX2 * rawX2) + (rawY2 * rawY2)) < 15.0d && elapsedRealtime > 30.0f && elapsedRealtime < 300.0f) {
                        view.performClick();
                    }
                }
                return true;
            }
        });
    }

    public void a() {
        try {
            this.f2404b.removeView(this.c);
        } catch (Exception e) {
            com.kwad.components.core.b.a.a(e);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.d.c().setOutlineProvider(new a(com.kwad.sdk.b.kwai.a.a(this.f2403a, 1.0f)));
            this.d.c().setClipToOutline(true);
            this.i.setOutlineProvider(new a(com.kwad.sdk.b.kwai.a.a(this.f2403a, 1.0f)));
            this.i.setClipToOutline(true);
        }
    }

    public void b() {
        if (this.l || System.currentTimeMillis() <= this.m) {
            return;
        }
        this.l = true;
        a();
    }

    public void c() {
        if (this.j || System.currentTimeMillis() <= this.k) {
            return;
        }
        this.j = true;
        this.i.setVisibility(8);
    }

    public final boolean a(Rect rect) {
        if (this.d == null || this.f2404b == null) {
            return false;
        }
        Rect rect2 = new Rect();
        rect2.left = rect.left - com.kwad.sdk.b.kwai.a.a(this.f2403a, 6.0f);
        rect2.right = rect.right - com.kwad.sdk.b.kwai.a.a(this.f2403a, 6.0f);
        rect2.top = rect.top - com.kwad.sdk.b.kwai.a.a(this.f2403a, 6.0f);
        rect2.bottom = rect.bottom + com.kwad.sdk.b.kwai.a.a(this.f2403a, 6.0f);
        DisplayMetrics displayMetrics = this.f2403a.getResources().getDisplayMetrics();
        this.o.type = 1003;
        this.o.flags = 8;
        this.o.gravity = 51;
        this.o.format = 1;
        this.o.width = displayMetrics.widthPixels;
        this.o.height = displayMetrics.heightPixels;
        this.o.x = 0;
        this.o.y = 0;
        float f = (rect2.right - rect2.left) / displayMetrics.widthPixels;
        float f2 = (rect2.bottom - rect2.top) / displayMetrics.heightPixels;
        float f3 = (rect2.left * displayMetrics.widthPixels) / ((rect2.left + displayMetrics.widthPixels) - rect2.right);
        float f4 = (rect2.top * displayMetrics.heightPixels) / ((rect2.top + displayMetrics.heightPixels) - rect2.bottom);
        this.c.setPivotX(f3);
        this.c.setPivotY(f4);
        WindowManager windowManager = this.f2404b;
        if (windowManager != null) {
            try {
                windowManager.addView(this.c, this.o);
            } catch (Exception e) {
                com.kwad.components.core.b.a.a(e);
                com.kwad.sdk.core.d.b.b(e);
            }
        }
        this.c.animate().scaleX(f).scaleY(f2).setDuration(600L).start();
        this.c.animate().setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new AnonymousClass3(rect2));
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.e;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
        com.kwad.sdk.core.report.a.c(this.d.d(), 115, (JSONObject) null);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.c.4
            {
                c.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (c.this.f2404b != null) {
                    try {
                        c.this.f2404b.removeView(c.this.f);
                        c.this.d.h();
                    } catch (Exception e2) {
                        com.kwad.components.core.b.a.a(e2);
                    }
                }
                if (c.this.e != null) {
                    c.this.e.onSkippedAd();
                }
                if (c.this.d != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", c.this.d.e());
                    } catch (JSONException e3) {
                        com.kwad.sdk.core.d.b.b(e3);
                    }
                    com.kwad.sdk.core.report.a.a(c.this.d.d(), 1, jSONObject);
                }
            }
        });
        return true;
    }
}
