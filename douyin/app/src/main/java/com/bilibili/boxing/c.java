package com.bilibili.boxing;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.bilibili.boxing.f.b;
import com.bilibili.boxing.model.config.BoxingCropOption;

/* compiled from: BoxingCrop.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final c f3349b = new c();

    /* renamed from: a  reason: collision with root package name */
    private b f3350a;

    private c() {
    }

    private boolean b() {
        return this.f3350a == null;
    }

    public static c c() {
        return f3349b;
    }

    public void a(@NonNull b bVar) {
        this.f3350a = bVar;
    }

    public void a(Activity activity, Fragment fragment, @NonNull BoxingCropOption boxingCropOption, @NonNull String str, int i) {
        if (b()) {
            throw new IllegalStateException("init method should be called first");
        } else if (boxingCropOption != null) {
            this.f3350a.a(activity, fragment, boxingCropOption, str, i);
        } else {
            throw new IllegalArgumentException("crop config is null.");
        }
    }

    public Uri a(int i, Intent intent) {
        if (!b()) {
            return this.f3350a.a(i, intent);
        }
        throw new IllegalStateException("init method should be called first");
    }

    public b a() {
        return this.f3350a;
    }
}
