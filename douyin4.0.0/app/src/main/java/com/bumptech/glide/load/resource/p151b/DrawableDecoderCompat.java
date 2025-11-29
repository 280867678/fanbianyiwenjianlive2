package com.bumptech.glide.load.resource.p151b;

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
    private static volatile boolean f13836a = true;

    private DrawableDecoderCompat() {
    }

    /* renamed from: a */
    public static Drawable m27910a(Context context, Context context2, @DrawableRes int i) {
        return m27909a(context, context2, i, null);
    }

    /* renamed from: a */
    public static Drawable m27911a(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return m27909a(context, context, i, theme);
    }

    /* renamed from: a */
    private static Drawable m27909a(Context context, Context context2, @DrawableRes int i, @Nullable Resources.Theme theme) {
        try {
            if (f13836a) {
                return m27908b(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.m39737a(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f13836a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m27907c(context2, i, theme);
    }

    /* renamed from: b */
    private static Drawable m27908b(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.m43834b(context, i);
    }

    /* renamed from: c */
    private static Drawable m27907c(Context context, @DrawableRes int i, @Nullable Resources.Theme theme) {
        return ResourcesCompat.m39601a(context.getResources(), i, theme);
    }
}
