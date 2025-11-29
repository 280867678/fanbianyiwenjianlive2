package com.bumptech.glide.p295q;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.b */
/* loaded from: classes.dex */
public final class C3972b {

    /* renamed from: a */
    private final List<ImageHeaderParser> f15007a = new ArrayList();

    /* renamed from: a */
    public synchronized void m14057a(ImageHeaderParser imageHeaderParser) {
        this.f15007a.add(imageHeaderParser);
    }

    /* renamed from: b */
    public synchronized List<ImageHeaderParser> m14056b() {
        return this.f15007a;
    }
}
