package com.bumptech.glide.load.p137b;

import com.bumptech.glide.load.p137b.LazyHeaders;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.h */
/* loaded from: classes.dex */
public interface Headers {
    @Deprecated

    /* renamed from: a */
    public static final Headers f11588a = new Headers() { // from class: com.bumptech.glide.load.b.h.1
        @Override // com.bumptech.glide.load.p137b.Headers
        /* renamed from: a */
        public Map<String, String> mo25211a() {
            return Collections.emptyMap();
        }
    };

    /* renamed from: b */
    public static final Headers f11589b = new LazyHeaders.C1808a().m25208a();

    /* renamed from: a */
    Map<String, String> mo25211a();
}
