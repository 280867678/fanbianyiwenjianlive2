package com.amazonaws.services.p092s3.internal.crypto;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.MultipartUploadContext */
/* loaded from: classes2.dex */
public abstract class MultipartUploadContext {

    /* renamed from: a */
    private final String f8535a;

    /* renamed from: b */
    private final String f8536b;

    /* renamed from: c */
    private boolean f8537c;

    /* renamed from: d */
    private Map<String, String> f8538d;

    /* JADX INFO: Access modifiers changed from: protected */
    public MultipartUploadContext(String str, String str2) {
        this.f8535a = str;
        this.f8536b = str2;
    }

    /* renamed from: d */
    public final String m63076d() {
        return this.f8535a;
    }

    /* renamed from: e */
    public final String m63075e() {
        return this.f8536b;
    }

    /* renamed from: f */
    public final boolean m63074f() {
        return this.f8537c;
    }

    /* renamed from: a */
    public final void m63077a(boolean z) {
        this.f8537c = z;
    }

    /* renamed from: g */
    public final Map<String, String> m63073g() {
        return this.f8538d;
    }

    /* renamed from: a */
    public final void m63078a(Map<String, String> map) {
        this.f8538d = map == null ? null : Collections.unmodifiableMap(new HashMap(map));
    }
}
