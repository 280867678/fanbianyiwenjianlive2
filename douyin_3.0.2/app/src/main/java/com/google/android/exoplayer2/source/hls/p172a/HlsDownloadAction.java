package com.google.android.exoplayer2.source.hls.p172a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.a.a */
/* loaded from: classes.dex */
public final class HlsDownloadAction extends SegmentDownloadAction<RenditionKey> {

    /* renamed from: i */
    private static final int f16266i = 0;

    /* renamed from: h */
    private static final String f16265h = "hls";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2256a f16264g = new SegmentDownloadAction.AbstractC2262a<RenditionKey>(f16265h, 0) { // from class: com.google.android.exoplayer2.source.hls.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public RenditionKey mo21539a(DataInputStream dataInputStream) throws IOException {
            return new RenditionKey(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2262a
        /* renamed from: a */
        protected DownloadAction mo21540a(Uri uri, boolean z, byte[] bArr, List<RenditionKey> list) {
            return new HlsDownloadAction(uri, z, bArr, list);
        }
    };

    public HlsDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<RenditionKey> list) {
        super(f16265h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public HlsDownloader mo21544a(DownloaderConstructorHelper eVar) {
        return new HlsDownloader(this.f15625c, this.f15656f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21542a(DataOutputStream dataOutputStream, RenditionKey renditionKey) throws IOException {
        dataOutputStream.writeInt(renditionKey.f16467d);
        dataOutputStream.writeInt(renditionKey.f16468e);
    }
}
