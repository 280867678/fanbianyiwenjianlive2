package tencent.p435n8;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.qq.ssw6.R;
import tencent.p342k8.ThemeEnforcement;
import tencent.p651u7.C5582a;

/* renamed from: tencent.n8.t */
/* loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {

    /* renamed from: g */
    public int f14742g;

    /* renamed from: h */
    public int f14743h;

    /* renamed from: i */
    public boolean f14744i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.linearProgressIndicatorStyle, 2131755776);
        int i = LinearProgressIndicator.f2357n;
        int[] iArr = C5582a.f21261w;
        boolean z = false;
        ThemeEnforcement.m7404a(context, attributeSet, R.attr.linearProgressIndicatorStyle, 2131755776);
        ThemeEnforcement.m7403b(context, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, 2131755776, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, 2131755776);
        this.f14742g = obtainStyledAttributes.getInt(0, 1);
        this.f14743h = obtainStyledAttributes.getInt(1, 0);
        obtainStyledAttributes.recycle();
        mo6793a();
        this.f14744i = this.f14743h == 1 ? true : z;
    }

    @Override // tencent.p435n8.BaseProgressIndicatorSpec
    /* renamed from: a */
    public void mo6793a() {
        if (this.f14742g != 0) {
            return;
        }
        if (this.f14672b > 0) {
            throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
        } else if (this.f14673c.length < 3) {
            throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
        }
    }
}
