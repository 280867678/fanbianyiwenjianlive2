package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.i */
/* loaded from: classes.dex */
public final class ProgressiveDownloadHelper extends DownloadHelper {

    /* renamed from: a */
    private final Uri f15647a;
    @Nullable

    /* renamed from: b */
    private final String f15648b;

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo21537a() {
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo21532b() {
        return 1;
    }

    public ProgressiveDownloadHelper(Uri uri) {
        this(uri, null);
    }

    public ProgressiveDownloadHelper(Uri uri, @Nullable String str) {
        this.f15647a = uri;
        this.f15648b = str;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo21536a(int i) {
        return TrackGroupArray.f15754a;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public DownloadAction mo21533a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new ProgressiveDownloadAction(this.f15647a, false, bArr, this.f15648b);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public DownloadAction mo21534a(@Nullable byte[] bArr) {
        return new ProgressiveDownloadAction(this.f15647a, true, bArr, this.f15648b);
    }
}
