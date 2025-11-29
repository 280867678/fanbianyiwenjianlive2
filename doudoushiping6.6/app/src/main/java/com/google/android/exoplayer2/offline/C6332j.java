package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.j */
/* loaded from: classes4.dex */
public final class C6332j extends AbstractC6309c {

    /* renamed from: a */
    private final Uri f19785a;
    @AbstractC0209ag

    /* renamed from: b */
    private final String f19786b;

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    protected void mo48962a() {
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: b */
    public int mo48957b() {
        return 1;
    }

    public C6332j(Uri uri) {
        this(uri, null);
    }

    public C6332j(Uri uri, @AbstractC0209ag String str) {
        this.f19785a = uri;
        this.f19786b = str;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public TrackGroupArray mo48961a(int i) {
        return TrackGroupArray.f19903a;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public AbstractC6307b mo48958a(@AbstractC0209ag byte[] bArr, List<C6338n> list) {
        return new C6330i(this.f19785a, false, bArr, this.f19786b);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6309c
    /* renamed from: a */
    public AbstractC6307b mo48959a(@AbstractC0209ag byte[] bArr) {
        return new C6330i(this.f19785a, true, bArr, this.f19786b);
    }
}
