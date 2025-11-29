package com.niming.weipa.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bilibili.boxing.p124a.IBoxingCallback;
import com.bilibili.boxing.p124a.IBoxingMediaLoader;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.p148a.Target;
import com.lili.dwalulu.R;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;

/* renamed from: com.niming.weipa.utils.e */
/* loaded from: classes2.dex */
public class BiliIBoxingLoader implements IBoxingMediaLoader {
    @Override // com.bilibili.boxing.p124a.IBoxingMediaLoader
    /* renamed from: a */
    public void mo6482a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        try {
            GlideApp.m9644c(imageView.getContext()).mo9425b("file://" + str).mo9563a((int) R.drawable.icon_img_placeholder).mo9456k().mo9474e(i, i2).m25366a(imageView);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.bilibili.boxing.p124a.IBoxingMediaLoader
    /* renamed from: a */
    public void mo6481a(@NonNull final ImageView imageView, @NonNull String str, int i, int i2, final IBoxingCallback aVar) {
        GlideRequest<Bitmap> c = GlideApp.m9644c(imageView.getContext()).mo9407k().mo9510b("file://" + str);
        if (i > 0 && i2 > 0) {
            c.mo9474e(i, i2);
        }
        c.mo9549a(new RequestListener<Bitmap>() { // from class: com.niming.weipa.utils.e.1
            @Override // com.bumptech.glide.request.RequestListener
            /* renamed from: a */
            public boolean mo6349a(@Nullable GlideException glideException, Object obj, Target<Bitmap> pVar, boolean z) {
                IBoxingCallback aVar2 = aVar;
                if (aVar2 == null) {
                    return false;
                }
                aVar2.mo27752a(glideException);
                return true;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo6348a(Bitmap bitmap, Object obj, Target<Bitmap> pVar, DataSource dataSource, boolean z) {
                if (bitmap == null || aVar == null) {
                    return false;
                }
                imageView.setImageBitmap(bitmap);
                aVar.mo27753a();
                return true;
            }
        }).m25366a(imageView);
    }
}
