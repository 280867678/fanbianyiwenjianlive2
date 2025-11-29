package com.bumptech.glide.p140c;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.b */
/* loaded from: classes.dex */
public final class ImageHeaderParserRegistry {

    /* renamed from: a */
    private final List<ImageHeaderParser> f12999a = new ArrayList();

    @NonNull
    /* renamed from: a */
    public synchronized List<ImageHeaderParser> m28622a() {
        return this.f12999a;
    }

    /* renamed from: a */
    public synchronized void m28621a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f12999a.add(imageHeaderParser);
    }
}
