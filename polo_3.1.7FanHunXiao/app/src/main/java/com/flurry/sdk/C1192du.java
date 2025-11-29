package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.du */
/* loaded from: classes.dex */
public final class C1192du<T> implements AbstractC1190ds<T> {

    /* renamed from: a */
    public final String f2745a;

    /* renamed from: b */
    public final int f2746b;

    /* renamed from: c */
    public final AbstractC1195dv<T> f2747c;

    public C1192du(String str, int i, AbstractC1195dv<T> dvVar) {
        this.f2745a = str;
        this.f2746b = i;
        this.f2747c = dvVar;
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final void mo19524a(OutputStream outputStream, T t) throws IOException {
        if (outputStream != null && this.f2747c != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.du.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            dataOutputStream.writeUTF(this.f2745a);
            dataOutputStream.writeInt(this.f2746b);
            this.f2747c.mo19523a(this.f2746b).mo19524a(dataOutputStream, t);
            dataOutputStream.flush();
        }
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final T mo19525a(InputStream inputStream) throws IOException {
        if (inputStream == null || this.f2747c == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.du.2
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        };
        String readUTF = dataInputStream.readUTF();
        if (this.f2745a.equals(readUTF)) {
            return this.f2747c.mo19523a(dataInputStream.readInt()).mo19525a(dataInputStream);
        }
        throw new IOException("Signature: " + readUTF + " is invalid");
    }
}
