package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* loaded from: classes.dex */
public final class DrawableDecoderCompat {

    /* renamed from: a */
    public static volatile boolean f12053a = true;

    /* renamed from: a */
    public static Drawable m32449a(Context context, Context context2, @DrawableRes int i) {
        return m32448a(context, context2, i, null);
    }

    /* renamed from: b */
    public static Drawable m32447b(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return ResourcesCompat.m40076a(context.getResources(), i, theme);
    }

    /* renamed from: c */
    public static Drawable m32446c(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.m42475c(context, i);
    }

    /* renamed from: a */
    public static Drawable m32450a(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return m32448a(context, context, i, theme);
    }

    /* renamed from: a */
    public static Drawable m32448a(Context context, Context context2, @DrawableRes int i, @Nullable Resources.Theme theme) {
        try {
            if (f12053a) {
                return m32446c(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.m40140c(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f12053a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m32447b(context2, i, theme);
    }
}
