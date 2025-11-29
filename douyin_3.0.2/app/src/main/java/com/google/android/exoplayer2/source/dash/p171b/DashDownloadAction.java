package com.google.android.exoplayer2.source.dash.p171b;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.dash.p170a.RepresentationKey;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.b.a */
/* loaded from: classes.dex */
public final class DashDownloadAction extends SegmentDownloadAction<RepresentationKey> {

    /* renamed from: i */
    private static final int f16085i = 0;

    /* renamed from: h */
    private static final String f16084h = "dash";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2256a f16083g = new SegmentDownloadAction.AbstractC2262a<RepresentationKey>(f16084h, 0) { // from class: com.google.android.exoplayer2.source.dash.b.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public RepresentationKey mo21539a(DataInputStream dataInputStream) throws IOException {
            return new RepresentationKey(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2262a
        /* renamed from: a */
        protected DownloadAction mo21540a(Uri uri, boolean z, byte[] bArr, List<RepresentationKey> list) {
            return new DashDownloadAction(uri, z, bArr, list);
        }
    };

    public DashDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<RepresentationKey> list) {
        super(f16084h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public DashDownloader mo21544a(DownloaderConstructorHelper eVar) {
        return new DashDownloader(this.f15625c, this.f15656f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo21542a(DataOutputStream dataOutputStream, RepresentationKey iVar) throws IOException {
        dataOutputStream.writeInt(iVar.f16050a);
        dataOutputStream.writeInt(iVar.f16051b);
        dataOutputStream.writeInt(iVar.f16052c);
    }
}
