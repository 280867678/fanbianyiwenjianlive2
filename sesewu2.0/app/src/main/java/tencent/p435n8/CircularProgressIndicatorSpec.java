package tencent.p435n8;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.qq.ssw6.R;
import tencent.p342k8.ThemeEnforcement;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.n8.g */
/* loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends BaseProgressIndicatorSpec {

    /* renamed from: g */
    public int f14694g;

    /* renamed from: h */
    public int f14695h;

    /* renamed from: i */
    public int f14696i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.circularProgressIndicatorStyle, 2131755764);
        int i = CircularProgressIndicator.f2356n;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        int[] iArr = C5582a.f21249k;
        ThemeEnforcement.m7404a(context, attributeSet, R.attr.circularProgressIndicatorStyle, 2131755764);
        ThemeEnforcement.m7403b(context, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, 2131755764, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, 2131755764);
        this.f14694g = Math.max(AnimatorSetCompat.m2364Q(context, obtainStyledAttributes, 2, dimensionPixelSize), this.f14671a * 2);
        this.f14695h = AnimatorSetCompat.m2364Q(context, obtainStyledAttributes, 1, dimensionPixelSize2);
        this.f14696i = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // tencent.p435n8.BaseProgressIndicatorSpec
    /* renamed from: a */
    public void mo6793a() {
    }
}
