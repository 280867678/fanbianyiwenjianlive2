package com.google.android.exoplayer2.source.smoothstreaming.p208a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.offline.AbstractC6334l;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6567c;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.a.a */
/* loaded from: classes4.dex */
public final class C6545a extends AbstractC6334l<C6567c> {

    /* renamed from: i */
    private static final int f20824i = 0;

    /* renamed from: h */
    private static final String f20823h = "ss";

    /* renamed from: g */
    public static final AbstractC6307b.AbstractC6308a f20822g = new AbstractC6334l.AbstractC6335a<C6567c>(f20823h, 0) { // from class: com.google.android.exoplayer2.source.smoothstreaming.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public C6567c mo48964a(DataInputStream dataInputStream) throws IOException {
            return new C6567c(dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.AbstractC6334l.AbstractC6335a
        /* renamed from: a */
        protected AbstractC6307b mo48965a(Uri uri, boolean z, byte[] bArr, List<C6567c> list) {
            return new C6545a(uri, z, bArr, list);
        }
    };

    public C6545a(Uri uri, boolean z, @AbstractC0209ag byte[] bArr, List<C6567c> list) {
        super(f20823h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6548c mo48969a(C6327f fVar) {
        return new C6548c(this.f19712c, this.f19794f, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48967a(DataOutputStream dataOutputStream, C6567c cVar) throws IOException {
        dataOutputStream.writeInt(cVar.f20984a);
        dataOutputStream.writeInt(cVar.f20985b);
    }
}
