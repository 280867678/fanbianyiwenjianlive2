package android.support.design.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0221aq;
import android.support.design.C0318R;
import android.support.design.widget.BottomSheetBehavior;
import android.support.p019v4.view.AccessibilityDelegateCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.p022v7.app.AppCompatDialog;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class BottomSheetDialog extends AppCompatDialog {

    /* renamed from: a */
    boolean f1197a;

    /* renamed from: b */
    private BottomSheetBehavior<FrameLayout> f1198b;

    /* renamed from: c */
    private boolean f1199c;

    /* renamed from: d */
    private boolean f1200d;

    /* renamed from: e */
    private BottomSheetBehavior.AbstractC0375a f1201e;

    public BottomSheetDialog(@AbstractC0208af Context context) {
        this(context, 0);
    }

    public BottomSheetDialog(@AbstractC0208af Context context, @AbstractC0221aq int i) {
        super(context, m71525a(context, i));
        this.f1197a = true;
        this.f1199c = true;
        this.f1201e = new BottomSheetBehavior.AbstractC0375a() { // from class: android.support.design.widget.BottomSheetDialog.4
            @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0375a
            /* renamed from: a */
            public void mo71524a(@AbstractC0208af View view, float f) {
            }

            @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0375a
            /* renamed from: a */
            public void mo71523a(@AbstractC0208af View view, int i2) {
                if (i2 == 5) {
                    BottomSheetDialog.this.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
    }

    protected BottomSheetDialog(@AbstractC0208af Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.f1197a = true;
        this.f1199c = true;
        this.f1201e = new BottomSheetBehavior.AbstractC0375a() { // from class: android.support.design.widget.BottomSheetDialog.4
            @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0375a
            /* renamed from: a */
            public void mo71524a(@AbstractC0208af View view, float f) {
            }

            @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0375a
            /* renamed from: a */
            public void mo71523a(@AbstractC0208af View view, int i2) {
                if (i2 == 5) {
                    BottomSheetDialog.this.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
        this.f1197a = z;
    }

    @Override // android.support.p022v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(@AbstractC0203aa int i) {
        super.setContentView(m71526a(i, null, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.support.p022v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m71526a(0, view, null));
    }

    @Override // android.support.p022v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m71526a(0, view, layoutParams));
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f1197a != z) {
            this.f1197a = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f1198b;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m71542a(z);
            }
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f1198b;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m71540b(4);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f1197a) {
            this.f1197a = true;
        }
        this.f1199c = z;
        this.f1200d = true;
    }

    /* renamed from: a */
    private View m71526a(int i, View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C0318R.C0322layout.design_bottom_sheet_dialog, null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) frameLayout.findViewById(C0318R.C0321id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout2 = (FrameLayout) coordinatorLayout.findViewById(C0318R.C0321id.design_bottom_sheet);
        this.f1198b = BottomSheetBehavior.m71539b(frameLayout2);
        this.f1198b.m71546a(this.f1201e);
        this.f1198b.m71542a(this.f1197a);
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C0318R.C0321id.touch_outside).setOnClickListener(new View.OnClickListener() { // from class: android.support.design.widget.BottomSheetDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (BottomSheetDialog.this.f1197a && BottomSheetDialog.this.isShowing() && BottomSheetDialog.this.m71527a()) {
                    BottomSheetDialog.this.cancel();
                }
            }
        });
        ViewCompat.setAccessibilityDelegate(frameLayout2, new AccessibilityDelegateCompat() { // from class: android.support.design.widget.BottomSheetDialog.2
            @Override // android.support.p019v4.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (BottomSheetDialog.this.f1197a) {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                    return;
                }
                accessibilityNodeInfoCompat.setDismissable(false);
            }

            @Override // android.support.p019v4.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 != 1048576 || !BottomSheetDialog.this.f1197a) {
                    return super.performAccessibilityAction(view2, i2, bundle);
                }
                BottomSheetDialog.this.cancel();
                return true;
            }
        });
        frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: android.support.design.widget.BottomSheetDialog.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return frameLayout;
    }

    /* renamed from: a */
    boolean m71527a() {
        if (!this.f1200d) {
            if (Build.VERSION.SDK_INT < 11) {
                this.f1199c = true;
            } else {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
                this.f1199c = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
            }
            this.f1200d = true;
        }
        return this.f1199c;
    }

    /* renamed from: a */
    private static int m71525a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(C0318R.attr.bottomSheetDialogTheme, typedValue, true)) {
            return typedValue.resourceId;
        }
        return C0318R.style.Theme_Design_Light_BottomSheetDialog;
    }
}
