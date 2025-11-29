package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import p006b.p007a.C0874d;
import p006b.p007a.C0876f;
import p006b.p007a.C0877g;
import p006b.p007a.C0879i;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.k0 */
/* loaded from: classes.dex */
public class C0254k0 {

    /* renamed from: a */
    private final Context f1200a;

    /* renamed from: b */
    private final View f1201b;

    /* renamed from: c */
    private final TextView f1202c;

    /* renamed from: d */
    private final WindowManager.LayoutParams f1203d;

    /* renamed from: e */
    private final Rect f1204e = new Rect();

    /* renamed from: f */
    private final int[] f1205f = new int[2];

    /* renamed from: g */
    private final int[] f1206g = new int[2];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0254k0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1203d = layoutParams;
        this.f1200a = context;
        View inflate = LayoutInflater.from(context).inflate(C0877g.f4377u, (ViewGroup) null);
        this.f1201b = inflate;
        this.f1202c = (TextView) inflate.findViewById(C0876f.f4355y);
        layoutParams.setTitle(C0254k0.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C0879i.f4393a;
        layoutParams.flags = 24;
    }

    /* renamed from: a */
    private void m26694a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1200a.getResources().getDimensionPixelOffset(C0874d.f4260j);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1200a.getResources().getDimensionPixelOffset(C0874d.f4259i);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1200a.getResources().getDimensionPixelOffset(z ? C0874d.f4262l : C0874d.f4261k);
        View m26693b = m26693b(view);
        if (m26693b == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        m26693b.getWindowVisibleDisplayFrame(this.f1204e);
        Rect rect = this.f1204e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1200a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1204e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        m26693b.getLocationOnScreen(this.f1206g);
        view.getLocationOnScreen(this.f1205f);
        int[] iArr = this.f1205f;
        int i4 = iArr[0];
        int[] iArr2 = this.f1206g;
        iArr[0] = i4 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (m26693b.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1201b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1201b.getMeasuredHeight();
        int[] iArr3 = this.f1205f;
        int i5 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i6 = iArr3[1] + height + dimensionPixelOffset3;
        if (!z ? measuredHeight + i6 > this.f1204e.height() : i5 >= 0) {
            layoutParams.y = i5;
        } else {
            layoutParams.y = i6;
        }
    }

    /* renamed from: b */
    private static View m26693b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
            return rootView;
        }
        return rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m26692c() {
        if (!m26691d()) {
            return;
        }
        ((WindowManager) this.f1200a.getSystemService("window")).removeView(this.f1201b);
    }

    /* renamed from: d */
    boolean m26691d() {
        return this.f1201b.getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26690e(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (m26691d()) {
            m26692c();
        }
        this.f1202c.setText(charSequence);
        m26694a(view, i, i2, z, this.f1203d);
        ((WindowManager) this.f1200a.getSystemService("window")).addView(this.f1201b, this.f1203d);
    }
}
