package com.niming.weipa.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bilibili.boxing.f.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.k.p;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: BiliIBoxingLoader.java */
/* loaded from: classes2.dex */
public class e implements c {

    /* compiled from: BiliIBoxingLoader.java */
    /* loaded from: classes2.dex */
    class a implements f<Bitmap> {
        final /* synthetic */ com.bilibili.boxing.f.a o0;
        final /* synthetic */ ImageView p0;

        a(com.bilibili.boxing.f.a aVar, ImageView imageView) {
            this.o0 = aVar;
            this.p0 = imageView;
        }

        @Override // com.bumptech.glide.request.f
        public boolean a(@Nullable GlideException glideException, Object obj, p<Bitmap> pVar, boolean z) {
            com.bilibili.boxing.f.a aVar = this.o0;
            if (aVar == null) {
                return false;
            }
            aVar.a(glideException);
            return true;
        }

        public boolean a(Bitmap bitmap, Object obj, p<Bitmap> pVar, DataSource dataSource, boolean z) {
            if (bitmap == null || this.o0 == null) {
                return false;
            }
            this.p0.setImageBitmap(bitmap);
            this.o0.a();
            return true;
        }
    }

    @Override // com.bilibili.boxing.f.c
    public void a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        if (!str.startsWith("http")) {
            str = "file://" + str;
        }
        try {
            com.niming.framework.image.a.c(imageView.getContext()).a(str).e((int) R.drawable.icon_img_placeholder).d().a(i, i2).a(imageView);
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.bilibili.boxing.f.c
    public void a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, com.bilibili.boxing.f.a aVar) {
        if (!str.startsWith("http")) {
            str = "file://" + str;
        }
        com.niming.framework.image.c<Bitmap> a2 = com.niming.framework.image.a.c(imageView.getContext()).b().a(str);
        if (i > 0 && i2 > 0) {
            a2.a(i, i2);
        }
        a2.b((f<Bitmap>) new a(aVar, imageView)).a(imageView);
    }
}
