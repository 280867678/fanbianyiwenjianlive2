package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.util.Assertions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.k */
/* loaded from: classes.dex */
public abstract class SegmentDownloadAction<K extends Comparable<K>> extends DownloadAction {

    /* renamed from: f */
    public final List<K> f17682f;

    /* renamed from: a */
    protected abstract void mo24127a(DataOutputStream dataOutputStream, K k) throws IOException;

    /* compiled from: SegmentDownloadAction.java */
    /* renamed from: com.google.android.exoplayer2.offline.k$a */
    /* loaded from: classes.dex */
    protected static abstract class AbstractC2624a<K> extends DownloadAction.AbstractC2618a {
        /* renamed from: a */
        protected abstract DownloadAction mo24125a(Uri uri, boolean z, byte[] bArr, List<K> list);

        /* renamed from: a */
        protected abstract K mo24124a(DataInputStream dataInputStream) throws IOException;

        public AbstractC2624a(String str, int i) {
            super(str, i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadAction.AbstractC2618a
        /* renamed from: a */
        public final DownloadAction mo24899a(int i, DataInputStream dataInputStream) throws IOException {
            Uri parse = Uri.parse(dataInputStream.readUTF());
            boolean readBoolean = dataInputStream.readBoolean();
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.readFully(bArr);
            int readInt = dataInputStream.readInt();
            List<K> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < readInt; i2++) {
                arrayList.add(mo24124a(dataInputStream));
            }
            return mo24125a(parse, readBoolean, bArr, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SegmentDownloadAction(String str, int i, Uri uri, boolean z, @Nullable byte[] bArr, List<K> list) {
        super(str, i, uri, z, bArr);
        if (z) {
            Assertions.m22987a(list.isEmpty());
            this.f17682f = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f17682f = Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    /* renamed from: a */
    public final void mo24900a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeUTF(this.f17651c.toString());
        dataOutputStream.writeBoolean(this.f17652d);
        dataOutputStream.writeInt(this.f17653e.length);
        dataOutputStream.write(this.f17653e);
        dataOutputStream.writeInt(this.f17682f.size());
        for (int i = 0; i < this.f17682f.size(); i++) {
            mo24127a(dataOutputStream, (DataOutputStream) this.f17682f.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        return this.f17682f.equals(((SegmentDownloadAction) obj).f17682f);
    }

    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public int hashCode() {
        return (super.hashCode() * 31) + this.f17682f.hashCode();
    }
}
