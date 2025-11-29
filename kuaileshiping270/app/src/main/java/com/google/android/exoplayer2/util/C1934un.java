package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.ColorUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.DialogFragment;
import com.gyf.immersionbar.OSUtils;
import com.gyf.immersionbar.R$id;
import com.gyf.immersionbar.SpecialBarFontUtils;
import java.util.HashMap;
import java.util.Map;

@TargetApi(19)
/* renamed from: com.google.android.exoplayer2.util.un */
/* loaded from: classes6.dex */
public final class C1934un implements AbstractRunnableC1971vn {
    public ViewGroup OooO;
    public final Activity OooO0Oo;
    public Fragment OooO0o;
    public androidx.fragment.app.Fragment OooO0o0;
    public Dialog OooO0oO;
    public Window OooO0oo;
    public ViewGroup OooOO0;
    public C1934un OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public C1720on OooOOOO;
    public C1646mn OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public boolean OooOo;
    public int OooOo0;
    public ViewTreeObserver$OnGlobalLayoutListenerC1863sn OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public int OooOoo0;

    /* renamed from: com.google.android.exoplayer2.util.un$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Runnable {
        public final /* synthetic */ ViewGroup.LayoutParams OooO0Oo;
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ View OooO0o0;
        public final /* synthetic */ Integer OooO0oO;

        public OooO00o(ViewGroup.LayoutParams layoutParams, View view, int i, Integer num) {
            this.OooO0Oo = layoutParams;
            this.OooO0o0 = view;
            this.OooO0o = i;
            this.OooO0oO = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooO0Oo.height = (this.OooO0o0.getHeight() + this.OooO0o) - this.OooO0oO.intValue();
            View view = this.OooO0o0;
            view.setPadding(view.getPaddingLeft(), (this.OooO0o0.getPaddingTop() + this.OooO0o) - this.OooO0oO.intValue(), this.OooO0o0.getPaddingRight(), this.OooO0o0.getPaddingBottom());
            this.OooO0o0.setLayoutParams(this.OooO0Oo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.un$OooO0O0 */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC1682nn.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC1682nn.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC1682nn.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC1682nn.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC1682nn.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C1934un(Activity activity) {
        this.OooOO0o = false;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = null;
        new HashMap();
        this.OooOo0 = 0;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooO0Oo = activity;
        Oooo0OO(activity.getWindow());
    }

    public static boolean OooO0o0(View view) {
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
                if (((childAt instanceof DrawerLayout) && OooO0o0(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static C1366eo OooOoOO() {
        return C1366eo.OooO0o();
    }

    @TargetApi(14)
    public static int OooOoo0(@NonNull Activity activity) {
        return new C1646mn(activity).OooOO0();
    }

    public static boolean Oooo0oO() {
        return OSUtils.isMIUI6Later() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean Oooo0oo() {
        return OSUtils.isMIUI6Later() || OSUtils.isFlymeOS4Later() || Build.VERSION.SDK_INT >= 23;
    }

    public static void Ooooo0o(Activity activity, int i, View... viewArr) {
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

    public static void OooooO0(Activity activity, int i, View... viewArr) {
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
                            view.post(new OooO00o(layoutParams, view, i, num));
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

    public static void OooooOO(Activity activity, int i, View... viewArr) {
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

    public static C1934un o00oO0o(@NonNull androidx.fragment.app.Fragment fragment) {
        return OooOoOO().OooO0OO(fragment, false);
    }

    public static C1934un oo000o(@NonNull Activity activity) {
        return OooOoOO().OooO0O0(activity, false);
    }

    public final void OooO() {
        if (Build.VERSION.SDK_INT >= 28 && !this.OooOo0O) {
            try {
                WindowManager.LayoutParams attributes = this.OooO0oo.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                this.OooO0oo.setAttributes(attributes);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1293co
    public void OooO00o(boolean z, EnumC2081yn ynVar) {
        View findViewById = this.OooO.findViewById(C1790qn.OooO0O0);
        if (findViewById != null) {
            this.OooOOOo = new C1646mn(this.OooO0Oo);
            int paddingBottom = this.OooOO0.getPaddingBottom();
            int paddingRight = this.OooOO0.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!OooO0o0(this.OooO.findViewById(16908290))) {
                    if (this.OooOOo0 == 0) {
                        this.OooOOo0 = this.OooOOOo.OooO0Oo();
                    }
                    if (this.OooOOo == 0) {
                        this.OooOOo = this.OooOOOo.OooO0oO();
                    }
                    if (!this.OooOOOO.OooOO0o) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.OooOOOo.OooOOO0()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.OooOOo0;
                            layoutParams.height = paddingBottom;
                            if (this.OooOOOO.OooOO0O) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            int i = this.OooOOo;
                            layoutParams.width = i;
                            if (this.OooOOOO.OooOO0O) {
                                i = 0;
                            }
                            paddingRight = i;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    OoooOo0(0, this.OooOO0.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            OoooOo0(0, this.OooOO0.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public final void OooO0O0() {
        C1720on onVar = this.OooOOOO;
        int blendARGB = ColorUtils.blendARGB(onVar.OooO0Oo, onVar.OooOo0, onVar.OooO0oO);
        boolean z = true;
        if (this.OooOOOO.OooOOOo && blendARGB != 0) {
            OoooooO(blendARGB > -4539718, this.OooOOOO.OooOOo);
        }
        C1720on onVar2 = this.OooOOOO;
        int blendARGB2 = ColorUtils.blendARGB(onVar2.OooO0o0, onVar2.OooOo0O, onVar2.OooO);
        if (this.OooOOOO.OooOOo0 && blendARGB2 != 0) {
            if (blendARGB2 <= -4539718) {
                z = false;
            }
            Oooo(z, this.OooOOOO.OooOOoo);
        }
    }

    public C1934un OooO0OO(@ColorInt int i) {
        C1720on onVar = this.OooOOOO;
        onVar.OooO0Oo = i;
        onVar.OooO0o0 = i;
        return this;
    }

    public final void OooO0Oo() {
        if (this.OooO0Oo != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC1863sn snVar = this.OooOo00;
            if (snVar != null) {
                snVar.OooO00o();
                this.OooOo00 = null;
            }
            C1826rn.OooO0O0().OooO0Oo(this);
            C2044xn.OooO00o().OooO0OO(this.OooOOOO.Oooo0o);
        }
    }

    public final void OooO0o() {
        if (this.OooOO0O == null) {
            this.OooOO0O = oo000o(this.OooO0Oo);
        }
        C1934un unVar = this.OooOO0O;
        if (unVar != null && !unVar.OooOo0O) {
            unVar.Oooo00o();
        }
    }

    public final void OooO0oO() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.OooOO0o) {
            C1934un unVar = this.OooOO0O;
            if (unVar == null) {
                return;
            }
            if (unVar.OooOOOO.Oooo000) {
                if (unVar.OooOo00 == null) {
                    unVar.OooOo00 = new ViewTreeObserver$OnGlobalLayoutListenerC1863sn(unVar);
                }
                C1934un unVar2 = this.OooOO0O;
                unVar2.OooOo00.OooO0OO(unVar2.OooOOOO.Oooo00O);
                return;
            }
            ViewTreeObserver$OnGlobalLayoutListenerC1863sn snVar = unVar.OooOo00;
            if (snVar != null) {
                snVar.OooO0O0();
            }
        } else if (this.OooOOOO.Oooo000) {
            if (this.OooOo00 == null) {
                this.OooOo00 = new ViewTreeObserver$OnGlobalLayoutListenerC1863sn(this);
            }
            this.OooOo00.OooO0OO(this.OooOOOO.Oooo00O);
        } else {
            ViewTreeObserver$OnGlobalLayoutListenerC1863sn snVar2 = this.OooOo00;
            if (snVar2 != null) {
                snVar2.OooO0O0();
            }
        }
    }

    public final void OooO0oo() {
        int OooOO0 = this.OooOOOO.OooOoo0 ? this.OooOOOo.OooOO0() : 0;
        int i = this.OooOo0;
        if (i == 1) {
            OooooO0(this.OooO0Oo, OooOO0, this.OooOOOO.OooOoO);
        } else if (i == 2) {
            OooooOO(this.OooO0Oo, OooOO0, this.OooOOOO.OooOoO);
        } else if (i == 3) {
            Ooooo0o(this.OooO0Oo, OooOO0, this.OooOOOO.OooOoOO);
        }
    }

    public void OooOO0() {
        ViewTreeObserver$OnGlobalLayoutListenerC1863sn snVar;
        C1934un unVar = this.OooOO0O;
        if (unVar != null && (snVar = unVar.OooOo00) != null) {
            snVar.OooO0O0();
            this.OooOO0O.OooOo00.OooO0Oo();
        }
    }

    public C1934un OooOO0O(boolean z) {
        this.OooOOOO.OooOoO0 = z;
        if (!z) {
            this.OooOo0 = 0;
        } else if (this.OooOo0 == 0) {
            this.OooOo0 = 4;
        }
        return this;
    }

    public final void OooOO0o() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            if (i < 21 || OSUtils.isEMUI3_x()) {
                OooOOO();
            } else {
                OooOOO0();
            }
            OooO0oo();
        }
    }

    public final void OooOOO() {
        if (this.OooOOOO.OooOooo) {
            this.OooOo0o = true;
            this.OooOO0.post(this);
            return;
        }
        this.OooOo0o = false;
        OoooO();
    }

    public final void OooOOO0() {
        if (OooO0o0(this.OooO.findViewById(16908290))) {
            OoooOo0(0, 0, 0, 0);
            return;
        }
        int OooOO0 = (!this.OooOOOO.OooOoO0 || this.OooOo0 != 4) ? 0 : this.OooOOOo.OooOO0();
        if (this.OooOOOO.OooOooo) {
            OooOO0 = this.OooOOOo.OooOO0() + this.OooOOoo;
        }
        OoooOo0(0, OooOO0, 0, 0);
    }

    public final void OooOOOO() {
        View findViewById = this.OooO.findViewById(C1790qn.OooO0O0);
        C1720on onVar = this.OooOOOO;
        if (!onVar.Oooo00o || !onVar.Oooo0) {
            C1826rn.OooO0O0().OooO0Oo(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            C1826rn.OooO0O0().OooO00o(this);
            C1826rn.OooO0O0().OooO0OO(this.OooO0Oo.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooOOOo() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.OooO
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = OooO0o0(r0)
            r1 = 0
            if (r0 == 0) goto L14
            r5.OoooOo0(r1, r1, r1, r1)
            return
        L14:
            com.google.android.exoplayer2.util.on r0 = r5.OooOOOO
            boolean r0 = r0.OooOoO0
            if (r0 == 0) goto L26
            int r0 = r5.OooOo0
            r2 = 4
            if (r0 != r2) goto L26
            com.google.android.exoplayer2.util.mn r0 = r5.OooOOOo
            int r0 = r0.OooOO0()
            goto L27
        L26:
            r0 = 0
        L27:
            com.google.android.exoplayer2.util.on r2 = r5.OooOOOO
            boolean r2 = r2.OooOooo
            if (r2 == 0) goto L36
            com.google.android.exoplayer2.util.mn r0 = r5.OooOOOo
            int r0 = r0.OooOO0()
            int r2 = r5.OooOOoo
            int r0 = r0 + r2
        L36:
            com.google.android.exoplayer2.util.mn r2 = r5.OooOOOo
            boolean r2 = r2.OooOO0o()
            if (r2 == 0) goto L86
            com.google.android.exoplayer2.util.on r2 = r5.OooOOOO
            boolean r3 = r2.Oooo00o
            if (r3 == 0) goto L86
            boolean r3 = r2.Oooo0
            if (r3 == 0) goto L86
            boolean r2 = r2.OooOO0O
            if (r2 != 0) goto L64
            com.google.android.exoplayer2.util.mn r2 = r5.OooOOOo
            boolean r2 = r2.OooOOO0()
            if (r2 == 0) goto L5d
            com.google.android.exoplayer2.util.mn r2 = r5.OooOOOo
            int r2 = r2.OooO0Oo()
            r3 = r2
            r2 = 0
            goto L66
        L5d:
            com.google.android.exoplayer2.util.mn r2 = r5.OooOOOo
            int r2 = r2.OooO0oO()
            goto L65
        L64:
            r2 = 0
        L65:
            r3 = 0
        L66:
            com.google.android.exoplayer2.util.on r4 = r5.OooOOOO
            boolean r4 = r4.OooOO0o
            if (r4 == 0) goto L77
            com.google.android.exoplayer2.util.mn r4 = r5.OooOOOo
            boolean r4 = r4.OooOOO0()
            if (r4 == 0) goto L75
            goto L87
        L75:
            r2 = 0
            goto L88
        L77:
            com.google.android.exoplayer2.util.mn r4 = r5.OooOOOo
            boolean r4 = r4.OooOOO0()
            if (r4 != 0) goto L88
            com.google.android.exoplayer2.util.mn r2 = r5.OooOOOo
            int r2 = r2.OooO0oO()
            goto L88
        L86:
            r2 = 0
        L87:
            r3 = 0
        L88:
            r5.OoooOo0(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1934un.OooOOOo():void");
    }

    public int OooOOo() {
        return this.OooOOoo;
    }

    public C1934un OooOOo0(boolean z) {
        this.OooOOOO.OooOO0O = z;
        return this;
    }

    public Activity OooOOoo() {
        return this.OooO0Oo;
    }

    public int OooOo() {
        return this.OooOoO0;
    }

    public C1720on OooOo0() {
        return this.OooOOOO;
    }

    public C1646mn OooOo00() {
        if (this.OooOOOo == null) {
            this.OooOOOo = new C1646mn(this.OooO0Oo);
        }
        return this.OooOOOo;
    }

    public Fragment OooOo0O() {
        return this.OooO0o;
    }

    public int OooOo0o() {
        return this.OooOoo0;
    }

    public int OooOoO() {
        return this.OooOoO;
    }

    public int OooOoO0() {
        return this.OooOoOO;
    }

    public androidx.fragment.app.Fragment OooOoo() {
        return this.OooO0o0;
    }

    public Window OooOooO() {
        return this.OooO0oo;
    }

    public C1934un OooOooo(EnumC1682nn nnVar) {
        this.OooOOOO.OooOOO0 = nnVar;
        if (Build.VERSION.SDK_INT == 19 || OSUtils.isEMUI3_x()) {
            C1720on onVar = this.OooOOOO;
            EnumC1682nn nnVar2 = onVar.OooOOO0;
            onVar.OooOO0o = nnVar2 == EnumC1682nn.FLAG_HIDE_NAVIGATION_BAR || nnVar2 == EnumC1682nn.FLAG_HIDE_BAR;
        }
        return this;
    }

    public C1934un Oooo(boolean z, @FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        this.OooOOOO.OooOOOO = z;
        if (!z || Oooo0oO()) {
            C1720on onVar = this.OooOOOO;
            onVar.OooO = onVar.OooOO0;
        } else {
            this.OooOOOO.OooO = f;
        }
        return this;
    }

    @RequiresApi(api = 21)
    public final int Oooo0(int i) {
        if (!this.OooOo0O) {
            this.OooOOOO.OooO0o = this.OooO0oo.getNavigationBarColor();
        }
        int i2 = i | 1024;
        C1720on onVar = this.OooOOOO;
        if (onVar.OooOO0O && onVar.Oooo00o) {
            i2 |= 512;
        }
        this.OooO0oo.clearFlags(67108864);
        if (this.OooOOOo.OooOO0o()) {
            this.OooO0oo.clearFlags(134217728);
        }
        this.OooO0oo.addFlags(Integer.MIN_VALUE);
        C1720on onVar2 = this.OooOOOO;
        if (onVar2.OooOo00) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.OooO0oo.setStatusBarContrastEnforced(false);
            }
            Window window = this.OooO0oo;
            C1720on onVar3 = this.OooOOOO;
            window.setStatusBarColor(ColorUtils.blendARGB(onVar3.OooO0Oo, onVar3.OooOo0, onVar3.OooO0oO));
        } else {
            this.OooO0oo.setStatusBarColor(ColorUtils.blendARGB(onVar2.OooO0Oo, 0, onVar2.OooO0oO));
        }
        C1720on onVar4 = this.OooOOOO;
        if (onVar4.Oooo00o) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.OooO0oo.setNavigationBarContrastEnforced(false);
            }
            Window window2 = this.OooO0oo;
            C1720on onVar5 = this.OooOOOO;
            window2.setNavigationBarColor(ColorUtils.blendARGB(onVar5.OooO0o0, onVar5.OooOo0O, onVar5.OooO));
        } else {
            this.OooO0oo.setNavigationBarColor(onVar4.OooO0o);
        }
        return i2;
    }

    public final void Oooo000() {
        WindowInsetsController windowInsetsController;
        if (Build.VERSION.SDK_INT >= 30 && (windowInsetsController = this.OooOO0.getWindowInsetsController()) != null) {
            int i = OooO0O0.OooO00o[this.OooOOOO.OooOOO0.ordinal()];
            if (i == 1) {
                windowInsetsController.hide(WindowInsets.Type.statusBars());
                windowInsetsController.hide(WindowInsets.Type.navigationBars());
            } else if (i == 2) {
                windowInsetsController.hide(WindowInsets.Type.statusBars());
            } else if (i == 3) {
                windowInsetsController.hide(WindowInsets.Type.navigationBars());
            } else if (i == 4) {
                windowInsetsController.show(WindowInsets.Type.statusBars());
                windowInsetsController.show(WindowInsets.Type.navigationBars());
            }
            windowInsetsController.setSystemBarsBehavior(2);
        }
    }

    public final int Oooo00O(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            return i;
        }
        if (i2 >= 16) {
            int i3 = OooO0O0.OooO00o[this.OooOOOO.OooOOO0.ordinal()];
            if (i3 == 1) {
                i |= 518;
            } else if (i3 == 2) {
                i |= 1028;
            } else if (i3 == 3) {
                i |= 514;
            } else if (i3 == 4) {
                i |= 0;
            }
        }
        return i | 4096;
    }

    public void Oooo00o() {
        if (Build.VERSION.SDK_INT >= 19 && this.OooOOOO.Oooo0OO) {
            o00ooo();
            OoooOO0();
            OooOO0o();
            OooO0oO();
            ooOO();
            this.OooOo0O = true;
        }
    }

    public final void Oooo0O0() {
        this.OooO0oo.addFlags(67108864);
        Oooooo0();
        if (this.OooOOOo.OooOO0o() || OSUtils.isEMUI3_x()) {
            C1720on onVar = this.OooOOOO;
            if (!onVar.Oooo00o || !onVar.Oooo0) {
                this.OooO0oo.clearFlags(134217728);
            } else {
                this.OooO0oo.addFlags(134217728);
            }
            if (this.OooOOo0 == 0) {
                this.OooOOo0 = this.OooOOOo.OooO0Oo();
            }
            if (this.OooOOo == 0) {
                this.OooOOo = this.OooOOOo.OooO0oO();
            }
            OooooOo();
        }
    }

    public final void Oooo0OO(Window window) {
        this.OooO0oo = window;
        this.OooOOOO = new C1720on();
        ViewGroup viewGroup = (ViewGroup) this.OooO0oo.getDecorView();
        this.OooO = viewGroup;
        this.OooOO0 = (ViewGroup) viewGroup.findViewById(16908290);
    }

    public boolean Oooo0o() {
        return this.OooOOO0;
    }

    public boolean Oooo0o0() {
        return this.OooOo0O;
    }

    public final void OoooO() {
        OooOOOo();
        if (!this.OooOO0o && OSUtils.isEMUI3_x()) {
            OooOOOO();
        }
    }

    public void OoooO0() {
        C1934un unVar;
        OooO0Oo();
        if (this.OooOOO && (unVar = this.OooOO0O) != null) {
            C1720on onVar = unVar.OooOOOO;
            onVar.Oooo000 = unVar.OooOo;
            if (onVar.OooOOO0 != EnumC1682nn.FLAG_SHOW_BAR) {
                unVar.OoooOO0();
            }
        }
        this.OooOo0O = false;
    }

    public void OoooO00(Configuration configuration) {
        o00o0O();
        if (!OSUtils.isEMUI3_x() && Build.VERSION.SDK_INT != 19) {
            OooOO0o();
        } else if (!this.OooOo0O || this.OooOO0o || !this.OooOOOO.Oooo0) {
            OooOO0o();
        } else {
            Oooo00o();
        }
    }

    public void OoooO0O() {
        o00o0O();
        if (!this.OooOO0o && this.OooOo0O && this.OooOOOO != null) {
            if (OSUtils.isEMUI3_x() && this.OooOOOO.Oooo0O0) {
                Oooo00o();
            } else if (this.OooOOOO.OooOOO0 != EnumC1682nn.FLAG_SHOW_BAR) {
                OoooOO0();
            }
        }
    }

    public void OoooOO0() {
        int i = 256;
        if (Build.VERSION.SDK_INT < 21 || OSUtils.isEMUI3_x()) {
            Oooo0O0();
        } else {
            OooO();
            i = OoooOOO(OoooOoo(Oooo0(256)));
            o000oOoO();
        }
        this.OooO.setSystemUiVisibility(Oooo00O(i));
        OoooOoO();
        Oooo000();
        if (this.OooOOOO.Oooo0o != null) {
            C2044xn.OooO00o().OooO0O0(this.OooO0Oo.getApplication());
        }
    }

    public final int OoooOOO(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.OooOOOO.OooOOOO) ? i : i | 16;
    }

    @RequiresApi(api = 30)
    public final void OoooOOo() {
        WindowInsetsController windowInsetsController = this.OooOO0.getWindowInsetsController();
        if (this.OooOOOO.OooOOOO) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    public final void OoooOo0(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.OooOO0;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.OooOoO0 = i;
        this.OooOoO = i2;
        this.OooOoOO = i3;
        this.OooOoo0 = i4;
    }

    public final void OoooOoO() {
        if (OSUtils.isMIUI6Later()) {
            SpecialBarFontUtils.setMIUIBarDark(this.OooO0oo, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.OooOOOO.OooOOO);
            C1720on onVar = this.OooOOOO;
            if (onVar.Oooo00o) {
                SpecialBarFontUtils.setMIUIBarDark(this.OooO0oo, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", onVar.OooOOOO);
            }
        }
        if (OSUtils.isFlymeOS4Later()) {
            C1720on onVar2 = this.OooOOOO;
            int i = onVar2.OooOoo;
            if (i != 0) {
                SpecialBarFontUtils.setStatusBarDarkIcon(this.OooO0Oo, i);
            } else {
                SpecialBarFontUtils.setStatusBarDarkIcon(this.OooO0Oo, onVar2.OooOOO);
            }
        }
    }

    public final int OoooOoo(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.OooOOOO.OooOOO) ? i : i | 8192;
    }

    @RequiresApi(api = 30)
    public final void Ooooo00() {
        WindowInsetsController windowInsetsController = this.OooOO0.getWindowInsetsController();
        if (this.OooOOOO.OooOOO) {
            if (this.OooO0oo != null) {
                o00Ooo(8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    public final void OooooOo() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.OooO.findViewById(C1790qn.OooO0O0);
        if (findViewById == null) {
            findViewById = new View(this.OooO0Oo);
            findViewById.setId(C1790qn.OooO0O0);
            this.OooO.addView(findViewById);
        }
        if (this.OooOOOo.OooOOO0()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.OooOOOo.OooO0Oo());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.OooOOOo.OooO0oO(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        C1720on onVar = this.OooOOOO;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(onVar.OooO0o0, onVar.OooOo0O, onVar.OooO));
        C1720on onVar2 = this.OooOOOO;
        if (!onVar2.Oooo00o || !onVar2.Oooo0 || onVar2.OooOO0o) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    public C1934un Oooooo(boolean z) {
        OoooooO(z, 0.2f);
        return this;
    }

    public final void Oooooo0() {
        View findViewById = this.OooO.findViewById(C1790qn.OooO00o);
        if (findViewById == null) {
            findViewById = new View(this.OooO0Oo);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.OooOOOo.OooOO0());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(C1790qn.OooO00o);
            this.OooO.addView(findViewById);
        }
        C1720on onVar = this.OooOOOO;
        if (onVar.OooOo00) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(onVar.OooO0Oo, onVar.OooOo0, onVar.OooO0oO));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(onVar.OooO0Oo, 0, onVar.OooO0oO));
        }
    }

    public C1934un OoooooO(boolean z, @FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        this.OooOOOO.OooOOO = z;
        if (!z || Oooo0oo()) {
            C1720on onVar = this.OooOOOO;
            onVar.OooOoo = onVar.OooOooO;
            onVar.OooO0oO = onVar.OooO0oo;
        } else {
            this.OooOOOO.OooO0oO = f;
        }
        return this;
    }

    public C1934un Ooooooo(View view) {
        if (view == null) {
            return this;
        }
        o0OoOo0(view, true);
        return this;
    }

    public final void o000oOoO() {
        if (Build.VERSION.SDK_INT >= 30) {
            Ooooo00();
            OoooOOo();
        }
    }

    public C1934un o00O0O() {
        C1720on onVar = this.OooOOOO;
        onVar.OooO0Oo = 0;
        onVar.OooO0o0 = 0;
        onVar.OooOO0O = true;
        return this;
    }

    public C1934un o00Oo0() {
        this.OooOOOO.OooO0Oo = 0;
        return this;
    }

    public void o00Ooo(int i) {
        View decorView = this.OooO0oo.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public final void o00o0O() {
        this.OooOOOo = new C1646mn(this.OooO0Oo);
        if (!this.OooOo0O || this.OooOo0o) {
            this.OooOOoo = this.OooOOOo.OooO00o();
        }
    }

    public final void o00ooo() {
        OooO0O0();
        if (Build.VERSION.SDK_INT >= 19) {
            if (!this.OooOo0O || this.OooOO0o) {
                o00o0O();
            }
            C1934un unVar = this.OooOO0O;
            if (unVar != null) {
                if (this.OooOO0o) {
                    unVar.OooOOOO = this.OooOOOO;
                }
                if (this.OooOOO) {
                    C1934un unVar2 = this.OooOO0O;
                    if (unVar2.OooOo) {
                        unVar2.OooOOOO.Oooo000 = false;
                    }
                }
            }
        }
    }

    public C1934un o0OoOo0(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.OooOo0 == 0) {
            this.OooOo0 = 1;
        }
        C1720on onVar = this.OooOOOO;
        onVar.OooOoO = view;
        onVar.OooOo00 = z;
        return this;
    }

    public final void ooOO() {
        if (this.OooOOOO.OooOo0o.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.OooOOOO.OooOo0o.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.OooOOOO.OooO0Oo);
                Integer valueOf2 = Integer.valueOf(this.OooOOOO.OooOo0);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.OooOOOO.OooOo - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.OooOOOO.OooO0oO));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.OooOOOO.OooOo));
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        OoooO();
    }

    public C1934un(androidx.fragment.app.Fragment fragment) {
        this.OooOO0o = false;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = null;
        new HashMap();
        this.OooOo0 = 0;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOO0o = true;
        this.OooO0Oo = fragment.getActivity();
        this.OooO0o0 = fragment;
        OooO0o();
        Oooo0OO(this.OooO0Oo.getWindow());
    }

    public C1934un(Fragment fragment) {
        this.OooOO0o = false;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = null;
        new HashMap();
        this.OooOo0 = 0;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOO0o = true;
        this.OooO0Oo = fragment.getActivity();
        this.OooO0o = fragment;
        OooO0o();
        Oooo0OO(this.OooO0Oo.getWindow());
    }

    public C1934un(DialogFragment dialogFragment) {
        this.OooOO0o = false;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = null;
        new HashMap();
        this.OooOo0 = 0;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOOO = true;
        this.OooOOO0 = true;
        this.OooO0Oo = dialogFragment.getActivity();
        this.OooO0o0 = dialogFragment;
        this.OooO0oO = dialogFragment.getDialog();
        OooO0o();
        Oooo0OO(this.OooO0oO.getWindow());
    }

    public C1934un(android.app.DialogFragment dialogFragment) {
        this.OooOO0o = false;
        this.OooOOO0 = false;
        this.OooOOO = false;
        this.OooOOo0 = 0;
        this.OooOOo = 0;
        this.OooOOoo = 0;
        this.OooOo00 = null;
        new HashMap();
        this.OooOo0 = 0;
        this.OooOo0O = false;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = 0;
        this.OooOoO = 0;
        this.OooOoOO = 0;
        this.OooOoo0 = 0;
        this.OooOOO = true;
        this.OooOOO0 = true;
        this.OooO0Oo = dialogFragment.getActivity();
        this.OooO0o = dialogFragment;
        this.OooO0oO = dialogFragment.getDialog();
        OooO0o();
        Oooo0OO(this.OooO0oO.getWindow());
    }
}
