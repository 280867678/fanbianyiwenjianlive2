package com.bumptech.glide.load.resource.p144b;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* renamed from: com.bumptech.glide.load.resource.b.a */
/* loaded from: classes.dex */
public final class DrawableDecoderCompat {

    /* renamed from: a */
    private static volatile boolean f12092a = true;

    private DrawableDecoderCompat() {
    }

    /* renamed from: a */
    public static Drawable m24777a(Context context, Context context2, @DrawableRes int i) {
        return m24776a(context, context2, i, null);
    }

    /* renamed from: a */
    public static Drawable m24778a(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return m24776a(context, context, i, theme);
    }

    /* renamed from: a */
    private static Drawable m24776a(Context context, Context context2, @DrawableRes int i, @Nullable Resources.Theme theme) {
        try {
            if (f12092a) {
                return m24775b(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.m35941a(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f12092a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m24774c(context2, i, theme);
    }

    /* renamed from: b */
    private static Drawable m24775b(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.m38901b(context, i);
    }

    /* renamed from: c */
    private static Drawable m24774c(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return ResourcesCompat.m35808a(context.getResources(), i, theme);
    }
}
