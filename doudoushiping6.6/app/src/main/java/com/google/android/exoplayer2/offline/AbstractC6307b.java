package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.offline.b */
/* loaded from: classes4.dex */
public abstract class AbstractC6307b {

    /* renamed from: a */
    public final String f19710a;

    /* renamed from: b */
    public final int f19711b;

    /* renamed from: c */
    public final Uri f19712c;

    /* renamed from: d */
    public final boolean f19713d;

    /* renamed from: e */
    public final byte[] f19714e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract AbstractC6326e mo48969a(C6327f fVar);

    /* renamed from: a */
    protected abstract void mo49735a(DataOutputStream dataOutputStream) throws IOException;

    /* renamed from: com.google.android.exoplayer2.offline.b$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC6308a {

        /* renamed from: a */
        public final String f19715a;

        /* renamed from: b */
        public final int f19716b;

        /* renamed from: a */
        public abstract AbstractC6307b mo49734a(int i, DataInputStream dataInputStream) throws IOException;

        public AbstractC6308a(String str, int i) {
            this.f19715a = str;
            this.f19716b = i;
        }
    }

    /* renamed from: a */
    public static AbstractC6307b m49813a(AbstractC6308a[] aVarArr, InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String readUTF = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        for (AbstractC6308a aVar : aVarArr) {
            if (readUTF.equals(aVar.f19715a) && aVar.f19716b >= readInt) {
                return aVar.mo49734a(readInt, dataInputStream);
            }
        }
        throw new DownloadException("No deserializer found for:" + readUTF + ", " + readInt);
    }

    /* renamed from: a */
    public static void m49814a(AbstractC6307b bVar, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(bVar.f19710a);
        dataOutputStream.writeInt(bVar.f19711b);
        bVar.mo49735a(dataOutputStream);
        dataOutputStream.flush();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6307b(String str, int i, Uri uri, boolean z, @AbstractC0209ag byte[] bArr) {
        this.f19710a = str;
        this.f19711b = i;
        this.f19712c = uri;
        this.f19713d = z;
        this.f19714e = bArr == null ? new byte[0] : bArr;
    }

    /* renamed from: a */
    public final byte[] m49815a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m49814a(this, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public boolean mo49739a(AbstractC6307b bVar) {
        return this.f19712c.equals(bVar.f19712c);
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC6307b bVar = (AbstractC6307b) obj;
        return this.f19710a.equals(bVar.f19710a) && this.f19711b == bVar.f19711b && this.f19712c.equals(bVar.f19712c) && this.f19713d == bVar.f19713d && Arrays.equals(this.f19714e, bVar.f19714e);
    }

    public int hashCode() {
        return (((this.f19712c.hashCode() * 31) + (this.f19713d ? 1 : 0)) * 31) + Arrays.hashCode(this.f19714e);
    }
}
