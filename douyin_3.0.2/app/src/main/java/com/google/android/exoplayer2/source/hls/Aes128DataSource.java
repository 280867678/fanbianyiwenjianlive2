package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.source.hls.a */
/* loaded from: classes.dex */
final class Aes128DataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f16260a;

    /* renamed from: b */
    private final byte[] f16261b;

    /* renamed from: c */
    private final byte[] f16262c;

    /* renamed from: d */
    private CipherInputStream f16263d;

    public Aes128DataSource(DataSource hVar, byte[] bArr, byte[] bArr2) {
        this.f16260a = hVar;
        this.f16261b = bArr;
        this.f16262c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                instance.init(2, new SecretKeySpec(this.f16261b, "AES"), new IvParameterSpec(this.f16262c));
                DataSourceInputStream iVar = new DataSourceInputStream(this.f16260a, dataSpec);
                this.f16263d = new CipherInputStream(iVar, instance);
                iVar.m20476b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        if (this.f16263d != null) {
            this.f16263d = null;
            this.f16260a.mo9038a();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        Assertions.m20400b(this.f16263d != null);
        int read = this.f16263d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f16260a.mo9033b();
    }
}
