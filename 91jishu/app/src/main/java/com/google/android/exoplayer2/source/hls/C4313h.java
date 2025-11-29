package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.source.hls.h */
/* loaded from: classes.dex */
final class C4313h {

    /* renamed from: a */
    private final LinkedHashMap<Uri, byte[]> f16183a;

    /* renamed from: com.google.android.exoplayer2.source.hls.h$a */
    /* loaded from: classes.dex */
    class C4314a extends LinkedHashMap<Uri, byte[]> {

        /* renamed from: a */
        final /* synthetic */ int f16184a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4314a(C4313h c4313h, int i, float f, boolean z, int i2) {
            super(i, f, z);
            this.f16184a = i2;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f16184a;
        }
    }

    public C4313h(int i) {
        this.f16183a = new C4314a(this, i + 1, 1.0f, false, i);
    }

    /* renamed from: a */
    public byte[] m12007a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f16183a.get(uri);
    }

    /* renamed from: b */
    public byte[] m12006b(Uri uri, byte[] bArr) {
        return this.f16183a.put((Uri) C2445f.m17560e(uri), (byte[]) C2445f.m17560e(bArr));
    }

    /* renamed from: c */
    public byte[] m12005c(Uri uri) {
        return this.f16183a.remove(C2445f.m17560e(uri));
    }
}
