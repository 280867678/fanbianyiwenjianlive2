package io.rx_cache2.internal.encrypt;

import com.amazonaws.services.p025s3.internal.crypto.JceEncryptionConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes11.dex */
public final class BuiltInEncryptor implements Encryptor {
    private static final int FILE_BUF = 1024;
    private static final int KEY_LENGTH = 128;
    private Cipher decryptCipher;
    private Cipher encryptCipher;

    @Override // io.rx_cache2.internal.encrypt.Encryptor
    public void encrypt(String str, File file, File file2) {
        initCiphers(str);
        try {
            write(new CipherInputStream(new FileInputStream(file), this.encryptCipher), new FileOutputStream(file2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // io.rx_cache2.internal.encrypt.Encryptor
    public void decrypt(String str, File file, File file2) {
        initCiphers(str);
        try {
            write(new FileInputStream(file), new CipherOutputStream(new FileOutputStream(file2), this.decryptCipher));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initCiphers(String str) {
        try {
            SecretKeySpec generateSecretKey = generateSecretKey(str);
            this.encryptCipher = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
            this.encryptCipher.init(1, generateSecretKey);
            this.decryptCipher = Cipher.getInstance(JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
            this.decryptCipher.init(2, generateSecretKey);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private SecretKeySpec generateSecretKey(String str) throws Exception {
        SecureRandom instance = SecureRandom.getInstance("SHA1PRNG");
        instance.setSeed(str.getBytes("UTF-8"));
        KeyGenerator instance2 = KeyGenerator.getInstance(JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
        instance2.init(128, instance);
        return new SecretKeySpec(instance2.generateKey().getEncoded(), JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
    }

    private void write(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    try {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            outputStream.write(bArr, 0, read);
                        } else {
                            inputStream.close();
                            outputStream.flush();
                            outputStream.close();
                            return;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                        inputStream.close();
                        outputStream.flush();
                        outputStream.close();
                        return;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return;
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    outputStream.flush();
                    outputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                throw th;
            }
        }
    }
}
