package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.C3162R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public class BottomSheetDialog extends AppCompatDialog {

    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> f22426c;

    /* renamed from: d */
    public FrameLayout f22427d;

    /* renamed from: e */
    public CoordinatorLayout f22428e;

    /* renamed from: f */
    public FrameLayout f22429f;

    /* renamed from: g */
    public boolean f22430g;

    /* renamed from: j */
    public boolean f22433j;

    /* renamed from: k */
    public BottomSheetBehavior.BottomSheetCallback f22434k;

    /* renamed from: h */
    public boolean f22431h = true;

    /* renamed from: i */
    public boolean f22432i = true;
    @NonNull

    /* renamed from: m */
    public BottomSheetBehavior.BottomSheetCallback f22436m = new BottomSheetBehavior.BottomSheetCallback() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.5
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21422a(@NonNull View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21421a(@NonNull View view, int i) {
            if (i == 5) {
                BottomSheetDialog.this.cancel();
            }
        }
    };

    /* renamed from: l */
    public boolean f22435l = getContext().getTheme().obtainStyledAttributes(new int[]{C3162R.attr.enableEdgeToEdge}).getBoolean(0, false);

    /* loaded from: classes.dex */
    private static class EdgeToEdgeCallback extends BottomSheetBehavior.BottomSheetCallback {

        /* renamed from: a */
        public final boolean f22437a;

        /* renamed from: b */
        public final boolean f22438b;

        /* renamed from: c */
        public final WindowInsetsCompat f22439c;

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21421a(@NonNull View view, int i) {
            m21428a(view);
        }

        public EdgeToEdgeCallback(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            ColorStateList colorStateList;
            this.f22439c = windowInsetsCompat;
            this.f22438b = Build.VERSION.SDK_INT >= 23 && (view.getSystemUiVisibility() & 8192) != 0;
            MaterialShapeDrawable g = BottomSheetBehavior.m21491b(view).m21466g();
            if (g != null) {
                colorStateList = g.m20164h();
            } else {
                colorStateList = ViewCompat.m39601i(view);
            }
            if (colorStateList != null) {
                this.f22437a = MaterialColors.m21061a(colorStateList.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.f22437a = MaterialColors.m21061a(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.f22437a = this.f22438b;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        /* renamed from: a */
        public void mo21422a(@NonNull View view, float f) {
            m21428a(view);
        }

        /* renamed from: a */
        public final void m21428a(View view) {
            if (view.getTop() < this.f22439c.m39481j()) {
                BottomSheetDialog.m21438a(view, this.f22437a);
                view.setPadding(view.getPaddingLeft(), this.f22439c.m39481j() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                BottomSheetDialog.m21438a(view, this.f22438b);
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }
    }

    public BottomSheetDialog(@NonNull Context context, @StyleRes int i) {
        super(context, m21439a(context, i));
        m42565a(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> c = m21433c();
        if (!this.f22430g || c.m21462h() == 5) {
            super.cancel();
        } else {
            c.m21465g(5);
        }
    }

    /* renamed from: d */
    public boolean m21431d() {
        return this.f22430g;
    }

    /* renamed from: e */
    public void m21430e() {
        this.f22426c.m21489b(this.f22436m);
    }

    /* renamed from: f */
    public boolean m21429f() {
        if (!this.f22433j) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f22432i = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f22433j = true;
        }
        return this.f22432i;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null && Build.VERSION.SDK_INT >= 21) {
            boolean z = this.f22435l && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f22427d;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.f22428e;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.setStatusBarColor(0);
                window.addFlags(Integer.MIN_VALUE);
                if (Build.VERSION.SDK_INT < 23) {
                    window.addFlags(67108864);
                }
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f22426c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.m21462h() == 5) {
            this.f22426c.m21465g(4);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f22431h != z) {
            this.f22431h = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f22426c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m21475d(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f22431h) {
            this.f22431h = true;
        }
        this.f22432i = z;
        this.f22433j = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(@LayoutRes int i) {
        super.setContentView(m21440a(i, null, null));
    }

    /* renamed from: b */
    public final FrameLayout m21435b() {
        if (this.f22427d == null) {
            this.f22427d = (FrameLayout) View.inflate(getContext(), C3162R.C3168layout.design_bottom_sheet_dialog, null);
            this.f22428e = (CoordinatorLayout) this.f22427d.findViewById(C3162R.C3166id.coordinator);
            this.f22429f = (FrameLayout) this.f22427d.findViewById(C3162R.C3166id.design_bottom_sheet);
            this.f22426c = BottomSheetBehavior.m21491b(this.f22429f);
            this.f22426c.m21499a(this.f22436m);
            this.f22426c.m21475d(this.f22431h);
        }
        return this.f22427d;
    }

    @NonNull
    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> m21433c() {
        if (this.f22426c == null) {
            m21435b();
        }
        return this.f22426c;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m21440a(0, view, null));
    }

    /* renamed from: a */
    public final View m21440a(int i, @Nullable View view, @Nullable ViewGroup.LayoutParams layoutParams) {
        m21435b();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f22427d.findViewById(C3162R.C3166id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f22435l) {
            ViewCompat.m39640a(this.f22429f, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                /* renamed from: a */
                public WindowInsetsCompat mo19878a(View view2, WindowInsetsCompat windowInsetsCompat) {
                    if (BottomSheetDialog.this.f22434k != null) {
                        BottomSheetDialog.this.f22426c.m21489b(BottomSheetDialog.this.f22434k);
                    }
                    if (windowInsetsCompat != null) {
                        BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
                        bottomSheetDialog.f22434k = new EdgeToEdgeCallback(bottomSheetDialog.f22429f, windowInsetsCompat);
                        BottomSheetDialog.this.f22426c.m21499a(BottomSheetDialog.this.f22434k);
                    }
                    return windowInsetsCompat;
                }
            });
        }
        this.f22429f.removeAllViews();
        if (layoutParams == null) {
            this.f22429f.addView(view);
        } else {
            this.f22429f.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C3162R.C3166id.touch_outside).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
                if (bottomSheetDialog.f22431h && bottomSheetDialog.isShowing() && BottomSheetDialog.this.m21429f()) {
                    BottomSheetDialog.this.cancel();
                }
            }
        });
        ViewCompat.m39642a(this.f22429f, new AccessibilityDelegateCompat() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.3
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view2, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view2, accessibilityNodeInfoCompat);
                if (BottomSheetDialog.this.f22431h) {
                    accessibilityNodeInfoCompat.m39432a(SKWinNTUtils.MEM_TOP_DOWN);
                    accessibilityNodeInfoCompat.m39385f(true);
                    return;
                }
                accessibilityNodeInfoCompat.m39385f(false);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public boolean mo19877a(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576) {
                    BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
                    if (bottomSheetDialog.f22431h) {
                        bottomSheetDialog.cancel();
                        return true;
                    }
                }
                return super.mo19877a(view2, i2, bundle);
            }
        });
        this.f22429f.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.bottomsheet.BottomSheetDialog.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return this.f22427d;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m21440a(0, view, layoutParams));
    }

    /* renamed from: a */
    public static int m21439a(@NonNull Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(C3162R.attr.bottomSheetDialogTheme, typedValue, true)) {
            return typedValue.resourceId;
        }
        return C3162R.C3169style.Theme_Design_Light_BottomSheetDialog;
    }

    /* renamed from: a */
    public static void m21438a(@NonNull View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }
}
