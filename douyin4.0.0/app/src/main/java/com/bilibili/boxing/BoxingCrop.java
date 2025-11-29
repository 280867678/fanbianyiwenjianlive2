package com.bilibili.boxing;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.model.config.BoxingCropOption;
import com.bilibili.boxing.p131a.IBoxingCrop;

/* renamed from: com.bilibili.boxing.c */
/* loaded from: classes.dex */
public class BoxingCrop {

    /* renamed from: a */
    private static final BoxingCrop f11950a = new BoxingCrop();

    /* renamed from: b */
    private IBoxingCrop f11951b;

    private BoxingCrop() {
    }

    /* renamed from: a */
    public static BoxingCrop m31885a() {
        return f11950a;
    }

    /* renamed from: a */
    public void m31882a(@NonNull IBoxingCrop bVar) {
        this.f11951b = bVar;
    }

    /* renamed from: a */
    public void m31883a(Activity activity, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        if (m31880c()) {
            throw new IllegalStateException("init method should be called first");
        } else if (boxingCropOption != null) {
            this.f11951b.mo6593a(activity, fragment, boxingCropOption, str, i);
        } else {
            throw new IllegalArgumentException("crop config is null.");
        }
    }

    /* renamed from: a */
    public Uri m31884a(int i, Intent intent) {
        if (!m31880c()) {
            return this.f11951b.mo6594a(i, intent);
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: b */
    public IBoxingCrop m31881b() {
        return this.f11951b;
    }

    /* renamed from: c */
    private boolean m31880c() {
        return this.f11951b == null;
    }
}
