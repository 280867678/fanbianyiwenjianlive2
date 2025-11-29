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
    private final DataSource f18286a;

    /* renamed from: b */
    private final byte[] f18287b;

    /* renamed from: c */
    private final byte[] f18288c;

    /* renamed from: d */
    private CipherInputStream f18289d;

    public Aes128DataSource(DataSource hVar, byte[] bArr, byte[] bArr2) {
        this.f18286a = hVar;
        this.f18287b = bArr;
        this.f18288c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                instance.init(2, new SecretKeySpec(this.f18287b, "AES"), new IvParameterSpec(this.f18288c));
                DataSourceInputStream iVar = new DataSourceInputStream(this.f18286a, dataSpec);
                this.f18289d = new CipherInputStream(iVar, instance);
                iVar.m23061b();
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
    public void mo11335a() throws IOException {
        if (this.f18289d != null) {
            this.f18289d = null;
            this.f18286a.mo11335a();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        Assertions.m22985b(this.f18289d != null);
        int read = this.f18289d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f18286a.mo11330b();
    }
}
