package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.support.design.C0101a;
import android.support.design.widget.BottomSheetBehavior;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p036v7.app.AppCompatDialog;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.design.widget.a */
/* loaded from: classes.dex */
public class BottomSheetDialog extends AppCompatDialog {

    /* renamed from: b */
    private BottomSheetBehavior<FrameLayout> f1336b;

    /* renamed from: d */
    private boolean f1338d;

    /* renamed from: a */
    boolean f1335a = true;

    /* renamed from: c */
    private boolean f1337c = true;

    /* renamed from: e */
    private BottomSheetBehavior.AbstractC0165a f1339e = new BottomSheetBehavior.AbstractC0165a() { // from class: android.support.design.widget.a.4
        @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0165a
        /* renamed from: a */
        public void mo25099a(View view, float f) {
        }

        @Override // android.support.design.widget.BottomSheetBehavior.AbstractC0165a
        /* renamed from: a */
        public void mo25098a(View view, int i) {
            if (i == 5) {
                BottomSheetDialog.this.cancel();
            }
        }
    };

    public BottomSheetDialog(Context context, int i) {
        super(context, m25100a(context, i));
        m23248a(1);
    }

    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(m25101a(i, null, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(NTLMConstants.FLAG_UNIDENTIFIED_9);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m25101a(0, view, null));
    }

    @Override // android.support.p036v7.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m25101a(0, view, layoutParams));
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f1335a != z) {
            this.f1335a = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f1336b;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m25343b(z);
            }
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f1336b;
        if (bottomSheetBehavior != null && bottomSheetBehavior.m25355a() == 5) {
            this.f1336b.m25346b(4);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f1335a) {
            this.f1335a = true;
        }
        this.f1337c = z;
        this.f1338d = true;
    }

    /* renamed from: a */
    private View m25101a(int i, View view, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C0101a.C0108g.design_bottom_sheet_dialog, null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) frameLayout.findViewById(C0101a.C0106e.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout2 = (FrameLayout) coordinatorLayout.findViewById(C0101a.C0106e.design_bottom_sheet);
        this.f1336b = BottomSheetBehavior.m25344b(frameLayout2);
        this.f1336b.m25353a(this.f1339e);
        this.f1336b.m25343b(this.f1335a);
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C0101a.C0106e.touch_outside).setOnClickListener(new View.OnClickListener() { // from class: android.support.design.widget.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (BottomSheetDialog.this.f1335a && BottomSheetDialog.this.isShowing() && BottomSheetDialog.this.m25102a()) {
                    BottomSheetDialog.this.cancel();
                }
            }
        });
        ViewCompat.m23690a(frameLayout2, new AccessibilityDelegateCompat() { // from class: android.support.design.widget.a.2
            @Override // android.support.p025v4.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo3357a(View view2, AccessibilityNodeInfoCompat cVar) {
                super.mo3357a(view2, cVar);
                if (BottomSheetDialog.this.f1335a) {
                    cVar.m23814a(NTLMConstants.FLAG_UNIDENTIFIED_4);
                    cVar.m23799d(true);
                    return;
                }
                cVar.m23799d(false);
            }

            @Override // android.support.p025v4.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public boolean mo3358a(View view2, int i2, Bundle bundle) {
                if (i2 != 1048576 || !BottomSheetDialog.this.f1335a) {
                    return super.mo3358a(view2, i2, bundle);
                }
                BottomSheetDialog.this.cancel();
                return true;
            }
        });
        frameLayout2.setOnTouchListener(new View.OnTouchListener() { // from class: android.support.design.widget.a.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return frameLayout;
    }

    /* renamed from: a */
    boolean m25102a() {
        if (!this.f1338d) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843611});
            this.f1337c = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
            this.f1338d = true;
        }
        return this.f1337c;
    }

    /* renamed from: a */
    private static int m25100a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(C0101a.C0103b.bottomSheetDialogTheme, typedValue, true)) {
            return typedValue.resourceId;
        }
        return C0101a.C0109h.Theme_Design_Light_BottomSheetDialog;
    }
}
