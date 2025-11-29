package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.C0351R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarXManager;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarXObserver;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarBackground;
import com.zackratos.ultimatebarx.ultimatebarx.bean.BarConfig;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Activity;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Context;
import com.zackratos.ultimatebarx.ultimatebarx.extension.ViewKt;
import com.zackratos.ultimatebarx.ultimatebarx.rom.Rom;
import com.zackratos.ultimatebarx.ultimatebarx.view.ActivityTag;
import com.zackratos.ultimatebarx.ultimatebarx.view.Creator;
import com.zackratos.ultimatebarx.ultimatebarx.view.FragmentTag;
import com.zackratos.ultimatebarx.ultimatebarx.view.FrameLayoutCreator;
import com.zackratos.ultimatebarx.ultimatebarx.view.RelativeLayoutCreator;
import com.zackratos.ultimatebarx.ultimatebarx.view.Tag;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.zackratos.ultimatebarx.ultimatebarx.core.CoreKt */
/* loaded from: classes2.dex */
public final class Core {

    /* renamed from: a */
    public static final Lazy f35070a = LazyJVM.m4423a(CoreKt$manager$2.f35077b);

    /* renamed from: a */
    public static final UltimateBarXManager m6207a() {
        return (UltimateBarXManager) f35070a.getValue();
    }

    /* renamed from: a */
    public static final void m6197a(@NotNull FragmentActivity updateNavigationBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(updateNavigationBar, "$this$updateNavigationBar");
        Intrinsics.m3921d(config, "config");
        m6191b(updateNavigationBar, config);
        m6207a().m6229i(updateNavigationBar);
        m6207a().m6248a(updateNavigationBar, config);
    }

    /* renamed from: b */
    public static final void m6192b(@NotNull FragmentActivity fragmentActivity) {
        ViewGroup b = Activity.m6171b(fragmentActivity);
        if (b != null) {
            b.setClipToPadding(false);
        }
        View f = Activity.m6167f(fragmentActivity);
        if (f != null) {
            f.setFitsSystemWindows(false);
        }
        Activity.m6176a(fragmentActivity);
    }

    /* renamed from: c */
    public static final void m6190c(@NotNull Fragment statusBarOnlyInitialization) {
        Intrinsics.m3921d(statusBarOnlyInitialization, "$this$statusBarOnlyInitialization");
        if (!m6207a().m6245b(statusBarOnlyInitialization)) {
            m6200a(statusBarOnlyInitialization);
            UltimateBarXManager a = m6207a();
            FragmentActivity Ca = statusBarOnlyInitialization.m38814Ca();
            Intrinsics.m3932a((Object) Ca, "requireActivity()");
            BarConfig e = a.m6237e(Ca);
            BarConfig e2 = m6207a().m6237e(statusBarOnlyInitialization);
            e2.m6212b(e.m6211c());
            m6207a().m6244b(statusBarOnlyInitialization, e2);
            m6207a().m6231h(statusBarOnlyInitialization);
        }
    }

    /* renamed from: d */
    public static final void m6186d(@NotNull Fragment ultimateBarXInitialization) {
        Intrinsics.m3921d(ultimateBarXInitialization, "$this$ultimateBarXInitialization");
        if (!m6207a().m6245b(ultimateBarXInitialization)) {
            m6200a(ultimateBarXInitialization);
            UltimateBarXManager a = m6207a();
            FragmentActivity Ca = ultimateBarXInitialization.m38814Ca();
            Intrinsics.m3932a((Object) Ca, "requireActivity()");
            BarConfig e = a.m6237e(Ca);
            BarConfig e2 = m6207a().m6237e(ultimateBarXInitialization);
            e2.m6212b(e.m6211c());
            m6207a().m6244b(ultimateBarXInitialization, e2);
            UltimateBarXManager a2 = m6207a();
            FragmentActivity Ca2 = ultimateBarXInitialization.m38814Ca();
            Intrinsics.m3932a((Object) Ca2, "requireActivity()");
            BarConfig c = a2.m6241c((LifecycleOwner) Ca2);
            BarConfig c2 = m6207a().m6241c(ultimateBarXInitialization);
            c2.m6212b(c.m6211c());
            m6207a().m6248a(ultimateBarXInitialization, c2);
            m6194b(ultimateBarXInitialization);
            m6207a().m6231h(ultimateBarXInitialization);
        }
    }

    /* renamed from: e */
    public static final void m6182e(@NotNull FragmentActivity fragmentActivity) {
        View f = Activity.m6167f(fragmentActivity);
        if (f != null) {
            m6206a(f);
        }
    }

    /* renamed from: f */
    public static final void m6181f(@NotNull FragmentActivity fragmentActivity) {
        ViewGroup b = Activity.m6171b(fragmentActivity);
        if (b != null) {
            b.setClipToPadding(false);
        }
        View f = Activity.m6167f(fragmentActivity);
        if (f != null) {
            f.setFitsSystemWindows(false);
        }
        Activity.m6165h(fragmentActivity);
    }

    /* renamed from: g */
    public static final void m6180g(@NotNull FragmentActivity statusBarOnlyInitialization) {
        Intrinsics.m3921d(statusBarOnlyInitialization, "$this$statusBarOnlyInitialization");
        if (!m6207a().m6245b((LifecycleOwner) statusBarOnlyInitialization)) {
            m6207a().m6242c(statusBarOnlyInitialization);
            m6181f(statusBarOnlyInitialization);
            m6198a(statusBarOnlyInitialization);
            m6207a().m6231h(statusBarOnlyInitialization);
        }
    }

    /* renamed from: h */
    public static final void m6179h(@NotNull FragmentActivity ultimateBarXInitialization) {
        Intrinsics.m3921d(ultimateBarXInitialization, "$this$ultimateBarXInitialization");
        if (!m6207a().m6245b((LifecycleOwner) ultimateBarXInitialization)) {
            m6207a().m6250a(ultimateBarXInitialization);
            m6192b(ultimateBarXInitialization);
            m6182e(ultimateBarXInitialization);
            m6198a(ultimateBarXInitialization);
            m6207a().m6231h(ultimateBarXInitialization);
        }
    }

    /* renamed from: a */
    public static final void m6199a(@NotNull Fragment updateNavigationBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(updateNavigationBar, "$this$updateNavigationBar");
        Intrinsics.m3921d(config, "config");
        BarConfig a = BarConfig.f35065a.m6208a();
        a.m6209e();
        a.m6212b(config.m6211c());
        FragmentActivity Ca = updateNavigationBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        m6197a(Ca, a);
        m6193b(updateNavigationBar, config);
        m6207a().m6229i(updateNavigationBar);
        m6207a().m6248a(updateNavigationBar, config);
    }

    /* renamed from: b */
    public static final void m6191b(@NotNull FragmentActivity fragmentActivity, BarConfig barConfig) {
        Creator a;
        if (m6207a().m6234g().mo6149a(fragmentActivity)) {
            boolean b = Context.m6161b(m6207a().m6247b());
            ViewGroup b2 = Activity.m6171b(fragmentActivity);
            if (b2 != null) {
                m6201a(b2, b, barConfig.m6213b());
            }
            ViewGroup b3 = Activity.m6171b(fragmentActivity);
            View a2 = (b3 == null || (a = m6203a(b3, ActivityTag.f35080a.m6148a(), b)) == null) ? null : a.mo6142a(fragmentActivity, barConfig.m6213b());
            if (a2 != null) {
                m6204a(a2, barConfig, 26);
            }
        }
    }

    /* renamed from: c */
    public static final void m6187c(@NotNull FragmentActivity updateStatusBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(updateStatusBar, "$this$updateStatusBar");
        Intrinsics.m3921d(config, "config");
        m6183d(updateStatusBar, config);
        m6207a().m6228j(updateStatusBar);
        m6207a().m6244b(updateStatusBar, config);
    }

    /* renamed from: b */
    public static final void m6193b(@NotNull Fragment fragment, BarConfig barConfig) {
        View view;
        Rom g = m6207a().m6234g();
        FragmentActivity Ca = fragment.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        if (g.mo6149a(Ca)) {
            ViewGroup a = m6200a(fragment);
            boolean b = Context.m6161b(m6207a().m6247b());
            m6201a(a, b, barConfig.m6213b());
            Creator a2 = m6203a(a, FragmentTag.f35087a.m6144a(), b);
            if (a2 != null) {
                android.content.Context Ea = fragment.m38810Ea();
                Intrinsics.m3932a((Object) Ea, "requireContext()");
                view = a2.mo6142a(Ea, barConfig.m6213b());
            } else {
                view = null;
            }
            if (view != null) {
                m6204a(view, barConfig, 26);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m6195a(LifecycleOwner lifecycleOwner, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        m6196a(lifecycleOwner, z);
    }

    /* renamed from: c */
    public static final void m6189c(@NotNull Fragment updateStatusBar, @NotNull BarConfig config) {
        Intrinsics.m3921d(updateStatusBar, "$this$updateStatusBar");
        Intrinsics.m3921d(config, "config");
        BarConfig a = BarConfig.f35065a.m6208a();
        a.m6209e();
        a.m6212b(config.m6211c());
        FragmentActivity Ca = updateStatusBar.m38814Ca();
        Intrinsics.m3932a((Object) Ca, "requireActivity()");
        m6187c(Ca, a);
        m6185d(updateStatusBar, config);
        m6207a().m6228j(updateStatusBar);
        m6207a().m6244b(updateStatusBar, config);
    }

    /* renamed from: a */
    public static final void m6196a(@NotNull LifecycleOwner addObserver, boolean z) {
        Intrinsics.m3921d(addObserver, "$this$addObserver");
        if (!m6207a().m6249a(addObserver)) {
            addObserver.getLifecycle().mo38242a(new UltimateBarXObserver(z));
            m6207a().m6233g(addObserver);
        }
    }

    /* renamed from: d */
    public static final void m6184d(@NotNull FragmentActivity defaultStatusBar) {
        Intrinsics.m3921d(defaultStatusBar, "$this$defaultStatusBar");
        if (!m6207a().m6235f(defaultStatusBar)) {
            m6187c(defaultStatusBar, m6207a().m6237e(defaultStatusBar));
        }
    }

    /* renamed from: a */
    public static final ViewGroup m6200a(@NotNull Fragment fragment) {
        View Fa = fragment.m38808Fa();
        Intrinsics.m3932a((Object) Fa, "requireView()");
        if (Fa instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) Fa;
            if (Intrinsics.m3933a(frameLayout.getTag(), (Object) "com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper")) {
                frameLayout.setClipToPadding(false);
                return (ViewGroup) Fa;
            }
        }
        FrameLayout frameLayout2 = new FrameLayout(fragment.m38810Ea());
        frameLayout2.setClipToPadding(false);
        frameLayout2.setTag("com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper");
        frameLayout2.setTag(C0351R.C0355id.fragment_container_view_tag, fragment);
        ViewParent parent = Fa.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int indexOfChild = viewGroup.indexOfChild(Fa);
            viewGroup.removeViewAt(indexOfChild);
            viewGroup.addView(frameLayout2, indexOfChild);
        }
        frameLayout2.addView(Fa);
        m6207a().m6243c().set(fragment, frameLayout2);
        return frameLayout2;
    }

    /* renamed from: b */
    public static final void m6194b(@NotNull Fragment fragment) {
        View R = fragment.m38794R();
        if (R != null) {
            m6206a(R);
        }
    }

    /* renamed from: d */
    public static final void m6183d(@NotNull FragmentActivity fragmentActivity, BarConfig barConfig) {
        Creator a;
        ViewGroup b = Activity.m6171b(fragmentActivity);
        if (b != null) {
            m6202a(b, barConfig.m6213b());
        }
        boolean b2 = Context.m6161b(m6207a().m6247b());
        ViewGroup b3 = Activity.m6171b(fragmentActivity);
        View b4 = (b3 == null || (a = m6203a(b3, ActivityTag.f35080a.m6148a(), b2)) == null) ? null : a.mo6141b(fragmentActivity, barConfig.m6213b());
        if (b4 != null) {
            m6204a(b4, barConfig, 23);
        }
    }

    /* renamed from: c */
    public static final void m6188c(@NotNull FragmentActivity defaultNavigationBar) {
        Intrinsics.m3921d(defaultNavigationBar, "$this$defaultNavigationBar");
        if (!m6207a().m6239d(defaultNavigationBar)) {
            m6197a(defaultNavigationBar, m6207a().m6241c((LifecycleOwner) defaultNavigationBar));
        }
    }

    /* renamed from: d */
    public static final void m6185d(@NotNull Fragment fragment, BarConfig barConfig) {
        View view;
        ViewGroup a = m6200a(fragment);
        m6202a(a, barConfig.m6213b());
        Creator a2 = m6203a(a, FragmentTag.f35087a.m6144a(), Context.m6161b(m6207a().m6247b()));
        if (a2 != null) {
            android.content.Context Ea = fragment.m38810Ea();
            Intrinsics.m3932a((Object) Ea, "requireContext()");
            view = a2.mo6141b(Ea, barConfig.m6213b());
        } else {
            view = null;
        }
        if (view != null) {
            m6204a(view, barConfig, 23);
        }
    }

    /* renamed from: a */
    public static final Creator m6203a(@NotNull ViewGroup viewGroup, Tag tag, boolean z) {
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayoutCreator((FrameLayout) viewGroup, tag, z);
        }
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayoutCreator((RelativeLayout) viewGroup, tag, z);
        }
        return null;
    }

    /* renamed from: a */
    public static final void m6202a(@NotNull ViewGroup viewGroup, boolean z) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), z ? UltimateBarX.m6262b() : 0, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
    }

    /* renamed from: a */
    public static final void m6201a(@NotNull ViewGroup viewGroup, boolean z, boolean z2) {
        int i = 0;
        if (z) {
            int paddingLeft = viewGroup.getPaddingLeft();
            int paddingTop = viewGroup.getPaddingTop();
            if (z2) {
                i = UltimateBarX.m6270a();
            }
            viewGroup.setPadding(paddingLeft, paddingTop, i, viewGroup.getPaddingBottom());
            return;
        }
        int paddingLeft2 = viewGroup.getPaddingLeft();
        int paddingTop2 = viewGroup.getPaddingTop();
        int paddingRight = viewGroup.getPaddingRight();
        if (z2) {
            i = UltimateBarX.m6270a();
        }
        viewGroup.setPadding(paddingLeft2, paddingTop2, paddingRight, i);
    }

    /* renamed from: a */
    public static final void m6204a(@NotNull View view, BarConfig barConfig, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21 || i2 >= i || !barConfig.m6211c() || !m6205a(view, barConfig.m6210d())) {
            m6205a(view, barConfig.m6215a());
        }
    }

    /* renamed from: a */
    public static final boolean m6205a(@NotNull View view, BarBackground barBackground) {
        if (barBackground.m6218d() > 0) {
            view.setBackgroundResource(barBackground.m6218d());
            return true;
        } else if (barBackground.m6219c() > 0) {
            android.content.Context context = view.getContext();
            Intrinsics.m3932a((Object) context, "context");
            view.setBackgroundColor(Context.m6163a(context, barBackground.m6219c()));
            return true;
        } else if (barBackground.m6220b() > -16777217) {
            view.setBackgroundColor(barBackground.m6220b());
            return true;
        } else {
            view.setBackgroundColor(0);
            return false;
        }
    }

    /* renamed from: a */
    public static final void m6206a(@NotNull View view) {
        for (final View view2 : ViewKt.m6152a(view)) {
            if (view2 instanceof BottomNavigationView) {
                final int paddingBottom = ((BottomNavigationView) view2).getPaddingBottom();
                view2.post(new Runnable() { // from class: com.zackratos.ultimatebarx.ultimatebarx.core.CoreKt$fixBottomNavigationViewPadding$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3 = view2;
                        view3.setPadding(((BottomNavigationView) view3).getPaddingLeft(), ((BottomNavigationView) view2).getPaddingTop(), ((BottomNavigationView) view2).getPaddingRight(), paddingBottom);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public static final void m6198a(@NotNull FragmentActivity addKeyboardListener) {
        Intrinsics.m3921d(addKeyboardListener, "$this$addKeyboardListener");
        View f = Activity.m6167f(addKeyboardListener);
        if (f != null) {
            com.zackratos.kblistener.kblistener.View.m6299b(f, new CoreKt$addKeyboardListener$$inlined$run$lambda$1(f, addKeyboardListener));
            com.zackratos.kblistener.kblistener.View.m6303a(f, new CoreKt$addKeyboardListener$$inlined$run$lambda$2(f, addKeyboardListener));
        }
    }
}
