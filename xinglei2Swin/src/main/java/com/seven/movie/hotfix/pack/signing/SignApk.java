package com.seven.movie.hotfix.pack.signing;

import com.seven.movie.hotfix.pack.signing.ApkSignerV2.SignerConfig;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.security.DigestOutputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.jar.Attributes;
import java.util.jar.Attributes.Name;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import org.bouncycastle.cms.CMSProcessableByteArray;
import org.bouncycastle.util.encoders.Base64;

public class SignApk {
    private static final String APK_SIG_SCHEME_V2_DIGEST_ALGORITHM = "SHA-256";
    private static final String CERT_SF_MULTI_NAME = "META-INF/CERT%d.SF";
    private static final String CERT_SF_NAME = "META-INF/CERT.SF";
    private static final String CERT_SIG_MULTI_NAME = "META-INF/CERT%d.%s";
    private static final String CERT_SIG_NAME = "META-INF/CERT.%s";
    private static final int USE_SHA1 = 1;
    private static final int USE_SHA256 = 2;
    private static final Pattern stripPattern;

    private static class CountOutputStream extends FilterOutputStream {
        private int mCount = null;

        public CountOutputStream(OutputStream outputStream) {
            super(outputStream);
        }

        public void write(int i) throws IOException {
            super.write(i);
            this.mCount++;
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
            super.write(bArr, i, i2);
            this.mCount += i2;
        }

        public int size() {
            return this.mCount;
        }
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("^(META-INF/((.*)[.](SF|RSA|DSA|EC)|com/android/otacert))|(");
        stringBuilder.append(Pattern.quote("META-INF/MANIFEST.MF"));
        stringBuilder.append(")$");
        stripPattern = Pattern.compile(stringBuilder.toString());
    }

    private static int getDigestAlgorithm(X509Certificate x509Certificate) {
        String toUpperCase = x509Certificate.getSigAlgName().toUpperCase(Locale.US);
        if (!"SHA1WITHRSA".equals(toUpperCase)) {
            if (!"MD5WITHRSA".equals(toUpperCase)) {
                if (toUpperCase.startsWith("SHA256WITH")) {
                    return 2;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unsupported signature algorithm \"");
                stringBuilder.append(toUpperCase);
                stringBuilder.append("\" in cert [");
                stringBuilder.append(x509Certificate.getSubjectDN());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return 1;
    }

    private static String getSignatureAlgorithm(X509Certificate x509Certificate) {
        String toUpperCase = x509Certificate.getPublicKey().getAlgorithm().toUpperCase(Locale.US);
        if ("RSA".equalsIgnoreCase(toUpperCase)) {
            return getDigestAlgorithm(x509Certificate) == 2 ? "SHA256withRSA" : "SHA1withRSA";
        } else {
            if ("EC".equalsIgnoreCase(toUpperCase) != null) {
                return "SHA256withECDSA";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unsupported key type: ");
            stringBuilder.append(toUpperCase);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private static Manifest addDigestsToManifest(JarMap jarMap, int i) throws IOException, GeneralSecurityException {
        Manifest manifest = jarMap.getManifest();
        Manifest manifest2 = new Manifest();
        Attributes mainAttributes = manifest2.getMainAttributes();
        if (manifest != null) {
            mainAttributes.putAll(manifest.getMainAttributes());
        } else {
            mainAttributes.putValue("Manifest-Version", "1.0");
            mainAttributes.putValue("Created-By", "1.0 (Android SignApk)");
        }
        MessageDigest instance = (i & 1) != 0 ? MessageDigest.getInstance("SHA1") : null;
        if ((i & 2) != 0) {
            i = MessageDigest.getInstance("SHA256");
        } else {
            i = 0;
        }
        byte[] bArr = new byte[4096];
        TreeMap treeMap = new TreeMap();
        Enumeration entries = jarMap.entries();
        while (entries.hasMoreElements()) {
            JarEntry jarEntry = (JarEntry) entries.nextElement();
            treeMap.put(jarEntry.getName(), jarEntry);
        }
        for (JarEntry jarEntry2 : treeMap.values()) {
            Object name = jarEntry2.getName();
            if (!(jarEntry2.isDirectory() || stripPattern.matcher(name).matches())) {
                Attributes attributes;
                InputStream inputStream = jarMap.getInputStream(jarEntry2);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    if (instance != null) {
                        instance.update(bArr, 0, read);
                    }
                    if (i != 0) {
                        i.update(bArr, 0, read);
                    }
                }
                if ((manifest != null ? manifest.getAttributes(name) : null) != null) {
                    attributes = new Attributes(manifest != null ? manifest.getAttributes(name) : null);
                } else {
                    attributes = new Attributes();
                }
                Iterator it = attributes.keySet().iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof Name) {
                        if (next.toString().toLowerCase(Locale.US).endsWith("-digest")) {
                            it.remove();
                        }
                    }
                }
                String str = "ASCII";
                if (instance != null) {
                    attributes.putValue("SHA1-Digest", new String(Base64.encode(instance.digest()), str));
                }
                if (i != 0) {
                    attributes.putValue("SHA-256-Digest", new String(Base64.encode(i.digest()), str));
                }
                manifest2.getEntries().put(name, attributes);
            }
        }
        return manifest2;
    }

    private static void writeSignatureFile(Manifest manifest, OutputStream outputStream, int i) throws IOException, GeneralSecurityException {
        Manifest manifest2 = new Manifest();
        Attributes mainAttributes = manifest2.getMainAttributes();
        mainAttributes.putValue("Signature-Version", "1.0");
        mainAttributes.putValue("Created-By", "1.0 (Android SignApk)");
        mainAttributes.putValue(ApkSignerV2.SF_ATTRIBUTE_ANDROID_APK_SIGNED_NAME, "2");
        MessageDigest instance = MessageDigest.getInstance(i == 2 ? "SHA256" : "SHA1");
        OutputStream printStream = new PrintStream(new DigestOutputStream(new ByteArrayOutputStream(), instance), true, "UTF-8");
        manifest.write(printStream);
        printStream.flush();
        String str = "ASCII";
        mainAttributes.putValue(i == 2 ? "SHA-256-Digest-Manifest" : "SHA1-Digest-Manifest", new String(Base64.encode(instance.digest()), str));
        for (Entry entry : manifest.getEntries().entrySet()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Name: ");
            stringBuilder.append((String) entry.getKey());
            String str2 = "\r\n";
            stringBuilder.append(str2);
            printStream.print(stringBuilder.toString());
            for (Entry entry2 : ((Attributes) entry.getValue()).entrySet()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(entry2.getKey());
                stringBuilder2.append(": ");
                stringBuilder2.append(entry2.getValue());
                stringBuilder2.append(str2);
                printStream.print(stringBuilder2.toString());
            }
            printStream.print(str2);
            printStream.flush();
            Attributes attributes = new Attributes();
            attributes.putValue(i == 2 ? "SHA-256-Digest" : "SHA1-Digest", new String(Base64.encode(instance.digest()), str));
            manifest2.getEntries().put(entry.getKey(), attributes);
        }
        manifest = new CountOutputStream(outputStream);
        manifest2.write(manifest);
        if (manifest.size() % 1024 == null) {
            manifest.write(13);
            manifest.write(10);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void writeSignatureBlock(org.bouncycastle.cms.CMSTypedData r5, java.security.cert.X509Certificate r6, java.security.PrivateKey r7, java.io.OutputStream r8) throws java.io.IOException, java.security.cert.CertificateEncodingException, org.bouncycastle.operator.OperatorCreationException, org.bouncycastle.cms.CMSException {
        /*
        r0 = new java.util.ArrayList;
        r1 = 1;
        r0.<init>(r1);
        r0.add(r6);
        r2 = new org.bouncycastle.cert.jcajce.JcaCertStore;
        r2.<init>(r0);
        r0 = new org.bouncycastle.cms.CMSSignedDataGenerator;
        r0.<init>();
        r3 = new org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
        r4 = getSignatureAlgorithm(r6);
        r3.<init>(r4);
        r7 = r3.build(r7);
        r3 = new org.bouncycastle.cms.jcajce.JcaSignerInfoGeneratorBuilder;
        r4 = new org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;
        r4.<init>();
        r4 = r4.build();
        r3.<init>(r4);
        r1 = r3.setDirectSignature(r1);
        r6 = r1.build(r7, r6);
        r0.addSignerInfoGenerator(r6);
        r0.addCertificates(r2);
        r6 = 0;
        r5 = r0.generate(r5, r6);
        r6 = new org.bouncycastle.asn1.ASN1InputStream;
        r5 = r5.getEncoded();
        r6.<init>(r5);
        r5 = "DER";
        r5 = org.bouncycastle.asn1.ASN1OutputStream.create(r8, r5);	 Catch:{ all -> 0x005b }
        r7 = r6.readObject();	 Catch:{ all -> 0x005b }
        r5.writeObject(r7);	 Catch:{ all -> 0x005b }
        r6.close();
        return;
    L_0x005b:
        r5 = move-exception;
        throw r5;	 Catch:{ all -> 0x005d }
    L_0x005d:
        r7 = move-exception;
        r6.close();	 Catch:{ all -> 0x0062 }
        goto L_0x0066;
    L_0x0062:
        r6 = move-exception;
        r5.addSuppressed(r6);
    L_0x0066:
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.signing.SignApk.writeSignatureBlock(org.bouncycastle.cms.CMSTypedData, java.security.cert.X509Certificate, java.security.PrivateKey, java.io.OutputStream):void");
    }

    private static void copyFiles(Manifest manifest, JarMap jarMap, JarOutputStream jarOutputStream, long j, int i) throws IOException {
        int i2;
        JarMap jarMap2 = jarMap;
        JarOutputStream jarOutputStream2 = jarOutputStream;
        long j2 = j;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList(manifest.getEntries().keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        long j3 = 0;
        Object obj = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            ZipEntry jarEntry = jarMap2.getJarEntry(str);
            if (jarEntry.getMethod() == 0) {
                ZipEntry jarEntry2 = new JarEntry(jarEntry);
                jarEntry2.setTime(j2);
                jarEntry2.setComment(null);
                jarEntry2.setExtra(null);
                j3 += (long) (jarEntry2.getName().length() + 30);
                if (obj != null) {
                    j3 += 4;
                    i2 = i;
                    obj = null;
                } else {
                    i2 = i;
                }
                int storedEntryDataAlignment = getStoredEntryDataAlignment(str, i2);
                if (storedEntryDataAlignment > 0) {
                    long j4 = j3 % ((long) storedEntryDataAlignment);
                    if (j4 != 0) {
                        storedEntryDataAlignment -= (int) j4;
                        jarEntry2.setExtra(new byte[storedEntryDataAlignment]);
                        j3 += (long) storedEntryDataAlignment;
                    }
                }
                jarOutputStream2.putNextEntry(jarEntry2);
                InputStream inputStream = jarMap2.getInputStream(jarEntry);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    jarOutputStream2.write(bArr, 0, read);
                    j3 += (long) read;
                }
                jarOutputStream.flush();
            }
        }
        it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ZipEntry jarEntry3 = jarMap2.getJarEntry(str2);
            if (jarEntry3.getMethod() != 0) {
                ZipEntry jarEntry4 = new JarEntry(str2);
                jarEntry4.setTime(j2);
                jarOutputStream2.putNextEntry(jarEntry4);
                InputStream inputStream2 = jarMap2.getInputStream(jarEntry3);
                while (true) {
                    i2 = inputStream2.read(bArr);
                    if (i2 <= 0) {
                        break;
                    }
                    jarOutputStream2.write(bArr, 0, i2);
                }
                jarOutputStream.flush();
            }
        }
    }

    private static int getStoredEntryDataAlignment(String str, int i) {
        if (i <= 0) {
            return null;
        }
        return str.endsWith(".so") != null ? 4096 : i;
    }

    private static void signFile(Manifest manifest, X509Certificate[] x509CertificateArr, PrivateKey[] privateKeyArr, long j, JarOutputStream jarOutputStream) throws Exception {
        ZipEntry jarEntry = new JarEntry("META-INF/MANIFEST.MF");
        jarEntry.setTime(j);
        jarOutputStream.putNextEntry(jarEntry);
        manifest.write(jarOutputStream);
        int length = x509CertificateArr.length;
        for (int i = 0; i < length; i++) {
            String str;
            String format;
            if (length == 1) {
                str = CERT_SF_NAME;
            } else {
                str = String.format(Locale.US, CERT_SF_MULTI_NAME, new Object[]{Integer.valueOf(i)});
            }
            ZipEntry jarEntry2 = new JarEntry(str);
            jarEntry2.setTime(j);
            jarOutputStream.putNextEntry(jarEntry2);
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            writeSignatureFile(manifest, byteArrayOutputStream, getDigestAlgorithm(x509CertificateArr[i]));
            byte[] toByteArray = byteArrayOutputStream.toByteArray();
            jarOutputStream.write(toByteArray);
            str = x509CertificateArr[i].getPublicKey().getAlgorithm();
            if (length == 1) {
                format = String.format(CERT_SIG_NAME, new Object[]{str});
            } else {
                format = String.format(Locale.US, CERT_SIG_MULTI_NAME, new Object[]{Integer.valueOf(i), str});
            }
            ZipEntry jarEntry3 = new JarEntry(format);
            jarEntry3.setTime(j);
            jarOutputStream.putNextEntry(jarEntry3);
            writeSignatureBlock(new CMSProcessableByteArray(toByteArray), x509CertificateArr[i], privateKeyArr[i], jarOutputStream);
        }
    }

    private static List<SignerConfig> createV2SignerConfigs(PrivateKey[] privateKeyArr, X509Certificate[] x509CertificateArr, String[] strArr) throws InvalidKeyException {
        if (privateKeyArr.length == x509CertificateArr.length) {
            List<SignerConfig> arrayList = new ArrayList(privateKeyArr.length);
            int i = 0;
            while (i < privateKeyArr.length) {
                PrivateKey privateKey = privateKeyArr[i];
                X509Certificate x509Certificate = x509CertificateArr[i];
                PublicKey publicKey = x509Certificate.getPublicKey();
                String algorithm = privateKey.getAlgorithm();
                if (algorithm.equalsIgnoreCase(publicKey.getAlgorithm())) {
                    SignerConfig signerConfig = new SignerConfig();
                    signerConfig.privateKey = privateKey;
                    signerConfig.certificates = Collections.singletonList(x509Certificate);
                    List arrayList2 = new ArrayList(strArr.length);
                    int length = strArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        try {
                            arrayList2.add(Integer.valueOf(getV2SignatureAlgorithm(algorithm, strArr[i2])));
                            i2++;
                        } catch (PrivateKey[] privateKeyArr2) {
                            strArr = new StringBuilder();
                            strArr.append("Unsupported key and digest algorithm combination for signer #");
                            strArr.append(i + 1);
                            throw new InvalidKeyException(strArr.toString(), privateKeyArr2);
                        }
                    }
                    signerConfig.signatureAlgorithms = arrayList2;
                    arrayList.add(signerConfig);
                    i++;
                } else {
                    x509CertificateArr = new StringBuilder();
                    x509CertificateArr.append("Key algorithm of private key #");
                    i++;
                    x509CertificateArr.append(i);
                    x509CertificateArr.append(" does not match key algorithm of public key #");
                    x509CertificateArr.append(i);
                    x509CertificateArr.append(": ");
                    x509CertificateArr.append(algorithm);
                    x509CertificateArr.append(" vs ");
                    x509CertificateArr.append(publicKey.getAlgorithm());
                    throw new InvalidKeyException(x509CertificateArr.toString());
                }
            }
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The number of private keys must match the number of certificates: ");
        stringBuilder.append(privateKeyArr2.length);
        stringBuilder.append(" vs");
        stringBuilder.append(x509CertificateArr.length);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static int getV2SignatureAlgorithm(String str, String str2) {
        String str3 = "Unsupported key algorithm: ";
        String str4 = "DSA";
        String str5 = "EC";
        String str6 = "RSA";
        StringBuilder stringBuilder;
        if ("SHA-256".equalsIgnoreCase(str2)) {
            if (str6.equalsIgnoreCase(str) != null) {
                return 259;
            }
            if (str5.equalsIgnoreCase(str) != null) {
                return 513;
            }
            if (str4.equalsIgnoreCase(str) != null) {
                return ApkSignerV2.SIGNATURE_DSA_WITH_SHA256;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (!"SHA-512".equalsIgnoreCase(str2)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported digest algorithm: ");
            stringBuilder.append(str2);
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (str6.equalsIgnoreCase(str) != null) {
            return ApkSignerV2.SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512;
        } else {
            if (str5.equalsIgnoreCase(str) != null) {
                return ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512;
            }
            if (str4.equalsIgnoreCase(str) != null) {
                return ApkSignerV2.SIGNATURE_DSA_WITH_SHA512;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public static void sign(X509Certificate x509Certificate, PrivateKey privateKey, JarMap jarMap, FileOutputStream fileOutputStream) throws Exception {
        X509Certificate[] x509CertificateArr = new X509Certificate[1];
        int i = 0;
        x509CertificateArr[0] = x509Certificate;
        int digestAlgorithm = getDigestAlgorithm(x509CertificateArr[0]) | 0;
        long offset = 1230768000000L - ((long) TimeZone.getDefault().getOffset(1230768000000L));
        PrivateKey[] privateKeyArr = new PrivateKey[]{privateKey};
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        JarOutputStream jarOutputStream = new JarOutputStream(byteArrayOutputStream);
        jarOutputStream.setLevel(9);
        Manifest addDigestsToManifest = addDigestsToManifest(jarMap, digestAlgorithm);
        copyFiles(addDigestsToManifest, jarMap, jarOutputStream, offset, 4);
        JarOutputStream jarOutputStream2 = jarOutputStream;
        signFile(addDigestsToManifest, x509CertificateArr, privateKeyArr, offset, jarOutputStream2);
        jarOutputStream2.close();
        ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.reset();
        ByteBuffer[] sign = ApkSignerV2.sign(wrap, createV2SignerConfigs(privateKeyArr, x509CertificateArr, new String[]{"SHA-256"}));
        digestAlgorithm = sign.length;
        while (i < digestAlgorithm) {
            ByteBuffer byteBuffer = sign[i];
            fileOutputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.limit());
            i++;
        }
    }
}
