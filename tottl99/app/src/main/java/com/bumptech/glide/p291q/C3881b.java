package com.bumptech.glide.p291q;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.q.b */
/* loaded from: classes.dex */
public final class C3881b {

    /* renamed from: a */
    private final List<ImageHeaderParser> f14828a = new ArrayList();

    /* renamed from: a */
    public synchronized void mo13582a(ImageHeaderParser imageHeaderParser) {
        this.f14828a.add(imageHeaderParser);
    }

    /* renamed from: b */
    public synchronized List<ImageHeaderParser> mo13583b() {
        return this.f14828a;
    }
}
