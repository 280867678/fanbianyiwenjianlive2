package com.bilibili.boxing;

import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bilibili.boxing.p124a.IBoxingCallback;
import com.bilibili.boxing.p124a.IBoxingMediaLoader;

/* renamed from: com.bilibili.boxing.d */
/* loaded from: classes.dex */
public class BoxingMediaLoader {

    /* renamed from: a */
    private static final BoxingMediaLoader f10422a = new BoxingMediaLoader();

    /* renamed from: b */
    private IBoxingMediaLoader f10423b;

    private BoxingMediaLoader() {
    }

    /* renamed from: a */
    public static BoxingMediaLoader m28029a() {
        return f10422a;
    }

    /* renamed from: a */
    public void m28026a(@NonNull IBoxingMediaLoader cVar) {
        this.f10423b = cVar;
    }

    /* renamed from: a */
    public void m28028a(@NonNull ImageView imageView, @NonNull String str, int i, int i2) {
        if (!m28024c()) {
            this.f10423b.mo6482a(imageView, str, i, i2);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: a */
    public void m28027a(@NonNull ImageView imageView, @NonNull String str, int i, int i2, IBoxingCallback aVar) {
        if (!m28024c()) {
            this.f10423b.mo6481a(imageView, str, i, i2, aVar);
            return;
        }
        throw new IllegalStateException("init method should be called first");
    }

    /* renamed from: b */
    public IBoxingMediaLoader m28025b() {
        return this.f10423b;
    }

    /* renamed from: c */
    private boolean m28024c() {
        return this.f10423b == null;
    }
}
