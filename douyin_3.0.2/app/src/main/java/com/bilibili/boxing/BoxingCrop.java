package com.bilibili.boxing;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingCropOption;
import com.bilibili.boxing.p124a.IBoxingCrop;

/* renamed from: com.bilibili.boxing.c */
/* loaded from: classes.dex */
public class BoxingCrop {

    /* renamed from: a */
    private static final BoxingCrop f10420a = new BoxingCrop();

    /* renamed from: b */
    private IBoxingCrop f10421b;

    private BoxingCrop() {
    }

    /* renamed from: a */
    public static BoxingCrop m28035a() {
        return f10420a;
    }

    /* renamed from: a */
    public void m28032a(@NonNull IBoxingCrop bVar) {
        this.f10421b = bVar;
    }

    /* renamed from: a */
    public void m28033a(Activity activity, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        if (m28030c()) {
            throw new IllegalStateException("init method should be called first");
        } else if (boxingCropOption != null) {
            this.f10421b.mo6483a(activity, fragment, boxingCropOption, str, i);
        } else {
            throw new IllegalArgumentException("crop config is null.");
        }
    }

    /* renamed from: a */
    public Uri m28034a(int i, Intent intent) {
        if (!m28030c()) {
            return this.f10421b.mo6484a(i, intent);
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: b */
    public IBoxingCrop m28031b() {
        return this.f10421b;
    }

    /* renamed from: c */
    private boolean m28030c() {
        return this.f10421b == null;
    }
}
