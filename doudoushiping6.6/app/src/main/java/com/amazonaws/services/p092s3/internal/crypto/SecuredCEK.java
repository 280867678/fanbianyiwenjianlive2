package com.amazonaws.services.p092s3.internal.crypto;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.SecuredCEK */
/* loaded from: classes2.dex */
class SecuredCEK {

    /* renamed from: a */
    private final byte[] f8567a;

    /* renamed from: b */
    private final String f8568b;

    /* renamed from: c */
    private final Map<String, String> f8569c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SecuredCEK(byte[] bArr, String str, Map<String, String> map) {
        this.f8567a = bArr;
        this.f8568b = str;
        this.f8569c = Collections.unmodifiableMap(new TreeMap(map));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m62991a() {
        return this.f8567a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m62990b() {
        return this.f8568b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Map<String, String> m62989c() {
        return this.f8569c;
    }
}
