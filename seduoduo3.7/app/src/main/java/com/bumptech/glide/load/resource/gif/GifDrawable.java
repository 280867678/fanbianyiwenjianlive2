package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.gif.GifFrameLoader;
import com.bumptech.glide.util.Preconditions;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class GifDrawable extends Drawable implements GifFrameLoader.FrameCallback, Animatable, Animatable2Compat {

    /* renamed from: a */
    public final GifState f12066a;

    /* renamed from: b */
    public boolean f12067b;

    /* renamed from: c */
    public boolean f12068c;

    /* renamed from: d */
    public boolean f12069d;

    /* renamed from: e */
    public boolean f12070e;

    /* renamed from: f */
    public int f12071f;

    /* renamed from: g */
    public int f12072g;

    /* renamed from: h */
    public boolean f12073h;

    /* renamed from: i */
    public Paint f12074i;

    /* renamed from: j */
    public Rect f12075j;

    /* renamed from: k */
    public List<Animatable2Compat.AnimationCallback> f12076k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class GifState extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a */
        public final GifFrameLoader f12077a;

        public GifState(GifFrameLoader gifFrameLoader) {
            this.f12077a = gifFrameLoader;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new GifDrawable(this);
        }
    }

    public GifDrawable(Context context, GifDecoder gifDecoder, Transformation<Bitmap> transformation, int i, int i2, Bitmap bitmap) {
        this(new GifState(new GifFrameLoader(Glide.m33215a(context), gifDecoder, i, i2, transformation, bitmap)));
    }

    /* renamed from: a */
    public void m32421a(Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f12066a.f12077a.m32398a(transformation, bitmap);
    }

    /* renamed from: b */
    public final Drawable.Callback m32420b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* renamed from: c */
    public ByteBuffer m32419c() {
        return this.f12066a.f12077a.m32395b();
    }

    /* renamed from: d */
    public final Rect m32418d() {
        if (this.f12075j == null) {
            this.f12075j = new Rect();
        }
        return this.f12075j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!this.f12069d) {
            if (this.f12073h) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m32418d());
                this.f12073h = false;
            }
            canvas.drawBitmap(this.f12066a.f12077a.m32393c(), (Rect) null, m32418d(), m32414h());
        }
    }

    /* renamed from: e */
    public Bitmap m32417e() {
        return this.f12066a.f12077a.m32391e();
    }

    /* renamed from: f */
    public int m32416f() {
        return this.f12066a.f12077a.m32390f();
    }

    /* renamed from: g */
    public int m32415g() {
        return this.f12066a.f12077a.m32392d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12066a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12066a.f12077a.m32388h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12066a.f12077a.m32386j();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* renamed from: h */
    public final Paint m32414h() {
        if (this.f12074i == null) {
            this.f12074i = new Paint(2);
        }
        return this.f12074i;
    }

    /* renamed from: i */
    public int m32413i() {
        return this.f12066a.f12077a.m32387i();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f12067b;
    }

    /* renamed from: j */
    public final void m32412j() {
        List<Animatable2Compat.AnimationCallback> list = this.f12076k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f12076k.get(i).mo20379a(this);
            }
        }
    }

    /* renamed from: k */
    public void m32411k() {
        this.f12069d = true;
        this.f12066a.f12077a.m32400a();
    }

    /* renamed from: l */
    public final void m32410l() {
        this.f12071f = 0;
    }

    /* renamed from: m */
    public final void m32409m() {
        Preconditions.m32077a(!this.f12069d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f12066a.f12077a.m32390f() == 1) {
            invalidateSelf();
        } else if (!this.f12067b) {
            this.f12067b = true;
            this.f12066a.f12077a.m32396a(this);
            invalidateSelf();
        }
    }

    /* renamed from: n */
    public final void m32408n() {
        this.f12067b = false;
        this.f12066a.f12077a.m32394b(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f12073h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        m32414h().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m32414h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Preconditions.m32077a(!this.f12069d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f12070e = z;
        if (!z) {
            m32408n();
        } else if (this.f12068c) {
            m32409m();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f12068c = true;
        m32410l();
        if (this.f12070e) {
            m32409m();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f12068c = false;
        m32408n();
    }

    @Override // com.bumptech.glide.load.resource.gif.GifFrameLoader.FrameCallback
    /* renamed from: a */
    public void mo32379a() {
        if (m32420b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m32415g() == m32416f() - 1) {
            this.f12071f++;
        }
        int i = this.f12072g;
        if (i != -1 && this.f12071f >= i) {
            m32412j();
            stop();
        }
    }

    public GifDrawable(GifState gifState) {
        this.f12070e = true;
        this.f12072g = -1;
        Preconditions.m32081a(gifState);
        this.f12066a = gifState;
    }
}
