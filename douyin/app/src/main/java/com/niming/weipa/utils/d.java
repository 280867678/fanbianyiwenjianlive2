package com.niming.weipa.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.f.b;
import com.bilibili.boxing.model.config.BoxingCropOption;
import com.google.android.exoplayer2.extractor.ts.p;
import com.yalantis.ucrop.b;

/* compiled from: BiliIBoxingCrop.java */
/* loaded from: classes2.dex */
public class d implements b {
    @Override // com.bilibili.boxing.f.b
    public void a(Context context, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        Uri build = new Uri.Builder().scheme("file").appendPath(str).build();
        b.a aVar = new b.a();
        aVar.a(Bitmap.CompressFormat.PNG);
        aVar.a(boxingCropOption.e(), boxingCropOption.d());
        aVar.a(1.0f, 1.0f);
        aVar.r(Color.rgb(0, 0, 0));
        aVar.p(Color.rgb(255, 255, 255));
        aVar.n(Color.rgb((int) p.x, (int) p.x, (int) p.x));
        com.yalantis.ucrop.b.a(build, boxingCropOption.c()).a(aVar).a(context, fragment, i);
    }

    @Override // com.bilibili.boxing.f.b
    public Uri a(int i, Intent intent) {
        if (intent != null && com.yalantis.ucrop.b.a(intent) == null) {
            return com.yalantis.ucrop.b.b(intent);
        }
        return null;
    }
}
