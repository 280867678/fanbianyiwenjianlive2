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
    public final String f15623a;

    /* renamed from: b */
    public final int f15624b;

    /* renamed from: c */
    public final Uri f15625c;

    /* renamed from: d */
    public final boolean f15626d;

    /* renamed from: e */
    public final byte[] f15627e;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract Downloader mo21544a(DownloaderConstructorHelper eVar);

    /* renamed from: a */
    protected abstract void mo22315a(DataOutputStream dataOutputStream) throws IOException;

    /* compiled from: DownloadAction.java */
    /* renamed from: com.google.android.exoplayer2.offline.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2256a {

        /* renamed from: a */
        public final String f15628a;

        /* renamed from: b */
        public final int f15629b;

        /* renamed from: a */
        public abstract DownloadAction mo22314a(int i, DataInputStream dataInputStream) throws IOException;

        public AbstractC2256a(String str, int i) {
            this.f15628a = str;
            this.f15629b = i;
        }
    }

    /* renamed from: a */
    public static DownloadAction m22327a(AbstractC2256a[] aVarArr, InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String readUTF = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        for (AbstractC2256a aVar : aVarArr) {
            if (readUTF.equals(aVar.f15628a) && aVar.f15629b >= readInt) {
                return aVar.mo22314a(readInt, dataInputStream);
            }
        }
        throw new DownloadException("No deserializer found for:" + readUTF + ", " + readInt);
    }

    /* renamed from: a */
    public static void m22328a(DownloadAction bVar, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(bVar.f15623a);
        dataOutputStream.writeInt(bVar.f15624b);
        bVar.mo22315a(dataOutputStream);
        dataOutputStream.flush();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DownloadAction(String str, int i, Uri uri, boolean z, @Nullable byte[] bArr) {
        this.f15623a = str;
        this.f15624b = i;
        this.f15625c = uri;
        this.f15626d = z;
        this.f15627e = bArr == null ? new byte[0] : bArr;
    }

    /* renamed from: a */
    public final byte[] m22329a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m22328a(this, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public boolean mo22319a(DownloadAction bVar) {
        return this.f15625c.equals(bVar.f15625c);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadAction bVar = (DownloadAction) obj;
        return this.f15623a.equals(bVar.f15623a) && this.f15624b == bVar.f15624b && this.f15625c.equals(bVar.f15625c) && this.f15626d == bVar.f15626d && Arrays.equals(this.f15627e, bVar.f15627e);
    }

    public int hashCode() {
        return (((this.f15625c.hashCode() * 31) + (this.f15626d ? 1 : 0)) * 31) + Arrays.hashCode(this.f15627e);
    }
}
