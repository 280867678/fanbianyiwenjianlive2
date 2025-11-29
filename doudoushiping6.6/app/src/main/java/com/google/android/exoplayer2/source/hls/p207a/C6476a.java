package com.google.android.exoplayer2.source.hls.p207a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.offline.AbstractC6334l;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.hls.playlist.C6515f;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.a.a */
/* loaded from: classes4.dex */
public final class C6476a extends AbstractC6334l<C6515f> {

    /* renamed from: i */
    private static final int f20415i = 0;

    /* renamed from: h */
    private static final String f20414h = "hls";

    /* renamed from: g */
    public static final AbstractC6307b.AbstractC6308a f20413g = new AbstractC6334l.AbstractC6335a<C6515f>(f20414h, 0) { // from class: com.google.android.exoplayer2.source.hls.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public C6515f mo48964a(DataInputStream dataInputStream) throws IOException {
            return new C6515f(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.AbstractC6334l.AbstractC6335a
        /* renamed from: a */
        protected AbstractC6307b mo48965a(Uri uri, boolean z, byte[] bArr, List<C6515f> list) {
            return new C6476a(uri, z, bArr, list);
        }
    };

    public C6476a(Uri uri, boolean z, @AbstractC0209ag byte[] bArr, List<C6515f> list) {
        super(f20414h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6479c mo48969a(C6327f fVar) {
        return new C6479c(this.f19712c, this.f19794f, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48967a(DataOutputStream dataOutputStream, C6515f fVar) throws IOException {
        dataOutputStream.writeInt(fVar.f20714d);
        dataOutputStream.writeInt(fVar.f20715e);
    }
}
