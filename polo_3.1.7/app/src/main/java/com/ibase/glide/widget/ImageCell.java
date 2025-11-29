package com.ibase.glide.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.AppCompatImageView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.DrawableImageViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.ibase.glide.R$color;
import com.ibase.glide.R$drawable;
import e.n.a.e;

/* loaded from: classes.dex */
public class ImageCell extends AppCompatImageView {
    public static Drawable p;
    public static Drawable q;

    /* renamed from: b  reason: collision with root package name */
    public ImageData f2774b;

    /* renamed from: c  reason: collision with root package name */
    public int f2775c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2776d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2777e;

    /* renamed from: f  reason: collision with root package name */
    public int f2778f;

    /* renamed from: g  reason: collision with root package name */
    public int f2779g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2780h;

    /* renamed from: i  reason: collision with root package name */
    public Drawable f2781i;
    public int j;
    public int k;
    public Rect l;
    public int m;
    public Paint n;
    public Paint.FontMetricsInt o;

    /* loaded from: classes.dex */
    public class a extends b {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f2782c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ImageView imageView, String str) {
            super(imageView);
            this.f2782c = str;
        }

        @Override // com.ibase.glide.widget.ImageCell.b
        /* renamed from: a */
        public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
            if (drawable instanceof GifDrawable) {
                ImageCell.this.f2776d = true;
                if (!ImageCell.this.f2777e) {
                    drawable = new BitmapDrawable(((GifDrawable) drawable).getFirstFrame());
                }
            } else {
                ImageCell.this.f2776d = false;
            }
            ImageCell.this.b();
            super.a(drawable, transition);
        }

        @Override // com.ibase.glide.widget.ImageCell.b, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            ImageCell.this.f2776d = e.n.a.j.b.b(this.f2782c);
            ImageCell.this.b();
            super.onLoadFailed(drawable);
        }
    }

    public ImageCell(Context context) {
        this(context, null);
    }

    public ImageCell d(@ColorRes int i2) {
        this.n.setColor(getResources().getColor(i2));
        return this;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f2781i;
        if (drawable != null) {
            this.f2780h = true;
            drawable.setBounds(this.l);
            this.f2781i.draw(canvas);
        }
        if (!TextUtils.isEmpty(this.f2774b.text)) {
            canvas.drawColor(getResources().getColor(R$color.nine_image_text_background_color));
            Paint.FontMetricsInt fontMetricsInt = this.o;
            int i2 = fontMetricsInt.bottom;
            float height = ((getHeight() / 2.0f) + ((i2 - fontMetricsInt.top) / 2.0f)) - i2;
            canvas.drawText(this.f2774b.text, getWidth() / 2.0f, height, this.n);
        }
    }

    public ImageCell e(int i2) {
        this.n.setTextSize(e.n.a.j.b.a(getContext(), i2));
        this.o = this.n.getFontMetricsInt();
        return this;
    }

    public Drawable getGifDrawable() {
        if (p == null) {
            p = e.n.a.j.b.b(getContext().getApplicationContext(), 24, 14, 2, "GIF", 11, R$color.nine_image_text_background_color);
        }
        return p;
    }

    public Drawable getLongDrawable() {
        if (q == null) {
            q = e.n.a.j.b.b(getContext().getApplicationContext(), 25, 14, 2, "长图", 10, R$color.nine_image_text_background_color);
        }
        return q;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f2781i != null) {
            Rect rect = this.l;
            int i6 = i4 - i2;
            int i7 = this.m;
            int i8 = i5 - i3;
            rect.set((i6 - i7) - this.j, (i8 - this.k) - i7, i6 - i7, i8 - i7);
        }
    }

    public void setData(ImageData imageData) {
        this.f2774b = imageData;
        if (imageData != null) {
            a(imageData.url);
        }
    }

    public ImageCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageCell b(@DrawableRes int i2) {
        this.f2778f = i2;
        return this;
    }

    public ImageCell c(int i2) {
        this.f2775c = i2;
        return this;
    }

    public ImageCell(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.n = new Paint(1);
        a();
    }

    public final void a() {
        this.l = new Rect();
        this.m = e.n.a.j.b.a(getContext(), 3.0f);
        this.n.setTextAlign(Paint.Align.CENTER);
    }

    public final void b() {
        if (this.f2776d && !this.f2777e) {
            this.f2781i = getGifDrawable();
        } else if (c()) {
            this.f2781i = getLongDrawable();
        } else {
            this.f2781i = null;
        }
        if (this.f2781i != null) {
            this.j = e.n.a.j.b.a(getContext(), this.f2781i.getIntrinsicWidth());
            this.k = e.n.a.j.b.a(getContext(), this.f2781i.getIntrinsicHeight());
            if (!this.f2780h) {
                postInvalidate();
            }
        }
    }

    public boolean c() {
        ImageData imageData = this.f2774b;
        int i2 = imageData != null ? imageData.realWidth : 0;
        ImageData imageData2 = this.f2774b;
        int i3 = imageData2 != null ? imageData2.realHeight : 0;
        return i2 != 0 && i3 != 0 && i2 < i3 && i3 / i2 >= 4;
    }

    public ImageCell a(boolean z) {
        this.f2777e = z;
        return this;
    }

    /* loaded from: classes.dex */
    public class b extends DrawableImageViewTarget {
        public b(ImageView imageView) {
            super(imageView);
        }

        public final void a() {
            if (ImageCell.this.f2775c == 0) {
                getView().setBackgroundResource(R$drawable.drawable_image_bg_0dp);
            } else if (ImageCell.this.f2775c == 5) {
                getView().setBackgroundResource(R$drawable.drawable_image_bg_5dp);
            } else {
                GradientDrawable gradientDrawable = (GradientDrawable) ImageCell.this.getResources().getDrawable(R$drawable.drawable_image_bg_0dp);
                gradientDrawable.setCornerRadius(ImageCell.this.f2775c);
                getView().setBackgroundDrawable(gradientDrawable);
            }
        }

        @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            a();
            getView().setScaleType(ImageView.ScaleType.FIT_CENTER);
            super.onLoadFailed(drawable);
        }

        @Override // com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(Drawable drawable) {
            a();
            getView().setScaleType(ImageView.ScaleType.FIT_CENTER);
            super.onLoadStarted(drawable);
        }

        public void a(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
            getView().setBackgroundResource(0);
            getView().setScaleType(ImageView.ScaleType.CENTER_CROP);
            super.onResourceReady(drawable, transition);
        }
    }

    public ImageCell a(@DrawableRes int i2) {
        this.f2779g = i2;
        return this;
    }

    public void a(String str) {
        e.n.a.b.a(getContext()).load(str).placeholder(this.f2778f).error(this.f2779g).fitCenter().transition((TransitionOptions<?, ? super Drawable>) new DrawableTransitionOptions().dontTransition()).thumbnail(0.1f).diskCacheStrategy(DiskCacheStrategy.DATA).into((e<Drawable>) new a(this, str));
    }

    public ImageCell b(String str) {
        ImageData imageData = this.f2774b;
        if (imageData != null) {
            imageData.text = str;
            postInvalidate();
        }
        return this;
    }
}
