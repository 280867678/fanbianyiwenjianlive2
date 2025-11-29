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

/* compiled from: DownloadAction.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f5008a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5009b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f5010c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5011d;
    public final byte[] e;

    /* compiled from: DownloadAction.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f5012a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5013b;

        public a(String str, int i) {
            this.f5012a = str;
            this.f5013b = i;
        }

        public abstract b a(int i, DataInputStream dataInputStream) throws IOException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(String str, int i, Uri uri, boolean z, @Nullable byte[] bArr) {
        this.f5008a = str;
        this.f5009b = i;
        this.f5010c = uri;
        this.f5011d = z;
        this.e = bArr == null ? new byte[0] : bArr;
    }

    public static b a(a[] aVarArr, InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        String readUTF = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        for (a aVar : aVarArr) {
            if (readUTF.equals(aVar.f5012a) && aVar.f5013b >= readInt) {
                return aVar.a(readInt, dataInputStream);
            }
        }
        throw new DownloadException("No deserializer found for:" + readUTF + ", " + readInt);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract d a(e eVar);

    protected abstract void a(DataOutputStream dataOutputStream) throws IOException;

    public boolean equals(@Nullable Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5008a.equals(bVar.f5008a) && this.f5009b == bVar.f5009b && this.f5010c.equals(bVar.f5010c) && this.f5011d == bVar.f5011d && Arrays.equals(this.e, bVar.e);
    }

    public int hashCode() {
        return (((this.f5010c.hashCode() * 31) + (this.f5011d ? 1 : 0)) * 31) + Arrays.hashCode(this.e);
    }

    public static void a(b bVar, OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(bVar.f5008a);
        dataOutputStream.writeInt(bVar.f5009b);
        bVar.a(dataOutputStream);
        dataOutputStream.flush();
    }

    public final byte[] a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a(this, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException();
        }
    }

    public boolean a(b bVar) {
        return this.f5010c.equals(bVar.f5010c);
    }
}
