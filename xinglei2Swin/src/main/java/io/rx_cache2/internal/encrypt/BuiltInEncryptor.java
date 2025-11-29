package io.rx_cache2.internal.encrypt;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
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

public final class BuiltInEncryptor implements Encryptor {
    private static final int FILE_BUF = 1024;
    private static final int KEY_LENGTH = 128;
    private Cipher decryptCipher;
    private Cipher encryptCipher;

    public void encrypt(String str, File file, File file2) {
        initCiphers(str);
        try {
            write(new CipherInputStream(new FileInputStream(file), this.encryptCipher), new FileOutputStream(file2));
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void decrypt(String str, File file, File file2) {
        initCiphers(str);
        try {
            write(new FileInputStream(file), new CipherOutputStream(new FileOutputStream(file2), this.decryptCipher));
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private void initCiphers(String str) {
        String str2 = JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        try {
            str = generateSecretKey(str);
            this.encryptCipher = Cipher.getInstance(str2);
            this.encryptCipher.init(1, str);
            this.decryptCipher = Cipher.getInstance(str2);
            this.decryptCipher.init(2, str);
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    private SecretKeySpec generateSecretKey(String str) throws Exception {
        SecureRandom instance = SecureRandom.getInstance("SHA1PRNG");
        instance.setSeed(str.getBytes("UTF-8"));
        str = JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        KeyGenerator instance2 = KeyGenerator.getInstance(str);
        instance2.init(128, instance);
        return new SecretKeySpec(instance2.generateKey().getEncoded(), str);
    }

    private void write(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                outputStream.write(bArr, 0, read);
            } catch (IOException e) {
                e.printStackTrace();
                return;
            } finally {
                try {
                    inputStream.close();
                    outputStream.flush();
                    outputStream.close();
                } catch (InputStream inputStream2) {
                    inputStream2.printStackTrace();
                }
            }
        }
    }
}
