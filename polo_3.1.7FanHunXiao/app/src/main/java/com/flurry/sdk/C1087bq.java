package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.bq */
/* loaded from: classes.dex */
public final class C1087bq {

    /* renamed from: a */
    public String f2462a;

    public /* synthetic */ C1087bq(byte b) {
        this();
    }

    public C1087bq() {
    }

    public C1087bq(String str) {
        this.f2462a = str;
    }

    /* renamed from: com.flurry.sdk.bq$a */
    /* loaded from: classes.dex */
    public static class C1088a implements AbstractC1190ds<C1087bq> {
        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ void mo19524a(OutputStream outputStream, C1087bq bqVar) throws IOException {
            C1087bq bqVar2 = bqVar;
            if (outputStream != null && bqVar2 != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.bq.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                };
                dataOutputStream.writeUTF(bqVar2.f2462a);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ C1087bq mo19525a(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.bq.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            C1087bq bqVar = new C1087bq((byte) 0);
            bqVar.f2462a = dataInputStream.readUTF();
            return bqVar;
        }
    }
}
