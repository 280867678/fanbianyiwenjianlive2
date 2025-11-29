package io.fabric.sdk.android.services.settings;

import android.content.Context;
import android.graphics.BitmapFactory;
import io.fabric.sdk.android.c;
import io.fabric.sdk.android.k;
import io.fabric.sdk.android.services.common.CommonUtils;

/* compiled from: IconRequest.java */
/* loaded from: classes2.dex */
public class o {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public o(String str, int i, int i2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static o a(Context context, String str) {
        if (str != null) {
            try {
                int d = CommonUtils.d(context);
                k f = c.f();
                f.d("Fabric", "App icon resource ID is " + d);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(context.getResources(), d, options);
                return new o(str, d, options.outWidth, options.outHeight);
            } catch (Exception e) {
                c.f().b("Fabric", "Failed to load icon", e);
            }
        }
        return null;
    }
}
