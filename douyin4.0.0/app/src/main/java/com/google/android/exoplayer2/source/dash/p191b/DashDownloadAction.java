package com.google.android.exoplayer2.source.dash.p191b;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.dash.p190a.RepresentationKey;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.b.a */
/* loaded from: classes.dex */
public final class DashDownloadAction extends SegmentDownloadAction<RepresentationKey> {

    /* renamed from: i */
    private static final int f18111i = 0;

    /* renamed from: h */
    private static final String f18110h = "dash";

    /* renamed from: g */
    public static final DownloadAction.AbstractC2618a f18109g = new SegmentDownloadAction.AbstractC2624a<RepresentationKey>(f18110h, 0) { // from class: com.google.android.exoplayer2.source.dash.b.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public RepresentationKey mo24124a(DataInputStream dataInputStream) throws IOException {
            return new RepresentationKey(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.AbstractC2624a
        /* renamed from: a */
        protected DownloadAction mo24125a(Uri uri, boolean z, byte[] bArr, List<RepresentationKey> list) {
            return new DashDownloadAction(uri, z, bArr, list);
        }
    };

    public DashDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, List<RepresentationKey> list) {
        super(f18110h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public DashDownloader mo24129a(DownloaderConstructorHelper eVar) {
        return new DashDownloader(this.f17651c, this.f17682f, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo24127a(DataOutputStream dataOutputStream, RepresentationKey iVar) throws IOException {
        dataOutputStream.writeInt(iVar.f18076a);
        dataOutputStream.writeInt(iVar.f18077b);
        dataOutputStream.writeInt(iVar.f18078c);
    }
}
