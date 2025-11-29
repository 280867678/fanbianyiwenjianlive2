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
import java.util.Map.Entry;
import java.util.Set;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpTokens;

public abstract class ApkSignerV2 {
    private static final int APK_SIGNATURE_SCHEME_V2_BLOCK_ID = 1896449818;
    private static final byte[] APK_SIGNING_BLOCK_MAGIC = new byte[]{(byte) 65, (byte) 80, TarConstants.LF_GNUTYPE_LONGLINK, HttpTokens.SPACE, TarConstants.LF_GNUTYPE_SPARSE, (byte) 105, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, HttpTokens.SPACE, (byte) 66, (byte) 108, (byte) 111, (byte) 99, (byte) 107, HttpTokens.SPACE, TarConstants.LF_BLK, (byte) 50};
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

    public static class ApkParseException extends Exception {
        private static final long serialVersionUID = 1;

        public ApkParseException(String str) {
            super(str);
        }

        public ApkParseException(String str, Throwable th) {
            super(str, th);
        }
    }

    private static class Pair<A, B> {
        private final A mFirst;
        private final B mSecond;

        private Pair(A a, B b) {
            this.mFirst = a;
            this.mSecond = b;
        }

        public static <A, B> Pair<A, B> create(A a, B b) {
            return new Pair(a, b);
        }

        public A getFirst() {
            return this.mFirst;
        }

        public B getSecond() {
            return this.mSecond;
        }

        public int hashCode() {
            Object obj = this.mFirst;
            int i = 0;
            int hashCode = ((obj == null ? 0 : obj.hashCode()) + 31) * 31;
            Object obj2 = this.mSecond;
            if (obj2 != null) {
                i = obj2.hashCode();
            }
            return hashCode + i;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (this == obj) {
                return true;
            }
            if (obj == null || Pair.class != obj.getClass()) {
                return false;
            }
            Pair pair = (Pair) obj;
            Object obj2 = this.mFirst;
            if (obj2 == null) {
                if (pair.mFirst != null) {
                    return false;
                }
            } else if (!obj2.equals(pair.mFirst)) {
                return false;
            }
            obj2 = this.mSecond;
            if (obj2 != null) {
                return obj2.equals(pair.mSecond);
            }
            if (pair.mSecond != null) {
                z = false;
            }
            return z;
        }
    }

    public static final class SignerConfig {
        public List<X509Certificate> certificates;
        public PrivateKey privateKey;
        public List<Integer> signatureAlgorithms;
    }

    private static final class V2SignatureSchemeBlock {

        private static final class SignedData {
            public List<byte[]> certificates;
            public List<Pair<Integer, byte[]>> digests;

            private SignedData() {
            }
        }

        private static final class Signer {
            public byte[] publicKey;
            public List<Pair<Integer, byte[]>> signatures;
            public byte[] signedData;

            private Signer() {
            }
        }

        private V2SignatureSchemeBlock() {
        }
    }

    private ApkSignerV2() {
    }

    public static ByteBuffer[] sign(ByteBuffer byteBuffer, List<SignerConfig> list) throws ApkParseException, InvalidKeyException, SignatureException {
        ByteBuffer slice = byteBuffer.slice();
        slice.order(ByteOrder.LITTLE_ENDIAN);
        int findZipEndOfCentralDirectoryRecord = ZipUtils.findZipEndOfCentralDirectoryRecord(slice);
        if (findZipEndOfCentralDirectoryRecord == -1) {
            throw new ApkParseException("Failed to locate ZIP End of Central Directory");
        } else if (ZipUtils.isZip64EndOfCentralDirectoryLocatorPresent(slice, findZipEndOfCentralDirectoryRecord)) {
            throw new ApkParseException("ZIP64 format not supported");
        } else {
            slice.position(findZipEndOfCentralDirectoryRecord);
            long zipEocdCentralDirectorySizeBytes = ZipUtils.getZipEocdCentralDirectorySizeBytes(slice);
            if (zipEocdCentralDirectorySizeBytes <= 2147483647L) {
                int i = (int) zipEocdCentralDirectorySizeBytes;
                long zipEocdCentralDirectoryOffset = ZipUtils.getZipEocdCentralDirectoryOffset(slice);
                if (zipEocdCentralDirectoryOffset <= 2147483647L) {
                    int i2 = (int) zipEocdCentralDirectoryOffset;
                    int i3 = i2 + i;
                    if (i3 < i2) {
                        list = new StringBuilder();
                        list.append("ZIP Central Directory extent too large. Offset: ");
                        list.append(i2);
                        list.append(", size: ");
                        list.append(i);
                        throw new ApkParseException(list.toString());
                    } else if (findZipEndOfCentralDirectoryRecord == i3) {
                        slice.clear();
                        ByteBuffer byteBuffer2 = getByteBuffer(slice, i2);
                        ByteBuffer byteBuffer3 = getByteBuffer(slice, findZipEndOfCentralDirectoryRecord - i2);
                        byte[] bArr = new byte[slice.remaining()];
                        slice.get(bArr);
                        ByteBuffer wrap = ByteBuffer.wrap(bArr);
                        wrap.order(slice.order());
                        Set hashSet = new HashSet();
                        for (SignerConfig signerConfig : list) {
                            for (Integer intValue : signerConfig.signatureAlgorithms) {
                                hashSet.add(Integer.valueOf(getSignatureAlgorithmContentDigestAlgorithm(intValue.intValue())));
                            }
                        }
                        try {
                            i2 += ByteBuffer.wrap(generateApkSigningBlock(list, computeContentDigests(hashSet, new ByteBuffer[]{byteBuffer2, byteBuffer3, wrap}))).remaining();
                            wrap.clear();
                            ZipUtils.setZipEocdCentralDirectoryOffset(wrap, (long) i2);
                            byteBuffer.position(byteBuffer.limit());
                            byteBuffer2.clear();
                            byteBuffer3.clear();
                            wrap.clear();
                            return new ByteBuffer[]{byteBuffer2, list, byteBuffer3, wrap};
                        } catch (ByteBuffer byteBuffer4) {
                            throw new SignatureException("Failed to compute digests of APK", byteBuffer4);
                        }
                    } else {
                        list = new StringBuilder();
                        list.append("ZIP Central Directory not immeiately followed by ZIP End of Central Directory. CD end: ");
                        list.append(i3);
                        list.append(", EoCD start: ");
                        list.append(findZipEndOfCentralDirectoryRecord);
                        throw new ApkParseException(list.toString());
                    }
                }
                list = new StringBuilder();
                list.append("ZIP Central Directory offset in file out of range: ");
                list.append(zipEocdCentralDirectoryOffset);
                throw new ApkParseException(list.toString());
            }
            list = new StringBuilder();
            list.append("ZIP Central Directory size out of range: ");
            list.append(zipEocdCentralDirectorySizeBytes);
            throw new ApkParseException(list.toString());
        }
    }

    private static Map<Integer, byte[]> computeContentDigests(Set<Integer> set, ByteBuffer[] byteBufferArr) throws DigestException {
        int intValue;
        ByteBuffer[] byteBufferArr2 = byteBufferArr;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1048576;
            if (i2 >= byteBufferArr2.length) {
                break;
            }
            i3 += getChunkCount(byteBufferArr2[i2].remaining(), 1048576);
            i2++;
        }
        Map hashMap = new HashMap(set.size());
        for (Integer intValue2 : set) {
            intValue = intValue2.intValue();
            Object obj = new byte[((getContentDigestAlgorithmOutputSizeBytes(intValue) * i3) + 5)];
            obj[0] = (byte) 90;
            setUnsignedInt32LittleEngian(i3, obj, 1);
            hashMap.put(Integer.valueOf(intValue), obj);
        }
        byte[] bArr = new byte[5];
        bArr[0] = (byte) -91;
        i3 = byteBufferArr2.length;
        intValue = 0;
        while (true) {
            String str = " MessageDigest not supported";
            if (i >= i3) {
                break;
            }
            ByteBuffer byteBuffer = byteBufferArr2[i];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBuffer2 = getByteBuffer(byteBuffer, Math.min(byteBuffer.remaining(), i4));
                for (Integer intValue3 : set) {
                    int intValue4 = intValue3.intValue();
                    String contentDigestAlgorithmJcaDigestAlgorithm = getContentDigestAlgorithmJcaDigestAlgorithm(intValue4);
                    try {
                        contentDigestAlgorithmJcaDigestAlgorithm = MessageDigest.getInstance(contentDigestAlgorithmJcaDigestAlgorithm);
                        byteBuffer2.clear();
                        setUnsignedInt32LittleEngian(byteBuffer2.remaining(), bArr, 1);
                        contentDigestAlgorithmJcaDigestAlgorithm.update(bArr);
                        contentDigestAlgorithmJcaDigestAlgorithm.update(byteBuffer2);
                        byte[] bArr2 = (byte[]) hashMap.get(Integer.valueOf(intValue4));
                        intValue4 = getContentDigestAlgorithmOutputSizeBytes(intValue4);
                        i4 = contentDigestAlgorithmJcaDigestAlgorithm.digest(bArr2, (intValue * intValue4) + 5, intValue4);
                        if (i4 != intValue4) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Unexpected output size of ");
                            stringBuilder.append(contentDigestAlgorithmJcaDigestAlgorithm.getAlgorithm());
                            stringBuilder.append(" digest: ");
                            stringBuilder.append(i4);
                            throw new DigestException(stringBuilder.toString());
                        }
                    } catch (Throwable e) {
                        Throwable th = e;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(contentDigestAlgorithmJcaDigestAlgorithm);
                        stringBuilder2.append(str);
                        throw new DigestException(stringBuilder2.toString(), th);
                    }
                }
                intValue++;
                i4 = 1048576;
            }
            i++;
            i4 = 1048576;
        }
        Map<Integer, byte[]> hashMap2 = new HashMap(set.size());
        for (Entry entry : hashMap.entrySet()) {
            i2 = ((Integer) entry.getKey()).intValue();
            byte[] bArr3 = (byte[]) entry.getValue();
            String contentDigestAlgorithmJcaDigestAlgorithm2 = getContentDigestAlgorithmJcaDigestAlgorithm(i2);
            try {
                contentDigestAlgorithmJcaDigestAlgorithm2 = MessageDigest.getInstance(contentDigestAlgorithmJcaDigestAlgorithm2);
                hashMap2.put(Integer.valueOf(i2), contentDigestAlgorithmJcaDigestAlgorithm2.digest(bArr3));
            } catch (Throwable e2) {
                th = e2;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(contentDigestAlgorithmJcaDigestAlgorithm2);
                stringBuilder2.append(str);
                throw new DigestException(stringBuilder2.toString(), th);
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
        int length = ((bArr.length + 20) + 8) + 16;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long j = (long) (length - 8);
        allocate.putLong(j);
        allocate.putLong((long) (bArr.length + 4));
        allocate.putInt(APK_SIGNATURE_SCHEME_V2_BLOCK_ID);
        allocate.put(bArr);
        allocate.putLong(j);
        allocate.put(APK_SIGNING_BLOCK_MAGIC);
        return allocate.array();
    }

    private static byte[] generateApkSignatureSchemeV2Block(List<SignerConfig> list, Map<Integer, byte[]> map) throws InvalidKeyException, SignatureException {
        StringBuilder stringBuilder;
        String str = " failed";
        String str2 = "Signer #";
        List arrayList = new ArrayList(list.size());
        int i = 0;
        for (SignerConfig generateSignerBlock : list) {
            i++;
            try {
                arrayList.add(generateSignerBlock(generateSignerBlock, map));
            } catch (List<SignerConfig> list2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(i);
                stringBuilder.append(str);
                throw new InvalidKeyException(stringBuilder.toString(), list2);
            } catch (List<SignerConfig> list22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(i);
                stringBuilder.append(str);
                throw new SignatureException(stringBuilder.toString(), list22);
            }
        }
        return encodeAsSequenceOfLengthPrefixedElements(new byte[][]{encodeAsSequenceOfLengthPrefixedElements(arrayList)});
    }

    private static byte[] generateSignerBlock(SignerConfig signerConfig, Map<Integer, byte[]> map) throws InvalidKeyException, SignatureException {
        String str;
        String str2 = " signature using public key from certificate";
        String str3 = "Failed to verify generated ";
        String str4 = "Failed sign using ";
        if (signerConfig.certificates.isEmpty()) {
            throw new SignatureException("No certificates configured for signer");
        }
        PublicKey publicKey = ((X509Certificate) signerConfig.certificates.get(0)).getPublicKey();
        byte[] encodePublicKey = encodePublicKey(publicKey);
        SignedData signedData = new SignedData();
        try {
            signedData.certificates = encodeCertificates(signerConfig.certificates);
            List arrayList = new ArrayList(signerConfig.signatureAlgorithms.size());
            for (Integer intValue : signerConfig.signatureAlgorithms) {
                int intValue2 = intValue.intValue();
                int signatureAlgorithmContentDigestAlgorithm = getSignatureAlgorithmContentDigestAlgorithm(intValue2);
                byte[] bArr = (byte[]) map.get(Integer.valueOf(signatureAlgorithmContentDigestAlgorithm));
                if (bArr != null) {
                    arrayList.add(Pair.create(Integer.valueOf(intValue2), bArr));
                } else {
                    map = new StringBuilder();
                    map.append(getContentDigestAlgorithmJcaDigestAlgorithm(signatureAlgorithmContentDigestAlgorithm));
                    map.append(" content digest for ");
                    map.append(getSignatureAlgorithmJcaSignatureAlgorithm(intValue2));
                    map.append(" not computed");
                    throw new RuntimeException(map.toString());
                }
            }
            signedData.digests = arrayList;
            map = new Signer();
            map.signedData = encodeAsSequenceOfLengthPrefixedElements(new byte[][]{encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(signedData.digests), encodeAsSequenceOfLengthPrefixedElements(signedData.certificates), new byte[0]});
            map.publicKey = encodePublicKey;
            map.signatures = new ArrayList();
            for (Integer intValue3 : signerConfig.signatureAlgorithms) {
                int intValue4 = intValue3.intValue();
                Pair signatureAlgorithmJcaSignatureAlgorithm = getSignatureAlgorithmJcaSignatureAlgorithm(intValue4);
                str = (String) signatureAlgorithmJcaSignatureAlgorithm.getFirst();
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) signatureAlgorithmJcaSignatureAlgorithm.getSecond();
                try {
                    Signature instance = Signature.getInstance(str);
                    instance.initSign(signerConfig.privateKey);
                    if (algorithmParameterSpec != null) {
                        instance.setParameter(algorithmParameterSpec);
                    }
                    instance.update(map.signedData);
                    Object sign = instance.sign();
                    try {
                        Signature instance2 = Signature.getInstance(str);
                        instance2.initVerify(publicKey);
                        if (algorithmParameterSpec != null) {
                            instance2.setParameter(algorithmParameterSpec);
                        }
                        instance2.update(map.signedData);
                        if (instance2.verify(sign)) {
                            map.signatures.add(Pair.create(Integer.valueOf(intValue4), sign));
                        } else {
                            throw new SignatureException("Signature did not verify");
                        }
                    } catch (SignerConfig signerConfig2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str3);
                        stringBuilder.append(str);
                        stringBuilder.append(str2);
                        throw new InvalidKeyException(stringBuilder.toString(), signerConfig2);
                    } catch (NoSuchAlgorithmException e) {
                        signerConfig2 = e;
                    } catch (InvalidAlgorithmParameterException e2) {
                        signerConfig2 = e2;
                    } catch (SignatureException e3) {
                        signerConfig2 = e3;
                    }
                } catch (SignerConfig signerConfig22) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(str);
                    throw new InvalidKeyException(stringBuilder2.toString(), signerConfig22);
                } catch (NoSuchAlgorithmException e4) {
                    signerConfig22 = e4;
                } catch (InvalidAlgorithmParameterException e5) {
                    signerConfig22 = e5;
                } catch (SignatureException e6) {
                    signerConfig22 = e6;
                }
            }
            return encodeAsSequenceOfLengthPrefixedElements(new byte[][]{map.signedData, encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(map.signatures), map.publicKey});
        } catch (SignerConfig signerConfig222) {
            throw new SignatureException("Failed to encode certificates", signerConfig222);
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str4);
        stringBuilder2.append(str);
        throw new SignatureException(stringBuilder2.toString(), signerConfig222);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(str);
        stringBuilder.append(str2);
        throw new SignatureException(stringBuilder.toString(), signerConfig222);
    }

    private static byte[] encodePublicKey(PublicKey publicKey) throws InvalidKeyException {
        Throwable e;
        StringBuilder stringBuilder;
        byte[] encoded = "X.509".equals(publicKey.getFormat()) ? publicKey.getEncoded() : null;
        String str = " of class ";
        String str2 = "Failed to obtain X.509 encoded form of public key ";
        if (encoded == null) {
            try {
                encoded = ((X509EncodedKeySpec) KeyFactory.getInstance(publicKey.getAlgorithm()).getKeySpec(publicKey, X509EncodedKeySpec.class)).getEncoded();
            } catch (NoSuchAlgorithmException e2) {
                e = e2;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(publicKey);
                stringBuilder.append(str);
                stringBuilder.append(publicKey.getClass().getName());
                throw new InvalidKeyException(stringBuilder.toString(), e);
            } catch (InvalidKeySpecException e3) {
                e = e3;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(publicKey);
                stringBuilder.append(str);
                stringBuilder.append(publicKey.getClass().getName());
                throw new InvalidKeyException(stringBuilder.toString(), e);
            }
        }
        if (encoded != null && encoded.length != 0) {
            return encoded;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(publicKey);
        stringBuilder2.append(str);
        stringBuilder2.append(publicKey.getClass().getName());
        throw new InvalidKeyException(stringBuilder2.toString());
    }

    public static List<byte[]> encodeCertificates(List<X509Certificate> list) throws CertificateEncodingException {
        List<byte[]> arrayList = new ArrayList();
        for (X509Certificate encoded : list) {
            arrayList.add(encoded.getEncoded());
        }
        return arrayList;
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedElements(List<byte[]> list) {
        return encodeAsSequenceOfLengthPrefixedElements((byte[][]) list.toArray(new byte[list.size()][]));
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedElements(byte[][] bArr) {
        int i = 0;
        for (byte[] length : bArr) {
            i += length.length + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        for (byte[] bArr2 : bArr) {
            allocate.putInt(bArr2.length);
            allocate.put(bArr2);
        }
        return allocate.array();
    }

    private static byte[] encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(List<Pair<Integer, byte[]>> list) {
        int i = 0;
        for (Pair second : list) {
            i += ((byte[]) second.getSecond()).length + 12;
        }
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        for (Pair pair : list) {
            byte[] bArr = (byte[]) pair.getSecond();
            allocate.putInt(bArr.length + 8);
            allocate.putInt(((Integer) pair.getFirst()).intValue());
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    private static ByteBuffer getByteBuffer(ByteBuffer byteBuffer, int i) {
        if (i >= 0) {
            int limit = byteBuffer.limit();
            ByteBuffer position = byteBuffer.position();
            i += position;
            if (i < position || i > limit) {
                throw new BufferUnderflowException();
            }
            byteBuffer.limit(i);
            try {
                position = byteBuffer.slice();
                position.order(byteBuffer.order());
                byteBuffer.position(i);
                return position;
            } finally {
                byteBuffer.limit(limit);
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("size: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private static Pair<String, ? extends AlgorithmParameterSpec> getSignatureAlgorithmJcaSignatureAlgorithm(int i) {
        if (i == 513) {
            return Pair.create("SHA256withECDSA", null);
        }
        if (i == SIGNATURE_ECDSA_WITH_SHA512) {
            return Pair.create("SHA512withECDSA", null);
        }
        if (i == SIGNATURE_DSA_WITH_SHA256) {
            return Pair.create("SHA256withDSA", null);
        }
        if (i == SIGNATURE_DSA_WITH_SHA512) {
            return Pair.create("SHA512withDSA", null);
        }
        switch (i) {
            case 257:
                return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
            case 258:
                return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
            case 259:
                return Pair.create("SHA256withRSA", null);
            case SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512 /*260*/:
                return Pair.create("SHA512withRSA", null);
            default:
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown signature algorithm: 0x");
                stringBuilder.append(Long.toHexString((long) (i & -1)));
                throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private static int getSignatureAlgorithmContentDigestAlgorithm(int i) {
        if (i != 513) {
            if (i != SIGNATURE_ECDSA_WITH_SHA512) {
                if (i != SIGNATURE_DSA_WITH_SHA256) {
                    if (i != SIGNATURE_DSA_WITH_SHA512) {
                        switch (i) {
                            case 257:
                            case 259:
                                break;
                            case 258:
                            case SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512 /*260*/:
                                break;
                            default:
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Unknown signature algorithm: 0x");
                                stringBuilder.append(Long.toHexString((long) (i & -1)));
                                throw new IllegalArgumentException(stringBuilder.toString());
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    private static String getContentDigestAlgorithmJcaDigestAlgorithm(int i) {
        if (i == 0) {
            return "SHA-256";
        }
        if (i == 1) {
            return "SHA-512";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown content digest algorthm: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static int getContentDigestAlgorithmOutputSizeBytes(int i) {
        if (i == 0) {
            return 32;
        }
        if (i == 1) {
            return 64;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown content digest algorthm: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
