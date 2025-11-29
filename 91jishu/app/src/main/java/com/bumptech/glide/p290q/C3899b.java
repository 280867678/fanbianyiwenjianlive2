package com.bumptech.glide.p290q;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.b */
/* loaded from: classes.dex */
public final class C3899b {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14834a = new ArrayList();

    /* renamed from: a */
    public synchronized void m13146a(ImageHeaderParser imageHeaderParser) {
        this.f14834a.add(imageHeaderParser);
    }

    /* renamed from: b */
    public synchronized List<ImageHeaderParser> m13145b() {
        return this.f14834a;
    }
}
