package pro.dxys.ad.util;

import android.content.Context;
import android.content.res.Resources;
import com.umeng.analytics.pro.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lpro/dxys/ad/util/AdSdkUnitUtil;", "", "Landroid/content/Context;", d.R, "", "pxValue", "density", "", "px2dpBefore", "(Landroid/content/Context;FF)I", "dpValue", "dp2px", "(Landroid/content/Context;F)I", "px2dp", "<init>", "()V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkUnitUtil {
    public static final AdSdkUnitUtil INSTANCE = new AdSdkUnitUtil();

    private AdSdkUnitUtil() {
    }

    public final int dp2px(Context context, float f) {
        float density;
        Intrinsics.checkNotNullParameter(context, "context");
        AdSdk.Companion companion = AdSdk.Companion;
        if (companion.getDensity() == 0.0f) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            density = resources.getDisplayMetrics().density;
        } else {
            density = companion.getDensity();
        }
        return (int) ((f * density) + 0.5f);
    }

    public final int px2dp(Context context, float f) {
        float density;
        Intrinsics.checkNotNullParameter(context, "context");
        AdSdk.Companion companion = AdSdk.Companion;
        if (companion.getDensity() == 0.0f) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            density = resources.getDisplayMetrics().density;
        } else {
            density = companion.getDensity();
        }
        return (int) ((f / density) + 0.5f);
    }

    public final int px2dpBefore(Context context, float f, float f2) {
        return (int) ((f / f2) + 0.5f);
    }
}
