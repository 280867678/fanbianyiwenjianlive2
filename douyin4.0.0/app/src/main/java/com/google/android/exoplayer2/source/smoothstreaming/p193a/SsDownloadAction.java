package com.google.android.exoplayer2.source.smoothstreaming.p193a;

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
    private static final int f18701i = 0;

    /* renamed from: h */
    private static final String f18700h = "ss";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2618a f18699g = new SegmentDownloadAction.AbstractC2624a<StreamKey>(f18700h, 0) { // from class: com.google.android.exoplayer2.source.smoothstreaming.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public StreamKey mo24124a(DataInputStream dataInputStream) throws IOException {
            return new StreamKey(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2624a
        /* renamed from: a */
        protected DownloadAction mo24125a(Uri uri, boolean z, byte[] bArr, List<StreamKey> list) {
            return new SsDownloadAction(uri, z, bArr, list);
        }
    };

    public SsDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<StreamKey> list) {
        super(f18700h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public SsDownloader mo24129a(DownloaderConstructorHelper eVar) {
        return new SsDownloader(this.f17651c, this.f17682f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24127a(DataOutputStream dataOutputStream, StreamKey cVar) throws IOException {
        dataOutputStream.writeInt(cVar.f18861a);
        dataOutputStream.writeInt(cVar.f18862b);
    }
}
