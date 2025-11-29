package tencent.p584s2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import tencent.p179f0.ContextCompat;
import tencent.p333k.AppCompatResources;
import tencent.p426n.ContextThemeWrapper;

/* renamed from: tencent.s2.a */
/* loaded from: classes.dex */
public final class DrawableDecoderCompat {

    /* renamed from: a */
    public static volatile boolean f20105a = true;

    /* renamed from: a */
    public static Drawable m3589a(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f20105a) {
                return AppCompatResources.m7561a(theme != null ? new ContextThemeWrapper(context2, theme) : context2, i);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                Object obj = ContextCompat.f8603a;
                return context2.getDrawable(i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            f20105a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return context2.getResources().getDrawable(i, theme);
    }
}
