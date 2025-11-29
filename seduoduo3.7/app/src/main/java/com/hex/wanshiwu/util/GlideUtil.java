package com.hex.wanshiwu.util;

import android.app.Activity;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.hex.wanshiwu.base.C4194L;

/* loaded from: classes2.dex */
public class GlideUtil {

    /* renamed from: a */
    public static final RequestOptions f28730a = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.icon_img_loading).mo14616a(DiskCacheStrategy.f11559a);

    /* renamed from: b */
    public static final RequestOptions f28731b = new RequestOptions().mo14616a(DiskCacheStrategy.f11559a);

    /* renamed from: c */
    public static final RequestOptions f28732c = new RequestOptions().mo14627c().mo14608b(R.drawable.image_load_h_pre).mo14626d().mo14616a(DiskCacheStrategy.f11559a);

    /* renamed from: a */
    public static void m14702a(@NonNull Fragment fragment, @NonNull ImageView imageView, @NonNull String str) {
        m14701a(fragment, f28730a, imageView, str);
    }

    /* renamed from: b */
    public static void m14700b(@NonNull Activity activity, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33216a(activity).mo14603a(str).mo14614a((BaseRequestOptions<?>) f28731b).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }

    /* renamed from: c */
    public static void m14697c(@NonNull Fragment fragment, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33212a(fragment).mo14602d().mo14610a(str).mo14614a((BaseRequestOptions<?>) f28732c).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m14701a(@NonNull Fragment fragment, @NonNull RequestOptions requestOptions, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33212a(fragment).mo14602d().mo14610a(str).mo14614a((BaseRequestOptions<?>) requestOptions).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }

    /* renamed from: b */
    public static void m14699b(@NonNull Fragment fragment, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33212a(fragment).mo14603a(str).mo14614a((BaseRequestOptions<?>) f28731b).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }

    /* renamed from: c */
    public static void m14698c(@NonNull Activity activity, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33216a(activity).mo14602d().mo14610a(str).mo14614a((BaseRequestOptions<?>) f28732c).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m14703a(@NonNull Activity activity, @NonNull ImageView imageView, @NonNull String str) {
        try {
            Glide.m33216a(activity).mo14602d().mo14610a(str).mo14614a((BaseRequestOptions<?>) f28730a).m33154a(imageView);
        } catch (Exception e) {
            C4194L.m14952b(e.getMessage());
        }
    }
}
