package org.bouncycastle.crypto.agreement.kdf;

import java.io.IOException;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.util.Pack;

public class DHKEKGenerator implements DerivationFunction {
    private ASN1ObjectIdentifier algorithm;
    private final Digest digest;
    private int keySize;
    private byte[] partyAInfo;
    private byte[] z;

    public DHKEKGenerator(Digest digest) {
        this.digest = digest;
    }

    public int generateBytes(byte[] bArr, int i, int i2) throws DataLengthException, IllegalArgumentException {
        DHKEKGenerator dHKEKGenerator = this;
        Object obj = bArr;
        int i3 = i2;
        int i4 = i;
        if (obj.length - i3 >= i4) {
            long j = (long) i3;
            int digestSize = dHKEKGenerator.digest.getDigestSize();
            if (j <= TarConstants.MAXSIZE) {
                long j2 = (long) digestSize;
                int i5 = (int) (((j + j2) - 1) / j2);
                Object obj2 = new byte[dHKEKGenerator.digest.getDigestSize()];
                int i6 = 0;
                int i7 = i3;
                int i8 = i4;
                i3 = 0;
                i4 = 1;
                while (i3 < i5) {
                    Digest digest = dHKEKGenerator.digest;
                    byte[] bArr2 = dHKEKGenerator.z;
                    digest.update(bArr2, i6, bArr2.length);
                    ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                    ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                    aSN1EncodableVector2.add(dHKEKGenerator.algorithm);
                    aSN1EncodableVector2.add(new DEROctetString(Pack.intToBigEndian(i4)));
                    aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
                    byte[] bArr3 = dHKEKGenerator.partyAInfo;
                    if (bArr3 != null) {
                        aSN1EncodableVector.add(new DERTaggedObject(true, i6, new DEROctetString(bArr3)));
                    }
                    aSN1EncodableVector.add(new DERTaggedObject(true, 2, new DEROctetString(Pack.intToBigEndian(dHKEKGenerator.keySize))));
                    try {
                        byte[] encoded = new DERSequence(aSN1EncodableVector).getEncoded(ASN1Encoding.DER);
                        dHKEKGenerator.digest.update(encoded, 0, encoded.length);
                        dHKEKGenerator.digest.doFinal(obj2, 0);
                        if (i7 > digestSize) {
                            System.arraycopy(obj2, 0, obj, i8, digestSize);
                            i8 += digestSize;
                            i7 -= digestSize;
                        } else {
                            System.arraycopy(obj2, 0, obj, i8, i7);
                        }
                        i4++;
                        i3++;
                        i6 = 0;
                    } catch (IOException e) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unable to encode parameter info: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                dHKEKGenerator.digest.reset();
                return (int) j;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    public Digest getDigest() {
        return this.digest;
    }

    public void init(DerivationParameters derivationParameters) {
        DHKDFParameters dHKDFParameters = (DHKDFParameters) derivationParameters;
        this.algorithm = dHKDFParameters.getAlgorithm();
        this.keySize = dHKDFParameters.getKeySize();
        this.z = dHKDFParameters.getZ();
        this.partyAInfo = dHKDFParameters.getExtraInfo();
    }
}
