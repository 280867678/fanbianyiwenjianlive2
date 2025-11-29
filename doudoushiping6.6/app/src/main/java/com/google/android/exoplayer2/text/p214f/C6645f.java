package com.google.android.exoplayer2.text.p214f;

import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.text.f.f */
/* loaded from: classes4.dex */
final class C6645f implements AbstractC6632e {

    /* renamed from: a */
    private final C6639b f21574a;

    /* renamed from: b */
    private final long[] f21575b;

    /* renamed from: c */
    private final Map<String, C6642e> f21576c;

    /* renamed from: d */
    private final Map<String, C6640c> f21577d;

    public C6645f(C6639b bVar, Map<String, C6642e> map, Map<String, C6640c> map2) {
        this.f21574a = bVar;
        this.f21577d = map2;
        this.f21576c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f21575b = bVar.m48584b();
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        int b = C6812ad.m47746b(this.f21575b, j, false, false);
        if (b < this.f21575b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return this.f21575b.length;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        return this.f21575b[i];
    }

    /* renamed from: a */
    C6639b m48551a() {
        return this.f21574a;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        return this.f21574a.m48593a(j, this.f21576c, this.f21577d);
    }

    /* renamed from: c */
    Map<String, C6642e> m48550c() {
        return this.f21576c;
    }
}
