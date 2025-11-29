package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.i */
/* loaded from: classes.dex */
public final class ProgressiveDownloadHelper extends DownloadHelper {

    /* renamed from: a */
    private final Uri f17673a;
    @Nullable

    /* renamed from: b */
    private final String f17674b;

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    protected void mo24122a() {
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: b */
    public int mo24117b() {
        return 1;
    }

    public ProgressiveDownloadHelper(Uri uri) {
        this(uri, null);
    }

    public ProgressiveDownloadHelper(Uri uri, @Nullable String str) {
        this.f17673a = uri;
        this.f17674b = str;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public TrackGroupArray mo24121a(int i) {
        return TrackGroupArray.f17780a;
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public DownloadAction mo24118a(@Nullable byte[] bArr, List<TrackKey> list) {
        return new ProgressiveDownloadAction(this.f17673a, false, bArr, this.f17674b);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadHelper
    /* renamed from: a */
    public DownloadAction mo24119a(@Nullable byte[] bArr) {
        return new ProgressiveDownloadAction(this.f17673a, true, bArr, this.f17674b);
    }
}
