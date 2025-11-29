package com.one.cucumber.p280d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10700h;
import java.io.File;

/* renamed from: com.one.cucumber.d.b */
/* loaded from: classes4.dex */
public class C8930b {

    /* renamed from: a */
    public static final RequestOptions f29439a = m41351a(ImageView.ScaleType.CENTER_CROP, C8607R.color.dd_img_loading_bg);

    private C8930b() {
    }

    /* renamed from: a */
    public static RequestOptions m41351a(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i) {
        return m41350a(scaleType, i, i);
    }

    /* renamed from: a */
    public static RequestOptions m41350a(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i, @AbstractC0242p int i2) {
        Transformation<Bitmap> transformation;
        RequestOptions error = new RequestOptions().placeholder(i).error(i2);
        if (scaleType == null) {
            return error;
        }
        if (scaleType == ImageView.ScaleType.FIT_CENTER) {
            transformation = new FitCenter();
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            transformation = new CenterInside();
        } else {
            transformation = new CenterCrop();
        }
        return error.transform(transformation).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(transformation));
    }

    /* renamed from: b */
    public static RequestOptions m41338b(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i) {
        return m41337b(scaleType, i, i);
    }

    /* renamed from: b */
    public static RequestOptions m41337b(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i, @AbstractC0242p int i2) {
        MultiTransformation multiTransformation;
        RequestOptions error = new RequestOptions().placeholder(i).error(i2);
        if (scaleType == null) {
            return error;
        }
        if (scaleType == ImageView.ScaleType.FIT_CENTER) {
            multiTransformation = new MultiTransformation(new FitCenter(), new CircleCrop());
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            multiTransformation = new MultiTransformation(new CenterInside(), new CircleCrop());
        } else {
            multiTransformation = new MultiTransformation(new CenterCrop(), new CircleCrop());
        }
        return error.transform(multiTransformation).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(multiTransformation));
    }

    /* renamed from: a */
    public static RequestOptions m41352a(int i) {
        return m41349a(ImageView.ScaleType.CENTER_CROP, C8607R.color.dd_img_loading_bg, C8607R.color.dd_img_loading_bg, i);
    }

    /* renamed from: c */
    public static RequestOptions m41334c(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i, int i2) {
        return m41349a(scaleType, i, i, i2);
    }

    /* renamed from: a */
    public static RequestOptions m41349a(@AbstractC0209ag ImageView.ScaleType scaleType, @AbstractC0242p int i, @AbstractC0242p int i2, int i3) {
        Transformation<Bitmap> transformation;
        RequestOptions error = new RequestOptions().placeholder(i).error(i2);
        if (scaleType == null) {
            transformation = new RoundedCorners(i3);
        } else if (scaleType == ImageView.ScaleType.FIT_CENTER) {
            transformation = new MultiTransformation<>(new FitCenter(), new RoundedCorners(i3));
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            transformation = new MultiTransformation<>(new CenterInside(), new RoundedCorners(i3));
        } else {
            transformation = new MultiTransformation<>(new CenterCrop(), new RoundedCorners(i3));
        }
        return error.transform(transformation).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(transformation));
    }

    /* renamed from: a */
    public static void m41344a(ImageView imageView, @AbstractC0209ag Bitmap bitmap, @AbstractC0209ag RequestOptions requestOptions) {
        if (imageView != null) {
            RequestBuilder<Drawable> load = Glide.with(imageView).load(bitmap);
            if (requestOptions != null) {
                load = load.apply((BaseRequestOptions<?>) requestOptions);
            }
            load.into(imageView);
        }
    }

    /* renamed from: a */
    public static void m41343a(ImageView imageView, @AbstractC0209ag File file, @AbstractC0209ag RequestOptions requestOptions) {
        if (imageView != null) {
            RequestBuilder<Drawable> load = Glide.with(imageView).load(file);
            if (requestOptions != null) {
                load = load.apply((BaseRequestOptions<?>) requestOptions);
            }
            load.into(imageView);
        }
    }

    /* renamed from: a */
    public static void m41347a(ImageView imageView, @AbstractC0242p int i) {
        m41346a(imageView, i, (RequestOptions) null);
    }

    /* renamed from: a */
    public static void m41346a(ImageView imageView, @AbstractC0242p int i, @AbstractC0209ag RequestOptions requestOptions) {
        if (imageView != null) {
            RequestBuilder<Drawable> load = Glide.with(imageView).load(Integer.valueOf(i));
            if (requestOptions != null) {
                load = load.apply((BaseRequestOptions<?>) requestOptions);
            }
            load.into(imageView);
        }
    }

    /* renamed from: a */
    public static void m41348a(ImageView imageView) {
        if (imageView != null) {
            Glide.with(imageView).clear(imageView);
            imageView.setImageBitmap(null);
        }
    }

    /* renamed from: a */
    public static void m41342a(ImageView imageView, String str) {
        m41341a(imageView, str, C8607R.C8609drawable.mine_default_head);
    }

    /* renamed from: a */
    public static void m41341a(ImageView imageView, String str, @AbstractC0242p int i) {
        if (imageView != null) {
            Glide.with(imageView).asBitmap().load(C8915i.m41417a(1002) + str).placeholder(i).circleCrop().into(imageView);
        }
    }

    /* renamed from: b */
    public static void m41336b(ImageView imageView, String str) {
        m41340a(imageView, str, f29439a);
    }

    /* renamed from: a */
    public static void m41340a(ImageView imageView, String str, @AbstractC0209ag RequestOptions requestOptions) {
        m41345a(imageView, 1002, str, requestOptions);
    }

    /* renamed from: c */
    public static void m41333c(ImageView imageView, String str) {
        m41335b(imageView, str, f29439a);
    }

    /* renamed from: b */
    public static void m41335b(ImageView imageView, String str, @AbstractC0209ag RequestOptions requestOptions) {
        m41345a(imageView, C10700h.m36195a().m36186b(C10700h.m36195a().m36189a(str)), str, requestOptions);
    }

    /* renamed from: a */
    public static void m41345a(ImageView imageView, int i, String str, @AbstractC0209ag RequestOptions requestOptions) {
        m41332c(imageView, C8915i.m41417a(i) + str, requestOptions);
    }

    /* renamed from: c */
    public static void m41332c(ImageView imageView, String str, @AbstractC0209ag RequestOptions requestOptions) {
        m41339a(imageView, str, requestOptions, new C8931c(str));
    }

    /* renamed from: a */
    public static void m41339a(ImageView imageView, String str, @AbstractC0209ag RequestOptions requestOptions, @AbstractC0209ag RequestListener requestListener) {
        if (imageView != null) {
            RequestBuilder<Drawable> load = Glide.with(imageView).load(str);
            String lowerCase = str != null ? str.toLowerCase() : "";
            if (lowerCase.endsWith(".webp") || lowerCase.endsWith(".gif")) {
                load = (RequestBuilder) load.skipMemoryCache(true);
            }
            if (requestListener != null) {
                load = load.addListener(requestListener);
            }
            if (requestOptions != null) {
                load = load.apply((BaseRequestOptions<?>) requestOptions);
            }
            load.into(imageView);
        }
    }
}
