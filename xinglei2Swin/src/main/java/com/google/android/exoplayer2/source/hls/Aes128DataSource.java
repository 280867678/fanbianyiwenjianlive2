package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class Aes128DataSource implements DataSource {
    private CipherInputStream cipherInputStream;
    private final byte[] encryptionIv;
    private final byte[] encryptionKey;
    private final DataSource upstream;

    public Aes128DataSource(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.upstream = dataSource;
        this.encryptionKey = bArr;
        this.encryptionIv = bArr2;
    }

    public long open(DataSpec dataSpec) throws IOException {
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                instance.init(2, new SecretKeySpec(this.encryptionKey, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(this.encryptionIv));
                InputStream dataSourceInputStream = new DataSourceInputStream(this.upstream, dataSpec);
                this.cipherInputStream = new CipherInputStream(dataSourceInputStream, instance);
                dataSourceInputStream.open();
                return -1;
            } catch (InvalidKeyException e) {
                dataSpec = e;
                throw new RuntimeException(dataSpec);
            } catch (InvalidAlgorithmParameterException e2) {
                dataSpec = e2;
                throw new RuntimeException(dataSpec);
            }
        } catch (NoSuchAlgorithmException e3) {
            dataSpec = e3;
            throw new RuntimeException(dataSpec);
        } catch (NoSuchPaddingException e4) {
            dataSpec = e4;
            throw new RuntimeException(dataSpec);
        }
    }

    public void close() throws IOException {
        if (this.cipherInputStream != null) {
            this.cipherInputStream = null;
            this.upstream.close();
        }
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        Assertions.checkState(this.cipherInputStream != null);
        bArr = this.cipherInputStream.read(bArr, i, i2);
        return bArr < null ? -1 : bArr;
    }

    public Uri getUri() {
        return this.upstream.getUri();
    }
}
