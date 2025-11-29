package com.bilibili.boxing.f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingCropOption;

/* compiled from: IBoxingCrop.java */
/* loaded from: classes.dex */
public interface b {
    Uri a(int i, Intent intent);

    void a(Context context, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i);
}
