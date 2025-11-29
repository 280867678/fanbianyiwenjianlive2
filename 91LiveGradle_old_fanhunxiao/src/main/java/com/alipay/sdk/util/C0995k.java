package com.alipay.sdk.util;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.alipay.sdk.encrypt.C0957a;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayInputStream;
import java.io.Closeable;

/* renamed from: com.alipay.sdk.util.k */
public class C0995k {
    /* renamed from: a */
    public static Drawable m1347a(String str, Context context) {
        return m1348a(str, context, 480);
    }

    /* renamed from: a */
    public static Drawable m1348a(String str, Context context, int i) {
        ByteArrayInputStream byteArrayInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(C0957a.m1185a(str));
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (i <= 0) {
                    i = TbsListener.ErrorCode.TPATCH_VERSION_FAILED;
                }
                options.inDensity = i;
                options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(byteArrayInputStream, null, options));
                m1349a(byteArrayInputStream);
                return bitmapDrawable;
            } catch (Throwable unused) {
                m1349a(byteArrayInputStream);
                return null;
            }
        } catch (Throwable unused2) {
            byteArrayInputStream = null;
            m1349a(byteArrayInputStream);
            return null;
        }
    }

    /* renamed from: a */
    private static void m1349a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
