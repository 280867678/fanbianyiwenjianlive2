package com.amazonaws.services.s3;

import com.alipay.sdk.sys.a;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.DefaultRequest;
import com.amazonaws.HttpMethod;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.auth.Presigner;
import com.amazonaws.auth.Signer;
import com.amazonaws.auth.SignerFactory;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerCallbackExecutor;
import com.amazonaws.event.ProgressReportingInputStream;
import com.amazonaws.handlers.HandlerChainFactory;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.http.UrlHttpClient;
import com.amazonaws.internal.StaticCredentialsProvider;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.RegionUtils;
import com.amazonaws.retry.PredefinedRetryPolicies;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.services.s3.internal.AWSS3V4Signer;
import com.amazonaws.services.s3.internal.BucketNameUtils;
import com.amazonaws.services.s3.internal.CompleteMultipartUploadRetryCondition;
import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.services.s3.internal.DeleteObjectTaggingHeaderHandler;
import com.amazonaws.services.s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.s3.internal.DigestValidationInputStream;
import com.amazonaws.services.s3.internal.GetObjectTaggingResponseHeaderHandler;
import com.amazonaws.services.s3.internal.ObjectExpirationHeaderHandler;
import com.amazonaws.services.s3.internal.ResponseHeaderHandlerChain;
import com.amazonaws.services.s3.internal.S3ErrorResponseHandler;
import com.amazonaws.services.s3.internal.S3ExecutionContext;
import com.amazonaws.services.s3.internal.S3HttpUtils;
import com.amazonaws.services.s3.internal.S3MetadataResponseHandler;
import com.amazonaws.services.s3.internal.S3ObjectResponseHandler;
import com.amazonaws.services.s3.internal.S3QueryStringSigner;
import com.amazonaws.services.s3.internal.S3RequesterChargedHeaderHandler;
import com.amazonaws.services.s3.internal.S3Signer;
import com.amazonaws.services.s3.internal.S3StringResponseHandler;
import com.amazonaws.services.s3.internal.S3VersionHeaderHandler;
import com.amazonaws.services.s3.internal.S3XmlResponseHandler;
import com.amazonaws.services.s3.internal.SSEResultBase;
import com.amazonaws.services.s3.internal.ServerSideEncryptionHeaderHandler;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.internal.SetObjectTaggingResponseHeaderHandler;
import com.amazonaws.services.s3.metrics.S3ServiceMetric;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.s3.model.BucketPolicy;
import com.amazonaws.services.s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.CopyObjectResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.CreateBucketRequest;
import com.amazonaws.services.s3.model.DeleteBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.DeleteBucketPolicyRequest;
import com.amazonaws.services.s3.model.DeleteBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketRequest;
import com.amazonaws.services.s3.model.DeleteBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.DeleteObjectTaggingRequest;
import com.amazonaws.services.s3.model.DeleteObjectTaggingResult;
import com.amazonaws.services.s3.model.DeleteObjectsRequest;
import com.amazonaws.services.s3.model.DeleteObjectsResult;
import com.amazonaws.services.s3.model.DeleteVersionRequest;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.GenericBucketRequest;
import com.amazonaws.services.s3.model.GetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketAclRequest;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketLocationRequest;
import com.amazonaws.services.s3.model.GetBucketLoggingConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.GetBucketNotificationConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketPolicyRequest;
import com.amazonaws.services.s3.model.GetBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketVersioningConfigurationRequest;
import com.amazonaws.services.s3.model.GetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.GetObjectAclRequest;
import com.amazonaws.services.s3.model.GetObjectMetadataRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.GetObjectTaggingRequest;
import com.amazonaws.services.s3.model.GetObjectTaggingResult;
import com.amazonaws.services.s3.model.GetRequestPaymentConfigurationRequest;
import com.amazonaws.services.s3.model.GetS3AccountOwnerRequest;
import com.amazonaws.services.s3.model.Grant;
import com.amazonaws.services.s3.model.Grantee;
import com.amazonaws.services.s3.model.HeadBucketRequest;
import com.amazonaws.services.s3.model.HeadBucketResult;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsRequest;
import com.amazonaws.services.s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.s3.model.ListBucketsRequest;
import com.amazonaws.services.s3.model.ListMultipartUploadsRequest;
import com.amazonaws.services.s3.model.ListNextBatchOfObjectsRequest;
import com.amazonaws.services.s3.model.ListNextBatchOfVersionsRequest;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ListObjectsV2Request;
import com.amazonaws.services.s3.model.ListObjectsV2Result;
import com.amazonaws.services.s3.model.ListPartsRequest;
import com.amazonaws.services.s3.model.ListVersionsRequest;
import com.amazonaws.services.s3.model.MultiFactorAuthentication;
import com.amazonaws.services.s3.model.MultiObjectDeleteException;
import com.amazonaws.services.s3.model.MultipartUploadListing;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.ObjectTagging;
import com.amazonaws.services.s3.model.Owner;
import com.amazonaws.services.s3.model.PartListing;
import com.amazonaws.services.s3.model.Permission;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.s3.model.RequestPaymentConfiguration.Payer;
import com.amazonaws.services.s3.model.ResponseHeaderOverrides;
import com.amazonaws.services.s3.model.RestoreObjectRequest;
import com.amazonaws.services.s3.model.S3AccelerateUnsupported;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.services.s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.s3.model.SSECustomerKey;
import com.amazonaws.services.s3.model.SetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketAclRequest;
import com.amazonaws.services.s3.model.SetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketInventoryConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketInventoryConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketLoggingConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketMetricsConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketMetricsConfigurationResult;
import com.amazonaws.services.s3.model.SetBucketNotificationConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketPolicyRequest;
import com.amazonaws.services.s3.model.SetBucketReplicationConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketTaggingConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketVersioningConfigurationRequest;
import com.amazonaws.services.s3.model.SetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.s3.model.SetObjectAclRequest;
import com.amazonaws.services.s3.model.SetObjectTaggingRequest;
import com.amazonaws.services.s3.model.SetObjectTaggingResult;
import com.amazonaws.services.s3.model.SetRequestPaymentConfigurationRequest;
import com.amazonaws.services.s3.model.StorageClass;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.VersionListing;
import com.amazonaws.services.s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.s3.model.transform.AclXmlFactory;
import com.amazonaws.services.s3.model.transform.BucketConfigurationXmlFactory;
import com.amazonaws.services.s3.model.transform.BucketNotificationConfigurationStaxUnmarshaller;
import com.amazonaws.services.s3.model.transform.HeadBucketResultHandler;
import com.amazonaws.services.s3.model.transform.MultiObjectDeleteXmlFactory;
import com.amazonaws.services.s3.model.transform.ObjectTaggingXmlFactory;
import com.amazonaws.services.s3.model.transform.RequestPaymentConfigurationXmlFactory;
import com.amazonaws.services.s3.model.transform.RequestXmlFactory;
import com.amazonaws.services.s3.model.transform.Unmarshallers.AccessControlListUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketAccelerateConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketCrossOriginConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketLifecycleConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketLocationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketLoggingConfigurationnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketReplicationConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketTaggingConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketVersioningConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.BucketWebsiteConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.CompleteMultipartUploadResultUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.CopyObjectUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteBucketInventoryConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteBucketMetricsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteObjectTaggingResponseUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.DeleteObjectsResultUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetBucketInventoryConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetBucketMetricsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.GetObjectTaggingResponseUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.InitiateMultipartUploadResultUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketInventoryConfigurationsUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketMetricsConfigurationsUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketsOwnerUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListBucketsUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListMultipartUploadsResultUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListObjectsUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListObjectsV2Unmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.ListPartsResultUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.RequestPaymentConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetBucketAnalyticsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetBucketInventoryConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetBucketMetricsConfigurationUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.SetObjectTaggingResponseUnmarshaller;
import com.amazonaws.services.s3.model.transform.Unmarshallers.VersionListUnmarshaller;
import com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$CompleteMultipartUploadHandler;
import com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$CopyObjectResultHandler;
import com.amazonaws.services.s3.util.Mimetypes;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.LengthCheckInputStream;
import com.amazonaws.util.Md5Utils;
import com.amazonaws.util.RuntimeHttpUtils;
import com.amazonaws.util.ServiceClientHolderInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.ValidationUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.types.BytesRange;

public class AmazonS3Client extends AmazonWebServiceClient implements AmazonS3 {
    private static final int BUCKET_REGION_CACHE_SIZE = 300;
    public static final String S3_SERVICE_NAME = "s3";
    private static final String S3_SIGNER = "S3SignerType";
    private static final String S3_V4_SIGNER = "AWSS3V4SignerType";
    private static final BucketConfigurationXmlFactory bucketConfigurationXmlFactory = new BucketConfigurationXmlFactory();
    private static final Map<String, String> bucketRegionCache = Collections.synchronizedMap(new AmazonS3Client$1(300, 1.1f, true));
    private static Log log = LogFactory.getLog(AmazonS3Client.class);
    private static final RequestPaymentConfigurationXmlFactory requestPaymentConfigurationXmlFactory = new RequestPaymentConfigurationXmlFactory();
    private final AWSCredentialsProvider awsCredentialsProvider;
    protected S3ClientOptions clientOptions;
    volatile String clientRegion;
    private final CompleteMultipartUploadRetryCondition completeMultipartUploadRetryCondition;
    private final S3ErrorResponseHandler errorResponseHandler;
    private int notificationThreshold;
    private final S3XmlResponseHandler<Void> voidResponseHandler;

    public com.amazonaws.services.s3.model.Bucket createBucket(com.amazonaws.services.s3.model.CreateBucketRequest r1) throws com.amazonaws.AmazonClientException, com.amazonaws.AmazonServiceException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.amazonaws.services.s3.AmazonS3Client.createBucket(com.amazonaws.services.s3.model.CreateBucketRequest):com.amazonaws.services.s3.model.Bucket
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "The CreateBucketRequest parameter must be specified when creating a bucket";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r8, r0);
        r0 = r8.getBucketName();
        r1 = r8.getRegion();
        r2 = "The bucket name parameter must be specified when creating a bucket";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r0, r2);
        if (r0 == 0) goto L_0x0018;
        r0 = r0.trim();
        com.amazonaws.services.s3.internal.BucketNameUtils.validateBucketName(r0);
        r2 = com.amazonaws.http.HttpMethodName.PUT;
        r3 = 0;
        r2 = r7.createRequest(r0, r3, r8, r2);
        r4 = r8.getAccessControlList();
        if (r4 == 0) goto L_0x0030;
        r8 = r8.getAccessControlList();
        addAclHeaders(r2, r8);
        goto L_0x0044;
        r4 = r8.getCannedAcl();
        if (r4 == 0) goto L_0x0044;
        r8 = r8.getCannedAcl();
        r8 = r8.toString();
        r4 = "x-amz-acl";
        r2.addHeader(r4, r8);
        r8 = r7.endpoint;
        r8 = r8.getHost();
        r4 = "s3.amazonaws.com";
        r8 = r8.equals(r4);
        if (r8 != 0) goto L_0x006a;
        if (r1 == 0) goto L_0x005a;
        r8 = r1.isEmpty();
        if (r8 == 0) goto L_0x006a;
        r8 = r7.endpoint;
        r8 = r8.getHost();
        r8 = com.amazonaws.regions.RegionUtils.getRegionByEndpoint(r8);
        r1 = r8.getName();
        goto L_0x006a;
        if (r1 == 0) goto L_0x00b1;
        r8 = com.amazonaws.util.StringUtils.upperCase(r1);
        r4 = com.amazonaws.services.s3.model.Region.US_Standard;
        r4 = r4.toString();
        r8 = r8.equals(r4);
        if (r8 != 0) goto L_0x00b1;
        r8 = new com.amazonaws.services.s3.internal.XmlWriter;
        r8.<init>();
        r4 = "CreateBucketConfiguration";
        r5 = "xmlns";
        r6 = "http://s3.amazonaws.com/doc/2006-03-01/";
        r8.start(r4, r5, r6);
        r4 = "LocationConstraint";
        r4 = r8.start(r4);
        r1 = r4.value(r1);
        r1.end();
        r8.end();
        r8 = r8.getBytes();
        r1 = r8.length;
        r1 = java.lang.String.valueOf(r1);
        r4 = "Content-Length";
        r2.addHeader(r4, r1);
        r1 = new java.io.ByteArrayInputStream;
        r1.<init>(r8);
        r2.setContent(r1);
        r8 = r7.voidResponseHandler;
        r7.invoke(r2, r8, r0, r3);
        r8 = new com.amazonaws.services.s3.model.Bucket;
        r8.<init>(r0);
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.createBucket(com.amazonaws.services.s3.model.CreateBucketRequest):com.amazonaws.services.s3.model.Bucket");
    }

    public com.amazonaws.services.s3.model.PutObjectResult putObject(com.amazonaws.services.s3.model.PutObjectRequest r1) throws com.amazonaws.AmazonClientException, com.amazonaws.AmazonServiceException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.amazonaws.services.s3.AmazonS3Client.putObject(com.amazonaws.services.s3.model.PutObjectRequest):com.amazonaws.services.s3.model.PutObjectResult
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r18;
        r0 = r19;
        r2 = "Unable to cleanly close input stream: ";
        r3 = "The PutObjectRequest parameter must be specified when uploading an object";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r0, r3);
        r3 = r19.getBucketName();
        r4 = r19.getKey();
        r5 = r19.getMetadata();
        r6 = r19.getInputStream();
        r7 = r19.getGeneralProgressListener();
        r7 = com.amazonaws.event.ProgressListenerCallbackExecutor.wrapListener(r7);
        if (r5 != 0) goto L_0x002a;
        r5 = new com.amazonaws.services.s3.model.ObjectMetadata;
        r5.<init>();
        r8 = "The bucket name parameter must be specified when uploading an object";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r3, r8);
        r8 = "The key parameter must be specified when uploading an object";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r4, r8);
        r8 = r1.clientOptions;
        r8 = com.amazonaws.services.s3.internal.ServiceUtils.skipMd5CheckPerRequest(r0, r8);
        r9 = r19.getFile();
        r10 = 1;
        r11 = 0;
        if (r9 == 0) goto L_0x009f;
        r6 = r19.getFile();
        r12 = r6.length();
        r5.setContentLength(r12);
        r9 = r5.getContentMD5();
        if (r9 != 0) goto L_0x0055;
        r9 = 1;
        goto L_0x0056;
        r9 = 0;
        r12 = r5.getContentType();
        if (r12 != 0) goto L_0x0067;
        r12 = com.amazonaws.services.s3.util.Mimetypes.getInstance();
        r12 = r12.getMimetype(r6);
        r5.setContentType(r12);
        if (r9 == 0) goto L_0x008f;
        if (r8 != 0) goto L_0x008f;
        r9 = com.amazonaws.util.Md5Utils.md5AsBase64(r6);
        r5.setContentMD5(r9);
        goto L_0x008f;
    L_0x0073:
        r0 = move-exception;
        r2 = new com.amazonaws.AmazonClientException;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Unable to calculate MD5 hash: ";
        r3.append(r4);
        r4 = r0.getMessage();
        r3.append(r4);
        r3 = r3.toString();
        r2.<init>(r3, r0);
        throw r2;
        r9 = new com.amazonaws.services.s3.internal.RepeatableFileInputStream;
        r9.<init>(r6);
        r6 = r9;
        goto L_0x009f;
    L_0x0096:
        r0 = move-exception;
        r2 = new com.amazonaws.AmazonClientException;
        r3 = "Unable to find file to upload";
        r2.<init>(r3, r0);
        throw r2;
        r9 = com.amazonaws.http.HttpMethodName.PUT;
        r9 = r1.createRequest(r3, r4, r0, r9);
        r12 = r19.getAccessControlList();
        if (r12 == 0) goto L_0x00b3;
        r12 = r19.getAccessControlList();
        addAclHeaders(r9, r12);
        goto L_0x00c7;
        r12 = r19.getCannedAcl();
        if (r12 == 0) goto L_0x00c7;
        r12 = r19.getCannedAcl();
        r12 = r12.toString();
        r13 = "x-amz-acl";
        r9.addHeader(r13, r12);
        r12 = r19.getStorageClass();
        if (r12 == 0) goto L_0x00d7;
        r12 = r19.getStorageClass();
        r13 = "x-amz-storage-class";
        r9.addHeader(r13, r12);
        r12 = r19.getRedirectLocation();
        if (r12 == 0) goto L_0x00f3;
        r12 = r19.getRedirectLocation();
        r13 = "x-amz-website-redirect-location";
        r9.addHeader(r13, r12);
        if (r6 != 0) goto L_0x00f3;
        r1.setZeroContentLength(r9);
        r6 = new java.io.ByteArrayInputStream;
        r12 = new byte[r11];
        r6.<init>(r12);
        r12 = r19.getTagging();
        r12 = r1.urlEncodeTags(r12);
        r13 = "x-amz-tagging";
        addHeaderIfNotNull(r9, r13, r12);
        r12 = r19.isRequesterPays();
        populateRequesterPaysHeader(r9, r12);
        r12 = r19.getSSECustomerKey();
        populateSSE_C(r9, r12);
        r12 = "Content-Length";
        r13 = r5.getRawMetadataValue(r12);
        r13 = (java.lang.Long) r13;
        if (r13 != 0) goto L_0x0145;
        r11 = r6.markSupported();
        if (r11 != 0) goto L_0x0139;
        r11 = log;
        r13 = "No content length specified for stream data.  Stream contents will be buffered in memory and could result in out of memory errors.";
        r11.warn(r13);
        r6 = r1.toByteArray(r6);
        r11 = r6.available();
        r11 = java.lang.String.valueOf(r11);
        r9.addHeader(r12, r11);
        r9.setStreaming(r10);
        goto L_0x015c;
        r10 = r1.calculateContentLength(r6);
        r10 = java.lang.String.valueOf(r10);
        r9.addHeader(r12, r10);
        goto L_0x015c;
        r14 = r13.longValue();
        r16 = 0;
        r10 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1));
        if (r10 < 0) goto L_0x015c;
        r10 = new com.amazonaws.util.LengthCheckInputStream;
        r10.<init>(r6, r14, r11);
        r6 = r13.toString();
        r9.addHeader(r12, r6);
        r6 = r10;
        if (r7 == 0) goto L_0x016d;
        r10 = new com.amazonaws.event.ProgressReportingInputStream;
        r10.<init>(r6, r7);
        r6 = r1.notificationThreshold;
        r10.setNotificationThreshold(r6);
        r6 = 2;
        r1.fireProgressEvent(r7, r6);
        r6 = r10;
        r10 = 0;
        r11 = r5.getContentMD5();
        if (r11 != 0) goto L_0x017c;
        if (r8 != 0) goto L_0x017c;
        r10 = new com.amazonaws.services.s3.internal.MD5DigestCalculatingInputStream;
        r10.<init>(r6);
        r6 = r10;
        r11 = r5.getContentType();
        if (r11 != 0) goto L_0x0187;
        r11 = "application/octet-stream";
        r5.setContentType(r11);
        populateRequestMetadata(r9, r5);
        r0 = r19.getSSEAwsKeyManagementParams();
        populateSSE_KMS(r9, r0);
        r9.setContent(r6);
        r11 = 8;
        r0 = new com.amazonaws.services.s3.internal.S3MetadataResponseHandler;
        r0.<init>();
        r0 = r1.invoke(r9, r0, r3, r4);
        r3 = r0;
        r3 = (com.amazonaws.services.s3.model.ObjectMetadata) r3;
        r6.close();
        goto L_0x01c2;
        r0 = move-exception;
        r4 = r0;
        r0 = log;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r2);
        r2 = r4.getMessage();
        r6.append(r2);
        r2 = r6.toString();
        r0.debug(r2, r4);
        goto L_0x01c2;
        r0 = r5.getContentMD5();
        if (r10 == 0) goto L_0x01d0;
        r0 = r10.getMd5Digest();
        r0 = com.amazonaws.util.BinaryUtils.toBase64(r0);
        if (r3 == 0) goto L_0x01f4;
        if (r0 == 0) goto L_0x01f4;
        if (r8 != 0) goto L_0x01f4;
        r2 = com.amazonaws.util.BinaryUtils.fromBase64(r0);
        r4 = r3.getETag();
        r4 = com.amazonaws.util.BinaryUtils.fromHex(r4);
        r2 = java.util.Arrays.equals(r2, r4);
        if (r2 == 0) goto L_0x01e9;
        goto L_0x01f4;
        r1.fireProgressEvent(r7, r11);
        r0 = new com.amazonaws.AmazonClientException;
        r2 = "Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.";
        r0.<init>(r2);
        throw r0;
        r2 = 4;
        r1.fireProgressEvent(r7, r2);
        r2 = new com.amazonaws.services.s3.model.PutObjectResult;
        r2.<init>();
        r4 = r3.getVersionId();
        r2.setVersionId(r4);
        r4 = r3.getSSEAlgorithm();
        r2.setSSEAlgorithm(r4);
        r4 = r3.getSSECustomerAlgorithm();
        r2.setSSECustomerAlgorithm(r4);
        r4 = r3.getSSECustomerKeyMd5();
        r2.setSSECustomerKeyMd5(r4);
        r4 = r3.getExpirationTime();
        r2.setExpirationTime(r4);
        r4 = r3.getExpirationTimeRuleId();
        r2.setExpirationTimeRuleId(r4);
        r4 = r3.getETag();
        r2.setETag(r4);
        r2.setMetadata(r3);
        r3 = r3.isRequesterCharged();
        r2.setRequesterCharged(r3);
        r2.setContentMd5(r0);
        return r2;
        r0 = move-exception;
        r3 = r0;
        goto L_0x0244;
    L_0x023f:
        r0 = move-exception;
        r1.fireProgressEvent(r7, r11);
        throw r0;
        r6.close();
        goto L_0x0262;
        r0 = move-exception;
        r4 = r0;
        r0 = log;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r2);
        r2 = r4.getMessage();
        r5.append(r2);
        r2 = r5.toString();
        r0.debug(r2, r4);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.putObject(com.amazonaws.services.s3.model.PutObjectRequest):com.amazonaws.services.s3.model.PutObjectResult");
    }

    static {
        AwsSdkMetrics.addAll(Arrays.asList(S3ServiceMetric.values()));
        SignerFactory.registerSigner(S3_SIGNER, S3Signer.class);
        SignerFactory.registerSigner(S3_V4_SIGNER, AWSS3V4Signer.class);
    }

    static Map<String, String> getBucketRegionCache() {
        return bucketRegionCache;
    }

    @Deprecated
    public AmazonS3Client() {
        this(new DefaultAWSCredentialsProviderChain());
    }

    @Deprecated
    public AmazonS3Client(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    @Deprecated
    public AmazonS3Client(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), clientConfiguration);
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider) {
        this(aWSCredentialsProvider, new ClientConfiguration());
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        super(clientConfiguration, new UrlHttpClient(clientConfiguration), requestMetricCollector);
        this.errorResponseHandler = new S3ErrorResponseHandler();
        this.voidResponseHandler = new S3XmlResponseHandler(null);
        this.clientOptions = new S3ClientOptions();
        this.notificationThreshold = 1024;
        this.completeMultipartUploadRetryCondition = new CompleteMultipartUploadRetryCondition();
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(clientConfiguration, httpClient);
        this.errorResponseHandler = new S3ErrorResponseHandler();
        this.voidResponseHandler = new S3XmlResponseHandler(null);
        this.clientOptions = new S3ClientOptions();
        this.notificationThreshold = 1024;
        this.completeMultipartUploadRetryCondition = new CompleteMultipartUploadRetryCondition();
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    @Deprecated
    public AmazonS3Client(ClientConfiguration clientConfiguration) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration);
    }

    public AmazonS3Client(AWSCredentials aWSCredentials, Region region) {
        this(aWSCredentials, region, new ClientConfiguration());
    }

    public AmazonS3Client(AWSCredentials aWSCredentials, Region region, ClientConfiguration clientConfiguration) {
        this(aWSCredentials, region, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    public AmazonS3Client(AWSCredentials aWSCredentials, Region region, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this(new StaticCredentialsProvider(aWSCredentials), region, clientConfiguration, httpClient);
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, Region region) {
        this(aWSCredentialsProvider, region, new ClientConfiguration());
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, Region region, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, region, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, Region region, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(clientConfiguration, httpClient);
        this.errorResponseHandler = new S3ErrorResponseHandler();
        this.voidResponseHandler = new S3XmlResponseHandler(null);
        this.clientOptions = new S3ClientOptions();
        this.notificationThreshold = 1024;
        this.completeMultipartUploadRetryCondition = new CompleteMultipartUploadRetryCondition();
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init(region, clientConfiguration);
    }

    public AmazonS3Client(ClientConfiguration clientConfiguration, Region region) {
        this(new DefaultAWSCredentialsProviderChain(), region, clientConfiguration);
    }

    @Deprecated
    private void init() {
        setEndpoint(Constants.S3_HOSTNAME);
        this.endpointPrefix = "s3";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandlerChain("/com/amazonaws/services/s3/request.handlers"));
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandler2Chain("/com/amazonaws/services/s3/request.handler2s"));
    }

    private void init(Region region, ClientConfiguration clientConfiguration) {
        if (this.awsCredentialsProvider == null) {
            throw new IllegalArgumentException("Credentials cannot be null. Credentials is required to sign the request");
        } else if (region != null) {
            this.clientConfiguration = clientConfiguration;
            this.endpointPrefix = "s3";
            setEndpoint(Constants.S3_HOSTNAME);
            setRegion(region);
            region = new HandlerChainFactory();
            this.requestHandler2s.addAll(region.newRequestHandlerChain("/com/amazonaws/services/s3/request.handlers"));
            this.requestHandler2s.addAll(region.newRequestHandler2Chain("/com/amazonaws/services/s3/request.handler2s"));
            region = log;
            clientConfiguration = new StringBuilder();
            clientConfiguration.append("initialized with endpoint = ");
            clientConfiguration.append(this.endpoint);
            region.debug(clientConfiguration.toString());
        } else {
            throw new IllegalArgumentException("Region cannot be null. Region is required to sign the request");
        }
    }

    public void setNotificationThreshold(int i) {
        this.notificationThreshold = i;
    }

    public void setEndpoint(String str) {
        if (str.endsWith(Constants.S3_ACCELERATE_HOSTNAME)) {
            throw new IllegalStateException("To enable accelerate mode, please use AmazonS3Client.setS3ClientOptions(S3ClientOptions.builder().setAccelerateModeEnabled(true).build());");
        }
        super.setEndpoint(str);
        if (str.endsWith(Constants.S3_HOSTNAME) == null) {
            this.clientRegion = AwsHostNameUtils.parseRegionName(this.endpoint.getHost(), "s3");
        }
    }

    public void setRegion(Region region) {
        super.setRegion(region);
        this.clientRegion = region.getName();
    }

    public void setS3ClientOptions(S3ClientOptions s3ClientOptions) {
        this.clientOptions = new S3ClientOptions(s3ClientOptions);
    }

    public VersionListing listNextBatchOfVersions(VersionListing versionListing) throws AmazonClientException, AmazonServiceException {
        return listNextBatchOfVersions(new ListNextBatchOfVersionsRequest(versionListing));
    }

    public VersionListing listNextBatchOfVersions(ListNextBatchOfVersionsRequest listNextBatchOfVersionsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listNextBatchOfVersionsRequest, "The request object parameter must be specified when listing the next batch of versions in a bucket");
        VersionListing previousVersionListing = listNextBatchOfVersionsRequest.getPreviousVersionListing();
        if (previousVersionListing.isTruncated()) {
            return listVersions(listNextBatchOfVersionsRequest.toListVersionsRequest());
        }
        listNextBatchOfVersionsRequest = new VersionListing();
        listNextBatchOfVersionsRequest.setBucketName(previousVersionListing.getBucketName());
        listNextBatchOfVersionsRequest.setDelimiter(previousVersionListing.getDelimiter());
        listNextBatchOfVersionsRequest.setKeyMarker(previousVersionListing.getNextKeyMarker());
        listNextBatchOfVersionsRequest.setVersionIdMarker(previousVersionListing.getNextVersionIdMarker());
        listNextBatchOfVersionsRequest.setMaxKeys(previousVersionListing.getMaxKeys());
        listNextBatchOfVersionsRequest.setPrefix(previousVersionListing.getPrefix());
        listNextBatchOfVersionsRequest.setEncodingType(previousVersionListing.getEncodingType());
        listNextBatchOfVersionsRequest.setTruncated(false);
        return listNextBatchOfVersionsRequest;
    }

    public VersionListing listVersions(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return listVersions(new ListVersionsRequest(str, str2, null, null, null, null));
    }

    public VersionListing listVersions(String str, String str2, String str3, String str4, String str5, Integer num) throws AmazonClientException, AmazonServiceException {
        return listVersions(new ListVersionsRequest().withBucketName(str).withPrefix(str2).withDelimiter(str5).withKeyMarker(str3).withVersionIdMarker(str4).withMaxResults(num));
    }

    public VersionListing listVersions(ListVersionsRequest listVersionsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listVersionsRequest.getBucketName(), "The bucket name parameter must be specified when listing versions in a bucket");
        boolean equals = "url".equals(listVersionsRequest.getEncodingType());
        Request createRequest = createRequest(listVersionsRequest.getBucketName(), null, listVersionsRequest, HttpMethodName.GET);
        createRequest.addParameter("versions", null);
        addParameterIfNotNull(createRequest, "prefix", listVersionsRequest.getPrefix());
        addParameterIfNotNull(createRequest, "delimiter", listVersionsRequest.getDelimiter());
        addParameterIfNotNull(createRequest, "key-marker", listVersionsRequest.getKeyMarker());
        addParameterIfNotNull(createRequest, "version-id-marker", listVersionsRequest.getVersionIdMarker());
        addParameterIfNotNull(createRequest, "encoding-type", listVersionsRequest.getEncodingType());
        if (listVersionsRequest.getMaxResults() != null && listVersionsRequest.getMaxResults().intValue() >= 0) {
            createRequest.addParameter("max-keys", listVersionsRequest.getMaxResults().toString());
        }
        return (VersionListing) invoke(createRequest, new VersionListUnmarshaller(equals), listVersionsRequest.getBucketName(), null);
    }

    public ObjectListing listObjects(String str) throws AmazonClientException, AmazonServiceException {
        return listObjects(new ListObjectsRequest(str, null, null, null, null));
    }

    public ObjectListing listObjects(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return listObjects(new ListObjectsRequest(str, str2, null, null, null));
    }

    public ObjectListing listObjects(ListObjectsRequest listObjectsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listObjectsRequest.getBucketName(), "The bucket name parameter must be specified when listing objects in a bucket");
        boolean equals = "url".equals(listObjectsRequest.getEncodingType());
        Request createRequest = createRequest(listObjectsRequest.getBucketName(), null, listObjectsRequest, HttpMethodName.GET);
        addParameterIfNotNull(createRequest, "prefix", listObjectsRequest.getPrefix());
        addParameterIfNotNull(createRequest, "delimiter", listObjectsRequest.getDelimiter());
        addParameterIfNotNull(createRequest, "marker", listObjectsRequest.getMarker());
        addParameterIfNotNull(createRequest, "encoding-type", listObjectsRequest.getEncodingType());
        populateRequesterPaysHeader(createRequest, listObjectsRequest.isRequesterPays());
        if (listObjectsRequest.getMaxKeys() != null && listObjectsRequest.getMaxKeys().intValue() >= 0) {
            createRequest.addParameter("max-keys", listObjectsRequest.getMaxKeys().toString());
        }
        return (ObjectListing) invoke(createRequest, new ListObjectsUnmarshaller(equals), listObjectsRequest.getBucketName(), null);
    }

    public ListObjectsV2Result listObjectsV2(String str) throws AmazonClientException, AmazonServiceException {
        return listObjectsV2(new ListObjectsV2Request().withBucketName(str));
    }

    public ListObjectsV2Result listObjectsV2(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return listObjectsV2(new ListObjectsV2Request().withBucketName(str).withPrefix(str2));
    }

    public ListObjectsV2Result listObjectsV2(ListObjectsV2Request listObjectsV2Request) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listObjectsV2Request.getBucketName(), "The bucket name parameter must be specified when listing objects in a bucket");
        Request createRequest = createRequest(listObjectsV2Request.getBucketName(), null, listObjectsV2Request, HttpMethodName.GET);
        createRequest.addParameter("list-type", "2");
        addParameterIfNotNull(createRequest, "start-after", listObjectsV2Request.getStartAfter());
        addParameterIfNotNull(createRequest, "continuation-token", listObjectsV2Request.getContinuationToken());
        addParameterIfNotNull(createRequest, "delimiter", listObjectsV2Request.getDelimiter());
        addParameterIfNotNull(createRequest, "max-keys", listObjectsV2Request.getMaxKeys());
        addParameterIfNotNull(createRequest, "prefix", listObjectsV2Request.getPrefix());
        addParameterIfNotNull(createRequest, "encoding-type", listObjectsV2Request.getEncodingType());
        createRequest.addParameter("fetch-owner", Boolean.toString(listObjectsV2Request.isFetchOwner()));
        populateRequesterPaysHeader(createRequest, listObjectsV2Request.isRequesterPays());
        return (ListObjectsV2Result) invoke(createRequest, new ListObjectsV2Unmarshaller("url".equals(listObjectsV2Request.getEncodingType())), listObjectsV2Request.getBucketName(), null);
    }

    public ObjectListing listNextBatchOfObjects(ObjectListing objectListing) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(objectListing, "The previous object listing parameter must be specified when listing the next batch of objects in a bucket");
        return listNextBatchOfObjects(new ListNextBatchOfObjectsRequest(objectListing));
    }

    public ObjectListing listNextBatchOfObjects(ListNextBatchOfObjectsRequest listNextBatchOfObjectsRequest) throws AmazonClientException, AmazonServiceException {
        ObjectListing previousObjectListing = listNextBatchOfObjectsRequest.getPreviousObjectListing();
        if (previousObjectListing.isTruncated()) {
            return listObjects(listNextBatchOfObjectsRequest.toListObjectsRequest());
        }
        listNextBatchOfObjectsRequest = new ObjectListing();
        listNextBatchOfObjectsRequest.setBucketName(previousObjectListing.getBucketName());
        listNextBatchOfObjectsRequest.setDelimiter(previousObjectListing.getDelimiter());
        listNextBatchOfObjectsRequest.setMarker(previousObjectListing.getNextMarker());
        listNextBatchOfObjectsRequest.setMaxKeys(previousObjectListing.getMaxKeys());
        listNextBatchOfObjectsRequest.setPrefix(previousObjectListing.getPrefix());
        listNextBatchOfObjectsRequest.setEncodingType(previousObjectListing.getEncodingType());
        listNextBatchOfObjectsRequest.setTruncated(false);
        return listNextBatchOfObjectsRequest;
    }

    public Owner getS3AccountOwner() throws AmazonClientException, AmazonServiceException {
        return getS3AccountOwner(new GetS3AccountOwnerRequest());
    }

    public Owner getS3AccountOwner(GetS3AccountOwnerRequest getS3AccountOwnerRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getS3AccountOwnerRequest, "The request object parameter getS3AccountOwnerRequest must be specified.");
        return (Owner) invoke(createRequest(null, null, new ListBucketsRequest(), HttpMethodName.GET), new ListBucketsOwnerUnmarshaller(), null, null);
    }

    public List<Bucket> listBuckets(ListBucketsRequest listBucketsRequest) throws AmazonClientException, AmazonServiceException {
        return (List) invoke(createRequest(null, null, listBucketsRequest, HttpMethodName.GET), new ListBucketsUnmarshaller(), null, null);
    }

    public List<Bucket> listBuckets() throws AmazonClientException, AmazonServiceException {
        return listBuckets(new ListBucketsRequest());
    }

    public String getBucketLocation(GetBucketLocationRequest getBucketLocationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getBucketLocationRequest, "The request parameter must be specified when requesting a bucket's location");
        String bucketName = getBucketLocationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when requesting a bucket's location");
        Request createRequest = createRequest(bucketName, null, getBucketLocationRequest, HttpMethodName.GET);
        createRequest.addParameter("location", null);
        return (String) invoke(createRequest, new BucketLocationUnmarshaller(), bucketName, null);
    }

    public String getBucketLocation(String str) throws AmazonClientException, AmazonServiceException {
        return getBucketLocation(new GetBucketLocationRequest(str));
    }

    public Bucket createBucket(String str) throws AmazonClientException, AmazonServiceException {
        return createBucket(new CreateBucketRequest(str));
    }

    public Bucket createBucket(String str, com.amazonaws.services.s3.model.Region region) throws AmazonClientException, AmazonServiceException {
        return createBucket(new CreateBucketRequest(str, region));
    }

    public Bucket createBucket(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return createBucket(new CreateBucketRequest(str, str2));
    }

    public AccessControlList getObjectAcl(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return getObjectAcl(new GetObjectAclRequest(str, str2));
    }

    public AccessControlList getObjectAcl(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        return getObjectAcl(new GetObjectAclRequest(str, str2, str3));
    }

    public AccessControlList getObjectAcl(GetObjectAclRequest getObjectAclRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getObjectAclRequest, "The request parameter must be specified when requesting an object's ACL");
        ValidationUtils.assertParameterNotNull(getObjectAclRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object's ACL");
        ValidationUtils.assertParameterNotNull(getObjectAclRequest.getKey(), "The key parameter must be specified when requesting an object's ACL");
        return getAcl(getObjectAclRequest.getBucketName(), getObjectAclRequest.getKey(), getObjectAclRequest.getVersionId(), getObjectAclRequest.isRequesterPays(), getObjectAclRequest);
    }

    public void setObjectAcl(String str, String str2, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        setObjectAcl(str, str2, null, accessControlList);
    }

    public void setObjectAcl(String str, String str2, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        setObjectAcl(str, str2, null, cannedAccessControlList);
    }

    public void setObjectAcl(String str, String str2, String str3, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        setObjectAcl(new SetObjectAclRequest(str, str2, str3, accessControlList));
    }

    public void setObjectAcl(String str, String str2, String str3, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        setObjectAcl((SetObjectAclRequest) new SetObjectAclRequest(str, str2, str3, accessControlList).withRequestMetricCollector(requestMetricCollector));
    }

    public void setObjectAcl(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        setObjectAcl(new SetObjectAclRequest(str, str2, str3, cannedAccessControlList));
    }

    public void setObjectAcl(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) {
        setObjectAcl((SetObjectAclRequest) new SetObjectAclRequest(str, str2, str3, cannedAccessControlList).withRequestMetricCollector(requestMetricCollector));
    }

    public void setObjectAcl(SetObjectAclRequest setObjectAclRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setObjectAclRequest, "The request must not be null.");
        ValidationUtils.assertParameterNotNull(setObjectAclRequest.getBucketName(), "The bucket name parameter must be specified when setting an object's ACL");
        ValidationUtils.assertParameterNotNull(setObjectAclRequest.getKey(), "The key parameter must be specified when setting an object's ACL");
        if (setObjectAclRequest.getAcl() != null) {
            if (setObjectAclRequest.getCannedAcl() != null) {
                throw new IllegalArgumentException("Only one of the ACL and CannedACL parameters can be specified, not both.");
            }
        }
        if (setObjectAclRequest.getAcl() != null) {
            setAcl(setObjectAclRequest.getBucketName(), setObjectAclRequest.getKey(), setObjectAclRequest.getVersionId(), setObjectAclRequest.getAcl(), setObjectAclRequest.isRequesterPays(), (AmazonWebServiceRequest) setObjectAclRequest);
        } else if (setObjectAclRequest.getCannedAcl() != null) {
            setAcl(setObjectAclRequest.getBucketName(), setObjectAclRequest.getKey(), setObjectAclRequest.getVersionId(), setObjectAclRequest.getCannedAcl(), setObjectAclRequest.isRequesterPays(), (AmazonWebServiceRequest) setObjectAclRequest);
        } else {
            throw new IllegalArgumentException("At least one of the ACL and CannedACL parameters should be specified");
        }
    }

    public AccessControlList getBucketAcl(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucket name parameter must be specified when requesting a bucket's ACL");
        return getAcl(str, null, null, false, null);
    }

    public AccessControlList getBucketAcl(GetBucketAclRequest getBucketAclRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = getBucketAclRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when requesting a bucket's ACL");
        return getAcl(bucketName, null, null, false, getBucketAclRequest);
    }

    public void setBucketAcl(String str, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        setBucketAcl0(str, accessControlList, null);
    }

    public void setBucketAcl(String str, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) {
        setBucketAcl0(str, accessControlList, requestMetricCollector);
    }

    private void setBucketAcl0(String str, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) {
        ValidationUtils.assertParameterNotNull(str, "The bucket name parameter must be specified when setting a bucket's ACL");
        ValidationUtils.assertParameterNotNull(accessControlList, "The ACL parameter must be specified when setting a bucket's ACL");
        setAcl(str, null, null, accessControlList, false, new GenericBucketRequest(str).withRequestMetricCollector(requestMetricCollector));
    }

    public void setBucketAcl(SetBucketAclRequest setBucketAclRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = setBucketAclRequest.getBucketName();
        AccessControlList acl = setBucketAclRequest.getAcl();
        CannedAccessControlList cannedAcl = setBucketAclRequest.getCannedAcl();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting a bucket's ACL");
        if (acl != null) {
            setAcl(bucketName, null, null, acl, false, (AmazonWebServiceRequest) setBucketAclRequest);
        } else if (cannedAcl != null) {
            setAcl(bucketName, null, null, cannedAcl, false, (AmazonWebServiceRequest) setBucketAclRequest);
        } else {
            ValidationUtils.assertParameterNotNull(null, "The ACL parameter must be specified when setting a bucket's ACL");
        }
    }

    public void setBucketAcl(String str, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        setBucketAcl0(str, cannedAccessControlList, null);
    }

    public void setBucketAcl(String str, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        setBucketAcl0(str, cannedAccessControlList, requestMetricCollector);
    }

    private void setBucketAcl0(String str, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucket name parameter must be specified when setting a bucket's ACL");
        ValidationUtils.assertParameterNotNull(cannedAccessControlList, "The ACL parameter must be specified when setting a bucket's ACL");
        setAcl(str, null, null, cannedAccessControlList, false, new GenericBucketRequest(str).withRequestMetricCollector(requestMetricCollector));
    }

    public ObjectMetadata getObjectMetadata(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return getObjectMetadata(new GetObjectMetadataRequest(str, str2));
    }

    public ObjectMetadata getObjectMetadata(GetObjectMetadataRequest getObjectMetadataRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getObjectMetadataRequest, "The GetObjectMetadataRequest parameter must be specified when requesting an object's metadata");
        String bucketName = getObjectMetadataRequest.getBucketName();
        String key = getObjectMetadataRequest.getKey();
        String versionId = getObjectMetadataRequest.getVersionId();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when requesting an object's metadata");
        ValidationUtils.assertParameterNotNull(key, "The key parameter must be specified when requesting an object's metadata");
        Request createRequest = createRequest(bucketName, key, getObjectMetadataRequest, HttpMethodName.HEAD);
        if (versionId != null) {
            createRequest.addParameter("versionId", versionId);
        }
        populateRequesterPaysHeader(createRequest, getObjectMetadataRequest.isRequesterPays());
        addPartNumberIfNotNull(createRequest, getObjectMetadataRequest.getPartNumber());
        populateSSE_C(createRequest, getObjectMetadataRequest.getSSECustomerKey());
        return (ObjectMetadata) invoke(createRequest, new S3MetadataResponseHandler(), bucketName, key);
    }

    public S3Object getObject(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return getObject(new GetObjectRequest(str, str2));
    }

    public boolean doesBucketExist(String str) throws AmazonClientException, AmazonServiceException {
        try {
            headBucket(new HeadBucketRequest(str));
            return true;
        } catch (String str2) {
            if (str2.getStatusCode() != 301) {
                if (str2.getStatusCode() != 403) {
                    if (str2.getStatusCode() == 404) {
                        return null;
                    }
                    throw str2;
                }
            }
            return true;
        }
    }

    public boolean doesObjectExist(String str, String str2) throws AmazonServiceException, AmazonClientException {
        try {
            getObjectMetadata(str, str2);
            return true;
        } catch (String str3) {
            if (str3.getStatusCode() == 404) {
                return null;
            }
            throw str3;
        }
    }

    public HeadBucketResult headBucket(HeadBucketRequest headBucketRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = headBucketRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucketName parameter must be specified.");
        return (HeadBucketResult) invoke(createRequest(bucketName, null, headBucketRequest, HttpMethodName.HEAD), new HeadBucketResultHandler(), bucketName, null);
    }

    public void changeObjectStorageClass(String str, String str2, StorageClass storageClass) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucketName parameter must be specified when changing an object's storage class");
        ValidationUtils.assertParameterNotNull(str2, "The key parameter must be specified when changing an object's storage class");
        ValidationUtils.assertParameterNotNull(storageClass, "The newStorageClass parameter must be specified when changing an object's storage class");
        copyObject(new CopyObjectRequest(str, str2, str, str2).withStorageClass(storageClass.toString()));
    }

    public void setObjectRedirectLocation(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucketName parameter must be specified when changing an object's storage class");
        ValidationUtils.assertParameterNotNull(str2, "The key parameter must be specified when changing an object's storage class");
        ValidationUtils.assertParameterNotNull(str3, "The newStorageClass parameter must be specified when changing an object's storage class");
        copyObject(new CopyObjectRequest(str, str2, str, str2).withRedirectLocation(str3));
    }

    public S3Object getObject(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getObjectRequest, "The GetObjectRequest parameter must be specified when requesting an object");
        ValidationUtils.assertParameterNotNull(getObjectRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object");
        ValidationUtils.assertParameterNotNull(getObjectRequest.getKey(), "The key parameter must be specified when requesting an object");
        Request createRequest = createRequest(getObjectRequest.getBucketName(), getObjectRequest.getKey(), getObjectRequest, HttpMethodName.GET);
        if (getObjectRequest.getVersionId() != null) {
            createRequest.addParameter("versionId", getObjectRequest.getVersionId());
        }
        long[] range = getObjectRequest.getRange();
        if (range != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(BytesRange.PREFIX);
            stringBuilder.append(Long.toString(range[0]));
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            String stringBuilder2 = stringBuilder.toString();
            if (range[1] >= 0) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(Long.toString(range[1]));
                stringBuilder2 = stringBuilder3.toString();
            }
            createRequest.addHeader("Range", stringBuilder2);
        }
        populateRequesterPaysHeader(createRequest, getObjectRequest.isRequesterPays());
        addResponseHeaderParameters(createRequest, getObjectRequest.getResponseHeaders());
        addDateHeader(createRequest, "If-Modified-Since", getObjectRequest.getModifiedSinceConstraint());
        addDateHeader(createRequest, "If-Unmodified-Since", getObjectRequest.getUnmodifiedSinceConstraint());
        addStringListHeader(createRequest, "If-Match", getObjectRequest.getMatchingETagConstraints());
        addStringListHeader(createRequest, "If-None-Match", getObjectRequest.getNonmatchingETagConstraints());
        populateSSE_C(createRequest, getObjectRequest.getSSECustomerKey());
        ProgressListenerCallbackExecutor wrapListener = ProgressListenerCallbackExecutor.wrapListener(getObjectRequest.getGeneralProgressListener());
        try {
            InputStream progressReportingInputStream;
            S3Object s3Object = (S3Object) invoke(createRequest, new S3ObjectResponseHandler(), getObjectRequest.getBucketName(), getObjectRequest.getKey());
            s3Object.setBucketName(getObjectRequest.getBucketName());
            s3Object.setKey(getObjectRequest.getKey());
            InputStream serviceClientHolderInputStream = new ServiceClientHolderInputStream(s3Object.getObjectContent(), this);
            if (wrapListener != null) {
                progressReportingInputStream = new ProgressReportingInputStream(serviceClientHolderInputStream, wrapListener);
                progressReportingInputStream.setFireCompletedEvent(true);
                progressReportingInputStream.setNotificationThreshold(this.notificationThreshold);
                fireProgressEvent(wrapListener, 2);
            } else {
                progressReportingInputStream = serviceClientHolderInputStream;
            }
            if (ServiceUtils.skipMd5CheckPerRequest(getObjectRequest, this.clientOptions) == null && ServiceUtils.skipMd5CheckPerResponse(s3Object.getObjectMetadata(), this.clientOptions) == null) {
                getObjectRequest = s3Object.getObjectMetadata().getETag();
                if (getObjectRequest != null && ServiceUtils.isMultipartUploadETag(getObjectRequest) == null) {
                    try {
                        progressReportingInputStream = new DigestValidationInputStream(progressReportingInputStream, MessageDigest.getInstance("MD5"), BinaryUtils.fromHex(s3Object.getObjectMetadata().getETag()));
                    } catch (GetObjectRequest getObjectRequest2) {
                        log.warn("No MD5 digest algorithm available. Unable to calculate checksum and verify data integrity.", getObjectRequest2);
                    }
                }
                getObjectRequest2 = progressReportingInputStream;
            } else {
                getObjectRequest2 = new LengthCheckInputStream(progressReportingInputStream, s3Object.getObjectMetadata().getContentLength(), true);
            }
            s3Object.setObjectContent(new S3ObjectInputStream(getObjectRequest2));
            return s3Object;
        } catch (GetObjectRequest getObjectRequest22) {
            if (getObjectRequest22.getStatusCode() != 412) {
                if (getObjectRequest22.getStatusCode() != 304) {
                    fireProgressEvent(wrapListener, 8);
                    throw getObjectRequest22;
                }
            }
            fireProgressEvent(wrapListener, 16);
            return null;
        }
    }

    public ObjectMetadata getObject(GetObjectRequest getObjectRequest, File file) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(file, "The destination file parameter must be specified when downloading an object directly to a file");
        boolean z = false;
        if (getObjectRequest.getRange() != null && getObjectRequest.getRange()[0] > 0) {
            z = true;
        }
        getObjectRequest = ServiceUtils.retryableDownloadS3ObjectToFile(file, new AmazonS3Client$2(this, getObjectRequest), z);
        return getObjectRequest == null ? null : getObjectRequest.getObjectMetadata();
    }

    public void deleteBucket(String str) throws AmazonClientException, AmazonServiceException {
        deleteBucket(new DeleteBucketRequest(str));
    }

    public void deleteBucket(DeleteBucketRequest deleteBucketRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(deleteBucketRequest, "The DeleteBucketRequest parameter must be specified when deleting a bucket");
        String bucketName = deleteBucketRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting a bucket");
        invoke(createRequest(bucketName, null, deleteBucketRequest, HttpMethodName.DELETE), this.voidResponseHandler, bucketName, null);
        bucketRegionCache.remove(bucketName);
    }

    public PutObjectResult putObject(String str, String str2, File file) throws AmazonClientException, AmazonServiceException {
        return putObject(new PutObjectRequest(str, str2, file).withMetadata(new ObjectMetadata()));
    }

    public PutObjectResult putObject(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) throws AmazonClientException, AmazonServiceException {
        return putObject(new PutObjectRequest(str, str2, inputStream, objectMetadata));
    }

    private long calculateContentLength(InputStream inputStream) {
        byte[] bArr = new byte[8192];
        inputStream.mark(-1);
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    j += (long) read;
                } else {
                    inputStream.reset();
                    return j;
                }
            } catch (InputStream inputStream2) {
                throw new AmazonClientException("Could not calculate content length.", inputStream2);
            }
        }
    }

    private static void addAclHeaders(Request<? extends AmazonWebServiceRequest> request, AccessControlList accessControlList) {
        AccessControlList<Grant> grants = accessControlList.getGrants();
        Map hashMap = new HashMap();
        for (Grant grant : grants) {
            if (!hashMap.containsKey(grant.getPermission())) {
                hashMap.put(grant.getPermission(), new LinkedList());
            }
            ((Collection) hashMap.get(grant.getPermission())).add(grant.getGrantee());
        }
        for (Permission permission : Permission.values()) {
            if (hashMap.containsKey(permission)) {
                Collection<Grantee> collection = (Collection) hashMap.get(permission);
                StringBuilder stringBuilder = new StringBuilder();
                Object obj = null;
                for (Grantee grantee : collection) {
                    if (obj == null) {
                        obj = 1;
                    } else {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(grantee.getTypeIdentifier());
                    stringBuilder.append("=");
                    String str = "\"";
                    stringBuilder.append(str);
                    stringBuilder.append(grantee.getIdentifier());
                    stringBuilder.append(str);
                }
                request.addHeader(permission.getHeaderName(), stringBuilder.toString());
            }
        }
    }

    public CopyObjectResult copyObject(String str, String str2, String str3, String str4) throws AmazonClientException, AmazonServiceException {
        return copyObject(new CopyObjectRequest(str, str2, str3, str4));
    }

    public CopyObjectResult copyObject(CopyObjectRequest copyObjectRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(copyObjectRequest.getSourceBucketName(), "The source bucket name must be specified when copying an object");
        ValidationUtils.assertParameterNotNull(copyObjectRequest.getSourceKey(), "The source object key must be specified when copying an object");
        ValidationUtils.assertParameterNotNull(copyObjectRequest.getDestinationBucketName(), "The destination bucket name must be specified when copying an object");
        ValidationUtils.assertParameterNotNull(copyObjectRequest.getDestinationKey(), "The destination object key must be specified when copying an object");
        String destinationKey = copyObjectRequest.getDestinationKey();
        String destinationBucketName = copyObjectRequest.getDestinationBucketName();
        Request createRequest = createRequest(destinationBucketName, destinationKey, copyObjectRequest, HttpMethodName.PUT);
        populateRequestWithCopyObjectParameters(createRequest, copyObjectRequest);
        populateSSE_KMS(createRequest, copyObjectRequest.getSSEAwsKeyManagementParams());
        setZeroContentLength(createRequest);
        try {
            XmlResponsesSaxParser$CopyObjectResultHandler xmlResponsesSaxParser$CopyObjectResultHandler = (XmlResponsesSaxParser$CopyObjectResultHandler) invoke(createRequest, new ResponseHeaderHandlerChain(new CopyObjectUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new S3VersionHeaderHandler(), new ObjectExpirationHeaderHandler(), new S3RequesterChargedHeaderHandler()), destinationBucketName, destinationKey);
            if (xmlResponsesSaxParser$CopyObjectResultHandler.getErrorCode() == null) {
                SSEResultBase copyObjectResult = new CopyObjectResult();
                copyObjectResult.setETag(xmlResponsesSaxParser$CopyObjectResultHandler.getETag());
                copyObjectResult.setLastModifiedDate(xmlResponsesSaxParser$CopyObjectResultHandler.getLastModified());
                copyObjectResult.setVersionId(xmlResponsesSaxParser$CopyObjectResultHandler.getVersionId());
                copyObjectResult.setSSEAlgorithm(xmlResponsesSaxParser$CopyObjectResultHandler.getSSEAlgorithm());
                copyObjectResult.setSSECustomerAlgorithm(xmlResponsesSaxParser$CopyObjectResultHandler.getSSECustomerAlgorithm());
                copyObjectResult.setSSECustomerKeyMd5(xmlResponsesSaxParser$CopyObjectResultHandler.getSSECustomerKeyMd5());
                copyObjectResult.setExpirationTime(xmlResponsesSaxParser$CopyObjectResultHandler.getExpirationTime());
                copyObjectResult.setExpirationTimeRuleId(xmlResponsesSaxParser$CopyObjectResultHandler.getExpirationTimeRuleId());
                copyObjectResult.setRequesterCharged(xmlResponsesSaxParser$CopyObjectResultHandler.isRequesterCharged());
                return copyObjectResult;
            }
            destinationKey = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorCode();
            destinationBucketName = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorMessage();
            String errorRequestId = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorRequestId();
            copyObjectRequest = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorHostId();
            AmazonServiceException amazonS3Exception = new AmazonS3Exception(destinationBucketName);
            amazonS3Exception.setErrorCode(destinationKey);
            amazonS3Exception.setErrorType(ErrorType.Service);
            amazonS3Exception.setRequestId(errorRequestId);
            amazonS3Exception.setExtendedRequestId(copyObjectRequest);
            amazonS3Exception.setServiceName(createRequest.getServiceName());
            amazonS3Exception.setStatusCode(200);
            throw amazonS3Exception;
        } catch (CopyObjectRequest copyObjectRequest2) {
            if (copyObjectRequest2.getStatusCode() == 412) {
                return null;
            }
            throw copyObjectRequest2;
        }
    }

    public CopyPartResult copyPart(CopyPartRequest copyPartRequest) {
        ValidationUtils.assertParameterNotNull(copyPartRequest.getSourceBucketName(), "The source bucket name must be specified when copying a part");
        ValidationUtils.assertParameterNotNull(copyPartRequest.getSourceKey(), "The source object key must be specified when copying a part");
        ValidationUtils.assertParameterNotNull(copyPartRequest.getDestinationBucketName(), "The destination bucket name must be specified when copying a part");
        ValidationUtils.assertParameterNotNull(copyPartRequest.getUploadId(), "The upload id must be specified when copying a part");
        ValidationUtils.assertParameterNotNull(copyPartRequest.getDestinationKey(), "The destination object key must be specified when copying a part");
        ValidationUtils.assertParameterNotNull(Integer.valueOf(copyPartRequest.getPartNumber()), "The part number must be specified when copying a part");
        String destinationKey = copyPartRequest.getDestinationKey();
        String destinationBucketName = copyPartRequest.getDestinationBucketName();
        Request createRequest = createRequest(destinationBucketName, destinationKey, copyPartRequest, HttpMethodName.PUT);
        populateRequestWithCopyPartParameters(createRequest, copyPartRequest);
        createRequest.addParameter("uploadId", copyPartRequest.getUploadId());
        createRequest.addParameter("partNumber", Integer.toString(copyPartRequest.getPartNumber()));
        setZeroContentLength(createRequest);
        try {
            XmlResponsesSaxParser$CopyObjectResultHandler xmlResponsesSaxParser$CopyObjectResultHandler = (XmlResponsesSaxParser$CopyObjectResultHandler) invoke(createRequest, new ResponseHeaderHandlerChain(new CopyObjectUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new S3VersionHeaderHandler()), destinationBucketName, destinationKey);
            if (xmlResponsesSaxParser$CopyObjectResultHandler.getErrorCode() == null) {
                SSEResultBase copyPartResult = new CopyPartResult();
                copyPartResult.setETag(xmlResponsesSaxParser$CopyObjectResultHandler.getETag());
                copyPartResult.setPartNumber(copyPartRequest.getPartNumber());
                copyPartResult.setLastModifiedDate(xmlResponsesSaxParser$CopyObjectResultHandler.getLastModified());
                copyPartResult.setVersionId(xmlResponsesSaxParser$CopyObjectResultHandler.getVersionId());
                copyPartResult.setSSEAlgorithm(xmlResponsesSaxParser$CopyObjectResultHandler.getSSEAlgorithm());
                copyPartResult.setSSECustomerAlgorithm(xmlResponsesSaxParser$CopyObjectResultHandler.getSSECustomerAlgorithm());
                copyPartResult.setSSECustomerKeyMd5(xmlResponsesSaxParser$CopyObjectResultHandler.getSSECustomerKeyMd5());
                return copyPartResult;
            }
            copyPartRequest = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorCode();
            destinationBucketName = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorMessage();
            String errorRequestId = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorRequestId();
            destinationKey = xmlResponsesSaxParser$CopyObjectResultHandler.getErrorHostId();
            AmazonServiceException amazonS3Exception = new AmazonS3Exception(destinationBucketName);
            amazonS3Exception.setErrorCode(copyPartRequest);
            amazonS3Exception.setErrorType(ErrorType.Service);
            amazonS3Exception.setRequestId(errorRequestId);
            amazonS3Exception.setExtendedRequestId(destinationKey);
            amazonS3Exception.setServiceName(createRequest.getServiceName());
            amazonS3Exception.setStatusCode(200);
            throw amazonS3Exception;
        } catch (CopyPartRequest copyPartRequest2) {
            if (copyPartRequest2.getStatusCode() == 412) {
                return null;
            }
            throw copyPartRequest2;
        }
    }

    public void deleteObject(String str, String str2) throws AmazonClientException, AmazonServiceException {
        deleteObject(new DeleteObjectRequest(str, str2));
    }

    public void deleteObject(DeleteObjectRequest deleteObjectRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(deleteObjectRequest, "The delete object request must be specified when deleting an object");
        ValidationUtils.assertParameterNotNull(deleteObjectRequest.getBucketName(), "The bucket name must be specified when deleting an object");
        ValidationUtils.assertParameterNotNull(deleteObjectRequest.getKey(), "The key must be specified when deleting an object");
        invoke(createRequest(deleteObjectRequest.getBucketName(), deleteObjectRequest.getKey(), deleteObjectRequest, HttpMethodName.DELETE), this.voidResponseHandler, deleteObjectRequest.getBucketName(), deleteObjectRequest.getKey());
    }

    public DeleteObjectsResult deleteObjects(DeleteObjectsRequest deleteObjectsRequest) {
        Request createRequest = createRequest(deleteObjectsRequest.getBucketName(), null, deleteObjectsRequest, HttpMethodName.POST);
        createRequest.addParameter("delete", null);
        if (deleteObjectsRequest.getMfa() != null) {
            populateRequestWithMfaDetails(createRequest, deleteObjectsRequest.getMfa());
        }
        populateRequesterPaysHeader(createRequest, deleteObjectsRequest.isRequesterPays());
        byte[] convertToXmlByteArray = new MultiObjectDeleteXmlFactory().convertToXmlByteArray(deleteObjectsRequest);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        try {
            createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(convertToXmlByteArray)));
            HttpResponseHandler responseHeaderHandlerChain = new ResponseHeaderHandlerChain(new DeleteObjectsResultUnmarshaller(), new S3RequesterChargedHeaderHandler());
            DeleteObjectsResponse deleteObjectsResponse = (DeleteObjectsResponse) invoke(createRequest, responseHeaderHandlerChain, deleteObjectsRequest.getBucketName(), null);
            if (deleteObjectsResponse.getErrors().isEmpty()) {
                return new DeleteObjectsResult(deleteObjectsResponse.getDeletedObjects(), deleteObjectsResponse.isRequesterCharged());
            }
            Map responseHeaders = responseHeaderHandlerChain.getResponseHeaders();
            AmazonServiceException multiObjectDeleteException = new MultiObjectDeleteException(deleteObjectsResponse.getErrors(), deleteObjectsResponse.getDeletedObjects());
            multiObjectDeleteException.setStatusCode(200);
            multiObjectDeleteException.setRequestId((String) responseHeaders.get(Headers.REQUEST_ID));
            multiObjectDeleteException.setExtendedRequestId((String) responseHeaders.get(Headers.EXTENDED_REQUEST_ID));
            multiObjectDeleteException.setCloudFrontId((String) responseHeaders.get(Headers.CLOUD_FRONT_ID));
            throw multiObjectDeleteException;
        } catch (DeleteObjectsRequest deleteObjectsRequest2) {
            throw new AmazonClientException("Couldn't compute md5 sum", deleteObjectsRequest2);
        }
    }

    public void deleteVersion(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        deleteVersion(new DeleteVersionRequest(str, str2, str3));
    }

    public void deleteVersion(DeleteVersionRequest deleteVersionRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(deleteVersionRequest, "The delete version request object must be specified when deleting a version");
        String bucketName = deleteVersionRequest.getBucketName();
        String key = deleteVersionRequest.getKey();
        String versionId = deleteVersionRequest.getVersionId();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when deleting a version");
        ValidationUtils.assertParameterNotNull(key, "The key must be specified when deleting a version");
        ValidationUtils.assertParameterNotNull(versionId, "The version ID must be specified when deleting a version");
        Request createRequest = createRequest(bucketName, key, deleteVersionRequest, HttpMethodName.DELETE);
        if (versionId != null) {
            createRequest.addParameter("versionId", versionId);
        }
        if (deleteVersionRequest.getMfa() != null) {
            populateRequestWithMfaDetails(createRequest, deleteVersionRequest.getMfa());
        }
        invoke(createRequest, this.voidResponseHandler, bucketName, key);
    }

    public void setBucketVersioningConfiguration(SetBucketVersioningConfigurationRequest setBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setBucketVersioningConfigurationRequest, "The SetBucketVersioningConfigurationRequest object must be specified when setting versioning configuration");
        String bucketName = setBucketVersioningConfigurationRequest.getBucketName();
        BucketVersioningConfiguration versioningConfiguration = setBucketVersioningConfigurationRequest.getVersioningConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting versioning configuration");
        ValidationUtils.assertParameterNotNull(versioningConfiguration, "The bucket versioning parameter must be specified when setting versioning configuration");
        if (versioningConfiguration.isMfaDeleteEnabled() != null) {
            ValidationUtils.assertParameterNotNull(setBucketVersioningConfigurationRequest.getMfa(), "The MFA parameter must be specified when changing MFA Delete status in the versioning configuration");
        }
        Request createRequest = createRequest(bucketName, null, setBucketVersioningConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("versioning", null);
        if (!(versioningConfiguration.isMfaDeleteEnabled() == null || setBucketVersioningConfigurationRequest.getMfa() == null)) {
            populateRequestWithMfaDetails(createRequest, setBucketVersioningConfigurationRequest.getMfa());
        }
        setBucketVersioningConfigurationRequest = bucketConfigurationXmlFactory.convertToXmlByteArray(versioningConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(setBucketVersioningConfigurationRequest.length));
        createRequest.setContent(new ByteArrayInputStream(setBucketVersioningConfigurationRequest));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketVersioningConfiguration getBucketVersioningConfiguration(String str) throws AmazonClientException, AmazonServiceException {
        return getBucketVersioningConfiguration(new GetBucketVersioningConfigurationRequest(str));
    }

    public BucketVersioningConfiguration getBucketVersioningConfiguration(GetBucketVersioningConfigurationRequest getBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getBucketVersioningConfigurationRequest, "The request object parameter getBucketVersioningConfigurationRequest must be specified.");
        String bucketName = getBucketVersioningConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when querying versioning configuration");
        Request createRequest = createRequest(bucketName, null, getBucketVersioningConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("versioning", null);
        return (BucketVersioningConfiguration) invoke(createRequest, new BucketVersioningConfigurationUnmarshaller(), bucketName, null);
    }

    public BucketWebsiteConfiguration getBucketWebsiteConfiguration(String str) throws AmazonClientException, AmazonServiceException {
        return getBucketWebsiteConfiguration(new GetBucketWebsiteConfigurationRequest(str));
    }

    public BucketWebsiteConfiguration getBucketWebsiteConfiguration(GetBucketWebsiteConfigurationRequest getBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = getBucketWebsiteConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when requesting a bucket's website configuration");
        Request createRequest = createRequest(bucketName, null, getBucketWebsiteConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("website", null);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        try {
            return (BucketWebsiteConfiguration) invoke(createRequest, new BucketWebsiteConfigurationUnmarshaller(), bucketName, null);
        } catch (GetBucketWebsiteConfigurationRequest getBucketWebsiteConfigurationRequest2) {
            if (getBucketWebsiteConfigurationRequest2.getStatusCode() == 404) {
                return null;
            }
            throw getBucketWebsiteConfigurationRequest2;
        }
    }

    public BucketLifecycleConfiguration getBucketLifecycleConfiguration(String str) {
        return getBucketLifecycleConfiguration(new GetBucketLifecycleConfigurationRequest(str));
    }

    public BucketLifecycleConfiguration getBucketLifecycleConfiguration(GetBucketLifecycleConfigurationRequest getBucketLifecycleConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(getBucketLifecycleConfigurationRequest, "The request object pamameter getBucketLifecycleConfigurationRequest must be specified.");
        String bucketName = getBucketLifecycleConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specifed when retrieving the bucket lifecycle configuration.");
        Request createRequest = createRequest(bucketName, null, getBucketLifecycleConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("lifecycle", null);
        try {
            return (BucketLifecycleConfiguration) invoke(createRequest, new BucketLifecycleConfigurationUnmarshaller(), bucketName, null);
        } catch (GetBucketLifecycleConfigurationRequest getBucketLifecycleConfigurationRequest2) {
            if (getBucketLifecycleConfigurationRequest2.getStatusCode() == 404) {
                return null;
            }
            throw getBucketLifecycleConfigurationRequest2;
        }
    }

    public void setBucketLifecycleConfiguration(String str, BucketLifecycleConfiguration bucketLifecycleConfiguration) {
        setBucketLifecycleConfiguration(new SetBucketLifecycleConfigurationRequest(str, bucketLifecycleConfiguration));
    }

    public void setBucketLifecycleConfiguration(SetBucketLifecycleConfigurationRequest setBucketLifecycleConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(setBucketLifecycleConfigurationRequest, "The set bucket lifecycle configuration request object must be specified.");
        String bucketName = setBucketLifecycleConfigurationRequest.getBucketName();
        BucketLifecycleConfiguration lifecycleConfiguration = setBucketLifecycleConfigurationRequest.getLifecycleConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting bucket lifecycle configuration.");
        ValidationUtils.assertParameterNotNull(lifecycleConfiguration, "The lifecycle configuration parameter must be specified when setting bucket lifecycle configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketLifecycleConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("lifecycle", null);
        byte[] convertToXmlByteArray = new BucketConfigurationXmlFactory().convertToXmlByteArray(lifecycleConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        try {
            createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(convertToXmlByteArray)));
            invoke(createRequest, this.voidResponseHandler, bucketName, null);
        } catch (SetBucketLifecycleConfigurationRequest setBucketLifecycleConfigurationRequest2) {
            throw new AmazonClientException("Couldn't compute md5 sum", setBucketLifecycleConfigurationRequest2);
        }
    }

    public void deleteBucketLifecycleConfiguration(String str) {
        deleteBucketLifecycleConfiguration(new DeleteBucketLifecycleConfigurationRequest(str));
    }

    public void deleteBucketLifecycleConfiguration(DeleteBucketLifecycleConfigurationRequest deleteBucketLifecycleConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(deleteBucketLifecycleConfigurationRequest, "The delete bucket lifecycle configuration request object must be specified.");
        String bucketName = deleteBucketLifecycleConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting bucket lifecycle configuration.");
        Request createRequest = createRequest(bucketName, null, deleteBucketLifecycleConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("lifecycle", null);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(String str) {
        return getBucketCrossOriginConfiguration(new GetBucketCrossOriginConfigurationRequest(str));
    }

    public BucketCrossOriginConfiguration getBucketCrossOriginConfiguration(GetBucketCrossOriginConfigurationRequest getBucketCrossOriginConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(getBucketCrossOriginConfigurationRequest, "The request object parameter getBucketCrossOriginConfigurationRequest must be specified.");
        String bucketName = getBucketCrossOriginConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when retrieving the bucket cross origin configuration.");
        Request createRequest = createRequest(bucketName, null, getBucketCrossOriginConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("cors", null);
        try {
            return (BucketCrossOriginConfiguration) invoke(createRequest, new BucketCrossOriginConfigurationUnmarshaller(), bucketName, null);
        } catch (GetBucketCrossOriginConfigurationRequest getBucketCrossOriginConfigurationRequest2) {
            if (getBucketCrossOriginConfigurationRequest2.getStatusCode() == 404) {
                return null;
            }
            throw getBucketCrossOriginConfigurationRequest2;
        }
    }

    public void setBucketCrossOriginConfiguration(String str, BucketCrossOriginConfiguration bucketCrossOriginConfiguration) {
        setBucketCrossOriginConfiguration(new SetBucketCrossOriginConfigurationRequest(str, bucketCrossOriginConfiguration));
    }

    public void setBucketCrossOriginConfiguration(SetBucketCrossOriginConfigurationRequest setBucketCrossOriginConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(setBucketCrossOriginConfigurationRequest, "The set bucket cross origin configuration request object must be specified.");
        String bucketName = setBucketCrossOriginConfigurationRequest.getBucketName();
        BucketCrossOriginConfiguration crossOriginConfiguration = setBucketCrossOriginConfigurationRequest.getCrossOriginConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting bucket cross origin configuration.");
        ValidationUtils.assertParameterNotNull(crossOriginConfiguration, "The cross origin configuration parameter must be specified when setting bucket cross origin configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketCrossOriginConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("cors", null);
        byte[] convertToXmlByteArray = new BucketConfigurationXmlFactory().convertToXmlByteArray(crossOriginConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        try {
            createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(convertToXmlByteArray)));
            invoke(createRequest, this.voidResponseHandler, bucketName, null);
        } catch (SetBucketCrossOriginConfigurationRequest setBucketCrossOriginConfigurationRequest2) {
            throw new AmazonClientException("Couldn't compute md5 sum", setBucketCrossOriginConfigurationRequest2);
        }
    }

    public void deleteBucketCrossOriginConfiguration(String str) {
        deleteBucketCrossOriginConfiguration(new DeleteBucketCrossOriginConfigurationRequest(str));
    }

    public void deleteBucketCrossOriginConfiguration(DeleteBucketCrossOriginConfigurationRequest deleteBucketCrossOriginConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(deleteBucketCrossOriginConfigurationRequest, "The delete bucket cross origin configuration request object must be specified.");
        String bucketName = deleteBucketCrossOriginConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting bucket cross origin configuration.");
        Request createRequest = createRequest(bucketName, null, deleteBucketCrossOriginConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("cors", null);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketTaggingConfiguration getBucketTaggingConfiguration(String str) {
        return getBucketTaggingConfiguration(new GetBucketTaggingConfigurationRequest(str));
    }

    public BucketTaggingConfiguration getBucketTaggingConfiguration(GetBucketTaggingConfigurationRequest getBucketTaggingConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(getBucketTaggingConfigurationRequest, "The request object parameter getBucketTaggingConfigurationRequest must be specifed.");
        String bucketName = getBucketTaggingConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when retrieving the bucket tagging configuration.");
        Request createRequest = createRequest(bucketName, null, getBucketTaggingConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("tagging", null);
        try {
            return (BucketTaggingConfiguration) invoke(createRequest, new BucketTaggingConfigurationUnmarshaller(), bucketName, null);
        } catch (GetBucketTaggingConfigurationRequest getBucketTaggingConfigurationRequest2) {
            if (getBucketTaggingConfigurationRequest2.getStatusCode() == 404) {
                return null;
            }
            throw getBucketTaggingConfigurationRequest2;
        }
    }

    public void setBucketTaggingConfiguration(String str, BucketTaggingConfiguration bucketTaggingConfiguration) {
        setBucketTaggingConfiguration(new SetBucketTaggingConfigurationRequest(str, bucketTaggingConfiguration));
    }

    public void setBucketTaggingConfiguration(SetBucketTaggingConfigurationRequest setBucketTaggingConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(setBucketTaggingConfigurationRequest, "The set bucket tagging configuration request object must be specified.");
        String bucketName = setBucketTaggingConfigurationRequest.getBucketName();
        BucketTaggingConfiguration taggingConfiguration = setBucketTaggingConfigurationRequest.getTaggingConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting bucket tagging configuration.");
        ValidationUtils.assertParameterNotNull(taggingConfiguration, "The tagging configuration parameter must be specified when setting bucket tagging configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketTaggingConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("tagging", null);
        byte[] convertToXmlByteArray = new BucketConfigurationXmlFactory().convertToXmlByteArray(taggingConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        try {
            createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(convertToXmlByteArray)));
            invoke(createRequest, this.voidResponseHandler, bucketName, null);
        } catch (SetBucketTaggingConfigurationRequest setBucketTaggingConfigurationRequest2) {
            throw new AmazonClientException("Couldn't compute md5 sum", setBucketTaggingConfigurationRequest2);
        }
    }

    public void deleteBucketTaggingConfiguration(String str) {
        deleteBucketTaggingConfiguration(new DeleteBucketTaggingConfigurationRequest(str));
    }

    public void deleteBucketTaggingConfiguration(DeleteBucketTaggingConfigurationRequest deleteBucketTaggingConfigurationRequest) {
        ValidationUtils.assertParameterNotNull(deleteBucketTaggingConfigurationRequest, "The delete bucket tagging configuration request object must be specified.");
        String bucketName = deleteBucketTaggingConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting bucket tagging configuration.");
        Request createRequest = createRequest(bucketName, null, deleteBucketTaggingConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("tagging", null);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public void setBucketWebsiteConfiguration(String str, BucketWebsiteConfiguration bucketWebsiteConfiguration) throws AmazonClientException, AmazonServiceException {
        setBucketWebsiteConfiguration(new SetBucketWebsiteConfigurationRequest(str, bucketWebsiteConfiguration));
    }

    public void setBucketWebsiteConfiguration(SetBucketWebsiteConfigurationRequest setBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = setBucketWebsiteConfigurationRequest.getBucketName();
        BucketWebsiteConfiguration configuration = setBucketWebsiteConfigurationRequest.getConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting a bucket's website configuration");
        ValidationUtils.assertParameterNotNull(configuration, "The bucket website configuration parameter must be specified when setting a bucket's website configuration");
        if (configuration.getRedirectAllRequestsTo() == null) {
            ValidationUtils.assertParameterNotNull(configuration.getIndexDocumentSuffix(), "The bucket website configuration parameter must specify the index document suffix when setting a bucket's website configuration");
        }
        Request createRequest = createRequest(bucketName, null, setBucketWebsiteConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("website", null);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(configuration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public void deleteBucketWebsiteConfiguration(String str) throws AmazonClientException, AmazonServiceException {
        deleteBucketWebsiteConfiguration(new DeleteBucketWebsiteConfigurationRequest(str));
    }

    public void deleteBucketWebsiteConfiguration(DeleteBucketWebsiteConfigurationRequest deleteBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = deleteBucketWebsiteConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting a bucket's website configuration");
        Request createRequest = createRequest(bucketName, null, deleteBucketWebsiteConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("website", null);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public void setBucketNotificationConfiguration(String str, BucketNotificationConfiguration bucketNotificationConfiguration) throws AmazonClientException, AmazonServiceException {
        setBucketNotificationConfiguration(new SetBucketNotificationConfigurationRequest(str, bucketNotificationConfiguration));
    }

    public void setBucketNotificationConfiguration(SetBucketNotificationConfigurationRequest setBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setBucketNotificationConfigurationRequest, "The set bucket notification configuration request object must be specified.");
        String bucketName = setBucketNotificationConfigurationRequest.getBucketName();
        BucketNotificationConfiguration notificationConfiguration = setBucketNotificationConfigurationRequest.getNotificationConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting bucket notification configuration.");
        ValidationUtils.assertParameterNotNull(notificationConfiguration, "The notification configuration parameter must be specified when setting bucket notification configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketNotificationConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter(TransferService.INTENT_KEY_NOTIFICATION, null);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(notificationConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketNotificationConfiguration getBucketNotificationConfiguration(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucket name parameter must be specified when querying notification configuration");
        return getBucketNotificationConfiguration(new GetBucketNotificationConfigurationRequest(str));
    }

    public BucketNotificationConfiguration getBucketNotificationConfiguration(GetBucketNotificationConfigurationRequest getBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = getBucketNotificationConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket request must specify a bucket name when querying notification configuration");
        Request createRequest = createRequest(bucketName, null, getBucketNotificationConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter(TransferService.INTENT_KEY_NOTIFICATION, null);
        return (BucketNotificationConfiguration) invoke(createRequest, BucketNotificationConfigurationStaxUnmarshaller.getInstance(), bucketName, null);
    }

    public BucketLoggingConfiguration getBucketLoggingConfiguration(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucket name parameter must be specified when requesting a bucket's logging status");
        return getBucketLoggingConfiguration(new GetBucketLoggingConfigurationRequest(str));
    }

    public BucketLoggingConfiguration getBucketLoggingConfiguration(GetBucketLoggingConfigurationRequest getBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getBucketLoggingConfigurationRequest, "The bucket logging configuration");
        Request createRequest = createRequest(getBucketLoggingConfigurationRequest.getBucketName(), null, getBucketLoggingConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("logging", null);
        return (BucketLoggingConfiguration) invoke(createRequest, new BucketLoggingConfigurationnmarshaller(), getBucketLoggingConfigurationRequest.getBucketName(), null);
    }

    public void setBucketLoggingConfiguration(SetBucketLoggingConfigurationRequest setBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setBucketLoggingConfigurationRequest, "The set bucket logging configuration request object must be specified when enabling server access logging");
        String bucketName = setBucketLoggingConfigurationRequest.getBucketName();
        BucketLoggingConfiguration loggingConfiguration = setBucketLoggingConfigurationRequest.getLoggingConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when enabling server access logging");
        ValidationUtils.assertParameterNotNull(loggingConfiguration, "The logging configuration parameter must be specified when enabling server access logging");
        Request createRequest = createRequest(bucketName, null, setBucketLoggingConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("logging", null);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(loggingConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketAccelerateConfiguration getBucketAccelerateConfiguration(String str) throws AmazonServiceException, AmazonClientException {
        return getBucketAccelerateConfiguration(new GetBucketAccelerateConfigurationRequest(str));
    }

    public BucketAccelerateConfiguration getBucketAccelerateConfiguration(GetBucketAccelerateConfigurationRequest getBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketAccelerateConfigurationRequest, "getBucketAccelerateConfigurationRequest must be specified.");
        String bucketName = getBucketAccelerateConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when querying accelerate configuration");
        Request createRequest = createRequest(bucketName, null, getBucketAccelerateConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("accelerate", null);
        return (BucketAccelerateConfiguration) invoke(createRequest, new BucketAccelerateConfigurationUnmarshaller(), bucketName, null);
    }

    public void setBucketAccelerateConfiguration(String str, BucketAccelerateConfiguration bucketAccelerateConfiguration) throws AmazonServiceException, AmazonClientException {
        setBucketAccelerateConfiguration(new SetBucketAccelerateConfigurationRequest(str, bucketAccelerateConfiguration));
    }

    public void setBucketAccelerateConfiguration(SetBucketAccelerateConfigurationRequest setBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(setBucketAccelerateConfigurationRequest, "setBucketAccelerateConfigurationRequest must be specified");
        String bucketName = setBucketAccelerateConfigurationRequest.getBucketName();
        BucketAccelerateConfiguration accelerateConfiguration = setBucketAccelerateConfigurationRequest.getAccelerateConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting accelerate configuration.");
        ValidationUtils.assertParameterNotNull(accelerateConfiguration, "The bucket accelerate configuration parameter must be specified.");
        ValidationUtils.assertParameterNotNull(accelerateConfiguration.getStatus(), "The status parameter must be specified when updating bucket accelerate configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketAccelerateConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("accelerate", null);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(accelerateConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public BucketPolicy getBucketPolicy(String str) throws AmazonClientException, AmazonServiceException {
        return getBucketPolicy(new GetBucketPolicyRequest(str));
    }

    public void setBucketPolicy(String str, String str2) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(str, "The bucket name must be specified when setting a bucket policy");
        ValidationUtils.assertParameterNotNull(str2, "The policy text must be specified when setting a bucket policy");
        Request createRequest = createRequest(str, null, new GenericBucketRequest(str), HttpMethodName.PUT);
        createRequest.addParameter("policy", null);
        str2 = ServiceUtils.toByteArray(str2);
        createRequest.addHeader("Content-Length", String.valueOf(str2.length));
        createRequest.setContent(new ByteArrayInputStream(str2));
        invoke(createRequest, this.voidResponseHandler, str, null);
    }

    public void deleteBucketPolicy(String str) throws AmazonClientException, AmazonServiceException {
        deleteBucketPolicy(new DeleteBucketPolicyRequest(str));
    }

    public BucketPolicy getBucketPolicy(GetBucketPolicyRequest getBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(getBucketPolicyRequest, "The request object must be specified when getting a bucket policy");
        String bucketName = getBucketPolicyRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when getting a bucket policy");
        Request createRequest = createRequest(bucketName, null, getBucketPolicyRequest, HttpMethodName.GET);
        createRequest.addParameter("policy", null);
        BucketPolicy bucketPolicy = new BucketPolicy();
        try {
            bucketPolicy.setPolicyText((String) invoke(createRequest, new S3StringResponseHandler(), bucketName, null));
            return bucketPolicy;
        } catch (GetBucketPolicyRequest getBucketPolicyRequest2) {
            if (getBucketPolicyRequest2.getErrorCode().equals("NoSuchBucketPolicy")) {
                return bucketPolicy;
            }
            throw getBucketPolicyRequest2;
        }
    }

    public void setBucketPolicy(SetBucketPolicyRequest setBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(setBucketPolicyRequest, "The request object must be specified when setting a bucket policy");
        String bucketName = setBucketPolicyRequest.getBucketName();
        String policyText = setBucketPolicyRequest.getPolicyText();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when setting a bucket policy");
        ValidationUtils.assertParameterNotNull(policyText, "The policy text must be specified when setting a bucket policy");
        Request createRequest = createRequest(bucketName, null, setBucketPolicyRequest, HttpMethodName.PUT);
        createRequest.addParameter("policy", null);
        byte[] toByteArray = ServiceUtils.toByteArray(policyText);
        createRequest.addHeader("Content-Length", String.valueOf(toByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(toByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public void deleteBucketPolicy(DeleteBucketPolicyRequest deleteBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(deleteBucketPolicyRequest, "The request object must be specified when deleting a bucket policy");
        String bucketName = deleteBucketPolicyRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name must be specified when deleting a bucket policy");
        Request createRequest = createRequest(bucketName, null, deleteBucketPolicyRequest, HttpMethodName.DELETE);
        createRequest.addParameter("policy", null);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public URL generatePresignedUrl(String str, String str2, Date date) throws AmazonClientException {
        return generatePresignedUrl(str, str2, date, HttpMethod.GET);
    }

    public URL generatePresignedUrl(String str, String str2, Date date, HttpMethod httpMethod) throws AmazonClientException {
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(str, str2, httpMethod);
        generatePresignedUrlRequest.setExpiration(date);
        return generatePresignedUrl(generatePresignedUrlRequest);
    }

    public URL generatePresignedUrl(GeneratePresignedUrlRequest generatePresignedUrlRequest) throws AmazonClientException {
        ValidationUtils.assertParameterNotNull(generatePresignedUrlRequest, "The request parameter must be specified when generating a pre-signed URL");
        String bucketName = generatePresignedUrlRequest.getBucketName();
        String key = generatePresignedUrlRequest.getKey();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when generating a pre-signed URL");
        ValidationUtils.assertParameterNotNull(generatePresignedUrlRequest.getMethod(), "The HTTP method request parameter must be specified when generating a pre-signed URL");
        if (generatePresignedUrlRequest.getExpiration() == null) {
            generatePresignedUrlRequest.setExpiration(new Date(System.currentTimeMillis() + 900000));
        }
        Request createRequest = createRequest(bucketName, key, generatePresignedUrlRequest, HttpMethodName.valueOf(generatePresignedUrlRequest.getMethod().toString()));
        addParameterIfNotNull(createRequest, "versionId", generatePresignedUrlRequest.getVersionId());
        if (generatePresignedUrlRequest.isZeroByteContent()) {
            createRequest.setContent(new ByteArrayInputStream(new byte[0]));
        }
        for (Entry entry : generatePresignedUrlRequest.getRequestParameters().entrySet()) {
            createRequest.addParameter((String) entry.getKey(), (String) entry.getValue());
        }
        if (generatePresignedUrlRequest.getContentType() != null) {
            createRequest.addHeader("Content-Type", generatePresignedUrlRequest.getContentType());
        }
        if (generatePresignedUrlRequest.getContentMd5() != null) {
            createRequest.addHeader("Content-MD5", generatePresignedUrlRequest.getContentMd5());
        }
        populateSSE_C(createRequest, generatePresignedUrlRequest.getSSECustomerKey());
        addHeaderIfNotNull(createRequest, Headers.SERVER_SIDE_ENCRYPTION, generatePresignedUrlRequest.getSSEAlgorithm());
        addHeaderIfNotNull(createRequest, Headers.SERVER_SIDE_ENCRYPTION_KMS_KEY_ID, generatePresignedUrlRequest.getKmsCmkId());
        Map customQueryParameters = generatePresignedUrlRequest.getCustomQueryParameters();
        if (customQueryParameters != null) {
            for (Entry entry2 : customQueryParameters.entrySet()) {
                createRequest.addParameter((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        addResponseHeaderParameters(createRequest, generatePresignedUrlRequest.getResponseHeaders());
        Signer createSigner = createSigner(createRequest, bucketName, key);
        if (createSigner instanceof Presigner) {
            ((Presigner) createSigner).presignRequest(createRequest, this.awsCredentialsProvider.getCredentials(), generatePresignedUrlRequest.getExpiration());
        } else {
            presignRequest(createRequest, generatePresignedUrlRequest.getMethod(), bucketName, key, generatePresignedUrlRequest.getExpiration(), null);
        }
        return ServiceUtils.convertRequestToUrl(createRequest, true);
    }

    public void abortMultipartUpload(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(abortMultipartUploadRequest, "The request parameter must be specified when aborting a multipart upload");
        ValidationUtils.assertParameterNotNull(abortMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when aborting a multipart upload");
        ValidationUtils.assertParameterNotNull(abortMultipartUploadRequest.getKey(), "The key parameter must be specified when aborting a multipart upload");
        ValidationUtils.assertParameterNotNull(abortMultipartUploadRequest.getUploadId(), "The upload ID parameter must be specified when aborting a multipart upload");
        String bucketName = abortMultipartUploadRequest.getBucketName();
        String key = abortMultipartUploadRequest.getKey();
        Request createRequest = createRequest(bucketName, key, abortMultipartUploadRequest, HttpMethodName.DELETE);
        createRequest.addParameter("uploadId", abortMultipartUploadRequest.getUploadId());
        populateRequesterPaysHeader(createRequest, abortMultipartUploadRequest.isRequesterPays());
        invoke(createRequest, this.voidResponseHandler, bucketName, key);
    }

    public CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(completeMultipartUploadRequest, "The request parameter must be specified when completing a multipart upload");
        String bucketName = completeMultipartUploadRequest.getBucketName();
        String key = completeMultipartUploadRequest.getKey();
        String uploadId = completeMultipartUploadRequest.getUploadId();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when completing a multipart upload");
        ValidationUtils.assertParameterNotNull(key, "The key parameter must be specified when completing a multipart upload");
        ValidationUtils.assertParameterNotNull(uploadId, "The upload ID parameter must be specified when completing a multipart upload");
        ValidationUtils.assertParameterNotNull(completeMultipartUploadRequest.getPartETags(), "The part ETags parameter must be specified when completing a multipart upload");
        int i = 0;
        while (true) {
            Request createRequest = createRequest(bucketName, key, completeMultipartUploadRequest, HttpMethodName.POST);
            createRequest.addParameter("uploadId", uploadId);
            populateRequesterPaysHeader(createRequest, completeMultipartUploadRequest.isRequesterPays());
            byte[] convertToXmlByteArray = RequestXmlFactory.convertToXmlByteArray(completeMultipartUploadRequest.getPartETags());
            createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
            createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
            createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
            XmlResponsesSaxParser$CompleteMultipartUploadHandler xmlResponsesSaxParser$CompleteMultipartUploadHandler = (XmlResponsesSaxParser$CompleteMultipartUploadHandler) invoke(createRequest, new ResponseHeaderHandlerChain(new CompleteMultipartUploadResultUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new ObjectExpirationHeaderHandler(), new S3VersionHeaderHandler(), new S3RequesterChargedHeaderHandler()), bucketName, key);
            if (xmlResponsesSaxParser$CompleteMultipartUploadHandler.getCompleteMultipartUploadResult() != null) {
                return xmlResponsesSaxParser$CompleteMultipartUploadHandler.getCompleteMultipartUploadResult();
            }
            int i2 = i + 1;
            if (shouldRetryCompleteMultipartUpload(completeMultipartUploadRequest, xmlResponsesSaxParser$CompleteMultipartUploadHandler.getAmazonS3Exception(), i)) {
                i = i2;
            } else {
                throw xmlResponsesSaxParser$CompleteMultipartUploadHandler.getAmazonS3Exception();
            }
        }
    }

    private boolean shouldRetryCompleteMultipartUpload(AmazonWebServiceRequest amazonWebServiceRequest, AmazonS3Exception amazonS3Exception, int i) {
        RetryPolicy retryPolicy = this.clientConfiguration.getRetryPolicy();
        if (retryPolicy != null) {
            if (retryPolicy.getRetryCondition() != null) {
                if (retryPolicy == PredefinedRetryPolicies.NO_RETRY_POLICY) {
                    return false;
                }
                return this.completeMultipartUploadRetryCondition.shouldRetry(amazonWebServiceRequest, amazonS3Exception, i);
            }
        }
        return false;
    }

    public InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(initiateMultipartUploadRequest, "The request parameter must be specified when initiating a multipart upload");
        ValidationUtils.assertParameterNotNull(initiateMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when initiating a multipart upload");
        ValidationUtils.assertParameterNotNull(initiateMultipartUploadRequest.getKey(), "The key parameter must be specified when initiating a multipart upload");
        Request createRequest = createRequest(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), initiateMultipartUploadRequest, HttpMethodName.POST);
        createRequest.addParameter("uploads", null);
        if (initiateMultipartUploadRequest.getStorageClass() != null) {
            createRequest.addHeader(Headers.STORAGE_CLASS, initiateMultipartUploadRequest.getStorageClass().toString());
        }
        if (initiateMultipartUploadRequest.getRedirectLocation() != null) {
            createRequest.addHeader(Headers.REDIRECT_LOCATION, initiateMultipartUploadRequest.getRedirectLocation());
        }
        if (initiateMultipartUploadRequest.getAccessControlList() != null) {
            addAclHeaders(createRequest, initiateMultipartUploadRequest.getAccessControlList());
        } else if (initiateMultipartUploadRequest.getCannedACL() != null) {
            createRequest.addHeader(Headers.S3_CANNED_ACL, initiateMultipartUploadRequest.getCannedACL().toString());
        }
        ObjectMetadata objectMetadata = initiateMultipartUploadRequest.objectMetadata;
        if (objectMetadata != null) {
            populateRequestMetadata(createRequest, objectMetadata);
        }
        addHeaderIfNotNull(createRequest, Headers.S3_TAGGING, urlEncodeTags(initiateMultipartUploadRequest.getTagging()));
        populateRequesterPaysHeader(createRequest, initiateMultipartUploadRequest.isRequesterPays());
        populateSSE_C(createRequest, initiateMultipartUploadRequest.getSSECustomerKey());
        populateSSE_KMS(createRequest, initiateMultipartUploadRequest.getSSEAwsKeyManagementParams());
        setZeroContentLength(createRequest);
        createRequest.setContent(new ByteArrayInputStream(new byte[0]));
        return (InitiateMultipartUploadResult) invoke(createRequest, new ResponseHeaderHandlerChain(new InitiateMultipartUploadResultUnmarshaller(), new ServerSideEncryptionHeaderHandler()), initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey());
    }

    public MultipartUploadListing listMultipartUploads(ListMultipartUploadsRequest listMultipartUploadsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listMultipartUploadsRequest, "The request parameter must be specified when listing multipart uploads");
        ValidationUtils.assertParameterNotNull(listMultipartUploadsRequest.getBucketName(), "The bucket name parameter must be specified when listing multipart uploads");
        Request createRequest = createRequest(listMultipartUploadsRequest.getBucketName(), null, listMultipartUploadsRequest, HttpMethodName.GET);
        createRequest.addParameter("uploads", null);
        if (listMultipartUploadsRequest.getKeyMarker() != null) {
            createRequest.addParameter("key-marker", listMultipartUploadsRequest.getKeyMarker());
        }
        if (listMultipartUploadsRequest.getMaxUploads() != null) {
            createRequest.addParameter("max-uploads", listMultipartUploadsRequest.getMaxUploads().toString());
        }
        if (listMultipartUploadsRequest.getUploadIdMarker() != null) {
            createRequest.addParameter("upload-id-marker", listMultipartUploadsRequest.getUploadIdMarker());
        }
        if (listMultipartUploadsRequest.getDelimiter() != null) {
            createRequest.addParameter("delimiter", listMultipartUploadsRequest.getDelimiter());
        }
        if (listMultipartUploadsRequest.getPrefix() != null) {
            createRequest.addParameter("prefix", listMultipartUploadsRequest.getPrefix());
        }
        if (listMultipartUploadsRequest.getEncodingType() != null) {
            createRequest.addParameter("encoding-type", listMultipartUploadsRequest.getEncodingType());
        }
        return (MultipartUploadListing) invoke(createRequest, new ListMultipartUploadsResultUnmarshaller(), listMultipartUploadsRequest.getBucketName(), null);
    }

    public PartListing listParts(ListPartsRequest listPartsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.assertParameterNotNull(listPartsRequest, "The request parameter must be specified when listing parts");
        ValidationUtils.assertParameterNotNull(listPartsRequest.getBucketName(), "The bucket name parameter must be specified when listing parts");
        ValidationUtils.assertParameterNotNull(listPartsRequest.getKey(), "The key parameter must be specified when listing parts");
        ValidationUtils.assertParameterNotNull(listPartsRequest.getUploadId(), "The upload ID parameter must be specified when listing parts");
        Request createRequest = createRequest(listPartsRequest.getBucketName(), listPartsRequest.getKey(), listPartsRequest, HttpMethodName.GET);
        createRequest.addParameter("uploadId", listPartsRequest.getUploadId());
        if (listPartsRequest.getMaxParts() != null) {
            createRequest.addParameter("max-parts", listPartsRequest.getMaxParts().toString());
        }
        if (listPartsRequest.getPartNumberMarker() != null) {
            createRequest.addParameter("part-number-marker", listPartsRequest.getPartNumberMarker().toString());
        }
        if (listPartsRequest.getEncodingType() != null) {
            createRequest.addParameter("encoding-type", listPartsRequest.getEncodingType());
        }
        populateRequesterPaysHeader(createRequest, listPartsRequest.isRequesterPays());
        return (PartListing) invoke(createRequest, new ListPartsResultUnmarshaller(), listPartsRequest.getBucketName(), listPartsRequest.getKey());
    }

    public com.amazonaws.services.s3.model.UploadPartResult uploadPart(com.amazonaws.services.s3.model.UploadPartRequest r13) throws com.amazonaws.AmazonClientException, com.amazonaws.AmazonServiceException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r12 = this;
        r0 = "The request parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r13, r0);
        r0 = r13.getBucketName();
        r1 = r13.getKey();
        r2 = r13.getUploadId();
        r3 = r13.getPartNumber();
        r8 = r13.getPartSize();
        r4 = "The bucket name parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r0, r4);
        r4 = "The key parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r1, r4);
        r4 = "The upload ID parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r2, r4);
        r4 = java.lang.Integer.valueOf(r3);
        r5 = "The part number parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r4, r5);
        r4 = java.lang.Long.valueOf(r8);
        r5 = "The part size parameter must be specified when uploading a part";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r4, r5);
        r4 = com.amazonaws.http.HttpMethodName.PUT;
        r11 = r12.createRequest(r0, r1, r13, r4);
        r4 = "uploadId";
        r11.addParameter(r4, r2);
        r2 = java.lang.Integer.toString(r3);
        r4 = "partNumber";
        r11.addParameter(r4, r2);
        r2 = r13.getObjectMetadata();
        if (r2 == 0) goto L_0x0057;
    L_0x0054:
        populateRequestMetadata(r11, r2);
    L_0x0057:
        r2 = r13.getMd5Digest();
        r4 = "Content-MD5";
        addHeaderIfNotNull(r11, r4, r2);
        r2 = java.lang.Long.toString(r8);
        r4 = "Content-Length";
        r11.addHeader(r4, r2);
        r2 = r13.isRequesterPays();
        populateRequesterPaysHeader(r11, r2);
        r2 = r13.getSSECustomerKey();
        populateSSE_C(r11, r2);
        r2 = r13.getInputStream();
        if (r2 == 0) goto L_0x0082;
    L_0x007d:
        r2 = r13.getInputStream();
        goto L_0x009c;
    L_0x0082:
        r2 = r13.getFile();
        if (r2 == 0) goto L_0x014e;
    L_0x0088:
        r2 = new com.amazonaws.services.s3.internal.InputSubstream;	 Catch:{ FileNotFoundException -> 0x0145 }
        r5 = new com.amazonaws.services.s3.internal.RepeatableFileInputStream;	 Catch:{ FileNotFoundException -> 0x0145 }
        r4 = r13.getFile();	 Catch:{ FileNotFoundException -> 0x0145 }
        r5.<init>(r4);	 Catch:{ FileNotFoundException -> 0x0145 }
        r6 = r13.getFileOffset();	 Catch:{ FileNotFoundException -> 0x0145 }
        r10 = 1;	 Catch:{ FileNotFoundException -> 0x0145 }
        r4 = r2;	 Catch:{ FileNotFoundException -> 0x0145 }
        r4.<init>(r5, r6, r8, r10);	 Catch:{ FileNotFoundException -> 0x0145 }
    L_0x009c:
        r4 = 0;
        r5 = r13.getMd5Digest();
        if (r5 != 0) goto L_0x00b1;
    L_0x00a3:
        r5 = r12.clientOptions;
        r5 = com.amazonaws.services.s3.internal.ServiceUtils.skipMd5CheckPerRequest(r13, r5);
        if (r5 != 0) goto L_0x00b1;
    L_0x00ab:
        r4 = new com.amazonaws.services.s3.internal.MD5DigestCalculatingInputStream;
        r4.<init>(r2);
        r2 = r4;
    L_0x00b1:
        r13 = r13.getGeneralProgressListener();
        r13 = com.amazonaws.event.ProgressListenerCallbackExecutor.wrapListener(r13);
        if (r13 == 0) goto L_0x00cb;
    L_0x00bb:
        r5 = new com.amazonaws.event.ProgressReportingInputStream;
        r5.<init>(r2, r13);
        r2 = r12.notificationThreshold;
        r5.setNotificationThreshold(r2);
        r2 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r12.fireProgressEvent(r13, r2);
        r2 = r5;
    L_0x00cb:
        r11.setContent(r2);	 Catch:{ AmazonClientException -> 0x0138 }
        r5 = new com.amazonaws.services.s3.internal.S3MetadataResponseHandler;	 Catch:{ AmazonClientException -> 0x0138 }
        r5.<init>();	 Catch:{ AmazonClientException -> 0x0138 }
        r0 = r12.invoke(r11, r5, r0, r1);	 Catch:{ AmazonClientException -> 0x0138 }
        r0 = (com.amazonaws.services.s3.model.ObjectMetadata) r0;	 Catch:{ AmazonClientException -> 0x0138 }
        if (r0 == 0) goto L_0x0100;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x00db:
        if (r4 == 0) goto L_0x0100;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x00dd:
        r1 = r12.clientOptions;	 Catch:{ AmazonClientException -> 0x0138 }
        r1 = com.amazonaws.services.s3.internal.ServiceUtils.skipMd5CheckPerResponse(r0, r1);	 Catch:{ AmazonClientException -> 0x0138 }
        if (r1 != 0) goto L_0x0100;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x00e5:
        r1 = r4.getMd5Digest();	 Catch:{ AmazonClientException -> 0x0138 }
        r4 = r0.getETag();	 Catch:{ AmazonClientException -> 0x0138 }
        r4 = com.amazonaws.util.BinaryUtils.fromHex(r4);	 Catch:{ AmazonClientException -> 0x0138 }
        r1 = java.util.Arrays.equals(r1, r4);	 Catch:{ AmazonClientException -> 0x0138 }
        if (r1 == 0) goto L_0x00f8;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x00f7:
        goto L_0x0100;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x00f8:
        r0 = new com.amazonaws.AmazonClientException;	 Catch:{ AmazonClientException -> 0x0138 }
        r1 = "Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.";	 Catch:{ AmazonClientException -> 0x0138 }
        r0.<init>(r1);	 Catch:{ AmazonClientException -> 0x0138 }
        throw r0;	 Catch:{ AmazonClientException -> 0x0138 }
    L_0x0100:
        r1 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;	 Catch:{ AmazonClientException -> 0x0138 }
        r12.fireProgressEvent(r13, r1);	 Catch:{ AmazonClientException -> 0x0138 }
        r1 = new com.amazonaws.services.s3.model.UploadPartResult;	 Catch:{ AmazonClientException -> 0x0138 }
        r1.<init>();	 Catch:{ AmazonClientException -> 0x0138 }
        r4 = r0.getETag();	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setETag(r4);	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setPartNumber(r3);	 Catch:{ AmazonClientException -> 0x0138 }
        r3 = r0.getSSEAlgorithm();	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setSSEAlgorithm(r3);	 Catch:{ AmazonClientException -> 0x0138 }
        r3 = r0.getSSECustomerAlgorithm();	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setSSECustomerAlgorithm(r3);	 Catch:{ AmazonClientException -> 0x0138 }
        r3 = r0.getSSECustomerKeyMd5();	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setSSECustomerKeyMd5(r3);	 Catch:{ AmazonClientException -> 0x0138 }
        r0 = r0.isRequesterCharged();	 Catch:{ AmazonClientException -> 0x0138 }
        r1.setRequesterCharged(r0);	 Catch:{ AmazonClientException -> 0x0138 }
        if (r2 == 0) goto L_0x0135;
    L_0x0132:
        r2.close();	 Catch:{ Exception -> 0x0135 }
    L_0x0135:
        return r1;
    L_0x0136:
        r13 = move-exception;
        goto L_0x013f;
    L_0x0138:
        r0 = move-exception;
        r1 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r12.fireProgressEvent(r13, r1);	 Catch:{ all -> 0x0136 }
        throw r0;	 Catch:{ all -> 0x0136 }
    L_0x013f:
        if (r2 == 0) goto L_0x0144;
    L_0x0141:
        r2.close();	 Catch:{ Exception -> 0x0144 }
    L_0x0144:
        throw r13;
    L_0x0145:
        r13 = move-exception;
        r0 = new java.lang.IllegalArgumentException;
        r1 = "The specified file doesn't exist";
        r0.<init>(r1, r13);
        throw r0;
    L_0x014e:
        r13 = new java.lang.IllegalArgumentException;
        r0 = "A File or InputStream must be specified when uploading part";
        r13.<init>(r0);
        throw r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.uploadPart(com.amazonaws.services.s3.model.UploadPartRequest):com.amazonaws.services.s3.model.UploadPartResult");
    }

    public S3ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest) {
        return (S3ResponseMetadata) this.client.getResponseMetadataForRequest(amazonWebServiceRequest);
    }

    public void restoreObject(RestoreObjectRequest restoreObjectRequest) throws AmazonServiceException {
        String bucketName = restoreObjectRequest.getBucketName();
        String key = restoreObjectRequest.getKey();
        String versionId = restoreObjectRequest.getVersionId();
        int expirationInDays = restoreObjectRequest.getExpirationInDays();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when copying a glacier object");
        ValidationUtils.assertParameterNotNull(key, "The key parameter must be specified when copying a glacier object");
        if (expirationInDays != -1) {
            Request createRequest = createRequest(bucketName, key, restoreObjectRequest, HttpMethodName.POST);
            createRequest.addParameter("restore", null);
            if (versionId != null) {
                createRequest.addParameter("versionId", versionId);
            }
            populateRequesterPaysHeader(createRequest, restoreObjectRequest.isRequesterPays());
            restoreObjectRequest = RequestXmlFactory.convertToXmlByteArray(restoreObjectRequest);
            createRequest.addHeader("Content-Length", String.valueOf(restoreObjectRequest.length));
            createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
            createRequest.setContent(new ByteArrayInputStream(restoreObjectRequest));
            try {
                createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(restoreObjectRequest)));
                invoke(createRequest, this.voidResponseHandler, bucketName, key);
                return;
            } catch (RestoreObjectRequest restoreObjectRequest2) {
                throw new AmazonClientException("Couldn't compute md5 sum", restoreObjectRequest2);
            }
        }
        throw new IllegalArgumentException("The expiration in days parameter must be specified when copying a glacier object");
    }

    public void restoreObject(String str, String str2, int i) throws AmazonServiceException {
        restoreObject(new RestoreObjectRequest(str, str2, i));
    }

    private void fireProgressEvent(ProgressListenerCallbackExecutor progressListenerCallbackExecutor, int i) {
        if (progressListenerCallbackExecutor != null) {
            ProgressEvent progressEvent = new ProgressEvent(0);
            progressEvent.setEventCode(i);
            progressListenerCallbackExecutor.progressChanged(progressEvent);
        }
    }

    private AccessControlList getAcl(String str, String str2, String str3, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request createRequest = createRequest(str, str2, amazonWebServiceRequest, HttpMethodName.GET);
        createRequest.addParameter("acl", null);
        if (str3 != null) {
            createRequest.addParameter("versionId", str3);
        }
        populateRequesterPaysHeader(createRequest, z);
        return (AccessControlList) invoke(createRequest, new AccessControlListUnmarshaller(), str, str2);
    }

    private void setAcl(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request createRequest = createRequest(str, str2, amazonWebServiceRequest, HttpMethodName.PUT);
        createRequest.addParameter("acl", null);
        createRequest.addHeader(Headers.S3_CANNED_ACL, cannedAccessControlList.toString());
        if (str3 != null) {
            createRequest.addParameter("versionId", str3);
        }
        populateRequesterPaysHeader(createRequest, z);
        invoke(createRequest, this.voidResponseHandler, str, str2);
    }

    private void setAcl(String str, String str2, String str3, AccessControlList accessControlList, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request createRequest = createRequest(str, str2, amazonWebServiceRequest, HttpMethodName.PUT);
        createRequest.addParameter("acl", null);
        if (str3 != null) {
            createRequest.addParameter("versionId", str3);
        }
        populateRequesterPaysHeader(createRequest, z);
        str3 = new AclXmlFactory().convertToXmlByteArray(accessControlList);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.addHeader("Content-Length", String.valueOf(str3.length));
        createRequest.setContent(new ByteArrayInputStream(str3));
        invoke(createRequest, this.voidResponseHandler, str, str2);
    }

    protected Signer createSigner(Request<?> request, String str, String str2) {
        URI uri;
        if (this.clientOptions.isAccelerateModeEnabled()) {
            uri = this.endpoint;
        } else {
            uri = request.getEndpoint();
        }
        Signer signerByURI = getSignerByURI(uri);
        if (!isSignerOverridden()) {
            String str3;
            if ((signerByURI instanceof AWSS3V4Signer) && noExplicitRegionProvided(request)) {
                str3 = this.clientRegion == null ? (String) bucketRegionCache.get(str) : this.clientRegion;
                if (str3 != null) {
                    resolveRequestEndpoint(request, str, str2, RuntimeHttpUtils.toUri(RegionUtils.getRegion(str3).getServiceEndpoint("s3"), this.clientConfiguration));
                    AWSS3V4Signer aWSS3V4Signer = (AWSS3V4Signer) signerByURI;
                    setAWSS3V4SignerWithServiceNameAndRegion(aWSS3V4Signer, str3);
                    return aWSS3V4Signer;
                } else if (request.getOriginalRequest() instanceof GeneratePresignedUrlRequest) {
                    return createSigV2Signer(request, str, str2);
                }
            }
            str3 = getSignerRegionOverride() == null ? this.clientRegion == null ? (String) bucketRegionCache.get(str) : this.clientRegion : getSignerRegionOverride();
            if (str3 != null) {
                request = new AWSS3V4Signer();
                setAWSS3V4SignerWithServiceNameAndRegion(request, str3);
                return request;
            }
        }
        return signerByURI instanceof S3Signer ? createSigV2Signer(request, str, str2) : signerByURI;
    }

    private void setAWSS3V4SignerWithServiceNameAndRegion(AWSS3V4Signer aWSS3V4Signer, String str) {
        aWSS3V4Signer.setServiceName(getServiceNameIntern());
        aWSS3V4Signer.setRegionName(str);
    }

    private boolean isSignerOverridden() {
        ClientConfiguration clientConfiguration = this.clientConfiguration;
        return (clientConfiguration == null || clientConfiguration.getSignerOverride() == null) ? false : true;
    }

    private boolean noExplicitRegionProvided(Request<?> request) {
        return (isStandardEndpoint(request.getEndpoint()) == null || getSignerRegion() != null) ? null : true;
    }

    private String getSignerRegion() {
        String signerRegionOverride = getSignerRegionOverride();
        return signerRegionOverride == null ? this.clientRegion : signerRegionOverride;
    }

    private boolean isStandardEndpoint(URI uri) {
        return uri.getHost().endsWith(Constants.S3_HOSTNAME);
    }

    @Deprecated
    private S3Signer createSigV2Signer(Request<?> request, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        String str3 = "/";
        stringBuilder.append(str3);
        String str4 = "";
        if (str != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(str3);
            str = stringBuilder2.toString();
        } else {
            str = str4;
        }
        stringBuilder.append(str);
        if (str2 == null) {
            str2 = str4;
        }
        stringBuilder.append(str2);
        return new S3Signer(request.getHttpMethod().toString(), stringBuilder.toString());
    }

    protected <T> void presignRequest(Request<T> request, HttpMethod httpMethod, String str, String str2, Date date, String str3) {
        beforeRequest(request);
        StringBuilder stringBuilder = new StringBuilder();
        String str4 = "/";
        stringBuilder.append(str4);
        String str5 = "";
        if (str != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(str4);
            str = stringBuilder2.toString();
        } else {
            str = str5;
        }
        stringBuilder.append(str);
        if (str2 == null) {
            str2 = str5;
        }
        stringBuilder.append(str2);
        if (str3 != null) {
            str = new StringBuilder();
            str.append("?");
            str.append(str3);
            str5 = str.toString();
        }
        stringBuilder.append(str5);
        str = stringBuilder.toString().replaceAll("(?<=/)/", "%2F");
        str2 = this.awsCredentialsProvider.getCredentials();
        str3 = request.getOriginalRequest();
        if (!(str3 == null || str3.getRequestCredentials() == null)) {
            str2 = str3.getRequestCredentials();
        }
        new S3QueryStringSigner(httpMethod.toString(), str, date).sign(request, str2);
        httpMethod = request.getHeaders();
        str = Headers.SECURITY_TOKEN;
        if (httpMethod.containsKey(str) != null) {
            request.addParameter(str, (String) request.getHeaders().get(str));
            request.getHeaders().remove(str);
        }
    }

    private <T> void beforeRequest(Request<T> request) {
        List<RequestHandler2> list = this.requestHandler2s;
        if (list != null) {
            for (RequestHandler2 beforeRequest : list) {
                beforeRequest.beforeRequest(request);
            }
        }
    }

    private URI convertToVirtualHostEndpoint(URI uri, String str) {
        StringBuilder stringBuilder;
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append(uri.getScheme());
            stringBuilder.append("://");
            stringBuilder.append(str);
            stringBuilder.append(".");
            stringBuilder.append(uri.getAuthority());
            return new URI(stringBuilder.toString());
        } catch (URI uri2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid bucket name: ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString(), uri2);
        }
    }

    protected static void populateRequestMetadata(Request<?> request, ObjectMetadata objectMetadata) {
        Map rawMetadata = objectMetadata.getRawMetadata();
        if (rawMetadata.get(Headers.SERVER_SIDE_ENCRYPTION_KMS_KEY_ID) != null) {
            if (!ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION.equals(rawMetadata.get(Headers.SERVER_SIDE_ENCRYPTION))) {
                throw new IllegalArgumentException("If you specify a KMS key id for server side encryption, you must also set the SSEAlgorithm to ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION");
            }
        }
        if (rawMetadata != null) {
            for (Entry entry : rawMetadata.entrySet()) {
                request.addHeader((String) entry.getKey(), entry.getValue().toString());
            }
        }
        Date httpExpiresDate = objectMetadata.getHttpExpiresDate();
        if (httpExpiresDate != null) {
            request.addHeader("Expires", DateUtils.formatRFC822Date(httpExpiresDate));
        }
        objectMetadata = objectMetadata.getUserMetadata();
        if (objectMetadata != null) {
            for (Entry entry2 : objectMetadata.entrySet()) {
                String str = (String) entry2.getKey();
                String str2 = (String) entry2.getValue();
                if (str != null) {
                    str = str.trim();
                }
                if (str2 != null) {
                    str2 = str2.trim();
                }
                if (!Headers.S3_TAGGING.equals(str)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(Headers.S3_USER_METADATA_PREFIX);
                    stringBuilder.append(str);
                    request.addHeader(stringBuilder.toString(), str2);
                }
            }
        }
    }

    private void populateRequestWithMfaDetails(Request<?> request, MultiFactorAuthentication multiFactorAuthentication) {
        if (multiFactorAuthentication != null) {
            String uri = request.getEndpoint().toString();
            CharSequence charSequence = "http://";
            if (uri.startsWith(charSequence)) {
                request.setEndpoint(URI.create(uri.replace(charSequence, "https://")));
                log.info("Overriding current endpoint to use HTTPS as required by S3 for requests containing an MFA header");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(multiFactorAuthentication.getDeviceSerialNumber());
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(multiFactorAuthentication.getToken());
            request.addHeader(Headers.S3_MFA, stringBuilder.toString());
        }
    }

    private void populateRequestWithCopyObjectParameters(Request<? extends AmazonWebServiceRequest> request, CopyObjectRequest copyObjectRequest) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(copyObjectRequest.getSourceBucketName());
        stringBuilder.append(str);
        stringBuilder.append(copyObjectRequest.getSourceKey());
        String stringBuilder2 = stringBuilder.toString();
        if (copyObjectRequest.getSourceVersionId() != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append("?versionId=");
            stringBuilder3.append(copyObjectRequest.getSourceVersionId());
            stringBuilder2 = stringBuilder3.toString();
        }
        request.addHeader("x-amz-copy-source", stringBuilder2);
        addDateHeader(request, Headers.COPY_SOURCE_IF_MODIFIED_SINCE, copyObjectRequest.getModifiedSinceConstraint());
        addDateHeader(request, Headers.COPY_SOURCE_IF_UNMODIFIED_SINCE, copyObjectRequest.getUnmodifiedSinceConstraint());
        addStringListHeader(request, Headers.COPY_SOURCE_IF_MATCH, copyObjectRequest.getMatchingETagConstraints());
        addStringListHeader(request, Headers.COPY_SOURCE_IF_NO_MATCH, copyObjectRequest.getNonmatchingETagConstraints());
        if (copyObjectRequest.getAccessControlList() != null) {
            addAclHeaders(request, copyObjectRequest.getAccessControlList());
        } else if (copyObjectRequest.getCannedAccessControlList() != null) {
            request.addHeader(Headers.S3_CANNED_ACL, copyObjectRequest.getCannedAccessControlList().toString());
        }
        if (copyObjectRequest.getStorageClass() != null) {
            request.addHeader(Headers.STORAGE_CLASS, copyObjectRequest.getStorageClass());
        }
        if (copyObjectRequest.getRedirectLocation() != null) {
            request.addHeader(Headers.REDIRECT_LOCATION, copyObjectRequest.getRedirectLocation());
        }
        populateRequesterPaysHeader(request, copyObjectRequest.isRequesterPays());
        ObjectMetadata newObjectMetadata = copyObjectRequest.getNewObjectMetadata();
        if (newObjectMetadata != null) {
            request.addHeader(Headers.METADATA_DIRECTIVE, "REPLACE");
            populateRequestMetadata(request, newObjectMetadata);
        }
        populateSourceSSE_C(request, copyObjectRequest.getSourceSSECustomerKey());
        populateSSE_C(request, copyObjectRequest.getDestinationSSECustomerKey());
    }

    private void populateRequestWithCopyPartParameters(Request<?> request, CopyPartRequest copyPartRequest) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(copyPartRequest.getSourceBucketName());
        stringBuilder.append(str);
        stringBuilder.append(copyPartRequest.getSourceKey());
        String stringBuilder2 = stringBuilder.toString();
        if (copyPartRequest.getSourceVersionId() != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append("?versionId=");
            stringBuilder3.append(copyPartRequest.getSourceVersionId());
            stringBuilder2 = stringBuilder3.toString();
        }
        request.addHeader("x-amz-copy-source", stringBuilder2);
        addDateHeader(request, Headers.COPY_SOURCE_IF_MODIFIED_SINCE, copyPartRequest.getModifiedSinceConstraint());
        addDateHeader(request, Headers.COPY_SOURCE_IF_UNMODIFIED_SINCE, copyPartRequest.getUnmodifiedSinceConstraint());
        addStringListHeader(request, Headers.COPY_SOURCE_IF_MATCH, copyPartRequest.getMatchingETagConstraints());
        addStringListHeader(request, Headers.COPY_SOURCE_IF_NO_MATCH, copyPartRequest.getNonmatchingETagConstraints());
        if (!(copyPartRequest.getFirstByte() == null || copyPartRequest.getLastByte() == null)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(BytesRange.PREFIX);
            stringBuilder.append(copyPartRequest.getFirstByte());
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            stringBuilder.append(copyPartRequest.getLastByte());
            request.addHeader(Headers.COPY_PART_RANGE, stringBuilder.toString());
        }
        populateSourceSSE_C(request, copyPartRequest.getSourceSSECustomerKey());
        populateSSE_C(request, copyPartRequest.getDestinationSSECustomerKey());
    }

    private static void populateSSE_C(Request<?> request, SSECustomerKey sSECustomerKey) {
        if (sSECustomerKey != null) {
            addHeaderIfNotNull(request, Headers.SERVER_SIDE_ENCRYPTION_CUSTOMER_ALGORITHM, sSECustomerKey.getAlgorithm());
            addHeaderIfNotNull(request, Headers.SERVER_SIDE_ENCRYPTION_CUSTOMER_KEY, sSECustomerKey.getKey());
            String md5 = sSECustomerKey.getMd5();
            String str = Headers.SERVER_SIDE_ENCRYPTION_CUSTOMER_KEY_MD5;
            addHeaderIfNotNull(request, str, md5);
            if (sSECustomerKey.getKey() != null && sSECustomerKey.getMd5() == null) {
                request.addHeader(str, Md5Utils.md5AsBase64(Base64.decode(sSECustomerKey.getKey())));
            }
        }
    }

    private static void populateSourceSSE_C(Request<?> request, SSECustomerKey sSECustomerKey) {
        if (sSECustomerKey != null) {
            addHeaderIfNotNull(request, Headers.COPY_SOURCE_SERVER_SIDE_ENCRYPTION_CUSTOMER_ALGORITHM, sSECustomerKey.getAlgorithm());
            addHeaderIfNotNull(request, Headers.COPY_SOURCE_SERVER_SIDE_ENCRYPTION_CUSTOMER_KEY, sSECustomerKey.getKey());
            String md5 = sSECustomerKey.getMd5();
            String str = Headers.COPY_SOURCE_SERVER_SIDE_ENCRYPTION_CUSTOMER_KEY_MD5;
            addHeaderIfNotNull(request, str, md5);
            if (sSECustomerKey.getKey() != null && sSECustomerKey.getMd5() == null) {
                request.addHeader(str, Md5Utils.md5AsBase64(Base64.decode(sSECustomerKey.getKey())));
            }
        }
    }

    private static void populateSSE_KMS(Request<?> request, SSEAwsKeyManagementParams sSEAwsKeyManagementParams) {
        if (sSEAwsKeyManagementParams != null) {
            addHeaderIfNotNull(request, Headers.SERVER_SIDE_ENCRYPTION, sSEAwsKeyManagementParams.getEncryption());
            addHeaderIfNotNull(request, Headers.SERVER_SIDE_ENCRYPTION_KMS_KEY_ID, sSEAwsKeyManagementParams.getAwsKmsKeyId());
        }
    }

    private void addPartNumberIfNotNull(Request<?> request, Integer num) {
        if (num != null) {
            request.addParameter("partNumber", num.toString());
        }
    }

    private static void addHeaderIfNotNull(Request<?> request, String str, String str2) {
        if (str2 != null) {
            request.addHeader(str, str2);
        }
    }

    private static void addParameterIfNotNull(Request<?> request, String str, Integer num) {
        if (num != null) {
            addParameterIfNotNull((Request) request, str, num.toString());
        }
    }

    private static void addParameterIfNotNull(Request<?> request, String str, String str2) {
        if (str2 != null) {
            request.addParameter(str, str2);
        }
    }

    private static void addDateHeader(Request<?> request, String str, Date date) {
        if (date != null) {
            request.addHeader(str, ServiceUtils.formatRfc822Date(date));
        }
    }

    private static void addStringListHeader(Request<?> request, String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            request.addHeader(str, ServiceUtils.join(list));
        }
    }

    private static void addResponseHeaderParameters(Request<?> request, ResponseHeaderOverrides responseHeaderOverrides) {
        if (responseHeaderOverrides != null) {
            if (responseHeaderOverrides.getCacheControl() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_CACHE_CONTROL, responseHeaderOverrides.getCacheControl());
            }
            if (responseHeaderOverrides.getContentDisposition() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_CONTENT_DISPOSITION, responseHeaderOverrides.getContentDisposition());
            }
            if (responseHeaderOverrides.getContentEncoding() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_CONTENT_ENCODING, responseHeaderOverrides.getContentEncoding());
            }
            if (responseHeaderOverrides.getContentLanguage() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_CONTENT_LANGUAGE, responseHeaderOverrides.getContentLanguage());
            }
            if (responseHeaderOverrides.getContentType() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_CONTENT_TYPE, responseHeaderOverrides.getContentType());
            }
            if (responseHeaderOverrides.getExpires() != null) {
                request.addParameter(ResponseHeaderOverrides.RESPONSE_HEADER_EXPIRES, responseHeaderOverrides.getExpires());
            }
        }
    }

    public java.lang.String getResourceUrl(java.lang.String r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r0.getUrl(r1, r2);	 Catch:{ Exception -> 0x0009 }
        r1 = r1.toString();	 Catch:{ Exception -> 0x0009 }
        return r1;
    L_0x0009:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.getResourceUrl(java.lang.String, java.lang.String):java.lang.String");
    }

    public URL getUrl(String str, String str2) {
        Request defaultRequest = new DefaultRequest(Constants.S3_SERVICE_DISPLAY_NAME);
        resolveRequestEndpoint(defaultRequest, str, str2);
        return ServiceUtils.convertRequestToUrl(defaultRequest);
    }

    public com.amazonaws.services.s3.model.Region getRegion() {
        CharSequence authority = this.endpoint.getAuthority();
        if (Constants.S3_HOSTNAME.equals(authority)) {
            return com.amazonaws.services.s3.model.Region.US_Standard;
        }
        Matcher matcher = com.amazonaws.services.s3.model.Region.S3_REGIONAL_ENDPOINT_PATTERN.matcher(authority);
        if (matcher.matches()) {
            return com.amazonaws.services.s3.model.Region.fromValue(matcher.group(1));
        }
        throw new IllegalStateException("S3 client with invalid S3 endpoint configured");
    }

    protected <X extends AmazonWebServiceRequest> Request<X> createRequest(String str, String str2, X x, HttpMethodName httpMethodName) {
        return createRequest(str, str2, x, httpMethodName, null);
    }

    protected <X extends AmazonWebServiceRequest> Request<X> createRequest(String str, String str2, X x, HttpMethodName httpMethodName, URI uri) {
        Request<X> defaultRequest = new DefaultRequest(x, Constants.S3_SERVICE_DISPLAY_NAME);
        if (this.clientOptions.isAccelerateModeEnabled() != null && (defaultRequest.getOriginalRequest() instanceof S3AccelerateUnsupported) == null) {
            if (this.clientOptions.isDualstackEnabled() != null) {
                uri = RuntimeHttpUtils.toUri(Constants.S3_ACCELERATE_DUALSTACK_HOSTNAME, this.clientConfiguration);
            } else {
                uri = RuntimeHttpUtils.toUri(Constants.S3_ACCELERATE_HOSTNAME, this.clientConfiguration);
            }
        }
        defaultRequest.setHttpMethod(httpMethodName);
        resolveRequestEndpoint(defaultRequest, str, str2, uri);
        return defaultRequest;
    }

    private <X, Y extends AmazonWebServiceRequest> X invoke(Request<Y> request, Unmarshaller<X, InputStream> unmarshaller, String str, String str2) {
        return invoke((Request) request, new S3XmlResponseHandler(unmarshaller), str, str2);
    }

    protected final ExecutionContext createExecutionContext(AmazonWebServiceRequest amazonWebServiceRequest) {
        if (isRequestMetricsEnabled(amazonWebServiceRequest) == null) {
            if (AmazonWebServiceClient.isProfilingEnabled() == null) {
                amazonWebServiceRequest = null;
                return new S3ExecutionContext(this.requestHandler2s, amazonWebServiceRequest, this);
            }
        }
        amazonWebServiceRequest = true;
        return new S3ExecutionContext(this.requestHandler2s, amazonWebServiceRequest, this);
    }

    private <X, Y extends AmazonWebServiceRequest> X invoke(Request<Y> request, HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler, String str, String str2) {
        String str3 = "Content-Type";
        AmazonWebServiceRequest originalRequest = request.getOriginalRequest();
        ExecutionContext createExecutionContext = createExecutionContext(originalRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        request.setAWSRequestMetrics(awsRequestMetrics);
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            request.setTimeOffset(this.timeOffset);
            if (!request.getHeaders().containsKey(str3)) {
                request.addHeader(str3, Mimetypes.MIMETYPE_OCTET_STREAM);
            }
            if (!(str == null || (request.getOriginalRequest() instanceof CreateBucketRequest) || !noExplicitRegionProvided(request))) {
                fetchRegionFromCache(str);
            }
            AWSCredentials credentials = this.awsCredentialsProvider.getCredentials();
            if (originalRequest.getRequestCredentials() != null) {
                credentials = originalRequest.getRequestCredentials();
            }
            createExecutionContext.setSigner(createSigner(request, str, str2));
            createExecutionContext.setCredentials(credentials);
            Response execute = this.client.execute(request, httpResponseHandler, this.errorResponseHandler, createExecutionContext);
            httpResponseHandler = execute.getAwsResponse();
            endClientExecution(awsRequestMetrics, request, execute);
            return httpResponseHandler;
        } catch (HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler2) {
            if (httpResponseHandler2.getStatusCode() == 301 && httpResponseHandler2.getAdditionalDetails() != null) {
                str2 = (String) httpResponseHandler2.getAdditionalDetails().get(Headers.S3_BUCKET_REGION);
                bucketRegionCache.put(str, str2);
                str = new StringBuilder();
                str.append("The bucket is in this region: ");
                str.append(str2);
                str.append(". Please use this region to retry the request");
                httpResponseHandler2.setErrorMessage(str.toString());
            }
            throw httpResponseHandler2;
        } catch (Throwable th) {
            endClientExecution(awsRequestMetrics, request, null);
        }
    }

    public void enableRequesterPays(String str) {
        setBucketRequestPayment(new SetRequestPaymentConfigurationRequest(str, new RequestPaymentConfiguration(Payer.Requester)));
    }

    public void disableRequesterPays(String str) {
        setBucketRequestPayment(new SetRequestPaymentConfigurationRequest(str, new RequestPaymentConfiguration(Payer.BucketOwner)));
    }

    public boolean isRequesterPaysEnabled(String str) {
        return getBucketRequestPayment(new GetRequestPaymentConfigurationRequest(str)).getPayer() == Payer.Requester ? true : null;
    }

    private void setBucketRequestPayment(SetRequestPaymentConfigurationRequest setRequestPaymentConfigurationRequest) {
        String bucketName = setRequestPaymentConfigurationRequest.getBucketName();
        RequestPaymentConfiguration configuration = setRequestPaymentConfigurationRequest.getConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified while setting the Requester Pays.");
        ValidationUtils.assertParameterNotNull(configuration, "The request payment configuration parameter must be specified when setting the Requester Pays.");
        Request createRequest = createRequest(bucketName, null, setRequestPaymentConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("requestPayment", null);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        byte[] convertToXmlByteArray = requestPaymentConfigurationXmlFactory.convertToXmlByteArray(configuration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    private RequestPaymentConfiguration getBucketRequestPayment(GetRequestPaymentConfigurationRequest getRequestPaymentConfigurationRequest) {
        String bucketName = getRequestPaymentConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified while getting the Request Payment Configuration.");
        Request createRequest = createRequest(bucketName, null, getRequestPaymentConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("requestPayment", null);
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        return (RequestPaymentConfiguration) invoke(createRequest, new RequestPaymentConfigurationUnmarshaller(), bucketName, null);
    }

    private void setZeroContentLength(Request<?> request) {
        request.addHeader("Content-Length", String.valueOf(0));
    }

    private ByteArrayInputStream toByteArray(InputStream inputStream) {
        int i = 262144;
        byte[] bArr = new byte[262144];
        int i2 = 0;
        while (i > 0) {
            try {
                int read = inputStream.read(bArr, i2, i);
                if (read == -1) {
                    break;
                }
                i2 += read;
                i -= read;
            } catch (InputStream inputStream2) {
                throw new AmazonClientException("Failed to read from inputstream", inputStream2);
            }
        }
        if (inputStream2.read() == -1) {
            inputStream2.close();
            return new ByteArrayInputStream(bArr, 0, i2);
        }
        throw new AmazonClientException("Input stream exceeds 256k buffer.");
    }

    public void setBucketReplicationConfiguration(String str, BucketReplicationConfiguration bucketReplicationConfiguration) throws AmazonServiceException, AmazonClientException {
        setBucketReplicationConfiguration(new SetBucketReplicationConfigurationRequest(str, bucketReplicationConfiguration));
    }

    public void setBucketReplicationConfiguration(SetBucketReplicationConfigurationRequest setBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(setBucketReplicationConfigurationRequest, "The set bucket replication configuration request object must be specified.");
        String bucketName = setBucketReplicationConfigurationRequest.getBucketName();
        BucketReplicationConfiguration replicationConfiguration = setBucketReplicationConfigurationRequest.getReplicationConfiguration();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when setting replication configuration.");
        ValidationUtils.assertParameterNotNull(replicationConfiguration, "The replication configuration parameter must be specified when setting replication configuration.");
        Request createRequest = createRequest(bucketName, null, setBucketReplicationConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("replication", null);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(replicationConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        try {
            createRequest.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(convertToXmlByteArray)));
            invoke(createRequest, this.voidResponseHandler, bucketName, null);
        } catch (SetBucketReplicationConfigurationRequest setBucketReplicationConfigurationRequest2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not able to compute MD5 of the replication rule configuration. Exception Message : ");
            stringBuilder.append(setBucketReplicationConfigurationRequest2.getMessage());
            throw new AmazonClientException(stringBuilder.toString(), setBucketReplicationConfigurationRequest2);
        }
    }

    public BucketReplicationConfiguration getBucketReplicationConfiguration(String str) throws AmazonServiceException, AmazonClientException {
        return getBucketReplicationConfiguration(new GetBucketReplicationConfigurationRequest(str));
    }

    public BucketReplicationConfiguration getBucketReplicationConfiguration(GetBucketReplicationConfigurationRequest getBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketReplicationConfigurationRequest, "The bucket request parameter must be specified when retrieving replication configuration");
        String bucketName = getBucketReplicationConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket request must specify a bucket name when retrieving replication configuration");
        Request createRequest = createRequest(bucketName, null, getBucketReplicationConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("replication", null);
        return (BucketReplicationConfiguration) invoke(createRequest, new BucketReplicationConfigurationUnmarshaller(), bucketName, null);
    }

    public void deleteBucketReplicationConfiguration(String str) throws AmazonServiceException, AmazonClientException {
        deleteBucketReplicationConfiguration(new DeleteBucketReplicationConfigurationRequest(str));
    }

    public void deleteBucketReplicationConfiguration(DeleteBucketReplicationConfigurationRequest deleteBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        String bucketName = deleteBucketReplicationConfigurationRequest.getBucketName();
        ValidationUtils.assertParameterNotNull(bucketName, "The bucket name parameter must be specified when deleting replication configuration");
        Request createRequest = createRequest(bucketName, null, deleteBucketReplicationConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("replication", null);
        invoke(createRequest, this.voidResponseHandler, bucketName, null);
    }

    public DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return deleteBucketMetricsConfiguration(new DeleteBucketMetricsConfigurationRequest(str, str2));
    }

    public DeleteBucketMetricsConfigurationResult deleteBucketMetricsConfiguration(DeleteBucketMetricsConfigurationRequest deleteBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(deleteBucketMetricsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(deleteBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(deleteBucketMetricsConfigurationRequest.getId(), "Metrics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, deleteBucketMetricsConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("metrics", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (DeleteBucketMetricsConfigurationResult) invoke(createRequest, new DeleteBucketMetricsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return getBucketMetricsConfiguration(new GetBucketMetricsConfigurationRequest(str, str2));
    }

    public GetBucketMetricsConfigurationResult getBucketMetricsConfiguration(GetBucketMetricsConfigurationRequest getBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketMetricsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(getBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(getBucketMetricsConfigurationRequest.getId(), "Metrics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, getBucketMetricsConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("metrics", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (GetBucketMetricsConfigurationResult) invoke(createRequest, new GetBucketMetricsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(String str, MetricsConfiguration metricsConfiguration) throws AmazonServiceException, AmazonClientException {
        return setBucketMetricsConfiguration(new SetBucketMetricsConfigurationRequest(str, metricsConfiguration));
    }

    public SetBucketMetricsConfigurationResult setBucketMetricsConfiguration(SetBucketMetricsConfigurationRequest setBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        SetBucketMetricsConfigurationRequest setBucketMetricsConfigurationRequest2 = new SetBucketMetricsConfigurationRequest();
        ValidationUtils.assertParameterNotNull(setBucketMetricsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(setBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        MetricsConfiguration metricsConfiguration = (MetricsConfiguration) ValidationUtils.assertNotNull(setBucketMetricsConfigurationRequest.getMetricsConfiguration(), "Metrics Configuration");
        String str = (String) ValidationUtils.assertNotNull(metricsConfiguration.getId(), "Metrics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, setBucketMetricsConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("metrics", null);
        createRequest.addParameter("id", str);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(metricsConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        return (SetBucketMetricsConfigurationResult) invoke(createRequest, new SetBucketMetricsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public ListBucketMetricsConfigurationsResult listBucketMetricsConfigurations(ListBucketMetricsConfigurationsRequest listBucketMetricsConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(listBucketMetricsConfigurationsRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(listBucketMetricsConfigurationsRequest.getBucketName(), "BucketName");
        Request createRequest = createRequest(assertStringNotEmpty, null, listBucketMetricsConfigurationsRequest, HttpMethodName.GET);
        createRequest.addParameter("metrics", null);
        addParameterIfNotNull(createRequest, "continuation-token", listBucketMetricsConfigurationsRequest.getContinuationToken());
        return (ListBucketMetricsConfigurationsResult) invoke(createRequest, new ListBucketMetricsConfigurationsUnmarshaller(), assertStringNotEmpty, null);
    }

    public DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return deleteBucketAnalyticsConfiguration(new DeleteBucketAnalyticsConfigurationRequest(str, str2));
    }

    public DeleteBucketAnalyticsConfigurationResult deleteBucketAnalyticsConfiguration(DeleteBucketAnalyticsConfigurationRequest deleteBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(deleteBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(deleteBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(deleteBucketAnalyticsConfigurationRequest.getId(), "Analytics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, deleteBucketAnalyticsConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("analytics", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (DeleteBucketAnalyticsConfigurationResult) invoke(createRequest, new DeleteBucketAnalyticsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return getBucketAnalyticsConfiguration(new GetBucketAnalyticsConfigurationRequest(str, str2));
    }

    public GetBucketAnalyticsConfigurationResult getBucketAnalyticsConfiguration(GetBucketAnalyticsConfigurationRequest getBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(getBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(getBucketAnalyticsConfigurationRequest.getId(), "Analytics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, getBucketAnalyticsConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("analytics", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (GetBucketAnalyticsConfigurationResult) invoke(createRequest, new GetBucketAnalyticsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(String str, AnalyticsConfiguration analyticsConfiguration) throws AmazonServiceException, AmazonClientException {
        return setBucketAnalyticsConfiguration(new SetBucketAnalyticsConfigurationRequest(str, analyticsConfiguration));
    }

    public SetBucketAnalyticsConfigurationResult setBucketAnalyticsConfiguration(SetBucketAnalyticsConfigurationRequest setBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(setBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(setBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) ValidationUtils.assertNotNull(setBucketAnalyticsConfigurationRequest.getAnalyticsConfiguration(), "Analytics Configuration");
        String str = (String) ValidationUtils.assertNotNull(analyticsConfiguration.getId(), "Analytics Id");
        Request createRequest = createRequest(assertStringNotEmpty, null, setBucketAnalyticsConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("analytics", null);
        createRequest.addParameter("id", str);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(analyticsConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        return (SetBucketAnalyticsConfigurationResult) invoke(createRequest, new SetBucketAnalyticsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public ListBucketAnalyticsConfigurationsResult listBucketAnalyticsConfigurations(ListBucketAnalyticsConfigurationsRequest listBucketAnalyticsConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(listBucketAnalyticsConfigurationsRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(listBucketAnalyticsConfigurationsRequest.getBucketName(), "BucketName");
        Request createRequest = createRequest(assertStringNotEmpty, null, listBucketAnalyticsConfigurationsRequest, HttpMethodName.GET);
        createRequest.addParameter("analytics", null);
        addParameterIfNotNull(createRequest, "continuation-token", listBucketAnalyticsConfigurationsRequest.getContinuationToken());
        return (ListBucketAnalyticsConfigurationsResult) invoke(createRequest, new ListBucketAnalyticsConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return deleteBucketInventoryConfiguration(new DeleteBucketInventoryConfigurationRequest(str, str2));
    }

    public DeleteBucketInventoryConfigurationResult deleteBucketInventoryConfiguration(DeleteBucketInventoryConfigurationRequest deleteBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(deleteBucketInventoryConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(deleteBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(deleteBucketInventoryConfigurationRequest.getId(), "Inventory id");
        Request createRequest = createRequest(assertStringNotEmpty, null, deleteBucketInventoryConfigurationRequest, HttpMethodName.DELETE);
        createRequest.addParameter("inventory", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (DeleteBucketInventoryConfigurationResult) invoke(createRequest, new DeleteBucketInventoryConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return getBucketInventoryConfiguration(new GetBucketInventoryConfigurationRequest(str, str2));
    }

    public GetBucketInventoryConfigurationResult getBucketInventoryConfiguration(GetBucketInventoryConfigurationRequest getBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(getBucketInventoryConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(getBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(getBucketInventoryConfigurationRequest.getId(), "Inventory id");
        Request createRequest = createRequest(assertStringNotEmpty, null, getBucketInventoryConfigurationRequest, HttpMethodName.GET);
        createRequest.addParameter("inventory", null);
        createRequest.addParameter("id", assertStringNotEmpty2);
        return (GetBucketInventoryConfigurationResult) invoke(createRequest, new GetBucketInventoryConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(String str, InventoryConfiguration inventoryConfiguration) throws AmazonServiceException, AmazonClientException {
        return setBucketInventoryConfiguration(new SetBucketInventoryConfigurationRequest(str, inventoryConfiguration));
    }

    public SetBucketInventoryConfigurationResult setBucketInventoryConfiguration(SetBucketInventoryConfigurationRequest setBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(setBucketInventoryConfigurationRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(setBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        InventoryConfiguration inventoryConfiguration = (InventoryConfiguration) ValidationUtils.assertNotNull(setBucketInventoryConfigurationRequest.getInventoryConfiguration(), "InventoryConfiguration");
        String str = (String) ValidationUtils.assertNotNull(inventoryConfiguration.getId(), "Inventory id");
        Request createRequest = createRequest(assertStringNotEmpty, null, setBucketInventoryConfigurationRequest, HttpMethodName.PUT);
        createRequest.addParameter("inventory", null);
        createRequest.addParameter("id", str);
        byte[] convertToXmlByteArray = bucketConfigurationXmlFactory.convertToXmlByteArray(inventoryConfiguration);
        createRequest.addHeader("Content-Length", String.valueOf(convertToXmlByteArray.length));
        createRequest.addHeader("Content-Type", Mimetypes.MIMETYPE_XML);
        createRequest.setContent(new ByteArrayInputStream(convertToXmlByteArray));
        return (SetBucketInventoryConfigurationResult) invoke(createRequest, new SetBucketInventoryConfigurationUnmarshaller(), assertStringNotEmpty, null);
    }

    public ListBucketInventoryConfigurationsResult listBucketInventoryConfigurations(ListBucketInventoryConfigurationsRequest listBucketInventoryConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(listBucketInventoryConfigurationsRequest, "The request cannot be null");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(listBucketInventoryConfigurationsRequest.getBucketName(), "BucketName");
        Request createRequest = createRequest(assertStringNotEmpty, null, listBucketInventoryConfigurationsRequest, HttpMethodName.GET);
        createRequest.addParameter("inventory", null);
        addParameterIfNotNull(createRequest, "continuation-token", listBucketInventoryConfigurationsRequest.getContinuationToken());
        return (ListBucketInventoryConfigurationsResult) invoke(createRequest, new ListBucketInventoryConfigurationsUnmarshaller(), assertStringNotEmpty, null);
    }

    private String urlEncodeTags(ObjectTagging objectTagging) {
        if (objectTagging != null) {
            if (objectTagging.getTagSet() != null) {
                StringBuilder stringBuilder = new StringBuilder();
                objectTagging = objectTagging.getTagSet().iterator();
                while (objectTagging.hasNext()) {
                    Tag tag = (Tag) objectTagging.next();
                    stringBuilder.append(S3HttpUtils.urlEncode(tag.getKey(), false));
                    stringBuilder.append('=');
                    stringBuilder.append(S3HttpUtils.urlEncode(tag.getValue(), false));
                    if (objectTagging.hasNext()) {
                        stringBuilder.append(a.b);
                    }
                }
                return stringBuilder.toString();
            }
        }
        return null;
    }

    private void setContent(Request<?> request, byte[] bArr, String str, boolean z) {
        request.setContent(new ByteArrayInputStream(bArr));
        request.addHeader("Content-Length", Integer.toString(bArr.length));
        request.addHeader("Content-Type", str);
        if (z) {
            try {
                request.addHeader("Content-MD5", BinaryUtils.toBase64(Md5Utils.computeMD5Hash(bArr)));
            } catch (Request<?> request2) {
                throw new AmazonClientException("Couldn't compute md5 sum", request2);
            }
        }
    }

    protected static void populateRequesterPaysHeader(Request<?> request, boolean z) {
        if (z) {
            request.addHeader(Headers.REQUESTER_PAYS_HEADER, Constants.REQUESTER_PAYS);
        }
    }

    public java.lang.String getObjectAsString(java.lang.String r2, java.lang.String r3) throws com.amazonaws.AmazonServiceException, com.amazonaws.AmazonClientException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = "Bucket name must be provided";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r2, r0);
        r0 = "Object key must be provided";
        com.amazonaws.util.ValidationUtils.assertParameterNotNull(r3, r0);
        r2 = r1.getObject(r2, r3);
        r2 = r2.getObjectContent();	 Catch:{ IOException -> 0x0017 }
        r2 = com.amazonaws.util.IOUtils.toString(r2);	 Catch:{ IOException -> 0x0017 }
        return r2;
    L_0x0017:
        r2 = new com.amazonaws.AmazonClientException;
        r3 = "Error streaming content from S3 during download";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.getObjectAsString(java.lang.String, java.lang.String):java.lang.String");
    }

    public GetObjectTaggingResult getObjectTagging(GetObjectTaggingRequest getObjectTaggingRequest) {
        ValidationUtils.assertParameterNotNull(getObjectTaggingRequest, "The request parameter must be specified when getting the object tags");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(getObjectTaggingRequest.getBucketName(), "BucketName");
        String str = (String) ValidationUtils.assertNotNull(getObjectTaggingRequest.getKey(), "Key");
        Request createRequest = createRequest(assertStringNotEmpty, str, getObjectTaggingRequest, HttpMethodName.GET);
        createRequest.addParameter("tagging", null);
        addParameterIfNotNull(createRequest, "versionId", getObjectTaggingRequest.getVersionId());
        return (GetObjectTaggingResult) invoke(createRequest, new ResponseHeaderHandlerChain(new GetObjectTaggingResponseUnmarshaller(), new GetObjectTaggingResponseHeaderHandler()), assertStringNotEmpty, str);
    }

    public SetObjectTaggingResult setObjectTagging(SetObjectTaggingRequest setObjectTaggingRequest) {
        ValidationUtils.assertParameterNotNull(setObjectTaggingRequest, "The request parameter must be specified setting the object tags");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(setObjectTaggingRequest.getBucketName(), "BucketName");
        String str = (String) ValidationUtils.assertNotNull(setObjectTaggingRequest.getKey(), "Key");
        ObjectTagging objectTagging = (ObjectTagging) ValidationUtils.assertNotNull(setObjectTaggingRequest.getTagging(), "ObjectTagging");
        Request createRequest = createRequest(assertStringNotEmpty, str, setObjectTaggingRequest, HttpMethodName.PUT);
        createRequest.addParameter("tagging", null);
        addParameterIfNotNull(createRequest, "versionId", setObjectTaggingRequest.getVersionId());
        setContent(createRequest, new ObjectTaggingXmlFactory().convertToXmlByteArray(objectTagging), Mimetypes.MIMETYPE_XML, true);
        return (SetObjectTaggingResult) invoke(createRequest, new ResponseHeaderHandlerChain(new SetObjectTaggingResponseUnmarshaller(), new SetObjectTaggingResponseHeaderHandler()), assertStringNotEmpty, str);
    }

    public DeleteObjectTaggingResult deleteObjectTagging(DeleteObjectTaggingRequest deleteObjectTaggingRequest) {
        ValidationUtils.assertParameterNotNull(deleteObjectTaggingRequest, "The request parameter must be specified when delete the object tags");
        String assertStringNotEmpty = ValidationUtils.assertStringNotEmpty(deleteObjectTaggingRequest.getBucketName(), "BucketName");
        String assertStringNotEmpty2 = ValidationUtils.assertStringNotEmpty(deleteObjectTaggingRequest.getKey(), "Key");
        Request createRequest = createRequest(assertStringNotEmpty, assertStringNotEmpty2, deleteObjectTaggingRequest, HttpMethodName.DELETE);
        createRequest.addParameter("tagging", null);
        addParameterIfNotNull(createRequest, "versionId", deleteObjectTaggingRequest.getVersionId());
        return (DeleteObjectTaggingResult) invoke(createRequest, new ResponseHeaderHandlerChain(new DeleteObjectTaggingResponseUnmarshaller(), new DeleteObjectTaggingHeaderHandler()), assertStringNotEmpty, assertStringNotEmpty2);
    }

    public PutObjectResult putObject(String str, String str2, String str3) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.assertParameterNotNull(str, "Bucket name must be provided");
        ValidationUtils.assertParameterNotNull(str2, "Object key must be provided");
        ValidationUtils.assertParameterNotNull(str3, "String content must be provided");
        str3 = str3.getBytes(StringUtils.UTF8);
        InputStream byteArrayInputStream = new ByteArrayInputStream(str3);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType("text/plain");
        objectMetadata.setContentLength((long) str3.length);
        return putObject(new PutObjectRequest(str, str2, byteArrayInputStream, objectMetadata));
    }

    public String getRegionName() {
        CharSequence authority = this.endpoint.getAuthority();
        if (Constants.S3_HOSTNAME.equals(authority)) {
            return "us-east-1";
        }
        Matcher matcher = com.amazonaws.services.s3.model.Region.S3_REGIONAL_ENDPOINT_PATTERN.matcher(authority);
        try {
            matcher.matches();
            return RegionUtils.getRegion(matcher.group(1)).getName();
        } catch (Throwable e) {
            throw new IllegalStateException("No valid region has been specified. Unable to return region name", e);
        }
    }

    private String fetchRegionFromCache(String str) {
        String str2 = (String) bucketRegionCache.get(str);
        if (str2 == null) {
            if (log.isDebugEnabled()) {
                Log log = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bucket region cache doesn't have an entry for ");
                stringBuilder.append(str);
                stringBuilder.append(". Trying to get bucket region from Amazon S3.");
                log.debug(stringBuilder.toString());
            }
            str2 = getBucketRegionViaHeadRequest(str);
            if (str2 != null) {
                bucketRegionCache.put(str, str2);
            }
        }
        if (log.isDebugEnabled()) {
            Log log2 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Region for ");
            stringBuilder2.append(str);
            stringBuilder2.append(" is ");
            stringBuilder2.append(str2);
            log2.debug(stringBuilder2.toString());
        }
        return str2;
    }

    private java.lang.String getBucketRegionViaHeadRequest(java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r2 = 0;
        r6 = 0;
        r3 = new com.amazonaws.services.s3.model.HeadBucketRequest;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r3.<init>(r8);	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r4 = com.amazonaws.http.HttpMethodName.HEAD;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r5 = new java.net.URI;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r0 = "https://s3-us-west-1.amazonaws.com";	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r5.<init>(r0);	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r0 = r7;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r1 = r8;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r0 = r0.createRequest(r1, r2, r3, r4, r5);	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r1 = new com.amazonaws.services.s3.model.transform.HeadBucketResultHandler;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r1.<init>();	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r0 = r7.invoke(r0, r1, r8, r6);	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r0 = (com.amazonaws.services.s3.model.HeadBucketResult) r0;	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        r6 = r0.getBucketRegion();	 Catch:{ AmazonS3Exception -> 0x002e, URISyntaxException -> 0x0026 }
        goto L_0x0043;
    L_0x0026:
        r0 = log;
        r1 = "Error while creating URI";
        r0.warn(r1);
        goto L_0x0043;
    L_0x002e:
        r0 = move-exception;
        r1 = r0.getAdditionalDetails();
        if (r1 == 0) goto L_0x0043;
    L_0x0035:
        r0 = r0.getAdditionalDetails();
        r1 = "x-amz-bucket-region";
        r0 = r0.get(r1);
        r6 = r0;
        r6 = (java.lang.String) r6;
    L_0x0043:
        if (r6 != 0) goto L_0x0068;
    L_0x0045:
        r0 = log;
        r0 = r0.isDebugEnabled();
        if (r0 == 0) goto L_0x0068;
    L_0x004d:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Not able to derive region of the ";
        r1.append(r2);
        r1.append(r8);
        r8 = " from the HEAD Bucket requests.";
        r1.append(r8);
        r8 = r1.toString();
        r0.debug(r8);
    L_0x0068:
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.getBucketRegionViaHeadRequest(java.lang.String):java.lang.String");
    }

    public void resolveRequestEndpoint(Request<?> request, String str, String str2) {
        resolveRequestEndpoint(request, str, str2, null);
    }

    public void resolveRequestEndpoint(Request<?> request, String str, String str2, URI uri) {
        if (uri == null) {
            uri = this.endpoint;
        }
        Log log;
        StringBuilder stringBuilder;
        if (shouldUseVirtualAddressing(uri, str)) {
            log = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Using virtual style addressing. Endpoint = ");
            stringBuilder.append(uri);
            log.debug(stringBuilder.toString());
            request.setEndpoint(convertToVirtualHostEndpoint(uri, str));
            request.setResourcePath(getHostStyleResourcePath(str2));
        } else {
            log = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Using path style addressing. Endpoint = ");
            stringBuilder.append(uri);
            log.debug(stringBuilder.toString());
            request.setEndpoint(uri);
            if (str != null) {
                request.setResourcePath(getPathStyleResourcePath(str, str2));
            }
        }
        str = log;
        uri = new StringBuilder();
        uri.append("Key: ");
        uri.append(str2);
        uri.append("; Request: ");
        uri.append(request);
        str.debug(uri.toString());
    }

    private boolean shouldUseVirtualAddressing(URI uri, String str) {
        return (this.clientOptions.isPathStyleAccess() || BucketNameUtils.isDNSBucketName(str) == null || isValidIpV4Address(uri.getHost()) != null) ? null : true;
    }

    private String getHostStyleResourcePath(String str) {
        if (str == null) {
            return str;
        }
        String str2 = "/";
        if (!str.startsWith(str2)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private String getPathStyleResourcePath(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("/");
        if (str2 == null) {
            str2 = "";
        }
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    static boolean isValidIpV4Address(java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = "\\.";
        r5 = r5.split(r1);
        r1 = r5.length;
        r2 = 4;
        if (r1 == r2) goto L_0x000f;
    L_0x000e:
        return r0;
    L_0x000f:
        r1 = r5.length;
        r2 = 0;
    L_0x0011:
        if (r2 >= r1) goto L_0x0024;
    L_0x0013:
        r3 = r5[r2];
        r3 = java.lang.Integer.parseInt(r3);	 Catch:{ NumberFormatException -> 0x0023 }
        if (r3 < 0) goto L_0x0023;
    L_0x001b:
        r4 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r3 <= r4) goto L_0x0020;
    L_0x001f:
        goto L_0x0023;
    L_0x0020:
        r2 = r2 + 1;
        goto L_0x0011;
    L_0x0023:
        return r0;
    L_0x0024:
        r5 = 1;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.services.s3.AmazonS3Client.isValidIpV4Address(java.lang.String):boolean");
    }
}
