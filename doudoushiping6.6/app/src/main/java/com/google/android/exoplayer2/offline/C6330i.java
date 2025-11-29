package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.upstream.cache.C6762f;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.offline.i */
/* loaded from: classes4.dex */
public final class C6330i extends AbstractC6307b {

    /* renamed from: i */
    private static final int f19783i = 0;
    @AbstractC0209ag

    /* renamed from: g */
    public final String f19784g;

    /* renamed from: h */
    private static final String f19782h = "progressive";

    /* renamed from: f */
    public static final AbstractC6307b.AbstractC6308a f19781f = new AbstractC6307b.AbstractC6308a(f19782h, 0) { // from class: com.google.android.exoplayer2.offline.i.1
        /* renamed from: b */
        public C6330i mo49734a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            return new C6330i(parse, readBoolean, bArr, dataInputStream.readBoolean() ? dataInputStream.readUTF() : null);
        }
    };

    public C6330i(Uri uri, boolean z, @AbstractC0209ag byte[] bArr, @AbstractC0209ag String str) {
        super(f19782h, 0, uri, z, bArr);
        this.f19784g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6333k mo48969a(C6327f fVar) {
        return new C6333k(this.f19712c, this.f19784g, fVar);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    /* renamed from: a */
    protected void mo49735a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f19712c.toString());
        dataOutputStream.writeBoolean(this.f19713d);
        dataOutputStream.writeInt(this.f19714e.length);
        dataOutputStream.write(this.f19714e);
        boolean z = this.f19784g != null;
        dataOutputStream.writeBoolean(z);
        if (z) {
            dataOutputStream.writeUTF(this.f19784g);
        }
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    /* renamed from: a */
    public boolean mo49739a(AbstractC6307b bVar) {
        return (bVar instanceof C6330i) && m49738b().equals(((C6330i) bVar).m49738b());
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return C6812ad.m47778a((Object) this.f19784g, (Object) ((C6330i) obj).f19784g);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f19784g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: b */
    private String m49738b() {
        String str = this.f19784g;
        return str != null ? str : C6762f.m48031a(this.f19712c);
    }
}
