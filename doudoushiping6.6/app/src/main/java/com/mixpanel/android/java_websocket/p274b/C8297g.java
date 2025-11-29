package com.mixpanel.android.java_websocket.p274b;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.mixpanel.android.java_websocket.b.g */
/* loaded from: classes3.dex */
public class C8297g implements AbstractC8293c {

    /* renamed from: a */
    private byte[] f26588a;

    /* renamed from: b */
    private TreeMap<String, String> f26589b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8296f
    /* renamed from: c */
    public Iterator<String> mo43233c() {
        return Collections.unmodifiableSet(this.f26589b.keySet()).iterator();
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8296f
    /* renamed from: b */
    public String mo43234b(String str) {
        String str2 = this.f26589b.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8296f
    /* renamed from: d */
    public byte[] mo43231d() {
        return this.f26588a;
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8293c
    /* renamed from: a */
    public void mo43235a(byte[] bArr) {
        this.f26588a = bArr;
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8293c
    /* renamed from: a */
    public void mo43236a(String str, String str2) {
        this.f26589b.put(str, str2);
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8296f
    /* renamed from: c */
    public boolean mo43232c(String str) {
        return this.f26589b.containsKey(str);
    }
}
