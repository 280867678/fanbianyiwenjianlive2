package tencent.p028a8;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p302j.AppCompatDialog;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.OnApplyWindowInsetsListener;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.a8.d */
/* loaded from: classes.dex */
public class BottomSheetDialog extends AppCompatDialog {

    /* renamed from: m */
    public static final /* synthetic */ int f5422m = 0;

    /* renamed from: c */
    public BottomSheetBehavior<FrameLayout> f5423c;

    /* renamed from: d */
    public FrameLayout f5424d;

    /* renamed from: e */
    public CoordinatorLayout f5425e;

    /* renamed from: f */
    public FrameLayout f5426f;

    /* renamed from: g */
    public boolean f5427g;

    /* renamed from: h */
    public boolean f5428h;

    /* renamed from: i */
    public boolean f5429i;

    /* renamed from: j */
    public BottomSheetBehavior.AbstractC0362d f5430j;

    /* renamed from: k */
    public boolean f5431k;

    /* renamed from: l */
    public BottomSheetBehavior.AbstractC0362d f5432l;

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$a */
    /* loaded from: classes.dex */
    public class C0858a implements OnApplyWindowInsetsListener {
        public C0858a() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            BottomSheetDialog dVar = BottomSheetDialog.this;
            BottomSheetBehavior.AbstractC0362d dVar2 = dVar.f5430j;
            if (dVar2 != null) {
                dVar.f5423c.f2063P.remove(dVar2);
            }
            BottomSheetDialog dVar3 = BottomSheetDialog.this;
            dVar3.f5430j = new C0863f(dVar3.f5426f, b0Var, null);
            BottomSheetDialog dVar4 = BottomSheetDialog.this;
            dVar4.f5423c.m11850B(dVar4.f5430j);
            return b0Var;
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0859b implements View.OnClickListener {
        public View$OnClickListenerC0859b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomSheetDialog dVar = BottomSheetDialog.this;
            if (dVar.f5427g && dVar.isShowing()) {
                BottomSheetDialog dVar2 = BottomSheetDialog.this;
                if (!dVar2.f5429i) {
                    TypedArray obtainStyledAttributes = dVar2.getContext().obtainStyledAttributes(new int[]{16843611});
                    dVar2.f5428h = obtainStyledAttributes.getBoolean(0, true);
                    obtainStyledAttributes.recycle();
                    dVar2.f5429i = true;
                }
                if (dVar2.f5428h) {
                    BottomSheetDialog.this.cancel();
                }
            }
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$c */
    /* loaded from: classes.dex */
    public class C0860c extends AccessibilityDelegateCompat {
        public C0860c() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            if (BottomSheetDialog.this.f5427g) {
                bVar.f16854a.addAction(1048576);
                bVar.f16854a.setDismissable(true);
                return;
            }
            bVar.f16854a.setDismissable(false);
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: g */
        public boolean mo6604g(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                BottomSheetDialog dVar = BottomSheetDialog.this;
                if (dVar.f5427g) {
                    dVar.cancel();
                    return true;
                }
            }
            return super.mo6604g(view, i, bundle);
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$d */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0861d implements View.OnTouchListener {
        public View$OnTouchListenerC0861d(BottomSheetDialog dVar) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$e */
    /* loaded from: classes.dex */
    public class C0862e extends BottomSheetBehavior.AbstractC0362d {
        public C0862e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0362d
        /* renamed from: a */
        public void mo9904a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0362d
        /* renamed from: b */
        public void mo9903b(View view, int i) {
            if (i == 5) {
                BottomSheetDialog.this.cancel();
            }
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: tencent.a8.d$f */
    /* loaded from: classes.dex */
    public static class C0863f extends BottomSheetBehavior.AbstractC0362d {

        /* renamed from: a */
        public final boolean f5433a;

        /* renamed from: b */
        public final boolean f5434b;

        /* renamed from: c */
        public final WindowInsetsCompat f5435c;

        public C0863f(View view, WindowInsetsCompat b0Var, C0858a aVar) {
            ColorStateList colorStateList;
            this.f5435c = b0Var;
            boolean z = (view.getSystemUiVisibility() & RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST) != 0;
            this.f5434b = z;
            MaterialShapeDrawable hVar = BottomSheetBehavior.m11844H(view).f2079i;
            if (hVar != null) {
                colorStateList = hVar.f19615a.f19640d;
            } else {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                colorStateList = view.getBackgroundTintList();
            }
            if (colorStateList != null) {
                this.f5433a = AnimatorSetCompat.m2355Z(colorStateList.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.f5433a = AnimatorSetCompat.m2355Z(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.f5433a = z;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0362d
        /* renamed from: a */
        public void mo9904a(View view, float f) {
            m9902c(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0362d
        /* renamed from: b */
        public void mo9903b(View view, int i) {
            m9902c(view);
        }

        /* renamed from: c */
        public final void m9902c(View view) {
            if (view.getTop() < this.f5435c.m6588e()) {
                boolean z = this.f5433a;
                int i = BottomSheetDialog.f5422m;
                int systemUiVisibility = view.getSystemUiVisibility();
                view.setSystemUiVisibility(z ? systemUiVisibility | RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST : systemUiVisibility & (-8193));
                view.setPadding(view.getPaddingLeft(), this.f5435c.m6588e() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                boolean z2 = this.f5434b;
                int i2 = BottomSheetDialog.f5422m;
                int systemUiVisibility2 = view.getSystemUiVisibility();
                view.setSystemUiVisibility(z2 ? systemUiVisibility2 | RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST : systemUiVisibility2 & (-8193));
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BottomSheetDialog(android.content.Context r4, int r5) {
        /*
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L1b
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 2130968715(0x7f04008b, float:1.7546091E38)
            boolean r1 = r1.resolveAttribute(r2, r5, r0)
            if (r1 == 0) goto L18
            int r5 = r5.resourceId
            goto L1b
        L18:
            r5 = 2131755537(0x7f100211, float:1.9141956E38)
        L1b:
            r3.<init>(r4, r5)
            r3.f5427g = r0
            r3.f5428h = r0
            tencent.a8.d$e r4 = new tencent.a8.d$e
            r4.<init>()
            r3.f5432l = r4
            r3.m7994c(r0)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            int[] r5 = new int[r0]
            r0 = 2130968972(0x7f04018c, float:1.7546613E38)
            r1 = 0
            r5[r1] = r0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            boolean r4 = r4.getBoolean(r1, r1)
            r3.f5431k = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p028a8.BottomSheetDialog.<init>(android.content.Context, int):void");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f5423c == null) {
            m9906e();
        }
        super.cancel();
    }

    /* renamed from: e */
    public final FrameLayout m9906e() {
        if (this.f5424d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f5424d = frameLayout;
            this.f5425e = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f5424d.findViewById(R.id.design_bottom_sheet);
            this.f5426f = frameLayout2;
            BottomSheetBehavior<FrameLayout> H = BottomSheetBehavior.m11844H(frameLayout2);
            this.f5423c = H;
            H.m11850B(this.f5432l);
            this.f5423c.m11841K(this.f5427g);
        }
        return this.f5424d;
    }

    /* renamed from: g */
    public final View m9905g(int i, View view, ViewGroup.LayoutParams layoutParams) {
        m9906e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f5424d.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f5431k) {
            ViewCompat.m6521r(this.f5426f, new C0858a());
        }
        this.f5426f.removeAllViews();
        if (layoutParams == null) {
            this.f5426f.addView(view);
        } else {
            this.f5426f.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new View$OnClickListenerC0859b());
        ViewCompat.m6522q(this.f5426f, new C0860c());
        this.f5426f.setOnTouchListener(new View$OnTouchListenerC0861d(this));
        return this.f5424d;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.f5431k && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f5424d;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.f5425e;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f5423c;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f2053F == 5) {
            bottomSheetBehavior.m11839M(4);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f5427g != z) {
            this.f5427g = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f5423c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m11841K(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f5427g) {
            this.f5427g = true;
        }
        this.f5428h = z;
        this.f5429i = true;
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(m9905g(i, null, null));
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m9905g(0, view, null));
    }

    @Override // tencent.p302j.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m9905g(0, view, layoutParams));
    }
}
