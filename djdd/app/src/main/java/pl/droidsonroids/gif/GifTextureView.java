package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.q;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import pl.droidsonroids.gif.l;
import pl.droidsonroids.gif.q;

@l0(14)
/* loaded from: classes.dex */
public class GifTextureView extends TextureView {

    /* renamed from: g  reason: collision with root package name */
    private static final ImageView.ScaleType[] f13152g = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: c  reason: collision with root package name */
    private l f13155c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f13156d;

    /* renamed from: e  reason: collision with root package name */
    private c f13157e;

    /* renamed from: a  reason: collision with root package name */
    private ImageView.ScaleType f13153a = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: b  reason: collision with root package name */
    private final Matrix f13154b = new Matrix();

    /* renamed from: f  reason: collision with root package name */
    private float f13158f = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13159a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f13159a[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13159a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13159a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13159a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13159a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13159a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13159a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13159a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    @pl.droidsonroids.gif.u.a
    /* loaded from: classes.dex */
    public interface b {
        void a(Canvas canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends Thread implements TextureView.SurfaceTextureListener {

        /* renamed from: a  reason: collision with root package name */
        final pl.droidsonroids.gif.c f13160a = new pl.droidsonroids.gif.c();

        /* renamed from: b  reason: collision with root package name */
        private GifInfoHandle f13161b = new GifInfoHandle();

        /* renamed from: c  reason: collision with root package name */
        private IOException f13162c;

        /* renamed from: d  reason: collision with root package name */
        long[] f13163d;

        /* renamed from: e  reason: collision with root package name */
        private final WeakReference<GifTextureView> f13164e;

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ GifTextureView f13165a;

            a(GifTextureView gifTextureView) {
                this.f13165a = gifTextureView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13165a.a(c.this.f13161b);
            }
        }

        c(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.f13164e = new WeakReference<>(gifTextureView);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            GifTextureView gifTextureView = this.f13164e.get();
            if (gifTextureView != null) {
                gifTextureView.a(this.f13161b);
            }
            this.f13160a.c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f13160a.b();
            this.f13161b.s();
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = this.f13164e.get();
                if (gifTextureView != null) {
                    this.f13161b = gifTextureView.f13155c.a();
                    this.f13161b.a((char) 1, gifTextureView.isOpaque());
                    GifTextureView gifTextureView2 = this.f13164e.get();
                    if (gifTextureView2 == null) {
                        this.f13161b.t();
                        return;
                    }
                    gifTextureView2.a(this);
                    boolean isAvailable = gifTextureView2.isAvailable();
                    this.f13160a.a(isAvailable);
                    if (isAvailable) {
                        gifTextureView2.post(new a(gifTextureView2));
                    }
                    this.f13161b.a(gifTextureView2.f13158f);
                    while (!isInterrupted()) {
                        try {
                            this.f13160a.a();
                            SurfaceTexture surfaceTexture = gifTextureView2.getSurfaceTexture();
                            if (surfaceTexture != null) {
                                Surface surface = new Surface(surfaceTexture);
                                try {
                                    this.f13161b.a(surface, this.f13163d);
                                } finally {
                                    surface.release();
                                    surfaceTexture.release();
                                }
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    this.f13161b.t();
                    this.f13161b = new GifInfoHandle();
                }
            } catch (IOException e2) {
                this.f13162c = e2;
            }
        }

        void a(@g0 GifTextureView gifTextureView, @h0 b bVar) {
            this.f13160a.b();
            gifTextureView.a(bVar != null ? new p(bVar) : null);
            this.f13161b.s();
            interrupt();
        }
    }

    public GifTextureView(Context context) {
        super(context);
        a(null, 0, 0);
    }

    @h0
    public IOException getIOException() {
        return this.f13157e.f13162c != null ? this.f13157e.f13162c : GifIOException.a(this.f13157e.f13161b.j());
    }

    public ImageView.ScaleType getScaleType() {
        return this.f13153a;
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.f13154b);
        return matrix;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f13157e.a(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.f13157e.f13163d = gifViewSavedState.f13167a[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = this.f13157e;
        cVar.f13163d = cVar.f13161b.l();
        return new GifViewSavedState(super.onSaveInstanceState(), this.f13156d ? this.f13157e.f13163d : null);
    }

    public void setFreezesAnimation(boolean z) {
        this.f13156d = z;
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    public synchronized void setInputSource(@h0 l lVar) {
        setInputSource(lVar, null);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z) {
        if (z != isOpaque()) {
            super.setOpaque(z);
            setInputSource(this.f13155c);
        }
    }

    public void setScaleType(@g0 ImageView.ScaleType scaleType) {
        this.f13153a = scaleType;
        a(this.f13157e.f13161b);
    }

    public void setSpeed(@q(from = 0.0d, fromInclusive = false) float f2) {
        this.f13158f = f2;
        this.f13157e.f13161b.a(f2);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.f13154b.set(matrix);
        a(this.f13157e.f13161b);
    }

    @pl.droidsonroids.gif.u.a
    public synchronized void setInputSource(@h0 l lVar, @h0 b bVar) {
        this.f13157e.a(this, bVar);
        this.f13155c = lVar;
        this.f13157e = new c(this);
        if (lVar != null) {
            this.f13157e.start();
        }
    }

    private void a(AttributeSet attributeSet, int i2, int i3) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f13152g;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.f13153a = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.b.GifTextureView, i2, i3);
            this.f13155c = a(obtainStyledAttributes);
            super.setOpaque(obtainStyledAttributes.getBoolean(q.b.GifTextureView_isOpaque, false));
            obtainStyledAttributes.recycle();
            this.f13156d = k.a(this, attributeSet, i2, i3);
        } else {
            super.setOpaque(false);
        }
        if (!isInEditMode()) {
            this.f13157e = new c(this);
            if (this.f13155c != null) {
                this.f13157e.start();
            }
        }
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet, i2, 0);
    }

    @l0(21)
    public GifTextureView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(attributeSet, i2, i3);
    }

    private static l a(TypedArray typedArray) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(q.b.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (k.f13199b.contains(resourceTypeName)) {
                return new l.i(typedArray.getResources(), typedValue.resourceId);
            }
            if (!"string".equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new l.c(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float n = gifInfoHandle.n() / width;
        float g2 = gifInfoHandle.g() / height;
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, gifInfoHandle.n(), gifInfoHandle.g());
        RectF rectF2 = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, width, height);
        float f2 = 1.0f;
        switch (a.f13159a[this.f13153a.ordinal()]) {
            case 1:
                matrix.setScale(n, g2, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float min = 1.0f / Math.min(n, g2);
                matrix.setScale(n * min, min * g2, width / 2.0f, height / 2.0f);
                break;
            case 3:
                if (gifInfoHandle.n() > width || gifInfoHandle.g() > height) {
                    f2 = Math.min(1.0f / n, 1.0f / g2);
                }
                matrix.setScale(n * f2, f2 * g2, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(n, g2);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(n, g2);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(n, g2);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.f13154b);
                matrix.preScale(n, g2);
                break;
        }
        super.setTransform(matrix);
    }
}
