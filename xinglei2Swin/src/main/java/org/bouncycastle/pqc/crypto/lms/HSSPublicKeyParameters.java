package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

public class HSSPublicKeyParameters extends LMSKeyParameters implements LMSContextBasedVerifier {
    private final int l;
    private final LMSPublicKeyParameters lmsPublicKey;

    public HSSPublicKeyParameters(int i, LMSPublicKeyParameters lMSPublicKeyParameters) {
        super(false);
        this.l = i;
        this.lmsPublicKey = lMSPublicKeyParameters;
    }

    public static HSSPublicKeyParameters getInstance(Object obj) throws IOException {
        Throwable th;
        if (obj instanceof HSSPublicKeyParameters) {
            return (HSSPublicKeyParameters) obj;
        }
        if (obj instanceof DataInputStream) {
            return new HSSPublicKeyParameters(((DataInputStream) obj).readInt(), LMSPublicKeyParameters.getInstance(obj));
        }
        if (obj instanceof byte[]) {
            InputStream inputStream = null;
            try {
                InputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
                try {
                    HSSPublicKeyParameters instance = getInstance(dataInputStream);
                    dataInputStream.close();
                    return instance;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = dataInputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } else if (obj instanceof InputStream) {
            return getInstance(Streams.readAll((InputStream) obj));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot parse ");
            stringBuilder.append(obj);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (HSSPublicKeyParameters.class == obj.getClass()) {
                HSSPublicKeyParameters hSSPublicKeyParameters = (HSSPublicKeyParameters) obj;
                return this.l != hSSPublicKeyParameters.l ? false : this.lmsPublicKey.equals(hSSPublicKeyParameters.lmsPublicKey);
            }
        }
        return false;
    }

    public LMSContext generateLMSContext(byte[] bArr) {
        try {
            HSSSignature instance = HSSSignature.getInstance(bArr, getL());
            LMSSignedPubKey[] signedPubKey = instance.getSignedPubKey();
            return signedPubKey[signedPubKey.length - 1].getPublicKey().generateOtsContext(instance.getSignature()).withSignedPublicKeys(signedPubKey);
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot parse signature: ");
            stringBuilder.append(e.getMessage());
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public byte[] getEncoded() throws IOException {
        return Composer.compose().u32str(this.l).bytes(this.lmsPublicKey.getEncoded()).build();
    }

    public int getL() {
        return this.l;
    }

    public LMSPublicKeyParameters getLMSPublicKey() {
        return this.lmsPublicKey;
    }

    public int hashCode() {
        return (this.l * 31) + this.lmsPublicKey.hashCode();
    }

    public boolean verify(LMSContext lMSContext) {
        LMSSignedPubKey[] signedPubKeys = lMSContext.getSignedPubKeys();
        int i = 0;
        if (signedPubKeys.length != getL() - 1) {
            return false;
        }
        LMSPublicKeyParameters lMSPublicKey = getLMSPublicKey();
        int i2 = 0;
        while (i < signedPubKeys.length) {
            if (!LMS.verifySignature(lMSPublicKey, signedPubKeys[i].getSignature(), signedPubKeys[i].getPublicKey().toByteArray())) {
                i2 = 1;
            }
            lMSPublicKey = signedPubKeys[i].getPublicKey();
            i++;
        }
        return lMSPublicKey.verify(lMSContext) & (i2 ^ 1);
    }
}
