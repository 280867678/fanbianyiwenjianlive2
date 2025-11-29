package com.wasai.apk.p429d;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.p416ut.device.AidConstants;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p428c.GlideRoundTransform;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* renamed from: com.wasai.apk.d.j */
/* loaded from: classes2.dex */
public class ImageLoadHelper {
    /* renamed from: a */
    private static boolean m4399a(Context context) {
        return !(context instanceof Activity) || !((Activity) context).isDestroyed() || Looper.myLooper() != Looper.getMainLooper();
    }

    /* renamed from: a */
    public static void m4396a(Context context, String str, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11167a(imageView);
        }
    }

    /* renamed from: a */
    public static void m4398a(Context context, int i, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11134a(Integer.valueOf(i)).m11379g().m11167a(imageView);
        }
    }

    /* renamed from: a */
    public static void m4395a(Context context, String str, ImageView imageView, int i, int i2) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11385c(i, i2).m11379g().m11167a(imageView);
        }
    }

    /* renamed from: a */
    public static void m4394a(Context context, String str, ImageView imageView, int i, int i2, int i3) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11385c(i2, i3).m11391a(new CenterCrop(), new GlideRoundTransform(i)).m11167a(imageView);
        }
    }

    /* renamed from: b */
    public static void m4392b(Context context, String str, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11391a(new CenterCrop(), new GlideRoundTransform(5)).m11167a(imageView);
        }
    }

    /* renamed from: c */
    public static void m4390c(Context context, String str, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11396a((Transformation<Bitmap>) new GlideCircleTransform(context)).m11167a(imageView);
        }
    }

    /* renamed from: b */
    public static void m4391b(Context context, String str, ImageView imageView, int i, int i2) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11385c(i, i2).m11396a((Transformation<Bitmap>) new GlideCircleTransform(context)).m11167a(imageView);
        }
    }

    /* renamed from: a */
    public static void m4397a(Context context, Uri uri, ImageView imageView, int i, int i2) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11141a(uri).m11385c(i, i2).m11379g().m11167a(imageView);
        }
    }

    /* renamed from: b */
    public static void m4393b(Context context, Uri uri, ImageView imageView, int i, int i2) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11141a(uri).m11385c(i, i2).m11396a((Transformation<Bitmap>) new GlideCircleTransform(context)).m11167a(imageView);
        }
    }

    /* renamed from: c */
    public static void m4389c(Context context, String str, ImageView imageView, int i, int i2) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11385c(i, i2).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new CenterCrop(), new BlurTransformation(100, 2)).m11167a(imageView);
        }
    }

    /* renamed from: d */
    public static void m4388d(Context context, String str, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new CenterCrop(), new BlurTransformation(100, 5)).m11167a(imageView);
        }
    }

    /* renamed from: e */
    public static void m4387e(Context context, String str, ImageView imageView) {
        if (m4399a(context)) {
            Glide.m11470b(context).m11132a(str).m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a((int) AidConstants.EVENT_REQUEST_STARTED)).m11391a(new CenterCrop(), new BlurTransformation(100, 2), new GlideRoundTransform(2)).m11167a(imageView);
        }
    }
}
