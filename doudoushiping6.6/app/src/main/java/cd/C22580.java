package cd;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.support.annotation.RestrictTo;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̖̙̖̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22580 {
    private static final String TAG = "TooltipPopup";
    private final Context mContext;

    /* renamed from: ̖̙̗̖̗̗  reason: not valid java name and contains not printable characters */
    private final TextView f68455;

    /* renamed from: ̗̖̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private final View f68456;

    /* renamed from: ̖̙̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private final WindowManager.LayoutParams f68454 = new WindowManager.LayoutParams();

    /* renamed from: ̖̖̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private final Rect f68451 = new Rect();

    /* renamed from: ̖̙̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private final int[] f68453 = new int[2];

    /* renamed from: ̖̖̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private final int[] f68452 = new int[2];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22580(Context context) {
        this.mContext = context;
        this.f68456 = LayoutInflater.from(this.mContext).inflate(C22826.abc_tooltip, (ViewGroup) null);
        this.f68455 = (TextView) this.f68456.findViewById(C22828.message);
        this.f68454.setTitle(getClass().getSimpleName());
        this.f68454.packageName = this.mContext.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f68454;
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C22831.Animation_AppCompat_Tooltip;
        this.f68454.flags = 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public void m69305(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (isShowing()) {
            hide();
        }
        this.f68455.setText(charSequence);
        m69306(view, i, i2, z, this.f68454);
        ((WindowManager) this.mContext.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"))).addView(this.f68456, this.f68454);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void hide() {
        if (isShowing()) {
            ((WindowManager) this.mContext.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"))).removeView(this.f68456);
        }
    }

    boolean isShowing() {
        return this.f68456.getParent() != null;
    }

    /* renamed from: ̗ */
    private void m69306(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int i3;
        int i4;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(C22901.tooltip_precise_anchor_threshold);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.mContext.getResources().getDimensionPixelOffset(C22901.tooltip_precise_anchor_extra_offset);
            i4 = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            i4 = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.mContext.getResources().getDimensionPixelOffset(z ? C22901.tooltip_y_offset_touch : C22901.tooltip_y_offset_non_touch);
        View view2 = m72961(view);
        if (view2 == null) {
            Log.e(CryptoBox.decrypt("2F73174665C5B054A73EEFA5BD1DFD39"), CryptoBox.decrypt("585C74D5EAA122EAEFDCE8625FA4D274C42DA8A140D60E90"));
            return;
        }
        view2.getWindowVisibleDisplayFrame(this.f68451);
        if (this.f68451.left < 0 && this.f68451.top < 0) {
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier(CryptoBox.decrypt("509EA580A437C0FD7AC93DFEFE3294E88BF36076E7202E2A"), CryptoBox.decrypt("D99781F345BC84E2"), CryptoBox.decrypt("81C1B0ACEE22CCD5"));
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f68451.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        view2.getLocationOnScreen(this.f68452);
        view.getLocationOnScreen(this.f68453);
        int[] iArr = this.f68453;
        int i5 = iArr[0];
        int[] iArr2 = this.f68452;
        iArr[0] = i5 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (view2.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f68456.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f68456.getMeasuredHeight();
        int[] iArr3 = this.f68453;
        int i6 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i7 = iArr3[1] + i4 + dimensionPixelOffset3;
        if (z) {
            if (i6 >= 0) {
                layoutParams.y = i6;
            } else {
                layoutParams.y = i7;
            }
        } else if (measuredHeight + i7 <= this.f68451.height()) {
            layoutParams.y = i7;
        } else {
            layoutParams.y = i6;
        }
    }

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    private static View m72961(View view) {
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
