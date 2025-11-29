package com.google.android.exoplayer2.source.smoothstreaming.p173a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.StreamKey;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.a */
/* loaded from: classes.dex */
public final class SsDownloadAction extends SegmentDownloadAction<StreamKey> {

    /* renamed from: i */
    private static final int f16675i = 0;

    /* renamed from: h */
    private static final String f16674h = "ss";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2256a f16673g = new SegmentDownloadAction.AbstractC2262a<StreamKey>(f16674h, 0) { // from class: com.google.android.exoplayer2.source.smoothstreaming.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public StreamKey mo21539a(DataInputStream dataInputStream) throws IOException {
            return new StreamKey(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2262a
        /* renamed from: a */
        protected DownloadAction mo21540a(Uri uri, boolean z, byte[] bArr, List<StreamKey> list) {
            return new SsDownloadAction(uri, z, bArr, list);
        }
    };

    public SsDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<StreamKey> list) {
        super(f16674h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SsDownloader mo21544a(DownloaderConstructorHelper eVar) {
        return new SsDownloader(this.f15625c, this.f15656f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21542a(DataOutputStream dataOutputStream, StreamKey cVar) throws IOException {
        dataOutputStream.writeInt(cVar.f16835a);
        dataOutputStream.writeInt(cVar.f16836b);
    }
}
