package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.offline.b */
/* loaded from: classes.dex */
public abstract class DownloadAction {

    /* renamed from: a */
    public final String f17649a;

    /* renamed from: b */
    public final int f17650b;

    /* renamed from: c */
    public final Uri f17651c;

    /* renamed from: d */
    public final boolean f17652d;

    /* renamed from: e */
    public final byte[] f17653e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract Downloader mo24129a(DownloaderConstructorHelper eVar);

    /* renamed from: a */
    protected abstract void mo24900a(DataOutputStream dataOutputStream) throws IOException;

    /* compiled from: DownloadAction.java */
    /* renamed from: com.google.android.exoplayer2.offline.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2618a {

        /* renamed from: a */
        public final String f17654a;

        /* renamed from: b */
        public final int f17655b;

        /* renamed from: a */
        public abstract DownloadAction mo24899a(int i, DataInputStream dataInputStream) throws IOException;

        public AbstractC2618a(String str, int i) {
            this.f17654a = str;
            this.f17655b = i;
        }
    }

    /* renamed from: a */
    public static DownloadAction m24912a(AbstractC2618a[] aVarArr, InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String readUTF = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        for (AbstractC2618a aVar : aVarArr) {
            if (readUTF.equals(aVar.f17654a) && aVar.f17655b >= readInt) {
                return aVar.mo24899a(readInt, dataInputStream);
            }
        }
        throw new DownloadException("No deserializer found for:" + readUTF + ", " + readInt);
    }

    /* renamed from: a */
    public static void m24913a(DownloadAction bVar, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(bVar.f17649a);
        dataOutputStream.writeInt(bVar.f17650b);
        bVar.mo24900a(dataOutputStream);
        dataOutputStream.flush();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DownloadAction(String str, int i, Uri uri, boolean z, @Nullable byte[] bArr) {
        this.f17649a = str;
        this.f17650b = i;
        this.f17651c = uri;
        this.f17652d = z;
        this.f17653e = bArr == null ? new byte[0] : bArr;
    }

    /* renamed from: a */
    public final byte[] m24914a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m24913a(this, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public boolean mo24904a(DownloadAction bVar) {
        return this.f17651c.equals(bVar.f17651c);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadAction bVar = (DownloadAction) obj;
        return this.f17649a.equals(bVar.f17649a) && this.f17650b == bVar.f17650b && this.f17651c.equals(bVar.f17651c) && this.f17652d == bVar.f17652d && Arrays.equals(this.f17653e, bVar.f17653e);
    }

    public int hashCode() {
        return (((this.f17651c.hashCode() * 31) + (this.f17652d ? 1 : 0)) * 31) + Arrays.hashCode(this.f17653e);
    }
}
