package com.bumptech.glide.p133c;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.c.b */
/* loaded from: classes.dex */
public final class ImageHeaderParserRegistry {

    /* renamed from: a */
    private final List<ImageHeaderParser> f11255a = new ArrayList();

    @NonNull
    /* renamed from: a */
    public synchronized List<ImageHeaderParser> m25489a() {
        return this.f11255a;
    }

    /* renamed from: a */
    public synchronized void m25488a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f11255a.add(imageHeaderParser);
    }
}
