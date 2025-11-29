package com.google.android.exoplayer2.upstream.p324n0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.q */
/* loaded from: classes.dex */
public class C4548q {

    /* renamed from: a */
    private final Map<String, Object> f17496a = new HashMap();

    /* renamed from: b */
    private final List<String> f17497b = new ArrayList();

    /* renamed from: a */
    private C4548q m19673a(String str, Object obj) {
        this.f17496a.put((String) C2427f.m11766e(str), C2427f.m11766e(obj));
        this.f17497b.remove(str);
        return this;
    }

    /* renamed from: g */
    public static C4548q m19674g(C4548q c4548q, long j) {
        return c4548q.mo15846e("exo_len", j);
    }

    /* renamed from: h */
    public static C4548q m19675h(C4548q c4548q, Uri uri) {
        return uri == null ? c4548q.mo15845d("exo_redir") : c4548q.mo15847f("exo_redir", uri.toString());
    }

    /* renamed from: b */
    public Map<String, Object> mo15843b() {
        HashMap hashMap = new HashMap(this.f17496a);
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
    public List<String> mo15844c() {
        return Collections.unmodifiableList(new ArrayList(this.f17497b));
    }

    /* renamed from: d */
    public C4548q mo15845d(String str) {
        this.f17497b.add(str);
        this.f17496a.remove(str);
        return this;
    }

    /* renamed from: e */
    public C4548q mo15846e(String str, long j) {
        return m19673a(str, Long.valueOf(j));
    }

    /* renamed from: f */
    public C4548q mo15847f(String str, String str2) {
        return m19673a(str, str2);
    }
}
