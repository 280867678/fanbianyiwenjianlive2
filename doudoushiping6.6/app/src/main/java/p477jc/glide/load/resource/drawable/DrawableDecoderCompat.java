package p477jc.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p022v7.content.res.AppCompatResources;
import android.support.p022v7.view.ContextThemeWrapper;

/* renamed from: jc.glide.load.resource.drawable.DrawableDecoderCompat */
/* loaded from: classes.dex */
public final class DrawableDecoderCompat {
    private static volatile boolean shouldCallAppCompatResources = true;

    private DrawableDecoderCompat() {
    }

    public static Drawable getDrawable(Context context, Context context2, @AbstractC0242p int i) {
        return getDrawable(context, context2, i, null);
    }

    public static Drawable getDrawable(Context context, @AbstractC0242p int i, @AbstractC0209ag Resources.Theme theme) {
        return getDrawable(context, context, i, theme);
    }

    private static Drawable getDrawable(Context context, Context context2, @AbstractC0242p int i, @AbstractC0209ag Resources.Theme theme) {
        try {
            if (shouldCallAppCompatResources) {
                return loadDrawableV7(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.getDrawable(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            shouldCallAppCompatResources = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return loadDrawableV4(context2, i, theme);
    }

    private static Drawable loadDrawableV7(Context context, @AbstractC0242p int i, @AbstractC0209ag Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.getDrawable(context, i);
    }

    private static Drawable loadDrawableV4(Context context, @AbstractC0242p int i, @AbstractC0209ag Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i, theme);
    }
}
