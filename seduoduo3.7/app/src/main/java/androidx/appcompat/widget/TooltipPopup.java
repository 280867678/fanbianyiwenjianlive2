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
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import com.p380ut.device.AidConstants;

/* loaded from: classes.dex */
public class TooltipPopup {

    /* renamed from: a */
    public final Context f1433a;

    /* renamed from: b */
    public final View f1434b;

    /* renamed from: c */
    public final TextView f1435c;

    /* renamed from: d */
    public final WindowManager.LayoutParams f1436d = new WindowManager.LayoutParams();

    /* renamed from: e */
    public final Rect f1437e = new Rect();

    /* renamed from: f */
    public final int[] f1438f = new int[2];

    /* renamed from: g */
    public final int[] f1439g = new int[2];

    public TooltipPopup(@NonNull Context context) {
        this.f1433a = context;
        this.f1434b = LayoutInflater.from(this.f1433a).inflate(C0072R.C0078layout.abc_tooltip, (ViewGroup) null);
        this.f1435c = (TextView) this.f1434b.findViewById(C0072R.C0076id.message);
        this.f1436d.setTitle(TooltipPopup.class.getSimpleName());
        this.f1436d.packageName = this.f1433a.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f1436d;
        layoutParams.type = AidConstants.EVENT_REQUEST_FAILED;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C0072R.C0079style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    /* renamed from: a */
    public void m41577a(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (m41576b()) {
            m41580a();
        }
        this.f1435c.setText(charSequence);
        m41578a(view, i, i2, z, this.f1436d);
        ((WindowManager) this.f1433a.getSystemService("window")).addView(this.f1434b, this.f1436d);
    }

    /* renamed from: b */
    public boolean m41576b() {
        return this.f1434b.getParent() != null;
    }

    /* renamed from: a */
    public void m41580a() {
        if (m41576b()) {
            ((WindowManager) this.f1433a.getSystemService("window")).removeView(this.f1434b);
        }
    }

    /* renamed from: a */
    public final void m41578a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int i3;
        int i4;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1433a.getResources().getDimensionPixelOffset(C0072R.dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1433a.getResources().getDimensionPixelOffset(C0072R.dimen.tooltip_precise_anchor_extra_offset);
            i4 = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            i4 = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1433a.getResources().getDimensionPixelOffset(z ? C0072R.dimen.tooltip_y_offset_touch : C0072R.dimen.tooltip_y_offset_non_touch);
        View a = m41579a(view);
        if (a == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        a.getWindowVisibleDisplayFrame(this.f1437e);
        Rect rect = this.f1437e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1433a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1437e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        a.getLocationOnScreen(this.f1439g);
        view.getLocationOnScreen(this.f1438f);
        int[] iArr = this.f1438f;
        int i5 = iArr[0];
        int[] iArr2 = this.f1439g;
        iArr[0] = i5 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (a.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1434b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1434b.getMeasuredHeight();
        int[] iArr3 = this.f1438f;
        int i6 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i7 = iArr3[1] + i4 + dimensionPixelOffset3;
        if (z) {
            if (i6 >= 0) {
                layoutParams.y = i6;
            } else {
                layoutParams.y = i7;
            }
        } else if (measuredHeight + i7 <= this.f1437e.height()) {
            layoutParams.y = i7;
        } else {
            layoutParams.y = i6;
        }
    }

    /* renamed from: a */
    public static View m41579a(View view) {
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
