package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.offline.h */
/* loaded from: classes.dex */
public final class ProgressiveDownloadAction extends DownloadAction {

    /* renamed from: i */
    private static final int f15645i = 0;
    @Nullable

    /* renamed from: g */
    public final String f15646g;

    /* renamed from: h */
    private static final String f15644h = "progressive";

    /* renamed from: f */
    public static final DownloadAction.AbstractC2256a f15643f = new DownloadAction.AbstractC2256a(f15644h, 0) { // from class: com.google.android.exoplayer2.offline.h.1
        /* renamed from: b */
        public ProgressiveDownloadAction mo22314a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            return new ProgressiveDownloadAction(parse, readBoolean, bArr, dataInputStream.readBoolean() ? dataInputStream.readUTF() : null);
        }
    };

    public ProgressiveDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, @Nullable String str) {
        super(f15644h, 0, uri, z, bArr);
        this.f15646g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public ProgressiveDownloader mo21544a(DownloaderConstructorHelper eVar) {
        return new ProgressiveDownloader(this.f15625c, this.f15646g, eVar);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    /* renamed from: a */
    protected void mo22315a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f15625c.toString());
        dataOutputStream.writeBoolean(this.f15626d);
        dataOutputStream.writeInt(this.f15627e.length);
        dataOutputStream.write(this.f15627e);
        boolean z = this.f15646g != null;
        dataOutputStream.writeBoolean(z);
        if (z) {
            dataOutputStream.writeUTF(this.f15646g);
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    /* renamed from: a */
    public boolean mo22319a(DownloadAction bVar) {
        return (bVar instanceof ProgressiveDownloadAction) && m22318b().equals(((ProgressiveDownloadAction) bVar).m22318b());
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return C2493ab.m20370a((Object) this.f15646g, (Object) ((ProgressiveDownloadAction) obj).f15646g);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f15646g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: b */
    private String m22318b() {
        String str = this.f15646g;
        return str != null ? str : CacheUtil.m20600a(this.f15625c);
    }
}
