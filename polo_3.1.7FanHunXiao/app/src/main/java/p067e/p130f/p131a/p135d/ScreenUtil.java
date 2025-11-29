package p067e.p130f.p131a.p135d;

import android.content.Context;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;

/* renamed from: e.f.a.d.e0 */
/* loaded from: classes.dex */
public class ScreenUtil {
    /* renamed from: a */
    public static int m9203a(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels - m9201c(context);
    }

    /* renamed from: b */
    public static int m9202b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: c */
    public static int m9201c(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: d */
    public static int m9200d(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME));
    }
}
