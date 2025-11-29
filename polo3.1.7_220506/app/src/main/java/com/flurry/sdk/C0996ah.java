package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.ah */
/* loaded from: classes.dex */
public final class C0996ah {

    /* renamed from: a */
    public final boolean f2218a;

    /* renamed from: b */
    public final byte[] f2219b;

    /* renamed from: c */
    public final byte[] f2220c;

    /* renamed from: d */
    public final int f2221d;

    public C0996ah(byte[] bArr, byte[] bArr2, boolean z, int i) {
        this.f2219b = bArr2;
        this.f2220c = bArr;
        this.f2218a = z;
        this.f2221d = i;
    }

    /* renamed from: com.flurry.sdk.ah$a */
    /* loaded from: classes.dex */
    public static class C0997a implements AbstractC1190ds<C0996ah> {
        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ void mo19524a(OutputStream outputStream, C0996ah ahVar) throws IOException {
            C0996ah ahVar2 = ahVar;
            if (outputStream != null && ahVar2 != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.ah.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                };
                dataOutputStream.writeBoolean(ahVar2.f2218a);
                byte[] bArr = ahVar2.f2219b;
                if (bArr == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(bArr.length);
                    dataOutputStream.write(ahVar2.f2219b);
                }
                byte[] bArr2 = ahVar2.f2220c;
                if (bArr2 == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(bArr2.length);
                    dataOutputStream.write(ahVar2.f2220c);
                }
                dataOutputStream.writeInt(ahVar2.f2221d);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ C0996ah mo19525a(InputStream inputStream) throws IOException {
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
            return new C0996ah(bArr2, bArr, readBoolean, dataInputStream.readInt());
        }
    }
}
