package com.seven.movie.hotfix.pack.signing;

import com.seven.movie.hotfix.pack.signing.ApkSignerV2;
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
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.cert.jcajce.JcaCertStore;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSProcessableByteArray;
import org.bouncycastle.cms.CMSSignedDataGenerator;
import org.bouncycastle.cms.CMSTypedData;
import org.bouncycastle.cms.jcajce.JcaSignerInfoGeneratorBuilder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;
import org.bouncycastle.util.encoders.Base64;

/* loaded from: classes12.dex */
public class SignApk {
    private static final String APK_SIG_SCHEME_V2_DIGEST_ALGORITHM = "SHA-256";
    private static final String CERT_SF_MULTI_NAME = "META-INF/CERT%d.SF";
    private static final String CERT_SF_NAME = "META-INF/CERT.SF";
    private static final String CERT_SIG_MULTI_NAME = "META-INF/CERT%d.%s";
    private static final String CERT_SIG_NAME = "META-INF/CERT.%s";
    private static final int USE_SHA1 = 1;
    private static final int USE_SHA256 = 2;
    private static final Pattern stripPattern = Pattern.compile("^(META-INF/((.*)[.](SF|RSA|DSA|EC)|com/android/otacert))|(" + Pattern.quote("META-INF/MANIFEST.MF") + ")$");

    private static int getDigestAlgorithm(X509Certificate x509Certificate) {
        String upperCase = x509Certificate.getSigAlgName().toUpperCase(Locale.US);
        if ("SHA1WITHRSA".equals(upperCase) || "MD5WITHRSA".equals(upperCase)) {
            return 1;
        }
        if (upperCase.startsWith("SHA256WITH")) {
            return 2;
        }
        throw new IllegalArgumentException("unsupported signature algorithm \"" + upperCase + "\" in cert [" + x509Certificate.getSubjectDN());
    }

    private static String getSignatureAlgorithm(X509Certificate x509Certificate) {
        String upperCase = x509Certificate.getPublicKey().getAlgorithm().toUpperCase(Locale.US);
        if ("RSA".equalsIgnoreCase(upperCase)) {
            return getDigestAlgorithm(x509Certificate) == 2 ? "SHA256withRSA" : "SHA1withRSA";
        }
        if ("EC".equalsIgnoreCase(upperCase)) {
            return "SHA256withECDSA";
        }
        throw new IllegalArgumentException("unsupported key type: " + upperCase);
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
        MessageDigest instance2 = (i & 2) != 0 ? MessageDigest.getInstance("SHA256") : null;
        byte[] bArr = new byte[4096];
        TreeMap treeMap = new TreeMap();
        Enumeration<JarEntry> entries = jarMap.entries();
        while (entries.hasMoreElements()) {
            JarEntry nextElement = entries.nextElement();
            treeMap.put(nextElement.getName(), nextElement);
        }
        for (JarEntry jarEntry : treeMap.values()) {
            String name = jarEntry.getName();
            if (!jarEntry.isDirectory() && !stripPattern.matcher(name).matches()) {
                InputStream inputStream = jarMap.getInputStream(jarEntry);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    if (instance != null) {
                        instance.update(bArr, 0, read);
                    }
                    if (instance2 != null) {
                        instance2.update(bArr, 0, read);
                    }
                }
                Attributes attributes = manifest != null ? manifest.getAttributes(name) : null;
                Attributes attributes2 = attributes != null ? new Attributes(attributes) : new Attributes();
                Iterator<Object> it2 = attributes2.keySet().iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if ((next instanceof Attributes.Name) && next.toString().toLowerCase(Locale.US).endsWith("-digest")) {
                        it2.remove();
                    }
                }
                if (instance != null) {
                    attributes2.putValue("SHA1-Digest", new String(Base64.encode(instance.digest()), "ASCII"));
                }
                if (instance2 != null) {
                    attributes2.putValue("SHA-256-Digest", new String(Base64.encode(instance2.digest()), "ASCII"));
                }
                manifest2.getEntries().put(name, attributes2);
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
        PrintStream printStream = new PrintStream(new DigestOutputStream(new ByteArrayOutputStream(), instance), true, "UTF-8");
        manifest.write(printStream);
        printStream.flush();
        mainAttributes.putValue(i == 2 ? "SHA-256-Digest-Manifest" : "SHA1-Digest-Manifest", new String(Base64.encode(instance.digest()), "ASCII"));
        for (Map.Entry<String, Attributes> entry : manifest.getEntries().entrySet()) {
            printStream.print("Name: " + entry.getKey() + "\r\n");
            for (Map.Entry<Object, Object> entry2 : entry.getValue().entrySet()) {
                printStream.print(entry2.getKey() + ": " + entry2.getValue() + "\r\n");
            }
            printStream.print("\r\n");
            printStream.flush();
            Attributes attributes = new Attributes();
            attributes.putValue(i == 2 ? "SHA-256-Digest" : "SHA1-Digest", new String(Base64.encode(instance.digest()), "ASCII"));
            manifest2.getEntries().put(entry.getKey(), attributes);
        }
        CountOutputStream countOutputStream = new CountOutputStream(outputStream);
        manifest2.write(countOutputStream);
        if (countOutputStream.size() % 1024 == 0) {
            countOutputStream.write(13);
            countOutputStream.write(10);
        }
    }

    private static void writeSignatureBlock(CMSTypedData cMSTypedData, X509Certificate x509Certificate, PrivateKey privateKey, OutputStream outputStream) throws IOException, CertificateEncodingException, OperatorCreationException, CMSException {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(x509Certificate);
        JcaCertStore jcaCertStore = new JcaCertStore(arrayList);
        CMSSignedDataGenerator cMSSignedDataGenerator = new CMSSignedDataGenerator();
        cMSSignedDataGenerator.addSignerInfoGenerator(new JcaSignerInfoGeneratorBuilder(new JcaDigestCalculatorProviderBuilder().build()).setDirectSignature(true).build(new JcaContentSignerBuilder(getSignatureAlgorithm(x509Certificate)).build(privateKey), x509Certificate));
        cMSSignedDataGenerator.addCertificates(jcaCertStore);
        ASN1InputStream aSN1InputStream = new ASN1InputStream(cMSSignedDataGenerator.generate(cMSTypedData, false).getEncoded());
        try {
            ASN1OutputStream.create(outputStream, ASN1Encoding.DER).writeObject(aSN1InputStream.readObject());
            aSN1InputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    aSN1InputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    private static void copyFiles(Manifest manifest, JarMap jarMap, JarOutputStream jarOutputStream, long j, int i) throws IOException {
        int i2;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList(manifest.getEntries().keySet());
        Collections.sort(arrayList);
        Iterator it2 = arrayList.iterator();
        long j2 = 0;
        boolean z = true;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            JarEntry jarEntry = jarMap.getJarEntry(str);
            if (jarEntry.getMethod() == 0) {
                JarEntry jarEntry2 = new JarEntry(jarEntry);
                jarEntry2.setTime(j);
                jarEntry2.setComment(null);
                jarEntry2.setExtra(null);
                j2 += jarEntry2.getName().length() + 30;
                if (z) {
                    j2 += 4;
                    i2 = i;
                    z = false;
                } else {
                    i2 = i;
                }
                int storedEntryDataAlignment = getStoredEntryDataAlignment(str, i2);
                if (storedEntryDataAlignment > 0) {
                    long j3 = j2 % storedEntryDataAlignment;
                    if (j3 != 0) {
                        int i3 = storedEntryDataAlignment - ((int) j3);
                        jarEntry2.setExtra(new byte[i3]);
                        j2 += i3;
                    }
                }
                jarOutputStream.putNextEntry(jarEntry2);
                InputStream inputStream = jarMap.getInputStream(jarEntry);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    jarOutputStream.write(bArr, 0, read);
                    j2 += read;
                }
                jarOutputStream.flush();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            JarEntry jarEntry3 = jarMap.getJarEntry(str2);
            if (jarEntry3.getMethod() != 0) {
                JarEntry jarEntry4 = new JarEntry(str2);
                jarEntry4.setTime(j);
                jarOutputStream.putNextEntry(jarEntry4);
                InputStream inputStream2 = jarMap.getInputStream(jarEntry3);
                while (true) {
                    int read2 = inputStream2.read(bArr);
                    if (read2 <= 0) {
                        break;
                    }
                    jarOutputStream.write(bArr, 0, read2);
                }
                jarOutputStream.flush();
            }
        }
    }

    private static int getStoredEntryDataAlignment(String str, int i) {
        if (i <= 0) {
            return 0;
        }
        if (str.endsWith(".so")) {
            return 4096;
        }
        return i;
    }

    private static void signFile(Manifest manifest, X509Certificate[] x509CertificateArr, PrivateKey[] privateKeyArr, long j, JarOutputStream jarOutputStream) throws Exception {
        JarEntry jarEntry = new JarEntry("META-INF/MANIFEST.MF");
        jarEntry.setTime(j);
        jarOutputStream.putNextEntry(jarEntry);
        manifest.write(jarOutputStream);
        int length = x509CertificateArr.length;
        for (int i = 0; i < length; i++) {
            JarEntry jarEntry2 = new JarEntry(length == 1 ? CERT_SF_NAME : String.format(Locale.US, CERT_SF_MULTI_NAME, Integer.valueOf(i)));
            jarEntry2.setTime(j);
            jarOutputStream.putNextEntry(jarEntry2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            writeSignatureFile(manifest, byteArrayOutputStream, getDigestAlgorithm(x509CertificateArr[i]));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            jarOutputStream.write(byteArray);
            String algorithm = x509CertificateArr[i].getPublicKey().getAlgorithm();
            JarEntry jarEntry3 = new JarEntry(length == 1 ? String.format(CERT_SIG_NAME, algorithm) : String.format(Locale.US, CERT_SIG_MULTI_NAME, Integer.valueOf(i), algorithm));
            jarEntry3.setTime(j);
            jarOutputStream.putNextEntry(jarEntry3);
            writeSignatureBlock(new CMSProcessableByteArray(byteArray), x509CertificateArr[i], privateKeyArr[i], jarOutputStream);
        }
    }

    private static List<ApkSignerV2.SignerConfig> createV2SignerConfigs(PrivateKey[] privateKeyArr, X509Certificate[] x509CertificateArr, String[] strArr) throws InvalidKeyException {
        if (privateKeyArr.length == x509CertificateArr.length) {
            ArrayList arrayList = new ArrayList(privateKeyArr.length);
            for (int i = 0; i < privateKeyArr.length; i++) {
                PrivateKey privateKey = privateKeyArr[i];
                X509Certificate x509Certificate = x509CertificateArr[i];
                PublicKey publicKey = x509Certificate.getPublicKey();
                String algorithm = privateKey.getAlgorithm();
                if (algorithm.equalsIgnoreCase(publicKey.getAlgorithm())) {
                    ApkSignerV2.SignerConfig signerConfig = new ApkSignerV2.SignerConfig();
                    signerConfig.privateKey = privateKey;
                    signerConfig.certificates = Collections.singletonList(x509Certificate);
                    ArrayList arrayList2 = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        try {
                            arrayList2.add(Integer.valueOf(getV2SignatureAlgorithm(algorithm, str)));
                        } catch (IllegalArgumentException e) {
                            throw new InvalidKeyException("Unsupported key and digest algorithm combination for signer #" + (i + 1), e);
                        }
                    }
                    signerConfig.signatureAlgorithms = arrayList2;
                    arrayList.add(signerConfig);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Key algorithm of private key #");
                    int i2 = i + 1;
                    sb.append(i2);
                    sb.append(" does not match key algorithm of public key #");
                    sb.append(i2);
                    sb.append(": ");
                    sb.append(algorithm);
                    sb.append(" vs ");
                    sb.append(publicKey.getAlgorithm());
                    throw new InvalidKeyException(sb.toString());
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("The number of private keys must match the number of certificates: " + privateKeyArr.length + " vs" + x509CertificateArr.length);
    }

    private static int getV2SignatureAlgorithm(String str, String str2) {
        if ("SHA-256".equalsIgnoreCase(str2)) {
            if ("RSA".equalsIgnoreCase(str)) {
                return 259;
            }
            if ("EC".equalsIgnoreCase(str)) {
                return 513;
            }
            if ("DSA".equalsIgnoreCase(str)) {
                return ApkSignerV2.SIGNATURE_DSA_WITH_SHA256;
            }
            throw new IllegalArgumentException("Unsupported key algorithm: " + str);
        } else if (!"SHA-512".equalsIgnoreCase(str2)) {
            throw new IllegalArgumentException("Unsupported digest algorithm: " + str2);
        } else if ("RSA".equalsIgnoreCase(str)) {
            return ApkSignerV2.SIGNATURE_RSA_PKCS1_V1_5_WITH_SHA512;
        } else {
            if ("EC".equalsIgnoreCase(str)) {
                return ApkSignerV2.SIGNATURE_ECDSA_WITH_SHA512;
            }
            if ("DSA".equalsIgnoreCase(str)) {
                return ApkSignerV2.SIGNATURE_DSA_WITH_SHA512;
            }
            throw new IllegalArgumentException("Unsupported key algorithm: " + str);
        }
    }

    public static void sign(X509Certificate x509Certificate, PrivateKey privateKey, JarMap jarMap, FileOutputStream fileOutputStream) throws Exception {
        ByteBuffer[] sign;
        X509Certificate[] x509CertificateArr = {x509Certificate};
        long offset = 1230768000000L - TimeZone.getDefault().getOffset(1230768000000L);
        PrivateKey[] privateKeyArr = {privateKey};
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        JarOutputStream jarOutputStream = new JarOutputStream(byteArrayOutputStream);
        jarOutputStream.setLevel(9);
        Manifest addDigestsToManifest = addDigestsToManifest(jarMap, getDigestAlgorithm(x509CertificateArr[0]) | 0);
        copyFiles(addDigestsToManifest, jarMap, jarOutputStream, offset, 4);
        signFile(addDigestsToManifest, x509CertificateArr, privateKeyArr, offset, jarOutputStream);
        jarOutputStream.close();
        ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        byteArrayOutputStream.reset();
        for (ByteBuffer byteBuffer : ApkSignerV2.sign(wrap, createV2SignerConfigs(privateKeyArr, x509CertificateArr, new String[]{"SHA-256"}))) {
            fileOutputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.limit());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes12.dex */
    public static class CountOutputStream extends FilterOutputStream {
        private int mCount = 0;

        public CountOutputStream(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            super.write(i);
            this.mCount++;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            super.write(bArr, i, i2);
            this.mCount += i2;
        }

        public int size() {
            return this.mCount;
        }
    }
}
