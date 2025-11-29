package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* compiled from: ProgressiveDownloadHelper.java */
/* loaded from: classes.dex */
public final class i extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5020a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f5021b;

    public i(Uri uri) {
        this(uri, null);
    }

    @Override // com.google.android.exoplayer2.offline.c
    public int a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public TrackGroupArray a(int i) {
        return TrackGroupArray.r0;
    }

    @Override // com.google.android.exoplayer2.offline.c
    protected void b() {
    }

    public i(Uri uri, @Nullable String str) {
        this.f5020a = uri;
        this.f5021b = str;
    }

    @Override // com.google.android.exoplayer2.offline.c
    public b a(@Nullable byte[] bArr, List<m> list) {
        return new h(this.f5020a, false, bArr, this.f5021b);
    }

    @Override // com.google.android.exoplayer2.offline.c
    public b a(@Nullable byte[] bArr) {
        return new h(this.f5020a, true, bArr, this.f5021b);
    }
}
