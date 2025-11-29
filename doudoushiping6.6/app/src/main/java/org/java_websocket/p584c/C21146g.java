package org.java_websocket.p584c;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: org.java_websocket.c.g */
/* loaded from: classes.dex */
public class C21146g implements AbstractC21142c {

    /* renamed from: a */
    private byte[] f65638a;

    /* renamed from: b */
    private TreeMap<String, String> f65639b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override // org.java_websocket.p584c.AbstractC21145f
    /* renamed from: c */
    public Iterator<String> mo2763c() {
        return Collections.unmodifiableSet(this.f65639b.keySet()).iterator();
    }

    @Override // org.java_websocket.p584c.AbstractC21145f
    /* renamed from: b */
    public String mo2764b(String str) {
        String str2 = this.f65639b.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // org.java_websocket.p584c.AbstractC21145f
    /* renamed from: d */
    public byte[] mo2761d() {
        return this.f65638a;
    }

    @Override // org.java_websocket.p584c.AbstractC21142c
    /* renamed from: a */
    public void mo2765a(byte[] bArr) {
        this.f65638a = bArr;
    }

    @Override // org.java_websocket.p584c.AbstractC21142c
    /* renamed from: a */
    public void mo2766a(String str, String str2) {
        this.f65639b.put(str, str2);
    }

    @Override // org.java_websocket.p584c.AbstractC21145f
    /* renamed from: c */
    public boolean mo2762c(String str) {
        return this.f65639b.containsKey(str);
    }
}
