package com.amazonaws.services.p092s3;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.AbortedException;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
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
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.RegionUtils;
import com.amazonaws.retry.PredefinedRetryPolicies;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.services.p092s3.internal.AWSS3V4Signer;
import com.amazonaws.services.p092s3.internal.BucketNameUtils;
import com.amazonaws.services.p092s3.internal.CompleteMultipartUploadRetryCondition;
import com.amazonaws.services.p092s3.internal.Constants;
import com.amazonaws.services.p092s3.internal.DeleteObjectTaggingHeaderHandler;
import com.amazonaws.services.p092s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.p092s3.internal.DigestValidationInputStream;
import com.amazonaws.services.p092s3.internal.GetObjectTaggingResponseHeaderHandler;
import com.amazonaws.services.p092s3.internal.InputSubstream;
import com.amazonaws.services.p092s3.internal.MD5DigestCalculatingInputStream;
import com.amazonaws.services.p092s3.internal.ObjectExpirationHeaderHandler;
import com.amazonaws.services.p092s3.internal.RepeatableFileInputStream;
import com.amazonaws.services.p092s3.internal.ResponseHeaderHandlerChain;
import com.amazonaws.services.p092s3.internal.S3ErrorResponseHandler;
import com.amazonaws.services.p092s3.internal.S3ExecutionContext;
import com.amazonaws.services.p092s3.internal.S3HttpUtils;
import com.amazonaws.services.p092s3.internal.S3MetadataResponseHandler;
import com.amazonaws.services.p092s3.internal.S3ObjectResponseHandler;
import com.amazonaws.services.p092s3.internal.S3QueryStringSigner;
import com.amazonaws.services.p092s3.internal.S3RequesterChargedHeaderHandler;
import com.amazonaws.services.p092s3.internal.S3Signer;
import com.amazonaws.services.p092s3.internal.S3StringResponseHandler;
import com.amazonaws.services.p092s3.internal.S3VersionHeaderHandler;
import com.amazonaws.services.p092s3.internal.S3XmlResponseHandler;
import com.amazonaws.services.p092s3.internal.ServerSideEncryptionHeaderHandler;
import com.amazonaws.services.p092s3.internal.ServiceUtils;
import com.amazonaws.services.p092s3.internal.SetObjectTaggingResponseHeaderHandler;
import com.amazonaws.services.p092s3.internal.XmlWriter;
import com.amazonaws.services.p092s3.metrics.S3ServiceMetric;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.AccessControlList;
import com.amazonaws.services.p092s3.model.AmazonS3Exception;
import com.amazonaws.services.p092s3.model.Bucket;
import com.amazonaws.services.p092s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.p092s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.p092s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketNotificationConfiguration;
import com.amazonaws.services.p092s3.model.BucketPolicy;
import com.amazonaws.services.p092s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.p092s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.p092s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.p092s3.model.CannedAccessControlList;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.CopyObjectResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.CreateBucketRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketInventoryConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteBucketLifecycleConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketMetricsConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteBucketPolicyRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketReplicationConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketTaggingConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteBucketWebsiteConfigurationRequest;
import com.amazonaws.services.p092s3.model.DeleteObjectRequest;
import com.amazonaws.services.p092s3.model.DeleteObjectTaggingRequest;
import com.amazonaws.services.p092s3.model.DeleteObjectTaggingResult;
import com.amazonaws.services.p092s3.model.DeleteObjectsRequest;
import com.amazonaws.services.p092s3.model.DeleteObjectsResult;
import com.amazonaws.services.p092s3.model.DeleteVersionRequest;
import com.amazonaws.services.p092s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.p092s3.model.GenericBucketRequest;
import com.amazonaws.services.p092s3.model.GetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketAclRequest;
import com.amazonaws.services.p092s3.model.GetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketInventoryConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketLocationRequest;
import com.amazonaws.services.p092s3.model.GetBucketLoggingConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketMetricsConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketNotificationConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketPolicyRequest;
import com.amazonaws.services.p092s3.model.GetBucketReplicationConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketTaggingConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketVersioningConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetObjectAclRequest;
import com.amazonaws.services.p092s3.model.GetObjectMetadataRequest;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.GetObjectTaggingRequest;
import com.amazonaws.services.p092s3.model.GetObjectTaggingResult;
import com.amazonaws.services.p092s3.model.GetRequestPaymentConfigurationRequest;
import com.amazonaws.services.p092s3.model.GetS3AccountOwnerRequest;
import com.amazonaws.services.p092s3.model.Grant;
import com.amazonaws.services.p092s3.model.Grantee;
import com.amazonaws.services.p092s3.model.HeadBucketRequest;
import com.amazonaws.services.p092s3.model.HeadBucketResult;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ListBucketAnalyticsConfigurationsRequest;
import com.amazonaws.services.p092s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketInventoryConfigurationsRequest;
import com.amazonaws.services.p092s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketMetricsConfigurationsRequest;
import com.amazonaws.services.p092s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketsRequest;
import com.amazonaws.services.p092s3.model.ListMultipartUploadsRequest;
import com.amazonaws.services.p092s3.model.ListNextBatchOfObjectsRequest;
import com.amazonaws.services.p092s3.model.ListNextBatchOfVersionsRequest;
import com.amazonaws.services.p092s3.model.ListObjectsRequest;
import com.amazonaws.services.p092s3.model.ListObjectsV2Request;
import com.amazonaws.services.p092s3.model.ListObjectsV2Result;
import com.amazonaws.services.p092s3.model.ListPartsRequest;
import com.amazonaws.services.p092s3.model.ListVersionsRequest;
import com.amazonaws.services.p092s3.model.MultiFactorAuthentication;
import com.amazonaws.services.p092s3.model.MultiObjectDeleteException;
import com.amazonaws.services.p092s3.model.MultipartUploadListing;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.ObjectTagging;
import com.amazonaws.services.p092s3.model.Owner;
import com.amazonaws.services.p092s3.model.PartListing;
import com.amazonaws.services.p092s3.model.Permission;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.p092s3.model.ResponseHeaderOverrides;
import com.amazonaws.services.p092s3.model.RestoreObjectRequest;
import com.amazonaws.services.p092s3.model.S3AccelerateUnsupported;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectInputStream;
import com.amazonaws.services.p092s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.p092s3.model.SSECustomerKey;
import com.amazonaws.services.p092s3.model.SetBucketAccelerateConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketAclRequest;
import com.amazonaws.services.p092s3.model.SetBucketAnalyticsConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.SetBucketCrossOriginConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketInventoryConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.SetBucketLifecycleConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketLoggingConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketMetricsConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.SetBucketNotificationConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketPolicyRequest;
import com.amazonaws.services.p092s3.model.SetBucketReplicationConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketTaggingConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketVersioningConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetBucketWebsiteConfigurationRequest;
import com.amazonaws.services.p092s3.model.SetObjectAclRequest;
import com.amazonaws.services.p092s3.model.SetObjectTaggingRequest;
import com.amazonaws.services.p092s3.model.SetObjectTaggingResult;
import com.amazonaws.services.p092s3.model.SetRequestPaymentConfigurationRequest;
import com.amazonaws.services.p092s3.model.StorageClass;
import com.amazonaws.services.p092s3.model.Tag;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import com.amazonaws.services.p092s3.model.VersionListing;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.p092s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.p092s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.p092s3.model.transform.AclXmlFactory;
import com.amazonaws.services.p092s3.model.transform.BucketConfigurationXmlFactory;
import com.amazonaws.services.p092s3.model.transform.BucketNotificationConfigurationStaxUnmarshaller;
import com.amazonaws.services.p092s3.model.transform.HeadBucketResultHandler;
import com.amazonaws.services.p092s3.model.transform.MultiObjectDeleteXmlFactory;
import com.amazonaws.services.p092s3.model.transform.ObjectTaggingXmlFactory;
import com.amazonaws.services.p092s3.model.transform.RequestPaymentConfigurationXmlFactory;
import com.amazonaws.services.p092s3.model.transform.RequestXmlFactory;
import com.amazonaws.services.p092s3.model.transform.Unmarshallers;
import com.amazonaws.services.p092s3.model.transform.XmlResponsesSaxParser;
import com.amazonaws.services.p092s3.util.Mimetypes;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.Base64;
import com.amazonaws.util.BinaryUtils;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.IOUtils;
import com.amazonaws.util.LengthCheckInputStream;
import com.amazonaws.util.Md5Utils;
import com.amazonaws.util.RuntimeHttpUtils;
import com.amazonaws.util.ServiceClientHolderInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.ValidationUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.p418c.C16310c;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import javax.xml.XMLConstants;
import org.fourthline.cling.model.types.BytesRange;

/* renamed from: com.amazonaws.services.s3.AmazonS3Client */
/* loaded from: classes2.dex */
public class AmazonS3Client extends AmazonWebServiceClient implements AmazonS3 {

    /* renamed from: h */
    public static final String f8205h = "s3";

    /* renamed from: k */
    private static final String f8206k = "S3SignerType";

    /* renamed from: l */
    private static final String f8207l = "AWSS3V4SignerType";

    /* renamed from: t */
    private static final int f8211t = 300;

    /* renamed from: i */
    protected S3ClientOptions f8213i;

    /* renamed from: j */
    volatile String f8214j;

    /* renamed from: n */
    private final S3ErrorResponseHandler f8215n;

    /* renamed from: o */
    private final S3XmlResponseHandler<Void> f8216o;

    /* renamed from: r */
    private final AWSCredentialsProvider f8217r;

    /* renamed from: s */
    private int f8218s;

    /* renamed from: v */
    private final CompleteMultipartUploadRetryCondition f8219v;

    /* renamed from: m */
    private static Log f8208m = LogFactory.m65837a(AmazonS3Client.class);

    /* renamed from: p */
    private static final BucketConfigurationXmlFactory f8209p = new BucketConfigurationXmlFactory();

    /* renamed from: q */
    private static final RequestPaymentConfigurationXmlFactory f8210q = new RequestPaymentConfigurationXmlFactory();

    /* renamed from: u */
    private static final Map<String, String> f8212u = Collections.synchronizedMap(new LinkedHashMap<String, String>(300, 1.1f, true) { // from class: com.amazonaws.services.s3.AmazonS3Client.1
        private static final long serialVersionUID = 23453;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 300;
        }
    });

    static {
        AwsSdkMetrics.addAll(Arrays.asList(S3ServiceMetric.m62966b()));
        SignerFactory.m66152a(f8206k, S3Signer.class);
        SignerFactory.m66152a(f8207l, AWSS3V4Signer.class);
    }

    /* renamed from: o */
    static Map<String, String> m63424o() {
        return f8212u;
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
        this.f8215n = new S3ErrorResponseHandler();
        this.f8216o = new S3XmlResponseHandler<>(null);
        this.f8213i = new S3ClientOptions();
        this.f8218s = 1024;
        this.f8219v = new CompleteMultipartUploadRetryCondition();
        this.f8217r = aWSCredentialsProvider;
        m63421p();
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(clientConfiguration, httpClient);
        this.f8215n = new S3ErrorResponseHandler();
        this.f8216o = new S3XmlResponseHandler<>(null);
        this.f8213i = new S3ClientOptions();
        this.f8218s = 1024;
        this.f8219v = new CompleteMultipartUploadRetryCondition();
        this.f8217r = aWSCredentialsProvider;
        m63421p();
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
        this.f8215n = new S3ErrorResponseHandler();
        this.f8216o = new S3XmlResponseHandler<>(null);
        this.f8213i = new S3ClientOptions();
        this.f8218s = 1024;
        this.f8219v = new CompleteMultipartUploadRetryCondition();
        this.f8217r = aWSCredentialsProvider;
        m63582a(region, clientConfiguration);
    }

    public AmazonS3Client(ClientConfiguration clientConfiguration, Region region) {
        this(new DefaultAWSCredentialsProviderChain(), region, clientConfiguration);
    }

    @Deprecated
    /* renamed from: p */
    private void m63421p() {
        mo63509a(Constants.f8349b);
        this.f5876g = "s3";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.f5874e.addAll(handlerChainFactory.m66017a("/com/amazonaws/services/s3/request.handlers"));
        this.f5874e.addAll(handlerChainFactory.m66015b("/com/amazonaws/services/s3/request.handler2s"));
    }

    /* renamed from: a */
    private void m63582a(Region region, ClientConfiguration clientConfiguration) {
        if (this.f8217r == null) {
            throw new IllegalArgumentException("Credentials cannot be null. Credentials is required to sign the request");
        } else if (region != null) {
            this.f5872c = clientConfiguration;
            this.f5876g = "s3";
            mo63509a(Constants.f8349b);
            mo63583a(region);
            HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
            this.f5874e.addAll(handlerChainFactory.m66017a("/com/amazonaws/services/s3/request.handlers"));
            this.f5874e.addAll(handlerChainFactory.m66015b("/com/amazonaws/services/s3/request.handler2s"));
            Log log = f8208m;
            log.mo65850b("initialized with endpoint = " + this.f5871b);
        } else {
            throw new IllegalArgumentException("Region cannot be null. Region is required to sign the request");
        }
    }

    /* renamed from: c */
    public void m63461c(int i) {
        this.f8218s = i;
    }

    @Override // com.amazonaws.AmazonWebServiceClient, com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63509a(String str) {
        if (!str.endsWith(Constants.f8351d)) {
            super.mo63509a(str);
            if (!str.endsWith(Constants.f8349b)) {
                this.f8214j = AwsHostNameUtils.m61991a(this.f5871b.getHost(), "s3");
                return;
            }
            return;
        }
        throw new IllegalStateException("To enable accelerate mode, please use AmazonS3Client.setS3ClientOptions(S3ClientOptions.builder().setAccelerateModeEnabled(true).build());");
    }

    @Override // com.amazonaws.AmazonWebServiceClient, com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63583a(Region region) {
        super.mo63583a(region);
        this.f8214j = region.m64600a();
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63581a(S3ClientOptions s3ClientOptions) {
        this.f8213i = new S3ClientOptions(s3ClientOptions);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public VersionListing mo63511a(VersionListing versionListing) throws AmazonClientException, AmazonServiceException {
        return mo63536a(new ListNextBatchOfVersionsRequest(versionListing));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public VersionListing mo63536a(ListNextBatchOfVersionsRequest listNextBatchOfVersionsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listNextBatchOfVersionsRequest, "The request object parameter must be specified when listing the next batch of versions in a bucket");
        VersionListing previousVersionListing = listNextBatchOfVersionsRequest.getPreviousVersionListing();
        if (previousVersionListing.m62380k()) {
            return mo63532a(listNextBatchOfVersionsRequest.toListVersionsRequest());
        }
        VersionListing versionListing = new VersionListing();
        versionListing.m62400a(previousVersionListing.m62394c());
        versionListing.m62389e(previousVersionListing.m62384h());
        versionListing.m62393c(previousVersionListing.m62382i());
        versionListing.m62391d(previousVersionListing.m62381j());
        versionListing.m62401a(previousVersionListing.m62386g());
        versionListing.m62396b(previousVersionListing.m62392d());
        versionListing.m62383h(previousVersionListing.m62379l());
        versionListing.m62398a(false);
        return versionListing;
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: c */
    public VersionListing mo63457c(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63532a(new ListVersionsRequest(str, str2, null, null, null, null));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public VersionListing mo63478a(String str, String str2, String str3, String str4, String str5, Integer num) throws AmazonClientException, AmazonServiceException {
        return mo63532a(new ListVersionsRequest().m62751b(str).m62747d(str2).m62738j(str5).m62743f(str3).m62740h(str4).m62752b(num));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public VersionListing mo63532a(ListVersionsRequest listVersionsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listVersionsRequest.m62756a(), "The bucket name parameter must be specified when listing versions in a bucket");
        boolean equals = "url".equals(listVersionsRequest.m62742g());
        Request a = m63492a(listVersionsRequest.m62756a(), (String) null, (String) listVersionsRequest, HttpMethodName.GET);
        a.mo66324b("versions", null);
        m63447e(a, "prefix", listVersionsRequest.m62753b());
        m63447e(a, "delimiter", listVersionsRequest.m62746e());
        m63447e(a, "key-marker", listVersionsRequest.m62750c());
        m63447e(a, "version-id-marker", listVersionsRequest.m62748d());
        m63447e(a, "encoding-type", listVersionsRequest.m62742g());
        if (listVersionsRequest.m62744f() != null && listVersionsRequest.m62744f().intValue() >= 0) {
            a.mo66324b("max-keys", listVersionsRequest.m62744f().toString());
        }
        return (VersionListing) m63593a(a, new Unmarshallers.VersionListUnmarshaller(equals), listVersionsRequest.m62756a(), (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: b */
    public ObjectListing mo63467b(String str) throws AmazonClientException, AmazonServiceException {
        return mo63535a(new ListObjectsRequest(str, null, null, null, null));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a_ */
    public ObjectListing mo63473a_(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63535a(new ListObjectsRequest(str, str2, null, null, null));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ObjectListing mo63535a(ListObjectsRequest listObjectsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listObjectsRequest.m62848a(), "The bucket name parameter must be specified when listing objects in a bucket");
        boolean equals = "url".equals(listObjectsRequest.m62834f());
        Request a = m63492a(listObjectsRequest.m62848a(), (String) null, (String) listObjectsRequest, HttpMethodName.GET);
        m63447e(a, "prefix", listObjectsRequest.m62844b());
        m63447e(a, "delimiter", listObjectsRequest.m62838d());
        m63447e(a, "marker", listObjectsRequest.m62840c());
        m63447e(a, "encoding-type", listObjectsRequest.m62834f());
        m63586a(a, listObjectsRequest.m62832g());
        if (listObjectsRequest.m62836e() != null && listObjectsRequest.m62836e().intValue() >= 0) {
            a.mo66324b("max-keys", listObjectsRequest.m62836e().toString());
        }
        return (ObjectListing) m63593a(a, new Unmarshallers.ListObjectsUnmarshaller(equals), listObjectsRequest.m62848a(), (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: c */
    public ListObjectsV2Result mo63458c(String str) throws AmazonClientException, AmazonServiceException {
        return mo63534a(new ListObjectsV2Request().m62821b(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: b */
    public ListObjectsV2Result mo63464b(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63534a(new ListObjectsV2Request().m62821b(str).m62806h(str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ListObjectsV2Result mo63534a(ListObjectsV2Request listObjectsV2Request) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listObjectsV2Request.m62827a(), "The bucket name parameter must be specified when listing objects in a bucket");
        Request a = m63492a(listObjectsV2Request.m62827a(), (String) null, (String) listObjectsV2Request, HttpMethodName.GET);
        a.mo66324b("list-type", "2");
        m63447e(a, "start-after", listObjectsV2Request.m62807h());
        m63447e(a, "continuation-token", listObjectsV2Request.m62811f());
        m63447e(a, "delimiter", listObjectsV2Request.m62823b());
        m63591a(a, "max-keys", listObjectsV2Request.m62816d());
        m63447e(a, "prefix", listObjectsV2Request.m62813e());
        m63447e(a, "encoding-type", listObjectsV2Request.m62819c());
        a.mo66324b("fetch-owner", Boolean.toString(listObjectsV2Request.m62809g()));
        m63586a(a, listObjectsV2Request.m62805i());
        return (ListObjectsV2Result) m63593a(a, new Unmarshallers.ListObjectsV2Unmarshaller("url".equals(listObjectsV2Request.m62819c())), listObjectsV2Request.m62827a(), (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ObjectListing mo63531a(ObjectListing objectListing) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(objectListing, "The previous object listing parameter must be specified when listing the next batch of objects in a bucket");
        return mo63537a(new ListNextBatchOfObjectsRequest(objectListing));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ObjectListing mo63537a(ListNextBatchOfObjectsRequest listNextBatchOfObjectsRequest) throws AmazonClientException, AmazonServiceException {
        ObjectListing previousObjectListing = listNextBatchOfObjectsRequest.getPreviousObjectListing();
        if (previousObjectListing.isTruncated()) {
            return mo63535a(listNextBatchOfObjectsRequest.toListObjectsRequest());
        }
        ObjectListing objectListing = new ObjectListing();
        objectListing.setBucketName(previousObjectListing.getBucketName());
        objectListing.setDelimiter(previousObjectListing.getDelimiter());
        objectListing.setMarker(previousObjectListing.getNextMarker());
        objectListing.setMaxKeys(previousObjectListing.getMaxKeys());
        objectListing.setPrefix(previousObjectListing.getPrefix());
        objectListing.setEncodingType(previousObjectListing.getEncodingType());
        objectListing.setTruncated(false);
        return objectListing;
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public Owner mo63606a() throws AmazonClientException, AmazonServiceException {
        return mo63544a(new GetS3AccountOwnerRequest());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public Owner mo63544a(GetS3AccountOwnerRequest getS3AccountOwnerRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getS3AccountOwnerRequest, "The request object parameter getS3AccountOwnerRequest must be specified.");
        return (Owner) m63593a(m63492a((String) null, (String) null, (String) new ListBucketsRequest(), HttpMethodName.GET), new Unmarshallers.ListBucketsOwnerUnmarshaller(), (String) null, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public List<Bucket> mo63539a(ListBucketsRequest listBucketsRequest) throws AmazonClientException, AmazonServiceException {
        return (List) m63593a(m63492a((String) null, (String) null, (String) listBucketsRequest, HttpMethodName.GET), new Unmarshallers.ListBucketsUnmarshaller(), (String) null, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: g_ */
    public List<Bucket> mo63440g_() throws AmazonClientException, AmazonServiceException {
        return mo63539a(new ListBucketsRequest());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public String mo63557a(GetBucketLocationRequest getBucketLocationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getBucketLocationRequest, "The request parameter must be specified when requesting a bucket's location");
        String bucketName = getBucketLocationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when requesting a bucket's location");
        Request a = m63492a(bucketName, (String) null, (String) getBucketLocationRequest, HttpMethodName.GET);
        a.mo66324b(C16310c.f50908v, null);
        return (String) m63593a(a, new Unmarshallers.BucketLocationUnmarshaller(), bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: e */
    public String mo63446e(String str) throws AmazonClientException, AmazonServiceException {
        return mo63557a(new GetBucketLocationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: f */
    public Bucket mo63444f(String str) throws AmazonClientException, AmazonServiceException {
        return mo63578a(new CreateBucketRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public Bucket mo63497a(String str, com.amazonaws.services.p092s3.model.Region region) throws AmazonClientException, AmazonServiceException {
        return mo63578a(new CreateBucketRequest(str, region));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: d */
    public Bucket mo63450d(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63578a(new CreateBucketRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public Bucket mo63578a(CreateBucketRequest createBucketRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(createBucketRequest, "The CreateBucketRequest parameter must be specified when creating a bucket");
        String a = createBucketRequest.m62934a();
        String b = createBucketRequest.m62930b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when creating a bucket");
        if (a != null) {
            a = a.trim();
        }
        BucketNameUtils.validateBucketName(a);
        Request a2 = m63492a(a, (String) null, (String) createBucketRequest, HttpMethodName.PUT);
        if (createBucketRequest.m62925d() != null) {
            m63601a(a2, createBucketRequest.m62925d());
        } else if (createBucketRequest.m62926c() != null) {
            a2.mo66330a(Headers.f8291o, createBucketRequest.m62926c().toString());
        }
        if (!this.f5871b.getHost().equals(Constants.f8349b) && (b == null || b.isEmpty())) {
            try {
                b = RegionUtils.m64567c(this.f5871b.getHost()).m64600a();
            } catch (IllegalArgumentException unused) {
            }
        }
        if (b != null && !StringUtils.m61887e(b).equals(com.amazonaws.services.p092s3.model.Region.US_Standard.toString())) {
            XmlWriter xmlWriter = new XmlWriter();
            xmlWriter.m63232a("CreateBucketConfiguration", XMLConstants.XMLNS_ATTRIBUTE, Constants.f8360m);
            xmlWriter.m63234a("LocationConstraint").m63228b(b).m63235a();
            xmlWriter.m63235a();
            byte[] b2 = xmlWriter.m63229b();
            a2.mo66330a("Content-Length", String.valueOf(b2.length));
            a2.mo66332a(new ByteArrayInputStream(b2));
        }
        m63602a(a2, this.f8216o, a, (String) null);
        return new Bucket(a);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: e */
    public AccessControlList mo63445e(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63548a(new GetObjectAclRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: b */
    public AccessControlList mo63463b(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        return mo63548a(new GetObjectAclRequest(str, str2, str3));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public AccessControlList mo63548a(GetObjectAclRequest getObjectAclRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getObjectAclRequest, "The request parameter must be specified when requesting an object's ACL");
        ValidationUtils.m61845b(getObjectAclRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object's ACL");
        ValidationUtils.m61845b(getObjectAclRequest.getKey(), "The key parameter must be specified when requesting an object's ACL");
        return m63477a(getObjectAclRequest.getBucketName(), getObjectAclRequest.getKey(), getObjectAclRequest.getVersionId(), getObjectAclRequest.isRequesterPays(), getObjectAclRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63490a(String str, String str2, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        mo63485a(str, str2, (String) null, accessControlList);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63489a(String str, String str2, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        mo63482a(str, str2, (String) null, cannedAccessControlList);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63485a(String str, String str2, String str3, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        mo63514a(new SetObjectAclRequest(str, str2, str3, accessControlList));
    }

    /* renamed from: a */
    public void m63484a(String str, String str2, String str3, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        mo63514a((SetObjectAclRequest) new SetObjectAclRequest(str, str2, str3, accessControlList).withRequestMetricCollector(requestMetricCollector));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63482a(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        mo63514a(new SetObjectAclRequest(str, str2, str3, cannedAccessControlList));
    }

    /* renamed from: a */
    public void m63481a(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) {
        mo63514a((SetObjectAclRequest) new SetObjectAclRequest(str, str2, str3, cannedAccessControlList).withRequestMetricCollector(requestMetricCollector));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63514a(SetObjectAclRequest setObjectAclRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(setObjectAclRequest, "The request must not be null.");
        ValidationUtils.m61845b(setObjectAclRequest.getBucketName(), "The bucket name parameter must be specified when setting an object's ACL");
        ValidationUtils.m61845b(setObjectAclRequest.getKey(), "The key parameter must be specified when setting an object's ACL");
        if (setObjectAclRequest.getAcl() != null && setObjectAclRequest.getCannedAcl() != null) {
            throw new IllegalArgumentException("Only one of the ACL and CannedACL parameters can be specified, not both.");
        } else if (setObjectAclRequest.getAcl() != null) {
            m63483a(setObjectAclRequest.getBucketName(), setObjectAclRequest.getKey(), setObjectAclRequest.getVersionId(), setObjectAclRequest.getAcl(), setObjectAclRequest.isRequesterPays(), setObjectAclRequest);
        } else if (setObjectAclRequest.getCannedAcl() != null) {
            m63480a(setObjectAclRequest.getBucketName(), setObjectAclRequest.getKey(), setObjectAclRequest.getVersionId(), setObjectAclRequest.getCannedAcl(), setObjectAclRequest.isRequesterPays(), setObjectAclRequest);
        } else {
            throw new IllegalArgumentException("At least one of the ACL and CannedACL parameters should be specified");
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: g */
    public AccessControlList mo63442g(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucket name parameter must be specified when requesting a bucket's ACL");
        return m63477a(str, (String) null, (String) null, false, (AmazonWebServiceRequest) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public AccessControlList mo63562a(GetBucketAclRequest getBucketAclRequest) throws AmazonClientException, AmazonServiceException {
        String a = getBucketAclRequest.m62903a();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when requesting a bucket's ACL");
        return m63477a(a, (String) null, (String) null, false, (AmazonWebServiceRequest) getBucketAclRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63508a(String str, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException {
        m63466b(str, accessControlList, (RequestMetricCollector) null);
    }

    /* renamed from: a */
    public void m63507a(String str, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) {
        m63466b(str, accessControlList, requestMetricCollector);
    }

    /* renamed from: b */
    private void m63466b(String str, AccessControlList accessControlList, RequestMetricCollector requestMetricCollector) {
        ValidationUtils.m61845b(str, "The bucket name parameter must be specified when setting a bucket's ACL");
        ValidationUtils.m61845b(accessControlList, "The ACL parameter must be specified when setting a bucket's ACL");
        m63483a(str, (String) null, (String) null, accessControlList, false, new GenericBucketRequest(str).withRequestMetricCollector(requestMetricCollector));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63527a(SetBucketAclRequest setBucketAclRequest) throws AmazonClientException, AmazonServiceException {
        String a = setBucketAclRequest.m62481a();
        AccessControlList b = setBucketAclRequest.m62480b();
        CannedAccessControlList c = setBucketAclRequest.m62479c();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting a bucket's ACL");
        if (b != null) {
            m63483a(a, (String) null, (String) null, b, false, (AmazonWebServiceRequest) setBucketAclRequest);
        } else if (c != null) {
            m63480a(a, (String) null, (String) null, c, false, (AmazonWebServiceRequest) setBucketAclRequest);
        } else {
            ValidationUtils.m61845b(null, "The ACL parameter must be specified when setting a bucket's ACL");
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63499a(String str, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException {
        m63465b(str, cannedAccessControlList, (RequestMetricCollector) null);
    }

    /* renamed from: a */
    public void m63498a(String str, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        m63465b(str, cannedAccessControlList, requestMetricCollector);
    }

    /* renamed from: b */
    private void m63465b(String str, CannedAccessControlList cannedAccessControlList, RequestMetricCollector requestMetricCollector) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucket name parameter must be specified when setting a bucket's ACL");
        ValidationUtils.m61845b(cannedAccessControlList, "The ACL parameter must be specified when setting a bucket's ACL");
        m63480a(str, (String) null, (String) null, cannedAccessControlList, false, new GenericBucketRequest(str).withRequestMetricCollector(requestMetricCollector));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: f */
    public ObjectMetadata mo63443f(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63547a(new GetObjectMetadataRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ObjectMetadata mo63547a(GetObjectMetadataRequest getObjectMetadataRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getObjectMetadataRequest, "The GetObjectMetadataRequest parameter must be specified when requesting an object's metadata");
        String bucketName = getObjectMetadataRequest.getBucketName();
        String key = getObjectMetadataRequest.getKey();
        String versionId = getObjectMetadataRequest.getVersionId();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when requesting an object's metadata");
        ValidationUtils.m61845b(key, "The key parameter must be specified when requesting an object's metadata");
        Request<?> a = m63492a(bucketName, key, (String) getObjectMetadataRequest, HttpMethodName.HEAD);
        if (versionId != null) {
            a.mo66324b("versionId", versionId);
        }
        m63586a(a, getObjectMetadataRequest.isRequesterPays());
        m63592a(a, getObjectMetadataRequest.getPartNumber());
        m63594a(a, getObjectMetadataRequest.getSSECustomerKey());
        return (ObjectMetadata) m63602a(a, new S3MetadataResponseHandler(), bucketName, key);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: g */
    public S3Object mo63441g(String str, String str2) throws AmazonClientException, AmazonServiceException {
        return mo63279a(new GetObjectRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: d */
    public boolean mo63451d(String str) throws AmazonClientException, AmazonServiceException {
        try {
            mo63543a(new HeadBucketRequest(str));
            return true;
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == 301 || e.getStatusCode() == 403) {
                return true;
            }
            if (e.getStatusCode() == 404) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: k */
    public boolean mo63431k(String str, String str2) throws AmazonServiceException, AmazonClientException {
        try {
            mo63443f(str, str2);
            return true;
        } catch (AmazonS3Exception e) {
            if (e.getStatusCode() == 404) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public HeadBucketResult mo63543a(HeadBucketRequest headBucketRequest) throws AmazonClientException, AmazonServiceException {
        String a = headBucketRequest.m62888a();
        ValidationUtils.m61845b(a, "The bucketName parameter must be specified.");
        return (HeadBucketResult) m63602a(m63492a(a, (String) null, (String) headBucketRequest, HttpMethodName.HEAD), new HeadBucketResultHandler(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63488a(String str, String str2, StorageClass storageClass) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucketName parameter must be specified when changing an object's storage class");
        ValidationUtils.m61845b(str2, "The key parameter must be specified when changing an object's storage class");
        ValidationUtils.m61845b(storageClass, "The newStorageClass parameter must be specified when changing an object's storage class");
        mo63579a(new CopyObjectRequest(str, str2, str, str2).withStorageClass(storageClass.toString()));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a_ */
    public void mo63472a_(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucketName parameter must be specified when changing an object's storage class");
        ValidationUtils.m61845b(str2, "The key parameter must be specified when changing an object's storage class");
        ValidationUtils.m61845b(str3, "The newStorageClass parameter must be specified when changing an object's storage class");
        mo63579a(new CopyObjectRequest(str, str2, str, str2).withRedirectLocation(str3));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public S3Object mo63279a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException {
        ProgressReportingInputStream progressReportingInputStream;
        FilterInputStream filterInputStream;
        ValidationUtils.m61845b(getObjectRequest, "The GetObjectRequest parameter must be specified when requesting an object");
        ValidationUtils.m61845b(getObjectRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object");
        ValidationUtils.m61845b(getObjectRequest.getKey(), "The key parameter must be specified when requesting an object");
        Request a = m63492a(getObjectRequest.getBucketName(), getObjectRequest.getKey(), (String) getObjectRequest, HttpMethodName.GET);
        if (getObjectRequest.getVersionId() != null) {
            a.mo66324b("versionId", getObjectRequest.getVersionId());
        }
        long[] range = getObjectRequest.getRange();
        if (range != null) {
            String str = BytesRange.PREFIX + Long.toString(range[0]) + C16737c.f52603s;
            if (range[1] >= 0) {
                str = str + Long.toString(range[1]);
            }
            a.mo66330a("Range", str);
        }
        m63586a(a, getObjectRequest.isRequesterPays());
        m63596a(a, getObjectRequest.getResponseHeaders());
        m63588a(a, "If-Modified-Since", getObjectRequest.getModifiedSinceConstraint());
        m63588a(a, "If-Unmodified-Since", getObjectRequest.getUnmodifiedSinceConstraint());
        m63587a(a, "If-Match", getObjectRequest.getMatchingETagConstraints());
        m63587a(a, "If-None-Match", getObjectRequest.getNonmatchingETagConstraints());
        m63594a(a, getObjectRequest.getSSECustomerKey());
        ProgressListenerCallbackExecutor a2 = ProgressListenerCallbackExecutor.m66033a(getObjectRequest.getGeneralProgressListener());
        try {
            S3Object s3Object = (S3Object) m63602a(a, new S3ObjectResponseHandler(), getObjectRequest.getBucketName(), getObjectRequest.getKey());
            s3Object.setBucketName(getObjectRequest.getBucketName());
            s3Object.setKey(getObjectRequest.getKey());
            FilterInputStream serviceClientHolderInputStream = new ServiceClientHolderInputStream(s3Object.getObjectContent(), this);
            if (a2 != null) {
                ProgressReportingInputStream progressReportingInputStream2 = new ProgressReportingInputStream(serviceClientHolderInputStream, a2);
                progressReportingInputStream2.m66023a(true);
                progressReportingInputStream2.m66024a(this.f8218s);
                m63584a(a2, 2);
                progressReportingInputStream = progressReportingInputStream2;
            } else {
                progressReportingInputStream = serviceClientHolderInputStream;
            }
            if (ServiceUtils.m63254a(getObjectRequest, this.f8213i) || ServiceUtils.m63250a(s3Object.getObjectMetadata(), this.f8213i)) {
                filterInputStream = new LengthCheckInputStream(progressReportingInputStream, s3Object.getObjectMetadata().getContentLength(), true);
            } else {
                String eTag = s3Object.getObjectMetadata().getETag();
                FilterInputStream filterInputStream2 = progressReportingInputStream;
                if (eTag != null) {
                    filterInputStream2 = progressReportingInputStream;
                    if (!ServiceUtils.m63242c(eTag)) {
                        try {
                            filterInputStream2 = new DigestValidationInputStream(progressReportingInputStream, MessageDigest.getInstance("MD5"), BinaryUtils.m61972a(s3Object.getObjectMetadata().getETag()));
                        } catch (NoSuchAlgorithmException e) {
                            f8208m.mo65843d("No MD5 digest algorithm available. Unable to calculate checksum and verify data integrity.", e);
                            filterInputStream2 = progressReportingInputStream;
                        }
                    }
                }
                filterInputStream = filterInputStream2;
            }
            s3Object.setObjectContent(new S3ObjectInputStream(filterInputStream));
            return s3Object;
        } catch (AmazonS3Exception e2) {
            if (e2.getStatusCode() == 412 || e2.getStatusCode() == 304) {
                m63584a(a2, 16);
                return null;
            }
            m63584a(a2, 8);
            throw e2;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public ObjectMetadata mo63278a(final GetObjectRequest getObjectRequest, File file) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(file, "The destination file parameter must be specified when downloading an object directly to a file");
        boolean z = false;
        if (getObjectRequest.getRange() != null && getObjectRequest.getRange()[0] > 0) {
            z = true;
        }
        S3Object a = ServiceUtils.m63248a(file, new ServiceUtils.RetryableS3DownloadTask() { // from class: com.amazonaws.services.s3.AmazonS3Client.2
            @Override // com.amazonaws.services.p092s3.internal.ServiceUtils.RetryableS3DownloadTask
            /* renamed from: a */
            public S3Object mo63239a() {
                return AmazonS3Client.this.mo63279a(getObjectRequest);
            }

            @Override // com.amazonaws.services.p092s3.internal.ServiceUtils.RetryableS3DownloadTask
            /* renamed from: b */
            public boolean mo63238b() {
                return !ServiceUtils.m63254a(getObjectRequest, AmazonS3Client.this.f8213i);
            }
        }, z);
        if (a == null) {
            return null;
        }
        return a.getObjectMetadata();
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: h */
    public void mo63439h(String str) throws AmazonClientException, AmazonServiceException {
        mo63570a(new DeleteBucketRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63570a(DeleteBucketRequest deleteBucketRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(deleteBucketRequest, "The DeleteBucketRequest parameter must be specified when deleting a bucket");
        String bucketName = deleteBucketRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting a bucket");
        m63602a(m63492a(bucketName, (String) null, (String) deleteBucketRequest, HttpMethodName.DELETE), this.f8216o, bucketName, (String) null);
        f8212u.remove(bucketName);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public PutObjectResult mo63487a(String str, String str2, File file) throws AmazonClientException, AmazonServiceException {
        return mo63276a(new PutObjectRequest(str, str2, file).withMetadata(new ObjectMetadata()));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public PutObjectResult mo63486a(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) throws AmazonClientException, AmazonServiceException {
        return mo63276a(new PutObjectRequest(str, str2, inputStream, objectMetadata));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public PutObjectResult mo63276a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException {
        LengthCheckInputStream lengthCheckInputStream;
        ValidationUtils.m61845b(putObjectRequest, "The PutObjectRequest parameter must be specified when uploading an object");
        String bucketName = putObjectRequest.getBucketName();
        String key = putObjectRequest.getKey();
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        InputStream inputStream = putObjectRequest.getInputStream();
        ProgressListenerCallbackExecutor a = ProgressListenerCallbackExecutor.m66033a(putObjectRequest.getGeneralProgressListener());
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when uploading an object");
        ValidationUtils.m61845b(key, "The key parameter must be specified when uploading an object");
        boolean a2 = ServiceUtils.m63254a(putObjectRequest, this.f8213i);
        if (putObjectRequest.getFile() != null) {
            File file = putObjectRequest.getFile();
            metadata.setContentLength(file.length());
            boolean z = metadata.getContentMD5() == null;
            if (metadata.getContentType() == null) {
                metadata.setContentType(Mimetypes.m62157a().m62156a(file));
            }
            if (z && !a2) {
                try {
                    metadata.setContentMD5(Md5Utils.m61921b(file));
                } catch (Exception e) {
                    throw new AmazonClientException("Unable to calculate MD5 hash: " + e.getMessage(), e);
                }
            }
            try {
                inputStream = new RepeatableFileInputStream(file);
            } catch (FileNotFoundException e2) {
                throw new AmazonClientException("Unable to find file to upload", e2);
            }
        }
        Request<?> a3 = m63492a(bucketName, key, (String) putObjectRequest, HttpMethodName.PUT);
        if (putObjectRequest.getAccessControlList() != null) {
            m63601a((Request<? extends AmazonWebServiceRequest>) a3, putObjectRequest.getAccessControlList());
        } else if (putObjectRequest.getCannedAcl() != null) {
            a3.mo66330a(Headers.f8291o, putObjectRequest.getCannedAcl().toString());
        }
        if (putObjectRequest.getStorageClass() != null) {
            a3.mo66330a(Headers.f8301y, putObjectRequest.getStorageClass());
        }
        ByteArrayInputStream byteArrayInputStream = inputStream;
        if (putObjectRequest.getRedirectLocation() != null) {
            a3.mo66330a(Headers.f8262aa, putObjectRequest.getRedirectLocation());
            byteArrayInputStream = inputStream;
            if (inputStream == null) {
                m63448e(a3);
                byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
            }
        }
        m63452d(a3, Headers.f8275an, m63530a(putObjectRequest.getTagging()));
        m63586a(a3, putObjectRequest.isRequesterPays());
        m63594a(a3, putObjectRequest.getSSECustomerKey());
        Long l = (Long) metadata.getRawMetadataValue("Content-Length");
        if (l != null) {
            long longValue = l.longValue();
            lengthCheckInputStream = byteArrayInputStream;
            if (longValue >= 0) {
                LengthCheckInputStream lengthCheckInputStream2 = new LengthCheckInputStream(byteArrayInputStream, longValue, false);
                a3.mo66330a("Content-Length", l.toString());
                lengthCheckInputStream = lengthCheckInputStream2;
            }
        } else if (!byteArrayInputStream.markSupported()) {
            f8208m.mo65844d("No content length specified for stream data.  Stream contents will be buffered in memory and could result in out of memory errors.");
            ByteArrayInputStream b = m63468b(byteArrayInputStream);
            a3.mo66330a("Content-Length", String.valueOf(b.available()));
            a3.mo66327a(true);
            lengthCheckInputStream = b;
        } else {
            a3.mo66330a("Content-Length", String.valueOf(m63510a(byteArrayInputStream)));
            lengthCheckInputStream = byteArrayInputStream;
        }
        if (a != null) {
            ProgressReportingInputStream progressReportingInputStream = new ProgressReportingInputStream(lengthCheckInputStream, a);
            progressReportingInputStream.m66024a(this.f8218s);
            m63584a(a, 2);
            lengthCheckInputStream = progressReportingInputStream;
        }
        MD5DigestCalculatingInputStream mD5DigestCalculatingInputStream = null;
        MD5DigestCalculatingInputStream mD5DigestCalculatingInputStream2 = lengthCheckInputStream;
        mD5DigestCalculatingInputStream2 = lengthCheckInputStream;
        if (metadata.getContentMD5() == null && !a2) {
            mD5DigestCalculatingInputStream = new MD5DigestCalculatingInputStream(lengthCheckInputStream);
            mD5DigestCalculatingInputStream2 = mD5DigestCalculatingInputStream;
        }
        if (metadata.getContentType() == null) {
            metadata.setContentType("application/octet-stream");
        }
        m63597a(a3, metadata);
        m63595a(a3, putObjectRequest.getSSEAwsKeyManagementParams());
        a3.mo66332a(mD5DigestCalculatingInputStream2);
        try {
            try {
                ObjectMetadata objectMetadata = (ObjectMetadata) m63602a(a3, new S3MetadataResponseHandler(), bucketName, key);
                try {
                    mD5DigestCalculatingInputStream2.close();
                } catch (AbortedException unused) {
                } catch (Exception e3) {
                    Log log = f8208m;
                    log.mo65849b("Unable to cleanly close input stream: " + e3.getMessage(), e3);
                }
                String contentMD5 = metadata.getContentMD5();
                if (mD5DigestCalculatingInputStream != null) {
                    contentMD5 = BinaryUtils.m61967b(mD5DigestCalculatingInputStream.m63319a());
                }
                if (objectMetadata == null || contentMD5 == null || a2 || Arrays.equals(BinaryUtils.m61969b(contentMD5), BinaryUtils.m61972a(objectMetadata.getETag()))) {
                    m63584a(a, 4);
                    PutObjectResult putObjectResult = new PutObjectResult();
                    putObjectResult.setVersionId(objectMetadata.getVersionId());
                    putObjectResult.setSSEAlgorithm(objectMetadata.getSSEAlgorithm());
                    putObjectResult.setSSECustomerAlgorithm(objectMetadata.getSSECustomerAlgorithm());
                    putObjectResult.setSSECustomerKeyMd5(objectMetadata.getSSECustomerKeyMd5());
                    putObjectResult.setExpirationTime(objectMetadata.getExpirationTime());
                    putObjectResult.setExpirationTimeRuleId(objectMetadata.getExpirationTimeRuleId());
                    putObjectResult.m62619a(objectMetadata.getETag());
                    putObjectResult.m62620a(objectMetadata);
                    putObjectResult.setRequesterCharged(objectMetadata.isRequesterCharged());
                    putObjectResult.m62617b(contentMD5);
                    return putObjectResult;
                }
                m63584a(a, 8);
                throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
            } catch (AmazonClientException e4) {
                m63584a(a, 8);
                throw e4;
            }
        } catch (Throwable th) {
            try {
                mD5DigestCalculatingInputStream2.close();
            } catch (AbortedException unused2) {
            } catch (Exception e5) {
                Log log2 = f8208m;
                log2.mo65849b("Unable to cleanly close input stream: " + e5.getMessage(), e5);
            }
            throw th;
        }
    }

    /* renamed from: a */
    private long m63510a(InputStream inputStream) {
        byte[] bArr = new byte[8192];
        inputStream.mark(-1);
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    j += read;
                } else {
                    inputStream.reset();
                    return j;
                }
            } catch (IOException e) {
                throw new AmazonClientException("Could not calculate content length.", e);
            }
        }
    }

    /* renamed from: a */
    private static void m63601a(Request<? extends AmazonWebServiceRequest> request, AccessControlList accessControlList) {
        Permission[] values;
        Set<Grant> grants = accessControlList.getGrants();
        HashMap hashMap = new HashMap();
        for (Grant grant : grants) {
            if (!hashMap.containsKey(grant.m62889b())) {
                hashMap.put(grant.m62889b(), new LinkedList());
            }
            ((Collection) hashMap.get(grant.m62889b())).add(grant.m62890a());
        }
        for (Permission permission : Permission.values()) {
            if (hashMap.containsKey(permission)) {
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (Grantee grantee : (Collection) hashMap.get(permission)) {
                    if (!z) {
                        z = true;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(grantee.getTypeIdentifier());
                    sb.append("=");
                    sb.append("\"");
                    sb.append(grantee.getIdentifier());
                    sb.append("\"");
                }
                request.mo66330a(permission.getHeaderName(), sb.toString());
            }
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public CopyObjectResult mo63479a(String str, String str2, String str3, String str4) throws AmazonClientException, AmazonServiceException {
        return mo63579a(new CopyObjectRequest(str, str2, str3, str4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public CopyObjectResult mo63579a(CopyObjectRequest copyObjectRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(copyObjectRequest.getSourceBucketName(), "The source bucket name must be specified when copying an object");
        ValidationUtils.m61845b(copyObjectRequest.getSourceKey(), "The source object key must be specified when copying an object");
        ValidationUtils.m61845b(copyObjectRequest.getDestinationBucketName(), "The destination bucket name must be specified when copying an object");
        ValidationUtils.m61845b(copyObjectRequest.getDestinationKey(), "The destination object key must be specified when copying an object");
        String destinationKey = copyObjectRequest.getDestinationKey();
        String destinationBucketName = copyObjectRequest.getDestinationBucketName();
        Request a = m63492a(destinationBucketName, destinationKey, (String) copyObjectRequest, HttpMethodName.PUT);
        m63600a(a, copyObjectRequest);
        m63595a(a, copyObjectRequest.getSSEAwsKeyManagementParams());
        m63448e(a);
        try {
            XmlResponsesSaxParser.CopyObjectResultHandler copyObjectResultHandler = (XmlResponsesSaxParser.CopyObjectResultHandler) m63602a(a, new ResponseHeaderHandlerChain(new Unmarshallers.CopyObjectUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new S3VersionHeaderHandler(), new ObjectExpirationHeaderHandler(), new S3RequesterChargedHeaderHandler()), destinationBucketName, destinationKey);
            if (copyObjectResultHandler.m62182f() == null) {
                CopyObjectResult copyObjectResult = new CopyObjectResult();
                copyObjectResult.setETag(copyObjectResultHandler.m62183e());
                copyObjectResult.setLastModifiedDate(copyObjectResultHandler.m62184d());
                copyObjectResult.setVersionId(copyObjectResultHandler.getVersionId());
                copyObjectResult.setSSEAlgorithm(copyObjectResultHandler.getSSEAlgorithm());
                copyObjectResult.setSSECustomerAlgorithm(copyObjectResultHandler.getSSECustomerAlgorithm());
                copyObjectResult.setSSECustomerKeyMd5(copyObjectResultHandler.getSSECustomerKeyMd5());
                copyObjectResult.setExpirationTime(copyObjectResultHandler.getExpirationTime());
                copyObjectResult.setExpirationTimeRuleId(copyObjectResultHandler.getExpirationTimeRuleId());
                copyObjectResult.setRequesterCharged(copyObjectResultHandler.isRequesterCharged());
                return copyObjectResult;
            }
            String f = copyObjectResultHandler.m62182f();
            String h = copyObjectResultHandler.m62180h();
            String i = copyObjectResultHandler.m62179i();
            String g = copyObjectResultHandler.m62181g();
            AmazonS3Exception amazonS3Exception = new AmazonS3Exception(h);
            amazonS3Exception.setErrorCode(f);
            amazonS3Exception.setErrorType(AmazonServiceException.ErrorType.Service);
            amazonS3Exception.setRequestId(i);
            amazonS3Exception.setExtendedRequestId(g);
            amazonS3Exception.setServiceName(a.mo66317g());
            amazonS3Exception.setStatusCode(200);
            throw amazonS3Exception;
        } catch (AmazonS3Exception e) {
            if (e.getStatusCode() == 412) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public CopyPartResult mo63280a(CopyPartRequest copyPartRequest) {
        ValidationUtils.m61845b(copyPartRequest.getSourceBucketName(), "The source bucket name must be specified when copying a part");
        ValidationUtils.m61845b(copyPartRequest.getSourceKey(), "The source object key must be specified when copying a part");
        ValidationUtils.m61845b(copyPartRequest.getDestinationBucketName(), "The destination bucket name must be specified when copying a part");
        ValidationUtils.m61845b(copyPartRequest.getUploadId(), "The upload id must be specified when copying a part");
        ValidationUtils.m61845b(copyPartRequest.getDestinationKey(), "The destination object key must be specified when copying a part");
        ValidationUtils.m61845b(Integer.valueOf(copyPartRequest.getPartNumber()), "The part number must be specified when copying a part");
        String destinationKey = copyPartRequest.getDestinationKey();
        String destinationBucketName = copyPartRequest.getDestinationBucketName();
        Request<?> a = m63492a(destinationBucketName, destinationKey, (String) copyPartRequest, HttpMethodName.PUT);
        m63599a(a, copyPartRequest);
        a.mo66324b("uploadId", copyPartRequest.getUploadId());
        a.mo66324b("partNumber", Integer.toString(copyPartRequest.getPartNumber()));
        m63448e(a);
        try {
            XmlResponsesSaxParser.CopyObjectResultHandler copyObjectResultHandler = (XmlResponsesSaxParser.CopyObjectResultHandler) m63602a(a, new ResponseHeaderHandlerChain(new Unmarshallers.CopyObjectUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new S3VersionHeaderHandler()), destinationBucketName, destinationKey);
            if (copyObjectResultHandler.m62182f() == null) {
                CopyPartResult copyPartResult = new CopyPartResult();
                copyPartResult.setETag(copyObjectResultHandler.m62183e());
                copyPartResult.setPartNumber(copyPartRequest.getPartNumber());
                copyPartResult.setLastModifiedDate(copyObjectResultHandler.m62184d());
                copyPartResult.setVersionId(copyObjectResultHandler.getVersionId());
                copyPartResult.setSSEAlgorithm(copyObjectResultHandler.getSSEAlgorithm());
                copyPartResult.setSSECustomerAlgorithm(copyObjectResultHandler.getSSECustomerAlgorithm());
                copyPartResult.setSSECustomerKeyMd5(copyObjectResultHandler.getSSECustomerKeyMd5());
                return copyPartResult;
            }
            String f = copyObjectResultHandler.m62182f();
            String h = copyObjectResultHandler.m62180h();
            String i = copyObjectResultHandler.m62179i();
            String g = copyObjectResultHandler.m62181g();
            AmazonS3Exception amazonS3Exception = new AmazonS3Exception(h);
            amazonS3Exception.setErrorCode(f);
            amazonS3Exception.setErrorType(AmazonServiceException.ErrorType.Service);
            amazonS3Exception.setRequestId(i);
            amazonS3Exception.setExtendedRequestId(g);
            amazonS3Exception.setServiceName(a.mo66317g());
            amazonS3Exception.setStatusCode(200);
            throw amazonS3Exception;
        } catch (AmazonS3Exception e) {
            if (e.getStatusCode() == 412) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: i */
    public void mo63435i(String str, String str2) throws AmazonClientException, AmazonServiceException {
        mo63392a(new DeleteObjectRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63392a(DeleteObjectRequest deleteObjectRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(deleteObjectRequest, "The delete object request must be specified when deleting an object");
        ValidationUtils.m61845b(deleteObjectRequest.getBucketName(), "The bucket name must be specified when deleting an object");
        ValidationUtils.m61845b(deleteObjectRequest.getKey(), "The key must be specified when deleting an object");
        m63602a(m63492a(deleteObjectRequest.getBucketName(), deleteObjectRequest.getKey(), (String) deleteObjectRequest, HttpMethodName.DELETE), this.f8216o, deleteObjectRequest.getBucketName(), deleteObjectRequest.getKey());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public DeleteObjectsResult mo63566a(DeleteObjectsRequest deleteObjectsRequest) {
        Request<?> a = m63492a(deleteObjectsRequest.m62919a(), (String) null, (String) deleteObjectsRequest, HttpMethodName.POST);
        a.mo66324b("delete", null);
        if (deleteObjectsRequest.m62913b() != null) {
            m63598a(a, deleteObjectsRequest.m62913b());
        }
        m63586a(a, deleteObjectsRequest.m62904e());
        byte[] a2 = new MultiObjectDeleteXmlFactory().m62293a(deleteObjectsRequest);
        a.mo66330a("Content-Length", String.valueOf(a2.length));
        a.mo66330a("Content-Type", Mimetypes.f9033a);
        a.mo66332a(new ByteArrayInputStream(a2));
        try {
            a.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a2)));
            ResponseHeaderHandlerChain responseHeaderHandlerChain = new ResponseHeaderHandlerChain(new Unmarshallers.DeleteObjectsResultUnmarshaller(), new S3RequesterChargedHeaderHandler());
            DeleteObjectsResponse deleteObjectsResponse = (DeleteObjectsResponse) m63602a(a, responseHeaderHandlerChain, deleteObjectsRequest.m62919a(), (String) null);
            if (deleteObjectsResponse.m63324b().isEmpty()) {
                return new DeleteObjectsResult(deleteObjectsResponse.m63326a(), deleteObjectsResponse.isRequesterCharged());
            }
            Map<String, String> b = responseHeaderHandlerChain.m63258b();
            MultiObjectDeleteException multiObjectDeleteException = new MultiObjectDeleteException(deleteObjectsResponse.m63324b(), deleteObjectsResponse.m63326a());
            multiObjectDeleteException.setStatusCode(200);
            multiObjectDeleteException.setRequestId(b.get(Headers.f8296t));
            multiObjectDeleteException.setExtendedRequestId(b.get(Headers.f8297u));
            multiObjectDeleteException.setCloudFrontId(b.get(Headers.f8298v));
            throw multiObjectDeleteException;
        } catch (Exception e) {
            throw new AmazonClientException("Couldn't compute md5 sum", e);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: d */
    public void mo63449d(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException {
        mo63565a(new DeleteVersionRequest(str, str2, str3));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63565a(DeleteVersionRequest deleteVersionRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(deleteVersionRequest, "The delete version request object must be specified when deleting a version");
        String bucketName = deleteVersionRequest.getBucketName();
        String key = deleteVersionRequest.getKey();
        String versionId = deleteVersionRequest.getVersionId();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specified when deleting a version");
        ValidationUtils.m61845b(key, "The key must be specified when deleting a version");
        ValidationUtils.m61845b(versionId, "The version ID must be specified when deleting a version");
        Request<?> a = m63492a(bucketName, key, (String) deleteVersionRequest, HttpMethodName.DELETE);
        if (versionId != null) {
            a.mo66324b("versionId", versionId);
        }
        if (deleteVersionRequest.getMfa() != null) {
            m63598a(a, deleteVersionRequest.getMfa());
        }
        m63602a(a, this.f8216o, bucketName, key);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63516a(SetBucketVersioningConfigurationRequest setBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(setBucketVersioningConfigurationRequest, "The SetBucketVersioningConfigurationRequest object must be specified when setting versioning configuration");
        String a = setBucketVersioningConfigurationRequest.m62432a();
        BucketVersioningConfiguration b = setBucketVersioningConfigurationRequest.m62428b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting versioning configuration");
        ValidationUtils.m61845b(b, "The bucket versioning parameter must be specified when setting versioning configuration");
        if (b.isMfaDeleteEnabled() != null) {
            ValidationUtils.m61845b(setBucketVersioningConfigurationRequest.m62424c(), "The MFA parameter must be specified when changing MFA Delete status in the versioning configuration");
        }
        Request<?> a2 = m63492a(a, (String) null, (String) setBucketVersioningConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("versioning", null);
        if (!(b.isMfaDeleteEnabled() == null || setBucketVersioningConfigurationRequest.m62424c() == null)) {
            m63598a(a2, setBucketVersioningConfigurationRequest.m62424c());
        }
        byte[] a3 = f8209p.m62328a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66332a(new ByteArrayInputStream(a3));
        m63602a(a2, this.f8216o, a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: j */
    public BucketVersioningConfiguration mo63434j(String str) throws AmazonClientException, AmazonServiceException {
        return mo63550a(new GetBucketVersioningConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketVersioningConfiguration mo63550a(GetBucketVersioningConfigurationRequest getBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getBucketVersioningConfigurationRequest, "The request object parameter getBucketVersioningConfigurationRequest must be specified.");
        String bucketName = getBucketVersioningConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when querying versioning configuration");
        Request a = m63492a(bucketName, (String) null, (String) getBucketVersioningConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("versioning", null);
        return (BucketVersioningConfiguration) m63593a(a, new Unmarshallers.BucketVersioningConfigurationUnmarshaller(), bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: r */
    public BucketWebsiteConfiguration mo63414r(String str) throws AmazonClientException, AmazonServiceException {
        return mo63549a(new GetBucketWebsiteConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketWebsiteConfiguration mo63549a(GetBucketWebsiteConfigurationRequest getBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String a = getBucketWebsiteConfigurationRequest.m62899a();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when requesting a bucket's website configuration");
        Request a2 = m63492a(a, (String) null, (String) getBucketWebsiteConfigurationRequest, HttpMethodName.GET);
        a2.mo66324b("website", null);
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        try {
            return (BucketWebsiteConfiguration) m63593a(a2, new Unmarshallers.BucketWebsiteConfigurationUnmarshaller(), a, (String) null);
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == 404) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: k */
    public BucketLifecycleConfiguration mo63432k(String str) {
        return mo63558a(new GetBucketLifecycleConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketLifecycleConfiguration mo63558a(GetBucketLifecycleConfigurationRequest getBucketLifecycleConfigurationRequest) {
        ValidationUtils.m61845b(getBucketLifecycleConfigurationRequest, "The request object pamameter getBucketLifecycleConfigurationRequest must be specified.");
        String bucketName = getBucketLifecycleConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specifed when retrieving the bucket lifecycle configuration.");
        Request a = m63492a(bucketName, (String) null, (String) getBucketLifecycleConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("lifecycle", null);
        try {
            return (BucketLifecycleConfiguration) m63593a(a, new Unmarshallers.BucketLifecycleConfigurationUnmarshaller(), bucketName, (String) null);
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == 404) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63504a(String str, BucketLifecycleConfiguration bucketLifecycleConfiguration) {
        mo63523a(new SetBucketLifecycleConfigurationRequest(str, bucketLifecycleConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63523a(SetBucketLifecycleConfigurationRequest setBucketLifecycleConfigurationRequest) {
        ValidationUtils.m61845b(setBucketLifecycleConfigurationRequest, "The set bucket lifecycle configuration request object must be specified.");
        String a = setBucketLifecycleConfigurationRequest.m62472a();
        BucketLifecycleConfiguration b = setBucketLifecycleConfigurationRequest.m62469b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting bucket lifecycle configuration.");
        ValidationUtils.m61845b(b, "The lifecycle configuration parameter must be specified when setting bucket lifecycle configuration.");
        Request a2 = m63492a(a, (String) null, (String) setBucketLifecycleConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("lifecycle", null);
        byte[] a3 = new BucketConfigurationXmlFactory().m62333a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        try {
            a2.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a3)));
            m63602a(a2, this.f8216o, a, (String) null);
        } catch (Exception e) {
            throw new AmazonClientException("Couldn't compute md5 sum", e);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: l */
    public void mo63430l(String str) {
        mo63574a(new DeleteBucketLifecycleConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63574a(DeleteBucketLifecycleConfigurationRequest deleteBucketLifecycleConfigurationRequest) {
        ValidationUtils.m61845b(deleteBucketLifecycleConfigurationRequest, "The delete bucket lifecycle configuration request object must be specified.");
        String bucketName = deleteBucketLifecycleConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting bucket lifecycle configuration.");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketLifecycleConfigurationRequest, HttpMethodName.DELETE);
        a.mo66324b("lifecycle", null);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: m */
    public BucketCrossOriginConfiguration mo63428m(String str) {
        return mo63560a(new GetBucketCrossOriginConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketCrossOriginConfiguration mo63560a(GetBucketCrossOriginConfigurationRequest getBucketCrossOriginConfigurationRequest) {
        ValidationUtils.m61845b(getBucketCrossOriginConfigurationRequest, "The request object parameter getBucketCrossOriginConfigurationRequest must be specified.");
        String bucketName = getBucketCrossOriginConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specified when retrieving the bucket cross origin configuration.");
        Request a = m63492a(bucketName, (String) null, (String) getBucketCrossOriginConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("cors", null);
        try {
            return (BucketCrossOriginConfiguration) m63593a(a, new Unmarshallers.BucketCrossOriginConfigurationUnmarshaller(), bucketName, (String) null);
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == 404) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63505a(String str, BucketCrossOriginConfiguration bucketCrossOriginConfiguration) {
        mo63525a(new SetBucketCrossOriginConfigurationRequest(str, bucketCrossOriginConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63525a(SetBucketCrossOriginConfigurationRequest setBucketCrossOriginConfigurationRequest) {
        ValidationUtils.m61845b(setBucketCrossOriginConfigurationRequest, "The set bucket cross origin configuration request object must be specified.");
        String a = setBucketCrossOriginConfigurationRequest.m62478a();
        BucketCrossOriginConfiguration b = setBucketCrossOriginConfigurationRequest.m62475b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting bucket cross origin configuration.");
        ValidationUtils.m61845b(b, "The cross origin configuration parameter must be specified when setting bucket cross origin configuration.");
        Request a2 = m63492a(a, (String) null, (String) setBucketCrossOriginConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("cors", null);
        byte[] a3 = new BucketConfigurationXmlFactory().m62335a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        try {
            a2.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a3)));
            m63602a(a2, this.f8216o, a, (String) null);
        } catch (Exception e) {
            throw new AmazonClientException("Couldn't compute md5 sum", e);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: n */
    public void mo63426n(String str) {
        mo63576a(new DeleteBucketCrossOriginConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63576a(DeleteBucketCrossOriginConfigurationRequest deleteBucketCrossOriginConfigurationRequest) {
        ValidationUtils.m61845b(deleteBucketCrossOriginConfigurationRequest, "The delete bucket cross origin configuration request object must be specified.");
        String bucketName = deleteBucketCrossOriginConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting bucket cross origin configuration.");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketCrossOriginConfigurationRequest, HttpMethodName.DELETE);
        a.mo66324b("cors", null);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: o */
    public BucketTaggingConfiguration mo63423o(String str) {
        return mo63551a(new GetBucketTaggingConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketTaggingConfiguration mo63551a(GetBucketTaggingConfigurationRequest getBucketTaggingConfigurationRequest) {
        ValidationUtils.m61845b(getBucketTaggingConfigurationRequest, "The request object parameter getBucketTaggingConfigurationRequest must be specifed.");
        String bucketName = getBucketTaggingConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specified when retrieving the bucket tagging configuration.");
        Request a = m63492a(bucketName, (String) null, (String) getBucketTaggingConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("tagging", null);
        try {
            return (BucketTaggingConfiguration) m63593a(a, new Unmarshallers.BucketTaggingConfigurationUnmarshaller(), bucketName, (String) null);
        } catch (AmazonServiceException e) {
            if (e.getStatusCode() == 404) {
                return null;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63501a(String str, BucketTaggingConfiguration bucketTaggingConfiguration) {
        mo63517a(new SetBucketTaggingConfigurationRequest(str, bucketTaggingConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63517a(SetBucketTaggingConfigurationRequest setBucketTaggingConfigurationRequest) {
        ValidationUtils.m61845b(setBucketTaggingConfigurationRequest, "The set bucket tagging configuration request object must be specified.");
        String a = setBucketTaggingConfigurationRequest.m62438a();
        BucketTaggingConfiguration b = setBucketTaggingConfigurationRequest.m62435b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting bucket tagging configuration.");
        ValidationUtils.m61845b(b, "The tagging configuration parameter must be specified when setting bucket tagging configuration.");
        Request a2 = m63492a(a, (String) null, (String) setBucketTaggingConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("tagging", null);
        byte[] a3 = new BucketConfigurationXmlFactory().m62329a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        try {
            a2.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a3)));
            m63602a(a2, this.f8216o, a, (String) null);
        } catch (Exception e) {
            throw new AmazonClientException("Couldn't compute md5 sum", e);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: p */
    public void mo63420p(String str) {
        mo63569a(new DeleteBucketTaggingConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63569a(DeleteBucketTaggingConfigurationRequest deleteBucketTaggingConfigurationRequest) {
        ValidationUtils.m61845b(deleteBucketTaggingConfigurationRequest, "The delete bucket tagging configuration request object must be specified.");
        String bucketName = deleteBucketTaggingConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting bucket tagging configuration.");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketTaggingConfigurationRequest, HttpMethodName.DELETE);
        a.mo66324b("tagging", null);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63500a(String str, BucketWebsiteConfiguration bucketWebsiteConfiguration) throws AmazonClientException, AmazonServiceException {
        mo63515a(new SetBucketWebsiteConfigurationRequest(str, bucketWebsiteConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63515a(SetBucketWebsiteConfigurationRequest setBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String a = setBucketWebsiteConfigurationRequest.m62423a();
        BucketWebsiteConfiguration b = setBucketWebsiteConfigurationRequest.m62420b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting a bucket's website configuration");
        ValidationUtils.m61845b(b, "The bucket website configuration parameter must be specified when setting a bucket's website configuration");
        if (b.getRedirectAllRequestsTo() == null) {
            ValidationUtils.m61845b(b.getIndexDocumentSuffix(), "The bucket website configuration parameter must specify the index document suffix when setting a bucket's website configuration");
        }
        Request a2 = m63492a(a, (String) null, (String) setBucketWebsiteConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("website", null);
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        byte[] a3 = f8209p.m62327a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66332a(new ByteArrayInputStream(a3));
        m63602a(a2, this.f8216o, a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: s */
    public void mo63412s(String str) throws AmazonClientException, AmazonServiceException {
        mo63568a(new DeleteBucketWebsiteConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63568a(DeleteBucketWebsiteConfigurationRequest deleteBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = deleteBucketWebsiteConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting a bucket's website configuration");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketWebsiteConfigurationRequest, HttpMethodName.DELETE);
        a.mo66324b("website", null);
        a.mo66330a("Content-Type", Mimetypes.f9033a);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63503a(String str, BucketNotificationConfiguration bucketNotificationConfiguration) throws AmazonClientException, AmazonServiceException {
        mo63520a(new SetBucketNotificationConfigurationRequest(str, bucketNotificationConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63520a(SetBucketNotificationConfigurationRequest setBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(setBucketNotificationConfigurationRequest, "The set bucket notification configuration request object must be specified.");
        String d = setBucketNotificationConfigurationRequest.m62451d();
        BucketNotificationConfiguration b = setBucketNotificationConfigurationRequest.m62457b();
        ValidationUtils.m61845b(d, "The bucket name parameter must be specified when setting bucket notification configuration.");
        ValidationUtils.m61845b(b, "The notification configuration parameter must be specified when setting bucket notification configuration.");
        Request a = m63492a(d, (String) null, (String) setBucketNotificationConfigurationRequest, HttpMethodName.PUT);
        a.mo66324b(TransferService.f7606c, null);
        byte[] a2 = f8209p.m62331a(b);
        a.mo66330a("Content-Length", String.valueOf(a2.length));
        a.mo66332a(new ByteArrayInputStream(a2));
        m63602a(a, this.f8216o, d, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: q */
    public BucketNotificationConfiguration mo63417q(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucket name parameter must be specified when querying notification configuration");
        return mo63554a(new GetBucketNotificationConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketNotificationConfiguration mo63554a(GetBucketNotificationConfigurationRequest getBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        String bucketName = getBucketNotificationConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket request must specify a bucket name when querying notification configuration");
        Request a = m63492a(bucketName, (String) null, (String) getBucketNotificationConfigurationRequest, HttpMethodName.GET);
        a.mo66324b(TransferService.f7606c, null);
        return (BucketNotificationConfiguration) m63593a(a, BucketNotificationConfigurationStaxUnmarshaller.m62305a(), bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: i */
    public BucketLoggingConfiguration mo63436i(String str) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucket name parameter must be specified when requesting a bucket's logging status");
        return mo63556a(new GetBucketLoggingConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketLoggingConfiguration mo63556a(GetBucketLoggingConfigurationRequest getBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getBucketLoggingConfigurationRequest, "The bucket logging configuration");
        Request a = m63492a(getBucketLoggingConfigurationRequest.getBucketName(), (String) null, (String) getBucketLoggingConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("logging", null);
        return (BucketLoggingConfiguration) m63593a(a, new Unmarshallers.BucketLoggingConfigurationnmarshaller(), getBucketLoggingConfigurationRequest.getBucketName(), (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63522a(SetBucketLoggingConfigurationRequest setBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(setBucketLoggingConfigurationRequest, "The set bucket logging configuration request object must be specified when enabling server access logging");
        String a = setBucketLoggingConfigurationRequest.m62466a();
        BucketLoggingConfiguration b = setBucketLoggingConfigurationRequest.m62463b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when enabling server access logging");
        ValidationUtils.m61845b(b, "The logging configuration parameter must be specified when enabling server access logging");
        Request a2 = m63492a(a, (String) null, (String) setBucketLoggingConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("logging", null);
        byte[] a3 = f8209p.m62332a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66332a(new ByteArrayInputStream(a3));
        m63602a(a2, this.f8216o, a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: A */
    public BucketAccelerateConfiguration mo63611A(String str) throws AmazonServiceException, AmazonClientException {
        return mo63563a(new GetBucketAccelerateConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketAccelerateConfiguration mo63563a(GetBucketAccelerateConfigurationRequest getBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(getBucketAccelerateConfigurationRequest, "getBucketAccelerateConfigurationRequest must be specified.");
        String bucketName = getBucketAccelerateConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when querying accelerate configuration");
        Request a = m63492a(bucketName, (String) null, (String) getBucketAccelerateConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("accelerate", null);
        return (BucketAccelerateConfiguration) m63593a(a, new Unmarshallers.BucketAccelerateConfigurationUnmarshaller(), bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63506a(String str, BucketAccelerateConfiguration bucketAccelerateConfiguration) throws AmazonServiceException, AmazonClientException {
        mo63528a(new SetBucketAccelerateConfigurationRequest(str, bucketAccelerateConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63528a(SetBucketAccelerateConfigurationRequest setBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(setBucketAccelerateConfigurationRequest, "setBucketAccelerateConfigurationRequest must be specified");
        String a = setBucketAccelerateConfigurationRequest.m62487a();
        BucketAccelerateConfiguration b = setBucketAccelerateConfigurationRequest.m62484b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting accelerate configuration.");
        ValidationUtils.m61845b(b, "The bucket accelerate configuration parameter must be specified.");
        ValidationUtils.m61845b(b.m62962a(), "The status parameter must be specified when updating bucket accelerate configuration.");
        Request a2 = m63492a(a, (String) null, (String) setBucketAccelerateConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("accelerate", null);
        byte[] a3 = f8209p.m62336a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66332a(new ByteArrayInputStream(a3));
        m63602a(a2, this.f8216o, a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: t */
    public BucketPolicy mo63410t(String str) throws AmazonClientException, AmazonServiceException {
        return mo63553a(new GetBucketPolicyRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: j */
    public void mo63433j(String str, String str2) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(str, "The bucket name must be specified when setting a bucket policy");
        ValidationUtils.m61845b(str2, "The policy text must be specified when setting a bucket policy");
        Request a = m63492a(str, (String) null, (String) new GenericBucketRequest(str), HttpMethodName.PUT);
        a.mo66324b("policy", null);
        byte[] d = ServiceUtils.m63241d(str2);
        a.mo66330a("Content-Length", String.valueOf(d.length));
        a.mo66332a(new ByteArrayInputStream(d));
        m63602a(a, this.f8216o, str, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: u */
    public void mo63408u(String str) throws AmazonClientException, AmazonServiceException {
        mo63572a(new DeleteBucketPolicyRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketPolicy mo63553a(GetBucketPolicyRequest getBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(getBucketPolicyRequest, "The request object must be specified when getting a bucket policy");
        String bucketName = getBucketPolicyRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specified when getting a bucket policy");
        Request a = m63492a(bucketName, (String) null, (String) getBucketPolicyRequest, HttpMethodName.GET);
        a.mo66324b("policy", null);
        BucketPolicy bucketPolicy = new BucketPolicy();
        try {
            bucketPolicy.setPolicyText((String) m63602a(a, new S3StringResponseHandler(), bucketName, (String) null));
            return bucketPolicy;
        } catch (AmazonServiceException e) {
            if (e.getErrorCode().equals("NoSuchBucketPolicy")) {
                return bucketPolicy;
            }
            throw e;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63519a(SetBucketPolicyRequest setBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(setBucketPolicyRequest, "The request object must be specified when setting a bucket policy");
        String a = setBucketPolicyRequest.m62450a();
        String b = setBucketPolicyRequest.m62448b();
        ValidationUtils.m61845b(a, "The bucket name must be specified when setting a bucket policy");
        ValidationUtils.m61845b(b, "The policy text must be specified when setting a bucket policy");
        Request a2 = m63492a(a, (String) null, (String) setBucketPolicyRequest, HttpMethodName.PUT);
        a2.mo66324b("policy", null);
        byte[] d = ServiceUtils.m63241d(b);
        a2.mo66330a("Content-Length", String.valueOf(d.length));
        a2.mo66332a(new ByteArrayInputStream(d));
        m63602a(a2, this.f8216o, a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63572a(DeleteBucketPolicyRequest deleteBucketPolicyRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(deleteBucketPolicyRequest, "The request object must be specified when deleting a bucket policy");
        String bucketName = deleteBucketPolicyRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name must be specified when deleting a bucket policy");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketPolicyRequest, HttpMethodName.DELETE);
        a.mo66324b("policy", null);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public URL mo63476a(String str, String str2, Date date) throws AmazonClientException {
        return mo63475a(str, str2, date, HttpMethod.GET);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public URL mo63475a(String str, String str2, Date date, HttpMethod httpMethod) throws AmazonClientException {
        GeneratePresignedUrlRequest generatePresignedUrlRequest = new GeneratePresignedUrlRequest(str, str2, httpMethod);
        generatePresignedUrlRequest.setExpiration(date);
        return mo63564a(generatePresignedUrlRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public URL mo63564a(GeneratePresignedUrlRequest generatePresignedUrlRequest) throws AmazonClientException {
        ValidationUtils.m61845b(generatePresignedUrlRequest, "The request parameter must be specified when generating a pre-signed URL");
        String bucketName = generatePresignedUrlRequest.getBucketName();
        String key = generatePresignedUrlRequest.getKey();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when generating a pre-signed URL");
        ValidationUtils.m61845b(generatePresignedUrlRequest.getMethod(), "The HTTP method request parameter must be specified when generating a pre-signed URL");
        if (generatePresignedUrlRequest.getExpiration() == null) {
            generatePresignedUrlRequest.setExpiration(new Date(System.currentTimeMillis() + 900000));
        }
        Request<?> a = m63492a(bucketName, key, (String) generatePresignedUrlRequest, HttpMethodName.valueOf(generatePresignedUrlRequest.getMethod().toString()));
        m63447e(a, "versionId", generatePresignedUrlRequest.getVersionId());
        if (generatePresignedUrlRequest.isZeroByteContent()) {
            a.mo66332a(new ByteArrayInputStream(new byte[0]));
        }
        for (Map.Entry<String, String> entry : generatePresignedUrlRequest.getRequestParameters().entrySet()) {
            a.mo66324b(entry.getKey(), entry.getValue());
        }
        if (generatePresignedUrlRequest.getContentType() != null) {
            a.mo66330a("Content-Type", generatePresignedUrlRequest.getContentType());
        }
        if (generatePresignedUrlRequest.getContentMd5() != null) {
            a.mo66330a("Content-MD5", generatePresignedUrlRequest.getContentMd5());
        }
        m63594a(a, generatePresignedUrlRequest.getSSECustomerKey());
        m63452d(a, Headers.f8302z, generatePresignedUrlRequest.getSSEAlgorithm());
        m63452d(a, Headers.f8235A, generatePresignedUrlRequest.getKmsCmkId());
        Map<String, String> customQueryParameters = generatePresignedUrlRequest.getCustomQueryParameters();
        if (customQueryParameters != null) {
            for (Map.Entry<String, String> entry2 : customQueryParameters.entrySet()) {
                a.mo66324b(entry2.getKey(), entry2.getValue());
            }
        }
        m63596a(a, generatePresignedUrlRequest.getResponseHeaders());
        Signer a2 = m63590a(a, bucketName, key);
        if (a2 instanceof Presigner) {
            ((Presigner) a2).mo66175a(a, this.f8217r.mo65666a(), generatePresignedUrlRequest.getExpiration());
        } else {
            m63603a(a, generatePresignedUrlRequest.getMethod(), bucketName, key, generatePresignedUrlRequest.getExpiration(), (String) null);
        }
        return ServiceUtils.m63252a(a, true);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(abortMultipartUploadRequest, "The request parameter must be specified when aborting a multipart upload");
        ValidationUtils.m61845b(abortMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when aborting a multipart upload");
        ValidationUtils.m61845b(abortMultipartUploadRequest.getKey(), "The key parameter must be specified when aborting a multipart upload");
        ValidationUtils.m61845b(abortMultipartUploadRequest.getUploadId(), "The upload ID parameter must be specified when aborting a multipart upload");
        String bucketName = abortMultipartUploadRequest.getBucketName();
        String key = abortMultipartUploadRequest.getKey();
        Request a = m63492a(bucketName, key, (String) abortMultipartUploadRequest, HttpMethodName.DELETE);
        a.mo66324b("uploadId", abortMultipartUploadRequest.getUploadId());
        m63586a(a, abortMultipartUploadRequest.isRequesterPays());
        m63602a(a, this.f8216o, bucketName, key);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(completeMultipartUploadRequest, "The request parameter must be specified when completing a multipart upload");
        String bucketName = completeMultipartUploadRequest.getBucketName();
        String key = completeMultipartUploadRequest.getKey();
        String uploadId = completeMultipartUploadRequest.getUploadId();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when completing a multipart upload");
        ValidationUtils.m61845b(key, "The key parameter must be specified when completing a multipart upload");
        ValidationUtils.m61845b(uploadId, "The upload ID parameter must be specified when completing a multipart upload");
        ValidationUtils.m61845b(completeMultipartUploadRequest.getPartETags(), "The part ETags parameter must be specified when completing a multipart upload");
        int i = 0;
        while (true) {
            Request a = m63492a(bucketName, key, (String) completeMultipartUploadRequest, HttpMethodName.POST);
            a.mo66324b("uploadId", uploadId);
            m63586a(a, completeMultipartUploadRequest.isRequesterPays());
            byte[] a2 = RequestXmlFactory.m62285a(completeMultipartUploadRequest.getPartETags());
            a.mo66330a("Content-Type", Mimetypes.f9033a);
            a.mo66330a("Content-Length", String.valueOf(a2.length));
            a.mo66332a(new ByteArrayInputStream(a2));
            XmlResponsesSaxParser.CompleteMultipartUploadHandler completeMultipartUploadHandler = (XmlResponsesSaxParser.CompleteMultipartUploadHandler) m63602a(a, new ResponseHeaderHandlerChain(new Unmarshallers.CompleteMultipartUploadResultUnmarshaller(), new ServerSideEncryptionHeaderHandler(), new ObjectExpirationHeaderHandler(), new S3VersionHeaderHandler(), new S3RequesterChargedHeaderHandler()), bucketName, key);
            if (completeMultipartUploadHandler.m62187d() != null) {
                return completeMultipartUploadHandler.m62187d();
            }
            i++;
            if (!m63604a(completeMultipartUploadRequest, completeMultipartUploadHandler.m62186e(), i)) {
                throw completeMultipartUploadHandler.m62186e();
            }
        }
    }

    /* renamed from: a */
    private boolean m63604a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonS3Exception amazonS3Exception, int i) {
        RetryPolicy k = this.f5872c.m66351k();
        if (k == null || k.m64560a() == null || k == PredefinedRetryPolicies.f7782a) {
            return false;
        }
        return this.f8219v.mo63331a(amazonWebServiceRequest, amazonS3Exception, i);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(initiateMultipartUploadRequest, "The request parameter must be specified when initiating a multipart upload");
        ValidationUtils.m61845b(initiateMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when initiating a multipart upload");
        ValidationUtils.m61845b(initiateMultipartUploadRequest.getKey(), "The key parameter must be specified when initiating a multipart upload");
        Request<?> a = m63492a(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), (String) initiateMultipartUploadRequest, HttpMethodName.POST);
        a.mo66324b("uploads", null);
        if (initiateMultipartUploadRequest.getStorageClass() != null) {
            a.mo66330a(Headers.f8301y, initiateMultipartUploadRequest.getStorageClass().toString());
        }
        if (initiateMultipartUploadRequest.getRedirectLocation() != null) {
            a.mo66330a(Headers.f8262aa, initiateMultipartUploadRequest.getRedirectLocation());
        }
        if (initiateMultipartUploadRequest.getAccessControlList() != null) {
            m63601a((Request<? extends AmazonWebServiceRequest>) a, initiateMultipartUploadRequest.getAccessControlList());
        } else if (initiateMultipartUploadRequest.getCannedACL() != null) {
            a.mo66330a(Headers.f8291o, initiateMultipartUploadRequest.getCannedACL().toString());
        }
        if (initiateMultipartUploadRequest.objectMetadata != null) {
            m63597a(a, initiateMultipartUploadRequest.objectMetadata);
        }
        m63452d(a, Headers.f8275an, m63530a(initiateMultipartUploadRequest.getTagging()));
        m63586a(a, initiateMultipartUploadRequest.isRequesterPays());
        m63594a(a, initiateMultipartUploadRequest.getSSECustomerKey());
        m63595a(a, initiateMultipartUploadRequest.getSSEAwsKeyManagementParams());
        m63448e(a);
        a.mo66332a(new ByteArrayInputStream(new byte[0]));
        return (InitiateMultipartUploadResult) m63602a(a, new ResponseHeaderHandlerChain(new Unmarshallers.InitiateMultipartUploadResultUnmarshaller(), new ServerSideEncryptionHeaderHandler()), initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public MultipartUploadListing mo63538a(ListMultipartUploadsRequest listMultipartUploadsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listMultipartUploadsRequest, "The request parameter must be specified when listing multipart uploads");
        ValidationUtils.m61845b(listMultipartUploadsRequest.m62869a(), "The bucket name parameter must be specified when listing multipart uploads");
        Request a = m63492a(listMultipartUploadsRequest.m62869a(), (String) null, (String) listMultipartUploadsRequest, HttpMethodName.GET);
        a.mo66324b("uploads", null);
        if (listMultipartUploadsRequest.m62863c() != null) {
            a.mo66324b("key-marker", listMultipartUploadsRequest.m62863c());
        }
        if (listMultipartUploadsRequest.m62865b() != null) {
            a.mo66324b("max-uploads", listMultipartUploadsRequest.m62865b().toString());
        }
        if (listMultipartUploadsRequest.m62861d() != null) {
            a.mo66324b("upload-id-marker", listMultipartUploadsRequest.m62861d());
        }
        if (listMultipartUploadsRequest.m62859e() != null) {
            a.mo66324b("delimiter", listMultipartUploadsRequest.m62859e());
        }
        if (listMultipartUploadsRequest.m62857f() != null) {
            a.mo66324b("prefix", listMultipartUploadsRequest.m62857f());
        }
        if (listMultipartUploadsRequest.m62855g() != null) {
            a.mo66324b("encoding-type", listMultipartUploadsRequest.m62855g());
        }
        return (MultipartUploadListing) m63593a(a, new Unmarshallers.ListMultipartUploadsResultUnmarshaller(), listMultipartUploadsRequest.m62869a(), (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public PartListing mo63533a(ListPartsRequest listPartsRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m61845b(listPartsRequest, "The request parameter must be specified when listing parts");
        ValidationUtils.m61845b(listPartsRequest.m62777a(), "The bucket name parameter must be specified when listing parts");
        ValidationUtils.m61845b(listPartsRequest.m62772b(), "The key parameter must be specified when listing parts");
        ValidationUtils.m61845b(listPartsRequest.m62767c(), "The upload ID parameter must be specified when listing parts");
        Request a = m63492a(listPartsRequest.m62777a(), listPartsRequest.m62772b(), (String) listPartsRequest, HttpMethodName.GET);
        a.mo66324b("uploadId", listPartsRequest.m62767c());
        if (listPartsRequest.m62765d() != null) {
            a.mo66324b("max-parts", listPartsRequest.m62765d().toString());
        }
        if (listPartsRequest.m62763e() != null) {
            a.mo66324b("part-number-marker", listPartsRequest.m62763e().toString());
        }
        if (listPartsRequest.m62761f() != null) {
            a.mo66324b("encoding-type", listPartsRequest.m62761f());
        }
        m63586a(a, listPartsRequest.m62759g());
        return (PartListing) m63593a(a, new Unmarshallers.ListPartsResultUnmarshaller(), listPartsRequest.m62777a(), listPartsRequest.m62772b());
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3, com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public UploadPartResult mo63275a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException {
        ProgressReportingInputStream progressReportingInputStream;
        ValidationUtils.m61845b(uploadPartRequest, "The request parameter must be specified when uploading a part");
        String bucketName = uploadPartRequest.getBucketName();
        String key = uploadPartRequest.getKey();
        String uploadId = uploadPartRequest.getUploadId();
        int partNumber = uploadPartRequest.getPartNumber();
        long partSize = uploadPartRequest.getPartSize();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when uploading a part");
        ValidationUtils.m61845b(key, "The key parameter must be specified when uploading a part");
        ValidationUtils.m61845b(uploadId, "The upload ID parameter must be specified when uploading a part");
        ValidationUtils.m61845b(Integer.valueOf(partNumber), "The part number parameter must be specified when uploading a part");
        ValidationUtils.m61845b(Long.valueOf(partSize), "The part size parameter must be specified when uploading a part");
        Request a = m63492a(bucketName, key, (String) uploadPartRequest, HttpMethodName.PUT);
        a.mo66324b("uploadId", uploadId);
        a.mo66324b("partNumber", Integer.toString(partNumber));
        ObjectMetadata objectMetadata = uploadPartRequest.getObjectMetadata();
        if (objectMetadata != null) {
            m63597a(a, objectMetadata);
        }
        m63452d(a, "Content-MD5", uploadPartRequest.getMd5Digest());
        a.mo66330a("Content-Length", Long.toString(partSize));
        m63586a(a, uploadPartRequest.isRequesterPays());
        m63594a(a, uploadPartRequest.getSSECustomerKey());
        if (uploadPartRequest.getInputStream() != null) {
            progressReportingInputStream = uploadPartRequest.getInputStream();
        } else if (uploadPartRequest.getFile() != null) {
            try {
                progressReportingInputStream = new InputSubstream(new RepeatableFileInputStream(uploadPartRequest.getFile()), uploadPartRequest.getFileOffset(), partSize, true);
            } catch (FileNotFoundException e) {
                throw new IllegalArgumentException("The specified file doesn't exist", e);
            }
        } else {
            throw new IllegalArgumentException("A File or InputStream must be specified when uploading part");
        }
        MD5DigestCalculatingInputStream mD5DigestCalculatingInputStream = null;
        if (uploadPartRequest.getMd5Digest() == null && !ServiceUtils.m63254a(uploadPartRequest, this.f8213i)) {
            mD5DigestCalculatingInputStream = new MD5DigestCalculatingInputStream(progressReportingInputStream);
            progressReportingInputStream = mD5DigestCalculatingInputStream;
        }
        ProgressListenerCallbackExecutor a2 = ProgressListenerCallbackExecutor.m66033a(uploadPartRequest.getGeneralProgressListener());
        if (a2 != null) {
            ProgressReportingInputStream progressReportingInputStream2 = new ProgressReportingInputStream(progressReportingInputStream, a2);
            progressReportingInputStream2.m66024a(this.f8218s);
            m63584a(a2, 1024);
            progressReportingInputStream = progressReportingInputStream2;
        }
        try {
            try {
                a.mo66332a(progressReportingInputStream);
                ObjectMetadata objectMetadata2 = (ObjectMetadata) m63602a(a, new S3MetadataResponseHandler(), bucketName, key);
                if (objectMetadata2 != null && mD5DigestCalculatingInputStream != null && !ServiceUtils.m63250a(objectMetadata2, this.f8213i) && !Arrays.equals(mD5DigestCalculatingInputStream.m63319a(), BinaryUtils.m61972a(objectMetadata2.getETag()))) {
                    throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
                }
                m63584a(a2, 2048);
                UploadPartResult uploadPartResult = new UploadPartResult();
                uploadPartResult.m62405a(objectMetadata2.getETag());
                uploadPartResult.m62406a(partNumber);
                uploadPartResult.setSSEAlgorithm(objectMetadata2.getSSEAlgorithm());
                uploadPartResult.setSSECustomerAlgorithm(objectMetadata2.getSSECustomerAlgorithm());
                uploadPartResult.setSSECustomerKeyMd5(objectMetadata2.getSSECustomerKeyMd5());
                uploadPartResult.setRequesterCharged(objectMetadata2.isRequesterCharged());
                return uploadPartResult;
            } catch (AmazonClientException e2) {
                m63584a(a2, 4096);
                throw e2;
            }
        } finally {
            if (progressReportingInputStream != null) {
                try {
                    progressReportingInputStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: b */
    public S3ResponseMetadata mo63471b(AmazonWebServiceRequest amazonWebServiceRequest) {
        return (S3ResponseMetadata) this.f5873d.m66006a(amazonWebServiceRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63529a(RestoreObjectRequest restoreObjectRequest) throws AmazonServiceException {
        String a = restoreObjectRequest.m62560a();
        String b = restoreObjectRequest.m62556b();
        String c = restoreObjectRequest.m62552c();
        int d = restoreObjectRequest.m62550d();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when copying a glacier object");
        ValidationUtils.m61845b(b, "The key parameter must be specified when copying a glacier object");
        if (d != -1) {
            Request a2 = m63492a(a, b, (String) restoreObjectRequest, HttpMethodName.POST);
            a2.mo66324b("restore", null);
            if (c != null) {
                a2.mo66324b("versionId", c);
            }
            m63586a(a2, restoreObjectRequest.m62548e());
            byte[] a3 = RequestXmlFactory.m62286a(restoreObjectRequest);
            a2.mo66330a("Content-Length", String.valueOf(a3.length));
            a2.mo66330a("Content-Type", Mimetypes.f9033a);
            a2.mo66332a(new ByteArrayInputStream(a3));
            try {
                a2.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a3)));
                m63602a(a2, this.f8216o, a, b);
            } catch (Exception e) {
                throw new AmazonClientException("Couldn't compute md5 sum", e);
            }
        } else {
            throw new IllegalArgumentException("The expiration in days parameter must be specified when copying a glacier object");
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63493a(String str, String str2, int i) throws AmazonServiceException {
        mo63529a(new RestoreObjectRequest(str, str2, i));
    }

    /* renamed from: a */
    private void m63584a(ProgressListenerCallbackExecutor progressListenerCallbackExecutor, int i) {
        if (progressListenerCallbackExecutor != null) {
            ProgressEvent progressEvent = new ProgressEvent(0L);
            progressEvent.m66038a(i);
            progressListenerCallbackExecutor.m66034a(progressEvent);
        }
    }

    /* renamed from: a */
    private AccessControlList m63477a(String str, String str2, String str3, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request a = m63492a(str, str2, (String) amazonWebServiceRequest, HttpMethodName.GET);
        a.mo66324b("acl", null);
        if (str3 != null) {
            a.mo66324b("versionId", str3);
        }
        m63586a(a, z);
        return (AccessControlList) m63593a(a, new Unmarshallers.AccessControlListUnmarshaller(), str, str2);
    }

    /* renamed from: a */
    private void m63480a(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request a = m63492a(str, str2, (String) amazonWebServiceRequest, HttpMethodName.PUT);
        a.mo66324b("acl", null);
        a.mo66330a(Headers.f8291o, cannedAccessControlList.toString());
        if (str3 != null) {
            a.mo66324b("versionId", str3);
        }
        m63586a(a, z);
        m63602a(a, this.f8216o, str, str2);
    }

    /* renamed from: a */
    private void m63483a(String str, String str2, String str3, AccessControlList accessControlList, boolean z, AmazonWebServiceRequest amazonWebServiceRequest) {
        if (amazonWebServiceRequest == null) {
            amazonWebServiceRequest = new GenericBucketRequest(str);
        }
        Request a = m63492a(str, str2, (String) amazonWebServiceRequest, HttpMethodName.PUT);
        a.mo66324b("acl", null);
        if (str3 != null) {
            a.mo66324b("versionId", str3);
        }
        m63586a(a, z);
        byte[] a2 = new AclXmlFactory().m62362a(accessControlList);
        a.mo66330a("Content-Type", Mimetypes.f9033a);
        a.mo66330a("Content-Length", String.valueOf(a2.length));
        a.mo66332a(new ByteArrayInputStream(a2));
        m63602a(a, this.f8216o, str, str2);
    }

    /* renamed from: a */
    protected Signer m63590a(Request<?> request, String str, String str2) {
        String str3;
        Signer b = m66424b(this.f8213i.m63368e() ? this.f5871b : request.mo66318f());
        if (!m63418q()) {
            if ((b instanceof AWSS3V4Signer) && m63460c(request)) {
                String str4 = this.f8214j == null ? f8212u.get(str) : this.f8214j;
                if (str4 != null) {
                    m63589a(request, str, str2, RuntimeHttpUtils.m61910a(RegionUtils.m64569b(str4).m64595b("s3"), this.f5872c));
                    AWSS3V4Signer aWSS3V4Signer = (AWSS3V4Signer) b;
                    m63580a(aWSS3V4Signer, str4);
                    return aWSS3V4Signer;
                } else if (request.mo66336a() instanceof GeneratePresignedUrlRequest) {
                    return m63459c(request, str, str2);
                }
            }
            if (m66408n() == null) {
                str3 = this.f8214j == null ? f8212u.get(str) : this.f8214j;
            } else {
                str3 = m66408n();
            }
            if (str3 != null) {
                AWSS3V4Signer aWSS3V4Signer2 = new AWSS3V4Signer();
                m63580a(aWSS3V4Signer2, str3);
                return aWSS3V4Signer2;
            }
        }
        return b instanceof S3Signer ? m63459c(request, str, str2) : b;
    }

    /* renamed from: a */
    private void m63580a(AWSS3V4Signer aWSS3V4Signer, String str) {
        aWSS3V4Signer.mo66154a(m66409m());
        aWSS3V4Signer.mo66168b(str);
    }

    /* renamed from: q */
    private boolean m63418q() {
        return (this.f5872c == null || this.f5872c.m66341q() == null) ? false : true;
    }

    /* renamed from: c */
    private boolean m63460c(Request<?> request) {
        return m63455c(request.mo66318f()) && m63415r() == null;
    }

    /* renamed from: r */
    private String m63415r() {
        String n = m66408n();
        return n == null ? this.f8214j : n;
    }

    /* renamed from: c */
    private boolean m63455c(URI uri) {
        return uri.getHost().endsWith(Constants.f8349b);
    }

    @Deprecated
    /* renamed from: c */
    private S3Signer m63459c(Request<?> request, String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        if (str != null) {
            str3 = str + "/";
        } else {
            str3 = "";
        }
        sb.append(str3);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return new S3Signer(request.mo66319e().toString(), sb.toString());
    }

    /* renamed from: a */
    protected <T> void m63603a(Request<T> request, HttpMethod httpMethod, String str, String str2, Date date, String str3) {
        String str4;
        m63453d(request);
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        String str5 = "";
        if (str != null) {
            str4 = str + "/";
        } else {
            str4 = str5;
        }
        sb.append(str4);
        if (str2 == null) {
            str2 = str5;
        }
        sb.append(str2);
        if (str3 != null) {
            str5 = "?" + str3;
        }
        sb.append(str5);
        String replaceAll = sb.toString().replaceAll("(?<=/)/", "%2F");
        AWSCredentials a = this.f8217r.mo65666a();
        AmazonWebServiceRequest a2 = request.mo66336a();
        if (!(a2 == null || a2.getRequestCredentials() == null)) {
            a = a2.getRequestCredentials();
        }
        new S3QueryStringSigner(httpMethod.toString(), replaceAll, date).mo63263a((Request<?>) request, a);
        if (request.mo66326b().containsKey(Headers.f8300x)) {
            request.mo66324b(Headers.f8300x, request.mo66326b().get(Headers.f8300x));
            request.mo66326b().remove(Headers.f8300x);
        }
    }

    /* renamed from: d */
    private <T> void m63453d(Request<T> request) {
        if (this.f5874e != null) {
            for (RequestHandler2 requestHandler2 : this.f5874e) {
                requestHandler2.mo66010a((Request<?>) request);
            }
        }
    }

    /* renamed from: a */
    private URI m63474a(URI uri, String str) {
        try {
            return new URI(uri.getScheme() + "://" + str + "." + uri.getAuthority());
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid bucket name: " + str, e);
        }
    }

    /* renamed from: a */
    protected static void m63597a(Request<?> request, ObjectMetadata objectMetadata) {
        Map<String, Object> rawMetadata = objectMetadata.getRawMetadata();
        if (rawMetadata.get(Headers.f8235A) == null || ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION.equals(rawMetadata.get(Headers.f8302z))) {
            if (rawMetadata != null) {
                for (Map.Entry<String, Object> entry : rawMetadata.entrySet()) {
                    request.mo66330a(entry.getKey(), entry.getValue().toString());
                }
            }
            Date httpExpiresDate = objectMetadata.getHttpExpiresDate();
            if (httpExpiresDate != null) {
                request.mo66330a("Expires", DateUtils.m61951b(httpExpiresDate));
            }
            Map<String, String> userMetadata = objectMetadata.getUserMetadata();
            if (userMetadata != null) {
                for (Map.Entry<String, String> entry2 : userMetadata.entrySet()) {
                    String key = entry2.getKey();
                    String value = entry2.getValue();
                    if (key != null) {
                        key = key.trim();
                    }
                    if (value != null) {
                        value = value.trim();
                    }
                    if (!Headers.f8275an.equals(key)) {
                        request.mo66330a(Headers.f8293q + key, value);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("If you specify a KMS key id for server side encryption, you must also set the SSEAlgorithm to ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION");
    }

    /* renamed from: a */
    private void m63598a(Request<?> request, MultiFactorAuthentication multiFactorAuthentication) {
        if (multiFactorAuthentication != null) {
            String uri = request.mo66318f().toString();
            if (uri.startsWith("http://")) {
                request.mo66329a(URI.create(uri.replace("http://", "https://")));
                f8208m.mo65847c("Overriding current endpoint to use HTTPS as required by S3 for requests containing an MFA header");
            }
            request.mo66330a(Headers.f8295s, multiFactorAuthentication.m62735a() + ConstantUtils.PLACEHOLDER_STR_ONE + multiFactorAuthentication.m62733b());
        }
    }

    /* renamed from: a */
    private void m63600a(Request<? extends AmazonWebServiceRequest> request, CopyObjectRequest copyObjectRequest) {
        String str = "/" + copyObjectRequest.getSourceBucketName() + "/" + copyObjectRequest.getSourceKey();
        if (copyObjectRequest.getSourceVersionId() != null) {
            str = str + "?versionId=" + copyObjectRequest.getSourceVersionId();
        }
        request.mo66330a("x-amz-copy-source", str);
        m63588a(request, Headers.f8247M, copyObjectRequest.getModifiedSinceConstraint());
        m63588a(request, Headers.f8246L, copyObjectRequest.getUnmodifiedSinceConstraint());
        m63587a(request, Headers.f8244J, copyObjectRequest.getMatchingETagConstraints());
        m63587a(request, Headers.f8245K, copyObjectRequest.getNonmatchingETagConstraints());
        if (copyObjectRequest.getAccessControlList() != null) {
            m63601a(request, copyObjectRequest.getAccessControlList());
        } else if (copyObjectRequest.getCannedAccessControlList() != null) {
            request.mo66330a(Headers.f8291o, copyObjectRequest.getCannedAccessControlList().toString());
        }
        if (copyObjectRequest.getStorageClass() != null) {
            request.mo66330a(Headers.f8301y, copyObjectRequest.getStorageClass());
        }
        if (copyObjectRequest.getRedirectLocation() != null) {
            request.mo66330a(Headers.f8262aa, copyObjectRequest.getRedirectLocation());
        }
        m63586a(request, copyObjectRequest.isRequesterPays());
        ObjectMetadata newObjectMetadata = copyObjectRequest.getNewObjectMetadata();
        if (newObjectMetadata != null) {
            request.mo66330a(Headers.f8299w, "REPLACE");
            m63597a(request, newObjectMetadata);
        }
        m63470b(request, copyObjectRequest.getSourceSSECustomerKey());
        m63594a(request, copyObjectRequest.getDestinationSSECustomerKey());
    }

    /* renamed from: a */
    private void m63599a(Request<?> request, CopyPartRequest copyPartRequest) {
        String str = "/" + copyPartRequest.getSourceBucketName() + "/" + copyPartRequest.getSourceKey();
        if (copyPartRequest.getSourceVersionId() != null) {
            str = str + "?versionId=" + copyPartRequest.getSourceVersionId();
        }
        request.mo66330a("x-amz-copy-source", str);
        m63588a(request, Headers.f8247M, copyPartRequest.getModifiedSinceConstraint());
        m63588a(request, Headers.f8246L, copyPartRequest.getUnmodifiedSinceConstraint());
        m63587a(request, Headers.f8244J, copyPartRequest.getMatchingETagConstraints());
        m63587a(request, Headers.f8245K, copyPartRequest.getNonmatchingETagConstraints());
        if (!(copyPartRequest.getFirstByte() == null || copyPartRequest.getLastByte() == null)) {
            request.mo66330a(Headers.f8249O, BytesRange.PREFIX + copyPartRequest.getFirstByte() + C16737c.f52603s + copyPartRequest.getLastByte());
        }
        m63470b(request, copyPartRequest.getSourceSSECustomerKey());
        m63594a(request, copyPartRequest.getDestinationSSECustomerKey());
    }

    /* renamed from: a */
    private static void m63594a(Request<?> request, SSECustomerKey sSECustomerKey) {
        if (sSECustomerKey != null) {
            m63452d(request, Headers.f8236B, sSECustomerKey.m62493b());
            m63452d(request, Headers.f8237C, sSECustomerKey.m62495a());
            m63452d(request, Headers.f8238D, sSECustomerKey.m62491c());
            if (sSECustomerKey.m62495a() != null && sSECustomerKey.m62491c() == null) {
                request.mo66330a(Headers.f8238D, Md5Utils.m61919b(Base64.decode(sSECustomerKey.m62495a())));
            }
        }
    }

    /* renamed from: b */
    private static void m63470b(Request<?> request, SSECustomerKey sSECustomerKey) {
        if (sSECustomerKey != null) {
            m63452d(request, Headers.f8239E, sSECustomerKey.m62493b());
            m63452d(request, Headers.f8240F, sSECustomerKey.m62495a());
            m63452d(request, Headers.f8241G, sSECustomerKey.m62491c());
            if (sSECustomerKey.m62495a() != null && sSECustomerKey.m62491c() == null) {
                request.mo66330a(Headers.f8241G, Md5Utils.m61919b(Base64.decode(sSECustomerKey.m62495a())));
            }
        }
    }

    /* renamed from: a */
    private static void m63595a(Request<?> request, SSEAwsKeyManagementParams sSEAwsKeyManagementParams) {
        if (sSEAwsKeyManagementParams != null) {
            m63452d(request, Headers.f8302z, sSEAwsKeyManagementParams.getEncryption());
            m63452d(request, Headers.f8235A, sSEAwsKeyManagementParams.getAwsKmsKeyId());
        }
    }

    /* renamed from: a */
    private void m63592a(Request<?> request, Integer num) {
        if (num != null) {
            request.mo66324b("partNumber", num.toString());
        }
    }

    /* renamed from: d */
    private static void m63452d(Request<?> request, String str, String str2) {
        if (str2 != null) {
            request.mo66330a(str, str2);
        }
    }

    /* renamed from: a */
    private static void m63591a(Request<?> request, String str, Integer num) {
        if (num != null) {
            m63447e(request, str, num.toString());
        }
    }

    /* renamed from: e */
    private static void m63447e(Request<?> request, String str, String str2) {
        if (str2 != null) {
            request.mo66324b(str, str2);
        }
    }

    /* renamed from: a */
    private static void m63588a(Request<?> request, String str, Date date) {
        if (date != null) {
            request.mo66330a(str, ServiceUtils.m63243b(date));
        }
    }

    /* renamed from: a */
    private static void m63587a(Request<?> request, String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            request.mo66330a(str, ServiceUtils.m63245a(list));
        }
    }

    /* renamed from: a */
    private static void m63596a(Request<?> request, ResponseHeaderOverrides responseHeaderOverrides) {
        if (responseHeaderOverrides != null) {
            if (responseHeaderOverrides.m62572d() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8773d, responseHeaderOverrides.m62572d());
            }
            if (responseHeaderOverrides.m62570e() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8774e, responseHeaderOverrides.m62570e());
            }
            if (responseHeaderOverrides.m62568f() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8775f, responseHeaderOverrides.m62568f());
            }
            if (responseHeaderOverrides.m62576b() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8771b, responseHeaderOverrides.m62576b());
            }
            if (responseHeaderOverrides.m62578a() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8770a, responseHeaderOverrides.m62578a());
            }
            if (responseHeaderOverrides.m62574c() != null) {
                request.mo66324b(ResponseHeaderOverrides.f8772c, responseHeaderOverrides.m62574c());
            }
        }
    }

    /* renamed from: s */
    public String m63411s(String str, String str2) {
        try {
            return mo63413r(str, str2).toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: r */
    public URL mo63413r(String str, String str2) {
        DefaultRequest defaultRequest = new DefaultRequest(Constants.f8356i);
        m63469b(defaultRequest, str, str2);
        return ServiceUtils.m63253a(defaultRequest);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: h_ */
    public com.amazonaws.services.p092s3.model.Region mo63437h_() {
        String authority = this.f5871b.getAuthority();
        if (Constants.f8349b.equals(authority)) {
            return com.amazonaws.services.p092s3.model.Region.US_Standard;
        }
        Matcher matcher = com.amazonaws.services.p092s3.model.Region.S3_REGIONAL_ENDPOINT_PATTERN.matcher(authority);
        if (matcher.matches()) {
            return com.amazonaws.services.p092s3.model.Region.fromValue(matcher.group(1));
        }
        throw new IllegalStateException("S3 client with invalid S3 endpoint configured");
    }

    /* renamed from: a */
    protected <X extends AmazonWebServiceRequest> Request<X> m63492a(String str, String str2, X x, HttpMethodName httpMethodName) {
        return m63491a(str, str2, (String) x, httpMethodName, (URI) null);
    }

    /* renamed from: a */
    protected <X extends AmazonWebServiceRequest> Request<X> m63491a(String str, String str2, X x, HttpMethodName httpMethodName, URI uri) {
        DefaultRequest defaultRequest = new DefaultRequest(x, Constants.f8356i);
        if (this.f8213i.m63368e() && !(defaultRequest.mo66336a() instanceof S3AccelerateUnsupported)) {
            if (this.f8213i.m63366g()) {
                uri = RuntimeHttpUtils.m61910a(Constants.f8352e, this.f5872c);
            } else {
                uri = RuntimeHttpUtils.m61910a(Constants.f8351d, this.f5872c);
            }
        }
        defaultRequest.mo66334a(httpMethodName);
        m63589a(defaultRequest, str, str2, uri);
        return defaultRequest;
    }

    /* renamed from: a */
    private <X, Y extends AmazonWebServiceRequest> X m63593a(Request<Y> request, Unmarshaller<X, InputStream> unmarshaller, String str, String str2) {
        return (X) m63602a(request, new S3XmlResponseHandler(unmarshaller), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amazonaws.AmazonWebServiceClient
    /* renamed from: a */
    public final ExecutionContext mo63605a(AmazonWebServiceRequest amazonWebServiceRequest) {
        return new S3ExecutionContext(this.f5874e, m66420d_(amazonWebServiceRequest) || m66417g(), this);
    }

    /* renamed from: a */
    private <X, Y extends AmazonWebServiceRequest> X m63602a(Request<Y> request, HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler, String str, String str2) {
        AmazonWebServiceRequest a = request.mo66336a();
        ExecutionContext a2 = mo63605a(a);
        AWSRequestMetrics c = a2.m65979c();
        request.mo66333a(c);
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            try {
                request.mo66335a(this.f5875f);
                if (!request.mo66326b().containsKey("Content-Type")) {
                    request.mo66330a("Content-Type", "application/octet-stream");
                }
                if (str != null && !(request.mo66336a() instanceof CreateBucketRequest) && m63460c((Request<?>) request)) {
                    m63609C(str);
                }
                AWSCredentials a3 = this.f8217r.mo65666a();
                if (a.getRequestCredentials() != null) {
                    a3 = a.getRequestCredentials();
                }
                a2.mo63271a(m63590a((Request<?>) request, str, str2));
                a2.m65982a(a3);
                response = this.f5873d.m65998a((Request<?>) request, (HttpResponseHandler) httpResponseHandler, (HttpResponseHandler<AmazonServiceException>) this.f8215n, a2);
                return (X) response.m66306a();
            } catch (AmazonS3Exception e) {
                if (e.getStatusCode() == 301 && e.getAdditionalDetails() != null) {
                    String str3 = e.getAdditionalDetails().get(Headers.f8271aj);
                    f8212u.put(str, str3);
                    e.setErrorMessage("The bucket is in this region: " + str3 + ". Please use this region to retry the request");
                }
                throw e;
            }
        } finally {
            m66436a(c, (Request<?>) request, response);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: v */
    public void mo63407v(String str) {
        m63512a(new SetRequestPaymentConfigurationRequest(str, new RequestPaymentConfiguration(RequestPaymentConfiguration.Payer.Requester)));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: w */
    public void mo63406w(String str) {
        m63512a(new SetRequestPaymentConfigurationRequest(str, new RequestPaymentConfiguration(RequestPaymentConfiguration.Payer.BucketOwner)));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: x */
    public boolean mo63405x(String str) {
        return m63545a(new GetRequestPaymentConfigurationRequest(str)).m62580a() == RequestPaymentConfiguration.Payer.Requester;
    }

    /* renamed from: a */
    private void m63512a(SetRequestPaymentConfigurationRequest setRequestPaymentConfigurationRequest) {
        String b = setRequestPaymentConfigurationRequest.m62411b();
        RequestPaymentConfiguration a = setRequestPaymentConfigurationRequest.m62414a();
        ValidationUtils.m61845b(b, "The bucket name parameter must be specified while setting the Requester Pays.");
        ValidationUtils.m61845b(a, "The request payment configuration parameter must be specified when setting the Requester Pays.");
        Request a2 = m63492a(b, (String) null, (String) setRequestPaymentConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("requestPayment", null);
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        byte[] a3 = f8210q.m62287a(a);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66332a(new ByteArrayInputStream(a3));
        m63602a(a2, this.f8216o, b, (String) null);
    }

    /* renamed from: a */
    private RequestPaymentConfiguration m63545a(GetRequestPaymentConfigurationRequest getRequestPaymentConfigurationRequest) {
        String bucketName = getRequestPaymentConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified while getting the Request Payment Configuration.");
        Request a = m63492a(bucketName, (String) null, (String) getRequestPaymentConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("requestPayment", null);
        a.mo66330a("Content-Type", Mimetypes.f9033a);
        return (RequestPaymentConfiguration) m63593a(a, new Unmarshallers.RequestPaymentConfigurationUnmarshaller(), bucketName, (String) null);
    }

    /* renamed from: e */
    private void m63448e(Request<?> request) {
        request.mo66330a("Content-Length", String.valueOf(0));
    }

    /* renamed from: b */
    private ByteArrayInputStream m63468b(InputStream inputStream) {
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
            } catch (IOException e) {
                throw new AmazonClientException("Failed to read from inputstream", e);
            }
        }
        if (inputStream.read() == -1) {
            inputStream.close();
            return new ByteArrayInputStream(bArr, 0, i2);
        }
        throw new AmazonClientException("Input stream exceeds 256k buffer.");
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63502a(String str, BucketReplicationConfiguration bucketReplicationConfiguration) throws AmazonServiceException, AmazonClientException {
        mo63518a(new SetBucketReplicationConfigurationRequest(str, bucketReplicationConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63518a(SetBucketReplicationConfigurationRequest setBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(setBucketReplicationConfigurationRequest, "The set bucket replication configuration request object must be specified.");
        String a = setBucketReplicationConfigurationRequest.m62444a();
        BucketReplicationConfiguration b = setBucketReplicationConfigurationRequest.m62441b();
        ValidationUtils.m61845b(a, "The bucket name parameter must be specified when setting replication configuration.");
        ValidationUtils.m61845b(b, "The replication configuration parameter must be specified when setting replication configuration.");
        Request a2 = m63492a(a, (String) null, (String) setBucketReplicationConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("replication", null);
        byte[] a3 = f8209p.m62330a(b);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        try {
            a2.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(a3)));
            m63602a(a2, this.f8216o, a, (String) null);
        } catch (Exception e) {
            throw new AmazonClientException("Not able to compute MD5 of the replication rule configuration. Exception Message : " + e.getMessage(), e);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: y */
    public BucketReplicationConfiguration mo63404y(String str) throws AmazonServiceException, AmazonClientException {
        return mo63552a(new GetBucketReplicationConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public BucketReplicationConfiguration mo63552a(GetBucketReplicationConfigurationRequest getBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(getBucketReplicationConfigurationRequest, "The bucket request parameter must be specified when retrieving replication configuration");
        String bucketName = getBucketReplicationConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket request must specify a bucket name when retrieving replication configuration");
        Request a = m63492a(bucketName, (String) null, (String) getBucketReplicationConfigurationRequest, HttpMethodName.GET);
        a.mo66324b("replication", null);
        return (BucketReplicationConfiguration) m63593a(a, new Unmarshallers.BucketReplicationConfigurationUnmarshaller(), bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: z */
    public void mo63403z(String str) throws AmazonServiceException, AmazonClientException {
        mo63571a(new DeleteBucketReplicationConfigurationRequest(str));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public void mo63571a(DeleteBucketReplicationConfigurationRequest deleteBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        String bucketName = deleteBucketReplicationConfigurationRequest.getBucketName();
        ValidationUtils.m61845b(bucketName, "The bucket name parameter must be specified when deleting replication configuration");
        Request a = m63492a(bucketName, (String) null, (String) deleteBucketReplicationConfigurationRequest, HttpMethodName.DELETE);
        a.mo66324b("replication", null);
        m63602a(a, this.f8216o, bucketName, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: l */
    public DeleteBucketMetricsConfigurationResult mo63429l(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63573a(new DeleteBucketMetricsConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public DeleteBucketMetricsConfigurationResult mo63573a(DeleteBucketMetricsConfigurationRequest deleteBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(deleteBucketMetricsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(deleteBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(deleteBucketMetricsConfigurationRequest.getId(), "Metrics Id");
        Request a3 = m63492a(a, (String) null, (String) deleteBucketMetricsConfigurationRequest, HttpMethodName.DELETE);
        a3.mo66324b("metrics", null);
        a3.mo66324b("id", a2);
        return (DeleteBucketMetricsConfigurationResult) m63593a(a3, new Unmarshallers.DeleteBucketMetricsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: m */
    public GetBucketMetricsConfigurationResult mo63427m(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63555a(new GetBucketMetricsConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public GetBucketMetricsConfigurationResult mo63555a(GetBucketMetricsConfigurationRequest getBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(getBucketMetricsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(getBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(getBucketMetricsConfigurationRequest.getId(), "Metrics Id");
        Request a3 = m63492a(a, (String) null, (String) getBucketMetricsConfigurationRequest, HttpMethodName.GET);
        a3.mo66324b("metrics", null);
        a3.mo66324b("id", a2);
        return (GetBucketMetricsConfigurationResult) m63593a(a3, new Unmarshallers.GetBucketMetricsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketMetricsConfigurationResult mo63494a(String str, MetricsConfiguration metricsConfiguration) throws AmazonServiceException, AmazonClientException {
        return mo63521a(new SetBucketMetricsConfigurationRequest(str, metricsConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketMetricsConfigurationResult mo63521a(SetBucketMetricsConfigurationRequest setBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        new SetBucketMetricsConfigurationRequest();
        ValidationUtils.m61845b(setBucketMetricsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(setBucketMetricsConfigurationRequest.getBucketName(), "BucketName");
        MetricsConfiguration metricsConfiguration = (MetricsConfiguration) ValidationUtils.m61850a(setBucketMetricsConfigurationRequest.getMetricsConfiguration(), "Metrics Configuration");
        Request a2 = m63492a(a, (String) null, (String) setBucketMetricsConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("metrics", null);
        a2.mo66324b("id", (String) ValidationUtils.m61850a(metricsConfiguration.getId(), "Metrics Id"));
        byte[] a3 = f8209p.m62321a(metricsConfiguration);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        return (SetBucketMetricsConfigurationResult) m63593a(a2, new Unmarshallers.SetBucketMetricsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ListBucketMetricsConfigurationsResult mo63540a(ListBucketMetricsConfigurationsRequest listBucketMetricsConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(listBucketMetricsConfigurationsRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(listBucketMetricsConfigurationsRequest.getBucketName(), "BucketName");
        Request a2 = m63492a(a, (String) null, (String) listBucketMetricsConfigurationsRequest, HttpMethodName.GET);
        a2.mo66324b("metrics", null);
        m63447e(a2, "continuation-token", listBucketMetricsConfigurationsRequest.getContinuationToken());
        return (ListBucketMetricsConfigurationsResult) m63593a(a2, new Unmarshallers.ListBucketMetricsConfigurationsUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: n */
    public DeleteBucketAnalyticsConfigurationResult mo63425n(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63577a(new DeleteBucketAnalyticsConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public DeleteBucketAnalyticsConfigurationResult mo63577a(DeleteBucketAnalyticsConfigurationRequest deleteBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(deleteBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(deleteBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(deleteBucketAnalyticsConfigurationRequest.getId(), "Analytics Id");
        Request a3 = m63492a(a, (String) null, (String) deleteBucketAnalyticsConfigurationRequest, HttpMethodName.DELETE);
        a3.mo66324b("analytics", null);
        a3.mo66324b("id", a2);
        return (DeleteBucketAnalyticsConfigurationResult) m63593a(a3, new Unmarshallers.DeleteBucketAnalyticsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: o */
    public GetBucketAnalyticsConfigurationResult mo63422o(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63561a(new GetBucketAnalyticsConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public GetBucketAnalyticsConfigurationResult mo63561a(GetBucketAnalyticsConfigurationRequest getBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(getBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(getBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(getBucketAnalyticsConfigurationRequest.getId(), "Analytics Id");
        Request a3 = m63492a(a, (String) null, (String) getBucketAnalyticsConfigurationRequest, HttpMethodName.GET);
        a3.mo66324b("analytics", null);
        a3.mo66324b("id", a2);
        return (GetBucketAnalyticsConfigurationResult) m63593a(a3, new Unmarshallers.GetBucketAnalyticsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketAnalyticsConfigurationResult mo63496a(String str, AnalyticsConfiguration analyticsConfiguration) throws AmazonServiceException, AmazonClientException {
        return mo63526a(new SetBucketAnalyticsConfigurationRequest(str, analyticsConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketAnalyticsConfigurationResult mo63526a(SetBucketAnalyticsConfigurationRequest setBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(setBucketAnalyticsConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(setBucketAnalyticsConfigurationRequest.getBucketName(), "BucketName");
        AnalyticsConfiguration analyticsConfiguration = (AnalyticsConfiguration) ValidationUtils.m61850a(setBucketAnalyticsConfigurationRequest.getAnalyticsConfiguration(), "Analytics Configuration");
        Request a2 = m63492a(a, (String) null, (String) setBucketAnalyticsConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("analytics", null);
        a2.mo66324b("id", (String) ValidationUtils.m61850a(analyticsConfiguration.getId(), "Analytics Id"));
        byte[] a3 = f8209p.m62323a(analyticsConfiguration);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        return (SetBucketAnalyticsConfigurationResult) m63593a(a2, new Unmarshallers.SetBucketAnalyticsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ListBucketAnalyticsConfigurationsResult mo63542a(ListBucketAnalyticsConfigurationsRequest listBucketAnalyticsConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(listBucketAnalyticsConfigurationsRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(listBucketAnalyticsConfigurationsRequest.getBucketName(), "BucketName");
        Request a2 = m63492a(a, (String) null, (String) listBucketAnalyticsConfigurationsRequest, HttpMethodName.GET);
        a2.mo66324b("analytics", null);
        m63447e(a2, "continuation-token", listBucketAnalyticsConfigurationsRequest.getContinuationToken());
        return (ListBucketAnalyticsConfigurationsResult) m63593a(a2, new Unmarshallers.ListBucketAnalyticsConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: p */
    public DeleteBucketInventoryConfigurationResult mo63419p(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63575a(new DeleteBucketInventoryConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public DeleteBucketInventoryConfigurationResult mo63575a(DeleteBucketInventoryConfigurationRequest deleteBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(deleteBucketInventoryConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(deleteBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(deleteBucketInventoryConfigurationRequest.getId(), "Inventory id");
        Request a3 = m63492a(a, (String) null, (String) deleteBucketInventoryConfigurationRequest, HttpMethodName.DELETE);
        a3.mo66324b("inventory", null);
        a3.mo66324b("id", a2);
        return (DeleteBucketInventoryConfigurationResult) m63593a(a3, new Unmarshallers.DeleteBucketInventoryConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: q */
    public GetBucketInventoryConfigurationResult mo63416q(String str, String str2) throws AmazonServiceException, AmazonClientException {
        return mo63559a(new GetBucketInventoryConfigurationRequest(str, str2));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public GetBucketInventoryConfigurationResult mo63559a(GetBucketInventoryConfigurationRequest getBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(getBucketInventoryConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(getBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(getBucketInventoryConfigurationRequest.getId(), "Inventory id");
        Request a3 = m63492a(a, (String) null, (String) getBucketInventoryConfigurationRequest, HttpMethodName.GET);
        a3.mo66324b("inventory", null);
        a3.mo66324b("id", a2);
        return (GetBucketInventoryConfigurationResult) m63593a(a3, new Unmarshallers.GetBucketInventoryConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketInventoryConfigurationResult mo63495a(String str, InventoryConfiguration inventoryConfiguration) throws AmazonServiceException, AmazonClientException {
        return mo63524a(new SetBucketInventoryConfigurationRequest(str, inventoryConfiguration));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetBucketInventoryConfigurationResult mo63524a(SetBucketInventoryConfigurationRequest setBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(setBucketInventoryConfigurationRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(setBucketInventoryConfigurationRequest.getBucketName(), "BucketName");
        InventoryConfiguration inventoryConfiguration = (InventoryConfiguration) ValidationUtils.m61850a(setBucketInventoryConfigurationRequest.getInventoryConfiguration(), "InventoryConfiguration");
        Request a2 = m63492a(a, (String) null, (String) setBucketInventoryConfigurationRequest, HttpMethodName.PUT);
        a2.mo66324b("inventory", null);
        a2.mo66324b("id", (String) ValidationUtils.m61850a(inventoryConfiguration.getId(), "Inventory id"));
        byte[] a3 = f8209p.m62322a(inventoryConfiguration);
        a2.mo66330a("Content-Length", String.valueOf(a3.length));
        a2.mo66330a("Content-Type", Mimetypes.f9033a);
        a2.mo66332a(new ByteArrayInputStream(a3));
        return (SetBucketInventoryConfigurationResult) m63593a(a2, new Unmarshallers.SetBucketInventoryConfigurationUnmarshaller(), a, (String) null);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public ListBucketInventoryConfigurationsResult mo63541a(ListBucketInventoryConfigurationsRequest listBucketInventoryConfigurationsRequest) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(listBucketInventoryConfigurationsRequest, "The request cannot be null");
        String a = ValidationUtils.m61849a(listBucketInventoryConfigurationsRequest.getBucketName(), "BucketName");
        Request a2 = m63492a(a, (String) null, (String) listBucketInventoryConfigurationsRequest, HttpMethodName.GET);
        a2.mo66324b("inventory", null);
        m63447e(a2, "continuation-token", listBucketInventoryConfigurationsRequest.getContinuationToken());
        return (ListBucketInventoryConfigurationsResult) m63593a(a2, new Unmarshallers.ListBucketInventoryConfigurationsUnmarshaller(), a, (String) null);
    }

    /* renamed from: a */
    private String m63530a(ObjectTagging objectTagging) {
        if (objectTagging == null || objectTagging.getTagSet() == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Tag> it2 = objectTagging.getTagSet().iterator();
        while (it2.hasNext()) {
            Tag next = it2.next();
            sb.append(S3HttpUtils.m63268a(next.getKey(), false));
            sb.append('=');
            sb.append(S3HttpUtils.m63268a(next.getValue(), false));
            if (it2.hasNext()) {
                sb.append(C2773a.f5664b);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private void m63585a(Request<?> request, byte[] bArr, String str, boolean z) {
        request.mo66332a(new ByteArrayInputStream(bArr));
        request.mo66330a("Content-Length", Integer.toString(bArr.length));
        request.mo66330a("Content-Type", str);
        if (z) {
            try {
                request.mo66330a("Content-MD5", BinaryUtils.m61967b(Md5Utils.m61922a(bArr)));
            } catch (Exception e) {
                throw new AmazonClientException("Couldn't compute md5 sum", e);
            }
        }
    }

    /* renamed from: a */
    protected static void m63586a(Request<?> request, boolean z) {
        if (z) {
            request.mo66330a(Headers.f8267af, Constants.f8371x);
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: h */
    public String mo63438h(String str, String str2) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(str, "Bucket name must be provided");
        ValidationUtils.m61845b(str2, "Object key must be provided");
        try {
            return IOUtils.toString(mo63441g(str, str2).getObjectContent());
        } catch (IOException unused) {
            throw new AmazonClientException("Error streaming content from S3 during download");
        }
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public GetObjectTaggingResult mo63546a(GetObjectTaggingRequest getObjectTaggingRequest) {
        ValidationUtils.m61845b(getObjectTaggingRequest, "The request parameter must be specified when getting the object tags");
        String a = ValidationUtils.m61849a(getObjectTaggingRequest.getBucketName(), "BucketName");
        String str = (String) ValidationUtils.m61850a(getObjectTaggingRequest.getKey(), "Key");
        Request a2 = m63492a(a, str, (String) getObjectTaggingRequest, HttpMethodName.GET);
        a2.mo66324b("tagging", null);
        m63447e(a2, "versionId", getObjectTaggingRequest.getVersionId());
        return (GetObjectTaggingResult) m63602a(a2, new ResponseHeaderHandlerChain(new Unmarshallers.GetObjectTaggingResponseUnmarshaller(), new GetObjectTaggingResponseHeaderHandler()), a, str);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public SetObjectTaggingResult mo63513a(SetObjectTaggingRequest setObjectTaggingRequest) {
        ValidationUtils.m61845b(setObjectTaggingRequest, "The request parameter must be specified setting the object tags");
        String a = ValidationUtils.m61849a(setObjectTaggingRequest.getBucketName(), "BucketName");
        String str = (String) ValidationUtils.m61850a(setObjectTaggingRequest.getKey(), "Key");
        Request<?> a2 = m63492a(a, str, (String) setObjectTaggingRequest, HttpMethodName.PUT);
        a2.mo66324b("tagging", null);
        m63447e(a2, "versionId", setObjectTaggingRequest.getVersionId());
        m63585a(a2, new ObjectTaggingXmlFactory().m62291a((ObjectTagging) ValidationUtils.m61850a(setObjectTaggingRequest.getTagging(), "ObjectTagging")), Mimetypes.f9033a, true);
        return (SetObjectTaggingResult) m63602a(a2, new ResponseHeaderHandlerChain(new Unmarshallers.SetObjectTaggingResponseUnmarshaller(), new SetObjectTaggingResponseHeaderHandler()), a, str);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: a */
    public DeleteObjectTaggingResult mo63567a(DeleteObjectTaggingRequest deleteObjectTaggingRequest) {
        ValidationUtils.m61845b(deleteObjectTaggingRequest, "The request parameter must be specified when delete the object tags");
        String a = ValidationUtils.m61849a(deleteObjectTaggingRequest.getBucketName(), "BucketName");
        String a2 = ValidationUtils.m61849a(deleteObjectTaggingRequest.getKey(), "Key");
        Request a3 = m63492a(a, a2, (String) deleteObjectTaggingRequest, HttpMethodName.DELETE);
        a3.mo66324b("tagging", null);
        m63447e(a3, "versionId", deleteObjectTaggingRequest.getVersionId());
        return (DeleteObjectTaggingResult) m63602a(a3, new ResponseHeaderHandlerChain(new Unmarshallers.DeleteObjectTaggingResponseUnmarshaller(), new DeleteObjectTaggingHeaderHandler()), a, a2);
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: c */
    public PutObjectResult mo63456c(String str, String str2, String str3) throws AmazonServiceException, AmazonClientException {
        ValidationUtils.m61845b(str, "Bucket name must be provided");
        ValidationUtils.m61845b(str2, "Object key must be provided");
        ValidationUtils.m61845b(str3, "String content must be provided");
        byte[] bytes = str3.getBytes(StringUtils.f9201a);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType("text/plain");
        objectMetadata.setContentLength(bytes.length);
        return mo63276a(new PutObjectRequest(str, str2, byteArrayInputStream, objectMetadata));
    }

    @Override // com.amazonaws.services.p092s3.AmazonS3
    /* renamed from: d */
    public String mo63454d() {
        String authority = this.f5871b.getAuthority();
        if (Constants.f8349b.equals(authority)) {
            return "us-east-1";
        }
        Matcher matcher = com.amazonaws.services.p092s3.model.Region.S3_REGIONAL_ENDPOINT_PATTERN.matcher(authority);
        try {
            matcher.matches();
            return RegionUtils.m64569b(matcher.group(1)).m64600a();
        } catch (Exception e) {
            throw new IllegalStateException("No valid region has been specified. Unable to return region name", e);
        }
    }

    /* renamed from: C */
    private String m63609C(String str) {
        String str2 = f8212u.get(str);
        if (str2 == null) {
            if (f8208m.mo65855a()) {
                Log log = f8208m;
                log.mo65850b("Bucket region cache doesn't have an entry for " + str + ". Trying to get bucket region from Amazon S3.");
            }
            str2 = m63608D(str);
            if (str2 != null) {
                f8212u.put(str, str2);
            }
        }
        if (f8208m.mo65855a()) {
            Log log2 = f8208m;
            log2.mo65850b("Region for " + str + " is " + str2);
        }
        return str2;
    }

    /* renamed from: D */
    private String m63608D(String str) {
        String str2 = null;
        try {
            str2 = ((HeadBucketResult) m63602a(m63491a(str, (String) null, (String) new HeadBucketRequest(str), HttpMethodName.HEAD, new URI("https://s3-us-west-1.amazonaws.com")), new HeadBucketResultHandler(), str, (String) null)).m62886a();
        } catch (AmazonS3Exception e) {
            if (e.getAdditionalDetails() != null) {
                str2 = e.getAdditionalDetails().get(Headers.f8271aj);
            }
        } catch (URISyntaxException unused) {
            f8208m.mo65844d("Error while creating URI");
        }
        if (str2 == null && f8208m.mo65855a()) {
            Log log = f8208m;
            log.mo65850b("Not able to derive region of the " + str + " from the HEAD Bucket requests.");
        }
        return str2;
    }

    /* renamed from: b */
    public void m63469b(Request<?> request, String str, String str2) {
        m63589a(request, str, str2, (URI) null);
    }

    /* renamed from: a */
    public void m63589a(Request<?> request, String str, String str2, URI uri) {
        if (uri == null) {
            uri = this.f5871b;
        }
        if (m63462b(uri, str)) {
            Log log = f8208m;
            log.mo65850b("Using virtual style addressing. Endpoint = " + uri);
            request.mo66329a(m63474a(uri, str));
            request.mo66331a(m63607E(str2));
        } else {
            Log log2 = f8208m;
            log2.mo65850b("Using path style addressing. Endpoint = " + uri);
            request.mo66329a(uri);
            if (str != null) {
                request.mo66331a(m63409t(str, str2));
            }
        }
        Log log3 = f8208m;
        log3.mo65850b("Key: " + str2 + "; Request: " + request);
    }

    /* renamed from: b */
    private boolean m63462b(URI uri, String str) {
        return !this.f8213i.m63371c() && BucketNameUtils.isDNSBucketName(str) && !m63610B(uri.getHost());
    }

    /* renamed from: E */
    private String m63607E(String str) {
        if (str == null || !str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    /* renamed from: t */
    private String m63409t(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: B */
    static boolean m63610B(String str) {
        if (str == null) {
            return false;
        }
        String[] split = str.split("\\.");
        if (split.length != 4) {
            return false;
        }
        for (String str2 : split) {
            try {
                int parseInt = Integer.parseInt(str2);
                if (parseInt >= 0 && parseInt <= 255) {
                }
            } catch (NumberFormatException unused) {
            }
            return false;
        }
        return true;
    }
}
