package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.util.C6808a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.l */
/* loaded from: classes4.dex */
public abstract class AbstractC6334l<K extends Comparable<K>> extends AbstractC6307b {

    /* renamed from: f */
    public final List<K> f19794f;

    /* renamed from: a */
    protected abstract void mo48967a(DataOutputStream dataOutputStream, K k) throws IOException;

    /* renamed from: com.google.android.exoplayer2.offline.l$a */
    /* loaded from: classes4.dex */
    protected static abstract class AbstractC6335a<K> extends AbstractC6307b.AbstractC6308a {
        /* renamed from: a */
        protected abstract AbstractC6307b mo48965a(Uri uri, boolean z, byte[] bArr, List<K> list);

        /* renamed from: a */
        protected abstract K mo48964a(DataInputStream dataInputStream) throws IOException;

        public AbstractC6335a(String str, int i) {
            super(str, i);
        }

        @Override // com.google.android.exoplayer2.offline.AbstractC6307b.AbstractC6308a
        /* renamed from: a */
        public final AbstractC6307b mo49734a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            int readInt = dataInputStream.readInt();
            List<K> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < readInt; i2++) {
                arrayList.add(mo48964a(dataInputStream));
            }
            return mo48965a(parse, readBoolean, bArr, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6334l(String str, int i, Uri uri, boolean z, @AbstractC0209ag byte[] bArr, List<K> list) {
        super(str, i, uri, z, bArr);
        if (z) {
            C6808a.m47824a(list.isEmpty());
            this.f19794f = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f19794f = Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    /* renamed from: a */
    public final void mo49735a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f19712c.toString());
        dataOutputStream.writeBoolean(this.f19713d);
        dataOutputStream.writeInt(this.f19714e.length);
        dataOutputStream.write(this.f19714e);
        dataOutputStream.writeInt(this.f19794f.size());
        for (int i = 0; i < this.f19794f.size(); i++) {
            mo48967a(dataOutputStream, (DataOutputStream) this.f19794f.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return this.f19794f.equals(((AbstractC6334l) obj).f19794f);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6307b
    public int hashCode() {
        return (super.hashCode() * 31) + this.f19794f.hashCode();
    }
}
