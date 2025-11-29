package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.InputSubstream;
import com.amazonaws.services.p092s3.internal.RepeatableCipherInputStream;
import com.amazonaws.services.p092s3.internal.RepeatableFileInputStream;
import com.amazonaws.services.p092s3.model.DeleteObjectRequest;
import com.amazonaws.services.p092s3.model.EncryptionMaterials;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsAccessor;
import com.amazonaws.services.p092s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectInputStream;
import com.amazonaws.services.p092s3.model.StaticEncryptionMaterialsProvider;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.util.Mimetypes;
import com.amazonaws.util.Base64;
import com.amazonaws.util.LengthCheckInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.EncryptionUtils */
/* loaded from: classes2.dex */
public class EncryptionUtils {

    /* renamed from: a */
    static final String f8517a = ".instruction";

    @Deprecated
    /* renamed from: a */
    public static PutObjectRequest m63124a(PutObjectRequest putObjectRequest, EncryptionMaterials encryptionMaterials, Provider provider) {
        EncryptionInstruction a = m63132a(encryptionMaterials, provider);
        PutObjectRequest a2 = m63125a(putObjectRequest, a);
        m63098c(putObjectRequest, a);
        return a2;
    }

    @Deprecated
    /* renamed from: a */
    public static S3Object m63120a(S3Object s3Object, EncryptionMaterials encryptionMaterials, Provider provider) {
        return m63121a(s3Object, m63096c(s3Object, encryptionMaterials, provider));
    }

    @Deprecated
    /* renamed from: a */
    public static EncryptionInstruction m63132a(EncryptionMaterials encryptionMaterials, Provider provider) {
        return m63131a(new StaticEncryptionMaterialsProvider(encryptionMaterials), provider);
    }

    /* renamed from: a */
    public static EncryptionInstruction m63131a(EncryptionMaterialsProvider encryptionMaterialsProvider, Provider provider) {
        return m63104b(encryptionMaterialsProvider.getEncryptionMaterials(), provider);
    }

    /* renamed from: a */
    public static EncryptionInstruction m63130a(EncryptionMaterialsProvider encryptionMaterialsProvider, Map<String, String> map, Provider provider) {
        return m63104b(encryptionMaterialsProvider.getEncryptionMaterials(map), provider);
    }

    /* renamed from: b */
    private static EncryptionInstruction m63104b(EncryptionMaterials encryptionMaterials, Provider provider) {
        SecretKey a = m63136a();
        CipherFactory cipherFactory = new CipherFactory(a, 1, null, provider);
        return new EncryptionInstruction(encryptionMaterials.getMaterialsDescription(), m63108a(a, encryptionMaterials, provider), a, cipherFactory);
    }

    @Deprecated
    /* renamed from: b */
    public static EncryptionInstruction m63101b(S3Object s3Object, EncryptionMaterials encryptionMaterials, Provider provider) {
        return m63119a(s3Object, new StaticEncryptionMaterialsProvider(encryptionMaterials), provider);
    }

    /* renamed from: a */
    public static EncryptionInstruction m63119a(S3Object s3Object, EncryptionMaterialsProvider encryptionMaterialsProvider, Provider provider) {
        Map<String, String> c = m63097c(s3Object);
        Map<String, String> a = m63115a(c.get(Headers.f8257W));
        byte[] decode = Base64.decode(c.get(Headers.f8254T));
        byte[] decode2 = Base64.decode(c.get(Headers.f8256V));
        if (decode == null || decode2 == null) {
            throw new AmazonClientException(String.format("Necessary encryption info not found in the instruction file '%s' in bucket '%s'", s3Object.getKey(), s3Object.getBucketName()));
        }
        EncryptionMaterials a2 = m63112a(a, encryptionMaterialsProvider);
        if (a2 != null) {
            SecretKey a3 = m63107a(decode, a2, provider);
            return new EncryptionInstruction(a, decode, a3, new CipherFactory(a3, 2, decode2, provider));
        }
        throw new AmazonClientException(String.format("Unable to retrieve the encryption materials that originally encrypted object corresponding to instruction file '%s' in bucket '%s'.", s3Object.getKey(), s3Object.getBucketName()));
    }

    @Deprecated
    /* renamed from: c */
    public static EncryptionInstruction m63096c(S3Object s3Object, EncryptionMaterials encryptionMaterials, Provider provider) {
        return m63100b(s3Object, new StaticEncryptionMaterialsProvider(encryptionMaterials), provider);
    }

    /* renamed from: b */
    public static EncryptionInstruction m63100b(S3Object s3Object, EncryptionMaterialsProvider encryptionMaterialsProvider, Provider provider) {
        ObjectMetadata objectMetadata = s3Object.getObjectMetadata();
        byte[] a = m63114a(Headers.f8254T, objectMetadata);
        byte[] a2 = m63114a(Headers.f8256V, objectMetadata);
        Map<String, String> a3 = m63115a(m63099b(Headers.f8257W, objectMetadata));
        if (a == null || a2 == null) {
            throw new AmazonClientException(String.format("Necessary encryption info not found in the headers of file '%s' in bucket '%s'", s3Object.getKey(), s3Object.getBucketName()));
        }
        EncryptionMaterials a4 = m63112a(a3, encryptionMaterialsProvider);
        if (a4 != null) {
            SecretKey a5 = m63107a(a, a4, provider);
            return new EncryptionInstruction(a3, a, a5, new CipherFactory(a5, 2, a2, provider));
        }
        throw new AmazonClientException(String.format("Unable to retrieve the encryption materials that originally encrypted file '%s' in bucket '%s'.", s3Object.getKey(), s3Object.getBucketName()));
    }

    /* renamed from: a */
    public static PutObjectRequest m63125a(PutObjectRequest putObjectRequest, EncryptionInstruction encryptionInstruction) {
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        if (metadata.getContentMD5() != null) {
            metadata.addUserMetadata(Headers.f8260Z, metadata.getContentMD5());
        }
        metadata.setContentMD5(null);
        long a = m63123a(putObjectRequest, metadata);
        if (a >= 0) {
            metadata.addUserMetadata(Headers.f8259Y, Long.toString(a));
        }
        long a2 = m63111a(encryptionInstruction.m63137d(), putObjectRequest, metadata);
        if (a2 >= 0) {
            metadata.setContentLength(a2);
        }
        putObjectRequest.setMetadata(metadata);
        putObjectRequest.setInputStream(m63126a(putObjectRequest, encryptionInstruction.m63140a(), a));
        putObjectRequest.setFile(null);
        return putObjectRequest;
    }

    /* renamed from: a */
    public static S3Object m63121a(S3Object s3Object, EncryptionInstruction encryptionInstruction) {
        S3ObjectInputStream objectContent = s3Object.getObjectContent();
        s3Object.setObjectContent(new S3ObjectInputStream(new RepeatableCipherInputStream(objectContent, encryptionInstruction.m63140a()), objectContent.m62533a()));
        return s3Object;
    }

    /* renamed from: b */
    public static PutObjectRequest m63103b(PutObjectRequest putObjectRequest, EncryptionInstruction encryptionInstruction) {
        byte[] bytes = JsonUtils.m61770a(m63134a(encryptionInstruction)).getBytes(StringUtils.f9201a);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        metadata.setContentLength(bytes.length);
        metadata.addUserMetadata(Headers.f8258X, "");
        putObjectRequest.setKey(putObjectRequest.getKey() + f8517a);
        putObjectRequest.setMetadata(metadata);
        putObjectRequest.setInputStream(byteArrayInputStream);
        return putObjectRequest;
    }

    /* renamed from: a */
    public static PutObjectRequest m63113a(String str, String str2, EncryptionInstruction encryptionInstruction) {
        byte[] bytes = JsonUtils.m61770a(m63134a(encryptionInstruction)).getBytes(StringUtils.f9201a);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentLength(bytes.length);
        objectMetadata.addUserMetadata(Headers.f8258X, "");
        return new PutObjectRequest(str, str2 + f8517a, byteArrayInputStream, objectMetadata);
    }

    /* renamed from: a */
    public static GetObjectRequest m63129a(GetObjectRequest getObjectRequest) {
        String bucketName = getObjectRequest.getBucketName();
        return new GetObjectRequest(bucketName, getObjectRequest.getKey() + f8517a, getObjectRequest.getVersionId());
    }

    /* renamed from: a */
    public static DeleteObjectRequest m63133a(DeleteObjectRequest deleteObjectRequest) {
        String bucketName = deleteObjectRequest.getBucketName();
        return new DeleteObjectRequest(bucketName, deleteObjectRequest.getKey() + f8517a);
    }

    /* renamed from: a */
    public static boolean m63122a(S3Object s3Object) {
        Map<String, String> userMetadata = s3Object.getObjectMetadata().getUserMetadata();
        return userMetadata != null && userMetadata.containsKey(Headers.f8256V) && userMetadata.containsKey(Headers.f8254T);
    }

    /* renamed from: b */
    public static boolean m63102b(S3Object s3Object) {
        Map<String, String> userMetadata;
        if (s3Object == null || (userMetadata = s3Object.getObjectMetadata().getUserMetadata()) == null) {
            return false;
        }
        return userMetadata.containsKey(Headers.f8258X);
    }

    /* renamed from: a */
    public static long[] m63106a(long[] jArr) {
        if (jArr == null || jArr[0] > jArr[1]) {
            return null;
        }
        return new long[]{m63135a(jArr[0]), m63105b(jArr[1])};
    }

    /* renamed from: a */
    public static S3Object m63118a(S3Object s3Object, long[] jArr) {
        if (jArr == null || jArr[0] > jArr[1]) {
            return s3Object;
        }
        try {
            S3ObjectInputStream objectContent = s3Object.getObjectContent();
            s3Object.setObjectContent(new S3ObjectInputStream(new AdjustedRangeInputStream(objectContent, jArr[0], jArr[1]), objectContent.m62533a()));
            return s3Object;
        } catch (IOException e) {
            throw new AmazonClientException("Error adjusting output to desired byte range: " + e.getMessage());
        }
    }

    /* renamed from: a */
    public static SecretKey m63136a() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(JceEncryptionConstants.f8529a);
            keyGenerator.init(256, new SecureRandom());
            return keyGenerator.generateKey();
        } catch (NoSuchAlgorithmException e) {
            throw new AmazonClientException("Unable to generate envelope symmetric key:" + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static Cipher m63109a(SecretKey secretKey, int i, Provider provider, byte[] bArr) {
        Cipher cipher;
        try {
            if (provider != null) {
                cipher = Cipher.getInstance(JceEncryptionConstants.f8530b, provider);
            } else {
                cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
            }
            if (bArr != null) {
                cipher.init(i, secretKey, new IvParameterSpec(bArr));
            } else {
                cipher.init(i, secretKey);
            }
            return cipher;
        } catch (Exception e) {
            throw new AmazonClientException("Unable to build cipher: " + e.getMessage() + "\nMake sure you have the JCE unlimited strength policy files installed and configured for your JVM: http://www.ngs.ac.uk/tools/jcepolicyfiles", e);
        }
    }

    /* renamed from: a */
    public static byte[] m63108a(SecretKey secretKey, EncryptionMaterials encryptionMaterials, Provider provider) {
        Key key;
        Cipher cipher;
        if (encryptionMaterials.getKeyPair() != null) {
            key = encryptionMaterials.getKeyPair().getPublic();
        } else {
            key = encryptionMaterials.getSymmetricKey();
        }
        try {
            byte[] encoded = secretKey.getEncoded();
            if (provider != null) {
                cipher = Cipher.getInstance(key.getAlgorithm(), provider);
            } else {
                cipher = Cipher.getInstance(key.getAlgorithm());
            }
            cipher.init(1, key);
            return cipher.doFinal(encoded);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to encrypt symmetric key: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private static SecretKey m63107a(byte[] bArr, EncryptionMaterials encryptionMaterials, Provider provider) {
        Key key;
        Cipher cipher;
        if (encryptionMaterials.getKeyPair() != null) {
            key = encryptionMaterials.getKeyPair().getPrivate();
        } else {
            key = encryptionMaterials.getSymmetricKey();
        }
        try {
            if (provider != null) {
                cipher = Cipher.getInstance(key.getAlgorithm(), provider);
            } else {
                cipher = Cipher.getInstance(key.getAlgorithm());
            }
            cipher.init(2, key);
            return new SecretKeySpec(cipher.doFinal(bArr), JceEncryptionConstants.f8529a);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to decrypt symmetric key from object metadata : " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private static InputStream m63126a(PutObjectRequest putObjectRequest, CipherFactory cipherFactory, long j) {
        try {
            InputStream inputStream = putObjectRequest.getInputStream();
            if (putObjectRequest.getFile() != null) {
                inputStream = new RepeatableFileInputStream(putObjectRequest.getFile());
            }
            return new RepeatableCipherInputStream(j > -1 ? new LengthCheckInputStream(inputStream, j, false) : inputStream, cipherFactory);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to create cipher input stream: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static ByteRangeCapturingInputStream m63117a(UploadPartRequest uploadPartRequest, CipherFactory cipherFactory) {
        try {
            InputStream inputStream = uploadPartRequest.getInputStream();
            if (uploadPartRequest.getFile() != null) {
                inputStream = new InputSubstream(new RepeatableFileInputStream(uploadPartRequest.getFile()), uploadPartRequest.getFileOffset(), uploadPartRequest.getPartSize(), uploadPartRequest.isLastPart());
            }
            FilterInputStream repeatableCipherInputStream = new RepeatableCipherInputStream(inputStream, cipherFactory);
            FilterInputStream inputSubstream = !uploadPartRequest.isLastPart() ? new InputSubstream(repeatableCipherInputStream, 0L, uploadPartRequest.getPartSize(), false) : repeatableCipherInputStream;
            long partSize = uploadPartRequest.getPartSize();
            return new ByteRangeCapturingInputStream(inputSubstream, partSize - cipherFactory.m63223a().getBlockSize(), partSize);
        } catch (Exception e) {
            throw new AmazonClientException("Unable to create cipher input stream: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private static byte[] m63114a(String str, ObjectMetadata objectMetadata) {
        Map<String, String> userMetadata = objectMetadata.getUserMetadata();
        if (userMetadata == null || !userMetadata.containsKey(str)) {
            return null;
        }
        return Base64.decode(userMetadata.get(str));
    }

    /* renamed from: b */
    private static String m63099b(String str, ObjectMetadata objectMetadata) {
        Map<String, String> userMetadata = objectMetadata.getUserMetadata();
        if (userMetadata == null || !userMetadata.containsKey(str)) {
            return null;
        }
        return userMetadata.get(str);
    }

    /* renamed from: a */
    private static Map<String, String> m63115a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return JsonUtils.m61771a(str);
        } catch (AmazonClientException e) {
            throw new AmazonClientException("Unable to parse encryption materials description from metadata :" + e.getMessage());
        }
    }

    /* renamed from: c */
    public static void m63098c(PutObjectRequest putObjectRequest, EncryptionInstruction encryptionInstruction) {
        byte[] c = encryptionInstruction.m63138c();
        Cipher d = encryptionInstruction.m63137d();
        Map<String, String> b = encryptionInstruction.m63139b();
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        if (putObjectRequest.getFile() != null) {
            metadata.setContentType(Mimetypes.m62157a().m62156a(putObjectRequest.getFile()));
        }
        m63127a(metadata, c, d, b);
        putObjectRequest.setMetadata(metadata);
    }

    /* renamed from: a */
    private static void m63127a(ObjectMetadata objectMetadata, byte[] bArr, Cipher cipher, Map<String, String> map) {
        if (bArr != null) {
            objectMetadata.addUserMetadata(Headers.f8254T, Base64.encodeAsString(bArr));
        }
        objectMetadata.addUserMetadata(Headers.f8256V, Base64.encodeAsString(cipher.getIV()));
        objectMetadata.addUserMetadata(Headers.f8257W, JsonUtils.m61770a(map));
    }

    /* renamed from: a */
    public static ObjectMetadata m63128a(InitiateMultipartUploadRequest initiateMultipartUploadRequest, byte[] bArr, Cipher cipher, Map<String, String> map) {
        ObjectMetadata objectMetadata = initiateMultipartUploadRequest.getObjectMetadata();
        if (objectMetadata == null) {
            objectMetadata = new ObjectMetadata();
        }
        m63127a(objectMetadata, bArr, cipher, map);
        return objectMetadata;
    }

    /* renamed from: a */
    private static EncryptionMaterials m63112a(Map<String, String> map, EncryptionMaterialsAccessor encryptionMaterialsAccessor) {
        if (encryptionMaterialsAccessor == null) {
            return null;
        }
        return encryptionMaterialsAccessor.getEncryptionMaterials(map);
    }

    /* renamed from: a */
    private static long m63111a(Cipher cipher, PutObjectRequest putObjectRequest, ObjectMetadata objectMetadata) {
        long a = m63123a(putObjectRequest, objectMetadata);
        if (a < 0) {
            return -1L;
        }
        long blockSize = cipher.getBlockSize();
        return a + (blockSize - (a % blockSize));
    }

    /* renamed from: a */
    public static long m63110a(Cipher cipher, UploadPartRequest uploadPartRequest) {
        long j;
        if (uploadPartRequest.getFile() != null) {
            if (uploadPartRequest.getPartSize() > 0) {
                j = uploadPartRequest.getPartSize();
            } else {
                j = uploadPartRequest.getFile().length();
            }
        } else if (uploadPartRequest.getInputStream() == null) {
            return -1L;
        } else {
            j = uploadPartRequest.getPartSize();
        }
        long blockSize = cipher.getBlockSize();
        return j + (blockSize - (j % blockSize));
    }

    /* renamed from: a */
    private static long m63123a(PutObjectRequest putObjectRequest, ObjectMetadata objectMetadata) {
        if (putObjectRequest.getFile() != null) {
            return putObjectRequest.getFile().length();
        }
        if (putObjectRequest.getInputStream() == null || objectMetadata.getRawMetadataValue("Content-Length") == null) {
            return -1L;
        }
        return objectMetadata.getContentLength();
    }

    /* renamed from: a */
    private static Map<String, String> m63134a(EncryptionInstruction encryptionInstruction) {
        HashMap hashMap = new HashMap();
        hashMap.put(Headers.f8257W, JsonUtils.m61770a(encryptionInstruction.m63139b()));
        hashMap.put(Headers.f8254T, Base64.encodeAsString(encryptionInstruction.m63138c()));
        hashMap.put(Headers.f8256V, Base64.encodeAsString(encryptionInstruction.m63137d().getIV()));
        return hashMap;
    }

    /* renamed from: c */
    private static Map<String, String> m63097c(S3Object s3Object) {
        try {
            return JsonUtils.m61771a(m63116a(s3Object.getObjectContent()));
        } catch (Exception e) {
            throw new AmazonClientException("Error parsing JSON instruction file: " + e.getMessage());
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private static String m63116a(InputStream inputStream) throws IOException {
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

    /* renamed from: a */
    private static long m63135a(long j) {
        long j2 = (j - (j % 16)) - 16;
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    /* renamed from: b */
    private static long m63105b(long j) {
        return j + (16 - (j % 16)) + 16;
    }
}
