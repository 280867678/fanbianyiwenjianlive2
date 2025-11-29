package com.google.android.exoplayer2.source.dash.p206b;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.offline.AbstractC6334l;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.dash.p205a.C6418i;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.b.a */
/* loaded from: classes4.dex */
public final class C6430a extends AbstractC6334l<C6418i> {

    /* renamed from: i */
    private static final int f20204i = 0;

    /* renamed from: h */
    private static final String f20203h = "dash";

    /* renamed from: g */
    public static final AbstractC6307b.AbstractC6308a f20202g = new AbstractC6334l.AbstractC6335a<C6418i>(f20203h, 0) { // from class: com.google.android.exoplayer2.source.dash.b.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public C6418i mo48964a(DataInputStream dataInputStream) throws IOException {
            return new C6418i(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
        }

        @Override // com.google.android.exoplayer2.offline.AbstractC6334l.AbstractC6335a
        /* renamed from: a */
        protected AbstractC6307b mo48965a(Uri uri, boolean z, byte[] bArr, List<C6418i> list) {
            return new C6430a(uri, z, bArr, list);
        }
    };

    public C6430a(Uri uri, boolean z, @AbstractC0209ag byte[] bArr, List<C6418i> list) {
        super(f20203h, 0, uri, z, bArr, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6433c mo48969a(C6327f fVar) {
        return new C6433c(this.f19712c, this.f19794f, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48967a(DataOutputStream dataOutputStream, C6418i iVar) throws IOException {
        dataOutputStream.writeInt(iVar.f20169a);
        dataOutputStream.writeInt(iVar.f20170b);
        dataOutputStream.writeInt(iVar.f20171c);
    }
}
