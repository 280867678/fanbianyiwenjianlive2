package com.seven.movie.hotfix.pack.signing;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes12.dex */
public abstract class ApkSignerV2 {
    private static final int APK_SIGNATURE_SCHEME_V2_BLOCK_ID = 1896449818;
    private static final byte[] APK_SIGNING_BLOCK_MAGIC = {65, 80, TarConstants.LF_GNUTYPE_LONGLINK, HttpTokens.SPACE, TarConstants.LF_GNUTYPE_SPARSE, 105, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, HttpTokens.SPACE, 66, 108, 111, 99, 107, HttpTokens.SPACE, TarConstants.LF_BLK, 50};
    private static final int CONTENT_DIGESTED_CHUNK_MAX_SIZE_BYTES = 1048576;
    private static final int CONTENT_DIGEST_CHUNKED_SHA256 = 0;
    private static final int CONTENT_DIGEST_CHUNKED_SHA512 = 1;
    public static final String SF_ATTRIBUTE_ANDROID_APK_SIGNED_NAME = "X-Android-APK-Signed";
    public static final String SF_ATTRIBUTE_ANDROID_APK_SIGNED_VALUE = "2";
    public static final int SIGNATURE_DSA_WITH_SHA256 = 769;
    public static final int SIGNATURE_DSA_WITH_SHA512 = 770;
    public static final int SIGNATURE_ECDSA_WITH_SHA256 = 513;
    public static final int SIGNATURE_ECDSA_WITH_SHA512 = 514;
    public static final int SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA256 = 259;
    public static final int SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512 = 260;
    public static final int SIGNATURE_RSA_PSS_WITH_SHA256 = 257;
    public static final int SIGNATURE_RSA_PSS_WITH_SHA512 = 258;

    /* loaded from: classes12.dex */
    public static final class SignerConfig {
        public List<X509Certificate> certificates;
        public PrivateKey privateKey;
        public List<Integer> signatureAlgorithms;
    }

    private ApkSignerV2() {
    }

    public static ByteBuffer[] sign(ByteBuffer byteBuffer, List<SignerConfig> list) throws ApkParseException, InvalidKeyException, SignatureException {
        ByteBuffer slice = byteBuffer.slice();
        slice.order(ByteOrder.LITTLE_ENDIAN);
        int findZipEndOfCentralDirectoryRecord = ZipUtils.findZipEndOfCentralDirectoryRecord(slice);
        if (findZipEndOfCentralDirectoryRecord == -1) {
            throw new ApkParseException("Failed to locate ZIP End of Central Directory");
        } else if (!ZipUtils.isZip64EndOfCentralDirectoryLocatorPresent(slice, findZipEndOfCentralDirectoryRecord)) {
            slice.position(findZipEndOfCentralDirectoryRecord);
            long zipEocdCentralDirectorySizeBytes = ZipUtils.getZipEocdCentralDirectorySizeBytes(slice);
            if (zipEocdCentralDirectorySizeBytes <= 2147483647L) {
                int i = (int) zipEocdCentralDirectorySizeBytes;
                long zipEocdCentralDirectoryOffset = ZipUtils.getZipEocdCentralDirectoryOffset(slice);
                if (zipEocdCentralDirectoryOffset <= 2147483647L) {
                    int i2 = (int) zipEocdCentralDirectoryOffset;
                    int i3 = i2 + i;
                    if (i3 < i2) {
                        throw new ApkParseException("ZIP Central Directory extent too large. Offset: " + i2 + ", size: " + i);
                    } else if (findZipEndOfCentralDirectoryRecord == i3) {
                        slice.clear();
                        ByteBuffer byteBuffer2 = getByteBuffer(slice, i2);
                        ByteBuffer byteBuffer3 = getByteBuffer(slice, findZipEndOfCentralDirectoryRecord - i2);
                        byte[] bArr = new byte[slice.remaining()];
                        slice.get(bArr);
                        ByteBuffer wrap = ByteBuffer.wrap(bArr);
                        wrap.order(slice.order());
                        HashSet hashSet = new HashSet();
                        for (SignerConfig signerConfig : list) {
                            for (Integer num : signerConfig.signatureAlgorithms) {
                                hashSet.add(Integer.valueOf(getSignatureAlgorithmContentDigestAlgorithm(num.intValue())));
                            }
                        }
                        try {
                            ByteBuffer wrap2 = ByteBuffer.wrap(generateApkSigningBlock(list, computeContentDigests(hashSet, new ByteBuffer[]{byteBuffer2, byteBuffer3, wrap})));
                            wrap.clear();
                            ZipUtils.setZipEocdCentralDirectoryOffset(wrap, i2 + wrap2.remaining());
                            byteBuffer.position(byteBuffer.limit());
                            byteBuffer2.clear();
                            byteBuffer3.clear();
                            wrap.clear();
                            return new ByteBuffer[]{byteBuffer2, wrap2, byteBuffer3, wrap};
                        } catch (DigestException e) {
                            throw new SignatureException("Failed to compute digests of APK", e);
                        }
                    } else {
                        throw new ApkParseException("ZIP Central Directory not immeiately followed by ZIP End of Central Directory. CD end: " + i3 + ", EoCD start: " + findZipEndOfCentralDirectoryRecord);
                    }
                } else {
                    throw new ApkParseException("ZIP Central Directory offset in file out of range: " + zipEocdCentralDirectoryOffset);
                }
            } else {
                throw new ApkParseException("ZIP Central Directory size out of range: " + zipEocdCentralDirectorySizeBytes);
            }
        } else {
            throw new ApkParseException("ZIP64 format not supported");
        }
    }

    private static Map<Integer, byte[]> computeContentDigests(Set<Integer> set, ByteBuffer[] byteBufferArr) throws DigestException {
        int i;
        int length = byteBufferArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1048576;
            if (i3 >= length) {
                break;
            }
            i4 += getChunkCount(byteBufferArr[i3].remaining(), 1048576);
            i3++;
        }
        HashMap hashMap = new HashMap(set.size());
        for (Integer num : set) {
            int intValue = num.intValue();
            byte[] bArr = new byte[(getContentDigestAlgorithmOutputSizeBytes(intValue) * i4) + 5];
            bArr[0] = 90;
            setUnsignedInt32LittleEngian(i4, bArr, 1);
            hashMap.put(Integer.valueOf(intValue), bArr);
        }
        byte[] bArr2 = new byte[5];
        bArr2[0] = -91;
        int length2 = byteBufferArr.length;
        int i5 = 0;
        while (i2 < length2) {
            ByteBuffer byteBuffer = byteBufferArr[i2];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBuffer2 = getByteBuffer(byteBuffer, Math.min(byteBuffer.remaining(), i));
                for (Integer num2 : set) {
                    int intValue2 = num2.intValue();
                    String contentDigestAlgorithmJcaDigestAlgorithm = getContentDigestAlgorithmJcaDigestAlgorithm(intValue2);
                    try {
                        MessageDigest instance = MessageDigest.getInstance(contentDigestAlgorithmJcaDigestAlgorithm);
                        byteBuffer2.clear();
                        setUnsignedInt32LittleEngian(byteBuffer2.remaining(), bArr2, 1);
                        instance.update(bArr2);
                        instance.update(byteBuffer2);
                        int contentDigestAlgorithmOutputSizeBytes = getContentDigestAlgorithmOutputSizeBytes(intValue2);
                        int digest = instance.digest((byte[]) hashMap.get(Integer.valueOf(intValue2)), (i5 * contentDigestAlgorithmOutputSizeBytes) + 5, contentDigestAlgorithmOutputSizeBytes);
                        if (digest != contentDigestAlgorithmOutputSizeBytes) {
                            throw new DigestException("Unexpected output size of " + instance.getAlgorithm() + " digest: " + digest);
                        }
                    } catch (NoSuchAlgorithmException e) {
                        throw new DigestException(contentDigestAlgorithmJcaDigestAlgorithm + " MessageDigest not supported", e);
                    }
                }
                i5++;
                i = 1048576;
            }
            i2++;
            i = 1048576;
        }
        HashMap hashMap2 = new HashMap(set.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            int intValue3 = ((Integer) entry.getKey()).intValue();
            byte[] bArr3 = (byte[]) entry.getValue();
            String contentDigestAlgorithmJcaDigestAlgorithm2 = getContentDigestAlgorithmJcaDigestAlgorithm(intValue3);
            try {
                hashMap2.put(Integer.valueOf(intValue3), MessageDigest.getInstance(contentDigestAlgorithmJcaDigestAlgorithm2).digest(bArr3));
            } catch (NoSuchAlgorithmException e2) {
                throw new DigestException(contentDigestAlgorithmJcaDigestAlgorithm2 + " MessageDigest not supported", e2);
            }
        }
        return hashMap2;
    }

    private static int getChunkCount(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    private static void setUnsignedInt32LittleEngian(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >> 24) & 255);
    }

    private static byte[] generateApkSigningBlock(List<SignerConfig> list, Map<Integer, byte[]> map) throws InvalidKeyException, SignatureException {
        return generateApkSigningBlock(generateApkSignatureSchemeV2Block(list, map));
    }

    private static byte[] generateApkSigningBlock(byte[] bArr) {
        int length = bArr.length + 20 + 8 + 16;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long j = length - 8;
        allocate.putLong(j);
        allocate.putLong(bArr.length + 4);
        allocate.putInt(APK_SIGNATURE_SCHEME_V2_BLOCK_ID);
        allocate.put(bArr);
        allocate.putLong(j);
        allocate.put(APK_SIGNING_BLOCK_MAGIC);
        return allocate.array();
    }

    private static byte[] generateApkSignatureSchemeV2Block(List<SignerConfig> list, Map<Integer, byte[]> map) throws InvalidKeyException, SignatureException {
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (SignerConfig signerConfig : list) {
            i++;
            try {
                arrayList.add(generateSignerBlock(signerConfig, map));
            } catch (InvalidKeyException e) {
                throw new InvalidKeyException("Signer #" + i + " failed", e);
            } catch (SignatureException e2) {
                throw new SignatureException("Signer #" + i + " failed", e2);
            }
        }
        return encodeAsSequenceOfLengthPrefixedElements(new byte[][]{encodeAsSequenceOfLengthPrefixedElements(arrayList)});
    }

    private static byte[] generateSignerBlock(SignerConfig signerConfig, Map<Integer, byte[]> map) throws InvalidKeyException, SignatureException {
        Throwable e;
        Throwable e2;
        if (!signerConfig.certificates.isEmpty()) {
            PublicKey publicKey = signerConfig.certificates.get(0).getPublicKey();
            byte[] encodePublicKey = encodePublicKey(publicKey);
            V2SignatureSchemeBlock.SignedData signedData = new V2SignatureSchemeBlock.SignedData();
            try {
                signedData.certificates = encodeCertificates(signerConfig.certificates);
                ArrayList arrayList = new ArrayList(signerConfig.signatureAlgorithms.size());
                for (Integer num : signerConfig.signatureAlgorithms) {
                    int intValue = num.intValue();
                    int signatureAlgorithmContentDigestAlgorithm = getSignatureAlgorithmContentDigestAlgorithm(intValue);
                    byte[] bArr = map.get(Integer.valueOf(signatureAlgorithmContentDigestAlgorithm));
                    if (bArr != null) {
                        arrayList.add(Pair.create(Integer.valueOf(intValue), bArr));
                    } else {
                        throw new RuntimeException(getContentDigestAlgorithmJcaDigestAlgorithm(signatureAlgorithmContentDigestAlgorithm) + " content digest for " + getSignatureAlgorithmJcaSignatureAlgorithm(intValue) + " not computed");
                    }
                }
                signedData.digests = arrayList;
                V2SignatureSchemeBlock.Signer signer = new V2SignatureSchemeBlock.Signer();
                signer.signedData = encodeAsSequenceOfLengthPrefixedElements(new byte[][]{encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(signedData.digests), encodeAsSequenceOfLengthPrefixedElements(signedData.certificates), new byte[0]});
                signer.publicKey = encodePublicKey;
                signer.signatures = new ArrayList();
                for (Integer num2 : signerConfig.signatureAlgorithms) {
                    int intValue2 = num2.intValue();
                    Pair<String, ? extends AlgorithmParameterSpec> signatureAlgorithmJcaSignatureAlgorithm = getSignatureAlgorithmJcaSignatureAlgorithm(intValue2);
                    String first = signatureAlgorithmJcaSignatureAlgorithm.getFirst();
                    AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) signatureAlgorithmJcaSignatureAlgorithm.getSecond();
                    try {
                        Signature instance = Signature.getInstance(first);
                        instance.initSign(signerConfig.privateKey);
                        if (algorithmParameterSpec != null) {
                            instance.setParameter(algorithmParameterSpec);
                        }
                        instance.update(signer.signedData);
                        byte[] sign = instance.sign();
                        try {
                            Signature instance2 = Signature.getInstance(first);
                            instance2.initVerify(publicKey);
                            if (algorithmParameterSpec != null) {
                                instance2.setParameter(algorithmParameterSpec);
                            }
                            instance2.update(signer.signedData);
                            if (instance2.verify(sign)) {
                                signer.signatures.add(Pair.create(Integer.valueOf(intValue2), sign));
                            } else {
                                throw new SignatureException("Signature did not verify");
                            }
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new SignatureException("Failed to verify generated " + first + " signature using public key from certificate", e2);
                        } catch (InvalidKeyException e4) {
                            throw new InvalidKeyException("Failed to verify generated " + first + " signature using public key from certificate", e4);
                        } catch (NoSuchAlgorithmException e5) {
                            e2 = e5;
                            throw new SignatureException("Failed to verify generated " + first + " signature using public key from certificate", e2);
                        } catch (SignatureException e6) {
                            e2 = e6;
                            throw new SignatureException("Failed to verify generated " + first + " signature using public key from certificate", e2);
                        }
                    } catch (InvalidAlgorithmParameterException e7) {
                        e = e7;
                        throw new SignatureException("Failed sign using " + first, e);
                    } catch (InvalidKeyException e8) {
                        throw new InvalidKeyException("Failed sign using " + first, e8);
                    } catch (NoSuchAlgorithmException e9) {
                        e = e9;
                        throw new SignatureException("Failed sign using " + first, e);
                    } catch (SignatureException e10) {
                        e = e10;
                        throw new SignatureException("Failed sign using " + first, e);
                    }
                }
                return encodeAsSequenceOfLengthPrefixedElements(new byte[][]{signer.signedData, encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(signer.signatures), signer.publicKey});
            } catch (CertificateEncodingException e11) {
                throw new SignatureException("Failed to encode certificates", e11);
            }
        } else {
            throw new SignatureException("No certificates configured for signer");
        }
    }

    private static byte[] encodePublicKey(PublicKey publicKey) throws InvalidKeyException {
        byte[] encoded = "X.509".equals(publicKey.getFormat()) ? publicKey.getEncoded() : null;
        if (encoded == null) {
            try {
                encoded = ((X509EncodedKeySpec) KeyFactory.getInstance(publicKey.getAlgorithm()).getKeySpec(publicKey, X509EncodedKeySpec.class)).getEncoded();
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                throw new InvalidKeyException("Failed to obtain X.509 encoded form of public key " + publicKey + " of class " + publicKey.getClass().getName(), e);
            }
        }
        if (encoded != null && encoded.length != 0) {
            return encoded;
        }
        throw new InvalidKeyException("Failed to obtain X.509 encoded form of public key " + publicKey + " of class " + publicKey.getClass().getName());
    }

    public static List<byte[]> encodeCertificates(List<X509Certificate> list) throws CertificateEncodingException {
        ArrayList arrayList = new ArrayList();
        for (X509Certificate x509Certificate : list) {
            arrayList.add(x509Certificate.getEncoded());
        }
        return arrayList;
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedElements(List<byte[]> list) {
        return encodeAsSequenceOfLengthPrefixedElements((byte[][]) list.toArray(new byte[list.size()]));
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedElements(byte[][] bArr) {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            i += bArr2.length + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        for (byte[] bArr3 : bArr) {
            allocate.putInt(bArr3.length);
            allocate.put(bArr3);
        }
        return allocate.array();
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(List<Pair<Integer, byte[]>> list) {
        int i = 0;
        for (Pair<Integer, byte[]> pair : list) {
            i += pair.getSecond().length + 12;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        for (Pair<Integer, byte[]> pair2 : list) {
            byte[] second = pair2.getSecond();
            allocate.putInt(second.length + 8);
            allocate.putInt(pair2.getFirst().intValue());
            allocate.putInt(second.length);
            allocate.put(second);
        }
        return allocate.array();
    }

    private static ByteBuffer getByteBuffer(ByteBuffer byteBuffer, int i) {
        if (i >= 0) {
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            int i2 = i + position;
            if (i2 < position || i2 > limit) {
                throw new BufferUnderflowException();
            }
            byteBuffer.limit(i2);
            try {
                ByteBuffer slice = byteBuffer.slice();
                slice.order(byteBuffer.order());
                byteBuffer.position(i2);
                return slice;
            } finally {
                byteBuffer.limit(limit);
            }
        } else {
            throw new IllegalArgumentException("size: " + i);
        }
    }

    private static Pair<String, ? extends AlgorithmParameterSpec> getSignatureAlgorithmJcaSignatureAlgorithm(int i) {
        if (i == 513) {
            return Pair.create("SHA256withECDSA", null);
        }
        if (i == 514) {
            return Pair.create("SHA512withECDSA", null);
        }
        if (i == 769) {
            return Pair.create("SHA256withDSA", null);
        }
        if (i == 770) {
            return Pair.create("SHA512withDSA", null);
        }
        switch (i) {
            case 257:
                return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            case 258:
                return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
            case 259:
                return Pair.create("SHA256withRSA", null);
            case SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512 /* 260 */:
                return Pair.create("SHA512withRSA", null);
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i & (-1)));
        }
    }

    private static int getSignatureAlgorithmContentDigestAlgorithm(int i) {
        if (i == 513) {
            return 0;
        }
        if (i == 514) {
            return 1;
        }
        if (i == 769) {
            return 0;
        }
        if (i == 770) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 0;
            case 258:
            case SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512 /* 260 */:
                return 1;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i & (-1)));
        }
    }

    private static String getContentDigestAlgorithmJcaDigestAlgorithm(int i) {
        if (i == 0) {
            return "SHA-256";
        }
        if (i == 1) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i);
    }

    private static int getContentDigestAlgorithmOutputSizeBytes(int i) {
        if (i == 0) {
            return 32;
        }
        if (i == 1) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i);
    }

    /* loaded from: classes12.dex */
    private static final class V2SignatureSchemeBlock {

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes12.dex */
        public static final class Signer {
            public byte[] publicKey;
            public List<Pair<Integer, byte[]>> signatures;
            public byte[] signedData;

            private Signer() {
            }
        }

        private V2SignatureSchemeBlock() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes12.dex */
        public static final class SignedData {
            public List<byte[]> certificates;
            public List<Pair<Integer, byte[]>> digests;

            private SignedData() {
            }
        }
    }

    /* loaded from: classes12.dex */
    public static class ApkParseException extends Exception {
        private static final long serialVersionUID = 1;

        public ApkParseException(String str) {
            super(str);
        }

        public ApkParseException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes12.dex */
    public static class Pair<A, B> {
        private final A mFirst;
        private final B mSecond;

        private Pair(A a, B b) {
            this.mFirst = a;
            this.mSecond = b;
        }

        public static <A, B> Pair<A, B> create(A a, B b) {
            return new Pair<>(a, b);
        }

        public A getFirst() {
            return this.mFirst;
        }

        public B getSecond() {
            return this.mSecond;
        }

        public int hashCode() {
            A a = this.mFirst;
            int i = 0;
            int hashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
            B b = this.mSecond;
            if (b != null) {
                i = b.hashCode();
            }
            return hashCode + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Pair.class != obj.getClass()) {
                return false;
            }
            Pair pair = (Pair) obj;
            A a = this.mFirst;
            if (a == null) {
                if (pair.mFirst != null) {
                    return false;
                }
            } else if (!a.equals(pair.mFirst)) {
                return false;
            }
            B b = this.mSecond;
            if (b == null) {
                return pair.mSecond == null;
            }
            return b.equals(pair.mSecond);
        }
    }
}
