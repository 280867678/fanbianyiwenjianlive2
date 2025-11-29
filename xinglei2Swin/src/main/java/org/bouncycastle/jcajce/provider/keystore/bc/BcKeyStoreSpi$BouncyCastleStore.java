package org.bouncycastle.jcajce.provider.keystore.bc;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.io.DigestInputStream;
import org.bouncycastle.crypto.io.DigestOutputStream;
import org.bouncycastle.jcajce.io.CipherInputStream;
import org.bouncycastle.jcajce.io.CipherOutputStream;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.Streams;
import org.bouncycastle.util.io.TeeOutputStream;

public class BcKeyStoreSpi$BouncyCastleStore extends BcKeyStoreSpi {
    public BcKeyStoreSpi$BouncyCastleStore() {
        super(1);
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        this.table.clear();
        if (inputStream != null) {
            InputStream dataInputStream = new DataInputStream(inputStream);
            int readInt = dataInputStream.readInt();
            if (!(readInt == 2 || readInt == 0)) {
                if (readInt != 1) {
                    throw new IOException("Wrong version of key store.");
                }
            }
            byte[] bArr = new byte[dataInputStream.readInt()];
            String str = "Key store corrupted.";
            if (bArr.length == 20) {
                dataInputStream.readFully(bArr);
                int readInt2 = dataInputStream.readInt();
                if (readInt2 < 0 || readInt2 > 65536) {
                    throw new IOException(str);
                }
                InputStream cipherInputStream = new CipherInputStream(dataInputStream, makePBECipher(readInt == 0 ? "OldPBEWithSHAAndTwofish-CBC" : "PBEWithSHAAndTwofish-CBC", 2, cArr, bArr, readInt2));
                Digest sHA1Digest = new SHA1Digest();
                loadStore(new DigestInputStream(cipherInputStream, sHA1Digest));
                byte[] bArr2 = new byte[sHA1Digest.getDigestSize()];
                sHA1Digest.doFinal(bArr2, 0);
                byte[] bArr3 = new byte[sHA1Digest.getDigestSize()];
                Streams.readFully(cipherInputStream, bArr3);
                if (!Arrays.constantTimeAreEqual(bArr2, bArr3)) {
                    this.table.clear();
                    throw new IOException("KeyStore integrity check failed.");
                }
                return;
            }
            throw new IOException(str);
        }
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        OutputStream dataOutputStream = new DataOutputStream(outputStream);
        byte[] bArr = new byte[20];
        int nextInt = (this.random.nextInt() & 1023) + 1024;
        this.random.nextBytes(bArr);
        dataOutputStream.writeInt(this.version);
        dataOutputStream.writeInt(bArr.length);
        dataOutputStream.write(bArr);
        dataOutputStream.writeInt(nextInt);
        OutputStream cipherOutputStream = new CipherOutputStream(dataOutputStream, makePBECipher("PBEWithSHAAndTwofish-CBC", 1, cArr, bArr, nextInt));
        outputStream = new DigestOutputStream(new SHA1Digest());
        saveStore(new TeeOutputStream(cipherOutputStream, outputStream));
        cipherOutputStream.write(outputStream.getDigest());
        cipherOutputStream.close();
    }
}
