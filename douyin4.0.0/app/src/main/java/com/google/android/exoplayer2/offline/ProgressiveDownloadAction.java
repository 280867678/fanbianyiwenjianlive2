package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.offline.h */
/* loaded from: classes.dex */
public final class ProgressiveDownloadAction extends DownloadAction {

    /* renamed from: i */
    private static final int f17671i = 0;
    @Nullable

    /* renamed from: g */
    public final String f17672g;

    /* renamed from: h */
    private static final String f17670h = "progressive";

    /* renamed from: f */
    public static final DownloadAction.AbstractC2618a f17669f = new DownloadAction.AbstractC2618a(f17670h, 0) { // from class: com.google.android.exoplayer2.offline.h.1
        /* renamed from: b */
        public ProgressiveDownloadAction mo24899a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            return new ProgressiveDownloadAction(parse, readBoolean, bArr, dataInputStream.readBoolean() ? dataInputStream.readUTF() : null);
        }
    };

    public ProgressiveDownloadAction(Uri uri, boolean z, @Nullable byte[] bArr, @Nullable String str) {
        super(f17670h, 0, uri, z, bArr);
        this.f17672g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public ProgressiveDownloader mo24129a(DownloaderConstructorHelper eVar) {
        return new ProgressiveDownloader(this.f17651c, this.f17672g, eVar);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    /* renamed from: a */
    protected void mo24900a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f17651c.toString());
        dataOutputStream.writeBoolean(this.f17652d);
        dataOutputStream.writeInt(this.f17653e.length);
        dataOutputStream.write(this.f17653e);
        boolean z = this.f17672g != null;
        dataOutputStream.writeBoolean(z);
        if (z) {
            dataOutputStream.writeUTF(this.f17672g);
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    /* renamed from: a */
    public boolean mo24904a(DownloadAction bVar) {
        return (bVar instanceof ProgressiveDownloadAction) && m24903b().equals(((ProgressiveDownloadAction) bVar).m24903b());
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return C2855ab.m22955a((Object) this.f17672g, (Object) ((ProgressiveDownloadAction) obj).f17672g);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f17672g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: b */
    private String m24903b() {
        String str = this.f17672g;
        return str != null ? str : CacheUtil.m23185a(this.f17651c);
    }
}
