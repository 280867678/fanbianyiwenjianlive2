package com.niming.weipa.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingCropOption;
import com.bilibili.boxing.p131a.IBoxingCrop;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.yalantis.ucrop.UCrop;

/* renamed from: com.niming.weipa.utils.d */
/* loaded from: classes2.dex */
public class BiliIBoxingCrop implements IBoxingCrop {
    @Override // com.bilibili.boxing.p131a.IBoxingCrop
    /* renamed from: a */
    public void mo6593a(Context context, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        Uri build = new Uri.Builder().scheme("file").appendPath(str).build();
        UCrop.C6950a aVar = new UCrop.C6950a();
        aVar.m4199a(Bitmap.CompressFormat.PNG);
        aVar.m4203a(boxingCropOption.m31801e(), boxingCropOption.m31802d());
        aVar.m4205a(1.0f, 1.0f);
        aVar.m4176n(Color.rgb(0, 0, 0));
        aVar.m4179k(Color.rgb(255, 255, 255));
        aVar.m4178l(Color.rgb((int) PsExtractor.f17129i, (int) PsExtractor.f17129i, (int) PsExtractor.f17129i));
        UCrop.m4216a(build, boxingCropOption.m31800f()).m4214a(aVar).m4218a(context, fragment, i);
    }

    @Override // com.bilibili.boxing.p131a.IBoxingCrop
    /* renamed from: a */
    public Uri mo6594a(int i, Intent intent) {
        if (intent != null && UCrop.m4209e(intent) == null) {
            return UCrop.m4217a(intent);
        }
        return null;
    }
}
