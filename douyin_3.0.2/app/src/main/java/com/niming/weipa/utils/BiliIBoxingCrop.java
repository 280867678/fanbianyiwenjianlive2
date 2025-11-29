package com.niming.weipa.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingCropOption;
import com.bilibili.boxing.p124a.IBoxingCrop;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.yalantis.ucrop.UCrop;

/* renamed from: com.niming.weipa.utils.d */
/* loaded from: classes2.dex */
public class BiliIBoxingCrop implements IBoxingCrop {
    @Override // com.bilibili.boxing.p124a.IBoxingCrop
    /* renamed from: a */
    public void mo6483a(Context context, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        Uri build = new Uri.Builder().scheme("file").appendPath(str).build();
        UCrop.C5880a aVar = new UCrop.C5880a();
        aVar.m4272a(Bitmap.CompressFormat.PNG);
        aVar.m4276a(boxingCropOption.m27955e(), boxingCropOption.m27956d());
        aVar.m4278a(1.0f, 1.0f);
        aVar.m4249n(Color.rgb(0, 0, 0));
        aVar.m4252k(Color.rgb(255, 255, 255));
        aVar.m4251l(Color.rgb((int) PsExtractor.f15103i, (int) PsExtractor.f15103i, (int) PsExtractor.f15103i));
        UCrop.m4289a(build, boxingCropOption.m27954f()).m4287a(aVar).m4291a(context, fragment, i);
    }

    @Override // com.bilibili.boxing.p124a.IBoxingCrop
    /* renamed from: a */
    public Uri mo6484a(int i, Intent intent) {
        if (intent != null && UCrop.m4282e(intent) == null) {
            return UCrop.m4290a(intent);
        }
        return null;
    }
}
