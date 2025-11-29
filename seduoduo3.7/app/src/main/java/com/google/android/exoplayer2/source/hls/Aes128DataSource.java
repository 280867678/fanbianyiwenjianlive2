package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class Aes128DataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f17244a;

    /* renamed from: b */
    public final byte[] f17245b;

    /* renamed from: c */
    public final byte[] f17246c;
    @Nullable

    /* renamed from: d */
    public CipherInputStream f17247d;

    public Aes128DataSource(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.f17244a = dataSource;
        this.f17245b = bArr;
        this.f17246c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public final void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f17244a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        if (this.f17247d != null) {
            this.f17247d = null;
            this.f17244a.close();
        }
    }

    /* renamed from: e */
    public Cipher m27616e() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public final Uri getUri() {
        return this.f17244a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        Assertions.m25717a(this.f17247d);
        int read = this.f17247d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public final long mo12514a(DataSpec dataSpec) throws IOException {
        try {
            Cipher e = m27616e();
            try {
                e.init(2, new SecretKeySpec(this.f17245b, "AES"), new IvParameterSpec(this.f17246c));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f17244a, dataSpec);
                this.f17247d = new CipherInputStream(dataSourceInputStream, e);
                dataSourceInputStream.open();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                throw new RuntimeException(e2);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public final Map<String, List<String>> mo12515a() {
        return this.f17244a.mo12515a();
    }
}
