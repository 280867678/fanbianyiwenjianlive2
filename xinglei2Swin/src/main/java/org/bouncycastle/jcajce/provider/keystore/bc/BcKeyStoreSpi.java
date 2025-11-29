package org.bouncycastle.jcajce.provider.keystore.bc;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.generators.PKCS12ParametersGenerator;
import org.bouncycastle.crypto.io.MacInputStream;
import org.bouncycastle.crypto.io.MacOutputStream;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.io.CipherOutputStream;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.io.TeeOutputStream;

public class BcKeyStoreSpi extends KeyStoreSpi implements BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    private static final String KEY_CIPHER = "PBEWithSHAAnd3-KeyTripleDES-CBC";
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    private static final int KEY_SALT_SIZE = 20;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 1024;
    static final int NULL = 0;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final String STORE_CIPHER = "PBEWithSHAAndTwofish-CBC";
    private static final int STORE_SALT_SIZE = 20;
    private static final int STORE_VERSION = 2;
    private final JcaJceHelper helper = new BCJcaJceHelper();
    protected SecureRandom random = CryptoServicesRegistrar.getSecureRandom();
    protected Hashtable table = new Hashtable();
    protected int version;

    private static class BCKeyStoreException extends KeyStoreException {
        private final Exception cause;

        public BCKeyStoreException(String str, Exception exception) {
            super(str);
            this.cause = exception;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    private class StoreEntry {
        String alias;
        Certificate[] certChain;
        Date date;
        Object obj;
        int type;

        StoreEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws Exception {
            this.date = new Date();
            this.type = 4;
            this.alias = str;
            this.certChain = certificateArr;
            byte[] bArr = new byte[20];
            BcKeyStoreSpi.this.random.nextBytes(bArr);
            int nextInt = (BcKeyStoreSpi.this.random.nextInt() & 1023) + 1024;
            OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            OutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
            dataOutputStream.writeInt(nextInt);
            DataOutputStream dataOutputStream2 = new DataOutputStream(new CipherOutputStream(dataOutputStream, BcKeyStoreSpi.this.makePBECipher(BcKeyStoreSpi.KEY_CIPHER, 1, cArr, bArr, nextInt)));
            BcKeyStoreSpi.this.encodeKey(key, dataOutputStream2);
            dataOutputStream2.close();
            this.obj = byteArrayOutputStream.toByteArray();
        }

        StoreEntry(String str, Certificate certificate) {
            this.date = new Date();
            this.type = 1;
            this.alias = str;
            this.obj = certificate;
            this.certChain = null;
        }

        StoreEntry(String str, Date date, int i, Object obj) {
            this.date = new Date();
            this.alias = str;
            this.date = date;
            this.type = i;
            this.obj = obj;
        }

        StoreEntry(String str, Date date, int i, Object obj, Certificate[] certificateArr) {
            this.date = new Date();
            this.alias = str;
            this.date = date;
            this.type = i;
            this.obj = obj;
            this.certChain = certificateArr;
        }

        StoreEntry(String str, byte[] bArr, Certificate[] certificateArr) {
            this.date = new Date();
            this.type = 3;
            this.alias = str;
            this.obj = bArr;
            this.certChain = certificateArr;
        }

        String getAlias() {
            return this.alias;
        }

        Certificate[] getCertificateChain() {
            return this.certChain;
        }

        Date getDate() {
            return this.date;
        }

        Object getObject() {
            return this.obj;
        }

        java.lang.Object getObject(char[] r11) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r10 = this;
            r0 = "no match";
            if (r11 == 0) goto L_0x0007;
        L_0x0004:
            r1 = r11.length;
            if (r1 != 0) goto L_0x000e;
        L_0x0007:
            r1 = r10.obj;
            r2 = r1 instanceof java.security.Key;
            if (r2 == 0) goto L_0x000e;
        L_0x000d:
            return r1;
        L_0x000e:
            r1 = r10.type;
            r2 = 4;
            if (r1 != r2) goto L_0x0100;
        L_0x0013:
            r1 = new java.io.ByteArrayInputStream;
            r2 = r10.obj;
            r2 = (byte[]) r2;
            r1.<init>(r2);
            r2 = new java.io.DataInputStream;
            r2.<init>(r1);
            r1 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r7 = new byte[r1];	 Catch:{ Exception -> 0x00fa }
            r2.readFully(r7);	 Catch:{ Exception -> 0x00fa }
            r8 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r4 = "PBEWithSHAAnd3-KeyTripleDES-CBC";	 Catch:{ Exception -> 0x00fa }
            r5 = 2;	 Catch:{ Exception -> 0x00fa }
            r6 = r11;	 Catch:{ Exception -> 0x00fa }
            r1 = r3.makePBECipher(r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x00fa }
            r3 = new org.bouncycastle.jcajce.io.CipherInputStream;	 Catch:{ Exception -> 0x00fa }
            r3.<init>(r2, r1);	 Catch:{ Exception -> 0x00fa }
            r1 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x0049 }
            r2 = new java.io.DataInputStream;	 Catch:{ Exception -> 0x0049 }
            r2.<init>(r3);	 Catch:{ Exception -> 0x0049 }
            r11 = r1.decodeKey(r2);	 Catch:{ Exception -> 0x0049 }
            return r11;
        L_0x0049:
            r1 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x00fa }
            r2 = r10.obj;	 Catch:{ Exception -> 0x00fa }
            r2 = (byte[]) r2;	 Catch:{ Exception -> 0x00fa }
            r1.<init>(r2);	 Catch:{ Exception -> 0x00fa }
            r2 = new java.io.DataInputStream;	 Catch:{ Exception -> 0x00fa }
            r2.<init>(r1);	 Catch:{ Exception -> 0x00fa }
            r1 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r1 = new byte[r1];	 Catch:{ Exception -> 0x00fa }
            r2.readFully(r1);	 Catch:{ Exception -> 0x00fa }
            r9 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r4 = "BrokenPBEWithSHAAnd3-KeyTripleDES-CBC";	 Catch:{ Exception -> 0x00fa }
            r5 = 2;	 Catch:{ Exception -> 0x00fa }
            r6 = r11;	 Catch:{ Exception -> 0x00fa }
            r7 = r1;	 Catch:{ Exception -> 0x00fa }
            r8 = r9;	 Catch:{ Exception -> 0x00fa }
            r3 = r3.makePBECipher(r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x00fa }
            r4 = new org.bouncycastle.jcajce.io.CipherInputStream;	 Catch:{ Exception -> 0x00fa }
            r4.<init>(r2, r3);	 Catch:{ Exception -> 0x00fa }
            r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x0083 }
            r3 = new java.io.DataInputStream;	 Catch:{ Exception -> 0x0083 }
            r3.<init>(r4);	 Catch:{ Exception -> 0x0083 }
            r2 = r2.decodeKey(r3);	 Catch:{ Exception -> 0x0083 }
        L_0x0080:
            r7 = r1;
            r8 = r9;
            goto L_0x00bb;
        L_0x0083:
            r1 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x00fa }
            r2 = r10.obj;	 Catch:{ Exception -> 0x00fa }
            r2 = (byte[]) r2;	 Catch:{ Exception -> 0x00fa }
            r1.<init>(r2);	 Catch:{ Exception -> 0x00fa }
            r2 = new java.io.DataInputStream;	 Catch:{ Exception -> 0x00fa }
            r2.<init>(r1);	 Catch:{ Exception -> 0x00fa }
            r1 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r1 = new byte[r1];	 Catch:{ Exception -> 0x00fa }
            r2.readFully(r1);	 Catch:{ Exception -> 0x00fa }
            r9 = r2.readInt();	 Catch:{ Exception -> 0x00fa }
            r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r4 = "OldPBEWithSHAAnd3-KeyTripleDES-CBC";	 Catch:{ Exception -> 0x00fa }
            r5 = 2;	 Catch:{ Exception -> 0x00fa }
            r6 = r11;	 Catch:{ Exception -> 0x00fa }
            r7 = r1;	 Catch:{ Exception -> 0x00fa }
            r8 = r9;	 Catch:{ Exception -> 0x00fa }
            r3 = r3.makePBECipher(r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x00fa }
            r4 = new org.bouncycastle.jcajce.io.CipherInputStream;	 Catch:{ Exception -> 0x00fa }
            r4.<init>(r2, r3);	 Catch:{ Exception -> 0x00fa }
            r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r3 = new java.io.DataInputStream;	 Catch:{ Exception -> 0x00fa }
            r3.<init>(r4);	 Catch:{ Exception -> 0x00fa }
            r2 = r2.decodeKey(r3);	 Catch:{ Exception -> 0x00fa }
            goto L_0x0080;	 Catch:{ Exception -> 0x00fa }
        L_0x00bb:
            if (r2 == 0) goto L_0x00f4;	 Catch:{ Exception -> 0x00fa }
        L_0x00bd:
            r1 = new java.io.ByteArrayOutputStream;	 Catch:{ Exception -> 0x00fa }
            r1.<init>();	 Catch:{ Exception -> 0x00fa }
            r9 = new java.io.DataOutputStream;	 Catch:{ Exception -> 0x00fa }
            r9.<init>(r1);	 Catch:{ Exception -> 0x00fa }
            r3 = r7.length;	 Catch:{ Exception -> 0x00fa }
            r9.writeInt(r3);	 Catch:{ Exception -> 0x00fa }
            r9.write(r7);	 Catch:{ Exception -> 0x00fa }
            r9.writeInt(r8);	 Catch:{ Exception -> 0x00fa }
            r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r4 = "PBEWithSHAAnd3-KeyTripleDES-CBC";	 Catch:{ Exception -> 0x00fa }
            r5 = 1;	 Catch:{ Exception -> 0x00fa }
            r6 = r11;	 Catch:{ Exception -> 0x00fa }
            r11 = r3.makePBECipher(r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x00fa }
            r3 = new org.bouncycastle.jcajce.io.CipherOutputStream;	 Catch:{ Exception -> 0x00fa }
            r3.<init>(r9, r11);	 Catch:{ Exception -> 0x00fa }
            r11 = new java.io.DataOutputStream;	 Catch:{ Exception -> 0x00fa }
            r11.<init>(r3);	 Catch:{ Exception -> 0x00fa }
            r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this;	 Catch:{ Exception -> 0x00fa }
            r3.encodeKey(r2, r11);	 Catch:{ Exception -> 0x00fa }
            r11.close();	 Catch:{ Exception -> 0x00fa }
            r11 = r1.toByteArray();	 Catch:{ Exception -> 0x00fa }
            r10.obj = r11;	 Catch:{ Exception -> 0x00fa }
            return r2;	 Catch:{ Exception -> 0x00fa }
        L_0x00f4:
            r11 = new java.security.UnrecoverableKeyException;	 Catch:{ Exception -> 0x00fa }
            r11.<init>(r0);	 Catch:{ Exception -> 0x00fa }
            throw r11;	 Catch:{ Exception -> 0x00fa }
        L_0x00fa:
            r11 = new java.security.UnrecoverableKeyException;
            r11.<init>(r0);
            throw r11;
        L_0x0100:
            r11 = new java.lang.RuntimeException;
            r0 = "forget something!";
            r11.<init>(r0);
            goto L_0x0109;
        L_0x0108:
            throw r11;
        L_0x0109:
            goto L_0x0108;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.StoreEntry.getObject(char[]):java.lang.Object");
        }

        int getType() {
            return this.type;
        }
    }

    public BcKeyStoreSpi(int i) {
        this.version = i;
    }

    private Certificate decodeCertificate(DataInputStream dataInputStream) throws IOException {
        String readUTF = dataInputStream.readUTF();
        byte[] bArr = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(bArr);
        try {
            return this.helper.createCertificateFactory(readUTF).generateCertificate(new ByteArrayInputStream(bArr));
        } catch (NoSuchProviderException e) {
            throw new IOException(e.toString());
        } catch (CertificateException e2) {
            throw new IOException(e2.toString());
        }
    }

    private Key decodeKey(DataInputStream dataInputStream) throws IOException {
        KeySpec x509EncodedKeySpec;
        StringBuilder stringBuilder;
        int read = dataInputStream.read();
        String readUTF = dataInputStream.readUTF();
        String readUTF2 = dataInputStream.readUTF();
        Object obj = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(obj);
        String str = " not recognised!";
        if (!readUTF.equals("PKCS#8")) {
            if (!readUTF.equals("PKCS8")) {
                if (!readUTF.equals("X.509")) {
                    if (!readUTF.equals("X509")) {
                        if (readUTF.equals("RAW")) {
                            return new SecretKeySpec(obj, readUTF2);
                        }
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Key format ");
                        stringBuilder2.append(readUTF);
                        stringBuilder2.append(str);
                        throw new IOException(stringBuilder2.toString());
                    }
                }
                x509EncodedKeySpec = new X509EncodedKeySpec(obj);
                if (read != 0) {
                    return BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(obj));
                }
                if (read != 1) {
                    return BouncyCastleProvider.getPublicKey(SubjectPublicKeyInfo.getInstance(obj));
                }
                if (read == 2) {
                    try {
                        return this.helper.createSecretKeyFactory(readUTF2).generateSecret(x509EncodedKeySpec);
                    } catch (Exception e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception creating key: ");
                        stringBuilder.append(e.toString());
                        throw new IOException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("Key type ");
                stringBuilder.append(read);
                stringBuilder.append(str);
                throw new IOException(stringBuilder.toString());
            }
        }
        x509EncodedKeySpec = new PKCS8EncodedKeySpec(obj);
        if (read != 0) {
            return BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(obj));
        }
        if (read != 1) {
            return BouncyCastleProvider.getPublicKey(SubjectPublicKeyInfo.getInstance(obj));
        }
        if (read == 2) {
            return this.helper.createSecretKeyFactory(readUTF2).generateSecret(x509EncodedKeySpec);
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Key type ");
        stringBuilder.append(read);
        stringBuilder.append(str);
        throw new IOException(stringBuilder.toString());
    }

    private void encodeCertificate(Certificate certificate, DataOutputStream dataOutputStream) throws IOException {
        try {
            byte[] encoded = certificate.getEncoded();
            dataOutputStream.writeUTF(certificate.getType());
            dataOutputStream.writeInt(encoded.length);
            dataOutputStream.write(encoded);
        } catch (CertificateEncodingException e) {
            throw new IOException(e.toString());
        }
    }

    private void encodeKey(Key key, DataOutputStream dataOutputStream) throws IOException {
        byte[] encoded = key.getEncoded();
        int i = key instanceof PrivateKey ? 0 : key instanceof PublicKey ? 1 : 2;
        dataOutputStream.write(i);
        dataOutputStream.writeUTF(key.getFormat());
        dataOutputStream.writeUTF(key.getAlgorithm());
        dataOutputStream.writeInt(encoded.length);
        dataOutputStream.write(encoded);
    }

    public Enumeration engineAliases() {
        return this.table.keys();
    }

    public boolean engineContainsAlias(String str) {
        return this.table.get(str) != null;
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        if (this.table.get(str) != null) {
            this.table.remove(str);
        }
    }

    public Certificate engineGetCertificate(String str) {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        if (storeEntry != null) {
            if (storeEntry.getType() == 1) {
                return (Certificate) storeEntry.getObject();
            }
            Certificate[] certificateChain = storeEntry.getCertificateChain();
            if (certificateChain != null) {
                return certificateChain[0];
            }
        }
        return null;
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration elements = this.table.elements();
        while (elements.hasMoreElements()) {
            StoreEntry storeEntry = (StoreEntry) elements.nextElement();
            if (!(storeEntry.getObject() instanceof Certificate)) {
                Certificate[] certificateChain = storeEntry.getCertificateChain();
                if (certificateChain != null && certificateChain[0].equals(certificate)) {
                    return storeEntry.getAlias();
                }
            } else if (((Certificate) storeEntry.getObject()).equals(certificate)) {
                return storeEntry.getAlias();
            }
        }
        return null;
    }

    public Certificate[] engineGetCertificateChain(String str) {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        return storeEntry != null ? storeEntry.getCertificateChain() : null;
    }

    public Date engineGetCreationDate(String str) {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        return storeEntry != null ? storeEntry.getDate() : null;
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        if (storeEntry != null) {
            if (storeEntry.getType() != 1) {
                return (Key) storeEntry.getObject(cArr);
            }
        }
        return null;
    }

    public boolean engineIsCertificateEntry(String str) {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        return storeEntry != null && storeEntry.getType() == 1;
    }

    public boolean engineIsKeyEntry(String str) {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        return (storeEntry == null || storeEntry.getType() == 1) ? false : true;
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
            int readInt2 = dataInputStream.readInt();
            if (readInt2 > 0) {
                byte[] bArr = new byte[readInt2];
                dataInputStream.readFully(bArr);
                int readInt3 = dataInputStream.readInt();
                HMac hMac = new HMac(new SHA1Digest());
                if (cArr == null || cArr.length == 0) {
                    loadStore(dataInputStream);
                    dataInputStream.readFully(new byte[hMac.getMacSize()]);
                } else {
                    byte[] PKCS12PasswordToBytes = PBEParametersGenerator.PKCS12PasswordToBytes(cArr);
                    PBEParametersGenerator pKCS12ParametersGenerator = new PKCS12ParametersGenerator(new SHA1Digest());
                    pKCS12ParametersGenerator.init(PKCS12PasswordToBytes, bArr, readInt3);
                    CipherParameters generateDerivedMacParameters = pKCS12ParametersGenerator.generateDerivedMacParameters(readInt != 2 ? hMac.getMacSize() : hMac.getMacSize() * 8);
                    Arrays.fill(PKCS12PasswordToBytes, (byte) 0);
                    hMac.init(generateDerivedMacParameters);
                    loadStore(new MacInputStream(dataInputStream, hMac));
                    byte[] bArr2 = new byte[hMac.getMacSize()];
                    hMac.doFinal(bArr2, 0);
                    PKCS12PasswordToBytes = new byte[hMac.getMacSize()];
                    dataInputStream.readFully(PKCS12PasswordToBytes);
                    if (!Arrays.constantTimeAreEqual(bArr2, PKCS12PasswordToBytes)) {
                        this.table.clear();
                        throw new IOException("KeyStore integrity check failed.");
                    }
                }
                return;
            }
            throw new IOException("Invalid salt detected");
        }
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        StoreEntry storeEntry = (StoreEntry) this.table.get(str);
        if (storeEntry != null) {
            if (storeEntry.getType() != 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("key store already has a key entry with alias ");
                stringBuilder.append(str);
                throw new KeyStoreException(stringBuilder.toString());
            }
        }
        this.table.put(str, new StoreEntry(str, certificate));
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        if (key instanceof PrivateKey) {
            if (certificateArr == null) {
                throw new KeyStoreException("no certificate chain for private key");
            }
        }
        try {
            this.table.put(str, new StoreEntry(str, key, cArr, certificateArr));
        } catch (Exception e) {
            throw new BCKeyStoreException(e.toString(), e);
        }
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        this.table.put(str, new StoreEntry(str, bArr, certificateArr));
    }

    public int engineSize() {
        return this.table.size();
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
        HMac hMac = new HMac(new SHA1Digest());
        OutputStream macOutputStream = new MacOutputStream(hMac);
        PBEParametersGenerator pKCS12ParametersGenerator = new PKCS12ParametersGenerator(new SHA1Digest());
        byte[] PKCS12PasswordToBytes = PBEParametersGenerator.PKCS12PasswordToBytes(cArr);
        pKCS12ParametersGenerator.init(PKCS12PasswordToBytes, bArr, nextInt);
        hMac.init(pKCS12ParametersGenerator.generateDerivedMacParameters(this.version < 2 ? hMac.getMacSize() : hMac.getMacSize() * 8));
        for (nextInt = 0; nextInt != PKCS12PasswordToBytes.length; nextInt++) {
            PKCS12PasswordToBytes[nextInt] = (byte) 0;
        }
        saveStore(new TeeOutputStream(dataOutputStream, macOutputStream));
        PKCS12PasswordToBytes = new byte[hMac.getMacSize()];
        hMac.doFinal(PKCS12PasswordToBytes, 0);
        dataOutputStream.write(PKCS12PasswordToBytes);
        dataOutputStream.close();
    }

    protected void loadStore(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        for (int read = dataInputStream.read(); read > 0; read = dataInputStream.read()) {
            Hashtable hashtable;
            String readUTF = dataInputStream.readUTF();
            Date date = new Date(dataInputStream.readLong());
            int readInt = dataInputStream.readInt();
            Certificate[] certificateArr = null;
            if (readInt != 0) {
                certificateArr = new Certificate[readInt];
                for (int i = 0; i != readInt; i++) {
                    certificateArr[i] = decodeCertificate(dataInputStream);
                }
            }
            Certificate[] certificateArr2 = certificateArr;
            StoreEntry storeEntry;
            if (read == 1) {
                Object decodeCertificate = decodeCertificate(dataInputStream);
                hashtable = this.table;
                storeEntry = new StoreEntry(readUTF, date, 1, decodeCertificate);
            } else if (read != 2) {
                if (read != 3) {
                    if (read != 4) {
                        throw new IOException("Unknown object type in store.");
                    }
                }
                Object obj = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(obj);
                this.table.put(readUTF, new StoreEntry(readUTF, date, read, obj, certificateArr2));
            } else {
                Key decodeKey = decodeKey(dataInputStream);
                hashtable = this.table;
                storeEntry = new StoreEntry(readUTF, date, 2, decodeKey, certificateArr2);
            }
            hashtable.put(readUTF, r2);
        }
    }

    protected Cipher makePBECipher(String str, int i, char[] cArr, byte[] bArr, int i2) throws IOException {
        try {
            KeySpec pBEKeySpec = new PBEKeySpec(cArr);
            SecretKeyFactory createSecretKeyFactory = this.helper.createSecretKeyFactory(str);
            AlgorithmParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i2);
            Cipher createCipher = this.helper.createCipher(str);
            createCipher.init(i, createSecretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return createCipher;
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error initialising store of key store: ");
            stringBuilder.append(e);
            throw new IOException(stringBuilder.toString());
        }
    }

    protected void saveStore(OutputStream outputStream) throws IOException {
        Enumeration elements = this.table.elements();
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        while (true) {
            int i = 0;
            if (elements.hasMoreElements()) {
                StoreEntry storeEntry = (StoreEntry) elements.nextElement();
                dataOutputStream.write(storeEntry.getType());
                dataOutputStream.writeUTF(storeEntry.getAlias());
                dataOutputStream.writeLong(storeEntry.getDate().getTime());
                Certificate[] certificateChain = storeEntry.getCertificateChain();
                if (certificateChain == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(certificateChain.length);
                    while (i != certificateChain.length) {
                        encodeCertificate(certificateChain[i], dataOutputStream);
                        i++;
                    }
                }
                i = storeEntry.getType();
                if (i == 1) {
                    encodeCertificate((Certificate) storeEntry.getObject(), dataOutputStream);
                } else if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IOException("Unknown object type in store.");
                        }
                    }
                    byte[] bArr = (byte[]) storeEntry.getObject();
                    dataOutputStream.writeInt(bArr.length);
                    dataOutputStream.write(bArr);
                } else {
                    encodeKey((Key) storeEntry.getObject(), dataOutputStream);
                }
            } else {
                dataOutputStream.write(0);
                return;
            }
        }
    }

    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }
}
