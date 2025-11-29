package com.bumptech.glide.load.p281q.p284f;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.C0453b;
import androidx.core.content.p005d.C0466f;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p007a.p014o.C0879d;

/* renamed from: com.bumptech.glide.load.q.f.a */
/* loaded from: classes.dex */
public final class C3801a {

    /* renamed from: a */
    private static volatile boolean f14630a = true;

    /* renamed from: a */
    public static Drawable m16841a(Context context, int i, Resources.Theme theme) {
        return m16843c(context, context, i, theme);
    }

    /* renamed from: b */
    public static Drawable m16842b(Context context, Context context2, int i) {
        return m16843c(context, context2, i, null);
    }

    /* renamed from: c */
    private static Drawable m16843c(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f14630a) {
                return m16845e(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return C0453b.m2468d(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f14630a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m16844d(context2, i, theme);
    }

    /* renamed from: d */
    private static Drawable m16844d(Context context, int i, Resources.Theme theme) {
        return C0466f.m2520a(context.getResources(), i, theme);
    }

    /* renamed from: e */
    private static Drawable m16845e(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            context = new C0879d(context, theme);
        }
        return C0855a.m4860d(context, i);
    }
}
