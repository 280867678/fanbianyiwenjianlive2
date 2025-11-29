package com.bumptech.glide.load.model;

import com.bumptech.glide.load.model.LazyHeaders;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public interface Headers {
    @Deprecated

    /* renamed from: a */
    public static final Headers f11838a = new Headers() { // from class: com.bumptech.glide.load.model.Headers.1
        @Override // com.bumptech.glide.load.model.Headers
        /* renamed from: a */
        public Map<String, String> mo32662a() {
            return Collections.emptyMap();
        }
    };

    /* renamed from: b */
    public static final Headers f11839b = new LazyHeaders.Builder().m32659a();

    /* renamed from: a */
    Map<String, String> mo32662a();
}
