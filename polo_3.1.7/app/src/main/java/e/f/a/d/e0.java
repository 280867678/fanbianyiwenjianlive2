package e.f.a.d;

import android.content.Context;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;

/* compiled from: ScreenUtil.java */
/* loaded from: classes.dex */
public class e0 {
    public static int a(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels - c(context);
    }

    public static int b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int c(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int d(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME));
    }
}
