package com.google.android.exoplayer2.source.hls.p192a;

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
    private static final int f18292i = 0;

    /* renamed from: h */
    private static final String f18291h = "hls";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2618a f18290g = new SegmentDownloadAction.AbstractC2624a<RenditionKey>(f18291h, 0) { // from class: com.google.android.exoplayer2.source.hls.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public RenditionKey mo24124a(DataInputStream dataInputStream) throws IOException {
            return new RenditionKey(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2624a
        /* renamed from: a */
        protected DownloadAction mo24125a(Uri uri, boolean z, byte[] bArr, List<RenditionKey> list) {
            return new HlsDownloadAction(uri, z, bArr, list);
        }
    };

    public HlsDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<RenditionKey> list) {
        super(f18291h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public HlsDownloader mo24129a(DownloaderConstructorHelper eVar) {
        return new HlsDownloader(this.f17651c, this.f17682f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24127a(DataOutputStream dataOutputStream, RenditionKey renditionKey) throws IOException {
        dataOutputStream.writeInt(renditionKey.f18493d);
        dataOutputStream.writeInt(renditionKey.f18494e);
    }
}
