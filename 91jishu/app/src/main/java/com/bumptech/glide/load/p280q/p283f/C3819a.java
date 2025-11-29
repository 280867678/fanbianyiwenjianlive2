package com.bumptech.glide.load.p280q.p283f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.C0464b;
import androidx.core.content.p005d.C0477f;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p007a.p014o.C0897d;

/* renamed from: com.bumptech.glide.load.q.f.a */
/* loaded from: classes.dex */
public final class C3819a {

    /* renamed from: a */
    private static volatile boolean f14636a = true;

    /* renamed from: a */
    public static Drawable m13415a(Context context, int i, Resources.Theme theme) {
        return m13413c(context, context, i, theme);
    }

    /* renamed from: b */
    public static Drawable m13414b(Context context, Context context2, int i) {
        return m13413c(context, context2, i, null);
    }

    /* renamed from: c */
    private static Drawable m13413c(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f14636a) {
                return m13411e(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return C0464b.m24645d(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f14636a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m13412d(context2, i, theme);
    }

    /* renamed from: d */
    private static Drawable m13412d(Context context, int i, Resources.Theme theme) {
        return C0477f.m24593a(context.getResources(), i, theme);
    }

    /* renamed from: e */
    private static Drawable m13411e(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            context = new C0897d(context, theme);
        }
        return C0873a.m22740d(context, i);
    }
}
