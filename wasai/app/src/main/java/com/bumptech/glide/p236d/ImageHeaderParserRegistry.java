package com.bumptech.glide.p236d;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.d.b */
/* loaded from: classes.dex */
public final class ImageHeaderParserRegistry {

    /* renamed from: a */
    private final List<ImageHeaderParser> f13486a = new ArrayList();

    /* renamed from: a */
    public synchronized List<ImageHeaderParser> m11447a() {
        return this.f13486a;
    }

    /* renamed from: a */
    public synchronized void m11446a(ImageHeaderParser imageHeaderParser) {
        this.f13486a.add(imageHeaderParser);
    }
}
