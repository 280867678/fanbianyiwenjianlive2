package com.gyf.immersionbar;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.C0464b;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import com.p385uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p029d.C1025a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@TargetApi(19)
/* renamed from: com.gyf.immersionbar.h */
/* loaded from: classes.dex */
public final class C5160h implements AbstractRunnableC5163i {

    /* renamed from: A */
    private int f19905A;

    /* renamed from: a */
    private Activity f19906a;

    /* renamed from: b */
    private Fragment f19907b;

    /* renamed from: c */
    private android.app.Fragment f19908c;

    /* renamed from: d */
    private Dialog f19909d;

    /* renamed from: e */
    private Window f19910e;

    /* renamed from: f */
    private ViewGroup f19911f;

    /* renamed from: g */
    private ViewGroup f19912g;

    /* renamed from: h */
    private C5160h f19913h;

    /* renamed from: i */
    private boolean f19914i;

    /* renamed from: j */
    private boolean f19915j;

    /* renamed from: k */
    private boolean f19916k;

    /* renamed from: l */
    private boolean f19917l;

    /* renamed from: m */
    private C5153c f19918m;

    /* renamed from: n */
    private C5151a f19919n;

    /* renamed from: o */
    private int f19920o;

    /* renamed from: p */
    private int f19921p;

    /* renamed from: q */
    private int f19922q;

    /* renamed from: r */
    private ViewTreeObserver$OnGlobalLayoutListenerC5159g f19923r;

    /* renamed from: s */
    private Map<String, C5153c> f19924s;

    /* renamed from: t */
    private int f19925t;

    /* renamed from: u */
    private boolean f19926u;

    /* renamed from: v */
    private boolean f19927v;

    /* renamed from: w */
    private boolean f19928w;

    /* renamed from: x */
    private int f19929x;

    /* renamed from: y */
    private int f19930y;

    /* renamed from: z */
    private int f19931z;

    /* renamed from: com.gyf.immersionbar.h$a */
    /* loaded from: classes.dex */
    public static class RunnableC5161a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ViewGroup.LayoutParams f19932a;

        /* renamed from: b */
        final /* synthetic */ View f19933b;

        /* renamed from: c */
        final /* synthetic */ int f19934c;

        /* renamed from: d */
        final /* synthetic */ Integer f19935d;

        RunnableC5161a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f19932a = layoutParams;
            this.f19933b = view;
            this.f19934c = i;
            this.f19935d = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19932a.height = (this.f19933b.getHeight() + this.f19934c) - this.f19935d.intValue();
            View view = this.f19933b;
            view.setPadding(view.getPaddingLeft(), (this.f19933b.getPaddingTop() + this.f19934c) - this.f19935d.intValue(), this.f19933b.getPaddingRight(), this.f19933b.getPaddingBottom());
            this.f19933b.setLayoutParams(this.f19932a);
        }
    }

    /* renamed from: com.gyf.immersionbar.h$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5162b {

        /* renamed from: a */
        static final /* synthetic */ int[] f19936a;

        static {
            int[] iArr = new int[EnumC5152b.values().length];
            f19936a = iArr;
            try {
                iArr[EnumC5152b.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19936a[EnumC5152b.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19936a[EnumC5152b.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19936a[EnumC5152b.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C5160h(Activity activity) {
        this.f19914i = false;
        this.f19915j = false;
        this.f19916k = false;
        this.f19917l = false;
        this.f19920o = 0;
        this.f19921p = 0;
        this.f19922q = 0;
        this.f19923r = null;
        this.f19924s = new HashMap();
        this.f19925t = 0;
        this.f19926u = false;
        this.f19927v = false;
        this.f19928w = false;
        this.f19929x = 0;
        this.f19930y = 0;
        this.f19931z = 0;
        this.f19905A = 0;
        this.f19914i = true;
        this.f19906a = activity;
        m9352H(activity.getWindow());
    }

    public C5160h(DialogFragment dialogFragment) {
        this.f19914i = false;
        this.f19915j = false;
        this.f19916k = false;
        this.f19917l = false;
        this.f19920o = 0;
        this.f19921p = 0;
        this.f19922q = 0;
        this.f19923r = null;
        this.f19924s = new HashMap();
        this.f19925t = 0;
        this.f19926u = false;
        this.f19927v = false;
        this.f19928w = false;
        this.f19929x = 0;
        this.f19930y = 0;
        this.f19931z = 0;
        this.f19905A = 0;
        this.f19917l = true;
        this.f19916k = true;
        this.f19906a = dialogFragment.getActivity();
        this.f19908c = dialogFragment;
        this.f19909d = dialogFragment.getDialog();
        m9326e();
        m9352H(this.f19909d.getWindow());
    }

    public C5160h(android.app.Fragment fragment) {
        this.f19914i = false;
        this.f19915j = false;
        this.f19916k = false;
        this.f19917l = false;
        this.f19920o = 0;
        this.f19921p = 0;
        this.f19922q = 0;
        this.f19923r = null;
        this.f19924s = new HashMap();
        this.f19925t = 0;
        this.f19926u = false;
        this.f19927v = false;
        this.f19928w = false;
        this.f19929x = 0;
        this.f19930y = 0;
        this.f19931z = 0;
        this.f19905A = 0;
        this.f19915j = true;
        this.f19906a = fragment.getActivity();
        this.f19908c = fragment;
        m9326e();
        m9352H(this.f19906a.getWindow());
    }

    public C5160h(androidx.fragment.app.DialogFragment dialogFragment) {
        this.f19914i = false;
        this.f19915j = false;
        this.f19916k = false;
        this.f19917l = false;
        this.f19920o = 0;
        this.f19921p = 0;
        this.f19922q = 0;
        this.f19923r = null;
        this.f19924s = new HashMap();
        this.f19925t = 0;
        this.f19926u = false;
        this.f19927v = false;
        this.f19928w = false;
        this.f19929x = 0;
        this.f19930y = 0;
        this.f19931z = 0;
        this.f19905A = 0;
        this.f19917l = true;
        this.f19916k = true;
        this.f19906a = dialogFragment.getActivity();
        this.f19907b = dialogFragment;
        this.f19909d = dialogFragment.getDialog();
        m9326e();
        m9352H(this.f19909d.getWindow());
    }

    public C5160h(Fragment fragment) {
        this.f19914i = false;
        this.f19915j = false;
        this.f19916k = false;
        this.f19917l = false;
        this.f19920o = 0;
        this.f19921p = 0;
        this.f19922q = 0;
        this.f19923r = null;
        this.f19924s = new HashMap();
        this.f19925t = 0;
        this.f19926u = false;
        this.f19927v = false;
        this.f19928w = false;
        this.f19929x = 0;
        this.f19930y = 0;
        this.f19931z = 0;
        this.f19905A = 0;
        this.f19915j = true;
        this.f19906a = fragment.getActivity();
        this.f19907b = fragment;
        m9326e();
        m9352H(this.f19906a.getWindow());
    }

    /* renamed from: C */
    private int m9357C(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C5162b.f19936a[this.f19918m.f19861j.ordinal()];
            if (i2 == 1) {
                i |= 518;
            } else if (i2 == 2) {
                i |= 1028;
            } else if (i2 == 3) {
                i |= 514;
            } else if (i2 == 4) {
                i |= 0;
            }
        }
        return i | 4096;
    }

    /* renamed from: F */
    private int m9354F(int i) {
        Window window;
        int i2;
        int i3;
        Window window2;
        int i4;
        if (!this.f19926u) {
            this.f19918m.f19854c = this.f19910e.getNavigationBarColor();
        }
        int i5 = i | 1024;
        C5153c c5153c = this.f19918m;
        if (c5153c.f19859h && c5153c.f19845J) {
            i5 |= IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED;
        }
        this.f19910e.clearFlags(67108864);
        if (this.f19919n.m9382k()) {
            this.f19910e.clearFlags(134217728);
        }
        this.f19910e.addFlags(Integer.MIN_VALUE);
        C5153c c5153c2 = this.f19918m;
        if (c5153c2.f19868q) {
            window = this.f19910e;
            i2 = c5153c2.f19852a;
            i3 = c5153c2.f19869r;
        } else {
            window = this.f19910e;
            i2 = c5153c2.f19852a;
            i3 = 0;
        }
        window.setStatusBarColor(C1025a.m23071a(i2, i3, c5153c2.f19855d));
        C5153c c5153c3 = this.f19918m;
        if (c5153c3.f19845J) {
            window2 = this.f19910e;
            i4 = C1025a.m23071a(c5153c3.f19853b, c5153c3.f19870s, c5153c3.f19857f);
        } else {
            window2 = this.f19910e;
            i4 = c5153c3.f19854c;
        }
        window2.setNavigationBarColor(i4);
        return i5;
    }

    /* renamed from: G */
    private void m9353G() {
        this.f19910e.addFlags(67108864);
        m9321g0();
        if (this.f19919n.m9382k() || C5169m.m9260i()) {
            C5153c c5153c = this.f19918m;
            if (!c5153c.f19845J || !c5153c.f19846K) {
                this.f19910e.clearFlags(134217728);
            } else {
                this.f19910e.addFlags(134217728);
            }
            if (this.f19920o == 0) {
                this.f19920o = this.f19919n.m9389d();
            }
            if (this.f19921p == 0) {
                this.f19921p = this.f19919n.m9387f();
            }
            m9323f0();
        }
    }

    /* renamed from: H */
    private void m9352H(Window window) {
        this.f19910e = window;
        this.f19918m = new C5153c();
        ViewGroup viewGroup = (ViewGroup) this.f19910e.getDecorView();
        this.f19911f = viewGroup;
        this.f19912g = (ViewGroup) viewGroup.findViewById(16908290);
    }

    /* renamed from: K */
    public static boolean m9349K() {
        return C5169m.m9256m() || Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: L */
    public static boolean m9348L() {
        return C5169m.m9256m() || C5169m.m9258k() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: V */
    private void m9338V() {
        m9305o0();
        m9310m();
        if (this.f19915j || !C5169m.m9260i()) {
            return;
        }
        m9312l();
    }

    /* renamed from: X */
    private int m9336X(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f19918m.f19863l) ? i : i | 16;
    }

    /* renamed from: Z */
    private void m9334Z(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f19912g;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f19929x = i;
        this.f19930y = i2;
        this.f19931z = i3;
        this.f19905A = i4;
    }

    /* renamed from: a0 */
    private void m9333a0() {
        if (C5169m.m9256m()) {
            C5178t.m9241c(this.f19910e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f19918m.f19862k);
            C5153c c5153c = this.f19918m;
            if (c5153c.f19845J) {
                C5178t.m9241c(this.f19910e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", c5153c.f19863l);
            }
        }
        if (C5169m.m9258k()) {
            C5153c c5153c2 = this.f19918m;
            int i = c5153c2.f19840C;
            if (i != 0) {
                C5178t.m9239e(this.f19906a, i);
            } else {
                C5178t.m9238f(this.f19906a, c5153c2.f19862k);
            }
        }
    }

    /* renamed from: b */
    private void m9332b() {
        int i;
        int i2;
        C5153c c5153c = this.f19918m;
        boolean z = true;
        if (c5153c.f19864m && (i2 = c5153c.f19852a) != 0) {
            m9313k0(i2 > -4539718, c5153c.f19866o);
        }
        C5153c c5153c2 = this.f19918m;
        if (!c5153c2.f19865n || (i = c5153c2.f19853b) == 0) {
            return;
        }
        if (i <= -4539718) {
            z = false;
        }
        m9342R(z, c5153c2.f19867p);
    }

    /* renamed from: b0 */
    private int m9331b0(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f19918m.f19862k) ? i : i | 8192;
    }

    /* renamed from: c */
    private void m9330c() {
        if (this.f19906a != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC5159g viewTreeObserver$OnGlobalLayoutListenerC5159g = this.f19923r;
            if (viewTreeObserver$OnGlobalLayoutListenerC5159g != null) {
                viewTreeObserver$OnGlobalLayoutListenerC5159g.m9362a();
                this.f19923r = null;
            }
            C5156f.m9366b().m9364d(this);
            C5165k.m9283a().m9281c(this.f19918m.f19850O);
        }
    }

    /* renamed from: c0 */
    public static void m9329c0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5173q.f19946b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, 0);
                    }
                    layoutParams.height = i;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* renamed from: d */
    public static boolean m9328d(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (((childAt instanceof DrawerLayout) && m9328d(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static void m9327d0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5173q.f19946b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    int i3 = layoutParams.height;
                    if (i3 == -2 || i3 == -1) {
                        view.post(new RunnableC5161a(layoutParams, view, i, num));
                    } else {
                        layoutParams.height = i3 + (i - num.intValue());
                        view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private void m9326e() {
        if (this.f19913h == null) {
            this.f19913h = m9301q0(this.f19906a);
        }
        C5160h c5160h = this.f19913h;
        if (c5160h == null || c5160h.f19926u) {
            return;
        }
        c5160h.m9355E();
    }

    /* renamed from: e0 */
    public static void m9325e0(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT < 19 || activity == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        for (View view : viewArr) {
            if (view != null) {
                int i2 = C5173q.f19946b;
                Integer num = (Integer) view.getTag(i2);
                if (num == null) {
                    num = 0;
                }
                if (num.intValue() != i) {
                    view.setTag(i2, Integer.valueOf(i));
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    /* renamed from: f */
    private void m9324f() {
        ViewTreeObserver$OnGlobalLayoutListenerC5159g viewTreeObserver$OnGlobalLayoutListenerC5159g;
        if (Build.VERSION.SDK_INT >= 19) {
            if (this.f19915j) {
                C5160h c5160h = this.f19913h;
                if (c5160h == null) {
                    return;
                }
                if (c5160h.f19918m.f19843H) {
                    if (c5160h.f19923r == null) {
                        c5160h.f19923r = new ViewTreeObserver$OnGlobalLayoutListenerC5159g(c5160h);
                    }
                    C5160h c5160h2 = this.f19913h;
                    c5160h2.f19923r.m9360c(c5160h2.f19918m.f19844I);
                    return;
                }
                viewTreeObserver$OnGlobalLayoutListenerC5159g = c5160h.f19923r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5159g == null) {
                    return;
                }
            } else if (this.f19918m.f19843H) {
                if (this.f19923r == null) {
                    this.f19923r = new ViewTreeObserver$OnGlobalLayoutListenerC5159g(this);
                }
                this.f19923r.m9360c(this.f19918m.f19844I);
                return;
            } else {
                viewTreeObserver$OnGlobalLayoutListenerC5159g = this.f19923r;
                if (viewTreeObserver$OnGlobalLayoutListenerC5159g == null) {
                    return;
                }
            }
            viewTreeObserver$OnGlobalLayoutListenerC5159g.m9361b();
        }
    }

    /* renamed from: f0 */
    private void m9323f0() {
        FrameLayout.LayoutParams layoutParams;
        int i;
        ViewGroup viewGroup = this.f19911f;
        int i2 = C5155e.f19889b;
        View findViewById = viewGroup.findViewById(i2);
        if (findViewById == null) {
            findViewById = new View(this.f19906a);
            findViewById.setId(i2);
            this.f19911f.addView(findViewById);
        }
        if (this.f19919n.m9381l()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f19919n.m9389d());
            i = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f19919n.m9387f(), -1);
            i = 8388613;
        }
        layoutParams.gravity = i;
        findViewById.setLayoutParams(layoutParams);
        C5153c c5153c = this.f19918m;
        findViewById.setBackgroundColor(C1025a.m23071a(c5153c.f19853b, c5153c.f19870s, c5153c.f19857f));
        C5153c c5153c2 = this.f19918m;
        findViewById.setVisibility((!c5153c2.f19845J || !c5153c2.f19846K || c5153c2.f19860i) ? 8 : 0);
    }

    /* renamed from: g */
    private void m9322g() {
        int m9291y = this.f19918m.f19839B ? m9291y(this.f19906a) : 0;
        int i = this.f19925t;
        if (i == 1) {
            m9327d0(this.f19906a, m9291y, this.f19918m.f19877z);
        } else if (i == 2) {
            m9325e0(this.f19906a, m9291y, this.f19918m.f19877z);
        } else if (i != 3) {
        } else {
            m9329c0(this.f19906a, m9291y, this.f19918m.f19838A);
        }
    }

    /* renamed from: g0 */
    private void m9321g0() {
        ViewGroup viewGroup = this.f19911f;
        int i = C5155e.f19888a;
        View findViewById = viewGroup.findViewById(i);
        if (findViewById == null) {
            findViewById = new View(this.f19906a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f19919n.m9384i());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(i);
            this.f19911f.addView(findViewById);
        }
        C5153c c5153c = this.f19918m;
        findViewById.setBackgroundColor(c5153c.f19868q ? C1025a.m23071a(c5153c.f19852a, c5153c.f19869r, c5153c.f19855d) : C1025a.m23071a(c5153c.f19852a, 0, c5153c.f19855d));
    }

    /* renamed from: h */
    private void m9320h() {
        if (Build.VERSION.SDK_INT < 28 || this.f19926u) {
            return;
        }
        WindowManager.LayoutParams attributes = this.f19910e.getAttributes();
        attributes.layoutInDisplayCutoutMode = 1;
        this.f19910e.setAttributes(attributes);
    }

    /* renamed from: i */
    private void m9318i() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || C5169m.m9260i()) {
                m9314k();
            } else {
                m9316j();
            }
            m9322g();
        }
    }

    /* renamed from: j */
    private void m9316j() {
        m9305o0();
        if (m9328d(this.f19911f.findViewById(16908290))) {
            m9334Z(0, 0, 0, 0);
            return;
        }
        int m9384i = (!this.f19918m.f19876y || this.f19925t != 4) ? 0 : this.f19919n.m9384i();
        if (this.f19918m.f19842G) {
            m9384i = this.f19919n.m9384i() + this.f19922q;
        }
        m9334Z(0, m9384i, 0, 0);
    }

    /* renamed from: k */
    private void m9314k() {
        if (this.f19918m.f19842G) {
            this.f19927v = true;
            this.f19912g.post(this);
            return;
        }
        this.f19927v = false;
        m9338V();
    }

    /* renamed from: l */
    private void m9312l() {
        View findViewById = this.f19911f.findViewById(C5155e.f19889b);
        C5153c c5153c = this.f19918m;
        if (!c5153c.f19845J || !c5153c.f19846K) {
            C5156f.m9366b().m9364d(this);
            findViewById.setVisibility(8);
        } else if (findViewById == null) {
        } else {
            C5156f.m9366b().m9367a(this);
            C5156f.m9366b().m9365c(this.f19906a.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9310m() {
        int i;
        int i2;
        if (m9328d(this.f19911f.findViewById(16908290))) {
            m9334Z(0, 0, 0, 0);
            return;
        }
        int m9384i = (!this.f19918m.f19876y || this.f19925t != 4) ? 0 : this.f19919n.m9384i();
        if (this.f19918m.f19842G) {
            m9384i = this.f19919n.m9384i() + this.f19922q;
        }
        if (this.f19919n.m9382k()) {
            C5153c c5153c = this.f19918m;
            if (c5153c.f19845J && c5153c.f19846K) {
                if (c5153c.f19859h) {
                    i = 0;
                } else if (this.f19919n.m9381l()) {
                    i2 = this.f19919n.m9389d();
                    i = 0;
                    if (!this.f19918m.f19860i) {
                        if (!this.f19919n.m9381l()) {
                            i = 0;
                        }
                        i2 = 0;
                    } else if (!this.f19919n.m9381l()) {
                        i = this.f19919n.m9387f();
                    }
                    m9334Z(0, m9384i, i, i2);
                } else {
                    i = this.f19919n.m9387f();
                }
                i2 = 0;
                if (!this.f19918m.f19860i) {
                }
                m9334Z(0, m9384i, i, i2);
            }
        }
        i = 0;
        i2 = 0;
        m9334Z(0, m9384i, i, i2);
    }

    /* renamed from: n0 */
    private void m9307n0() {
        int intValue;
        int intValue2;
        float f;
        if (this.f19918m.f19871t.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f19918m.f19871t.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f19918m.f19852a);
                Integer valueOf2 = Integer.valueOf(this.f19918m.f19869r);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    Integer key2 = entry2.getKey();
                    valueOf2 = entry2.getValue();
                    valueOf = key2;
                }
                if (key != null) {
                    if (Math.abs(this.f19918m.f19872u - 0.0f) == 0.0f) {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19918m.f19855d;
                    } else {
                        intValue = valueOf.intValue();
                        intValue2 = valueOf2.intValue();
                        f = this.f19918m.f19872u;
                    }
                    key.setBackgroundColor(C1025a.m23071a(intValue, intValue2, f));
                }
            }
        }
    }

    /* renamed from: o0 */
    private void m9305o0() {
        C5151a c5151a = new C5151a(this.f19906a);
        this.f19919n = c5151a;
        if (!this.f19926u || this.f19927v) {
            this.f19922q = c5151a.m9392a();
        }
    }

    /* renamed from: p0 */
    private void m9303p0() {
        m9332b();
        if (Build.VERSION.SDK_INT >= 19) {
            m9305o0();
            C5160h c5160h = this.f19913h;
            if (c5160h == null) {
                return;
            }
            if (this.f19915j) {
                c5160h.f19918m = this.f19918m;
            }
            if (!this.f19917l || !c5160h.f19928w) {
                return;
            }
            c5160h.f19918m.f19843H = false;
        }
    }

    /* renamed from: q0 */
    public static C5160h m9301q0(Activity activity) {
        return m9292x().m9251b(activity);
    }

    /* renamed from: r0 */
    public static C5160h m9299r0(androidx.fragment.app.DialogFragment dialogFragment) {
        return m9292x().m9250c(dialogFragment, false);
    }

    /* renamed from: s0 */
    public static C5160h m9297s0(Fragment fragment) {
        return m9292x().m9250c(fragment, false);
    }

    /* renamed from: x */
    private static C5175s m9292x() {
        return C5175s.m9247f();
    }

    @TargetApi(14)
    /* renamed from: y */
    public static int m9291y(Activity activity) {
        return new C5151a(activity).m9384i();
    }

    @TargetApi(14)
    /* renamed from: z */
    public static int m9290z(Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return m9291y(fragment.getActivity());
    }

    /* renamed from: A */
    public Fragment m9359A() {
        return this.f19907b;
    }

    /* renamed from: B */
    public Window m9358B() {
        return this.f19910e;
    }

    /* renamed from: D */
    public C5160h m9356D(EnumC5152b enumC5152b) {
        this.f19918m.f19861j = enumC5152b;
        if (Build.VERSION.SDK_INT == 19 || C5169m.m9260i()) {
            C5153c c5153c = this.f19918m;
            EnumC5152b enumC5152b2 = c5153c.f19861j;
            c5153c.f19860i = enumC5152b2 == EnumC5152b.FLAG_HIDE_NAVIGATION_BAR || enumC5152b2 == EnumC5152b.FLAG_HIDE_BAR;
        }
        return this;
    }

    /* renamed from: E */
    public void m9355E() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19918m.f19848M) {
            return;
        }
        m9303p0();
        m9337W();
        m9318i();
        m9324f();
        m9307n0();
        this.f19926u = true;
    }

    /* renamed from: I */
    public boolean m9351I() {
        return this.f19926u;
    }

    /* renamed from: J */
    public boolean m9350J() {
        return this.f19916k;
    }

    /* renamed from: M */
    public C5160h m9347M(boolean z) {
        return m9346N(z, this.f19918m.f19844I);
    }

    /* renamed from: N */
    public C5160h m9346N(boolean z, int i) {
        C5153c c5153c = this.f19918m;
        c5153c.f19843H = z;
        c5153c.f19844I = i;
        this.f19928w = z;
        return this;
    }

    /* renamed from: O */
    public C5160h m9345O(int i) {
        return m9344P(C0464b.m25682b(this.f19906a, i));
    }

    /* renamed from: P */
    public C5160h m9344P(int i) {
        this.f19918m.f19853b = i;
        return this;
    }

    /* renamed from: Q */
    public C5160h m9343Q(boolean z) {
        return m9342R(z, 0.2f);
    }

    /* renamed from: R */
    public C5160h m9342R(boolean z, float f) {
        C5153c c5153c;
        this.f19918m.f19863l = z;
        if (!z || m9349K()) {
            c5153c = this.f19918m;
            f = c5153c.f19858g;
        } else {
            c5153c = this.f19918m;
        }
        c5153c.f19857f = f;
        return this;
    }

    /* renamed from: S */
    public void m9341S(Configuration configuration) {
        if ((C5169m.m9260i() || Build.VERSION.SDK_INT == 19) && this.f19926u && !this.f19915j && this.f19918m.f19846K) {
            m9355E();
        } else {
            m9318i();
        }
    }

    /* renamed from: T */
    public void m9340T() {
        C5160h c5160h;
        m9330c();
        if (this.f19917l && (c5160h = this.f19913h) != null) {
            C5153c c5153c = c5160h.f19918m;
            c5153c.f19843H = c5160h.f19928w;
            if (c5153c.f19861j != EnumC5152b.FLAG_SHOW_BAR) {
                c5160h.m9337W();
            }
        }
        this.f19926u = false;
    }

    /* renamed from: U */
    public void m9339U() {
        if (this.f19915j || !this.f19926u || this.f19918m == null) {
            return;
        }
        if (C5169m.m9260i() && this.f19918m.f19847L) {
            m9355E();
        } else if (this.f19918m.f19861j == EnumC5152b.FLAG_SHOW_BAR) {
        } else {
            m9337W();
        }
    }

    /* renamed from: W */
    public void m9337W() {
        int i = Build.VERSION.SDK_INT;
        int i2 = LogType.UNEXP;
        if (i < 21 || C5169m.m9260i()) {
            m9353G();
        } else {
            m9320h();
            i2 = m9336X(m9331b0(m9354F(LogType.UNEXP)));
        }
        this.f19911f.setSystemUiVisibility(m9357C(i2));
        m9333a0();
        if (this.f19918m.f19850O != null) {
            C5165k.m9283a().m9282b(this.f19906a.getApplication());
        }
    }

    /* renamed from: Y */
    public C5160h m9335Y(AbstractC5170n abstractC5170n) {
        if (abstractC5170n != null) {
            C5153c c5153c = this.f19918m;
            if (c5153c.f19851P == null) {
                c5153c.f19851P = abstractC5170n;
            }
        } else {
            C5153c c5153c2 = this.f19918m;
            if (c5153c2.f19851P != null) {
                c5153c2.f19851P = null;
            }
        }
        return this;
    }

    @Override // com.gyf.immersionbar.AbstractC5172p
    /* renamed from: a */
    public void mo9254a(boolean z) {
        View findViewById = this.f19911f.findViewById(C5155e.f19889b);
        if (findViewById != null) {
            this.f19919n = new C5151a(this.f19906a);
            int paddingBottom = this.f19912g.getPaddingBottom();
            int paddingRight = this.f19912g.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!m9328d(this.f19911f.findViewById(16908290))) {
                    if (this.f19920o == 0) {
                        this.f19920o = this.f19919n.m9389d();
                    }
                    if (this.f19921p == 0) {
                        this.f19921p = this.f19919n.m9387f();
                    }
                    if (!this.f19918m.f19860i) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.f19919n.m9381l()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f19920o;
                            layoutParams.height = paddingBottom;
                            if (this.f19918m.f19859h) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            int i = this.f19921p;
                            layoutParams.width = i;
                            if (this.f19918m.f19859h) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    m9334Z(0, this.f19912g.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            m9334Z(0, this.f19912g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    /* renamed from: h0 */
    public C5160h m9319h0(int i) {
        return m9317i0(C0464b.m25682b(this.f19906a, i));
    }

    /* renamed from: i0 */
    public C5160h m9317i0(int i) {
        this.f19918m.f19852a = i;
        return this;
    }

    /* renamed from: j0 */
    public C5160h m9315j0(boolean z) {
        return m9313k0(z, 0.2f);
    }

    /* renamed from: k0 */
    public C5160h m9313k0(boolean z, float f) {
        C5153c c5153c;
        this.f19918m.f19862k = z;
        if (!z || m9348L()) {
            c5153c = this.f19918m;
            c5153c.f19840C = c5153c.f19841D;
            f = c5153c.f19856e;
        } else {
            c5153c = this.f19918m;
        }
        c5153c.f19855d = f;
        return this;
    }

    /* renamed from: l0 */
    public C5160h m9311l0(View view) {
        return view == null ? this : m9309m0(view, true);
    }

    /* renamed from: m0 */
    public C5160h m9309m0(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.f19925t == 0) {
            this.f19925t = 1;
        }
        C5153c c5153c = this.f19918m;
        c5153c.f19877z = view;
        c5153c.f19868q = z;
        return this;
    }

    /* renamed from: n */
    public C5160h m9308n(boolean z) {
        this.f19918m.f19859h = z;
        return this;
    }

    /* renamed from: o */
    public int m9306o() {
        return this.f19922q;
    }

    /* renamed from: p */
    public Activity m9304p() {
        return this.f19906a;
    }

    /* renamed from: q */
    public C5151a m9302q() {
        if (this.f19919n == null) {
            this.f19919n = new C5151a(this.f19906a);
        }
        return this.f19919n;
    }

    /* renamed from: r */
    public C5153c m9300r() {
        return this.f19918m;
    }

    @Override // java.lang.Runnable
    public void run() {
        m9338V();
    }

    /* renamed from: s */
    public android.app.Fragment m9298s() {
        return this.f19908c;
    }

    /* renamed from: t */
    public int m9296t() {
        return this.f19905A;
    }

    /* renamed from: u */
    public int m9295u() {
        return this.f19929x;
    }

    /* renamed from: v */
    public int m9294v() {
        return this.f19931z;
    }

    /* renamed from: w */
    public int m9293w() {
        return this.f19930y;
    }
}
