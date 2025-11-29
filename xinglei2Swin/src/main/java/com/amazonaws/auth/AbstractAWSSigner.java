package com.amazonaws.auth;

import com.alipay.sdk.sys.a;
import com.amazonaws.AmazonClientException;
import com.amazonaws.Request;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.internal.SdkDigestInputStream;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.SortedMap;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public abstract class AbstractAWSSigner implements Signer {
    private static final int BUFFER_SIZE_MULTIPLIER = 5;
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    public static final String EMPTY_STRING_SHA256_HEX = BinaryUtils.toHex(doHash(""));
    private static final ThreadLocal<MessageDigest> SHA256_MESSAGE_DIGEST = new ThreadLocal<MessageDigest>() {
        protected MessageDigest initialValue() {
            try {
                return MessageDigest.getInstance("SHA-256");
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to get SHA256 Function");
                stringBuilder.append(e.getMessage());
                throw new AmazonClientException(stringBuilder.toString(), e);
            }
        }
    };
    private static final int TIME_MILLISEC = 1000;

    protected abstract void addSessionCredentials(Request<?> request, AWSSessionCredentials aWSSessionCredentials);

    protected String signAndBase64Encode(String str, String str2, SigningAlgorithm signingAlgorithm) {
        return signAndBase64Encode(str.getBytes(StringUtils.UTF8), str2, signingAlgorithm);
    }

    protected String signAndBase64Encode(byte[] bArr, String str, SigningAlgorithm signingAlgorithm) {
        try {
            return Base64.encodeAsString(sign(bArr, str.getBytes(StringUtils.UTF8), signingAlgorithm));
        } catch (byte[] bArr2) {
            signingAlgorithm = new StringBuilder();
            signingAlgorithm.append("Unable to calculate a request signature: ");
            signingAlgorithm.append(bArr2.getMessage());
            throw new AmazonClientException(signingAlgorithm.toString(), bArr2);
        }
    }

    public byte[] sign(String str, byte[] bArr, SigningAlgorithm signingAlgorithm) {
        try {
            return sign(str.getBytes(StringUtils.UTF8), bArr, signingAlgorithm);
        } catch (String str2) {
            signingAlgorithm = new StringBuilder();
            signingAlgorithm.append("Unable to calculate a request signature: ");
            signingAlgorithm.append(str2.getMessage());
            throw new AmazonClientException(signingAlgorithm.toString(), str2);
        }
    }

    protected byte[] sign(byte[] bArr, byte[] bArr2, SigningAlgorithm signingAlgorithm) {
        try {
            Mac instance = Mac.getInstance(signingAlgorithm.toString());
            instance.init(new SecretKeySpec(bArr2, signingAlgorithm.toString()));
            return instance.doFinal(bArr);
        } catch (byte[] bArr3) {
            signingAlgorithm = new StringBuilder();
            signingAlgorithm.append("Unable to calculate a request signature: ");
            signingAlgorithm.append(bArr3.getMessage());
            throw new AmazonClientException(signingAlgorithm.toString(), bArr3);
        }
    }

    public byte[] hash(String str) {
        return doHash(str);
    }

    private static byte[] doHash(String str) {
        try {
            MessageDigest messageDigestInstance = getMessageDigestInstance();
            messageDigestInstance.update(str.getBytes(StringUtils.UTF8));
            return messageDigestInstance.digest();
        } catch (String str2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to compute hash while signing request: ");
            stringBuilder.append(str2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), str2);
        }
    }

    protected byte[] hash(InputStream inputStream) {
        try {
            DigestInputStream sdkDigestInputStream = new SdkDigestInputStream(inputStream, getMessageDigestInstance());
            while (sdkDigestInputStream.read(new byte[1024]) > -1) {
            }
            return sdkDigestInputStream.getMessageDigest().digest();
        } catch (InputStream inputStream2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to compute hash while signing request: ");
            stringBuilder.append(inputStream2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), inputStream2);
        }
    }

    public byte[] hash(byte[] bArr) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(bArr);
            return instance.digest();
        } catch (byte[] bArr2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to compute hash while signing request: ");
            stringBuilder.append(bArr2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), bArr2);
        }
    }

    protected String getCanonicalizedQueryString(Map<String, String> map) {
        SortedMap treeMap = new TreeMap();
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            treeMap.put(HttpUtils.urlEncode((String) entry.getKey(), false), HttpUtils.urlEncode((String) entry.getValue(), false));
        }
        map = new StringBuilder();
        Iterator it = treeMap.entrySet().iterator();
        while (it.hasNext()) {
            entry = (Entry) it.next();
            map.append((String) entry.getKey());
            map.append("=");
            map.append((String) entry.getValue());
            if (it.hasNext()) {
                map.append(a.b);
            }
        }
        return map.toString();
    }

    protected String getCanonicalizedQueryString(Request<?> request) {
        if (HttpUtils.usePayloadForQueryParameters(request)) {
            return "";
        }
        return getCanonicalizedQueryString(request.getParameters());
    }

    protected byte[] getBinaryRequestPayload(Request<?> request) {
        if (!HttpUtils.usePayloadForQueryParameters(request)) {
            return getBinaryRequestPayloadWithoutQueryParams(request);
        }
        request = HttpUtils.encodeParameters(request);
        if (request == null) {
            return new byte[null];
        }
        return request.getBytes(StringUtils.UTF8);
    }

    protected String getRequestPayload(Request<?> request) {
        return newString(getBinaryRequestPayload(request));
    }

    protected String getRequestPayloadWithoutQueryParams(Request<?> request) {
        return newString(getBinaryRequestPayloadWithoutQueryParams(request));
    }

    protected byte[] getBinaryRequestPayloadWithoutQueryParams(Request<?> request) {
        request = getBinaryRequestPayloadStreamWithoutQueryParams(request);
        try {
            request.mark(-1);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[5120];
            while (true) {
                int read = request.read(bArr);
                if (read == -1) {
                    byteArrayOutputStream.close();
                    request.reset();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Request<?> request2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to read request payload to sign request: ");
            stringBuilder.append(request2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), request2);
        }
    }

    protected InputStream getBinaryRequestPayloadStream(Request<?> request) {
        if (!HttpUtils.usePayloadForQueryParameters(request)) {
            return getBinaryRequestPayloadStreamWithoutQueryParams(request);
        }
        request = HttpUtils.encodeParameters(request);
        if (request == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        return new ByteArrayInputStream(request.getBytes(StringUtils.UTF8));
    }

    protected InputStream getBinaryRequestPayloadStreamWithoutQueryParams(Request<?> request) {
        try {
            InputStream content = request.getContent();
            if (content == null) {
                return new ByteArrayInputStream(new byte[0]);
            }
            if (content instanceof StringInputStream) {
                return content;
            }
            if (content.markSupported()) {
                return request.getContent();
            }
            throw new AmazonClientException("Unable to read request payload to sign request.");
        } catch (Request<?> request2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to read request payload to sign request: ");
            stringBuilder.append(request2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), request2);
        }
    }

    protected String getCanonicalizedResourcePath(String str) {
        return getCanonicalizedResourcePath(str, true);
    }

    protected String getCanonicalizedResourcePath(String str, boolean z) {
        String str2 = "/";
        if (str != null) {
            if (str.length() != 0) {
                if (z) {
                    str = HttpUtils.urlEncode(str, true);
                }
                if (str.startsWith(str2)) {
                    return str;
                }
                return str2.concat(str);
            }
        }
        return str2;
    }

    protected String getCanonicalizedEndpoint(URI uri) {
        String lowerCase = StringUtils.lowerCase(uri.getHost());
        if (!HttpUtils.isUsingNonDefaultPort(uri)) {
            return lowerCase;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(lowerCase);
        stringBuilder.append(":");
        stringBuilder.append(uri.getPort());
        return stringBuilder.toString();
    }

    protected AWSCredentials sanitizeCredentials(AWSCredentials aWSCredentials) {
        synchronized (aWSCredentials) {
            String aWSAccessKeyId = aWSCredentials.getAWSAccessKeyId();
            String aWSSecretKey = aWSCredentials.getAWSSecretKey();
            String sessionToken = aWSCredentials instanceof AWSSessionCredentials ? ((AWSSessionCredentials) aWSCredentials).getSessionToken() : null;
        }
        if (aWSSecretKey != null) {
            aWSSecretKey = aWSSecretKey.trim();
        }
        if (aWSAccessKeyId != null) {
            aWSAccessKeyId = aWSAccessKeyId.trim();
        }
        if (sessionToken != null) {
            sessionToken = sessionToken.trim();
        }
        if ((aWSCredentials instanceof AWSSessionCredentials) != null) {
            return new BasicSessionCredentials(aWSAccessKeyId, aWSSecretKey, sessionToken);
        }
        return new BasicAWSCredentials(aWSAccessKeyId, aWSSecretKey);
    }

    protected String newString(byte[] bArr) {
        return new String(bArr, StringUtils.UTF8);
    }

    protected Date getSignatureDate(int i) {
        Date date = new Date();
        return i != 0 ? new Date(date.getTime() - ((long) (i * 1000))) : date;
    }

    protected int getTimeOffset(Request<?> request) {
        return SDKGlobalConfiguration.getGlobalTimeOffset() != 0 ? SDKGlobalConfiguration.getGlobalTimeOffset() : request.getTimeOffset();
    }

    private static MessageDigest getMessageDigestInstance() {
        MessageDigest messageDigest = (MessageDigest) SHA256_MESSAGE_DIGEST.get();
        messageDigest.reset();
        return messageDigest;
    }
}
