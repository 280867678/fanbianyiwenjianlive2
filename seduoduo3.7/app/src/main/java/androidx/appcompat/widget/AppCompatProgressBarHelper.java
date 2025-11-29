package androidx.appcompat.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.graphics.drawable.WrappedDrawable;
import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes.dex */
public class AppCompatProgressBarHelper {

    /* renamed from: a */
    public static final int[] f987a = {16843067, 16843068};

    /* renamed from: b */
    public final ProgressBar f988b;

    /* renamed from: c */
    public Bitmap f989c;

    public AppCompatProgressBarHelper(ProgressBar progressBar) {
        this.f988b = progressBar;
    }

    /* renamed from: a */
    public void mo42020a(AttributeSet attributeSet, int i) {
        TintTypedArray a = TintTypedArray.m41679a(this.f988b.getContext(), attributeSet, f987a, i, 0);
        Drawable c = a.m41674c(0);
        if (c != null) {
            this.f988b.setIndeterminateDrawable(m42030a(c));
        }
        Drawable c2 = a.m41674c(1);
        if (c2 != null) {
            this.f988b.setProgressDrawable(m42029a(c2, false));
        }
        a.m41678b();
    }

    /* renamed from: b */
    public Bitmap m42028b() {
        return this.f989c;
    }

    /* renamed from: a */
    public final Drawable m42029a(Drawable drawable, boolean z) {
        if (drawable instanceof WrappedDrawable) {
            WrappedDrawable wrappedDrawable = (WrappedDrawable) drawable;
            Drawable a = wrappedDrawable.mo39924a();
            if (a == null) {
                return drawable;
            }
            wrappedDrawable.mo39922a(m42029a(a, z));
            return drawable;
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                drawableArr[i] = m42029a(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
            }
            return layerDrawable2;
        } else if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        } else {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.f989c == null) {
                this.f989c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(m42031a());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
    }

    /* renamed from: a */
    public final Drawable m42030a(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable a = m42029a(animationDrawable.getFrame(i), true);
            a.setLevel(XCallback.PRIORITY_HIGHEST);
            animationDrawable2.addFrame(a, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(XCallback.PRIORITY_HIGHEST);
        return animationDrawable2;
    }

    /* renamed from: a */
    public final Shape m42031a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }
}
