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
import androidx.core.graphics.drawable.AbstractC0476c;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
class C0242k {

    /* renamed from: a */
    private static final int[] f1197a = {16843067, 16843068};

    /* renamed from: b */
    private final ProgressBar f1198b;

    /* renamed from: c */
    private Bitmap f1199c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0242k(ProgressBar progressBar) {
        this.f1198b = progressBar;
    }

    /* renamed from: a */
    private Shape m1276a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: d */
    private Drawable m1277d(Drawable drawable, boolean z) {
        if (drawable instanceof AbstractC0476c) {
            AbstractC0476c abstractC0476c = (AbstractC0476c) drawable;
            Drawable mo2713b = abstractC0476c.mo2713b();
            if (mo2713b != null) {
                abstractC0476c.mo2712a(m1277d(mo2713b, z));
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                drawableArr[i] = m1277d(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.f1199c == null) {
                this.f1199c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(m1276a());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        return drawable;
    }

    /* renamed from: e */
    private Drawable m1278e(Drawable drawable) {
        if (drawable instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            AnimationDrawable animationDrawable2 = new AnimationDrawable();
            animationDrawable2.setOneShot(animationDrawable.isOneShot());
            for (int i = 0; i < numberOfFrames; i++) {
                Drawable m1277d = m1277d(animationDrawable.getFrame(i), true);
                m1277d.setLevel(10000);
                animationDrawable2.addFrame(m1277d, animationDrawable.getDuration(i));
            }
            animationDrawable2.setLevel(10000);
            return animationDrawable2;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Bitmap mo1778b() {
        return this.f1199c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo1779c(AttributeSet attributeSet, int i) {
        C0231g0 m1193v = C0231g0.m1193v(this.f1198b.getContext(), attributeSet, f1197a, i, 0);
        Drawable mo1707h = m1193v.mo1707h(0);
        if (mo1707h != null) {
            this.f1198b.setIndeterminateDrawable(m1278e(mo1707h));
        }
        Drawable mo1707h2 = m1193v.mo1707h(1);
        if (mo1707h2 != null) {
            this.f1198b.setProgressDrawable(m1277d(mo1707h2, false));
        }
        m1193v.mo1719w();
    }
}
