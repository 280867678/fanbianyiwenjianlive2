package com.bumptech.glide.load.p285q.p288f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.C0464b;
import androidx.core.content.p005d.C0477f;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p007a.p014o.C0905d;

/* renamed from: com.bumptech.glide.load.q.f.a */
/* loaded from: classes.dex */
public final class C3892a {

    /* renamed from: a */
    private static volatile boolean f14809a = true;

    /* renamed from: a */
    public static Drawable m14326a(Context context, int i, Resources.Theme theme) {
        return m14324c(context, context, i, theme);
    }

    /* renamed from: b */
    public static Drawable m14325b(Context context, Context context2, int i) {
        return m14324c(context, context2, i, null);
    }

    /* renamed from: c */
    private static Drawable m14324c(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f14809a) {
                return m14322e(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return C0464b.m25680d(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f14809a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m14323d(context2, i, theme);
    }

    /* renamed from: d */
    private static Drawable m14323d(Context context, int i, Resources.Theme theme) {
        return C0477f.m25628a(context.getResources(), i, theme);
    }

    /* renamed from: e */
    private static Drawable m14322e(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            context = new C0905d(context, theme);
        }
        return C0881a.m23785d(context, i);
    }
}
