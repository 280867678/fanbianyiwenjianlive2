package com.google.android.exoplayer2.upstream.p328n0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.q */
/* loaded from: classes.dex */
public class C4643q {

    /* renamed from: a */
    private final Map<String, Object> f17682a = new HashMap();

    /* renamed from: b */
    private final List<String> f17683b = new ArrayList();

    /* renamed from: a */
    private C4643q m12002a(String str, Object obj) {
        this.f17682a.put((String) C2469f.m18567e(str), C2469f.m18567e(obj));
        this.f17683b.remove(str);
        return this;
    }

    /* renamed from: g */
    public static C4643q m11996g(C4643q c4643q, long j) {
        return c4643q.m11998e("exo_len", j);
    }

    /* renamed from: h */
    public static C4643q m11995h(C4643q c4643q, Uri uri) {
        return uri == null ? c4643q.m11999d("exo_redir") : c4643q.m11997f("exo_redir", uri.toString());
    }

    /* renamed from: b */
    public Map<String, Object> m12001b() {
        HashMap hashMap = new HashMap(this.f17682a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: c */
    public List<String> m12000c() {
        return Collections.unmodifiableList(new ArrayList(this.f17683b));
    }

    /* renamed from: d */
    public C4643q m11999d(String str) {
        this.f17683b.add(str);
        this.f17682a.remove(str);
        return this;
    }

    /* renamed from: e */
    public C4643q m11998e(String str, long j) {
        return m12002a(str, Long.valueOf(j));
    }

    /* renamed from: f */
    public C4643q m11997f(String str, String str2) {
        return m12002a(str, str2);
    }
}
