package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.source.hls.h */
/* loaded from: classes.dex */
final class C4386h {

    /* renamed from: a */
    private final LinkedHashMap<Uri, byte[]> f16356a;

    /* renamed from: com.google.android.exoplayer2.source.hls.h$a */
    /* loaded from: classes.dex */
    class C4387a extends LinkedHashMap<Uri, byte[]> {

        /* renamed from: a */
        final /* synthetic */ int f16357a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4387a(C4386h c4386h, int i, float f, boolean z, int i2) {
            super(i, f, z);
            this.f16357a = i2;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f16357a;
        }
    }

    public C4386h(int i) {
        this.f16356a = new C4387a(this, i + 1, 1.0f, false, i);
    }

    /* renamed from: a */
    public byte[] m12917a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f16356a.get(uri);
    }

    /* renamed from: b */
    public byte[] m12916b(Uri uri, byte[] bArr) {
        return this.f16356a.put((Uri) C2469f.m18567e(uri), (byte[]) C2469f.m18567e(bArr));
    }

    /* renamed from: c */
    public byte[] m12915c(Uri uri) {
        return this.f16356a.remove(C2469f.m18567e(uri));
    }
}
