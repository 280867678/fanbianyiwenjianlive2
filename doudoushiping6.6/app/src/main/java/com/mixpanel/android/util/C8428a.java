package com.mixpanel.android.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.mixpanel.android.util.a */
/* loaded from: classes3.dex */
public class C8428a {

    /* renamed from: a */
    private static final String f27238a = "MixpanelAPI.ActImgUtils";

    @AbstractC0209ag
    /* renamed from: a */
    public static Bitmap m42411a(Activity activity, int i, int i2, boolean z) {
        View rootView = activity.findViewById(16908290).getRootView();
        if (rootView.getWidth() <= 0 || rootView.getHeight() <= 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Drawable background = rootView.getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        rootView.draw(canvas);
        if (createBitmap == null || createBitmap.getWidth() <= 0 || createBitmap.getHeight() <= 0) {
            return null;
        }
        if (z) {
            i = createBitmap.getWidth() / i;
            i2 = createBitmap.getHeight() / i2;
        }
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        try {
            return Bitmap.createScaledBitmap(createBitmap, i, i2, false);
        } catch (OutOfMemoryError unused) {
            C8435f.m42389c(f27238a, "Not enough memory to produce scaled image, returning a null screenshot");
            return null;
        }
    }

    /* renamed from: a */
    public static int m42412a(Activity activity) {
        Bitmap a = m42411a(activity, 1, 1, false);
        return m42413a(a != null ? a.getPixel(0, 0) : -16777216);
    }

    /* renamed from: a */
    public static int m42410a(Bitmap bitmap) {
        return m42413a(bitmap != null ? Bitmap.createScaledBitmap(bitmap, 1, 1, false).getPixel(0, 0) : -16777216);
    }

    /* renamed from: a */
    public static int m42413a(int i) {
        Color.colorToHSV(i, r0);
        float[] fArr = {0.0f, 0.0f, 0.3f};
        return Color.HSVToColor(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, fArr);
    }
}
