package d.b.a.q.r.e;

import a.b.a.h0;
import a.b.a.p;
import a.b.w.h.d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v4.content.c;
import android.support.v4.content.m.g;

/* compiled from: DrawableDecoderCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f7020a = true;

    private a() {
    }

    public static Drawable a(Context context, Context context2, @p int i2) {
        return a(context, context2, i2, null);
    }

    private static Drawable b(Context context, @p int i2, @h0 Resources.Theme theme) {
        return g.c(context.getResources(), i2, theme);
    }

    private static Drawable c(Context context, @p int i2, @h0 Resources.Theme theme) {
        if (theme != null) {
            context = new d(context, theme);
        }
        return a.b.w.c.a.a.c(context, i2);
    }

    public static Drawable a(Context context, @p int i2, @h0 Resources.Theme theme) {
        return a(context, context, i2, theme);
    }

    private static Drawable a(Context context, Context context2, @p int i2, @h0 Resources.Theme theme) {
        try {
            if (f7020a) {
                return c(context2, i2, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return c.c(context2, i2);
            }
            throw e2;
        } catch (NoClassDefFoundError unused2) {
            f7020a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return b(context2, i2, theme);
    }
}
