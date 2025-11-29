package com.nimbusds.jose.crypto;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.amazonaws.services.s3.internal.crypto.S3KeyWrapScheme;
import com.nimbusds.jose.JOSEException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import net.jcip.annotations.ThreadSafe;

@ThreadSafe
class AESKW {
    public static byte[] wrapCEK(SecretKey secretKey, SecretKey secretKey2, Provider provider) throws JOSEException {
        Cipher cipher;
        if (provider != null) {
            try {
                cipher = Cipher.getInstance(S3KeyWrapScheme.AES_WRAP, provider);
            } catch (InvalidKeyException | NoSuchAlgorithmException | IllegalBlockSizeException | NoSuchPaddingException e) {
                throw new JOSEException("Couldn't wrap AES key: " + e.getMessage(), e);
            }
        } else {
            cipher = Cipher.getInstance(S3KeyWrapScheme.AES_WRAP);
        }
        cipher.init(3, secretKey2);
        return cipher.wrap(secretKey);
    }

    public static SecretKey unwrapCEK(SecretKey secretKey, byte[] bArr, Provider provider) throws JOSEException {
        Cipher cipher;
        if (provider != null) {
            try {
                cipher = Cipher.getInstance(S3KeyWrapScheme.AES_WRAP, provider);
            } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new JOSEException("Couldn't unwrap AES key: " + e.getMessage(), e);
            }
        } else {
            cipher = Cipher.getInstance(S3KeyWrapScheme.AES_WRAP);
        }
        cipher.init(4, secretKey);
        return (SecretKey) cipher.unwrap(bArr, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM, 3);
    }

    private AESKW() {
    }
}
