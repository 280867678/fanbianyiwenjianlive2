package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.i;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Aes128DataSource.java */
/* loaded from: classes.dex */
final class a implements h {

    /* renamed from: b  reason: collision with root package name */
    private final h f5223b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5224c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f5225d;
    private CipherInputStream e;

    public a(h hVar, byte[] bArr, byte[] bArr2) {
        this.f5223b = hVar;
        this.f5224c = bArr;
        this.f5225d = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                instance.init(2, new SecretKeySpec(this.f5224c, "AES"), new IvParameterSpec(this.f5225d));
                i iVar = new i(this.f5223b, dataSpec);
                this.e = new CipherInputStream(iVar, instance);
                iVar.R();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5223b.c();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        if (this.e != null) {
            this.e = null;
            this.f5223b.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        com.google.android.exoplayer2.util.a.b(this.e != null);
        int read = this.e.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
