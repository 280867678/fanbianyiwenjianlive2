package tencent.p361kr;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarXObserver;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import tencent.p052b1.LifecycleOwner;
import tencent.p179f0.ContextCompat;
import tencent.p299ir.UltimateBarX;
import tencent.p299ir.UltimateBarXManager;
import tencent.p330jr.BarBackground;
import tencent.p330jr.BarConfig;
import tencent.p331js.RxJavaPlugins;
import tencent.p423mr.AbstractC3316g;
import tencent.p423mr.ActivityTag;
import tencent.p423mr.Creator;
import tencent.p423mr.FragmentTag;
import tencent.p423mr.FrameLayoutCreator;
import tencent.p423mr.RelativeLayoutCreator;
import tencent.p455ns.AbstractC3560e;
import tencent.p455ns.Unit;
import tencent.p670uq.C5659d;
import tencent.p672us.AbstractC5675l;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kr.a */
/* loaded from: classes.dex */
public final class Core {

    /* renamed from: a */
    public static final AbstractC3560e f12960a = RxJavaPlugins.m7682i(C2991d.f12963a);

    /* compiled from: Core.kt */
    /* renamed from: tencent.kr.a$a */
    /* loaded from: classes.dex */
    public static final class C2988a extends Lambda implements AbstractC5675l<Integer, Unit> {
        public final /* synthetic */ ActivityC6903p $this_addKeyboardListener$inlined;
        public final /* synthetic */ View $this_run;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2988a(View view, ActivityC6903p pVar) {
            super(1);
            this.$this_run = view;
            this.$this_addKeyboardListener$inlined = pVar;
        }

        @Override // tencent.p672us.AbstractC5675l
        /* renamed from: a */
        public Unit mo49a(Integer num) {
            WindowManager.LayoutParams attributes;
            ViewGroup.LayoutParams layoutParams;
            int intValue = num.intValue();
            Window window = this.$this_addKeyboardListener$inlined.getWindow();
            if (!(window == null || (attributes = window.getAttributes()) == null)) {
                int i = attributes.softInputMode;
                boolean z = false;
                if (i != ((i & (-17)) | 0)) {
                    z = true;
                }
                if (z && (layoutParams = this.$this_run.getLayoutParams()) != null) {
                    layoutParams.height = this.$this_run.getHeight() - intValue;
                    this.$this_run.setLayoutParams(layoutParams);
                }
            }
            return Unit.f15028a;
        }
    }

    /* compiled from: Core.kt */
    /* renamed from: tencent.kr.a$b */
    /* loaded from: classes.dex */
    public static final class C2989b extends Lambda implements AbstractC5675l<Integer, Unit> {
        public final /* synthetic */ ActivityC6903p $this_addKeyboardListener$inlined;
        public final /* synthetic */ View $this_run;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2989b(View view, ActivityC6903p pVar) {
            super(1);
            this.$this_run = view;
            this.$this_addKeyboardListener$inlined = pVar;
        }

        @Override // tencent.p672us.AbstractC5675l
        /* renamed from: a */
        public Unit mo49a(Integer num) {
            WindowManager.LayoutParams attributes;
            ViewGroup.LayoutParams layoutParams;
            int intValue = num.intValue();
            Window window = this.$this_addKeyboardListener$inlined.getWindow();
            if (!(window == null || (attributes = window.getAttributes()) == null)) {
                int i = attributes.softInputMode;
                boolean z = false;
                if (i != ((i & (-17)) | 0)) {
                    z = true;
                }
                if (z && (layoutParams = this.$this_run.getLayoutParams()) != null) {
                    layoutParams.height = intValue;
                    this.$this_run.setLayoutParams(layoutParams);
                }
            }
            return Unit.f15028a;
        }
    }

    /* compiled from: Core.kt */
    /* renamed from: tencent.kr.a$c */
    /* loaded from: classes.dex */
    public static final class RunnableC2990c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f12961a;

        /* renamed from: b */
        public final /* synthetic */ int f12962b;

        public RunnableC2990c(View view, int i) {
            this.f12961a = view;
            this.f12962b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f12961a;
            view.setPadding(((BottomNavigationView) view).getPaddingLeft(), ((BottomNavigationView) this.f12961a).getPaddingTop(), ((BottomNavigationView) this.f12961a).getPaddingRight(), this.f12962b);
        }
    }

    /* compiled from: Core.kt */
    /* renamed from: tencent.kr.a$d */
    /* loaded from: classes.dex */
    public static final class C2991d extends Lambda implements Functions<UltimateBarXManager> {

        /* renamed from: a */
        public static final C2991d f12963a = new C2991d();

        public C2991d() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public UltimateBarXManager mo62b() {
            UltimateBarXManager.C2484a aVar = UltimateBarXManager.C2484a.f10982b;
            return UltimateBarXManager.C2484a.f10981a;
        }
    }

    /* renamed from: a */
    public static final ViewGroup m7324a(Fragment mVar) {
        View N0 = mVar.m944N0();
        C5964j.m2156b(N0, "requireView()");
        if (N0 instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) N0;
            if (C5964j.m2157a(frameLayout.getTag(), "com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper")) {
                frameLayout.setClipToPadding(false);
                return (ViewGroup) N0;
            }
        }
        FrameLayout frameLayout2 = new FrameLayout(mVar.m946M0());
        frameLayout2.setClipToPadding(false);
        frameLayout2.setTag("com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper");
        frameLayout2.setTag(R.id.fragment_container_view_tag, mVar);
        ViewParent parent = N0.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int indexOfChild = viewGroup.indexOfChild(N0);
            viewGroup.removeViewAt(indexOfChild);
            viewGroup.addView(frameLayout2, indexOfChild);
        }
        frameLayout2.addView(N0);
        ((Field) m7319f().f10974c.getValue()).set(mVar, frameLayout2);
        return frameLayout2;
    }

    /* renamed from: b */
    public static final void m7323b(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$addKeyboardListener");
        View h = C5659d.m2996h(pVar);
        if (h != null) {
            C2988a aVar = new C2988a(h, pVar);
            C5964j.m2153e(h, "$this$onKeyboardOpen");
            tencent.p268hr.View.m8225d(h);
            h.setTag(R.id.kbl_open_keyboard, aVar);
            C2989b bVar = new C2989b(h, pVar);
            C5964j.m2153e(h, "$this$onKeyboardClose");
            tencent.p268hr.View.m8225d(h);
            h.setTag(R.id.kbl_close_keyboard, bVar);
        }
    }

    /* renamed from: c */
    public static final void m7322c(LifecycleOwner gVar, boolean z) {
        C5964j.m2152f(gVar, "$this$addObserver");
        UltimateBarXManager f = m7319f();
        Objects.requireNonNull(f);
        C5964j.m2152f(gVar, "owner");
        Boolean bool = f.m8091a().get(String.valueOf(gVar.hashCode()));
        if (!(bool != null ? bool.booleanValue() : false)) {
            gVar.mo839e().mo9812a(new UltimateBarXObserver(z));
            UltimateBarXManager f2 = m7319f();
            Objects.requireNonNull(f2);
            C5964j.m2152f(gVar, "owner");
            f2.m8091a().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
        }
    }

    /* renamed from: d */
    public static final void m7321d(View view) {
        Iterator it = ((ArrayList) C5659d.m3001c(view)).iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            if (view2 instanceof BottomNavigationView) {
                view2.post(new RunnableC2990c(view2, ((BottomNavigationView) view2).getPaddingBottom()));
            }
        }
    }

    /* renamed from: e */
    public static final Creator m7320e(ViewGroup viewGroup, AbstractC3316g gVar, boolean z) {
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayoutCreator((FrameLayout) viewGroup, gVar, z);
        }
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayoutCreator((RelativeLayout) viewGroup, gVar, z);
        }
        return null;
    }

    /* renamed from: f */
    public static final UltimateBarXManager m7319f() {
        return (UltimateBarXManager) f12960a.getValue();
    }

    /* renamed from: g */
    public static final void m7318g(ViewGroup viewGroup, boolean z, boolean z2) {
        int i = 0;
        if (z) {
            int paddingLeft = viewGroup.getPaddingLeft();
            int paddingTop = viewGroup.getPaddingTop();
            if (z2) {
                i = UltimateBarX.m8094a();
            }
            viewGroup.setPadding(paddingLeft, paddingTop, i, viewGroup.getPaddingBottom());
            return;
        }
        int paddingLeft2 = viewGroup.getPaddingLeft();
        int paddingTop2 = viewGroup.getPaddingTop();
        int paddingRight = viewGroup.getPaddingRight();
        if (z2) {
            i = UltimateBarX.m8094a();
        }
        viewGroup.setPadding(paddingLeft2, paddingTop2, paddingRight, i);
    }

    /* renamed from: h */
    public static final void m7317h(ViewGroup viewGroup, boolean z) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), z ? UltimateBarX.m8093b() : 0, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
    }

    /* renamed from: i */
    public static final void m7316i(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$statusBarOnlyInitialization");
        if (!m7319f().m8089c(pVar)) {
            m7319f().m8075q(pVar);
            ViewGroup d = C5659d.m3000d(pVar);
            if (d != null) {
                d.setClipToPadding(false);
            }
            View h = C5659d.m2996h(pVar);
            if (h != null) {
                h.setFitsSystemWindows(false);
            }
            C5659d.m2993k(pVar);
            m7323b(pVar);
            m7319f().m8078n(pVar);
        }
    }

    /* renamed from: j */
    public static final void m7315j(Fragment mVar) {
        C5964j.m2152f(mVar, "$this$ultimateBarXInitialization");
        if (!m7319f().m8089c(mVar)) {
            m7324a(mVar);
            UltimateBarXManager f = m7319f();
            ActivityC6903p K0 = mVar.m950K0();
            C5964j.m2156b(K0, "requireActivity()");
            BarConfig l = f.m8080l(K0);
            BarConfig l2 = m7319f().m8080l(mVar);
            l2.f12019c = l.f12019c;
            m7319f().m8074r(mVar, l2);
            UltimateBarXManager f2 = m7319f();
            ActivityC6903p K02 = mVar.m950K0();
            C5964j.m2156b(K02, "requireActivity()");
            BarConfig g = f2.m8085g(K02);
            BarConfig g2 = m7319f().m8085g(mVar);
            g2.f12019c = g.f12019c;
            m7319f().m8077o(mVar, g2);
            View view = mVar.f25994P;
            if (view != null) {
                m7321d(view);
            }
            m7319f().m8078n(mVar);
        }
    }

    /* renamed from: k */
    public static final void m7314k(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$ultimateBarXInitialization");
        if (!m7319f().m8089c(pVar)) {
            UltimateBarXManager f = m7319f();
            Objects.requireNonNull(f);
            C5964j.m2152f(pVar, "activity");
            f.m8075q(pVar);
            C5964j.m2152f(pVar, "activity");
            BarConfig g = f.m8085g(pVar);
            BarBackground aVar = g.f12018b;
            C5964j.m2152f(pVar, "$this$originNavigationBarColor");
            Window window = pVar.getWindow();
            int navigationBarColor = window != null ? window.getNavigationBarColor() : 0;
            aVar.f12015b = -1;
            aVar.f12016c = -1;
            aVar.f12014a = navigationBarColor;
            g.f12019c = g.f12018b.f12014a > -16777216;
            f.m8077o(pVar, g);
            ViewGroup d = C5659d.m3000d(pVar);
            if (d != null) {
                d.setClipToPadding(false);
            }
            View h = C5659d.m2996h(pVar);
            if (h != null) {
                h.setFitsSystemWindows(false);
            }
            C5964j.m2152f(pVar, "$this$barTransparent");
            C5659d.m2993k(pVar);
            C5964j.m2152f(pVar, "$this$navigationBarTransparent");
            if (Build.VERSION.SDK_INT >= 29) {
                Window window2 = pVar.getWindow();
                C5964j.m2156b(window2, "window");
                window2.setNavigationBarContrastEnforced(false);
            }
            Window window3 = pVar.getWindow();
            C5964j.m2156b(window3, "window");
            window3.setNavigationBarColor(0);
            View h2 = C5659d.m2996h(pVar);
            if (h2 != null) {
                m7321d(h2);
            }
            m7323b(pVar);
            m7319f().m8078n(pVar);
        }
    }

    /* renamed from: l */
    public static final void m7313l(View view, BarConfig bVar, int i) {
        if (Build.VERSION.SDK_INT >= i || !bVar.f12019c || !m7312m(view, bVar.f12020d)) {
            m7312m(view, bVar.f12018b);
        }
    }

    /* renamed from: m */
    public static final boolean m7312m(View view, BarBackground aVar) {
        int i = aVar.f12016c;
        if (i > 0) {
            view.setBackgroundResource(i);
            return true;
        } else if (aVar.f12015b > 0) {
            Context context = view.getContext();
            C5964j.m2156b(context, UContent.f3484Q);
            int i2 = aVar.f12015b;
            C5964j.m2152f(context, "$this$getColorInt");
            Object obj = ContextCompat.f8603a;
            view.setBackgroundColor(context.getColor(i2));
            return true;
        } else {
            int i3 = aVar.f12014a;
            if (i3 > -16777217) {
                view.setBackgroundColor(i3);
                return true;
            }
            view.setBackgroundColor(0);
            return false;
        }
    }

    /* renamed from: n */
    public static final void m7311n(ActivityC6903p pVar, BarConfig bVar) {
        Creator e;
        C5964j.m2152f(pVar, "$this$updateNavigationBar");
        C5964j.m2152f(bVar, "config");
        if (m7319f().m8083i().mo7117a(pVar)) {
            boolean f = C5659d.m2998f(m7319f().m8090b());
            ViewGroup d = C5659d.m3000d(pVar);
            if (d != null) {
                m7318g(d, f, bVar.f12017a);
            }
            ViewGroup d2 = C5659d.m3000d(pVar);
            View a = (d2 == null || (e = m7320e(d2, ActivityTag.C3314a.f13990a, f)) == null) ? null : e.mo6984a(pVar, bVar.f12017a);
            if (a != null) {
                m7313l(a, bVar, 26);
            }
        }
        m7319f().m8076p(pVar);
        m7319f().m8077o(pVar, bVar);
    }

    /* renamed from: o */
    public static final void m7310o(Fragment mVar, BarConfig bVar) {
        View view;
        C5964j.m2152f(mVar, "$this$updateStatusBar");
        C5964j.m2152f(bVar, "config");
        BarConfig bVar2 = new BarConfig();
        bVar2.f12018b.m7692a();
        bVar2.f12020d.m7692a();
        bVar2.f12017a = true;
        bVar2.f12019c = false;
        bVar2.m7691a();
        bVar2.f12019c = bVar.f12019c;
        ActivityC6903p K0 = mVar.m950K0();
        C5964j.m2156b(K0, "requireActivity()");
        m7309p(K0, bVar2);
        ViewGroup a = m7324a(mVar);
        m7317h(a, bVar.f12017a);
        Creator e = m7320e(a, FragmentTag.C3315a.f13993a, C5659d.m2998f(m7319f().m8090b()));
        if (e != null) {
            Context M0 = mVar.m946M0();
            C5964j.m2156b(M0, "requireContext()");
            view = e.mo6983b(M0, bVar.f12017a);
        } else {
            view = null;
        }
        if (view != null) {
            m7313l(view, bVar, 23);
        }
        m7319f().m8073s(mVar);
        m7319f().m8074r(mVar, bVar);
    }

    /* renamed from: p */
    public static final void m7309p(ActivityC6903p pVar, BarConfig bVar) {
        Creator e;
        C5964j.m2152f(pVar, "$this$updateStatusBar");
        C5964j.m2152f(bVar, "config");
        ViewGroup d = C5659d.m3000d(pVar);
        if (d != null) {
            m7317h(d, bVar.f12017a);
        }
        boolean f = C5659d.m2998f(m7319f().m8090b());
        ViewGroup d2 = C5659d.m3000d(pVar);
        View b = (d2 == null || (e = m7320e(d2, ActivityTag.C3314a.f13990a, f)) == null) ? null : e.mo6983b(pVar, bVar.f12017a);
        if (b != null) {
            m7313l(b, bVar, 23);
        }
        m7319f().m8073s(pVar);
        m7319f().m8074r(pVar, bVar);
    }
}
