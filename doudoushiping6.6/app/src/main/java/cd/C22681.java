package cd;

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
import android.support.p019v4.graphics.drawable.WrappedDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* renamed from: cd.̗̖̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22681 {

    /* renamed from: ̗̖̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int[] f68634 = {16843067, 16843068};

    /* renamed from: ̗̖̗̗̗̖̖  reason: not valid java name and contains not printable characters */
    private final ProgressBar f68635;

    /* renamed from: ̗̗̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    private Bitmap f68636;

    public C22681(ProgressBar progressBar) {
        this.f68635 = progressBar;
    }

    /* renamed from: ̗ */
    public void mo69218(AttributeSet attributeSet, int i) {
        C22558 r4 = C22558.m69313(this.f68635.getContext(), attributeSet, f68634, i, 0);
        Drawable drawable = r4.m72930(0);
        if (drawable != null) {
            this.f68635.setIndeterminateDrawable(m69217(drawable));
        }
        Drawable drawable2 = r4.m72930(1);
        if (drawable2 != null) {
            this.f68635.setProgressDrawable(m69219(drawable2, false));
        }
        r4.recycle();
    }

    /* renamed from: ̗ */
    private Drawable m69219(Drawable drawable, boolean z) {
        if (drawable instanceof WrappedDrawable) {
            WrappedDrawable wrappedDrawable = (WrappedDrawable) drawable;
            Drawable wrappedDrawable2 = wrappedDrawable.getWrappedDrawable();
            if (wrappedDrawable2 != null) {
                wrappedDrawable.setWrappedDrawable(m69219(wrappedDrawable2, z));
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                drawableArr[i] = m69219(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.f68636 == null) {
                this.f68636 = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(m73022());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        return drawable;
    }

    /* renamed from: ̙̖ */
    private Drawable m69217(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawable2 = m69219(animationDrawable.getFrame(i), true);
            drawable2.setLevel(10000);
            animationDrawable2.addFrame(drawable2, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    /* renamed from: ̗̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private Shape m73022() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: ̗̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    public Bitmap m73023() {
        return this.f68636;
    }
}
