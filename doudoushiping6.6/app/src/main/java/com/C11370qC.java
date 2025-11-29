package com;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;

/* compiled from: ۖۖۖۖۖۢۖۖۖۢۢۖۖۖۖۖۖۖۢۢۖۖۢۢۢۢۢۖۢۖ */
/* renamed from: com.qC */
/* loaded from: classes6.dex */
public final class C11370qC {

    /* renamed from: a */
    public static volatile boolean f38926a = true;

    /* renamed from: a */
    public static Drawable m33719a(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.getDrawable(context, i);
    }

    /* renamed from: a */
    public static Drawable m33718a(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f38926a) {
                return m33719a(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return C8570oD.m42120b(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f38926a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }
}
