package org.apache.commons.compress.archivers.sevenz;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.io.IOException;
import java.io.InputStream;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

class AES256SHA256Decoder extends CoderBase {
    AES256SHA256Decoder() {
        super(new Class[0]);
    }

    InputStream decode(final InputStream inputStream, final Coder coder, final byte[] bArr) throws IOException {
        return new InputStream() {
            private CipherInputStream cipherInputStream = null;
            private boolean isInitialized = null;

            public void close() {
            }

            private CipherInputStream init() throws IOException {
                IOException iOException;
                if (this.isInitialized) {
                    return this.cipherInputStream;
                }
                Object obj = coder.properties;
                int i = obj[0] & 255;
                int i2 = i & 63;
                int i3 = obj[1] & 255;
                int i4 = ((i >> 6) & 1) + (i3 & 15);
                i = ((i >> 7) & 1) + (i3 >> 4);
                i3 = i + 2;
                if (i3 + i4 <= obj.length) {
                    Object obj2 = new byte[i];
                    System.arraycopy(obj, 2, obj2, 0, i);
                    obj = new byte[16];
                    System.arraycopy(coder.properties, i3, obj, 0, i4);
                    if (bArr != null) {
                        byte[] bArr;
                        if (i2 == 63) {
                            bArr = new byte[32];
                            System.arraycopy(obj2, 0, bArr, 0, i);
                            Object obj3 = bArr;
                            System.arraycopy(obj3, 0, bArr, i, Math.min(obj3.length, bArr.length - i));
                        } else {
                            try {
                                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                                byte[] bArr2 = new byte[8];
                                for (long j = 0; j < (1 << i2); j++) {
                                    instance.update(obj2);
                                    instance.update(bArr);
                                    instance.update(bArr2);
                                    for (i4 = 0; i4 < bArr2.length; i4++) {
                                        bArr2[i4] = (byte) (bArr2[i4] + 1);
                                        if (bArr2[i4] != (byte) 0) {
                                            break;
                                        }
                                    }
                                }
                                bArr = instance.digest();
                            } catch (Throwable e) {
                                iOException = new IOException("SHA-256 is unsupported by your Java implementation");
                                iOException.initCause(e);
                                throw iOException;
                            }
                        }
                        Key secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
                        try {
                            Cipher instance2 = Cipher.getInstance("AES/CBC/NoPadding");
                            instance2.init(2, secretKeySpec, new IvParameterSpec(obj));
                            this.cipherInputStream = new CipherInputStream(inputStream, instance2);
                            this.isInitialized = true;
                            return this.cipherInputStream;
                        } catch (Throwable e2) {
                            iOException = new IOException("Decryption error (do you have the JCE Unlimited Strength Jurisdiction Policy Files installed?)");
                            iOException.initCause(e2);
                            throw iOException;
                        }
                    }
                    throw new IOException("Cannot read encrypted files without a password");
                }
                throw new IOException("Salt size + IV size too long");
            }

            public int read() throws IOException {
                return init().read();
            }

            public int read(byte[] bArr, int i, int i2) throws IOException {
                return init().read(bArr, i, i2);
            }
        };
    }
}
