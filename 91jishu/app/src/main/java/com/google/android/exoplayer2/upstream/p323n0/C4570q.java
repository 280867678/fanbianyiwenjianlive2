package com.google.android.exoplayer2.upstream.p323n0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.q */
/* loaded from: classes.dex */
public class C4570q {

    /* renamed from: a */
    private final Map<String, Object> f17509a = new HashMap();

    /* renamed from: b */
    private final List<String> f17510b = new ArrayList();

    /* renamed from: a */
    private C4570q m11092a(String str, Object obj) {
        this.f17509a.put((String) C2445f.m17560e(str), C2445f.m17560e(obj));
        this.f17510b.remove(str);
        return this;
    }

    /* renamed from: g */
    public static C4570q m11086g(C4570q c4570q, long j) {
        return c4570q.m11088e("exo_len", j);
    }

    /* renamed from: h */
    public static C4570q m11085h(C4570q c4570q, Uri uri) {
        return uri == null ? c4570q.m11089d("exo_redir") : c4570q.m11087f("exo_redir", uri.toString());
    }

    /* renamed from: b */
    public Map<String, Object> m11091b() {
        HashMap hashMap = new HashMap(this.f17509a);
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
    public List<String> m11090c() {
        return Collections.unmodifiableList(new ArrayList(this.f17510b));
    }

    /* renamed from: d */
    public C4570q m11089d(String str) {
        this.f17510b.add(str);
        this.f17509a.remove(str);
        return this;
    }

    /* renamed from: e */
    public C4570q m11088e(String str, long j) {
        return m11092a(str, Long.valueOf(j));
    }

    /* renamed from: f */
    public C4570q m11087f(String str, String str2) {
        return m11092a(str, str2);
    }
}
