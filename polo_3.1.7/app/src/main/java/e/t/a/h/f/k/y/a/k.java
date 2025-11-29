package e.t.a.h.f.k.y.a;

import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import com.alibaba.fastjson.asm.Label;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import e.t.a.h.f.k.y.b.c;
import e.t.a.h.f.k.y.c.a;
import e.t.a.h.f.k.y.c.d.b;
import e.t.a.h.f.k.y.c.d.d;
import java.util.HashMap;

/* compiled from: QuickPopupConfig.java */
/* loaded from: classes2.dex */
public class k implements b, f {
    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> A;
    public volatile boolean B;

    /* renamed from: b  reason: collision with root package name */
    public int f13773b;

    /* renamed from: c  reason: collision with root package name */
    public Animation f13774c;

    /* renamed from: d  reason: collision with root package name */
    public Animation f13775d;

    /* renamed from: e  reason: collision with root package name */
    public Animator f13776e;

    /* renamed from: f  reason: collision with root package name */
    public Animator f13777f;

    /* renamed from: h  reason: collision with root package name */
    public BasePopupWindow.f f13779h;

    /* renamed from: i  reason: collision with root package name */
    public a.c f13780i;
    public BasePopupWindow.c j;
    public BasePopupWindow.e k;
    public c l;
    public int o;
    public int p;
    public int q;
    public int r;
    public int u;
    public int v;
    public int w;
    public int x;
    public View z;

    /* renamed from: g  reason: collision with root package name */
    public int f13778g = 151912637;
    public int m = 17;
    public int n = 48;
    public int s = 805306368;
    public int t = Label.FORWARD_REFERENCE_TYPE_SHORT;
    public Drawable y = new ColorDrawable(BasePopupWindow.k);

    public k() {
        if (Build.VERSION.SDK_INT == 23) {
            this.f13778g &= -129;
        }
    }

    public static k A() {
        k kVar = new k();
        b.a a2 = b.a();
        a2.a(d.t);
        kVar.b(a2.b());
        b.a a3 = b.a();
        a3.a(d.t);
        kVar.a(a3.a());
        kVar.b(Build.VERSION.SDK_INT != 23);
        return kVar;
    }

    public k a(Animation animation) {
        this.f13775d = animation;
        return this;
    }

    public k b(Animation animation) {
        this.f13774c = animation;
        return this;
    }

    public int c() {
        return this.f13773b;
    }

    public Animation d() {
        return this.f13775d;
    }

    public Animator e() {
        return this.f13777f;
    }

    public BasePopupWindow.f f() {
        return this.f13779h;
    }

    public int g() {
        return this.m;
    }

    public BasePopupWindow.c h() {
        return this.j;
    }

    public View i() {
        return this.z;
    }

    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> j() {
        return this.A;
    }

    public int k() {
        return this.q;
    }

    public int l() {
        return this.r;
    }

    public int m() {
        return this.x;
    }

    public int n() {
        return this.v;
    }

    public int o() {
        return this.w;
    }

    public int p() {
        return this.u;
    }

    public int q() {
        return this.o;
    }

    public int r() {
        return this.p;
    }

    public BasePopupWindow.e s() {
        return this.k;
    }

    public a.c t() {
        return this.f13780i;
    }

    public int u() {
        return this.t;
    }

    public int v() {
        return this.s;
    }

    public c w() {
        return this.l;
    }

    public Animation x() {
        return this.f13774c;
    }

    public Animator y() {
        return this.f13776e;
    }

    public boolean z() {
        return this.B;
    }

    public k a(int i2) {
        this.f13773b = i2;
        return this;
    }

    public k b(boolean z) {
        a(128, z);
        return this;
    }

    public int a() {
        return this.n;
    }

    public k b(int i2) {
        this.m = i2;
        return this;
    }

    public final void a(int i2, boolean z) {
        if (!z) {
            this.f13778g = (i2 ^ (-1)) & this.f13778g;
            return;
        }
        this.f13778g = i2 | this.f13778g;
    }

    public Drawable b() {
        return this.y;
    }

    public void a(boolean z) {
        this.B = true;
        c cVar = this.l;
        if (cVar != null) {
            cVar.a();
        }
        this.f13774c = null;
        this.f13775d = null;
        this.f13776e = null;
        this.f13777f = null;
        this.f13779h = null;
        this.k = null;
        this.y = null;
        this.z = null;
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> hashMap = this.A;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.j = null;
        this.f13780i = null;
        this.A = null;
    }
}
