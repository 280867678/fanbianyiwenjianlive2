package tencent.p435n8;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.qq.ssw6.R;
import tencent.p342k8.ThemeEnforcement;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.n8.b */
/* loaded from: classes.dex */
public abstract class BaseProgressIndicatorSpec {

    /* renamed from: a */
    public int f14671a;

    /* renamed from: b */
    public int f14672b;

    /* renamed from: c */
    public int[] f14673c;

    /* renamed from: d */
    public int f14674d;

    /* renamed from: e */
    public int f14675e;

    /* renamed from: f */
    public int f14676f;

    public BaseProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f14673c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        int[] iArr = C5582a.f21242d;
        ThemeEnforcement.m7404a(context, attributeSet, i, i2);
        ThemeEnforcement.m7403b(context, attributeSet, iArr, i, i2, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.f14671a = AnimatorSetCompat.m2364Q(context, obtainStyledAttributes, 8, dimensionPixelSize);
        this.f14672b = Math.min(AnimatorSetCompat.m2364Q(context, obtainStyledAttributes, 7, 0), this.f14671a / 2);
        this.f14675e = obtainStyledAttributes.getInt(4, 0);
        this.f14676f = obtainStyledAttributes.getInt(1, 0);
        if (!obtainStyledAttributes.hasValue(2)) {
            this.f14673c = new int[]{AnimatorSetCompat.m2370K(context, R.attr.colorPrimary, -1)};
        } else if (obtainStyledAttributes.peekValue(2).type != 1) {
            this.f14673c = new int[]{obtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(obtainStyledAttributes.getResourceId(2, -1));
            this.f14673c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f14674d = obtainStyledAttributes.getColor(6, -1);
        } else {
            this.f14674d = this.f14673c[0];
            TypedArray obtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f = obtainStyledAttributes2.getFloat(0, 0.2f);
            obtainStyledAttributes2.recycle();
            this.f14674d = AnimatorSetCompat.m2322q(this.f14674d, (int) (f * 255.0f));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public abstract void mo6793a();
}
