package com.niming.weipa.p270b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.blankj.utilcode.util.ConvertUtils;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.p134d.ObjectKey;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.weipa.utils.AvatarUtils;
import java.io.File;
import jp.wasabeef.glide.transformations.CropCircleTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.niming.weipa.b.a */
/* loaded from: classes2.dex */
public class ImageLoaderUtils {

    /* renamed from: a */
    public static int f26879a = 2131165560;

    /* renamed from: b */
    private static int f26880b = 2131165605;

    /* renamed from: c */
    private static int f26881c = 2131165606;

    /* renamed from: d */
    private static int f26882d = 2131165605;

    /* renamed from: e */
    private static int f26883e = 2131165365;

    /* renamed from: a */
    public static void m9153a(Context context, String str, ImageView imageView, Transformation... iVarArr) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(iVarArr);
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterCrop())).m9498c((Transformation<Bitmap>) dVar).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).mo9446s().m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9166a(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).mo9525b(m9162a(imageView.getContext(), f26881c, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26881c, new CenterCrop())).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9158a(Context context, String str, ImageView imageView) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9425b(str).mo9525b(m9162a(imageView.getContext(), f26881c, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26881c, new CenterCrop())).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: b */
    public static void m9152b(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new FitCenter())).mo9558a(m9162a(imageView.getContext(), f26880b, new FitCenter())).m9498c((Transformation<Bitmap>) dVar).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: b */
    public static void m9151b(Context context, String str, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new FitCenter());
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m9498c((Transformation<Bitmap>) dVar).m25366a(imageView);
        }
    }

    /* renamed from: c */
    public static void m9148c(Context context, String str, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9553a(DiskCacheStrategy.f11954a).m9498c((Transformation<Bitmap>) dVar).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9154a(Context context, String str, ImageView imageView, boolean z) {
        if (!m9167a(context)) {
            new MultiTransformation(new CenterCrop());
            GlideRequest<Drawable> c = GlideApp.m9644c(context).mo9425b(str).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterCrop()));
            if (z) {
                c.mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
            } else {
                c.mo9553a(DiskCacheStrategy.f11955b).mo9478d(true).mo9555a((Key) new ObjectKey(String.valueOf(System.currentTimeMillis()))).m25366a(imageView);
            }
        }
    }

    /* renamed from: d */
    public static void m9145d(Context context, String str, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterInside());
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterInside())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterInside())).mo9553a(DiskCacheStrategy.f11954a).mo9478d(true).m9498c((Transformation<Bitmap>) dVar).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9161a(Context context, Bitmap bitmap, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideApp.m9644c(context).mo9433b(bitmap).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9558a(m9162a(imageView.getContext(), f26880b, new CenterCrop())).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m9498c((Transformation<Bitmap>) dVar).m25366a(imageView);
        }
    }

    /* renamed from: c */
    public static void m9149c(Context context, int i, ImageView imageView) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            if (i > 0 && i < 101) {
                i = AvatarUtils.f29111a.m6486a().m6489a().get(i).intValue();
            }
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9558a(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9448q().mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: e */
    public static void m9144e(Context context, String str, ImageView imageView) {
        GlideRequest<Drawable> cVar;
        if (!m9167a(context)) {
            Integer num = 0;
            if (!TextUtils.isEmpty(str) && !str.startsWith("http")) {
                try {
                    num = AvatarUtils.f29111a.m6486a().m6489a().get(Integer.valueOf(str).intValue() - 1);
                } catch (Exception unused) {
                    num = 0;
                }
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            if (num.intValue() == 0) {
                cVar = GlideApp.m9644c(context).mo9425b(str);
            } else {
                cVar = GlideApp.m9644c(context).mo9427b(num);
            }
            cVar.m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9558a(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9448q().mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9163a(Context context, int i, ImageView imageView, String str) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            f26883e = AvatarUtils.f29111a.m6486a().m6488a(str);
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9558a(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9448q().mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9155a(Context context, String str, ImageView imageView, String str2) {
        if (!m9167a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            f26883e = AvatarUtils.f29111a.m6486a().m6488a(str2);
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) dVar)).mo9525b(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9558a(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9448q().mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9160a(Context context, File file, ImageView imageView) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9428b(file).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new CircleCrop()))).mo9525b(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9558a(m9162a(imageView.getContext(), f26883e, new CropCircleTransformation())).mo9448q().mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: f */
    public static void m9143f(Context context, String str, ImageView imageView) {
        if (!m9167a(context)) {
            m9157a(context, str, imageView, ConvertUtils.m26054a(6.0f));
        }
    }

    /* renamed from: d */
    public static void m9146d(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m9167a(context)) {
            m9165a(context, i, imageView, ConvertUtils.m26054a(6.0f));
        }
    }

    /* renamed from: a */
    public static void m9159a(Context context, String str, int i, int i2, ImageView imageView, int i3) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context.getApplicationContext()).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i3, 0)))).mo9525b(m9162a(imageView.getContext(), i, new RoundedCornersTransformation(i3, 0))).mo9558a(m9162a(imageView.getContext(), i2, new RoundedCornersTransformation(i3, 0))).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9165a(Context context, int i, ImageView imageView, int i2) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i2, 0)))).mo9525b(m9162a(imageView.getContext(), f26880b, new RoundedCornersTransformation(i2, 0))).mo9558a(m9162a(imageView.getContext(), f26882d, new RoundedCornersTransformation(i2, 0))).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9157a(Context context, String str, ImageView imageView, int i) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0)))).mo9525b(m9162a(imageView.getContext(), f26880b, new RoundedCornersTransformation(i, 0))).mo9558a(m9162a(imageView.getContext(), f26882d, new RoundedCornersTransformation(i, 0))).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: b */
    public static void m9150b(Context context, String str, ImageView imageView, int i) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0, RoundedCornersTransformation.CornerType.TOP)))).mo9525b(m9162a(imageView.getContext(), f26880b, new RoundedCornersTransformation(i, 0))).mo9558a(m9162a(imageView.getContext(), f26882d, new RoundedCornersTransformation(i, 0))).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9156a(Context context, String str, ImageView imageView, Transformation iVar, int i) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(iVar, new RoundedCornersTransformation(i, 0)))).mo9525b(m9162a(imageView.getContext(), f26880b, new RoundedCornersTransformation(i, 0))).mo9558a(m9162a(imageView.getContext(), f26882d, new RoundedCornersTransformation(i, 0))).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    public static void m9164a(Context context, int i, ImageView imageView, Transformation iVar, int i2) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(iVar, new RoundedCornersTransformation(i2, 0)))).mo9525b(m9162a(imageView.getContext(), f26880b, new RoundedCornersTransformation(i2, 0))).mo9558a(m9162a(imageView.getContext(), f26882d, new RoundedCornersTransformation(i2, 0))).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: c */
    public static void m9147c(Context context, String str, ImageView imageView, int i) {
        if (!m9167a(context)) {
            GlideApp.m9644c(context).mo9425b(str).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0)))).mo9525b(m9162a(imageView.getContext(), f26879a, new RoundedCornersTransformation(i, 0))).mo9558a(m9162a(imageView.getContext(), f26879a, new RoundedCornersTransformation(i, 0))).mo9478d(true).mo9553a(DiskCacheStrategy.f11954a).m25366a(imageView);
        }
    }

    /* renamed from: a */
    private static RequestBuilder<Drawable> m9162a(Context context, @DrawableRes int i, Transformation<Bitmap> iVar) {
        if (m9167a(context)) {
            return null;
        }
        return GlideApp.m9644c(context).mo9427b(Integer.valueOf(i)).mo9553a(DiskCacheStrategy.f11957d).m9497c((BaseRequestOptions<?>) new RequestOptions().mo9456k().mo9552a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), iVar)));
    }

    /* renamed from: a */
    public static boolean m9167a(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }
}
