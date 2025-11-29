package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* loaded from: classes.dex */
public final class bo {

    /* renamed from: a  reason: collision with root package name */
    public String f1677a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f1678b;

    public /* synthetic */ bo(byte b2) {
        this();
    }

    public static String a(String str) {
        return ".yflurrydatasenderblock.".concat(String.valueOf(str));
    }

    public static l<bo> b(String str) {
        return new l<>(b.a().getFileStreamPath(a(str)), ".yflurrydatasenderblock.", 2, new dv<bo>() { // from class: com.flurry.sdk.bo.1
            @Override // com.flurry.sdk.dv
            public final ds<bo> a(int i2) {
                return new a(i2);
            }
        });
    }

    public bo() {
        this.f1677a = null;
        this.f1678b = null;
    }

    public bo(byte[] bArr) {
        this.f1677a = null;
        this.f1678b = null;
        this.f1677a = UUID.randomUUID().toString();
        this.f1678b = bArr;
    }

    /* loaded from: classes.dex */
    public static class a implements ds<bo> {

        /* renamed from: a  reason: collision with root package name */
        public int f1679a;

        public a(int i2) {
            this.f1679a = 1;
            this.f1679a = i2;
        }

        @Override // com.flurry.sdk.ds
        public final /* synthetic */ void a(OutputStream outputStream, bo boVar) throws IOException {
            bo boVar2 = boVar;
            if (outputStream != null && boVar2 != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.bo.a.1
                    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                };
                int length = boVar2.f1678b.length;
                if (this.f1679a == 1) {
                    dataOutputStream.writeShort(length);
                } else {
                    dataOutputStream.writeInt(length);
                }
                dataOutputStream.write(boVar2.f1678b);
                dataOutputStream.writeShort(0);
                dataOutputStream.flush();
            }
        }

        @Override // com.flurry.sdk.ds
        public final /* synthetic */ bo a(InputStream inputStream) throws IOException {
            int i2;
            if (inputStream == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream) { // from class: com.flurry.sdk.bo.a.2
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            bo boVar = new bo((byte) 0);
            if (this.f1679a == 1) {
                i2 = dataInputStream.readShort();
            } else {
                i2 = dataInputStream.readInt();
            }
            if (i2 == 0) {
                return null;
            }
            boVar.f1678b = new byte[i2];
            dataInputStream.readFully(boVar.f1678b);
            dataInputStream.readUnsignedShort();
            return boVar;
        }
    }
}
