package p067e.p248k.p249a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.FloatRange;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.p001v4.app.DialogFragment;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.graphics.ColorUtils;
import android.support.p001v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.R$id;
import java.util.HashMap;
import java.util.Map;

@TargetApi(19)
/* renamed from: e.k.a.g */
/* loaded from: classes.dex */
public final class ImmersionBar implements ImmersionCallback {

    /* renamed from: b */
    public Activity f17097b;

    /* renamed from: c */
    public Fragment f17098c;

    /* renamed from: d */
    public android.app.Fragment f17099d;

    /* renamed from: e */
    public Dialog f17100e;

    /* renamed from: f */
    public Window f17101f;

    /* renamed from: g */
    public ViewGroup f17102g;

    /* renamed from: h */
    public ViewGroup f17103h;

    /* renamed from: i */
    public ImmersionBar f17104i;

    /* renamed from: j */
    public boolean f17105j;

    /* renamed from: k */
    public boolean f17106k;

    /* renamed from: l */
    public boolean f17107l;

    /* renamed from: m */
    public BarParams f17108m;

    /* renamed from: n */
    public BarConfig f17109n;

    /* renamed from: o */
    public int f17110o;

    /* renamed from: p */
    public int f17111p;

    /* renamed from: q */
    public int f17112q;

    /* renamed from: r */
    public FitsKeyboard f17113r;

    /* renamed from: s */
    public int f17114s;

    /* renamed from: t */
    public boolean f17115t;

    /* renamed from: u */
    public boolean f17116u;

    /* renamed from: v */
    public boolean f17117v;

    /* renamed from: w */
    public int f17118w;

    /* renamed from: x */
    public int f17119x;

    /* renamed from: y */
    public int f17120y;

    /* renamed from: z */
    public int f17121z;

    /* compiled from: ImmersionBar.java */
    /* renamed from: e.k.a.g$a */
    /* loaded from: classes.dex */
    public static class RunnableC4700a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup.LayoutParams f17122b;

        /* renamed from: c */
        public final /* synthetic */ View f17123c;

        /* renamed from: d */
        public final /* synthetic */ int f17124d;

        /* renamed from: e */
        public final /* synthetic */ Integer f17125e;

        public RunnableC4700a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f17122b = layoutParams;
            this.f17123c = view;
            this.f17124d = i;
            this.f17125e = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17122b.height = (this.f17123c.getHeight() + this.f17124d) - this.f17125e.intValue();
            View view = this.f17123c;
            view.setPadding(view.getPaddingLeft(), (this.f17123c.getPaddingTop() + this.f17124d) - this.f17125e.intValue(), this.f17123c.getPaddingRight(), this.f17123c.getPaddingBottom());
            this.f17123c.setLayoutParams(this.f17122b);
        }
    }

    /* compiled from: ImmersionBar.java */
    /* renamed from: e.k.a.g$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4701b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17126a = new int[BarHide.values().length];

        static {
            try {
                f17126a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17126a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17126a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17126a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ImmersionBar(Activity activity) {
        this.f17105j = false;
        this.f17106k = false;
        this.f17107l = false;
        this.f17110o = 0;
        this.f17111p = 0;
        this.f17112q = 0;
        this.f17113r = null;
        new HashMap();
        this.f17114s = 0;
        this.f17115t = false;
        this.f17116u = false;
        this.f17117v = false;
        this.f17118w = 0;
        this.f17119x = 0;
        this.f17120y = 0;
        this.f17121z = 0;
        this.f17097b = activity;
        m5086a(this.f17097b.getWindow());
    }

    /* renamed from: M */
    public static RequestManagerRetriever m5096M() {
        return RequestManagerRetriever.m5006a();
    }

    /* renamed from: N */
    public static boolean m5095N() {
        return OSUtils.m5009l() || Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: O */
    public static boolean m5094O() {
        return OSUtils.m5009l() || OSUtils.m5011j() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: b */
    public static ImmersionBar m5078b(@NonNull Activity activity) {
        return m5096M().m5005a(activity);
    }

    /* renamed from: c */
    public static void m5071c(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i));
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
    }

    /* renamed from: A */
    public void m5108A() {
        ImmersionBar gVar;
        m5080b();
        if (this.f17107l && (gVar = this.f17104i) != null) {
            BarParams bVar = gVar.f17108m;
            bVar.f17046G = gVar.f17117v;
            if (bVar.f17064k != BarHide.FLAG_SHOW_BAR) {
                gVar.m5104E();
            }
        }
        this.f17115t = false;
    }

    /* renamed from: B */
    public void m5107B() {
        if (!this.f17105j && this.f17115t && this.f17108m != null) {
            if (OSUtils.m5013h() && this.f17108m.f17050K) {
                m5045w();
            } else if (this.f17108m.f17064k != BarHide.FLAG_SHOW_BAR) {
                m5104E();
            }
        }
    }

    /* renamed from: C */
    public final void m5106C() {
        m5098K();
        m5057k();
        if (!this.f17105j && OSUtils.m5013h()) {
            m5058j();
        }
    }

    /* renamed from: D */
    public ImmersionBar m5105D() {
        this.f17108m = new BarParams();
        this.f17114s = 0;
        return this;
    }

    /* renamed from: E */
    public void m5104E() {
        int i = 256;
        if (Build.VERSION.SDK_INT < 21 || OSUtils.m5013h()) {
            m5044x();
        } else {
            m5065f();
            i = m5066e(m5064f(m5079b(256)));
        }
        this.f17102g.setSystemUiVisibility(m5092a(i));
        m5103F();
        if (this.f17108m.f17053N != null) {
            NavigationBarObserver.m5035a().m5034a(this.f17097b.getApplication());
        }
    }

    /* renamed from: F */
    public final void m5103F() {
        if (OSUtils.m5009l()) {
            SpecialBarFontUtils.m4991a(this.f17101f, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f17108m.f17065l);
            BarParams bVar = this.f17108m;
            if (bVar.f17048I) {
                SpecialBarFontUtils.m4991a(this.f17101f, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.f17066m);
            }
        }
        if (OSUtils.m5011j()) {
            BarParams bVar2 = this.f17108m;
            int i = bVar2.f17043D;
            if (i != 0) {
                SpecialBarFontUtils.m4996a(this.f17097b, i);
            } else {
                SpecialBarFontUtils.m4995a(this.f17097b, bVar2.f17065l);
            }
        }
    }

    /* renamed from: G */
    public final void m5102G() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.f17102g.findViewById(C4697d.f17081b);
        if (findViewById == null) {
            findViewById = new View(this.f17097b);
            findViewById.setId(C4697d.f17081b);
            this.f17102g.addView(findViewById);
        }
        if (this.f17109n.m5127f()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f17109n.m5134b());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f17109n.m5131c(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        BarParams bVar = this.f17108m;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f17056c, bVar.f17073t, bVar.f17060g));
        BarParams bVar2 = this.f17108m;
        if (!bVar2.f17048I || !bVar2.f17049J || bVar2.f17063j) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    /* renamed from: H */
    public final void m5101H() {
        View findViewById = this.f17102g.findViewById(C4697d.f17080a);
        if (findViewById == null) {
            findViewById = new View(this.f17097b);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f17109n.m5129d());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(C4697d.f17080a);
            this.f17102g.addView(findViewById);
        }
        BarParams bVar = this.f17108m;
        if (bVar.f17071r) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f17055b, bVar.f17072s, bVar.f17058e));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f17055b, 0, bVar.f17058e));
        }
    }

    /* renamed from: I */
    public final void m5100I() {
        if (this.f17108m.f17074u.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f17108m.f17074u.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f17108m.f17055b);
                Integer valueOf2 = Integer.valueOf(this.f17108m.f17072s);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.f17108m.f17075v - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f17108m.f17058e));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f17108m.f17075v));
                    }
                }
            }
        }
    }

    /* renamed from: J */
    public ImmersionBar m5099J() {
        BarParams mBarParams = this.f17108m;
        mBarParams.f17055b = 0;
        mBarParams.f17056c = 0;
        mBarParams.f17062i = true;
        return this;
    }

    /* renamed from: K */
    public final void m5098K() {
        this.f17109n = new BarConfig(this.f17097b);
        if (!this.f17115t || this.f17116u) {
            this.f17112q = this.f17109n.m5138a();
        }
    }

    /* renamed from: L */
    public final void m5097L() {
        m5093a();
        if (Build.VERSION.SDK_INT >= 19) {
            m5098K();
            ImmersionBar gVar = this.f17104i;
            if (gVar != null) {
                if (this.f17105j) {
                    gVar.f17108m = this.f17108m;
                }
                if (this.f17107l) {
                    ImmersionBar gVar2 = this.f17104i;
                    if (gVar2.f17117v) {
                        gVar2.f17108m.f17046G = false;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m5088a(Configuration configuration) {
        if (!OSUtils.m5013h() && Build.VERSION.SDK_INT != 19) {
            m5063g();
        } else if (!this.f17115t || this.f17105j || !this.f17108m.f17049J) {
            m5063g();
        } else {
            m5045w();
        }
    }

    /* renamed from: d */
    public final void m5069d() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.f17105j) {
            ImmersionBar gVar = this.f17104i;
            if (gVar == null) {
                return;
            }
            if (gVar.f17108m.f17046G) {
                if (gVar.f17113r == null) {
                    gVar.f17113r = new FitsKeyboard(gVar);
                }
                ImmersionBar gVar2 = this.f17104i;
                gVar2.f17113r.m5110a(gVar2.f17108m.f17047H);
                return;
            }
            FitsKeyboard fVar = gVar.f17113r;
            if (fVar != null) {
                fVar.m5109b();
            }
        } else if (this.f17108m.f17046G) {
            if (this.f17113r == null) {
                this.f17113r = new FitsKeyboard(this);
            }
            this.f17113r.m5110a(this.f17108m.f17047H);
        } else {
            FitsKeyboard fVar2 = this.f17113r;
            if (fVar2 != null) {
                fVar2.m5109b();
            }
        }
    }

    /* renamed from: e */
    public final int m5066e(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f17108m.f17066m) ? i : i | 16;
    }

    /* renamed from: f */
    public final void m5065f() {
        if (Build.VERSION.SDK_INT >= 28 && !this.f17115t) {
            WindowManager.LayoutParams attributes = this.f17101f.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.f17101f.setAttributes(attributes);
        }
    }

    /* renamed from: g */
    public final void m5063g() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || OSUtils.m5013h()) {
                m5059i();
            } else {
                m5061h();
            }
            m5067e();
        }
    }

    /* renamed from: h */
    public final void m5061h() {
        m5098K();
        if (m5087a(this.f17102g.findViewById(16908290))) {
            m5091a(0, 0, 0, 0);
            return;
        }
        int d = (!this.f17108m.f17079z || this.f17114s != 4) ? 0 : this.f17109n.m5129d();
        if (this.f17108m.f17045F) {
            d = this.f17109n.m5129d() + this.f17112q;
        }
        m5091a(0, d, 0, 0);
    }

    /* renamed from: i */
    public final void m5059i() {
        if (this.f17108m.f17045F) {
            this.f17116u = true;
            this.f17103h.post(this);
            return;
        }
        this.f17116u = false;
        m5106C();
    }

    /* renamed from: j */
    public final void m5058j() {
        View findViewById = this.f17102g.findViewById(C4697d.f17081b);
        BarParams bVar = this.f17108m;
        if (!bVar.f17048I || !bVar.f17049J) {
            EMUI3NavigationBarObserver.m5116a().m5113b(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            EMUI3NavigationBarObserver.m5116a().m5114a(this);
            EMUI3NavigationBarObserver.m5116a().m5115a(this.f17097b.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5057k() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f17102g
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = m5087a(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            r5.m5091a(r1, r1, r1, r1)
            return
        L_0x0014:
            e.k.a.b r0 = r5.f17108m
            boolean r0 = r0.f17079z
            if (r0 == 0) goto L_0x0026
            int r0 = r5.f17114s
            r2 = 4
            if (r0 != r2) goto L_0x0026
            e.k.a.a r0 = r5.f17109n
            int r0 = r0.m5129d()
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            e.k.a.b r2 = r5.f17108m
            boolean r2 = r2.f17045F
            if (r2 == 0) goto L_0x0036
            e.k.a.a r0 = r5.f17109n
            int r0 = r0.m5129d()
            int r2 = r5.f17112q
            int r0 = r0 + r2
        L_0x0036:
            e.k.a.a r2 = r5.f17109n
            boolean r2 = r2.m5128e()
            if (r2 == 0) goto L_0x0086
            e.k.a.b r2 = r5.f17108m
            boolean r3 = r2.f17048I
            if (r3 == 0) goto L_0x0086
            boolean r3 = r2.f17049J
            if (r3 == 0) goto L_0x0086
            boolean r2 = r2.f17062i
            if (r2 != 0) goto L_0x0064
            e.k.a.a r2 = r5.f17109n
            boolean r2 = r2.m5127f()
            if (r2 == 0) goto L_0x005d
            e.k.a.a r2 = r5.f17109n
            int r2 = r2.m5134b()
            r3 = r2
            r2 = 0
            goto L_0x0066
        L_0x005d:
            e.k.a.a r2 = r5.f17109n
            int r2 = r2.m5131c()
            goto L_0x0065
        L_0x0064:
            r2 = 0
        L_0x0065:
            r3 = 0
        L_0x0066:
            e.k.a.b r4 = r5.f17108m
            boolean r4 = r4.f17063j
            if (r4 == 0) goto L_0x0077
            e.k.a.a r4 = r5.f17109n
            boolean r4 = r4.m5127f()
            if (r4 == 0) goto L_0x0075
            goto L_0x0087
        L_0x0075:
            r2 = 0
            goto L_0x0088
        L_0x0077:
            e.k.a.a r4 = r5.f17109n
            boolean r4 = r4.m5127f()
            if (r4 != 0) goto L_0x0088
            e.k.a.a r2 = r5.f17109n
            int r2 = r2.m5131c()
            goto L_0x0088
        L_0x0086:
            r2 = 0
        L_0x0087:
            r3 = 0
        L_0x0088:
            r5.m5091a(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p248k.p249a.ImmersionBar.m5057k():void");
    }

    /* renamed from: l */
    public int m5056l() {
        return this.f17112q;
    }

    /* renamed from: m */
    public Activity m5055m() {
        return this.f17097b;
    }

    /* renamed from: n */
    public BarConfig m5054n() {
        if (this.f17109n == null) {
            this.f17109n = new BarConfig(this.f17097b);
        }
        return this.f17109n;
    }

    /* renamed from: o */
    public BarParams m5053o() {
        return this.f17108m;
    }

    @Override // p067e.p248k.p249a.OnNavigationBarListener
    public void onNavigationBarChange(boolean z) {
        View findViewById = this.f17102g.findViewById(C4697d.f17081b);
        if (findViewById != null) {
            this.f17109n = new BarConfig(this.f17097b);
            int paddingBottom = this.f17103h.getPaddingBottom();
            int paddingRight = this.f17103h.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!m5087a(this.f17102g.findViewById(16908290))) {
                    if (this.f17110o == 0) {
                        this.f17110o = this.f17109n.m5134b();
                    }
                    if (this.f17111p == 0) {
                        this.f17111p = this.f17109n.m5131c();
                    }
                    if (!this.f17108m.f17063j) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.f17109n.m5127f()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.f17110o;
                            layoutParams.height = paddingBottom;
                            if (this.f17108m.f17062i) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            paddingRight = this.f17111p;
                            layoutParams.width = paddingRight;
                            if (this.f17108m.f17062i) {
                                paddingRight = 0;
                            }
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    m5091a(0, this.f17103h.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            m5091a(0, this.f17103h.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    /* renamed from: p */
    public android.app.Fragment m5052p() {
        return this.f17099d;
    }

    /* renamed from: q */
    public int m5051q() {
        return this.f17121z;
    }

    /* renamed from: r */
    public int m5050r() {
        return this.f17118w;
    }

    @Override // java.lang.Runnable
    public void run() {
        m5106C();
    }

    /* renamed from: s */
    public int m5049s() {
        return this.f17120y;
    }

    /* renamed from: t */
    public int m5048t() {
        return this.f17119x;
    }

    /* renamed from: u */
    public Fragment m5047u() {
        return this.f17098c;
    }

    /* renamed from: v */
    public Window m5046v() {
        return this.f17101f;
    }

    /* renamed from: w */
    public void m5045w() {
        if (Build.VERSION.SDK_INT >= 19 && this.f17108m.f17051L) {
            m5097L();
            m5104E();
            m5063g();
            m5069d();
            m5100I();
            this.f17115t = true;
        }
    }

    /* renamed from: x */
    public final void m5044x() {
        this.f17101f.addFlags(67108864);
        m5101H();
        if (this.f17109n.m5128e() || OSUtils.m5013h()) {
            BarParams bVar = this.f17108m;
            if (!bVar.f17048I || !bVar.f17049J) {
                this.f17101f.clearFlags(134217728);
            } else {
                this.f17101f.addFlags(134217728);
            }
            if (this.f17110o == 0) {
                this.f17110o = this.f17109n.m5134b();
            }
            if (this.f17111p == 0) {
                this.f17111p = this.f17109n.m5131c();
            }
            m5102G();
        }
    }

    /* renamed from: y */
    public boolean m5043y() {
        return this.f17115t;
    }

    /* renamed from: z */
    public boolean m5042z() {
        return this.f17106k;
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public final int m5079b(int i) {
        if (!this.f17115t) {
            this.f17108m.f17057d = this.f17101f.getNavigationBarColor();
        }
        int i2 = i | 1024;
        BarParams bVar = this.f17108m;
        if (bVar.f17062i && bVar.f17048I) {
            i2 |= 512;
        }
        this.f17101f.clearFlags(67108864);
        if (this.f17109n.m5128e()) {
            this.f17101f.clearFlags(134217728);
        }
        this.f17101f.addFlags(Integer.MIN_VALUE);
        BarParams bVar2 = this.f17108m;
        if (bVar2.f17071r) {
            this.f17101f.setStatusBarColor(ColorUtils.blendARGB(bVar2.f17055b, bVar2.f17072s, bVar2.f17058e));
        } else {
            this.f17101f.setStatusBarColor(ColorUtils.blendARGB(bVar2.f17055b, 0, bVar2.f17058e));
        }
        BarParams bVar3 = this.f17108m;
        if (bVar3.f17048I) {
            this.f17101f.setNavigationBarColor(ColorUtils.blendARGB(bVar3.f17056c, bVar3.f17073t, bVar3.f17060g));
        } else {
            this.f17101f.setNavigationBarColor(bVar3.f17057d);
        }
        return i2;
    }

    /* renamed from: e */
    public final void m5067e() {
        int a = this.f17108m.f17042C ? m5090a(this.f17097b) : 0;
        int i = this.f17114s;
        if (i == 1) {
            m5077b(this.f17097b, a, this.f17108m.f17040A);
        } else if (i == 2) {
            m5071c(this.f17097b, a, this.f17108m.f17040A);
        } else if (i == 3) {
            m5089a(this.f17097b, a, this.f17108m.f17041B);
        }
    }

    /* renamed from: f */
    public final int m5064f(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f17108m.f17065l) ? i : i | 8192;
    }

    /* renamed from: a */
    public final void m5093a() {
        int i;
        int i2;
        BarParams bVar = this.f17108m;
        boolean z = true;
        if (bVar.f17067n && (i2 = bVar.f17055b) != 0) {
            m5075b(i2 > -4539718, this.f17108m.f17069p);
        }
        BarParams bVar2 = this.f17108m;
        if (bVar2.f17068o && (i = bVar2.f17056c) != 0) {
            if (i <= -4539718) {
                z = false;
            }
            m5083a(z, this.f17108m.f17070q);
        }
    }

    /* renamed from: g */
    public ImmersionBar m5062g(@ColorRes int i) {
        m5060h(ContextCompat.getColor(this.f17097b, i));
        return this;
    }

    /* renamed from: h */
    public ImmersionBar m5060h(@ColorInt int i) {
        this.f17108m.f17055b = i;
        return this;
    }

    /* renamed from: a */
    public final int m5092a(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C4701b.f17126a[this.f17108m.f17064k.ordinal()];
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

    /* renamed from: a */
    public final void m5091a(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f17103h;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f17118w = i;
        this.f17119x = i2;
        this.f17120y = i3;
        this.f17121z = i4;
    }

    /* renamed from: c */
    public final void m5073c() {
        if (this.f17104i == null) {
            this.f17104i = m5078b(this.f17097b);
        }
        ImmersionBar gVar = this.f17104i;
        if (gVar != null && !gVar.f17115t) {
            gVar.m5045w();
        }
    }

    /* renamed from: b */
    public final void m5080b() {
        if (this.f17097b != null) {
            FitsKeyboard fVar = this.f17113r;
            if (fVar != null) {
                fVar.m5111a();
                this.f17113r = null;
            }
            EMUI3NavigationBarObserver.m5116a().m5113b(this);
            NavigationBarObserver.m5035a().removeOnNavigationBarListener(this.f17108m.f17053N);
        }
    }

    /* renamed from: d */
    public ImmersionBar m5068d(@ColorInt int i) {
        this.f17108m.f17056c = i;
        return this;
    }

    public ImmersionBar(Fragment fragment) {
        this.f17105j = false;
        this.f17106k = false;
        this.f17107l = false;
        this.f17110o = 0;
        this.f17111p = 0;
        this.f17112q = 0;
        this.f17113r = null;
        new HashMap();
        this.f17114s = 0;
        this.f17115t = false;
        this.f17116u = false;
        this.f17117v = false;
        this.f17118w = 0;
        this.f17119x = 0;
        this.f17120y = 0;
        this.f17121z = 0;
        this.f17105j = true;
        this.f17097b = fragment.getActivity();
        this.f17098c = fragment;
        m5073c();
        m5086a(this.f17097b.getWindow());
    }

    /* renamed from: a */
    public static void m5089a(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i));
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
    }

    /* renamed from: c */
    public ImmersionBar m5072c(@ColorRes int i) {
        m5068d(ContextCompat.getColor(this.f17097b, i));
        return this;
    }

    /* renamed from: c */
    public ImmersionBar m5070c(boolean z) {
        m5075b(z, 0.2f);
        return this;
    }

    /* renamed from: b */
    public static void m5077b(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.immersion_fits_layout_overlap, Integer.valueOf(i));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        }
                        int i2 = layoutParams.height;
                        if (i2 == -2 || i2 == -1) {
                            view.post(new RunnableC4700a(layoutParams, view, i, num));
                        } else {
                            layoutParams.height = i2 + (i - num.intValue());
                            view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                            view.setLayoutParams(layoutParams);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m5087a(View view) {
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
                if (((childAt instanceof DrawerLayout) && m5087a(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public ImmersionBar(android.app.Fragment fragment) {
        this.f17105j = false;
        this.f17106k = false;
        this.f17107l = false;
        this.f17110o = 0;
        this.f17111p = 0;
        this.f17112q = 0;
        this.f17113r = null;
        new HashMap();
        this.f17114s = 0;
        this.f17115t = false;
        this.f17116u = false;
        this.f17117v = false;
        this.f17118w = 0;
        this.f17119x = 0;
        this.f17120y = 0;
        this.f17121z = 0;
        this.f17105j = true;
        this.f17097b = fragment.getActivity();
        this.f17099d = fragment;
        m5073c();
        m5086a(this.f17097b.getWindow());
    }

    @TargetApi(14)
    /* renamed from: a */
    public static int m5090a(@NonNull Activity activity) {
        return new BarConfig(activity).m5129d();
    }

    /* renamed from: b */
    public ImmersionBar m5076b(boolean z) {
        this.f17108m.f17062i = z;
        return this;
    }

    /* renamed from: b */
    public ImmersionBar m5075b(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        this.f17108m.f17065l = z;
        if (!z || m5094O()) {
            BarParams bVar = this.f17108m;
            bVar.f17043D = bVar.f17044E;
            bVar.f17058e = bVar.f17059f;
        } else {
            this.f17108m.f17058e = f;
        }
        return this;
    }

    /* renamed from: a */
    public final void m5086a(Window window) {
        this.f17101f = window;
        this.f17108m = new BarParams();
        this.f17102g = (ViewGroup) this.f17101f.getDecorView();
        this.f17103h = (ViewGroup) this.f17102g.findViewById(16908290);
    }

    /* renamed from: a */
    public ImmersionBar m5083a(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        this.f17108m.f17066m = z;
        if (!z || m5095N()) {
            BarParams bVar = this.f17108m;
            bVar.f17060g = bVar.f17061h;
        } else {
            this.f17108m.f17060g = f;
        }
        return this;
    }

    /* renamed from: b */
    public ImmersionBar m5074b(boolean z, @ColorInt int i) {
        m5081a(z, i, -16777216, 0.0f);
        return this;
    }

    /* renamed from: a */
    public ImmersionBar m5085a(BarHide barHide) {
        this.f17108m.f17064k = barHide;
        if (Build.VERSION.SDK_INT == 19 || OSUtils.m5013h()) {
            BarParams bVar = this.f17108m;
            BarHide barHide2 = bVar.f17064k;
            bVar.f17063j = barHide2 == BarHide.FLAG_HIDE_NAVIGATION_BAR || barHide2 == BarHide.FLAG_HIDE_BAR;
        }
        return this;
    }

    /* renamed from: a */
    public ImmersionBar m5084a(boolean z) {
        BarParams bVar = this.f17108m;
        bVar.f17079z = z;
        if (!bVar.f17079z) {
            this.f17114s = 0;
        } else if (this.f17114s == 0) {
            this.f17114s = 4;
        }
        return this;
    }

    /* renamed from: a */
    public ImmersionBar m5082a(boolean z, @ColorRes int i) {
        m5074b(z, ContextCompat.getColor(this.f17097b, i));
        return this;
    }

    public ImmersionBar(DialogFragment dialogFragment) {
        this.f17105j = false;
        this.f17106k = false;
        this.f17107l = false;
        this.f17110o = 0;
        this.f17111p = 0;
        this.f17112q = 0;
        this.f17113r = null;
        new HashMap();
        this.f17114s = 0;
        this.f17115t = false;
        this.f17116u = false;
        this.f17117v = false;
        this.f17118w = 0;
        this.f17119x = 0;
        this.f17120y = 0;
        this.f17121z = 0;
        this.f17107l = true;
        this.f17106k = true;
        this.f17097b = dialogFragment.getActivity();
        this.f17098c = dialogFragment;
        this.f17100e = dialogFragment.getDialog();
        m5073c();
        m5086a(this.f17100e.getWindow());
    }

    /* renamed from: a */
    public ImmersionBar m5081a(boolean z, @ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        BarParams bVar = this.f17108m;
        bVar.f17079z = z;
        bVar.f17076w = i;
        bVar.f17077x = i2;
        bVar.f17078y = f;
        if (!bVar.f17079z) {
            this.f17114s = 0;
        } else if (this.f17114s == 0) {
            this.f17114s = 4;
        }
        ViewGroup viewGroup = this.f17103h;
        BarParams bVar2 = this.f17108m;
        viewGroup.setBackgroundColor(ColorUtils.blendARGB(bVar2.f17076w, bVar2.f17077x, bVar2.f17078y));
        return this;
    }

    public ImmersionBar(android.app.DialogFragment dialogFragment) {
        this.f17105j = false;
        this.f17106k = false;
        this.f17107l = false;
        this.f17110o = 0;
        this.f17111p = 0;
        this.f17112q = 0;
        this.f17113r = null;
        new HashMap();
        this.f17114s = 0;
        this.f17115t = false;
        this.f17116u = false;
        this.f17117v = false;
        this.f17118w = 0;
        this.f17119x = 0;
        this.f17120y = 0;
        this.f17121z = 0;
        this.f17107l = true;
        this.f17106k = true;
        this.f17097b = dialogFragment.getActivity();
        this.f17099d = dialogFragment;
        this.f17100e = dialogFragment.getDialog();
        m5073c();
        m5086a(this.f17100e.getWindow());
    }
}
