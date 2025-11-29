package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.source.hls.h */
/* loaded from: classes.dex */
final class C4291h {

    /* renamed from: a */
    private final LinkedHashMap<Uri, byte[]> f16170a;

    /* renamed from: com.google.android.exoplayer2.source.hls.h$a */
    /* loaded from: classes.dex */
    class C4292a extends LinkedHashMap<Uri, byte[]> {

        /* renamed from: a */
        final /* synthetic */ int f16171a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4292a(C4291h c4291h, int i, float f, boolean z, int i2) {
            super(i, f, z);
            this.f16171a = i2;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f16171a;
        }
    }

    public C4291h(int i) {
        this.f16170a = new C4292a(this, i + 1, 1.0f, false, i);
    }

    /* renamed from: a */
    public byte[] mo15190a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f16170a.get(uri);
    }

    /* renamed from: b */
    public byte[] mo15191b(Uri uri, byte[] bArr) {
        return this.f16170a.put((Uri) C2427f.m11766e(uri), (byte[]) C2427f.m11766e(bArr));
    }

    /* renamed from: c */
    public byte[] mo15192c(Uri uri) {
        return this.f16170a.remove(C2427f.m11766e(uri));
    }
}
