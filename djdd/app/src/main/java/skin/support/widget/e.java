package skin.support.widget;

import android.content.res.TypedArray;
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
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import j.a.b;
import j.a.e.a.d;

/* compiled from: SkinCompatProgressBarHelper.java */
/* loaded from: classes.dex */
public class e extends c {

    /* renamed from: b  reason: collision with root package name */
    private final ProgressBar f13302b;

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f13303c;

    /* renamed from: d  reason: collision with root package name */
    private int f13304d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f13305e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f13306f = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(ProgressBar progressBar) {
        this.f13302b = progressBar;
    }

    private Shape b() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = this.f13302b.getContext().obtainStyledAttributes(attributeSet, b.l.SkinCompatProgressBar, i2, 0);
        this.f13304d = obtainStyledAttributes.getResourceId(b.l.SkinCompatProgressBar_android_indeterminateDrawable, 0);
        this.f13305e = obtainStyledAttributes.getResourceId(b.l.SkinCompatProgressBar_android_progressDrawable, 0);
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT > 21) {
            TypedArray obtainStyledAttributes2 = this.f13302b.getContext().obtainStyledAttributes(attributeSet, new int[]{16843881}, i2, 0);
            this.f13306f = obtainStyledAttributes2.getResourceId(0, 0);
            obtainStyledAttributes2.recycle();
        }
        a();
    }

    private int b(int i2) {
        if (i2 == b.f.abc_ratingbar_material) {
            return 0;
        }
        return c.a(i2);
    }

    private Drawable a(Drawable drawable, boolean z) {
        if (j.a.i.b.d(drawable)) {
            Drawable b2 = j.a.i.b.b(drawable);
            if (b2 == null) {
                return drawable;
            }
            j.a.i.b.b(drawable, a(b2, z));
            return drawable;
        } else if (j.a.i.b.c(drawable)) {
            Drawable a2 = j.a.i.b.a(drawable);
            if (a2 == null) {
                return drawable;
            }
            j.a.i.b.a(drawable, a(a2, z));
            return drawable;
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                int id = layerDrawable.getId(i2);
                drawableArr[i2] = a(layerDrawable.getDrawable(i2), id == 16908301 || id == 16908303);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                layerDrawable2.setId(i3, layerDrawable.getId(i3));
            }
            return layerDrawable2;
        } else if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        } else {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (this.f13303c == null) {
                this.f13303c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(b());
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
    }

    private Drawable a(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i2 = 0; i2 < numberOfFrames; i2++) {
            Drawable a2 = a(animationDrawable.getFrame(i2), true);
            a2.setLevel(10000);
            animationDrawable2.addFrame(a2, animationDrawable.getDuration(i2));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }

    @Override // skin.support.widget.c
    public void a() {
        this.f13304d = c.a(this.f13304d);
        if (this.f13304d != 0) {
            Drawable d2 = d.d(this.f13302b.getContext(), this.f13304d);
            d2.setBounds(this.f13302b.getIndeterminateDrawable().getBounds());
            this.f13302b.setIndeterminateDrawable(a(d2));
        }
        this.f13305e = b(this.f13305e);
        if (this.f13305e != 0) {
            this.f13302b.setProgressDrawable(a(d.d(this.f13302b.getContext(), this.f13305e), false));
        }
        if (Build.VERSION.SDK_INT > 21) {
            this.f13306f = c.a(this.f13306f);
            if (this.f13306f != 0) {
                ProgressBar progressBar = this.f13302b;
                progressBar.setIndeterminateTintList(d.b(progressBar.getContext(), this.f13306f));
            }
        }
    }
}
