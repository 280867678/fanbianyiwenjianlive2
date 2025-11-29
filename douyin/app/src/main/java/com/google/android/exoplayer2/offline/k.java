package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: SegmentDownloadAction.java */
/* loaded from: classes.dex */
public abstract class k<K extends Comparable<K>> extends b {
    public final List<K> f;

    /* compiled from: SegmentDownloadAction.java */
    /* loaded from: classes.dex */
    protected static abstract class a<K> extends b.a {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.google.android.exoplayer2.offline.b.a
        public final b a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            int readInt = dataInputStream.readInt();
            List<K> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < readInt; i2++) {
                arrayList.add(a(dataInputStream));
            }
            return a(parse, readBoolean, bArr, arrayList);
        }

        protected abstract b a(Uri uri, boolean z, byte[] bArr, List<K> list);

        protected abstract K a(DataInputStream dataInputStream) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public k(String str, int i, Uri uri, boolean z, @Nullable byte[] bArr, List<K> list) {
        super(str, i, uri, z, bArr);
        if (z) {
            com.google.android.exoplayer2.util.a.a(list.isEmpty());
            this.f = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f = Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.offline.b
    public final void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f5010c.toString());
        dataOutputStream.writeBoolean(this.f5011d);
        dataOutputStream.writeInt(this.e.length);
        dataOutputStream.write(this.e);
        dataOutputStream.writeInt(this.f.size());
        for (int i = 0; i < this.f.size(); i++) {
            a(dataOutputStream, (DataOutputStream) this.f.get(i));
        }
    }

    protected abstract void a(DataOutputStream dataOutputStream, K k) throws IOException;

    @Override // com.google.android.exoplayer2.offline.b
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return this.f.equals(((k) obj).f);
    }

    @Override // com.google.android.exoplayer2.offline.b
    public int hashCode() {
        return (super.hashCode() * 31) + this.f.hashCode();
    }
}
