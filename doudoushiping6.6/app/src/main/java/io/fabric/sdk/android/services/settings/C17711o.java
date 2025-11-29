package io.fabric.sdk.android.services.settings;

import android.content.Context;
import android.graphics.BitmapFactory;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.CommonUtils;

/* renamed from: io.fabric.sdk.android.services.settings.o */
/* loaded from: classes.dex */
public class C17711o {

    /* renamed from: a */
    public final String f56233a;

    /* renamed from: b */
    public final int f56234b;

    /* renamed from: c */
    public final int f56235c;

    /* renamed from: d */
    public final int f56236d;

    public C17711o(String str, int i, int i2, int i3) {
        this.f56233a = str;
        this.f56234b = i;
        this.f56235c = i2;
        this.f56236d = i3;
    }

    /* renamed from: a */
    public static C17711o m17442a(Context context, String str) {
        if (str != null) {
            try {
                int m = CommonUtils.m17870m(context);
                AbstractC17571l i = C17558d.m18063i();
                i.mo18001a(C17558d.f55732a, "App icon resource ID is " + m);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(context.getResources(), m, options);
                return new C17711o(str, m, options.outWidth, options.outHeight);
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to load icon", e);
            }
        }
        return null;
    }
}
