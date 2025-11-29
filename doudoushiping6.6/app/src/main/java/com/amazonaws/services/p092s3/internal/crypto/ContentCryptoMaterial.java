package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.kms.model.DecryptRequest;
import com.amazonaws.services.kms.model.EncryptRequest;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.KeyWrapException;
import com.amazonaws.services.p092s3.model.CryptoMode;
import com.amazonaws.services.p092s3.model.EncryptionMaterials;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsAccessor;
import com.amazonaws.services.p092s3.model.ExtraMaterialsDescription;
import com.amazonaws.services.p092s3.model.KMSEncryptionMaterials;
import com.amazonaws.services.p092s3.model.MaterialsDescriptionProvider;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.security.Key;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.ContentCryptoMaterial */
/* loaded from: classes2.dex */
final class ContentCryptoMaterial {

    /* renamed from: a */
    private final String f8485a;

    /* renamed from: b */
    private final CipherLite f8486b;

    /* renamed from: c */
    private final Map<String, String> f8487c;

    /* renamed from: d */
    private final byte[] f8488d;

    ContentCryptoMaterial(Map<String, String> map, byte[] bArr, String str, CipherLite cipherLite) {
        this.f8486b = cipherLite;
        this.f8485a = str;
        this.f8488d = (byte[]) bArr.clone();
        this.f8487c = map;
    }

    /* renamed from: a */
    String m63203a() {
        return this.f8485a;
    }

    /* renamed from: g */
    private boolean m63174g() {
        return KMSSecuredCEK.m63081a(this.f8485a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ContentCryptoScheme m63183b() {
        return this.f8486b.m63212h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ObjectMetadata m63198a(ObjectMetadata objectMetadata, CryptoMode cryptoMode) {
        if (cryptoMode != CryptoMode.EncryptionOnly || m63174g()) {
            return m63199a(objectMetadata);
        }
        return m63182b(objectMetadata);
    }

    /* renamed from: a */
    private ObjectMetadata m63199a(ObjectMetadata objectMetadata) {
        objectMetadata.addUserMetadata(Headers.f8255U, Base64.encodeAsString(m63175f()));
        objectMetadata.addUserMetadata(Headers.f8256V, Base64.encodeAsString(this.f8486b.m63211i()));
        objectMetadata.addUserMetadata(Headers.f8257W, m63172i());
        ContentCryptoScheme b = m63183b();
        objectMetadata.addUserMetadata(Headers.f8265ad, b.mo63162b());
        int g = b.mo63156g();
        if (g > 0) {
            objectMetadata.addUserMetadata(Headers.f8266ae, String.valueOf(g));
        }
        String a = m63203a();
        if (a != null) {
            objectMetadata.addUserMetadata(Headers.f8264ac, a);
        }
        return objectMetadata;
    }

    /* renamed from: b */
    private ObjectMetadata m63182b(ObjectMetadata objectMetadata) {
        objectMetadata.addUserMetadata(Headers.f8254T, Base64.encodeAsString(m63175f()));
        objectMetadata.addUserMetadata(Headers.f8256V, Base64.encodeAsString(this.f8486b.m63211i()));
        objectMetadata.addUserMetadata(Headers.f8257W, m63172i());
        return objectMetadata;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m63202a(CryptoMode cryptoMode) {
        return (cryptoMode != CryptoMode.EncryptionOnly || m63174g()) ? m63178c() : m63173h();
    }

    /* renamed from: c */
    String m63178c() {
        HashMap hashMap = new HashMap();
        hashMap.put(Headers.f8255U, Base64.encodeAsString(m63175f()));
        hashMap.put(Headers.f8256V, Base64.encodeAsString(this.f8486b.m63211i()));
        hashMap.put(Headers.f8257W, m63172i());
        ContentCryptoScheme b = m63183b();
        hashMap.put(Headers.f8265ad, b.mo63162b());
        int g = b.mo63156g();
        if (g > 0) {
            hashMap.put(Headers.f8266ae, String.valueOf(g));
        }
        String a = m63203a();
        if (a != null) {
            hashMap.put(Headers.f8264ac, a);
        }
        return JsonUtils.m61770a(hashMap);
    }

    /* renamed from: h */
    private String m63173h() {
        HashMap hashMap = new HashMap();
        hashMap.put(Headers.f8254T, Base64.encodeAsString(m63175f()));
        hashMap.put(Headers.f8256V, Base64.encodeAsString(this.f8486b.m63211i()));
        hashMap.put(Headers.f8257W, m63172i());
        return JsonUtils.m61770a(hashMap);
    }

    /* renamed from: i */
    private String m63172i() {
        Map<String, String> e = m63176e();
        if (e == null) {
            e = Collections.emptyMap();
        }
        return JsonUtils.m61770a(e);
    }

    /* renamed from: a */
    private static Map<String, String> m63193a(String str) {
        Map<String, String> a = JsonUtils.m61771a(str);
        if (a == null) {
            return null;
        }
        return Collections.unmodifiableMap(a);
    }

    /* renamed from: a */
    private static SecretKey m63184a(byte[] bArr, String str, EncryptionMaterials encryptionMaterials, Provider provider, ContentCryptoScheme contentCryptoScheme, AWSKMSClient aWSKMSClient) {
        Key key;
        Cipher cipher;
        if (KMSSecuredCEK.m63081a(str)) {
            return m63185a(bArr, str, encryptionMaterials, contentCryptoScheme, aWSKMSClient);
        }
        if (encryptionMaterials.getKeyPair() != null) {
            key = encryptionMaterials.getKeyPair().getPrivate();
            if (key == null) {
                throw new AmazonClientException("Key encrypting key not available");
            }
        } else {
            key = encryptionMaterials.getSymmetricKey();
            if (key == null) {
                throw new AmazonClientException("Key encrypting key not available");
            }
        }
        try {
            if (str != null) {
                Cipher cipher2 = provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
                cipher2.init(4, key);
                return (SecretKey) cipher2.unwrap(bArr, str, 3);
            }
            if (provider != null) {
                cipher = Cipher.getInstance(key.getAlgorithm(), provider);
            } else {
                cipher = Cipher.getInstance(key.getAlgorithm());
            }
            cipher.init(2, key);
            return new SecretKeySpec(cipher.doFinal(bArr), JceEncryptionConstants.f8529a);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to decrypt symmetric key from object metadata", e);
        }
    }

    /* renamed from: a */
    private static SecretKey m63185a(byte[] bArr, String str, EncryptionMaterials encryptionMaterials, ContentCryptoScheme contentCryptoScheme, AWSKMSClient aWSKMSClient) {
        return new SecretKeySpec(BinaryUtils.m61968b(aWSKMSClient.mo63796a(new DecryptRequest().withEncryptionContext(encryptionMaterials.getMaterialsDescription()).withCiphertextBlob(ByteBuffer.wrap(bArr))).getPlaintext()), contentCryptoScheme.mo63170a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoMaterial m63197a(ObjectMetadata objectMetadata, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, boolean z, AWSKMSClient aWSKMSClient) {
        return m63181b(objectMetadata, encryptionMaterialsAccessor, provider, (long[]) null, ExtraMaterialsDescription.NONE, z, aWSKMSClient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoMaterial m63196a(ObjectMetadata objectMetadata, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, long[] jArr, ExtraMaterialsDescription extraMaterialsDescription, boolean z, AWSKMSClient aWSKMSClient) {
        return m63181b(objectMetadata, encryptionMaterialsAccessor, provider, jArr, extraMaterialsDescription, z, aWSKMSClient);
    }

    /* renamed from: b */
    private static ContentCryptoMaterial m63181b(ObjectMetadata objectMetadata, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, long[] jArr, ExtraMaterialsDescription extraMaterialsDescription, boolean z, AWSKMSClient aWSKMSClient) {
        EncryptionMaterials encryptionMaterials;
        int parseInt;
        Map<String, String> userMetadata = objectMetadata.getUserMetadata();
        String str = userMetadata.get(Headers.f8255U);
        if (str == null && (str = userMetadata.get(Headers.f8254T)) == null) {
            throw new AmazonClientException("Content encrypting key not found.");
        }
        byte[] decode = Base64.decode(str);
        byte[] decode2 = Base64.decode(userMetadata.get(Headers.f8256V));
        if (decode == null || decode2 == null) {
            throw new AmazonClientException("Content encrypting key or IV not found.");
        }
        String str2 = userMetadata.get(Headers.f8264ac);
        boolean a = KMSSecuredCEK.m63081a(str2);
        Map<String, String> a2 = m63193a(userMetadata.get(Headers.f8257W));
        Map<String, String> mergeInto = (a || extraMaterialsDescription == null) ? a2 : extraMaterialsDescription.mergeInto(a2);
        if (a) {
            encryptionMaterials = new KMSEncryptionMaterials(a2.get(KMSEncryptionMaterials.CUSTOMER_MASTER_KEY_ID));
            encryptionMaterials.addDescriptions(a2);
        } else {
            encryptionMaterials = encryptionMaterialsAccessor == null ? null : encryptionMaterialsAccessor.getEncryptionMaterials(mergeInto);
            if (encryptionMaterials == null) {
                throw new AmazonClientException("Unable to retrieve the client encryption materials");
            }
        }
        EncryptionMaterials encryptionMaterials2 = encryptionMaterials;
        String str3 = userMetadata.get(Headers.f8265ad);
        boolean z2 = jArr != null;
        ContentCryptoScheme a3 = ContentCryptoScheme.m63168a(str3, z2);
        if (z2) {
            decode2 = a3.mo63163a(decode2, jArr[0]);
        } else {
            int g = a3.mo63156g();
            if (g > 0 && g != (parseInt = Integer.parseInt(userMetadata.get(Headers.f8266ae)))) {
                throw new AmazonClientException("Unsupported tag length: " + parseInt + ", expected: " + g);
            }
        }
        byte[] bArr = decode2;
        if (!z || str2 != null) {
            return new ContentCryptoMaterial(mergeInto, decode, str2, a3.m63165a(m63184a(decode, str2, encryptionMaterials2, provider, a3, aWSKMSClient), bArr, 2, provider));
        }
        throw m63171j();
    }

    /* renamed from: j */
    private static KeyWrapException m63171j() {
        return new KeyWrapException("Missing key-wrap for the content-encrypting-key");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoMaterial m63191a(Map<String, String> map, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, boolean z, AWSKMSClient aWSKMSClient) {
        return m63180b(map, encryptionMaterialsAccessor, provider, (long[]) null, ExtraMaterialsDescription.NONE, z, aWSKMSClient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoMaterial m63190a(Map<String, String> map, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, long[] jArr, ExtraMaterialsDescription extraMaterialsDescription, boolean z, AWSKMSClient aWSKMSClient) {
        return m63180b(map, encryptionMaterialsAccessor, provider, jArr, extraMaterialsDescription, z, aWSKMSClient);
    }

    /* renamed from: b */
    private static ContentCryptoMaterial m63180b(Map<String, String> map, EncryptionMaterialsAccessor encryptionMaterialsAccessor, Provider provider, long[] jArr, ExtraMaterialsDescription extraMaterialsDescription, boolean z, AWSKMSClient aWSKMSClient) {
        EncryptionMaterials encryptionMaterials;
        int parseInt;
        String str = map.get(Headers.f8255U);
        if (str == null && (str = map.get(Headers.f8254T)) == null) {
            throw new AmazonClientException("Content encrypting key not found.");
        }
        byte[] decode = Base64.decode(str);
        byte[] decode2 = Base64.decode(map.get(Headers.f8256V));
        if (decode == null || decode2 == null) {
            throw new AmazonClientException("Necessary encryption info not found in the instruction file " + map);
        }
        String str2 = map.get(Headers.f8264ac);
        boolean a = KMSSecuredCEK.m63081a(str2);
        Map<String, String> a2 = m63193a(map.get(Headers.f8257W));
        Map<String, String> mergeInto = (extraMaterialsDescription == null || a) ? a2 : extraMaterialsDescription.mergeInto(a2);
        if (a) {
            encryptionMaterials = new KMSEncryptionMaterials(a2.get(KMSEncryptionMaterials.CUSTOMER_MASTER_KEY_ID));
            encryptionMaterials.addDescriptions(a2);
        } else {
            encryptionMaterials = encryptionMaterialsAccessor == null ? null : encryptionMaterialsAccessor.getEncryptionMaterials(mergeInto);
            if (encryptionMaterials == null) {
                throw new AmazonClientException("Unable to retrieve the encryption materials that originally encrypted object corresponding to instruction file " + map);
            }
        }
        EncryptionMaterials encryptionMaterials2 = encryptionMaterials;
        String str3 = map.get(Headers.f8265ad);
        boolean z2 = jArr != null;
        ContentCryptoScheme a3 = ContentCryptoScheme.m63168a(str3, z2);
        if (z2) {
            decode2 = a3.mo63163a(decode2, jArr[0]);
        } else {
            int g = a3.mo63156g();
            if (g > 0 && g != (parseInt = Integer.parseInt(map.get(Headers.f8266ae)))) {
                throw new AmazonClientException("Unsupported tag length: " + parseInt + ", expected: " + g);
            }
        }
        byte[] bArr = decode2;
        if (!z || str2 != null) {
            return new ContentCryptoMaterial(mergeInto, decode, str2, a3.m63165a(m63184a(decode, str2, encryptionMaterials2, provider, a3, aWSKMSClient), bArr, 2, provider));
        }
        throw m63171j();
    }

    /* renamed from: a */
    static String m63195a(S3Object s3Object) {
        try {
            return m63194a(s3Object.getObjectContent());
        } catch (Exception e) {
            throw new AmazonClientException("Error parsing JSON instruction file", e);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static String m63194a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StringUtils.f9201a));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    inputStream.close();
                    return sb.toString();
                }
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public CipherLite m63177d() {
        return this.f8486b;
    }

    /* renamed from: e */
    Map<String, String> m63176e() {
        return this.f8487c;
    }

    /* renamed from: f */
    byte[] m63175f() {
        return (byte[]) this.f8488d.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ContentCryptoMaterial m63192a(Map<String, String> map, EncryptionMaterialsAccessor encryptionMaterialsAccessor, S3CryptoScheme s3CryptoScheme, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        EncryptionMaterials encryptionMaterials;
        if (m63174g() || !map.equals(this.f8487c)) {
            if (m63174g()) {
                encryptionMaterials = new KMSEncryptionMaterials(this.f8487c.get(KMSEncryptionMaterials.CUSTOMER_MASTER_KEY_ID));
            } else {
                encryptionMaterials = encryptionMaterialsAccessor.getEncryptionMaterials(this.f8487c);
            }
            EncryptionMaterials encryptionMaterials2 = encryptionMaterials;
            EncryptionMaterials encryptionMaterials3 = encryptionMaterialsAccessor.getEncryptionMaterials(map);
            if (encryptionMaterials3 != null) {
                ContentCryptoMaterial a = m63187a(m63184a(this.f8488d, this.f8485a, encryptionMaterials2, provider, m63183b(), aWSKMSClient), this.f8486b.m63211i(), encryptionMaterials3, m63183b(), s3CryptoScheme, provider, aWSKMSClient, amazonWebServiceRequest);
                if (!Arrays.equals(a.f8488d, this.f8488d)) {
                    return a;
                }
                throw new SecurityException("The new KEK must differ from the original");
            }
            throw new AmazonClientException("No material available with the description " + map + " from the encryption material provider");
        }
        throw new SecurityException("Material description of the new KEK must differ from the current one");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ContentCryptoMaterial m63200a(EncryptionMaterials encryptionMaterials, EncryptionMaterialsAccessor encryptionMaterialsAccessor, S3CryptoScheme s3CryptoScheme, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        EncryptionMaterials encryptionMaterials2;
        if (m63174g() || !encryptionMaterials.getMaterialsDescription().equals(this.f8487c)) {
            if (m63174g()) {
                encryptionMaterials2 = new KMSEncryptionMaterials(this.f8487c.get(KMSEncryptionMaterials.CUSTOMER_MASTER_KEY_ID));
            } else {
                encryptionMaterials2 = encryptionMaterialsAccessor.getEncryptionMaterials(this.f8487c);
            }
            ContentCryptoMaterial a = m63187a(m63184a(this.f8488d, this.f8485a, encryptionMaterials2, provider, m63183b(), aWSKMSClient), this.f8486b.m63211i(), encryptionMaterials, m63183b(), s3CryptoScheme, provider, aWSKMSClient, amazonWebServiceRequest);
            if (!Arrays.equals(a.f8488d, this.f8488d)) {
                return a;
            }
            throw new SecurityException("The new KEK must differ from the original");
        }
        throw new SecurityException("Material description of the new KEK must differ from the current one");
    }

    /* renamed from: a */
    static ContentCryptoMaterial m63187a(SecretKey secretKey, byte[] bArr, EncryptionMaterials encryptionMaterials, ContentCryptoScheme contentCryptoScheme, S3CryptoScheme s3CryptoScheme, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        return m63179b(secretKey, bArr, encryptionMaterials, contentCryptoScheme, s3CryptoScheme, provider, aWSKMSClient, amazonWebServiceRequest);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ContentCryptoMaterial m63186a(SecretKey secretKey, byte[] bArr, EncryptionMaterials encryptionMaterials, S3CryptoScheme s3CryptoScheme, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        return m63179b(secretKey, bArr, encryptionMaterials, s3CryptoScheme.m63012b(), s3CryptoScheme, provider, aWSKMSClient, amazonWebServiceRequest);
    }

    /* renamed from: b */
    private static ContentCryptoMaterial m63179b(SecretKey secretKey, byte[] bArr, EncryptionMaterials encryptionMaterials, ContentCryptoScheme contentCryptoScheme, S3CryptoScheme s3CryptoScheme, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        return m63188a(secretKey, bArr, contentCryptoScheme, provider, m63189a(secretKey, encryptionMaterials, s3CryptoScheme.m63011c(), s3CryptoScheme.m63015a(), provider, aWSKMSClient, amazonWebServiceRequest));
    }

    /* renamed from: a */
    public static ContentCryptoMaterial m63188a(SecretKey secretKey, byte[] bArr, ContentCryptoScheme contentCryptoScheme, Provider provider, SecuredCEK securedCEK) {
        return new ContentCryptoMaterial(securedCEK.m62989c(), securedCEK.m62991a(), securedCEK.m62990b(), contentCryptoScheme.m63165a(secretKey, bArr, 1, provider));
    }

    /* renamed from: a */
    private static SecuredCEK m63189a(SecretKey secretKey, EncryptionMaterials encryptionMaterials, S3KeyWrapScheme s3KeyWrapScheme, SecureRandom secureRandom, Provider provider, AWSKMSClient aWSKMSClient, AmazonWebServiceRequest amazonWebServiceRequest) {
        Key key;
        Cipher cipher;
        if (encryptionMaterials.isKMSEnabled()) {
            Map<String, String> a = m63201a(encryptionMaterials, amazonWebServiceRequest);
            EncryptRequest withPlaintext = new EncryptRequest().withEncryptionContext(a).withKeyId(encryptionMaterials.getCustomerMasterKeyId()).withPlaintext(ByteBuffer.wrap(secretKey.getEncoded()));
            withPlaintext.withGeneralProgressListener(amazonWebServiceRequest.getGeneralProgressListener()).withRequestMetricCollector(amazonWebServiceRequest.getRequestMetricCollector());
            return new KMSSecuredCEK(BinaryUtils.m61968b(aWSKMSClient.mo63785a(withPlaintext).getCiphertextBlob()), a);
        }
        Map<String, String> materialsDescription = encryptionMaterials.getMaterialsDescription();
        if (encryptionMaterials.getKeyPair() != null) {
            key = encryptionMaterials.getKeyPair().getPublic();
        } else {
            key = encryptionMaterials.getSymmetricKey();
        }
        String a2 = s3KeyWrapScheme.mo63010a(key, provider);
        try {
            if (a2 != null) {
                Cipher cipher2 = provider == null ? Cipher.getInstance(a2) : Cipher.getInstance(a2, provider);
                cipher2.init(3, key, secureRandom);
                return new SecuredCEK(cipher2.wrap(secretKey), a2, materialsDescription);
            }
            byte[] encoded = secretKey.getEncoded();
            String algorithm = key.getAlgorithm();
            if (provider != null) {
                cipher = Cipher.getInstance(algorithm, provider);
            } else {
                cipher = Cipher.getInstance(algorithm);
            }
            cipher.init(1, key);
            return new SecuredCEK(cipher.doFinal(encoded), null, materialsDescription);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to encrypt symmetric key", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Map<String, String> m63201a(EncryptionMaterials encryptionMaterials, AmazonWebServiceRequest amazonWebServiceRequest) {
        Map<String, String> materialsDescription;
        Map<String, String> materialsDescription2 = encryptionMaterials.getMaterialsDescription();
        if (!(amazonWebServiceRequest instanceof MaterialsDescriptionProvider) || (materialsDescription = ((MaterialsDescriptionProvider) amazonWebServiceRequest).getMaterialsDescription()) == null) {
            return materialsDescription2;
        }
        TreeMap treeMap = new TreeMap(materialsDescription2);
        treeMap.putAll(materialsDescription);
        return treeMap;
    }
}
