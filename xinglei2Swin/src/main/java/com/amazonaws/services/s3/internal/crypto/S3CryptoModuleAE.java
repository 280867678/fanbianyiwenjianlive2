package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.kms.AWSKMSClient;
import com.amazonaws.services.s3.AmazonS3EncryptionClient;
import com.amazonaws.services.s3.internal.S3Direct;
import com.amazonaws.services.s3.model.CryptoConfiguration;
import com.amazonaws.services.s3.model.CryptoMode;
import com.amazonaws.services.s3.model.EncryptedGetObjectRequest;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.ExtraMaterialsDescription;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectId;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

@Deprecated
class S3CryptoModuleAE extends S3CryptoModuleBase<MultipartUploadCryptoContext> {
    private static final int BIT_SIZE = 8;
    private static final int DEFAULT_BYTE_SIZE = 10240;

    protected boolean isStrict() {
        return false;
    }

    final void updateUploadContext(MultipartUploadCryptoContext multipartUploadCryptoContext, SdkFilterInputStream sdkFilterInputStream) {
    }

    final SdkFilterInputStream wrapForMultipart(CipherLiteInputStream cipherLiteInputStream, long j) {
        return cipherLiteInputStream;
    }

    static {
        CryptoRuntime.enableBouncyCastle();
    }

    S3CryptoModuleAE(AWSKMSClient aWSKMSClient, S3Direct s3Direct, AWSCredentialsProvider aWSCredentialsProvider, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        super(aWSKMSClient, s3Direct, aWSCredentialsProvider, encryptionMaterialsProvider, cryptoConfiguration);
        aWSKMSClient = cryptoConfiguration.getCryptoMode();
        if (aWSKMSClient == CryptoMode.StrictAuthenticatedEncryption) {
            return;
        }
        if (aWSKMSClient != CryptoMode.AuthenticatedEncryption) {
            throw new IllegalArgumentException();
        }
    }

    S3CryptoModuleAE(S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(null, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    S3CryptoModuleAE(AWSKMSClient aWSKMSClient, S3Direct s3Direct, EncryptionMaterialsProvider encryptionMaterialsProvider, CryptoConfiguration cryptoConfiguration) {
        this(aWSKMSClient, s3Direct, new DefaultAWSCredentialsProviderChain(), encryptionMaterialsProvider, cryptoConfiguration);
    }

    public S3Object getObjectSecurely(GetObjectRequest getObjectRequest) {
        appendUserAgent(getObjectRequest, AmazonS3EncryptionClient.USER_AGENT);
        long[] range = getObjectRequest.getRange();
        if (isStrict()) {
            if (range != null || getObjectRequest.getPartNumber() != null) {
                throw new SecurityException("Range get and getting a part are not allowed in strict crypto mode");
            }
        }
        long[] adjustedCryptoRange = S3CryptoModuleBase.getAdjustedCryptoRange(range);
        if (adjustedCryptoRange != null) {
            getObjectRequest.setRange(adjustedCryptoRange[0], adjustedCryptoRange[1]);
        }
        S3Object object = this.s3.getObject(getObjectRequest);
        S3Object s3Object = null;
        if (object == null) {
            return null;
        }
        if (getObjectRequest instanceof EncryptedGetObjectRequest) {
            s3Object = ((EncryptedGetObjectRequest) getObjectRequest).getInstructionFileSuffix();
        }
        S3Object s3Object2 = s3Object;
        if (s3Object2 != null) {
            try {
                if (!s3Object2.trim().isEmpty()) {
                    getObjectRequest = decipherWithInstFileSuffix(getObjectRequest, range, adjustedCryptoRange, object, s3Object2);
                    return getObjectRequest;
                }
            } catch (GetObjectRequest getObjectRequest2) {
                IOUtils.closeQuietly(object, this.log);
                throw getObjectRequest2;
            } catch (GetObjectRequest getObjectRequest22) {
                IOUtils.closeQuietly(object, this.log);
                throw getObjectRequest22;
            }
        }
        getObjectRequest22 = decipher(getObjectRequest22, range, adjustedCryptoRange, object);
        return getObjectRequest22;
    }

    private S3Object decipher(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3Object s3Object) {
        Closeable s3ObjectWrapper = new S3ObjectWrapper(s3Object, getObjectRequest.getS3ObjectId());
        if (s3ObjectWrapper.hasEncryptionInfo()) {
            return decipherWithMetadata(getObjectRequest, jArr, jArr2, s3ObjectWrapper);
        }
        Closeable fetchInstructionFile = fetchInstructionFile(getObjectRequest.getS3ObjectId(), null);
        if (fetchInstructionFile != null) {
            try {
                if (fetchInstructionFile.isInstructionFile()) {
                    getObjectRequest = decipherWithInstructionFile(getObjectRequest, jArr, jArr2, s3ObjectWrapper, fetchInstructionFile);
                    return getObjectRequest;
                }
                IOUtils.closeQuietly(fetchInstructionFile, this.log);
            } finally {
                IOUtils.closeQuietly(fetchInstructionFile, this.log);
            }
        }
        if (isStrict() != null || this.cryptoConfig.isIgnoreMissingInstructionFile() == null) {
            IOUtils.closeQuietly(s3ObjectWrapper, this.log);
            jArr = new StringBuilder();
            jArr.append("Instruction file not found for S3 object with bucket name: ");
            jArr.append(s3Object.getBucketName());
            jArr.append(", key: ");
            jArr.append(s3Object.getKey());
            throw new SecurityException(jArr.toString());
        }
        this.log.warn(String.format("Unable to detect encryption information for object '%s' in bucket '%s'. Returning object without decryption.", new Object[]{s3Object.getKey(), s3Object.getBucketName()}));
        return adjustToDesiredRange(s3ObjectWrapper, jArr, null).getS3Object();
    }

    private S3Object decipherWithInstFileSuffix(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3Object s3Object, String str) {
        S3ObjectId s3ObjectId = getObjectRequest.getS3ObjectId();
        Closeable fetchInstructionFile = fetchInstructionFile(s3ObjectId, str);
        if (fetchInstructionFile != null) {
            try {
                if (fetchInstructionFile.isInstructionFile()) {
                    getObjectRequest = decipherWithInstructionFile(getObjectRequest, jArr, jArr2, new S3ObjectWrapper(s3Object, s3ObjectId), fetchInstructionFile);
                    return getObjectRequest;
                }
                jArr = new StringBuilder();
                jArr.append("Invalid Instruction file with suffix ");
                jArr.append(str);
                jArr.append(" detected for ");
                jArr.append(s3Object);
                throw new AmazonClientException(jArr.toString());
            } finally {
                IOUtils.closeQuietly(fetchInstructionFile, this.log);
            }
        } else {
            jArr = new StringBuilder();
            jArr.append("Instruction file with suffix ");
            jArr.append(str);
            jArr.append(" is not found for ");
            jArr.append(s3Object);
            throw new AmazonClientException(jArr.toString());
        }
    }

    private S3Object decipherWithInstructionFile(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3ObjectWrapper s3ObjectWrapper, S3ObjectWrapper s3ObjectWrapper2) {
        ExtraMaterialsDescription extraMaterialsDescription = ExtraMaterialsDescription.NONE;
        boolean isStrict = isStrict();
        if (getObjectRequest instanceof EncryptedGetObjectRequest) {
            EncryptedGetObjectRequest encryptedGetObjectRequest = (EncryptedGetObjectRequest) getObjectRequest;
            extraMaterialsDescription = encryptedGetObjectRequest.getExtraMaterialDescription();
            if (!isStrict) {
                isStrict = encryptedGetObjectRequest.isKeyWrapExpected();
            }
        }
        ExtraMaterialsDescription extraMaterialsDescription2 = extraMaterialsDescription;
        boolean z = isStrict;
        getObjectRequest = Collections.unmodifiableMap(JsonUtils.jsonToMap(s3ObjectWrapper2.toJsonString()));
        s3ObjectWrapper2 = ContentCryptoMaterial.fromInstructionFile(getObjectRequest, this.kekMaterialsProvider, this.cryptoConfig.getCryptoProvider(), jArr2, extraMaterialsDescription2, z, this.kms);
        securityCheck(s3ObjectWrapper2, s3ObjectWrapper);
        return adjustToDesiredRange(decrypt(s3ObjectWrapper, s3ObjectWrapper2, jArr2), jArr, getObjectRequest).getS3Object();
    }

    private S3Object decipherWithMetadata(GetObjectRequest getObjectRequest, long[] jArr, long[] jArr2, S3ObjectWrapper s3ObjectWrapper) {
        ExtraMaterialsDescription extraMaterialsDescription = ExtraMaterialsDescription.NONE;
        boolean isStrict = isStrict();
        if (getObjectRequest instanceof EncryptedGetObjectRequest) {
            EncryptedGetObjectRequest encryptedGetObjectRequest = (EncryptedGetObjectRequest) getObjectRequest;
            extraMaterialsDescription = encryptedGetObjectRequest.getExtraMaterialDescription();
            if (!isStrict) {
                isStrict = encryptedGetObjectRequest.isKeyWrapExpected();
            }
        }
        long[] jArr3 = jArr2;
        getObjectRequest = ContentCryptoMaterial.fromObjectMetadata(s3ObjectWrapper.getObjectMetadata(), this.kekMaterialsProvider, this.cryptoConfig.getCryptoProvider(), jArr3, extraMaterialsDescription, isStrict, this.kms);
        securityCheck(getObjectRequest, s3ObjectWrapper);
        return adjustToDesiredRange(decrypt(s3ObjectWrapper, getObjectRequest, jArr2), jArr, null).getS3Object();
    }

    protected final S3ObjectWrapper adjustToDesiredRange(S3ObjectWrapper s3ObjectWrapper, long[] jArr, Map<String, String> map) {
        if (jArr == null) {
            return s3ObjectWrapper;
        }
        long instanceLength = (s3ObjectWrapper.getObjectMetadata().getInstanceLength() - ((long) (s3ObjectWrapper.encryptionSchemeOf(map).getTagLengthInBits() / 8))) - 1;
        if (jArr[1] > instanceLength) {
            jArr[1] = instanceLength;
            if (jArr[0] > jArr[1]) {
                IOUtils.closeQuietly(s3ObjectWrapper.getObjectContent(), this.log);
                s3ObjectWrapper.setObjectContent(new ByteArrayInputStream(new byte[0]));
                return s3ObjectWrapper;
            }
        }
        if (jArr[0] > jArr[1]) {
            return s3ObjectWrapper;
        }
        try {
            InputStream objectContent = s3ObjectWrapper.getObjectContent();
            s3ObjectWrapper.setObjectContent(new S3ObjectInputStream(new AdjustedRangeInputStream(objectContent, jArr[0], jArr[1]), objectContent.getHttpRequest()));
            return s3ObjectWrapper;
        } catch (S3ObjectWrapper s3ObjectWrapper2) {
            map = new StringBuilder();
            map.append("Error adjusting output to desired byte range: ");
            map.append(s3ObjectWrapper2.getMessage());
            throw new AmazonClientException(map.toString());
        }
    }

    public ObjectMetadata getObjectSecurely(GetObjectRequest getObjectRequest, File file) {
        StringBuilder stringBuilder;
        assertParameterNotNull(file, "The destination file parameter must be specified when downloading an object directly to a file");
        getObjectRequest = getObjectSecurely(getObjectRequest);
        Closeable closeable = null;
        if (getObjectRequest == null) {
            return null;
        }
        try {
            Closeable bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                file = new byte[10240];
                while (true) {
                    int read = getObjectRequest.getObjectContent().read(file);
                    if (read > -1) {
                        bufferedOutputStream.write(file, 0, read);
                    } else {
                        IOUtils.closeQuietly(bufferedOutputStream, this.log);
                        IOUtils.closeQuietly(getObjectRequest.getObjectContent(), this.log);
                        return getObjectRequest.getObjectMetadata();
                    }
                }
            } catch (IOException e) {
                file = e;
                closeable = bufferedOutputStream;
                try {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to store object contents to disk: ");
                    stringBuilder.append(file.getMessage());
                    throw new AmazonClientException(stringBuilder.toString(), file);
                } catch (Throwable th) {
                    file = th;
                    IOUtils.closeQuietly(closeable, this.log);
                    IOUtils.closeQuietly(getObjectRequest.getObjectContent(), this.log);
                    throw file;
                }
            } catch (Throwable th2) {
                file = th2;
                closeable = bufferedOutputStream;
                IOUtils.closeQuietly(closeable, this.log);
                IOUtils.closeQuietly(getObjectRequest.getObjectContent(), this.log);
                throw file;
            }
        } catch (IOException e2) {
            file = e2;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to store object contents to disk: ");
            stringBuilder.append(file.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), file);
        }
    }

    final MultipartUploadCryptoContext newUploadContext(InitiateMultipartUploadRequest initiateMultipartUploadRequest, ContentCryptoMaterial contentCryptoMaterial) {
        return new MultipartUploadCryptoContext(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), contentCryptoMaterial);
    }

    final CipherLite cipherLiteForNextPart(MultipartUploadCryptoContext multipartUploadCryptoContext) {
        return multipartUploadCryptoContext.getCipherLite();
    }

    final long computeLastPartSize(UploadPartRequest uploadPartRequest) {
        return uploadPartRequest.getPartSize() + ((long) (this.contentCryptoScheme.getTagLengthInBits() / 8));
    }

    private S3ObjectWrapper decrypt(S3ObjectWrapper s3ObjectWrapper, ContentCryptoMaterial contentCryptoMaterial, long[] jArr) {
        jArr = s3ObjectWrapper.getObjectContent();
        s3ObjectWrapper.setObjectContent(new S3ObjectInputStream(new CipherLiteInputStream(jArr, contentCryptoMaterial.getCipherLite(), 2048), jArr.getHttpRequest()));
        return s3ObjectWrapper;
    }

    private void assertParameterNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    protected final long ciphertextLength(long j) {
        return j + ((long) (this.contentCryptoScheme.getTagLengthInBits() / 8));
    }
}
