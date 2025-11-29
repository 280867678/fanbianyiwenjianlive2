package com.niming.weipa.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bilibili.boxing.p131a.IBoxingCallback;
import com.bilibili.boxing.p131a.IBoxingMediaLoader;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.p155a.Target;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.utils.e */
/* loaded from: classes2.dex */
public class BiliIBoxingLoader implements IBoxingMediaLoader {
    @Override // com.bilibili.boxing.p131a.IBoxingMediaLoader
    /* renamed from: a */
    public void mo6592a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        if (!str.startsWith("http")) {
            str = "file://" + str;
        }
        try {
            GlideApp.m12024c(imageView.getContext()).mo11805b(str).mo11943a((int) R.drawable.icon_img_placeholder).mo11836k().mo11854e(i, i2).m28499a(imageView);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.bilibili.boxing.p131a.IBoxingMediaLoader
    /* renamed from: a */
    public void mo6591a(@NonNull final ImageView imageView, @NonNull String str, int i, int i2, final IBoxingCallback aVar) {
        if (!str.startsWith("http")) {
            str = "file://" + str;
        }
        GlideRequest<Bitmap> c = GlideApp.m12024c(imageView.getContext()).mo11787k().mo11890b(str);
        if (i > 0 && i2 > 0) {
            c.mo11854e(i, i2);
        }
        c.mo11929a(new RequestListener<Bitmap>() { // from class: com.niming.weipa.utils.e.1
            @Override // com.bumptech.glide.request.RequestListener
            /* renamed from: a */
            public boolean mo6382a(@Nullable GlideException glideException, Object obj, Target<Bitmap> pVar, boolean z) {
                IBoxingCallback aVar2 = aVar;
                if (aVar2 == null) {
                    return false;
                }
                aVar2.mo31631a(glideException);
                return true;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo6381a(Bitmap bitmap, Object obj, Target<Bitmap> pVar, DataSource dataSource, boolean z) {
                if (bitmap == null || aVar == null) {
                    return false;
                }
                imageView.setImageBitmap(bitmap);
                aVar.mo31632a();
                return true;
            }
        }).m28499a(imageView);
    }
}
