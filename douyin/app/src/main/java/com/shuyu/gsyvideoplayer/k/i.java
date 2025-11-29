package com.shuyu.gsyvideoplayer.k;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.k;
import java.io.File;
import java.util.Map;

/* compiled from: ListVideoUtil.java */
@Deprecated
/* loaded from: classes2.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    private StandardGSYVideoPlayer f9540b;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f9541c;

    /* renamed from: d  reason: collision with root package name */
    private ViewGroup f9542d;
    private ViewGroup.LayoutParams e;
    private n f;
    private h g;
    private String h;
    private Context i;
    private File j;
    private String k;
    private Map<String, String> l;
    private int o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int[] x;
    private int[] y;

    /* renamed from: a  reason: collision with root package name */
    private String f9539a = "NULL";
    private int m = -1;
    private int n = 1;
    private boolean u = true;
    private boolean v = true;
    protected boolean w = true;
    private boolean z = true;
    private boolean A = true;
    private boolean B = true;
    private Handler C = new Handler();

    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i iVar = i.this;
            iVar.a((GSYVideoPlayer) iVar.f9540b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.b(i.this.f9541c);
            i iVar = i.this;
            iVar.a((GSYBaseVideoPlayer) iVar.f9540b);
            i.this.b(600);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.p = false;
            i.this.f9541c.removeAllViews();
            if (i.this.f9540b.getParent() != null) {
                ((ViewGroup) i.this.f9540b.getParent()).removeView(i.this.f9540b);
            }
            i.this.f.d(false);
            i.this.f9540b.setIfCurrentIsFullscreen(false);
            i.this.f9541c.setBackgroundColor(0);
            i.this.f9542d.addView(i.this.f9540b, i.this.e);
            i.this.f9540b.getFullscreenButton().setImageResource(i.this.f9540b.getEnlargeImageRes());
            i.this.f9540b.getBackButton().setVisibility(8);
            i.this.f9540b.setIfCurrentIsFullscreen(false);
            if (i.this.g != null) {
                com.shuyu.gsyvideoplayer.k.c.b("onQuitFullscreen");
                i.this.g.i(i.this.h, i.this.k, i.this.f9540b);
            }
            if (i.this.u) {
                com.shuyu.gsyvideoplayer.k.b.a(i.this.i, i.this.o);
            }
            com.shuyu.gsyvideoplayer.k.b.b(i.this.i, i.this.s, i.this.r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        final /* synthetic */ GSYVideoPlayer o0;

        /* compiled from: ListVideoUtil.java */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.B();
            }
        }

        e(GSYVideoPlayer gSYVideoPlayer) {
            this.o0 = gSYVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.b(i.this.f9541c);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.o0.getLayoutParams();
            layoutParams.setMargins(i.this.x[0], i.this.x[1], 0, 0);
            layoutParams.width = i.this.y[0];
            layoutParams.height = i.this.y[1];
            layoutParams.gravity = 0;
            this.o0.setLayoutParams(layoutParams);
            i.this.C.postDelayed(new a(), 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListVideoUtil.java */
    /* loaded from: classes2.dex */
    public class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.f.b() != 1) {
                i.this.f.j();
            }
        }
    }

    public i(Context context) {
        this.f9540b = new StandardGSYVideoPlayer(context);
        this.i = context;
    }

    private void A() {
        this.o = ((Activity) this.i).getWindow().getDecorView().getSystemUiVisibility();
        com.shuyu.gsyvideoplayer.k.b.a(this.i, this.s, this.r);
        if (this.u) {
            com.shuyu.gsyvideoplayer.k.b.f(this.i);
        }
        this.p = true;
        ViewGroup viewGroup = (ViewGroup) this.f9540b.getParent();
        this.e = this.f9540b.getLayoutParams();
        if (viewGroup != null) {
            this.f9542d = viewGroup;
            viewGroup.removeView(this.f9540b);
        }
        this.f9540b.setIfCurrentIsFullscreen(true);
        this.f9540b.getFullscreenButton().setImageResource(this.f9540b.getShrinkImageRes());
        this.f9540b.getBackButton().setVisibility(0);
        this.f = new n((Activity) this.i, this.f9540b);
        this.f.d(k());
        this.f9540b.getBackButton().setOnClickListener(new b());
        if (!this.B) {
            y();
        } else if (this.f9541c instanceof FrameLayout) {
            z();
        } else {
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        this.C.postDelayed(new d(), this.f.a());
    }

    private void y() {
        this.f9541c.setBackgroundColor(ViewCompat.t);
        this.f9541c.addView(this.f9540b);
        b(50);
    }

    private void z() {
        this.x = new int[2];
        this.y = new int[2];
        a(this.i, this.r, this.s);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.i);
        frameLayout.setBackgroundColor(ViewCompat.t);
        int[] iArr = this.y;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.x;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f9540b, layoutParams2);
        this.f9541c.addView(frameLayout, layoutParams);
        this.C.postDelayed(new c(), 300L);
    }

    public boolean r() {
        return this.v;
    }

    public boolean s() {
        return this.w;
    }

    public boolean t() {
        return this.B;
    }

    public boolean u() {
        return this.q;
    }

    public void v() {
        ViewGroup viewGroup = (ViewGroup) this.f9540b.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.m = -1;
        this.f9539a = "NULL";
        n nVar = this.f;
        if (nVar != null) {
            nVar.i();
        }
    }

    public void w() {
        if (this.f9541c != null) {
            if (!this.p) {
                A();
            } else {
                a((GSYVideoPlayer) this.f9540b);
            }
        }
    }

    public void x() {
        this.q = false;
        this.f9540b.y0();
    }

    private boolean c(int i, String str) {
        return this.m == i && this.f9539a.equals(str);
    }

    public void b(String str) {
        if (u()) {
            x();
        }
        this.h = str;
        this.f9540b.G();
        this.f9540b.setLooping(this.t);
        this.f9540b.setSpeed(this.n);
        this.f9540b.setNeedShowWifiTip(this.w);
        this.f9540b.setNeedLockFull(this.v);
        this.f9540b.a(str, true, this.j, this.l, this.k);
        if (!TextUtils.isEmpty(this.k)) {
            this.f9540b.getTitleTextView().setText(this.k);
        }
        this.f9540b.getTitleTextView().setVisibility(8);
        this.f9540b.getBackButton().setVisibility(8);
        this.f9540b.getFullscreenButton().setOnClickListener(new a());
        this.f9540b.L();
    }

    public int d() {
        return this.f9540b.getDuration();
    }

    public void e(boolean z) {
        this.r = z;
    }

    public void f(boolean z) {
        this.t = z;
    }

    public int g() {
        return this.m;
    }

    public String h() {
        return this.f9539a;
    }

    public void i(boolean z) {
        this.B = z;
    }

    public String j() {
        return this.k;
    }

    public boolean k() {
        return this.A;
    }

    public boolean l() {
        return this.p;
    }

    public boolean m() {
        return this.z;
    }

    public boolean n() {
        return this.s;
    }

    public boolean o() {
        return this.u;
    }

    public boolean p() {
        return this.r;
    }

    public boolean q() {
        return this.t;
    }

    public void c(boolean z) {
        this.s = z;
    }

    public void d(boolean z) {
        this.u = z;
    }

    public StandardGSYVideoPlayer e() {
        return this.f9540b;
    }

    public Map<String, String> f() {
        return this.l;
    }

    public void g(boolean z) {
        this.v = z;
    }

    public void h(boolean z) {
        this.w = z;
    }

    public int i() {
        return this.n;
    }

    public int c() {
        return this.f9540b.getCurrentPositionWhenPlaying();
    }

    public void a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!b(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.p) {
            ViewGroup viewGroup2 = (ViewGroup) this.f9540b.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f9540b);
            view2.setVisibility(4);
        }
    }

    public void a(int i, String str) {
        this.m = i;
        this.f9539a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        if (m()) {
            this.C.postDelayed(new f(), i);
        }
        this.f9540b.setIfCurrentIsFullscreen(true);
        if (this.g != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onEnterFullscreen");
            this.g.m(this.h, this.k, this.f9540b);
        }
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

    private boolean b(int i, String str) {
        return c(i, str);
    }

    public void b(boolean z) {
        this.z = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GSYVideoPlayer gSYVideoPlayer) {
        if (!this.B || !(this.f9541c instanceof FrameLayout)) {
            B();
            return;
        }
        this.C.postDelayed(new e(gSYVideoPlayer), this.f.a());
    }

    public File b() {
        return this.j;
    }

    private void a(Context context, boolean z, boolean z2) {
        this.f9542d.getLocationOnScreen(this.x);
        int e2 = com.shuyu.gsyvideoplayer.k.b.e(context);
        int a2 = com.shuyu.gsyvideoplayer.k.b.a((Activity) context);
        if (z) {
            int[] iArr = this.x;
            iArr[1] = iArr[1] - e2;
        }
        if (z2) {
            int[] iArr2 = this.x;
            iArr2[1] = iArr2[1] - a2;
        }
        this.y[0] = this.f9542d.getWidth();
        this.y[1] = this.f9542d.getHeight();
    }

    public boolean a() {
        if (this.f9541c.getChildCount() <= 0) {
            return false;
        }
        a((GSYVideoPlayer) this.f9540b);
        return true;
    }

    public void a(Point point, boolean z, boolean z2) {
        if (this.f9540b.getCurrentState() == 2) {
            this.f9540b.a(point, z, z2);
            this.q = true;
        }
    }

    public void a(ViewGroup viewGroup) {
        this.f9541c = viewGroup;
    }

    public void a(boolean z) {
        this.A = z;
    }

    public void a(h hVar) {
        this.g = hVar;
        this.f9540b.setVideoAllCallBack(hVar);
    }

    public void a(int i) {
        this.n = i;
    }

    public void a(File file) {
        this.j = file;
    }

    public void a(String str) {
        this.k = str;
    }

    public void a(Map<String, String> map) {
        this.l = map;
    }
}
