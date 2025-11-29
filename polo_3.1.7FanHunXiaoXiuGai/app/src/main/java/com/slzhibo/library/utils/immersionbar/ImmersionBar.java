package com.slzhibo.library.utils.immersionbar;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.FloatRange;
import android.support.annotation.IdRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.p001v4.app.DialogFragment;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.graphics.ColorUtils;
import android.support.p001v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.slzhibo.library.R$id;
import java.util.HashMap;
import java.util.Map;
import p067e.slzhibo.library.utils.p435j0.AbstractC6007l;
import p067e.slzhibo.library.utils.p435j0.AbstractC6008m;
import p067e.slzhibo.library.utils.p435j0.AbstractC6009n;
import p067e.slzhibo.library.utils.p435j0.AbstractRunnableC6000g;
import p067e.slzhibo.library.utils.p435j0.C5992a;
import p067e.slzhibo.library.utils.p435j0.C5993b;
import p067e.slzhibo.library.utils.p435j0.C5995d;
import p067e.slzhibo.library.utils.p435j0.C5996e;
import p067e.slzhibo.library.utils.p435j0.C6002i;
import p067e.slzhibo.library.utils.p435j0.C6005j;
import p067e.slzhibo.library.utils.p435j0.C6006k;
import p067e.slzhibo.library.utils.p435j0.C6010o;
import p067e.slzhibo.library.utils.p435j0.C6013p;
import p067e.slzhibo.library.utils.p435j0.ViewTreeObserver$OnGlobalLayoutListenerC5999f;

@TargetApi(19)
/* loaded from: classes2.dex */
public final class ImmersionBar implements AbstractRunnableC6000g {
    public int mActionBarHeight;
    public Activity mActivity;
    public C5992a mBarConfig;
    public C5993b mBarParams;
    public ViewGroup mContentView;
    public ViewGroup mDecorView;
    public Dialog mDialog;
    public ViewTreeObserver$OnGlobalLayoutListenerC5999f mFitsKeyboard;
    public int mFitsStatusBarType;
    public Fragment mFragment;
    public boolean mInitialized;
    public boolean mIsActionBarBelowLOLLIPOP;
    public boolean mIsActivity;
    public boolean mIsDialog;
    public boolean mIsDialogFragment;
    public boolean mIsFragment;
    public boolean mKeyboardTempEnable;
    public int mNavigationBarHeight;
    public int mNavigationBarWidth;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public ImmersionBar mParentBar;
    public android.support.p001v4.app.Fragment mSupportFragment;
    public Map<String, C5993b> mTagMap;
    public Window mWindow;

    /* renamed from: com.slzhibo.library.utils.immersionbar.ImmersionBar$a */
    /* loaded from: classes2.dex */
    public static class RunnableC3142a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ ViewGroup.LayoutParams f9739b;

        /* renamed from: c */
        public final /* synthetic */ View f9740c;

        /* renamed from: d */
        public final /* synthetic */ int f9741d;

        /* renamed from: e */
        public final /* synthetic */ Integer f9742e;

        public RunnableC3142a(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.f9739b = layoutParams;
            this.f9740c = view;
            this.f9741d = i;
            this.f9742e = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9739b.height = (this.f9740c.getHeight() + this.f9741d) - this.f9742e.intValue();
            View view = this.f9740c;
            view.setPadding(view.getPaddingLeft(), (this.f9740c.getPaddingTop() + this.f9741d) - this.f9742e.intValue(), this.f9740c.getPaddingRight(), this.f9740c.getPaddingBottom());
            this.f9740c.setLayoutParams(this.f9739b);
        }
    }

    /* renamed from: com.slzhibo.library.utils.immersionbar.ImmersionBar$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3143b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9743a = new int[BarHide.values().length];

        static {
            try {
                f9743a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9743a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9743a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9743a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ImmersionBar(Activity activity) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsActivity = true;
        this.mActivity = activity;
        initCommonParameter(this.mActivity.getWindow());
    }

    private void adjustDarkModeParams() {
        int i;
        int i2;
        C5993b bVar = this.mBarParams;
        boolean z = true;
        if (bVar.f20134n && (i2 = bVar.f20122b) != 0) {
            statusBarDarkFont(i2 > -4539718, this.mBarParams.f20136p);
        }
        C5993b bVar2 = this.mBarParams;
        if (bVar2.f20135o && (i = bVar2.f20123c) != 0) {
            if (i <= -4539718) {
                z = false;
            }
            navigationBarDarkIcon(z, this.mBarParams.f20137q);
        }
    }

    private void cancelListener() {
        if (this.mActivity != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC5999f fVar = this.mFitsKeyboard;
            if (fVar != null) {
                fVar.m1441a();
                this.mFitsKeyboard = null;
            }
            C5996e.m1446a().m1443b(this);
            C6002i.m1432a().removeOnNavigationBarListener(this.mBarParams.f20120N);
        }
    }

    public static boolean checkFitsSystemWindows(View view) {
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
                if (((childAt instanceof DrawerLayout) && checkFitsSystemWindows(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void checkInitWithActivity() {
        if (this.mParentBar == null) {
            this.mParentBar = with(this.mActivity);
        }
        ImmersionBar immersionBar = this.mParentBar;
        if (immersionBar != null && !immersionBar.mInitialized) {
            immersionBar.init();
        }
    }

    public static void destroy(@NonNull android.support.p001v4.app.Fragment fragment) {
        getRetriever().m1394a(fragment, false);
    }

    private void fitsKeyboard() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.mIsFragment) {
            ImmersionBar immersionBar = this.mParentBar;
            if (immersionBar == null) {
                return;
            }
            if (immersionBar.mBarParams.f20113G) {
                if (immersionBar.mFitsKeyboard == null) {
                    immersionBar.mFitsKeyboard = new ViewTreeObserver$OnGlobalLayoutListenerC5999f(immersionBar);
                }
                ImmersionBar immersionBar2 = this.mParentBar;
                immersionBar2.mFitsKeyboard.m1440a(immersionBar2.mBarParams.f20114H);
                return;
            }
            ViewTreeObserver$OnGlobalLayoutListenerC5999f fVar = immersionBar.mFitsKeyboard;
            if (fVar != null) {
                fVar.m1439b();
            }
        } else if (this.mBarParams.f20113G) {
            if (this.mFitsKeyboard == null) {
                this.mFitsKeyboard = new ViewTreeObserver$OnGlobalLayoutListenerC5999f(this);
            }
            this.mFitsKeyboard.m1440a(this.mBarParams.f20114H);
        } else {
            ViewTreeObserver$OnGlobalLayoutListenerC5999f fVar2 = this.mFitsKeyboard;
            if (fVar2 != null) {
                fVar2.m1439b();
            }
        }
    }

    private void fitsLayoutOverlap() {
        int statusBarHeight = this.mBarParams.f20109C ? getStatusBarHeight(this.mActivity) : 0;
        int i = this.mFitsStatusBarType;
        if (i == 1) {
            setTitleBar(this.mActivity, statusBarHeight, this.mBarParams.f20107A);
        } else if (i == 2) {
            setTitleBarMarginTop(this.mActivity, statusBarHeight, this.mBarParams.f20107A);
        } else if (i == 3) {
            setStatusBarView(this.mActivity, statusBarHeight, this.mBarParams.f20108B);
        }
    }

    private void fitsNotchScreen() {
        if (Build.VERSION.SDK_INT >= 28 && !this.mInitialized) {
            WindowManager.LayoutParams attributes = this.mWindow.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.mWindow.setAttributes(attributes);
        }
    }

    private void fitsWindows() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || C6006k.m1407h()) {
                fitsWindowsBelowLOLLIPOP();
            } else {
                fitsWindowsAboveLOLLIPOP();
            }
            fitsLayoutOverlap();
        }
    }

    private void fitsWindowsAboveLOLLIPOP() {
        updateBarConfig();
        if (checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int d = (!this.mBarParams.f20146z || this.mFitsStatusBarType != 4) ? 0 : this.mBarConfig.m1459d();
        if (this.mBarParams.f20112F) {
            d = this.mBarConfig.m1459d() + this.mActionBarHeight;
        }
        setPadding(0, d, 0, 0);
    }

    private void fitsWindowsBelowLOLLIPOP() {
        if (this.mBarParams.f20112F) {
            this.mIsActionBarBelowLOLLIPOP = true;
            this.mContentView.post(this);
            return;
        }
        this.mIsActionBarBelowLOLLIPOP = false;
        postFitsWindowsBelowLOLLIPOP();
    }

    private void fitsWindowsEMUI() {
        View findViewById = this.mDecorView.findViewById(C5995d.f20148b);
        C5993b bVar = this.mBarParams;
        if (!bVar.f20115I || !bVar.f20116J) {
            C5996e.m1446a().m1443b(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            C5996e.m1446a().m1444a(this);
            C5996e.m1446a().m1445a(this.mActivity.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fitsWindowsKITKAT() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.mDecorView
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = checkFitsSystemWindows(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            r5.setPadding(r1, r1, r1, r1)
            return
        L_0x0014:
            e.t.a.i.j0.b r0 = r5.mBarParams
            boolean r0 = r0.f20146z
            if (r0 == 0) goto L_0x0026
            int r0 = r5.mFitsStatusBarType
            r2 = 4
            if (r0 != r2) goto L_0x0026
            e.t.a.i.j0.a r0 = r5.mBarConfig
            int r0 = r0.m1459d()
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            e.t.a.i.j0.b r2 = r5.mBarParams
            boolean r2 = r2.f20112F
            if (r2 == 0) goto L_0x0036
            e.t.a.i.j0.a r0 = r5.mBarConfig
            int r0 = r0.m1459d()
            int r2 = r5.mActionBarHeight
            int r0 = r0 + r2
        L_0x0036:
            e.t.a.i.j0.a r2 = r5.mBarConfig
            boolean r2 = r2.m1458e()
            if (r2 == 0) goto L_0x0086
            e.t.a.i.j0.b r2 = r5.mBarParams
            boolean r3 = r2.f20115I
            if (r3 == 0) goto L_0x0086
            boolean r3 = r2.f20116J
            if (r3 == 0) goto L_0x0086
            boolean r2 = r2.f20129i
            if (r2 != 0) goto L_0x0064
            e.t.a.i.j0.a r2 = r5.mBarConfig
            boolean r2 = r2.m1457f()
            if (r2 == 0) goto L_0x005d
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.m1464b()
            r3 = r2
            r2 = 0
            goto L_0x0066
        L_0x005d:
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.m1461c()
            goto L_0x0065
        L_0x0064:
            r2 = 0
        L_0x0065:
            r3 = 0
        L_0x0066:
            e.t.a.i.j0.b r4 = r5.mBarParams
            boolean r4 = r4.f20130j
            if (r4 == 0) goto L_0x0077
            e.t.a.i.j0.a r4 = r5.mBarConfig
            boolean r4 = r4.m1457f()
            if (r4 == 0) goto L_0x0075
            goto L_0x0087
        L_0x0075:
            r2 = 0
            goto L_0x0088
        L_0x0077:
            e.t.a.i.j0.a r4 = r5.mBarConfig
            boolean r4 = r4.m1457f()
            if (r4 != 0) goto L_0x0088
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.m1461c()
            goto L_0x0088
        L_0x0086:
            r2 = 0
        L_0x0087:
            r3 = 0
        L_0x0088:
            r5.setPadding(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.ImmersionBar.fitsWindowsKITKAT():void");
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Activity activity) {
        return new C5992a(activity).m1464b();
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Activity activity) {
        return new C5992a(activity).m1461c();
    }

    public static int getNotchHeight(@NonNull Activity activity) {
        if (hasNotchScreen(activity)) {
            return C6005j.m1425b(activity);
        }
        return 0;
    }

    public static C6010o getRetriever() {
        return C6010o.m1400a();
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Activity activity) {
        return new C5992a(activity).m1459d();
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Activity activity) {
        return new C5992a(activity).m1458e();
    }

    public static boolean hasNotchScreen(@NonNull Activity activity) {
        return C6005j.m1419d(activity);
    }

    private int hideBar(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C3143b.f9743a[this.mBarParams.f20131k.ordinal()];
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

    public static void hideStatusBar(@NonNull Window window) {
        window.setFlags(1024, 1024);
    }

    @RequiresApi(api = 21)
    private int initBarAboveLOLLIPOP(int i) {
        if (!this.mInitialized) {
            this.mBarParams.f20124d = this.mWindow.getNavigationBarColor();
        }
        int i2 = i | 1024;
        C5993b bVar = this.mBarParams;
        if (bVar.f20129i && bVar.f20115I) {
            i2 |= 512;
        }
        this.mWindow.clearFlags(67108864);
        if (this.mBarConfig.m1458e()) {
            this.mWindow.clearFlags(134217728);
        }
        this.mWindow.addFlags(Integer.MIN_VALUE);
        C5993b bVar2 = this.mBarParams;
        if (bVar2.f20138r) {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(bVar2.f20122b, bVar2.f20139s, bVar2.f20125e));
        } else {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(bVar2.f20122b, 0, bVar2.f20125e));
        }
        C5993b bVar3 = this.mBarParams;
        if (bVar3.f20115I) {
            this.mWindow.setNavigationBarColor(ColorUtils.blendARGB(bVar3.f20123c, bVar3.f20140t, bVar3.f20127g));
        } else {
            this.mWindow.setNavigationBarColor(bVar3.f20124d);
        }
        return i2;
    }

    private void initBarBelowLOLLIPOP() {
        this.mWindow.addFlags(67108864);
        setupStatusBarView();
        if (this.mBarConfig.m1458e() || C6006k.m1407h()) {
            C5993b bVar = this.mBarParams;
            if (!bVar.f20115I || !bVar.f20116J) {
                this.mWindow.clearFlags(134217728);
            } else {
                this.mWindow.addFlags(134217728);
            }
            if (this.mNavigationBarHeight == 0) {
                this.mNavigationBarHeight = this.mBarConfig.m1464b();
            }
            if (this.mNavigationBarWidth == 0) {
                this.mNavigationBarWidth = this.mBarConfig.m1461c();
            }
            setupNavBarView();
        }
    }

    private void initCommonParameter(Window window) {
        this.mWindow = window;
        this.mBarParams = new C5993b();
        this.mDecorView = (ViewGroup) this.mWindow.getDecorView();
        this.mContentView = (ViewGroup) this.mDecorView.findViewById(16908290);
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Activity activity) {
        return new C5992a(activity).m1457f();
    }

    public static boolean isSupportNavigationIconDark() {
        return C6006k.m1403l() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean isSupportStatusBarDarkFont() {
        return C6006k.m1403l() || C6006k.m1405j() || Build.VERSION.SDK_INT >= 23;
    }

    private void postFitsWindowsBelowLOLLIPOP() {
        updateBarConfig();
        fitsWindowsKITKAT();
        if (!this.mIsFragment && C6006k.m1407h()) {
            fitsWindowsEMUI();
        }
    }

    public static void setFitsSystemWindows(Activity activity, boolean z) {
        if (activity != null) {
            setFitsSystemWindows(((ViewGroup) activity.findViewById(16908290)).getChildAt(0), z);
        }
    }

    private int setNavigationIconDark(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.mBarParams.f20133m) ? i : i | 16;
    }

    private void setPadding(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.mPaddingLeft = i;
        this.mPaddingTop = i2;
        this.mPaddingRight = i3;
        this.mPaddingBottom = i4;
    }

    private void setSpecialBarDarkMode() {
        if (C6006k.m1403l()) {
            C6013p.m1380a(this.mWindow, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.mBarParams.f20132l);
            C5993b bVar = this.mBarParams;
            if (bVar.f20115I) {
                C6013p.m1380a(this.mWindow, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.f20133m);
            }
        }
        if (C6006k.m1405j()) {
            C5993b bVar2 = this.mBarParams;
            int i = bVar2.f20110D;
            if (i != 0) {
                C6013p.m1385a(this.mActivity, i);
            } else {
                C6013p.m1384a(this.mActivity, bVar2.f20132l);
            }
        }
    }

    private int setStatusBarDarkFont(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.mBarParams.f20132l) ? i : i | 8192;
    }

    public static void setStatusBarView(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i));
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

    public static void setTitleBar(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        }
                        int i2 = layoutParams.height;
                        if (i2 == -2 || i2 == -1) {
                            view.post(new RunnableC3142a(layoutParams, view, i, num));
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

    public static void setTitleBarMarginTop(Activity activity, int i, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i < 0) {
                i = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i));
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

    private void setupNavBarView() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.mDecorView.findViewById(C5995d.f20148b);
        if (findViewById == null) {
            findViewById = new View(this.mActivity);
            findViewById.setId(C5995d.f20148b);
            this.mDecorView.addView(findViewById);
        }
        if (this.mBarConfig.m1457f()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.m1464b());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.mBarConfig.m1461c(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        C5993b bVar = this.mBarParams;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f20123c, bVar.f20140t, bVar.f20127g));
        C5993b bVar2 = this.mBarParams;
        if (!bVar2.f20115I || !bVar2.f20116J || bVar2.f20130j) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    private void setupStatusBarView() {
        View findViewById = this.mDecorView.findViewById(C5995d.f20147a);
        if (findViewById == null) {
            findViewById = new View(this.mActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.m1459d());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(C5995d.f20147a);
            this.mDecorView.addView(findViewById);
        }
        C5993b bVar = this.mBarParams;
        if (bVar.f20138r) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f20122b, bVar.f20139s, bVar.f20125e));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f20122b, 0, bVar.f20125e));
        }
    }

    public static void showStatusBar(@NonNull Window window) {
        window.clearFlags(1024);
    }

    private void transformView() {
        if (this.mBarParams.f20141u.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.mBarParams.f20141u.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.mBarParams.f20122b);
                Integer valueOf2 = Integer.valueOf(this.mBarParams.f20139s);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.mBarParams.f20142v - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.mBarParams.f20125e));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.mBarParams.f20142v));
                    }
                }
            }
        }
    }

    private void updateBarConfig() {
        this.mBarConfig = new C5992a(this.mActivity);
        if (!this.mInitialized || this.mIsActionBarBelowLOLLIPOP) {
            this.mActionBarHeight = this.mBarConfig.m1468a();
        }
    }

    private void updateBarParams() {
        adjustDarkModeParams();
        if (Build.VERSION.SDK_INT >= 19) {
            updateBarConfig();
            ImmersionBar immersionBar = this.mParentBar;
            if (immersionBar != null) {
                if (this.mIsFragment) {
                    immersionBar.mBarParams = this.mBarParams;
                }
                if (this.mIsDialog) {
                    ImmersionBar immersionBar2 = this.mParentBar;
                    if (immersionBar2.mKeyboardTempEnable) {
                        immersionBar2.mBarParams.f20113G = false;
                    }
                }
            }
        }
    }

    public static ImmersionBar with(@NonNull Activity activity) {
        return getRetriever().m1399a(activity);
    }

    public ImmersionBar addTag(String str) {
        if (!isEmpty(str)) {
            this.mTagMap.put(str, this.mBarParams.clone());
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    public ImmersionBar addViewSupportTransformColor(View view) {
        return addViewSupportTransformColorInt(view, this.mBarParams.f20139s);
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, @ColorInt int i) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(this.mBarParams.f20122b), Integer.valueOf(i));
            this.mBarParams.f20141u.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar applySystemFits(boolean z) {
        this.mBarParams.f20109C = !z;
        setFitsSystemWindows(this.mActivity, z);
        return this;
    }

    public ImmersionBar autoDarkModeEnable(boolean z) {
        return autoDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z) {
        return autoNavigationBarDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z) {
        return autoStatusBarDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar barAlpha(@FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20125e = f;
        bVar.f20126f = f;
        bVar.f20127g = f;
        bVar.f20128h = f;
        return this;
    }

    public ImmersionBar barColor(@ColorRes int i) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar barColorInt(@ColorInt int i) {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = i;
        bVar.f20123c = i;
        return this;
    }

    public ImmersionBar barColorTransform(@ColorRes int i) {
        return barColorTransformInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar barColorTransformInt(@ColorInt int i) {
        C5993b bVar = this.mBarParams;
        bVar.f20139s = i;
        bVar.f20140t = i;
        return this;
    }

    public ImmersionBar barEnable(boolean z) {
        this.mBarParams.f20118L = z;
        return this;
    }

    public ImmersionBar fitsLayoutOverlapEnable(boolean z) {
        this.mBarParams.f20109C = z;
        return this;
    }

    public ImmersionBar fitsSystemWindows(boolean z) {
        C5993b bVar = this.mBarParams;
        bVar.f20146z = z;
        if (!bVar.f20146z) {
            this.mFitsStatusBarType = 0;
        } else if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
        }
        return this;
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, @ColorInt int i) {
        return fitsSystemWindowsInt(z, i, -16777216, 0.0f);
    }

    public ImmersionBar flymeOSStatusBarFontColor(@ColorRes int i) {
        this.mBarParams.f20110D = ContextCompat.getColor(this.mActivity, i);
        C5993b bVar = this.mBarParams;
        bVar.f20111E = bVar.f20110D;
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColorInt(@ColorInt int i) {
        C5993b bVar = this.mBarParams;
        bVar.f20110D = i;
        bVar.f20111E = bVar.f20110D;
        return this;
    }

    public ImmersionBar fullScreen(boolean z) {
        this.mBarParams.f20129i = z;
        return this;
    }

    public int getActionBarHeight() {
        return this.mActionBarHeight;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public C5992a getBarConfig() {
        if (this.mBarConfig == null) {
            this.mBarConfig = new C5992a(this.mActivity);
        }
        return this.mBarConfig;
    }

    public C5993b getBarParams() {
        return this.mBarParams;
    }

    public Fragment getFragment() {
        return this.mFragment;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public android.support.p001v4.app.Fragment getSupportFragment() {
        return this.mSupportFragment;
    }

    public ImmersionBar getTag(String str) {
        if (!isEmpty(str)) {
            C5993b bVar = this.mTagMap.get(str);
            if (bVar != null) {
                this.mBarParams = bVar.clone();
            }
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    public Window getWindow() {
        return this.mWindow;
    }

    public void init() {
        if (Build.VERSION.SDK_INT >= 19 && this.mBarParams.f20118L) {
            updateBarParams();
            setBar();
            fitsWindows();
            fitsKeyboard();
            transformView();
            this.mInitialized = true;
        }
    }

    public boolean initialized() {
        return this.mInitialized;
    }

    public boolean isDialogFragment() {
        return this.mIsDialogFragment;
    }

    public boolean isFragment() {
        return this.mIsFragment;
    }

    public ImmersionBar keyboardEnable(boolean z) {
        return keyboardEnable(z, this.mBarParams.f20114H);
    }

    public ImmersionBar keyboardMode(int i) {
        this.mBarParams.f20114H = i;
        return this;
    }

    public ImmersionBar navigationBarAlpha(@FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20127g = f;
        bVar.f20128h = f;
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i) {
        this.mBarParams.f20123c = i;
        return this;
    }

    public ImmersionBar navigationBarColorTransform(@ColorRes int i) {
        return navigationBarColorTransformInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar navigationBarColorTransformInt(@ColorInt int i) {
        this.mBarParams.f20140t = i;
        return this;
    }

    public ImmersionBar navigationBarDarkIcon(boolean z) {
        return navigationBarDarkIcon(z, 0.2f);
    }

    public ImmersionBar navigationBarEnable(boolean z) {
        this.mBarParams.f20115I = z;
        return this;
    }

    public ImmersionBar navigationBarWithEMUI3Enable(boolean z) {
        if (C6006k.m1407h()) {
            C5993b bVar = this.mBarParams;
            bVar.f20117K = z;
            bVar.f20116J = z;
        }
        return this;
    }

    public ImmersionBar navigationBarWithKitkatEnable(boolean z) {
        this.mBarParams.f20116J = z;
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!C6006k.m1407h() && Build.VERSION.SDK_INT != 19) {
            fitsWindows();
        } else if (!this.mInitialized || this.mIsFragment || !this.mBarParams.f20116J) {
            fitsWindows();
        } else {
            init();
        }
    }

    public void onDestroy() {
        ImmersionBar immersionBar;
        cancelListener();
        if (this.mIsDialog && (immersionBar = this.mParentBar) != null) {
            C5993b bVar = immersionBar.mBarParams;
            bVar.f20113G = immersionBar.mKeyboardTempEnable;
            if (bVar.f20131k != BarHide.FLAG_SHOW_BAR) {
                immersionBar.setBar();
            }
        }
        this.mInitialized = false;
    }

    @Override // p067e.p304t.p305a.p432i.p435j0.AbstractC6009n
    public void onNavigationBarChange(boolean z) {
        View findViewById = this.mDecorView.findViewById(C5995d.f20148b);
        if (findViewById != null) {
            this.mBarConfig = new C5992a(this.mActivity);
            int paddingBottom = this.mContentView.getPaddingBottom();
            int paddingRight = this.mContentView.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
                    if (this.mNavigationBarHeight == 0) {
                        this.mNavigationBarHeight = this.mBarConfig.m1464b();
                    }
                    if (this.mNavigationBarWidth == 0) {
                        this.mNavigationBarWidth = this.mBarConfig.m1461c();
                    }
                    if (!this.mBarParams.f20130j) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.mBarConfig.m1457f()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.mNavigationBarHeight;
                            layoutParams.height = paddingBottom;
                            if (this.mBarParams.f20129i) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            paddingRight = this.mNavigationBarWidth;
                            layoutParams.width = paddingRight;
                            if (this.mBarParams.f20129i) {
                                paddingRight = 0;
                            }
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    setPadding(0, this.mContentView.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            setPadding(0, this.mContentView.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public void onResume() {
        if (!this.mIsFragment && this.mInitialized && this.mBarParams != null) {
            if (C6006k.m1407h() && this.mBarParams.f20117K) {
                init();
            } else if (this.mBarParams.f20131k != BarHide.FLAG_SHOW_BAR) {
                setBar();
            }
        }
    }

    public ImmersionBar removeSupportAllView() {
        if (this.mBarParams.f20141u.size() != 0) {
            this.mBarParams.f20141u.clear();
        }
        return this;
    }

    public ImmersionBar removeSupportView(View view) {
        if (view != null) {
            Map<Integer, Integer> map = this.mBarParams.f20141u.get(view);
            if (!(map == null || map.size() == 0)) {
                this.mBarParams.f20141u.remove(view);
            }
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar reset() {
        this.mBarParams = new C5993b();
        this.mFitsStatusBarType = 0;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        postFitsWindowsBelowLOLLIPOP();
    }

    public void setBar() {
        int i = 256;
        if (Build.VERSION.SDK_INT < 21 || C6006k.m1407h()) {
            initBarBelowLOLLIPOP();
        } else {
            fitsNotchScreen();
            i = setNavigationIconDark(setStatusBarDarkFont(initBarAboveLOLLIPOP(256)));
        }
        this.mDecorView.setSystemUiVisibility(hideBar(i));
        setSpecialBarDarkMode();
        if (this.mBarParams.f20120N != null) {
            C6002i.m1432a().m1431a(this.mActivity.getApplication());
        }
    }

    public ImmersionBar setOnBarListener(AbstractC6007l lVar) {
        if (lVar != null) {
            C5993b bVar = this.mBarParams;
            if (bVar.f20121O == null) {
                bVar.f20121O = lVar;
            }
        } else {
            C5993b bVar2 = this.mBarParams;
            if (bVar2.f20121O != null) {
                bVar2.f20121O = null;
            }
        }
        return this;
    }

    public ImmersionBar setOnKeyboardListener(@Nullable AbstractC6008m mVar) {
        C5993b bVar = this.mBarParams;
        if (bVar.f20119M == null) {
            bVar.f20119M = mVar;
        }
        return this;
    }

    public ImmersionBar setOnNavigationBarListener(AbstractC6009n nVar) {
        if (nVar != null) {
            C5993b bVar = this.mBarParams;
            if (bVar.f20120N == null) {
                bVar.f20120N = nVar;
                C6002i.m1432a().addOnNavigationBarListener(this.mBarParams.f20120N);
            }
        } else if (this.mBarParams.f20120N != null) {
            C6002i.m1432a().removeOnNavigationBarListener(this.mBarParams.f20120N);
            this.mBarParams.f20120N = null;
        }
        return this;
    }

    public ImmersionBar statusBarAlpha(@FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20125e = f;
        bVar.f20126f = f;
        return this;
    }

    public ImmersionBar statusBarColor(@ColorRes int i) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i) {
        this.mBarParams.f20122b = i;
        return this;
    }

    public ImmersionBar statusBarColorTransform(@ColorRes int i) {
        return statusBarColorTransformInt(ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar statusBarColorTransformEnable(boolean z) {
        this.mBarParams.f20138r = z;
        return this;
    }

    public ImmersionBar statusBarColorTransformInt(@ColorInt int i) {
        this.mBarParams.f20139s = i;
        return this;
    }

    public ImmersionBar statusBarDarkFont(boolean z) {
        return statusBarDarkFont(z, 0.2f);
    }

    public ImmersionBar statusBarView(View view) {
        if (view == null) {
            return this;
        }
        this.mBarParams.f20108B = view;
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 3;
        }
        return this;
    }

    public ImmersionBar supportActionBar(boolean z) {
        this.mBarParams.f20112F = z;
        return this;
    }

    public ImmersionBar titleBar(View view) {
        return view == null ? this : titleBar(view, true);
    }

    public ImmersionBar titleBarMarginTop(@IdRes int i) {
        android.support.p001v4.app.Fragment fragment = this.mSupportFragment;
        if (fragment != null && fragment.getView() != null) {
            return titleBarMarginTop(this.mSupportFragment.getView().findViewById(i));
        }
        Fragment fragment2 = this.mFragment;
        if (fragment2 == null || fragment2.getView() == null) {
            return titleBarMarginTop(this.mActivity.findViewById(i));
        }
        return titleBarMarginTop(this.mFragment.getView().findViewById(i));
    }

    public ImmersionBar transparentBar() {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = 0;
        bVar.f20123c = 0;
        bVar.f20129i = true;
        return this;
    }

    public ImmersionBar transparentNavigationBar() {
        C5993b bVar = this.mBarParams;
        bVar.f20123c = 0;
        bVar.f20129i = true;
        return this;
    }

    public ImmersionBar transparentStatusBar() {
        this.mBarParams.f20122b = 0;
        return this;
    }

    public ImmersionBar viewAlpha(@FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        this.mBarParams.f20142v = f;
        return this;
    }

    public static void destroy(@NonNull android.support.p001v4.app.Fragment fragment, boolean z) {
        getRetriever().m1394a(fragment, z);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Activity activity) {
        return new C5992a(activity).m1468a();
    }

    public static boolean hasNotchScreen(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static void setFitsSystemWindows(Activity activity) {
        setFitsSystemWindows(activity, true);
    }

    public static ImmersionBar with(@NonNull android.support.p001v4.app.Fragment fragment) {
        return getRetriever().m1389b(fragment, false);
    }

    public ImmersionBar addViewSupportTransformColor(View view, @ColorRes int i) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar autoDarkModeEnable(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20134n = z;
        bVar.f20136p = f;
        bVar.f20135o = z;
        bVar.f20137q = f;
        return this;
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20135o = z;
        bVar.f20137q = f;
        return this;
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20134n = z;
        bVar.f20136p = f;
        return this;
    }

    public ImmersionBar barColor(@ColorRes int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i), i);
    }

    public ImmersionBar barColorTransform(String str) {
        return barColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, @ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20146z = z;
        bVar.f20143w = i;
        bVar.f20144x = i2;
        bVar.f20145y = f;
        if (!bVar.f20146z) {
            this.mFitsStatusBarType = 0;
        } else if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
        }
        ViewGroup viewGroup = this.mContentView;
        C5993b bVar2 = this.mBarParams;
        viewGroup.setBackgroundColor(ColorUtils.blendARGB(bVar2.f20143w, bVar2.f20144x, bVar2.f20145y));
        return this;
    }

    public ImmersionBar keyboardEnable(boolean z, int i) {
        C5993b bVar = this.mBarParams;
        bVar.f20113G = z;
        bVar.f20114H = i;
        this.mKeyboardTempEnable = z;
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i), f);
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20123c = i;
        bVar.f20127g = f;
        return this;
    }

    public ImmersionBar navigationBarColorTransform(String str) {
        return navigationBarColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar navigationBarDarkIcon(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        this.mBarParams.f20133m = z;
        if (!z || isSupportNavigationIconDark()) {
            C5993b bVar = this.mBarParams;
            bVar.f20127g = bVar.f20128h;
        } else {
            this.mBarParams.f20127g = f;
        }
        return this;
    }

    public ImmersionBar statusBarColor(@ColorRes int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i), f);
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = i;
        bVar.f20125e = f;
        return this;
    }

    public ImmersionBar statusBarColorTransform(String str) {
        return statusBarColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar statusBarDarkFont(boolean z, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        this.mBarParams.f20132l = z;
        if (!z || isSupportStatusBarDarkFont()) {
            C5993b bVar = this.mBarParams;
            bVar.f20110D = bVar.f20111E;
            bVar.f20125e = bVar.f20126f;
        } else {
            this.mBarParams.f20125e = f;
        }
        return this;
    }

    public ImmersionBar titleBar(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 1;
        }
        C5993b bVar = this.mBarParams;
        bVar.f20107A = view;
        bVar.f20138r = z;
        return this;
    }

    public static void destroy(@NonNull Activity activity, @NonNull Dialog dialog) {
        getRetriever().m1398a(activity, dialog);
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth(fragment.getActivity());
    }

    public static int getNotchHeight(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(android.support.p001v4.app.Fragment fragment, boolean z) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity(), z);
        }
    }

    public static ImmersionBar with(@NonNull android.support.p001v4.app.Fragment fragment, boolean z) {
        return getRetriever().m1389b(fragment, z);
    }

    public ImmersionBar addViewSupportTransformColor(View view, @ColorRes int i, @ColorRes int i2) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.mActivity, i), ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar barColor(@ColorRes int i, @ColorRes int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i), ContextCompat.getColor(this.mActivity, i2), f);
    }

    public ImmersionBar barColorInt(@ColorInt int i, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = i;
        bVar.f20123c = i;
        bVar.f20125e = f;
        bVar.f20127g = f;
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColor(String str) {
        this.mBarParams.f20110D = Color.parseColor(str);
        C5993b bVar = this.mBarParams;
        bVar.f20111E = bVar.f20110D;
        return this;
    }

    public ImmersionBar hideBar(BarHide barHide) {
        this.mBarParams.f20131k = barHide;
        if (Build.VERSION.SDK_INT == 19 || C6006k.m1407h()) {
            C5993b bVar = this.mBarParams;
            BarHide barHide2 = bVar.f20131k;
            bVar.f20130j = barHide2 == BarHide.FLAG_HIDE_NAVIGATION_BAR || barHide2 == BarHide.FLAG_HIDE_BAR;
        }
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i, @ColorRes int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i), ContextCompat.getColor(this.mActivity, i2), f);
    }

    public ImmersionBar statusBarColor(@ColorRes int i, @ColorRes int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i), ContextCompat.getColor(this.mActivity, i2), f);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull android.support.p001v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static void setFitsSystemWindows(android.support.p001v4.app.Fragment fragment) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity());
        }
    }

    public static ImmersionBar with(@NonNull Fragment fragment) {
        return getRetriever().m1397a(fragment, false);
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20123c = i;
        bVar.f20140t = i2;
        bVar.f20127g = f;
        return this;
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = i;
        bVar.f20139s = i2;
        bVar.f20125e = f;
        return this;
    }

    public ImmersionBar statusBarView(@IdRes int i) {
        return statusBarView(this.mActivity.findViewById(i));
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth(fragment.getActivity());
    }

    public static int getNotchHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(Fragment fragment, boolean z) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity(), z);
        }
    }

    public static ImmersionBar with(@NonNull Fragment fragment, boolean z) {
        return getRetriever().m1397a(fragment, z);
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, @ColorInt int i, @ColorInt int i2) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(i), Integer.valueOf(i2));
            this.mBarParams.f20141u.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar statusBarView(@IdRes int i, View view) {
        return statusBarView(view.findViewById(i));
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull View view) {
        return C6005j.m1420c(view);
    }

    public static void setFitsSystemWindows(Fragment fragment) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity());
        }
    }

    public static ImmersionBar with(@NonNull DialogFragment dialogFragment) {
        return getRetriever().m1389b((android.support.p001v4.app.Fragment) dialogFragment, false);
    }

    public ImmersionBar barColor(String str) {
        return barColorInt(Color.parseColor(str));
    }

    public ImmersionBar fitsSystemWindows(boolean z, @ColorRes int i) {
        return fitsSystemWindowsInt(z, ContextCompat.getColor(this.mActivity, i));
    }

    public ImmersionBar navigationBarColor(String str) {
        return navigationBarColorInt(Color.parseColor(str));
    }

    public ImmersionBar statusBarColor(String str) {
        return statusBarColorInt(Color.parseColor(str));
    }

    public ImmersionBar titleBar(@IdRes int i) {
        return titleBar(i, true);
    }

    public ImmersionBar titleBarMarginTop(@IdRes int i, View view) {
        return titleBarMarginTop(view.findViewById(i));
    }

    public static void setFitsSystemWindows(View view, boolean z) {
        if (view != null) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup instanceof DrawerLayout) {
                    setFitsSystemWindows(viewGroup.getChildAt(0), z);
                    return;
                }
                viewGroup.setFitsSystemWindows(z);
                viewGroup.setClipToPadding(true);
                return;
            }
            view.setFitsSystemWindows(z);
        }
    }

    public static ImmersionBar with(@NonNull android.app.DialogFragment dialogFragment) {
        return getRetriever().m1397a((Fragment) dialogFragment, false);
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str));
    }

    public ImmersionBar barColor(String str, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return barColorInt(Color.parseColor(str), f);
    }

    public ImmersionBar barColorInt(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        C5993b bVar = this.mBarParams;
        bVar.f20122b = i;
        bVar.f20123c = i;
        bVar.f20139s = i2;
        bVar.f20140t = i2;
        bVar.f20125e = f;
        bVar.f20127g = f;
        return this;
    }

    public ImmersionBar fitsSystemWindows(boolean z, @ColorRes int i, @ColorRes int i2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return fitsSystemWindowsInt(z, ContextCompat.getColor(this.mActivity, i), ContextCompat.getColor(this.mActivity, i2), f);
    }

    public ImmersionBar navigationBarColor(String str, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return navigationBarColorInt(Color.parseColor(str), f);
    }

    public ImmersionBar statusBarColor(String str, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return statusBarColorInt(Color.parseColor(str), f);
    }

    public ImmersionBar titleBar(@IdRes int i, boolean z) {
        android.support.p001v4.app.Fragment fragment = this.mSupportFragment;
        if (fragment != null && fragment.getView() != null) {
            return titleBar(this.mSupportFragment.getView().findViewById(i), z);
        }
        Fragment fragment2 = this.mFragment;
        if (fragment2 == null || fragment2.getView() == null) {
            return titleBar(this.mActivity.findViewById(i), z);
        }
        return titleBar(this.mFragment.getView().findViewById(i), z);
    }

    public ImmersionBar titleBarMarginTop(View view) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 2;
        }
        this.mBarParams.f20107A = view;
        return this;
    }

    public static ImmersionBar with(@NonNull Activity activity, @NonNull Dialog dialog) {
        return getRetriever().m1390b(activity, dialog);
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str, String str2) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str), Color.parseColor(str2));
    }

    public ImmersionBar barColor(String str, String str2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return barColorInt(Color.parseColor(str), Color.parseColor(str2), f);
    }

    public ImmersionBar navigationBarColor(String str, String str2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return navigationBarColorInt(Color.parseColor(str), Color.parseColor(str2), f);
    }

    public ImmersionBar statusBarColor(String str, String str2, @FloatRange(from = 0.0d, m21587to = 1.0d) float f) {
        return statusBarColorInt(Color.parseColor(str), Color.parseColor(str2), f);
    }

    public static void setStatusBarView(Activity activity, View... viewArr) {
        setStatusBarView(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setStatusBarView(android.support.p001v4.app.Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), i, viewArr);
        }
    }

    public ImmersionBar titleBar(@IdRes int i, View view) {
        return titleBar(view.findViewById(i), true);
    }

    public static void setStatusBarView(android.support.p001v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar titleBar(@IdRes int i, View view, boolean z) {
        return titleBar(view.findViewById(i), z);
    }

    public static void setStatusBarView(Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), i, viewArr);
        }
    }

    public static void setTitleBarMarginTop(Activity activity, View... viewArr) {
        setTitleBarMarginTop(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setStatusBarView(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBarMarginTop(android.support.p001v4.app.Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), i, viewArr);
        }
    }

    public static void setTitleBar(Activity activity, View... viewArr) {
        setTitleBar(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setTitleBarMarginTop(android.support.p001v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBar(android.support.p001v4.app.Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), i, viewArr);
        }
    }

    public static void setTitleBarMarginTop(Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), i, viewArr);
        }
    }

    public static void setTitleBar(android.support.p001v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBarMarginTop(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar(android.support.p001v4.app.Fragment fragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsFragment = true;
        this.mActivity = fragment.getActivity();
        this.mSupportFragment = fragment;
        checkInitWithActivity();
        initCommonParameter(this.mActivity.getWindow());
    }

    public static void setTitleBar(Fragment fragment, int i, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), i, viewArr);
        }
    }

    public static void setTitleBar(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar(Fragment fragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsFragment = true;
        this.mActivity = fragment.getActivity();
        this.mFragment = fragment;
        checkInitWithActivity();
        initCommonParameter(this.mActivity.getWindow());
    }

    public ImmersionBar(DialogFragment dialogFragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mIsDialogFragment = true;
        this.mActivity = dialogFragment.getActivity();
        this.mSupportFragment = dialogFragment;
        this.mDialog = dialogFragment.getDialog();
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }

    public ImmersionBar(android.app.DialogFragment dialogFragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mIsDialogFragment = true;
        this.mActivity = dialogFragment.getActivity();
        this.mFragment = dialogFragment;
        this.mDialog = dialogFragment.getDialog();
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }

    public ImmersionBar(Activity activity, Dialog dialog) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mActivity = activity;
        this.mDialog = dialog;
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }
}
