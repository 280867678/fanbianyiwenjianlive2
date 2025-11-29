package com.amazonaws.services.p010s3;

import com.amazonaws.AbortedException;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.services.p010s3.internal.BucketNameUtils;
import com.amazonaws.services.p010s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.AccessControlList;
import com.amazonaws.services.p010s3.model.AmazonS3Exception;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p010s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.p010s3.model.GetObjectRequest;
import com.amazonaws.services.p010s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.amazonaws.services.p010s3.model.ObjectMetadata;
import com.amazonaws.services.p010s3.model.ObjectTagging;
import com.amazonaws.services.p010s3.model.Permission;
import com.amazonaws.services.p010s3.model.PutObjectRequest;
import com.amazonaws.services.p010s3.model.S3Object;
import com.amazonaws.services.p010s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.p010s3.model.Tag;
import com.amazonaws.services.p010s3.model.UploadPartRequest;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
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
import p067e.p068a.AmazonWebServiceClient;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.DefaultRequest;
import p067e.p068a.Request;
import p067e.p068a.Response;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.AWSCredentialsProvider;
import p067e.p068a.p069j.DefaultAWSCredentialsProviderChain;
import p067e.p068a.p069j.Signer;
import p067e.p068a.p069j.SignerFactory;
import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListenerCallbackExecutor;
import p067e.p068a.p070k.ProgressReportingInputStream;
import p067e.p068a.p071l.HandlerChainFactory;
import p067e.p068a.p072m.ExecutionContext;
import p067e.p068a.p072m.HttpClient;
import p067e.p068a.p072m.HttpResponseHandler;
import p067e.p068a.p072m.UrlHttpClient;
import p067e.p068a.p073n.StaticCredentialsProvider;
import p067e.p068a.p075o.Log;
import p067e.p068a.p087s.Region;
import p067e.p068a.p087s.RegionUtils;
import p067e.p068a.p088t.PredefinedRetryPolicies;
import p067e.p068a.p088t.RetryPolicy;
import p067e.p068a.p089u.p090a.AmazonS3;
import p067e.p068a.p089u.p090a.S3ClientOptions;
import p067e.p068a.p089u.p090a.p091d.AWSS3V4Signer;
import p067e.p068a.p089u.p090a.p091d.CompleteMultipartUploadRetryCondition;
import p067e.p068a.p089u.p090a.p091d.DigestValidationInputStream;
import p067e.p068a.p089u.p090a.p091d.InputSubstream;
import p067e.p068a.p089u.p090a.p091d.MD5DigestCalculatingInputStream;
import p067e.p068a.p089u.p090a.p091d.ObjectExpirationHeaderHandler;
import p067e.p068a.p089u.p090a.p091d.RepeatableFileInputStream;
import p067e.p068a.p089u.p090a.p091d.ResponseHeaderHandlerChain;
import p067e.p068a.p089u.p090a.p091d.S3ErrorResponseHandler;
import p067e.p068a.p089u.p090a.p091d.S3ExecutionContext;
import p067e.p068a.p089u.p090a.p091d.S3HttpUtils;
import p067e.p068a.p089u.p090a.p091d.S3MetadataResponseHandler;
import p067e.p068a.p089u.p090a.p091d.S3ObjectResponseHandler;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedHeaderHandler;
import p067e.p068a.p089u.p090a.p091d.S3Signer;
import p067e.p068a.p089u.p090a.p091d.S3VersionHeaderHandler;
import p067e.p068a.p089u.p090a.p091d.S3XmlResponseHandler;
import p067e.p068a.p089u.p090a.p091d.ServerSideEncryptionHeaderHandler;
import p067e.p068a.p089u.p090a.p091d.ServiceUtils;
import p067e.p068a.p089u.p090a.p092e.S3ServiceMetric;
import p067e.p068a.p089u.p090a.p093f.Grant;
import p067e.p068a.p089u.p090a.p093f.Grantee;
import p067e.p068a.p089u.p090a.p093f.HeadBucketRequest;
import p067e.p068a.p089u.p090a.p093f.HeadBucketResult;
import p067e.p068a.p089u.p090a.p093f.InitiateMultipartUploadResult;
import p067e.p068a.p089u.p090a.p093f.PutObjectResult;
import p067e.p068a.p089u.p090a.p093f.ResponseHeaderOverrides;
import p067e.p068a.p089u.p090a.p093f.S3ObjectInputStream;
import p067e.p068a.p089u.p090a.p093f.SSECustomerKey;
import p067e.p068a.p089u.p090a.p093f.UploadPartResult;
import p067e.p068a.p089u.p090a.p093f.p094r.BucketConfigurationXmlFactory;
import p067e.p068a.p089u.p090a.p093f.p094r.C3948h;
import p067e.p068a.p089u.p090a.p093f.p094r.HeadBucketResultHandler;
import p067e.p068a.p089u.p090a.p093f.p094r.RequestPaymentConfigurationXmlFactory;
import p067e.p068a.p089u.p090a.p093f.p094r.RequestXmlFactory;
import p067e.p068a.p089u.p090a.p093f.p094r.Unmarshallers;
import p067e.p068a.p089u.p090a.p093f.p094r.XmlResponsesSaxParser;
import p067e.p068a.p089u.p090a.p095g.Mimetypes;
import p067e.p068a.p097w.AwsHostNameUtils;
import p067e.p068a.p097w.BinaryUtils;
import p067e.p068a.p097w.DateUtils;
import p067e.p068a.p097w.LengthCheckInputStream;
import p067e.p068a.p097w.Md5Utils;
import p067e.p068a.p097w.RuntimeHttpUtils;
import p067e.p068a.p097w.ServiceClientHolderInputStream;
import p067e.p068a.p097w.ValidationUtils;

/* renamed from: com.amazonaws.services.s3.AmazonS3Client */
/* loaded from: classes.dex */
public class AmazonS3Client extends AmazonWebServiceClient implements AmazonS3 {

    /* renamed from: p */
    public static Log f294p = LogFactory.m21444a(AmazonS3Client.class);

    /* renamed from: q */
    public static final Map<String, String> f295q = Collections.synchronizedMap(new LinkedHashMap<String, String>(300, 1.1f, true) { // from class: com.amazonaws.services.s3.AmazonS3Client.1
        public static final long serialVersionUID = 23453;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 300;
        }
    });

    /* renamed from: i */
    public final S3ErrorResponseHandler f296i;

    /* renamed from: j */
    public final S3XmlResponseHandler<Void> f297j;

    /* renamed from: k */
    public S3ClientOptions f298k;

    /* renamed from: l */
    public final AWSCredentialsProvider f299l;

    /* renamed from: m */
    public volatile String f300m;

    /* renamed from: n */
    public int f301n;

    /* renamed from: o */
    public final CompleteMultipartUploadRetryCondition f302o;

    static {
        AwsSdkMetrics.addAll(Arrays.asList(S3ServiceMetric.m10575a()));
        SignerFactory.m10898a("S3SignerType", S3Signer.class);
        SignerFactory.m10898a("AWSS3V4SignerType", AWSS3V4Signer.class);
        new BucketConfigurationXmlFactory();
        new RequestPaymentConfigurationXmlFactory();
    }

    @Deprecated
    public AmazonS3Client() {
        this(new DefaultAWSCredentialsProviderChain());
    }

    /* renamed from: c */
    public static void m21383c(Request<?> fVar, String str, String str2) {
        if (str2 != null) {
            fVar.mo10976b(str, str2);
        }
    }

    /* renamed from: f */
    public static boolean m21379f(String str) {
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

    /* renamed from: a */
    public final void m21397a(Region aVar, ClientConfiguration dVar) {
        if (this.f299l == null) {
            throw new IllegalArgumentException("Credentials cannot be null. Credentials is required to sign the request");
        } else if (aVar != null) {
            this.f11725c = dVar;
            this.f11730h = "s3";
            mo10629a("s3.amazonaws.com");
            mo10631a(aVar);
            HandlerChainFactory bVar = new HandlerChainFactory();
            this.f11727e.addAll(bVar.m10879b("/com/amazonaws/services/s3/request.handlers"));
            this.f11727e.addAll(bVar.m10881a("/com/amazonaws/services/s3/request.handler2s"));
            Log cVar = f294p;
            cVar.mo10792a("initialized with endpoint = " + this.f11723a);
        } else {
            throw new IllegalArgumentException("Region cannot be null. Region is required to sign the request");
        }
    }

    /* renamed from: b */
    public Signer m21388b(Request<?> fVar, String str, String str2) {
        String str3;
        Signer a = m11016a(this.f298k.m10628a() ? this.f11723a : fVar.mo10968i());
        if (!m21376k()) {
            if ((a instanceof AWSS3V4Signer) && m21389b(fVar)) {
                String str4 = this.f300m == null ? f295q.get(str) : this.f300m;
                if (str4 != null) {
                    m21402a(fVar, str, str2, RuntimeHttpUtils.m10467a(RegionUtils.m10651a(str4).m10668a("s3"), this.f11725c));
                    AWSS3V4Signer aVar = (AWSS3V4Signer) a;
                    m21396a(aVar, str4);
                    return aVar;
                } else if (fVar.mo10973d() instanceof GeneratePresignedUrlRequest) {
                    return m21403a(fVar, str, str2);
                }
            }
            if (m11010e() == null) {
                str3 = this.f300m == null ? f295q.get(str) : this.f300m;
            } else {
                str3 = m11010e();
            }
            if (str3 != null) {
                AWSS3V4Signer aVar2 = new AWSS3V4Signer();
                m21396a(aVar2, str3);
                return aVar2;
            }
        }
        return a instanceof S3Signer ? m21403a(fVar, str, str2) : a;
    }

    /* renamed from: d */
    public final String m21381d(String str) {
        String str2 = null;
        try {
            str2 = ((HeadBucketResult) m21406a(m21392a(str, null, new HeadBucketRequest(str), HttpMethodName.HEAD, new URI("https://s3-us-west-1.amazonaws.com")), new HeadBucketResultHandler(), str, (String) null)).m10569a();
        } catch (AmazonS3Exception e) {
            if (e.getAdditionalDetails() != null) {
                str2 = e.getAdditionalDetails().get("x-amz-bucket-region");
            }
        } catch (URISyntaxException unused) {
            f294p.mo10786c("Error while creating URI");
        }
        if (str2 == null && f294p.mo10793a()) {
            Log cVar = f294p;
            cVar.mo10792a("Not able to derive region of the " + str + " from the HEAD Bucket requests.");
        }
        return str2;
    }

    /* renamed from: e */
    public final String m21380e(String str) {
        if (str == null || !str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    /* renamed from: i */
    public final String m21378i() {
        String e = m11010e();
        return e == null ? this.f300m : e;
    }

    @Deprecated
    /* renamed from: j */
    public final void m21377j() {
        mo10629a("s3.amazonaws.com");
        this.f11730h = "s3";
        HandlerChainFactory bVar = new HandlerChainFactory();
        this.f11727e.addAll(bVar.m10879b("/com/amazonaws/services/s3/request.handlers"));
        this.f11727e.addAll(bVar.m10881a("/com/amazonaws/services/s3/request.handler2s"));
    }

    /* renamed from: k */
    public final boolean m21376k() {
        ClientConfiguration dVar = this.f11725c;
        return (dVar == null || dVar.m10993e() == null) ? false : true;
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider dVar) {
        this(dVar, new ClientConfiguration());
    }

    /* renamed from: c */
    public final void m21384c(Request<?> fVar) {
        fVar.mo10976b("Content-Length", String.valueOf(0));
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider dVar, ClientConfiguration dVar2) {
        this(dVar, dVar2, new UrlHttpClient(dVar2));
    }

    /* renamed from: c */
    public final String m21382c(String str) {
        String str2 = f295q.get(str);
        if (str2 == null) {
            if (f294p.mo10793a()) {
                Log cVar = f294p;
                cVar.mo10792a("Bucket region cache doesn't have an entry for " + str + ". Trying to get bucket region from Amazon S3.");
            }
            str2 = m21381d(str);
            if (str2 != null) {
                f295q.put(str, str2);
            }
        }
        if (f294p.mo10793a()) {
            Log cVar2 = f294p;
            cVar2.mo10792a("Region for " + str + " is " + str2);
        }
        return str2;
    }

    @Deprecated
    public AmazonS3Client(AWSCredentialsProvider dVar, ClientConfiguration dVar2, HttpClient cVar) {
        super(dVar2, cVar);
        this.f296i = new S3ErrorResponseHandler();
        this.f297j = new S3XmlResponseHandler<>(null);
        this.f298k = new S3ClientOptions();
        this.f301n = 1024;
        this.f302o = new CompleteMultipartUploadRetryCondition();
        this.f299l = dVar;
        m21377j();
    }

    public AmazonS3Client(AWSCredentials cVar, Region aVar, ClientConfiguration dVar) {
        this(cVar, aVar, dVar, new UrlHttpClient(dVar));
    }

    @Override // p067e.p068a.AmazonWebServiceClient, p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public void mo10629a(String str) {
        if (!str.endsWith("s3-accelerate.amazonaws.com")) {
            super.mo10629a(str);
            if (!str.endsWith("s3.amazonaws.com")) {
                this.f300m = AwsHostNameUtils.m10510a(this.f11723a.getHost(), "s3");
                return;
            }
            return;
        }
        throw new IllegalStateException("To enable accelerate mode, please use AmazonS3Client.setS3ClientOptions(S3ClientOptions.builder().setAccelerateModeEnabled(true).build());");
    }

    public AmazonS3Client(AWSCredentials cVar, Region aVar, ClientConfiguration dVar, HttpClient cVar2) {
        this(new StaticCredentialsProvider(cVar), aVar, dVar, cVar2);
    }

    public AmazonS3Client(AWSCredentialsProvider dVar, Region aVar, ClientConfiguration dVar2, HttpClient cVar) {
        super(dVar2, cVar);
        this.f296i = new S3ErrorResponseHandler();
        this.f297j = new S3XmlResponseHandler<>(null);
        this.f298k = new S3ClientOptions();
        this.f301n = 1024;
        this.f302o = new CompleteMultipartUploadRetryCondition();
        this.f299l = dVar;
        m21397a(aVar, dVar2);
    }

    @Override // p067e.p068a.AmazonWebServiceClient, p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public void mo10631a(Region aVar) {
        super.mo10631a(aVar);
        this.f300m = aVar.m10663d();
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public void mo10630a(S3ClientOptions bVar) {
        this.f298k = new S3ClientOptions(bVar);
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public S3Object mo10635a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException {
        ProgressReportingInputStream dVar;
        FilterInputStream filterInputStream;
        ValidationUtils.m10447a(getObjectRequest, "The GetObjectRequest parameter must be specified when requesting an object");
        ValidationUtils.m10447a(getObjectRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object");
        ValidationUtils.m10447a(getObjectRequest.getKey(), "The key parameter must be specified when requesting an object");
        Request a = m21393a(getObjectRequest.getBucketName(), getObjectRequest.getKey(), (String) getObjectRequest, HttpMethodName.GET);
        if (getObjectRequest.getVersionId() != null) {
            a.mo10981a("versionId", getObjectRequest.getVersionId());
        }
        long[] range = getObjectRequest.getRange();
        if (range != null) {
            String str = "bytes=" + Long.toString(range[0]) + "-";
            if (range[1] >= 0) {
                str = str + Long.toString(range[1]);
            }
            a.mo10976b("Range", str);
        }
        m21399a(a, getObjectRequest.isRequesterPays());
        m21405a(a, getObjectRequest.getResponseHeaders());
        m21401a(a, "If-Modified-Since", getObjectRequest.getModifiedSinceConstraint());
        m21401a(a, COSRequestHeaderKey.IF_UNMODIFIED_SINCE, getObjectRequest.getUnmodifiedSinceConstraint());
        m21400a(a, COSRequestHeaderKey.IF_MATCH, getObjectRequest.getMatchingETagConstraints());
        m21400a(a, "If-None-Match", getObjectRequest.getNonmatchingETagConstraints());
        m21404a(a, getObjectRequest.getSSECustomerKey());
        ProgressListenerCallbackExecutor a2 = ProgressListenerCallbackExecutor.m10888a(getObjectRequest.getGeneralProgressListener());
        try {
            S3Object s3Object = (S3Object) m21406a(a, new S3ObjectResponseHandler(), getObjectRequest.getBucketName(), getObjectRequest.getKey());
            s3Object.setBucketName(getObjectRequest.getBucketName());
            s3Object.setKey(getObjectRequest.getKey());
            FilterInputStream lVar = new ServiceClientHolderInputStream(s3Object.getObjectContent(), this);
            if (a2 != null) {
                ProgressReportingInputStream dVar2 = new ProgressReportingInputStream(lVar, a2);
                dVar2.m10885a(true);
                dVar2.m10884b(this.f301n);
                m21398a(a2, 2);
                dVar = dVar2;
            } else {
                dVar = lVar;
            }
            if (ServiceUtils.m10609a(getObjectRequest, this.f298k) || ServiceUtils.m10610a(s3Object.getObjectMetadata(), this.f298k)) {
                filterInputStream = new LengthCheckInputStream(dVar, s3Object.getObjectMetadata().getContentLength(), true);
            } else {
                String eTag = s3Object.getObjectMetadata().getETag();
                FilterInputStream filterInputStream2 = dVar;
                if (eTag != null) {
                    filterInputStream2 = dVar;
                    if (!ServiceUtils.m10608a(eTag)) {
                        try {
                            filterInputStream2 = new DigestValidationInputStream(dVar, MessageDigest.getInstance(LitePalSupport.MD5), BinaryUtils.m10495b(s3Object.getObjectMetadata().getETag()));
                        } catch (NoSuchAlgorithmException e) {
                            f294p.mo10788b("No MD5 digest algorithm available. Unable to calculate checksum and verify data integrity.", e);
                            filterInputStream2 = dVar;
                        }
                    }
                }
                filterInputStream = filterInputStream2;
            }
            s3Object.setObjectContent(new S3ObjectInputStream(filterInputStream));
            return s3Object;
        } catch (AmazonS3Exception e2) {
            if (e2.getStatusCode() == 412 || e2.getStatusCode() == 304) {
                m21398a(a2, 16);
                return null;
            }
            m21398a(a2, 8);
            throw e2;
        }
    }

    /* renamed from: b */
    public final boolean m21389b(Request<?> fVar) {
        return m21386b(fVar.mo10968i()) && m21378i() == null;
    }

    /* renamed from: b */
    public final boolean m21386b(URI uri) {
        return uri.getHost().endsWith("s3.amazonaws.com");
    }

    /* renamed from: b */
    public final ExecutionContext m21390b(AmazonWebServiceRequest bVar) {
        return new S3ExecutionContext(this.f11727e, m11019a(bVar) || AmazonWebServiceClient.m11007h(), this);
    }

    /* renamed from: b */
    public final ByteArrayInputStream m21387b(InputStream inputStream) {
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

    /* renamed from: b */
    public final boolean m21385b(URI uri, String str) {
        return !this.f298k.m10625d() && BucketNameUtils.isDNSBucketName(str) && !m21379f(uri.getHost());
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public PutObjectResult mo10633a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException {
        LengthCheckInputStream hVar;
        ValidationUtils.m10447a(putObjectRequest, "The PutObjectRequest parameter must be specified when uploading an object");
        String bucketName = putObjectRequest.getBucketName();
        String key = putObjectRequest.getKey();
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        InputStream inputStream = putObjectRequest.getInputStream();
        ProgressListenerCallbackExecutor a = ProgressListenerCallbackExecutor.m10888a(putObjectRequest.getGeneralProgressListener());
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        ValidationUtils.m10447a(bucketName, "The bucket name parameter must be specified when uploading an object");
        ValidationUtils.m10447a(key, "The key parameter must be specified when uploading an object");
        boolean a2 = ServiceUtils.m10609a(putObjectRequest, this.f298k);
        if (putObjectRequest.getFile() != null) {
            File file = putObjectRequest.getFile();
            metadata.setContentLength(file.length());
            boolean z = metadata.getContentMD5() == null;
            if (metadata.getContentType() == null) {
                metadata.setContentType(Mimetypes.m10527a().m10526a(file));
            }
            if (z && !a2) {
                try {
                    metadata.setContentMD5(Md5Utils.m10475b(file));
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
        Request<?> a3 = m21393a(bucketName, key, (String) putObjectRequest, HttpMethodName.PUT);
        if (putObjectRequest.getAccessControlList() != null) {
            m21409a((Request<? extends AmazonWebServiceRequest>) a3, putObjectRequest.getAccessControlList());
        } else if (putObjectRequest.getCannedAcl() != null) {
            a3.mo10976b("x-amz-acl", putObjectRequest.getCannedAcl().toString());
        }
        if (putObjectRequest.getStorageClass() != null) {
            a3.mo10976b("x-amz-storage-class", putObjectRequest.getStorageClass());
        }
        ByteArrayInputStream byteArrayInputStream = inputStream;
        if (putObjectRequest.getRedirectLocation() != null) {
            a3.mo10976b("x-amz-website-redirect-location", putObjectRequest.getRedirectLocation());
            byteArrayInputStream = inputStream;
            if (inputStream == null) {
                m21384c(a3);
                byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
            }
        }
        m21383c(a3, "x-amz-tagging", m21411a(putObjectRequest.getTagging()));
        m21399a(a3, putObjectRequest.isRequesterPays());
        m21404a(a3, putObjectRequest.getSSECustomerKey());
        Long l = (Long) metadata.getRawMetadataValue("Content-Length");
        if (l != null) {
            long longValue = l.longValue();
            hVar = byteArrayInputStream;
            if (longValue >= 0) {
                LengthCheckInputStream hVar2 = new LengthCheckInputStream(byteArrayInputStream, longValue, false);
                a3.mo10976b("Content-Length", l.toString());
                hVar = hVar2;
            }
        } else if (!byteArrayInputStream.markSupported()) {
            f294p.mo10786c("No content length specified for stream data.  Stream contents will be buffered in memory and could result in out of memory errors.");
            ByteArrayInputStream b = m21387b(byteArrayInputStream);
            a3.mo10976b("Content-Length", String.valueOf(b.available()));
            a3.mo10978a(true);
            hVar = b;
        } else {
            a3.mo10976b("Content-Length", String.valueOf(m21395a(byteArrayInputStream)));
            hVar = byteArrayInputStream;
        }
        if (a != null) {
            ProgressReportingInputStream dVar = new ProgressReportingInputStream(hVar, a);
            dVar.m10884b(this.f301n);
            m21398a(a, 2);
            hVar = dVar;
        }
        MD5DigestCalculatingInputStream gVar = null;
        MD5DigestCalculatingInputStream gVar2 = hVar;
        gVar2 = hVar;
        if (metadata.getContentMD5() == null && !a2) {
            gVar = new MD5DigestCalculatingInputStream(hVar);
            gVar2 = gVar;
        }
        if (metadata.getContentType() == null) {
            metadata.setContentType(COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        }
        m21408a(a3, metadata);
        m21407a(a3, putObjectRequest.getSSEAwsKeyManagementParams());
        a3.mo10983a(gVar2);
        try {
            try {
                ObjectMetadata objectMetadata = (ObjectMetadata) m21406a(a3, new S3MetadataResponseHandler(), bucketName, key);
                try {
                    gVar2.close();
                } catch (AbortedException unused) {
                } catch (Exception e3) {
                    Log cVar = f294p;
                    cVar.mo10791a("Unable to cleanly close input stream: " + e3.getMessage(), e3);
                }
                String contentMD5 = metadata.getContentMD5();
                if (gVar != null) {
                    contentMD5 = BinaryUtils.m10496a(gVar.m10597d());
                }
                if (objectMetadata == null || contentMD5 == null || a2 || Arrays.equals(BinaryUtils.m10497a(contentMD5), BinaryUtils.m10495b(objectMetadata.getETag()))) {
                    m21398a(a, 4);
                    PutObjectResult jVar = new PutObjectResult();
                    jVar.setVersionId(objectMetadata.getVersionId());
                    jVar.setSSEAlgorithm(objectMetadata.getSSEAlgorithm());
                    jVar.setSSECustomerAlgorithm(objectMetadata.getSSECustomerAlgorithm());
                    jVar.setSSECustomerKeyMd5(objectMetadata.getSSECustomerKeyMd5());
                    jVar.setExpirationTime(objectMetadata.getExpirationTime());
                    jVar.setExpirationTimeRuleId(objectMetadata.getExpirationTimeRuleId());
                    jVar.setETag(objectMetadata.getETag());
                    jVar.m10559a(objectMetadata);
                    jVar.setRequesterCharged(objectMetadata.isRequesterCharged());
                    jVar.m10558a(contentMD5);
                    return jVar;
                }
                m21398a(a, 8);
                throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
            } catch (AmazonClientException e4) {
                m21398a(a, 8);
                throw e4;
            }
        } catch (Throwable th) {
            try {
                gVar2.close();
            } catch (AbortedException unused2) {
            } catch (Exception e5) {
                Log cVar2 = f294p;
                cVar2.mo10791a("Unable to cleanly close input stream: " + e5.getMessage(), e5);
            }
            throw th;
        }
    }

    /* renamed from: a */
    public final long m21395a(InputStream inputStream) {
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
    public static void m21409a(Request<? extends AmazonWebServiceRequest> fVar, AccessControlList accessControlList) {
        Permission[] values;
        Set<Grant> grants = accessControlList.getGrants();
        HashMap hashMap = new HashMap();
        for (Grant aVar : grants) {
            if (!hashMap.containsKey(aVar.m10572b())) {
                hashMap.put(aVar.m10572b(), new LinkedList());
            }
            ((Collection) hashMap.get(aVar.m10572b())).add(aVar.m10573a());
        }
        for (Permission permission : Permission.values()) {
            if (hashMap.containsKey(permission)) {
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (Grantee bVar : (Collection) hashMap.get(permission)) {
                    if (!z) {
                        z = true;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(bVar.m10570b());
                    sb.append("=");
                    sb.append("\"");
                    sb.append(bVar.m10571a());
                    sb.append("\"");
                }
                fVar.mo10976b(permission.getHeaderName(), sb.toString());
            }
        }
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public void mo10637a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m10447a(abortMultipartUploadRequest, "The request parameter must be specified when aborting a multipart upload");
        ValidationUtils.m10447a(abortMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when aborting a multipart upload");
        ValidationUtils.m10447a(abortMultipartUploadRequest.getKey(), "The key parameter must be specified when aborting a multipart upload");
        ValidationUtils.m10447a(abortMultipartUploadRequest.getUploadId(), "The upload ID parameter must be specified when aborting a multipart upload");
        String bucketName = abortMultipartUploadRequest.getBucketName();
        String key = abortMultipartUploadRequest.getKey();
        Request a = m21393a(bucketName, key, (String) abortMultipartUploadRequest, HttpMethodName.DELETE);
        a.mo10981a("uploadId", abortMultipartUploadRequest.getUploadId());
        m21399a(a, abortMultipartUploadRequest.isRequesterPays());
        m21406a(a, this.f297j, bucketName, key);
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public CompleteMultipartUploadResult mo10636a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m10447a(completeMultipartUploadRequest, "The request parameter must be specified when completing a multipart upload");
        String bucketName = completeMultipartUploadRequest.getBucketName();
        String key = completeMultipartUploadRequest.getKey();
        String uploadId = completeMultipartUploadRequest.getUploadId();
        ValidationUtils.m10447a(bucketName, "The bucket name parameter must be specified when completing a multipart upload");
        ValidationUtils.m10447a(key, "The key parameter must be specified when completing a multipart upload");
        ValidationUtils.m10447a(uploadId, "The upload ID parameter must be specified when completing a multipart upload");
        ValidationUtils.m10447a(completeMultipartUploadRequest.getPartETags(), "The part ETags parameter must be specified when completing a multipart upload");
        int i = 0;
        while (true) {
            Request a = m21393a(bucketName, key, (String) completeMultipartUploadRequest, HttpMethodName.POST);
            a.mo10981a("uploadId", uploadId);
            m21399a(a, completeMultipartUploadRequest.isRequesterPays());
            byte[] a2 = RequestXmlFactory.m10540a(completeMultipartUploadRequest.getPartETags());
            a.mo10976b("Content-Type", "application/xml");
            a.mo10976b("Content-Length", String.valueOf(a2.length));
            a.mo10983a(new ByteArrayInputStream(a2));
            XmlResponsesSaxParser.C3949a aVar = (XmlResponsesSaxParser.C3949a) m21406a(a, new ResponseHeaderHandlerChain(new Unmarshallers(), new ServerSideEncryptionHeaderHandler(), new ObjectExpirationHeaderHandler(), new S3VersionHeaderHandler(), new S3RequesterChargedHeaderHandler()), bucketName, key);
            if (aVar.m10531e() != null) {
                return aVar.m10531e();
            }
            i++;
            if (!m21410a(completeMultipartUploadRequest, aVar.m10532d(), i)) {
                throw aVar.m10532d();
            }
        }
    }

    /* renamed from: a */
    public final boolean m21410a(AmazonWebServiceRequest bVar, AmazonS3Exception amazonS3Exception, int i) {
        RetryPolicy d = this.f11725c.m10995d();
        if (d == null || d.m10643c() == null || d == PredefinedRetryPolicies.f11983a) {
            return false;
        }
        return this.f302o.mo10612a(bVar, amazonS3Exception, i);
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public InitiateMultipartUploadResult mo10634a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        ValidationUtils.m10447a(initiateMultipartUploadRequest, "The request parameter must be specified when initiating a multipart upload");
        ValidationUtils.m10447a(initiateMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when initiating a multipart upload");
        ValidationUtils.m10447a(initiateMultipartUploadRequest.getKey(), "The key parameter must be specified when initiating a multipart upload");
        Request<?> a = m21393a(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), (String) initiateMultipartUploadRequest, HttpMethodName.POST);
        a.mo10981a("uploads", null);
        if (initiateMultipartUploadRequest.getStorageClass() != null) {
            a.mo10976b("x-amz-storage-class", initiateMultipartUploadRequest.getStorageClass().toString());
        }
        if (initiateMultipartUploadRequest.getRedirectLocation() != null) {
            a.mo10976b("x-amz-website-redirect-location", initiateMultipartUploadRequest.getRedirectLocation());
        }
        if (initiateMultipartUploadRequest.getAccessControlList() != null) {
            m21409a((Request<? extends AmazonWebServiceRequest>) a, initiateMultipartUploadRequest.getAccessControlList());
        } else if (initiateMultipartUploadRequest.getCannedACL() != null) {
            a.mo10976b("x-amz-acl", initiateMultipartUploadRequest.getCannedACL().toString());
        }
        ObjectMetadata objectMetadata = initiateMultipartUploadRequest.objectMetadata;
        if (objectMetadata != null) {
            m21408a(a, objectMetadata);
        }
        m21383c(a, "x-amz-tagging", m21411a(initiateMultipartUploadRequest.getTagging()));
        m21399a(a, initiateMultipartUploadRequest.isRequesterPays());
        m21404a(a, initiateMultipartUploadRequest.getSSECustomerKey());
        m21407a(a, initiateMultipartUploadRequest.getSSEAwsKeyManagementParams());
        m21384c(a);
        a.mo10983a(new ByteArrayInputStream(new byte[0]));
        return (InitiateMultipartUploadResult) m21406a(a, new ResponseHeaderHandlerChain(new C3948h(), new ServerSideEncryptionHeaderHandler()), initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey());
    }

    @Override // p067e.p068a.p089u.p090a.AmazonS3
    /* renamed from: a */
    public UploadPartResult mo10632a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException {
        ProgressReportingInputStream dVar;
        ValidationUtils.m10447a(uploadPartRequest, "The request parameter must be specified when uploading a part");
        String bucketName = uploadPartRequest.getBucketName();
        String key = uploadPartRequest.getKey();
        String uploadId = uploadPartRequest.getUploadId();
        int partNumber = uploadPartRequest.getPartNumber();
        long partSize = uploadPartRequest.getPartSize();
        ValidationUtils.m10447a(bucketName, "The bucket name parameter must be specified when uploading a part");
        ValidationUtils.m10447a(key, "The key parameter must be specified when uploading a part");
        ValidationUtils.m10447a(uploadId, "The upload ID parameter must be specified when uploading a part");
        ValidationUtils.m10447a(Integer.valueOf(partNumber), "The part number parameter must be specified when uploading a part");
        ValidationUtils.m10447a(Long.valueOf(partSize), "The part size parameter must be specified when uploading a part");
        Request a = m21393a(bucketName, key, (String) uploadPartRequest, HttpMethodName.PUT);
        a.mo10981a("uploadId", uploadId);
        a.mo10981a("partNumber", Integer.toString(partNumber));
        ObjectMetadata objectMetadata = uploadPartRequest.getObjectMetadata();
        if (objectMetadata != null) {
            m21408a(a, objectMetadata);
        }
        m21383c(a, HttpConstants.Header.CONTENT_MD5, uploadPartRequest.getMd5Digest());
        a.mo10976b("Content-Length", Long.toString(partSize));
        m21399a(a, uploadPartRequest.isRequesterPays());
        m21404a(a, uploadPartRequest.getSSECustomerKey());
        if (uploadPartRequest.getInputStream() != null) {
            dVar = uploadPartRequest.getInputStream();
        } else if (uploadPartRequest.getFile() != null) {
            try {
                dVar = new InputSubstream(new RepeatableFileInputStream(uploadPartRequest.getFile()), uploadPartRequest.getFileOffset(), partSize, true);
            } catch (FileNotFoundException e) {
                throw new IllegalArgumentException("The specified file doesn't exist", e);
            }
        } else {
            throw new IllegalArgumentException("A File or InputStream must be specified when uploading part");
        }
        MD5DigestCalculatingInputStream gVar = null;
        if (uploadPartRequest.getMd5Digest() == null && !ServiceUtils.m10609a(uploadPartRequest, this.f298k)) {
            gVar = new MD5DigestCalculatingInputStream(dVar);
            dVar = gVar;
        }
        ProgressListenerCallbackExecutor a2 = ProgressListenerCallbackExecutor.m10888a(uploadPartRequest.getGeneralProgressListener());
        if (a2 != null) {
            ProgressReportingInputStream dVar2 = new ProgressReportingInputStream(dVar, a2);
            dVar2.m10884b(this.f301n);
            m21398a(a2, 1024);
            dVar = dVar2;
        }
        try {
            try {
                a.mo10983a(dVar);
                ObjectMetadata objectMetadata2 = (ObjectMetadata) m21406a(a, new S3MetadataResponseHandler(), bucketName, key);
                if (objectMetadata2 != null && gVar != null && !ServiceUtils.m10610a(objectMetadata2, this.f298k) && !Arrays.equals(gVar.m10597d(), BinaryUtils.m10495b(objectMetadata2.getETag()))) {
                    throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
                }
                m21398a(a2, 2048);
                UploadPartResult qVar = new UploadPartResult();
                qVar.setETag(objectMetadata2.getETag());
                qVar.m10545a(partNumber);
                qVar.setSSEAlgorithm(objectMetadata2.getSSEAlgorithm());
                qVar.setSSECustomerAlgorithm(objectMetadata2.getSSECustomerAlgorithm());
                qVar.setSSECustomerKeyMd5(objectMetadata2.getSSECustomerKeyMd5());
                qVar.setRequesterCharged(objectMetadata2.isRequesterCharged());
                return qVar;
            } catch (AmazonClientException e2) {
                m21398a(a2, 4096);
                throw e2;
            }
        } finally {
            if (dVar != null) {
                try {
                    dVar.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public final void m21398a(ProgressListenerCallbackExecutor cVar, int i) {
        if (cVar != null) {
            ProgressEvent aVar = new ProgressEvent(0L);
            aVar.m10892a(i);
            cVar.m10889a(aVar);
        }
    }

    /* renamed from: a */
    public final void m21396a(AWSS3V4Signer aVar, String str) {
        aVar.mo10899a(m11011d());
        aVar.mo10900b(str);
    }

    @Deprecated
    /* renamed from: a */
    public final S3Signer m21403a(Request<?> fVar, String str, String str2) {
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
        return new S3Signer(fVar.mo10971f().toString(), sb.toString());
    }

    /* renamed from: a */
    public final URI m21391a(URI uri, String str) {
        try {
            return new URI(uri.getScheme() + "://" + str + InstructionFileId.DOT + uri.getAuthority());
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid bucket name: " + str, e);
        }
    }

    /* renamed from: a */
    public static void m21408a(Request<?> fVar, ObjectMetadata objectMetadata) {
        Map<String, Object> rawMetadata = objectMetadata.getRawMetadata();
        if (rawMetadata.get("x-amz-server-side-encryption-aws-kms-key-id") == null || ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION.equals(rawMetadata.get("x-amz-server-side-encryption"))) {
            if (rawMetadata != null) {
                for (Map.Entry<String, Object> entry : rawMetadata.entrySet()) {
                    fVar.mo10976b(entry.getKey(), entry.getValue().toString());
                }
            }
            Date httpExpiresDate = objectMetadata.getHttpExpiresDate();
            if (httpExpiresDate != null) {
                fVar.mo10976b("Expires", DateUtils.m10487b(httpExpiresDate));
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
                    if (!"x-amz-tagging".equals(key)) {
                        fVar.mo10976b("x-amz-meta-" + key, value);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("If you specify a KMS key id for server side encryption, you must also set the SSEAlgorithm to ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION");
    }

    /* renamed from: a */
    public static void m21404a(Request<?> fVar, SSECustomerKey oVar) {
        if (oVar != null) {
            m21383c(fVar, "x-amz-server-side-encryption-customer-algorithm", oVar.m10552a());
            m21383c(fVar, "x-amz-server-side-encryption-customer-key", oVar.m10550b());
            m21383c(fVar, "x-amz-server-side-encryption-customer-key-MD5", oVar.m10548c());
            if (oVar.m10550b() != null && oVar.m10548c() == null) {
                fVar.mo10976b("x-amz-server-side-encryption-customer-key-MD5", Md5Utils.m10474b(Base64.decode(oVar.m10550b())));
            }
        }
    }

    /* renamed from: a */
    public static void m21407a(Request<?> fVar, SSEAwsKeyManagementParams sSEAwsKeyManagementParams) {
        if (sSEAwsKeyManagementParams != null) {
            m21383c(fVar, "x-amz-server-side-encryption", sSEAwsKeyManagementParams.getEncryption());
            m21383c(fVar, "x-amz-server-side-encryption-aws-kms-key-id", sSEAwsKeyManagementParams.getAwsKmsKeyId());
        }
    }

    /* renamed from: a */
    public static void m21401a(Request<?> fVar, String str, Date date) {
        if (date != null) {
            fVar.mo10976b(str, ServiceUtils.m10607a(date));
        }
    }

    /* renamed from: a */
    public static void m21400a(Request<?> fVar, String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            fVar.mo10976b(str, ServiceUtils.m10606a(list));
        }
    }

    /* renamed from: a */
    public static void m21405a(Request<?> fVar, ResponseHeaderOverrides kVar) {
        if (kVar != null) {
            kVar.m10557a();
            throw null;
        }
    }

    /* renamed from: a */
    public <X extends AmazonWebServiceRequest> Request<X> m21393a(String str, String str2, X x, HttpMethodName httpMethodName) {
        return m21392a(str, str2, x, httpMethodName, null);
    }

    /* renamed from: a */
    public <X extends AmazonWebServiceRequest> Request<X> m21392a(String str, String str2, X x, HttpMethodName httpMethodName, URI uri) {
        DefaultRequest eVar = new DefaultRequest(x, "Amazon S3");
        if (this.f298k.m10628a()) {
            eVar.mo10973d();
            if (this.f298k.m10626c()) {
                uri = RuntimeHttpUtils.m10467a("s3-accelerate.dualstack.amazonaws.com", this.f11725c);
            } else {
                uri = RuntimeHttpUtils.m10467a("s3-accelerate.amazonaws.com", this.f11725c);
            }
        }
        eVar.mo10985a(httpMethodName);
        m21402a(eVar, str, str2, uri);
        return eVar;
    }

    /* renamed from: a */
    public final <X, Y extends AmazonWebServiceRequest> X m21406a(Request<Y> fVar, HttpResponseHandler<AmazonWebServiceResponse<X>> gVar, String str, String str2) {
        AmazonWebServiceRequest d = fVar.mo10973d();
        ExecutionContext b = m21390b(d);
        AWSRequestMetrics a = b.m10852a();
        fVar.mo10984a(a);
        a.mo10513c(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> gVar2 = null;
        try {
            try {
                fVar.mo10986a(this.f11728f);
                if (!fVar.getHeaders().containsKey("Content-Type")) {
                    fVar.mo10976b("Content-Type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
                }
                if (str != null) {
                    fVar.mo10973d();
                    if (m21389b((Request<?>) fVar)) {
                        m21382c(str);
                    }
                }
                AWSCredentials credentials = this.f299l.getCredentials();
                if (d.getRequestCredentials() != null) {
                    credentials = d.getRequestCredentials();
                }
                b.mo10585a(m21388b(fVar, str, str2));
                b.m10851a(credentials);
                gVar2 = this.f11726d.m10863a((Request<?>) fVar, (HttpResponseHandler) gVar, (HttpResponseHandler<AmazonServiceException>) this.f296i, b);
                return (X) gVar2.m10966a();
            } catch (AmazonS3Exception e) {
                if (e.getStatusCode() == 301 && e.getAdditionalDetails() != null) {
                    String str3 = e.getAdditionalDetails().get("x-amz-bucket-region");
                    f295q.put(str, str3);
                    e.setErrorMessage("The bucket is in this region: " + str3 + ". Please use this region to retry the request");
                }
                throw e;
            }
        } finally {
            m11021a(a, (Request<?>) fVar, gVar2);
        }
    }

    /* renamed from: a */
    public final String m21411a(ObjectTagging objectTagging) {
        if (objectTagging == null || objectTagging.getTagSet() == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Tag> it = objectTagging.getTagSet().iterator();
        while (it.hasNext()) {
            Tag next = it.next();
            sb.append(S3HttpUtils.m10583a(next.getKey(), false));
            sb.append('=');
            sb.append(S3HttpUtils.m10583a(next.getValue(), false));
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m21399a(Request<?> fVar, boolean z) {
        if (z) {
            fVar.mo10976b("x-amz-request-payer", "requester");
        }
    }

    /* renamed from: a */
    public void m21402a(Request<?> fVar, String str, String str2, URI uri) {
        if (uri == null) {
            uri = this.f11723a;
        }
        if (m21385b(uri, str)) {
            Log cVar = f294p;
            cVar.mo10792a("Using virtual style addressing. Endpoint = " + uri);
            fVar.mo10980a(m21391a(uri, str));
            fVar.mo10982a(m21380e(str2));
        } else {
            Log cVar2 = f294p;
            cVar2.mo10792a("Using path style addressing. Endpoint = " + uri);
            fVar.mo10980a(uri);
            if (str != null) {
                fVar.mo10982a(m21394a(str, str2));
            }
        }
        Log cVar3 = f294p;
        cVar3.mo10792a("Key: " + str2 + "; Request: " + fVar);
    }

    /* renamed from: a */
    public final String m21394a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }
}
