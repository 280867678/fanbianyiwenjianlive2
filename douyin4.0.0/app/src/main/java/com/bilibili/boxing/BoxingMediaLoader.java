package com.bilibili.boxing;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bilibili.boxing.p131a.IBoxingCallback;
import com.bilibili.boxing.p131a.IBoxingMediaLoader;

/* renamed from: com.bilibili.boxing.d */
/* loaded from: classes.dex */
public class BoxingMediaLoader {

    /* renamed from: a */
    private static final BoxingMediaLoader f11952a = new BoxingMediaLoader();

    /* renamed from: b */
    private IBoxingMediaLoader f11953b;

    private BoxingMediaLoader() {
    }

    /* renamed from: a */
    public static BoxingMediaLoader m31879a() {
        return f11952a;
    }

    /* renamed from: a */
    public void m31876a(@NonNull IBoxingMediaLoader cVar) {
        this.f11953b = cVar;
    }

    /* renamed from: a */
    public void m31878a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        if (!m31874c()) {
            this.f11953b.mo6592a(imageView, str, i, i2);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: a */
    public void m31877a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, IBoxingCallback aVar) {
        if (!m31874c()) {
            this.f11953b.mo6591a(imageView, str, i, i2, aVar);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: b */
    public IBoxingMediaLoader m31875b() {
        return this.f11953b;
    }

    /* renamed from: c */
    private boolean m31874c() {
        return this.f11953b == null;
    }
}
