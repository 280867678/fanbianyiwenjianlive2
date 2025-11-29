package com.shuyu.gsyvideoplayer.k;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.k;
import java.io.File;
import java.util.Map;

/* compiled from: GSYVideoHelper.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private String f9522a;

    /* renamed from: b  reason: collision with root package name */
    private StandardGSYVideoPlayer f9523b;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f9524c;

    /* renamed from: d  reason: collision with root package name */
    private ViewGroup f9525d;
    private ViewGroup e;
    private ViewGroup.LayoutParams f;
    private n g;
    private g h;
    private Context i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int[] n;
    private int[] o;
    private Handler p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e eVar = e.this;
            eVar.a((GSYVideoPlayer) eVar.f9523b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f9524c != null) {
                k.b(e.this.f9524c);
            } else {
                k.b(e.this.f9525d);
            }
            e eVar = e.this;
            eVar.a((GSYBaseVideoPlayer) eVar.f9523b);
            e.this.a(600);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.l = false;
            e.this.l();
            if (e.this.f9524c != null) {
                e.this.f9524c.removeAllViews();
            }
            if (e.this.f9523b.getParent() != null) {
                ((ViewGroup) e.this.f9523b.getParent()).removeView(e.this.f9523b);
            }
            e.this.g.d(false);
            e.this.f9523b.setIfCurrentIsFullscreen(false);
            if (e.this.f9524c != null) {
                e.this.f9524c.setBackgroundColor(0);
            }
            e.this.e.addView(e.this.f9523b, e.this.f);
            e.this.f9523b.getFullscreenButton().setImageResource(e.this.f9523b.getEnlargeImageRes());
            e.this.f9523b.getBackButton().setVisibility(8);
            e.this.f9523b.setIfCurrentIsFullscreen(false);
            if (e.this.h.v() != null) {
                com.shuyu.gsyvideoplayer.k.c.b("onQuitFullscreen");
                e.this.h.v().i(e.this.h.u(), e.this.h.w(), e.this.f9523b);
            }
            if (e.this.h.A()) {
                com.shuyu.gsyvideoplayer.k.b.a(e.this.i, e.this.k);
            }
            com.shuyu.gsyvideoplayer.k.b.b(e.this.i, e.this.h.z(), e.this.h.B());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        final /* synthetic */ GSYVideoPlayer o0;

        /* compiled from: GSYVideoHelper.java */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.p();
            }
        }

        d(GSYVideoPlayer gSYVideoPlayer) {
            this.o0 = gSYVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.b(e.this.f9524c);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.o0.getLayoutParams();
            layoutParams.setMargins(e.this.n[0], e.this.n[1], 0, 0);
            layoutParams.width = e.this.o[0];
            layoutParams.height = e.this.o[1];
            layoutParams.gravity = 0;
            this.o0.setLayoutParams(layoutParams);
            e.this.p.postDelayed(new a(), 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GSYVideoHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.k.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0357e implements Runnable {
        RunnableC0357e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.g.b() != 1) {
                if (e.this.f9524c != null) {
                    e.this.f9524c.setBackgroundColor(ViewCompat.t);
                }
                e.this.g.j();
            }
        }
    }

    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.b();
        }
    }

    /* compiled from: GSYVideoHelper.java */
    /* loaded from: classes2.dex */
    public static class g extends com.shuyu.gsyvideoplayer.e.a {
        protected boolean S;
        protected boolean T;

        public boolean A() {
            return this.j;
        }

        public boolean B() {
            return this.T;
        }

        public boolean C() {
            return this.q;
        }

        public boolean D() {
            return this.r;
        }

        public boolean E() {
            return this.o;
        }

        public boolean F() {
            return this.p;
        }

        public boolean G() {
            return this.v;
        }

        public boolean H() {
            return this.m;
        }

        public boolean I() {
            return this.n;
        }

        public boolean J() {
            return this.t;
        }

        public boolean K() {
            return this.y;
        }

        public boolean L() {
            return this.k;
        }

        public boolean M() {
            return this.s;
        }

        public boolean N() {
            return this.x;
        }

        public boolean O() {
            return this.w;
        }

        public Drawable a() {
            return this.L;
        }

        public Drawable b() {
            return this.M;
        }

        public Drawable c() {
            return this.N;
        }

        public File d() {
            return this.G;
        }

        public Drawable e() {
            return this.P;
        }

        public int f() {
            return this.f9456d;
        }

        public int g() {
            return this.e;
        }

        public int h() {
            return this.f;
        }

        public GSYVideoGLView.c i() {
            return this.Q;
        }

        public int j() {
            return this.f9454b;
        }

        public com.shuyu.gsyvideoplayer.g.d k() {
            return this.R;
        }

        public com.shuyu.gsyvideoplayer.g.g l() {
            return this.J;
        }

        public Map<String, String> m() {
            return this.H;
        }

        public int n() {
            return this.f9455c;
        }

        public String o() {
            return this.D;
        }

        public long p() {
            return this.g;
        }

        public float q() {
            return this.h;
        }

        public int r() {
            return this.f9453a;
        }

        public float s() {
            return this.i;
        }

        public View t() {
            return this.K;
        }

        public g u(boolean z) {
            this.S = z;
            return this;
        }

        public g v(boolean z) {
            this.T = z;
            return this;
        }

        public String w() {
            return this.F;
        }

        public Drawable x() {
            return this.O;
        }

        public boolean y() {
            return this.u;
        }

        public boolean z() {
            return this.S;
        }

        public String u() {
            return this.E;
        }

        public h v() {
            return this.I;
        }
    }

    public e(Context context) {
        this(context, new StandardGSYVideoPlayer(context));
    }

    private void o() {
        this.k = ((Activity) this.i).getWindow().getDecorView().getSystemUiVisibility();
        com.shuyu.gsyvideoplayer.k.b.a(this.i, this.h.z(), this.h.B());
        if (this.h.A()) {
            com.shuyu.gsyvideoplayer.k.b.f(this.i);
        }
        this.l = true;
        ViewGroup viewGroup = (ViewGroup) this.f9523b.getParent();
        this.f = this.f9523b.getLayoutParams();
        if (viewGroup != null) {
            this.e = viewGroup;
            viewGroup.removeView(this.f9523b);
        }
        this.f9523b.setIfCurrentIsFullscreen(true);
        this.f9523b.getFullscreenButton().setImageResource(this.f9523b.getShrinkImageRes());
        this.f9523b.getBackButton().setVisibility(0);
        this.g = new n((Activity) this.i, this.f9523b);
        this.g.d(this.h.I());
        this.f9523b.getBackButton().setOnClickListener(new a());
        if (!this.h.L()) {
            m();
        } else if (this.f9524c instanceof FrameLayout) {
            n();
        } else {
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        int a2 = this.g.a();
        if (!this.h.L()) {
            a2 = 0;
        }
        this.p.postDelayed(new c(), a2);
    }

    public e(Context context, StandardGSYVideoPlayer standardGSYVideoPlayer) {
        this.f9522a = "NULL";
        this.j = -1;
        this.p = new Handler();
        this.f9523b = standardGSYVideoPlayer;
        this.i = context;
        this.f9525d = (ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(context).findViewById(16908290);
    }

    private boolean b(int i, String str) {
        return c(i, str);
    }

    private boolean c(int i, String str) {
        return this.j == i && this.f9522a.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        ViewGroup viewGroup = this.f9525d;
        if (viewGroup == null || viewGroup.indexOfChild(this.f9523b) == -1) {
            return false;
        }
        this.f9525d.removeView(this.f9523b);
        return true;
    }

    private void m() {
        ViewGroup viewGroup;
        if (this.h.L() && (viewGroup = this.f9524c) != null) {
            viewGroup.setBackgroundColor(ViewCompat.t);
        }
        a(0);
        ViewGroup viewGroup2 = this.f9524c;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f9523b);
        } else {
            this.f9525d.addView(this.f9523b);
        }
    }

    private void n() {
        this.n = new int[2];
        this.o = new int[2];
        a(this.i, this.h.z(), this.h.B());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.i);
        frameLayout.setBackgroundColor(ViewCompat.t);
        int[] iArr = this.o;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.n;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f9523b, layoutParams2);
        ViewGroup viewGroup = this.f9524c;
        if (viewGroup != null) {
            viewGroup.addView(frameLayout, layoutParams);
        } else {
            this.f9525d.addView(frameLayout, layoutParams);
        }
        this.p.postDelayed(new b(), 300L);
    }

    public StandardGSYVideoPlayer d() {
        return this.f9523b;
    }

    public int e() {
        return this.j;
    }

    public String f() {
        return this.f9522a;
    }

    public boolean g() {
        return this.l;
    }

    public boolean h() {
        return this.m;
    }

    public void i() {
        l();
        ViewGroup viewGroup = (ViewGroup) this.f9523b.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.j = -1;
        this.f9522a = "NULL";
        n nVar = this.g;
        if (nVar != null) {
            nVar.i();
        }
    }

    public void j() {
        this.m = false;
        this.f9523b.y0();
    }

    public void k() {
        if (h()) {
            j();
        }
        this.f9523b.G();
        g gVar = this.h;
        if (gVar != null) {
            gVar.a(this.f9523b);
            if (this.f9523b.getTitleTextView() != null) {
                this.f9523b.getTitleTextView().setVisibility(8);
            }
            if (this.f9523b.getBackButton() != null) {
                this.f9523b.getBackButton().setVisibility(8);
            }
            if (this.f9523b.getFullscreenButton() != null) {
                this.f9523b.getFullscreenButton().setOnClickListener(new f());
            }
            this.f9523b.L();
            return;
        }
        throw new NullPointerException("mVideoOptionBuilder can't be null");
    }

    public void b() {
        if (!this.l) {
            o();
        } else {
            a((GSYVideoPlayer) this.f9523b);
        }
    }

    public com.shuyu.gsyvideoplayer.e.a c() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GSYVideoPlayer gSYVideoPlayer) {
        if (!this.h.L() || !(this.f9524c instanceof FrameLayout)) {
            p();
            return;
        }
        this.p.postDelayed(new d(gSYVideoPlayer), this.g.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (this.h.E()) {
            if (i > 0) {
                this.p.postDelayed(new RunnableC0357e(), i);
            } else if (this.g.b() != 1) {
                ViewGroup viewGroup = this.f9524c;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(ViewCompat.t);
                }
                this.g.j();
            }
        }
        this.f9523b.setIfCurrentIsFullscreen(true);
        if (this.h.v() != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onEnterFullscreen");
            this.h.v().m(this.h.u(), this.h.w(), this.f9523b);
        }
    }

    private void a(Context context, boolean z, boolean z2) {
        this.e.getLocationOnScreen(this.n);
        int e = com.shuyu.gsyvideoplayer.k.b.e(context);
        int a2 = com.shuyu.gsyvideoplayer.k.b.a((Activity) context);
        if (z) {
            int[] iArr = this.n;
            iArr[1] = iArr[1] - e;
        }
        if (z2) {
            int[] iArr2 = this.n;
            iArr2[1] = iArr2[1] - a2;
        }
        this.o[0] = this.e.getWidth();
        this.o[1] = this.e.getHeight();
    }

    public void a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!b(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.l) {
            ViewGroup viewGroup2 = (ViewGroup) this.f9523b.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f9523b);
            view2.setVisibility(4);
        }
    }

    public void a(int i, String str) {
        this.j = i;
        this.f9522a = str;
    }

    public boolean a() {
        ViewGroup viewGroup = this.f9524c;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            ViewGroup viewGroup2 = this.f9525d;
            if (viewGroup2 == null || viewGroup2.indexOfChild(this.f9523b) == -1) {
                return false;
            }
            a((GSYVideoPlayer) this.f9523b);
            return true;
        }
        a((GSYVideoPlayer) this.f9523b);
        return true;
    }

    public void a(Point point, boolean z, boolean z2) {
        if (this.f9523b.getCurrentState() == 2) {
            this.f9523b.a(point, z, z2);
            this.m = true;
        }
    }

    public void a(ViewGroup viewGroup) {
        this.f9524c = viewGroup;
    }

    public void a(g gVar) {
        this.h = gVar;
    }
}
