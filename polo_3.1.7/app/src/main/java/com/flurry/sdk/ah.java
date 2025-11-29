package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class ah {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1459a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f1460b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f1461c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1462d;

    public ah(byte[] bArr, byte[] bArr2, boolean z, int i2) {
        this.f1460b = bArr2;
        this.f1461c = bArr;
        this.f1459a = z;
        this.f1462d = i2;
    }

    /* loaded from: classes.dex */
    public static class a implements ds<ah> {
        @Override // com.flurry.sdk.ds
        public final /* synthetic */ void a(OutputStream outputStream, ah ahVar) throws IOException {
            ah ahVar2 = ahVar;
            if (outputStream != null && ahVar2 != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ah.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                };
                dataOutputStream.writeBoolean(ahVar2.f1459a);
                byte[] bArr = ahVar2.f1460b;
                if (bArr == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(bArr.length);
                    dataOutputStream.write(ahVar2.f1460b);
                }
                byte[] bArr2 = ahVar2.f1461c;
                if (bArr2 == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(bArr2.length);
                    dataOutputStream.write(ahVar2.f1461c);
                }
                dataOutputStream.writeInt(ahVar2.f1462d);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.ds
        public final /* synthetic */ ah a(InputStream inputStream) throws IOException {
            byte[] bArr;
            byte[] bArr2 = null;
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.ah.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            boolean readBoolean = dataInputStream.readBoolean();
            int readInt = dataInputStream.readInt();
            if (readInt > 0) {
                bArr = new byte[readInt];
                dataInputStream.read(bArr, 0, readInt);
            } else {
                bArr = null;
            }
            int readInt2 = dataInputStream.readInt();
            if (readInt2 > 0) {
                bArr2 = new byte[readInt2];
                dataInputStream.read(bArr2, 0, readInt2);
            }
            return new ah(bArr2, bArr, readBoolean, dataInputStream.readInt());
        }
    }
}
