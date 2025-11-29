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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.aj */
/* loaded from: classes.dex */
class TooltipPopup {

    /* renamed from: a */
    private static final String f1520a = "TooltipPopup";

    /* renamed from: b */
    private final Context f1521b;

    /* renamed from: c */
    private final View f1522c;

    /* renamed from: d */
    private final TextView f1523d;

    /* renamed from: e */
    private final WindowManager.LayoutParams f1524e = new WindowManager.LayoutParams();

    /* renamed from: f */
    private final Rect f1525f = new Rect();

    /* renamed from: g */
    private final int[] f1526g = new int[2];

    /* renamed from: h */
    private final int[] f1527h = new int[2];

    /* JADX INFO: Access modifiers changed from: package-private */
    public TooltipPopup(Context context) {
        this.f1521b = context;
        this.f1522c = LayoutInflater.from(this.f1521b).inflate(C0060R.C0063layout.abc_tooltip, (ViewGroup) null);
        this.f1523d = (TextView) this.f1522c.findViewById(C0060R.C0062id.message);
        this.f1524e.setTitle(getClass().getSimpleName());
        this.f1524e.packageName = this.f1521b.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f1524e;
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C0060R.style.Animation_AppCompat_Tooltip;
        this.f1524e.flags = 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37746a(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (m37745b()) {
            m37749a();
        }
        this.f1523d.setText(charSequence);
        m37747a(view, i, i2, z, this.f1524e);
        ((WindowManager) this.f1521b.getSystemService("window")).addView(this.f1522c, this.f1524e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37749a() {
        if (m37745b()) {
            ((WindowManager) this.f1521b.getSystemService("window")).removeView(this.f1522c);
        }
    }

    /* renamed from: b */
    boolean m37745b() {
        return this.f1522c.getParent() != null;
    }

    /* renamed from: a */
    private void m37747a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int i3;
        int i4;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1521b.getResources().getDimensionPixelOffset(C0060R.dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1521b.getResources().getDimensionPixelOffset(C0060R.dimen.tooltip_precise_anchor_extra_offset);
            i4 = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            i4 = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1521b.getResources().getDimensionPixelOffset(z ? C0060R.dimen.tooltip_y_offset_touch : C0060R.dimen.tooltip_y_offset_non_touch);
        View a = m37748a(view);
        if (a == null) {
            Log.e(f1520a, "Cannot find app view");
            return;
        }
        a.getWindowVisibleDisplayFrame(this.f1525f);
        if (this.f1525f.left < 0 && this.f1525f.top < 0) {
            Resources resources = this.f1521b.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1525f.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        a.getLocationOnScreen(this.f1527h);
        view.getLocationOnScreen(this.f1526g);
        int[] iArr = this.f1526g;
        int i5 = iArr[0];
        int[] iArr2 = this.f1527h;
        iArr[0] = i5 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (a.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1522c.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1522c.getMeasuredHeight();
        int[] iArr3 = this.f1526g;
        int i6 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i7 = iArr3[1] + i4 + dimensionPixelOffset3;
        if (z) {
            if (i6 >= 0) {
                layoutParams.y = i6;
            } else {
                layoutParams.y = i7;
            }
        } else if (measuredHeight + i7 <= this.f1525f.height()) {
            layoutParams.y = i7;
        } else {
            layoutParams.y = i6;
        }
    }

    /* renamed from: a */
    private static View m37748a(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }
}
