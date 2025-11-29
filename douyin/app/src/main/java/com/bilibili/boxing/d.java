package com.bilibili.boxing;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bilibili.boxing.f.a;
import com.bilibili.boxing.f.c;

/* compiled from: BoxingMediaLoader.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static final d f3351b = new d();

    /* renamed from: a  reason: collision with root package name */
    private c f3352a;

    private d() {
    }

    private boolean b() {
        return this.f3352a == null;
    }

    public static d c() {
        return f3351b;
    }

    public void a(@NonNull c cVar) {
        this.f3352a = cVar;
    }

    public void a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        if (!b()) {
            this.f3352a.a(imageView, str, i, i2);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    public void a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, a aVar) {
        if (!b()) {
            this.f3352a.a(imageView, str, i, i2, aVar);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    public c a() {
        return this.f3352a;
    }
}
