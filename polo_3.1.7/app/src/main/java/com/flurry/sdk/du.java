package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class du<T> implements ds<T> {

    /* renamed from: a  reason: collision with root package name */
    public final String f1944a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1945b;

    /* renamed from: c  reason: collision with root package name */
    public final dv<T> f1946c;

    public du(String str, int i2, dv<T> dvVar) {
        this.f1944a = str;
        this.f1945b = i2;
        this.f1946c = dvVar;
    }

    @Override // com.flurry.sdk.ds
    public final void a(OutputStream outputStream, T t) throws IOException {
        if (outputStream != null && this.f1946c != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.du.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            dataOutputStream.writeUTF(this.f1944a);
            dataOutputStream.writeInt(this.f1945b);
            this.f1946c.a(this.f1945b).a(dataOutputStream, t);
            dataOutputStream.flush();
        }
    }

    @Override // com.flurry.sdk.ds
    public final T a(InputStream inputStream) throws IOException {
        if (inputStream == null || this.f1946c == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.du.2
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        };
        String readUTF = dataInputStream.readUTF();
        if (this.f1944a.equals(readUTF)) {
            return this.f1946c.a(dataInputStream.readInt()).a(dataInputStream);
        }
        throw new IOException("Signature: " + readUTF + " is invalid");
    }
}
