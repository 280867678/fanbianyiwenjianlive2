package org.bouncycastle.jcajce.provider.symmetric;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;

public class AES$KeyFactory extends BaseSecretKeyFactory {
    public AES$KeyFactory() {
        super(JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM, null);
    }
}
