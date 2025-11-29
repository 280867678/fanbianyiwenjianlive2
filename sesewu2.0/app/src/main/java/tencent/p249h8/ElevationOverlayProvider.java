package tencent.p249h8;

import android.content.Context;
import android.graphics.Color;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p241h0.ColorUtils;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.h8.a */
/* loaded from: classes.dex */
public class ElevationOverlayProvider {

    /* renamed from: a */
    public final boolean f10150a;

    /* renamed from: b */
    public final int f10151b;

    /* renamed from: c */
    public final int f10152c;

    /* renamed from: d */
    public final float f10153d;

    public ElevationOverlayProvider(Context context) {
        this.f10150a = AnimatorSetCompat.m2327n0(context, R.attr.elevationOverlayEnabled, false);
        this.f10151b = AnimatorSetCompat.m2370K(context, R.attr.elevationOverlayColor, 0);
        this.f10152c = AnimatorSetCompat.m2370K(context, R.attr.colorSurface, 0);
        this.f10153d = context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: a */
    public int m8319a(int i, float f) {
        if (!this.f10150a) {
            return i;
        }
        if (!(ColorUtils.m8382c(i, NeuQuant.maxnetpos) == this.f10152c)) {
            return i;
        }
        float f2 = this.f10153d;
        float f3 = 0.0f;
        if (f2 > 0.0f && f > 0.0f) {
            f3 = Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return ColorUtils.m8382c(AnimatorSetCompat.m2343f0(ColorUtils.m8382c(i, NeuQuant.maxnetpos), this.f10151b, f3), Color.alpha(i));
    }
}
