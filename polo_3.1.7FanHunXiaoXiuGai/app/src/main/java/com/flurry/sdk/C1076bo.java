package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* renamed from: com.flurry.sdk.bo */
/* loaded from: classes.dex */
public final class C1076bo {

    /* renamed from: a */
    public String f2449a;

    /* renamed from: b */
    public byte[] f2450b;

    public /* synthetic */ C1076bo(byte b) {
        this();
    }

    /* renamed from: a */
    public static String m19774a(String str) {
        return ".yflurrydatasenderblock.".concat(String.valueOf(str));
    }

    /* renamed from: b */
    public static C1408l<C1076bo> m19773b(String str) {
        return new C1408l<>(C1038b.m19815a().getFileStreamPath(m19774a(str)), ".yflurrydatasenderblock.", 2, new AbstractC1195dv<C1076bo>() { // from class: com.flurry.sdk.bo.1
            @Override // com.flurry.sdk.AbstractC1195dv
            /* renamed from: a */
            public final AbstractC1190ds<C1076bo> mo19523a(int i) {
                return new C1078a(i);
            }
        });
    }

    public C1076bo() {
        this.f2449a = null;
        this.f2450b = null;
    }

    public C1076bo(byte[] bArr) {
        this.f2449a = null;
        this.f2450b = null;
        this.f2449a = UUID.randomUUID().toString();
        this.f2450b = bArr;
    }

    /* renamed from: com.flurry.sdk.bo$a */
    /* loaded from: classes.dex */
    public static class C1078a implements AbstractC1190ds<C1076bo> {

        /* renamed from: a */
        public int f2451a;

        public C1078a(int i) {
            this.f2451a = 1;
            this.f2451a = i;
        }

        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ void mo19524a(OutputStream outputStream, C1076bo boVar) throws IOException {
            C1076bo boVar2 = boVar;
            if (outputStream != null && boVar2 != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.bo.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                };
                int length = boVar2.f2450b.length;
                if (this.f2451a == 1) {
                    dataOutputStream.writeShort(length);
                } else {
                    dataOutputStream.writeInt(length);
                }
                dataOutputStream.write(boVar2.f2450b);
                dataOutputStream.writeShort(0);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.AbstractC1190ds
        /* renamed from: a */
        public final /* synthetic */ C1076bo mo19525a(InputStream inputStream) throws IOException {
            int i;
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.bo.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            C1076bo boVar = new C1076bo((byte) 0);
            if (this.f2451a == 1) {
                i = dataInputStream.readShort();
            } else {
                i = dataInputStream.readInt();
            }
            if (i == 0) {
                return null;
            }
            boVar.f2450b = new byte[i];
            dataInputStream.readFully(boVar.f2450b);
            dataInputStream.readUnsignedShort();
            return boVar;
        }
    }
}
