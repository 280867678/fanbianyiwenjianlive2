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
import androidx.core.graphics.drawable.AbstractC0487c;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
class C0253k {

    /* renamed from: a */
    private static final int[] f1197a = {16843067, 16843068};

    /* renamed from: b */
    private final ProgressBar f1198b;

    /* renamed from: c */
    private Bitmap f1199c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0253k(ProgressBar progressBar) {
        this.f1198b = progressBar;
    }

    /* renamed from: a */
    private Shape m26698a() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* renamed from: d */
    private Drawable m26696d(Drawable drawable, boolean z) {
        if (drawable instanceof AbstractC0487c) {
            AbstractC0487c abstractC0487c = (AbstractC0487c) drawable;
            Drawable mo25570b = abstractC0487c.mo25570b();
            if (mo25570b != null) {
                abstractC0487c.mo25571a(m26696d(mo25570b, z));
            }
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                drawableArr[i] = m26696d(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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
            ShapeDrawable shapeDrawable = new ShapeDrawable(m26698a());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        return drawable;
    }

    /* renamed from: e */
    private Drawable m26695e(Drawable drawable) {
        if (drawable instanceof AnimationDrawable) {
            AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            AnimationDrawable animationDrawable2 = new AnimationDrawable();
            animationDrawable2.setOneShot(animationDrawable.isOneShot());
            for (int i = 0; i < numberOfFrames; i++) {
                Drawable m26696d = m26696d(animationDrawable.getFrame(i), true);
                m26696d.setLevel(10000);
                animationDrawable2.addFrame(m26696d, animationDrawable.getDuration(i));
            }
            animationDrawable2.setLevel(10000);
            return animationDrawable2;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Bitmap m26697b() {
        return this.f1199c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo26689c(AttributeSet attributeSet, int i) {
        C0242g0 m26735v = C0242g0.m26735v(this.f1198b.getContext(), attributeSet, f1197a, i, 0);
        Drawable m26749h = m26735v.m26749h(0);
        if (m26749h != null) {
            this.f1198b.setIndeterminateDrawable(m26695e(m26749h));
        }
        Drawable m26749h2 = m26735v.m26749h(1);
        if (m26749h2 != null) {
            this.f1198b.setProgressDrawable(m26696d(m26749h2, false));
        }
        m26735v.m26734w();
    }
}
