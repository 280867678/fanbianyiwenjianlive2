package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ImageHeaderParserRegistry {

    /* renamed from: a */
    public final List<ImageHeaderParser> f12157a = new ArrayList();

    @NonNull
    /* renamed from: a */
    public synchronized List<ImageHeaderParser> m32291a() {
        return this.f12157a;
    }

    /* renamed from: a */
    public synchronized void m32290a(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f12157a.add(imageHeaderParser);
    }
}
