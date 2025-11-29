package com.bumptech.glide.load.p252d.p255c;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.view.ContextThemeWrapper;

/* renamed from: com.bumptech.glide.load.d.c.a */
/* loaded from: classes.dex */
public final class DrawableDecoderCompat {

    /* renamed from: a */
    private static volatile boolean f14276a = true;

    /* renamed from: a */
    public static Drawable m10580a(Context context, Context context2, int i) {
        return m10579a(context, context2, i, null);
    }

    /* renamed from: a */
    public static Drawable m10581a(Context context, int i, Resources.Theme theme) {
        return m10579a(context, context, i, theme);
    }

    /* renamed from: a */
    private static Drawable m10579a(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f14276a) {
                return m10578b(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.m24404a(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f14276a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m10577c(context2, i, theme);
    }

    /* renamed from: b */
    private static Drawable m10578b(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.m23187b(context, i);
    }

    /* renamed from: c */
    private static Drawable m10577c(Context context, int i, Resources.Theme theme) {
        return ResourcesCompat.m24420a(context.getResources(), i, theme);
    }
}
