package android.support.p036v7.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.support.p036v7.p037a.C0512a;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* renamed from: android.support.v7.widget.bu */
/* loaded from: classes.dex */
class TooltipPopup {

    /* renamed from: a */
    private final Context f4169a;

    /* renamed from: b */
    private final View f4170b;

    /* renamed from: c */
    private final TextView f4171c;

    /* renamed from: d */
    private final WindowManager.LayoutParams f4172d = new WindowManager.LayoutParams();

    /* renamed from: e */
    private final Rect f4173e = new Rect();

    /* renamed from: f */
    private final int[] f4174f = new int[2];

    /* renamed from: g */
    private final int[] f4175g = new int[2];

    /* JADX INFO: Access modifiers changed from: package-private */
    public TooltipPopup(Context context) {
        this.f4169a = context;
        this.f4170b = LayoutInflater.from(this.f4169a).inflate(C0512a.C0519g.abc_tooltip, (ViewGroup) null);
        this.f4171c = (TextView) this.f4170b.findViewById(C0512a.C0518f.message);
        this.f4172d.setTitle(getClass().getSimpleName());
        this.f4172d.packageName = this.f4169a.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f4172d;
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C0512a.C0521i.Animation_AppCompat_Tooltip;
        this.f4172d.flags = 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21934a(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (m21933b()) {
            m21937a();
        }
        this.f4171c.setText(charSequence);
        m21935a(view, i, i2, z, this.f4172d);
        ((WindowManager) this.f4169a.getSystemService("window")).addView(this.f4170b, this.f4172d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21937a() {
        if (m21933b()) {
            ((WindowManager) this.f4169a.getSystemService("window")).removeView(this.f4170b);
        }
    }

    /* renamed from: b */
    boolean m21933b() {
        return this.f4170b.getParent() != null;
    }

    /* renamed from: a */
    private void m21935a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int i3;
        int i4;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f4169a.getResources().getDimensionPixelOffset(C0512a.C0516d.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f4169a.getResources().getDimensionPixelOffset(C0512a.C0516d.tooltip_precise_anchor_extra_offset);
            i4 = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            i4 = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f4169a.getResources().getDimensionPixelOffset(z ? C0512a.C0516d.tooltip_y_offset_touch : C0512a.C0516d.tooltip_y_offset_non_touch);
        View a = m21936a(view);
        if (a == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        a.getWindowVisibleDisplayFrame(this.f4173e);
        if (this.f4173e.left < 0 && this.f4173e.top < 0) {
            Resources resources = this.f4169a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f4173e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        a.getLocationOnScreen(this.f4175g);
        view.getLocationOnScreen(this.f4174f);
        int[] iArr = this.f4174f;
        int i5 = iArr[0];
        int[] iArr2 = this.f4175g;
        iArr[0] = i5 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (a.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f4170b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f4170b.getMeasuredHeight();
        int[] iArr3 = this.f4174f;
        int i6 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i7 = iArr3[1] + i4 + dimensionPixelOffset3;
        if (z) {
            if (i6 >= 0) {
                layoutParams.y = i6;
            } else {
                layoutParams.y = i7;
            }
        } else if (measuredHeight + i7 <= this.f4173e.height()) {
            layoutParams.y = i7;
        } else {
            layoutParams.y = i6;
        }
    }

    /* renamed from: a */
    private static View m21936a(View view) {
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
