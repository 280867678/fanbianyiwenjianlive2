package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.p092s3.internal.ObjectExpirationResult;
import com.amazonaws.services.p092s3.internal.S3HttpUtils;
import com.amazonaws.services.p092s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.p092s3.internal.S3VersionResult;
import com.amazonaws.services.p092s3.internal.ServerSideEncryptionResult;
import com.amazonaws.services.p092s3.internal.ServiceUtils;
import com.amazonaws.services.p092s3.model.AbortIncompleteMultipartUpload;
import com.amazonaws.services.p092s3.model.AccessControlList;
import com.amazonaws.services.p092s3.model.AmazonS3Exception;
import com.amazonaws.services.p092s3.model.Bucket;
import com.amazonaws.services.p092s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.p092s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.p092s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.p092s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.p092s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.p092s3.model.CORSRule;
import com.amazonaws.services.p092s3.model.CanonicalGrantee;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyObjectResult;
import com.amazonaws.services.p092s3.model.DeleteObjectsResult;
import com.amazonaws.services.p092s3.model.EmailAddressGrantee;
import com.amazonaws.services.p092s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetObjectTaggingResult;
import com.amazonaws.services.p092s3.model.Grantee;
import com.amazonaws.services.p092s3.model.GroupGrantee;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListObjectsV2Result;
import com.amazonaws.services.p092s3.model.MultiObjectDeleteException;
import com.amazonaws.services.p092s3.model.MultipartUpload;
import com.amazonaws.services.p092s3.model.MultipartUploadListing;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.Owner;
import com.amazonaws.services.p092s3.model.PartListing;
import com.amazonaws.services.p092s3.model.PartSummary;
import com.amazonaws.services.p092s3.model.Permission;
import com.amazonaws.services.p092s3.model.RedirectRule;
import com.amazonaws.services.p092s3.model.ReplicationDestinationConfig;
import com.amazonaws.services.p092s3.model.ReplicationRule;
import com.amazonaws.services.p092s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.p092s3.model.RoutingRule;
import com.amazonaws.services.p092s3.model.RoutingRuleCondition;
import com.amazonaws.services.p092s3.model.S3ObjectSummary;
import com.amazonaws.services.p092s3.model.S3VersionSummary;
import com.amazonaws.services.p092s3.model.Tag;
import com.amazonaws.services.p092s3.model.TagSet;
import com.amazonaws.services.p092s3.model.VersionListing;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsAndOperator;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsExportDestination;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsFilter;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsFilterPredicate;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsPrefixPredicate;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsS3BucketDestination;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsTagPredicate;
import com.amazonaws.services.p092s3.model.analytics.StorageClassAnalysis;
import com.amazonaws.services.p092s3.model.analytics.StorageClassAnalysisDataExport;
import com.amazonaws.services.p092s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.p092s3.model.inventory.InventoryDestination;
import com.amazonaws.services.p092s3.model.inventory.InventoryFilter;
import com.amazonaws.services.p092s3.model.inventory.InventoryPrefixPredicate;
import com.amazonaws.services.p092s3.model.inventory.InventoryS3BucketDestination;
import com.amazonaws.services.p092s3.model.inventory.InventorySchedule;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleAndOperator;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleFilter;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleFilterPredicate;
import com.amazonaws.services.p092s3.model.lifecycle.LifecyclePrefixPredicate;
import com.amazonaws.services.p092s3.model.lifecycle.LifecycleTagPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsAndOperator;
import com.amazonaws.services.p092s3.model.metrics.MetricsConfiguration;
import com.amazonaws.services.p092s3.model.metrics.MetricsFilter;
import com.amazonaws.services.p092s3.model.metrics.MetricsFilterPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsPrefixPredicate;
import com.amazonaws.services.p092s3.model.metrics.MetricsTagPredicate;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.StringUtils;
import com.tencent.bugly.Bugly;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser */
/* loaded from: classes2.dex */
public class XmlResponsesSaxParser {

    /* renamed from: a */
    private static final Log f8900a = LogFactory.m65837a(XmlResponsesSaxParser.class);

    /* renamed from: b */
    private XMLReader f8901b;

    /* renamed from: c */
    private final boolean f8902c = true;

    public XmlResponsesSaxParser() throws AmazonClientException {
        this.f8901b = null;
        try {
            this.f8901b = XMLReaderFactory.createXMLReader();
        } catch (SAXException e) {
            System.setProperty("org.xml.sax.driver", "org.xmlpull.v1.sax2.Driver");
            try {
                this.f8901b = XMLReaderFactory.createXMLReader();
            } catch (SAXException unused) {
                throw new AmazonClientException("Couldn't initialize a sax driver for the XMLReader", e);
            }
        }
    }

    /* renamed from: a */
    protected void m62232a(DefaultHandler defaultHandler, InputStream inputStream) throws IOException {
        try {
            if (f8900a.mo65855a()) {
                Log log = f8900a;
                log.mo65850b("Parsing XML response document with handler: " + defaultHandler.getClass());
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            this.f8901b.setContentHandler(defaultHandler);
            this.f8901b.setErrorHandler(defaultHandler);
            this.f8901b.parse(new InputSource(bufferedReader));
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                if (f8900a.mo65851b()) {
                    f8900a.mo65840e("Unable to close response InputStream up after XML parse failure", e2);
                }
            }
            throw new AmazonClientException("Failed to parse XML document with handler " + defaultHandler.getClass(), th);
        }
    }

    /* renamed from: b */
    protected InputStream m62226b(DefaultHandler defaultHandler, InputStream inputStream) throws IOException {
        if (f8900a.mo65855a()) {
            Log log = f8900a;
            log.mo65850b("Sanitizing XML document destined for handler " + defaultHandler.getClass());
        }
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            char[] cArr = new char[8192];
            while (true) {
                int read = bufferedReader.read(cArr);
                if (read != -1) {
                    sb.append(cArr, 0, read);
                } else {
                    bufferedReader.close();
                    return new ByteArrayInputStream(sb.toString().replaceAll("\r", "&#013;").getBytes(StringUtils.f9201a));
                }
            }
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                if (f8900a.mo65851b()) {
                    f8900a.mo65840e("Unable to close response InputStream after failure sanitizing XML document", e2);
                }
            }
            throw new AmazonClientException("Failed to sanitize XML document destined for handler " + defaultHandler.getClass(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m62221d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static int m62219e(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            Log log = f8900a;
            log.mo65840e("Unable to parse integer value '" + str + "'", e);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static long m62217f(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            Log log = f8900a;
            log.mo65840e("Unable to parse long value '" + str + "'", e);
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m62228b(String str, Attributes attributes) {
        if (!StringUtils.m61905a((CharSequence) str) && attributes != null) {
            for (int i = 0; i < attributes.getLength(); i++) {
                if (attributes.getQName(i).trim().equalsIgnoreCase(str.trim())) {
                    return attributes.getValue(i);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m62227b(String str, boolean z) {
        return z ? S3HttpUtils.m63269a(str) : str;
    }

    /* renamed from: a */
    public ListBucketHandler m62236a(InputStream inputStream, boolean z) throws IOException {
        ListBucketHandler listBucketHandler = new ListBucketHandler(z);
        m62232a(listBucketHandler, m62226b(listBucketHandler, inputStream));
        return listBucketHandler;
    }

    /* renamed from: b */
    public ListObjectsV2Handler m62230b(InputStream inputStream, boolean z) throws IOException {
        ListObjectsV2Handler listObjectsV2Handler = new ListObjectsV2Handler(z);
        m62232a(listObjectsV2Handler, m62226b(listObjectsV2Handler, inputStream));
        return listObjectsV2Handler;
    }

    /* renamed from: c */
    public ListVersionsHandler m62224c(InputStream inputStream, boolean z) throws IOException {
        ListVersionsHandler listVersionsHandler = new ListVersionsHandler(z);
        m62232a(listVersionsHandler, m62226b(listVersionsHandler, inputStream));
        return listVersionsHandler;
    }

    /* renamed from: a */
    public ListAllMyBucketsHandler m62237a(InputStream inputStream) throws IOException {
        ListAllMyBucketsHandler listAllMyBucketsHandler = new ListAllMyBucketsHandler();
        m62232a(listAllMyBucketsHandler, m62226b(listAllMyBucketsHandler, inputStream));
        return listAllMyBucketsHandler;
    }

    /* renamed from: b */
    public AccessControlListHandler m62231b(InputStream inputStream) throws IOException {
        AccessControlListHandler accessControlListHandler = new AccessControlListHandler();
        m62232a(accessControlListHandler, inputStream);
        return accessControlListHandler;
    }

    /* renamed from: c */
    public BucketLoggingConfigurationHandler m62225c(InputStream inputStream) throws IOException {
        BucketLoggingConfigurationHandler bucketLoggingConfigurationHandler = new BucketLoggingConfigurationHandler();
        m62232a(bucketLoggingConfigurationHandler, inputStream);
        return bucketLoggingConfigurationHandler;
    }

    /* renamed from: d */
    public BucketLifecycleConfigurationHandler m62222d(InputStream inputStream) throws IOException {
        BucketLifecycleConfigurationHandler bucketLifecycleConfigurationHandler = new BucketLifecycleConfigurationHandler();
        m62232a(bucketLifecycleConfigurationHandler, inputStream);
        return bucketLifecycleConfigurationHandler;
    }

    /* renamed from: e */
    public BucketCrossOriginConfigurationHandler m62220e(InputStream inputStream) throws IOException {
        BucketCrossOriginConfigurationHandler bucketCrossOriginConfigurationHandler = new BucketCrossOriginConfigurationHandler();
        m62232a(bucketCrossOriginConfigurationHandler, inputStream);
        return bucketCrossOriginConfigurationHandler;
    }

    /* renamed from: f */
    public String m62218f(InputStream inputStream) throws IOException {
        BucketLocationHandler bucketLocationHandler = new BucketLocationHandler();
        m62232a(bucketLocationHandler, inputStream);
        return bucketLocationHandler.m62193c();
    }

    /* renamed from: g */
    public BucketVersioningConfigurationHandler m62216g(InputStream inputStream) throws IOException {
        BucketVersioningConfigurationHandler bucketVersioningConfigurationHandler = new BucketVersioningConfigurationHandler();
        m62232a(bucketVersioningConfigurationHandler, inputStream);
        return bucketVersioningConfigurationHandler;
    }

    /* renamed from: h */
    public BucketWebsiteConfigurationHandler m62215h(InputStream inputStream) throws IOException {
        BucketWebsiteConfigurationHandler bucketWebsiteConfigurationHandler = new BucketWebsiteConfigurationHandler();
        m62232a(bucketWebsiteConfigurationHandler, inputStream);
        return bucketWebsiteConfigurationHandler;
    }

    /* renamed from: i */
    public BucketReplicationConfigurationHandler m62214i(InputStream inputStream) throws IOException {
        BucketReplicationConfigurationHandler bucketReplicationConfigurationHandler = new BucketReplicationConfigurationHandler();
        m62232a(bucketReplicationConfigurationHandler, inputStream);
        return bucketReplicationConfigurationHandler;
    }

    /* renamed from: j */
    public BucketTaggingConfigurationHandler m62213j(InputStream inputStream) throws IOException {
        BucketTaggingConfigurationHandler bucketTaggingConfigurationHandler = new BucketTaggingConfigurationHandler();
        m62232a(bucketTaggingConfigurationHandler, inputStream);
        return bucketTaggingConfigurationHandler;
    }

    /* renamed from: k */
    public BucketAccelerateConfigurationHandler m62212k(InputStream inputStream) throws IOException {
        BucketAccelerateConfigurationHandler bucketAccelerateConfigurationHandler = new BucketAccelerateConfigurationHandler();
        m62232a(bucketAccelerateConfigurationHandler, inputStream);
        return bucketAccelerateConfigurationHandler;
    }

    /* renamed from: l */
    public DeleteObjectsHandler m62211l(InputStream inputStream) throws IOException {
        DeleteObjectsHandler deleteObjectsHandler = new DeleteObjectsHandler();
        m62232a(deleteObjectsHandler, inputStream);
        return deleteObjectsHandler;
    }

    /* renamed from: m */
    public CopyObjectResultHandler m62210m(InputStream inputStream) throws IOException {
        CopyObjectResultHandler copyObjectResultHandler = new CopyObjectResultHandler();
        m62232a(copyObjectResultHandler, inputStream);
        return copyObjectResultHandler;
    }

    /* renamed from: n */
    public CompleteMultipartUploadHandler m62209n(InputStream inputStream) throws IOException {
        CompleteMultipartUploadHandler completeMultipartUploadHandler = new CompleteMultipartUploadHandler();
        m62232a(completeMultipartUploadHandler, inputStream);
        return completeMultipartUploadHandler;
    }

    /* renamed from: o */
    public InitiateMultipartUploadHandler m62208o(InputStream inputStream) throws IOException {
        InitiateMultipartUploadHandler initiateMultipartUploadHandler = new InitiateMultipartUploadHandler();
        m62232a(initiateMultipartUploadHandler, inputStream);
        return initiateMultipartUploadHandler;
    }

    /* renamed from: p */
    public ListMultipartUploadsHandler m62207p(InputStream inputStream) throws IOException {
        ListMultipartUploadsHandler listMultipartUploadsHandler = new ListMultipartUploadsHandler();
        m62232a(listMultipartUploadsHandler, inputStream);
        return listMultipartUploadsHandler;
    }

    /* renamed from: q */
    public ListPartsHandler m62206q(InputStream inputStream) throws IOException {
        ListPartsHandler listPartsHandler = new ListPartsHandler();
        m62232a(listPartsHandler, inputStream);
        return listPartsHandler;
    }

    /* renamed from: r */
    public GetObjectTaggingHandler m62205r(InputStream inputStream) throws IOException {
        GetObjectTaggingHandler getObjectTaggingHandler = new GetObjectTaggingHandler();
        m62232a(getObjectTaggingHandler, inputStream);
        return getObjectTaggingHandler;
    }

    /* renamed from: s */
    public GetBucketMetricsConfigurationHandler m62204s(InputStream inputStream) throws IOException {
        GetBucketMetricsConfigurationHandler getBucketMetricsConfigurationHandler = new GetBucketMetricsConfigurationHandler();
        m62232a(getBucketMetricsConfigurationHandler, inputStream);
        return getBucketMetricsConfigurationHandler;
    }

    /* renamed from: t */
    public ListBucketMetricsConfigurationsHandler m62203t(InputStream inputStream) throws IOException {
        ListBucketMetricsConfigurationsHandler listBucketMetricsConfigurationsHandler = new ListBucketMetricsConfigurationsHandler();
        m62232a(listBucketMetricsConfigurationsHandler, inputStream);
        return listBucketMetricsConfigurationsHandler;
    }

    /* renamed from: u */
    public GetBucketAnalyticsConfigurationHandler m62202u(InputStream inputStream) throws IOException {
        GetBucketAnalyticsConfigurationHandler getBucketAnalyticsConfigurationHandler = new GetBucketAnalyticsConfigurationHandler();
        m62232a(getBucketAnalyticsConfigurationHandler, inputStream);
        return getBucketAnalyticsConfigurationHandler;
    }

    /* renamed from: v */
    public ListBucketAnalyticsConfigurationHandler m62201v(InputStream inputStream) throws IOException {
        ListBucketAnalyticsConfigurationHandler listBucketAnalyticsConfigurationHandler = new ListBucketAnalyticsConfigurationHandler();
        m62232a(listBucketAnalyticsConfigurationHandler, inputStream);
        return listBucketAnalyticsConfigurationHandler;
    }

    /* renamed from: w */
    public GetBucketInventoryConfigurationHandler m62200w(InputStream inputStream) throws IOException {
        GetBucketInventoryConfigurationHandler getBucketInventoryConfigurationHandler = new GetBucketInventoryConfigurationHandler();
        m62232a(getBucketInventoryConfigurationHandler, inputStream);
        return getBucketInventoryConfigurationHandler;
    }

    /* renamed from: x */
    public ListBucketInventoryConfigurationsHandler m62199x(InputStream inputStream) throws IOException {
        ListBucketInventoryConfigurationsHandler listBucketInventoryConfigurationsHandler = new ListBucketInventoryConfigurationsHandler();
        m62232a(listBucketInventoryConfigurationsHandler, inputStream);
        return listBucketInventoryConfigurationsHandler;
    }

    /* renamed from: y */
    public RequestPaymentConfigurationHandler m62198y(InputStream inputStream) throws IOException {
        RequestPaymentConfigurationHandler requestPaymentConfigurationHandler = new RequestPaymentConfigurationHandler();
        m62232a(requestPaymentConfigurationHandler, inputStream);
        return requestPaymentConfigurationHandler;
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListBucketHandler */
    /* loaded from: classes2.dex */
    public static class ListBucketHandler extends AbstractHandler {

        /* renamed from: b */
        private final boolean f9000b;

        /* renamed from: a */
        private final ObjectListing f8999a = new ObjectListing();

        /* renamed from: c */
        private S3ObjectSummary f9001c = null;

        /* renamed from: d */
        private Owner f9002d = null;

        /* renamed from: e */
        private String f9003e = null;

        public ListBucketHandler(boolean z) {
            this.f9000b = z;
        }

        /* renamed from: c */
        public ObjectListing m62168c() {
            return this.f8999a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListBucketResult")) {
                if (str2.equals("Contents")) {
                    this.f9001c = new S3ObjectSummary();
                    this.f9001c.m62526a(this.f8999a.getBucketName());
                }
            } else if (m62364a("ListBucketResult", "Contents") && str2.equals("Owner")) {
                this.f9002d = new Owner();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            String str4 = null;
            if (m62363b()) {
                if (str2.equals("ListBucketResult") && this.f8999a.isTruncated() && this.f8999a.getNextMarker() == null) {
                    if (!this.f8999a.getObjectSummaries().isEmpty()) {
                        str4 = this.f8999a.getObjectSummaries().get(this.f8999a.getObjectSummaries().size() - 1).m62524b();
                    } else if (!this.f8999a.getCommonPrefixes().isEmpty()) {
                        str4 = this.f8999a.getCommonPrefixes().get(this.f8999a.getCommonPrefixes().size() - 1);
                    } else {
                        XmlResponsesSaxParser.f8900a.mo65841e("S3 response indicates truncated results, but contains no object summaries or common prefixes.");
                    }
                    this.f8999a.setNextMarker(str4);
                }
            } else if (m62364a("ListBucketResult")) {
                if (str2.equals("Name")) {
                    this.f8999a.setBucketName(m62365a());
                    if (XmlResponsesSaxParser.f8900a.mo65855a()) {
                        Log log = XmlResponsesSaxParser.f8900a;
                        log.mo65850b("Examining listing for bucket: " + this.f8999a.getBucketName());
                    }
                } else if (str2.equals("Prefix")) {
                    this.f8999a.setPrefix(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9000b));
                } else if (str2.equals("Marker")) {
                    this.f8999a.setMarker(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9000b));
                } else if (str2.equals("NextMarker")) {
                    this.f8999a.setNextMarker(XmlResponsesSaxParser.m62227b(m62365a(), this.f9000b));
                } else if (str2.equals("MaxKeys")) {
                    this.f8999a.setMaxKeys(XmlResponsesSaxParser.m62219e(m62365a()));
                } else if (str2.equals("Delimiter")) {
                    this.f8999a.setDelimiter(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9000b));
                } else if (str2.equals("EncodingType")) {
                    this.f8999a.setEncodingType(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("IsTruncated")) {
                    String d = StringUtils.m61888d(m62365a());
                    if (d.startsWith(Bugly.SDK_IS_DEV)) {
                        this.f8999a.setTruncated(false);
                    } else if (d.startsWith("true")) {
                        this.f8999a.setTruncated(true);
                    } else {
                        throw new IllegalStateException("Invalid value for IsTruncated field: " + d);
                    }
                } else if (str2.equals("Contents")) {
                    this.f8999a.getObjectSummaries().add(this.f9001c);
                    this.f9001c = null;
                }
            } else if (m62364a("ListBucketResult", "Contents")) {
                if (str2.equals("Key")) {
                    this.f9003e = m62365a();
                    this.f9001c.m62523b(XmlResponsesSaxParser.m62227b(this.f9003e, this.f9000b));
                } else if (str2.equals("LastModified")) {
                    this.f9001c.m62525a(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("ETag")) {
                    this.f9001c.m62521c(ServiceUtils.m63240e(m62365a()));
                } else if (str2.equals("Size")) {
                    this.f9001c.m62528a(XmlResponsesSaxParser.m62217f(m62365a()));
                } else if (str2.equals("StorageClass")) {
                    this.f9001c.m62519d(m62365a());
                } else if (str2.equals("Owner")) {
                    this.f9001c.m62527a(this.f9002d);
                    this.f9002d = null;
                }
            } else if (m62364a("ListBucketResult", "Contents", "Owner")) {
                if (str2.equals("ID")) {
                    this.f9002d.setId(m62365a());
                } else if (str2.equals("DisplayName")) {
                    this.f9002d.setDisplayName(m62365a());
                }
            } else if (m62364a("ListBucketResult", "CommonPrefixes") && str2.equals("Prefix")) {
                this.f8999a.getCommonPrefixes().add(XmlResponsesSaxParser.m62227b(m62365a(), this.f9000b));
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListObjectsV2Handler */
    /* loaded from: classes2.dex */
    public static class ListObjectsV2Handler extends AbstractHandler {

        /* renamed from: b */
        private final boolean f9021b;

        /* renamed from: a */
        private final ListObjectsV2Result f9020a = new ListObjectsV2Result();

        /* renamed from: c */
        private S3ObjectSummary f9022c = null;

        /* renamed from: d */
        private Owner f9023d = null;

        /* renamed from: e */
        private String f9024e = null;

        public ListObjectsV2Handler(boolean z) {
            this.f9021b = z;
        }

        /* renamed from: c */
        public ListObjectsV2Result m62164c() {
            return this.f9020a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListBucketResult")) {
                if (str2.equals("Contents")) {
                    this.f9022c = new S3ObjectSummary();
                    this.f9022c.m62526a(this.f9020a.m62795b());
                }
            } else if (m62364a("ListBucketResult", "Contents") && str2.equals("Owner")) {
                this.f9023d = new Owner();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            String str4 = null;
            if (m62363b()) {
                if (str2.equals("ListBucketResult") && this.f9020a.m62800a() && this.f9020a.m62784g() == null) {
                    if (!this.f9020a.m62779k().isEmpty()) {
                        str4 = this.f9020a.m62779k().get(this.f9020a.m62779k().size() - 1).m62524b();
                    } else {
                        XmlResponsesSaxParser.f8900a.mo65841e("S3 response indicates truncated results, but contains no object summaries.");
                    }
                    this.f9020a.m62785f(str4);
                }
            } else if (m62364a("ListBucketResult")) {
                if (str2.equals("Name")) {
                    this.f9020a.m62798a(m62365a());
                    if (XmlResponsesSaxParser.f8900a.mo65855a()) {
                        Log log = XmlResponsesSaxParser.f8900a;
                        log.mo65850b("Examining listing for bucket: " + this.f9020a.m62795b());
                    }
                } else if (str2.equals("Prefix")) {
                    this.f9020a.m62793b(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9021b));
                } else if (str2.equals("MaxKeys")) {
                    this.f9020a.m62794b(XmlResponsesSaxParser.m62219e(m62365a()));
                } else if (str2.equals("NextContinuationToken")) {
                    this.f9020a.m62785f(m62365a());
                } else if (str2.equals("ContinuationToken")) {
                    this.f9020a.m62787e(m62365a());
                } else if (str2.equals("StartAfter")) {
                    this.f9020a.m62783g(XmlResponsesSaxParser.m62227b(m62365a(), this.f9021b));
                } else if (str2.equals("KeyCount")) {
                    this.f9020a.m62799a(XmlResponsesSaxParser.m62219e(m62365a()));
                } else if (str2.equals("Delimiter")) {
                    this.f9020a.m62791c(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9021b));
                } else if (str2.equals("EncodingType")) {
                    this.f9020a.m62789d(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("IsTruncated")) {
                    String d = StringUtils.m61888d(m62365a());
                    if (d.startsWith(Bugly.SDK_IS_DEV)) {
                        this.f9020a.m62796a(false);
                    } else if (d.startsWith("true")) {
                        this.f9020a.m62796a(true);
                    } else {
                        throw new IllegalStateException("Invalid value for IsTruncated field: " + d);
                    }
                } else if (str2.equals("Contents")) {
                    this.f9020a.m62779k().add(this.f9022c);
                    this.f9022c = null;
                }
            } else if (m62364a("ListBucketResult", "Contents")) {
                if (str2.equals("Key")) {
                    this.f9024e = m62365a();
                    this.f9022c.m62523b(XmlResponsesSaxParser.m62227b(this.f9024e, this.f9021b));
                } else if (str2.equals("LastModified")) {
                    this.f9022c.m62525a(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("ETag")) {
                    this.f9022c.m62521c(ServiceUtils.m63240e(m62365a()));
                } else if (str2.equals("Size")) {
                    this.f9022c.m62528a(XmlResponsesSaxParser.m62217f(m62365a()));
                } else if (str2.equals("StorageClass")) {
                    this.f9022c.m62519d(m62365a());
                } else if (str2.equals("Owner")) {
                    this.f9022c.m62527a(this.f9023d);
                    this.f9023d = null;
                }
            } else if (m62364a("ListBucketResult", "Contents", "Owner")) {
                if (str2.equals("ID")) {
                    this.f9023d.setId(m62365a());
                } else if (str2.equals("DisplayName")) {
                    this.f9023d.setDisplayName(m62365a());
                }
            } else if (m62364a("ListBucketResult", "CommonPrefixes") && str2.equals("Prefix")) {
                this.f9020a.m62778l().add(XmlResponsesSaxParser.m62227b(m62365a(), this.f9021b));
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListAllMyBucketsHandler */
    /* loaded from: classes2.dex */
    public static class ListAllMyBucketsHandler extends AbstractHandler {

        /* renamed from: a */
        private final List<Bucket> f8986a = new ArrayList();

        /* renamed from: b */
        private Owner f8987b = null;

        /* renamed from: c */
        private Bucket f8988c = null;

        /* renamed from: c */
        public List<Bucket> m62171c() {
            return this.f8986a;
        }

        /* renamed from: d */
        public Owner m62170d() {
            return this.f8987b;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListAllMyBucketsResult")) {
                if (str2.equals("Owner")) {
                    this.f8987b = new Owner();
                }
            } else if (m62364a("ListAllMyBucketsResult", "Buckets") && str2.equals("Bucket")) {
                this.f8988c = new Bucket();
                this.f8988c.setOwner(this.f8987b);
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListAllMyBucketsResult", "Owner")) {
                if (str2.equals("ID")) {
                    this.f8987b.setId(m62365a());
                } else if (str2.equals("DisplayName")) {
                    this.f8987b.setDisplayName(m62365a());
                }
            } else if (m62364a("ListAllMyBucketsResult", "Buckets")) {
                if (str2.equals("Bucket")) {
                    this.f8986a.add(this.f8988c);
                    this.f8988c = null;
                }
            } else if (!m62364a("ListAllMyBucketsResult", "Buckets", "Bucket")) {
            } else {
                if (str2.equals("Name")) {
                    this.f8988c.setName(m62365a());
                } else if (str2.equals("CreationDate")) {
                    this.f8988c.setCreationDate(DateUtils.m61956a(m62365a()));
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$AccessControlListHandler */
    /* loaded from: classes2.dex */
    public static class AccessControlListHandler extends AbstractHandler {

        /* renamed from: a */
        private final AccessControlList f8903a = new AccessControlList();

        /* renamed from: b */
        private Grantee f8904b = null;

        /* renamed from: c */
        private Permission f8905c = null;

        /* renamed from: c */
        public AccessControlList m62197c() {
            return this.f8903a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("AccessControlPolicy")) {
                if (str2.equals("Owner")) {
                    this.f8903a.setOwner(new Owner());
                }
            } else if (m62364a("AccessControlPolicy", "AccessControlList", "Grant") && str2.equals("Grantee")) {
                String b = XmlResponsesSaxParser.m62228b("xsi:type", attributes);
                if ("AmazonCustomerByEmail".equals(b)) {
                    this.f8904b = new EmailAddressGrantee(null);
                } else if ("CanonicalUser".equals(b)) {
                    this.f8904b = new CanonicalGrantee(null);
                } else {
                    "Group".equals(b);
                }
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("AccessControlPolicy", "Owner")) {
                if (str2.equals("ID")) {
                    this.f8903a.getOwner().setId(m62365a());
                } else if (str2.equals("DisplayName")) {
                    this.f8903a.getOwner().setDisplayName(m62365a());
                }
            } else if (m62364a("AccessControlPolicy", "AccessControlList")) {
                if (str2.equals("Grant")) {
                    this.f8903a.grantPermission(this.f8904b, this.f8905c);
                    this.f8904b = null;
                    this.f8905c = null;
                }
            } else if (m62364a("AccessControlPolicy", "AccessControlList", "Grant")) {
                if (str2.equals("Permission")) {
                    this.f8905c = Permission.parsePermission(m62365a());
                }
            } else if (!m62364a("AccessControlPolicy", "AccessControlList", "Grant", "Grantee")) {
            } else {
                if (str2.equals("ID")) {
                    this.f8904b.setIdentifier(m62365a());
                } else if (str2.equals("EmailAddress")) {
                    this.f8904b.setIdentifier(m62365a());
                } else if (str2.equals("URI")) {
                    this.f8904b = GroupGrantee.parseGroupGrantee(m62365a());
                } else if (str2.equals("DisplayName")) {
                    ((CanonicalGrantee) this.f8904b).setDisplayName(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketLoggingConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketLoggingConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketLoggingConfiguration f8923a = new BucketLoggingConfiguration();

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public BucketLoggingConfiguration m62192c() {
            return this.f8923a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (!m62364a("BucketLoggingStatus", "LoggingEnabled")) {
                return;
            }
            if (str2.equals("TargetBucket")) {
                this.f8923a.setDestinationBucketName(m62365a());
            } else if (str2.equals("TargetPrefix")) {
                this.f8923a.setLogFilePrefix(m62365a());
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketLocationHandler */
    /* loaded from: classes2.dex */
    public static class BucketLocationHandler extends AbstractHandler {

        /* renamed from: a */
        private String f8922a = null;

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public String m62193c() {
            return this.f8922a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62363b() && str2.equals("LocationConstraint")) {
                String a = m62365a();
                if (a.length() == 0) {
                    this.f8922a = null;
                } else {
                    this.f8922a = a;
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$CopyObjectResultHandler */
    /* loaded from: classes2.dex */
    public static class CopyObjectResultHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {

        /* renamed from: a */
        private final CopyObjectResult f8951a = new CopyObjectResult();

        /* renamed from: b */
        private String f8952b = null;

        /* renamed from: c */
        private String f8953c = null;

        /* renamed from: d */
        private String f8954d = null;

        /* renamed from: e */
        private String f8955e = null;

        /* renamed from: f */
        private boolean f8956f = false;

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractSSEHandler
        /* renamed from: c */
        protected ServerSideEncryptionResult mo62185c() {
            return this.f8951a;
        }

        /* renamed from: d */
        public Date m62184d() {
            return this.f8951a.getLastModifiedDate();
        }

        @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
        public String getVersionId() {
            return this.f8951a.getVersionId();
        }

        @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
        public void setVersionId(String str) {
            this.f8951a.setVersionId(str);
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public Date getExpirationTime() {
            return this.f8951a.getExpirationTime();
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public void setExpirationTime(Date date) {
            this.f8951a.setExpirationTime(date);
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public String getExpirationTimeRuleId() {
            return this.f8951a.getExpirationTimeRuleId();
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public void setExpirationTimeRuleId(String str) {
            this.f8951a.setExpirationTimeRuleId(str);
        }

        /* renamed from: e */
        public String m62183e() {
            return this.f8951a.getETag();
        }

        /* renamed from: f */
        public String m62182f() {
            return this.f8952b;
        }

        /* renamed from: g */
        public String m62181g() {
            return this.f8955e;
        }

        /* renamed from: h */
        public String m62180h() {
            return this.f8953c;
        }

        /* renamed from: i */
        public String m62179i() {
            return this.f8954d;
        }

        /* renamed from: j */
        public boolean m62178j() {
            return this.f8956f;
        }

        @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
        public boolean isRequesterCharged() {
            return this.f8951a.isRequesterCharged();
        }

        @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
        public void setRequesterCharged(boolean z) {
            this.f8951a.setRequesterCharged(z);
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (!m62363b()) {
                return;
            }
            if (str2.equals("CopyObjectResult") || str2.equals("CopyPartResult")) {
                this.f8956f = false;
            } else if (str2.equals("Error")) {
                this.f8956f = true;
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("CopyObjectResult") || m62364a("CopyPartResult")) {
                if (str2.equals("LastModified")) {
                    this.f8951a.setLastModifiedDate(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("ETag")) {
                    this.f8951a.setETag(ServiceUtils.m63240e(m62365a()));
                }
            } else if (!m62364a("Error")) {
            } else {
                if (str2.equals("Code")) {
                    this.f8952b = m62365a();
                } else if (str2.equals("Message")) {
                    this.f8953c = m62365a();
                } else if (str2.equals("RequestId")) {
                    this.f8954d = m62365a();
                } else if (str2.equals("HostId")) {
                    this.f8955e = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$RequestPaymentConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class RequestPaymentConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private String f9032a = null;

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public RequestPaymentConfiguration m62158c() {
            return new RequestPaymentConfiguration(RequestPaymentConfiguration.Payer.valueOf(this.f9032a));
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("RequestPaymentConfiguration") && str2.equals("Payer")) {
                this.f9032a = m62365a();
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListVersionsHandler */
    /* loaded from: classes2.dex */
    public static class ListVersionsHandler extends AbstractHandler {

        /* renamed from: a */
        private final VersionListing f9028a = new VersionListing();

        /* renamed from: b */
        private final boolean f9029b;

        /* renamed from: c */
        private S3VersionSummary f9030c;

        /* renamed from: d */
        private Owner f9031d;

        public ListVersionsHandler(boolean z) {
            this.f9029b = z;
        }

        /* renamed from: c */
        public VersionListing m62161c() {
            return this.f9028a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListVersionsResult")) {
                if (str2.equals("Version")) {
                    this.f9030c = new S3VersionSummary();
                    this.f9030c.m62512a(this.f9028a.m62394c());
                } else if (str2.equals("DeleteMarker")) {
                    this.f9030c = new S3VersionSummary();
                    this.f9030c.m62512a(this.f9028a.m62394c());
                    this.f9030c.m62507b(true);
                }
            } else if ((m62364a("ListVersionsResult", "Version") || m62364a("ListVersionsResult", "DeleteMarker")) && str2.equals("Owner")) {
                this.f9031d = new Owner();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListVersionsResult")) {
                if (str2.equals("Name")) {
                    this.f9028a.m62400a(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f9028a.m62396b(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9029b));
                } else if (str2.equals("KeyMarker")) {
                    this.f9028a.m62393c(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9029b));
                } else if (str2.equals("VersionIdMarker")) {
                    this.f9028a.m62391d(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("MaxKeys")) {
                    this.f9028a.m62401a(Integer.parseInt(m62365a()));
                } else if (str2.equals("Delimiter")) {
                    this.f9028a.m62389e(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9029b));
                } else if (str2.equals("EncodingType")) {
                    this.f9028a.m62383h(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("NextKeyMarker")) {
                    this.f9028a.m62387f(XmlResponsesSaxParser.m62227b(XmlResponsesSaxParser.m62221d(m62365a()), this.f9029b));
                } else if (str2.equals("NextVersionIdMarker")) {
                    this.f9028a.m62385g(m62365a());
                } else if (str2.equals("IsTruncated")) {
                    this.f9028a.m62398a("true".equals(m62365a()));
                } else if (str2.equals("Version") || str2.equals("DeleteMarker")) {
                    this.f9028a.m62402a().add(this.f9030c);
                    this.f9030c = null;
                }
            } else if (m62364a("ListVersionsResult", "CommonPrefixes")) {
                if (str2.equals("Prefix")) {
                    String d = XmlResponsesSaxParser.m62221d(m62365a());
                    List<String> b = this.f9028a.m62397b();
                    if (this.f9029b) {
                        d = S3HttpUtils.m63269a(d);
                    }
                    b.add(d);
                }
            } else if (m62364a("ListVersionsResult", "Version") || m62364a("ListVersionsResult", "DeleteMarker")) {
                if (str2.equals("Key")) {
                    this.f9030c.m62508b(XmlResponsesSaxParser.m62227b(m62365a(), this.f9029b));
                } else if (str2.equals("VersionId")) {
                    this.f9030c.m62505c(m62365a());
                } else if (str2.equals("IsLatest")) {
                    this.f9030c.m62510a("true".equals(m62365a()));
                } else if (str2.equals("LastModified")) {
                    this.f9030c.m62511a(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("ETag")) {
                    this.f9030c.m62503d(ServiceUtils.m63240e(m62365a()));
                } else if (str2.equals("Size")) {
                    this.f9030c.m62514a(Long.parseLong(m62365a()));
                } else if (str2.equals("Owner")) {
                    this.f9030c.m62513a(this.f9031d);
                    this.f9031d = null;
                } else if (str2.equals("StorageClass")) {
                    this.f9030c.m62501e(m62365a());
                }
            } else if (!m62364a("ListVersionsResult", "Version", "Owner") && !m62364a("ListVersionsResult", "DeleteMarker", "Owner")) {
            } else {
                if (str2.equals("ID")) {
                    this.f9031d.setId(m62365a());
                } else if (str2.equals("DisplayName")) {
                    this.f9031d.setDisplayName(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketWebsiteConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketWebsiteConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketWebsiteConfiguration f8942a = new BucketWebsiteConfiguration(null);

        /* renamed from: b */
        private RoutingRuleCondition f8943b = null;

        /* renamed from: c */
        private RedirectRule f8944c = null;

        /* renamed from: d */
        private RoutingRule f8945d = null;

        /* renamed from: c */
        public BucketWebsiteConfiguration m62188c() {
            return this.f8942a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("WebsiteConfiguration")) {
                if (str2.equals("RedirectAllRequestsTo")) {
                    this.f8944c = new RedirectRule();
                }
            } else if (m62364a("WebsiteConfiguration", "RoutingRules")) {
                if (str2.equals("RoutingRule")) {
                    this.f8945d = new RoutingRule();
                }
            } else if (!m62364a("WebsiteConfiguration", "RoutingRules", "RoutingRule")) {
            } else {
                if (str2.equals(JsonDocumentFields.f6150j)) {
                    this.f8943b = new RoutingRuleCondition();
                } else if (str2.equals("Redirect")) {
                    this.f8944c = new RedirectRule();
                }
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("WebsiteConfiguration")) {
                if (str2.equals("RedirectAllRequestsTo")) {
                    this.f8942a.setRedirectAllRequestsTo(this.f8944c);
                    this.f8944c = null;
                }
            } else if (m62364a("WebsiteConfiguration", "IndexDocument")) {
                if (str2.equals("Suffix")) {
                    this.f8942a.setIndexDocumentSuffix(m62365a());
                }
            } else if (m62364a("WebsiteConfiguration", "ErrorDocument")) {
                if (str2.equals("Key")) {
                    this.f8942a.setErrorDocument(m62365a());
                }
            } else if (m62364a("WebsiteConfiguration", "RoutingRules")) {
                if (str2.equals("RoutingRule")) {
                    this.f8942a.getRoutingRules().add(this.f8945d);
                    this.f8945d = null;
                }
            } else if (m62364a("WebsiteConfiguration", "RoutingRules", "RoutingRule")) {
                if (str2.equals(JsonDocumentFields.f6150j)) {
                    this.f8945d.m62543a(this.f8943b);
                    this.f8943b = null;
                } else if (str2.equals("Redirect")) {
                    this.f8945d.m62544a(this.f8944c);
                    this.f8944c = null;
                }
            } else if (m62364a("WebsiteConfiguration", "RoutingRules", "RoutingRule", JsonDocumentFields.f6150j)) {
                if (str2.equals("KeyPrefixEquals")) {
                    this.f8943b.m62538a(m62365a());
                } else if (str2.equals("HttpErrorCodeReturnedEquals")) {
                    this.f8943b.m62535c(m62365a());
                }
            } else if (!m62364a("WebsiteConfiguration", "RedirectAllRequestsTo") && !m62364a("WebsiteConfiguration", "RoutingRules", "RoutingRule", "Redirect")) {
            } else {
                if (str2.equals("Protocol")) {
                    this.f8944c.m62614a(m62365a());
                } else if (str2.equals("HostName")) {
                    this.f8944c.m62610c(m62365a());
                } else if (str2.equals("ReplaceKeyPrefixWith")) {
                    this.f8944c.m62606e(m62365a());
                } else if (str2.equals("ReplaceKeyWith")) {
                    this.f8944c.m62604g(m62365a());
                } else if (str2.equals("HttpRedirectCode")) {
                    this.f8944c.m62602i(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketVersioningConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketVersioningConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketVersioningConfiguration f8941a = new BucketVersioningConfiguration();

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public BucketVersioningConfiguration m62189c() {
            return this.f8941a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (!m62364a("VersioningConfiguration")) {
                return;
            }
            if (str2.equals("Status")) {
                this.f8941a.setStatus(m62365a());
            } else if (str2.equals("MfaDelete")) {
                String a = m62365a();
                if (a.equals(BucketLifecycleConfiguration.DISABLED)) {
                    this.f8941a.setMfaDeleteEnabled(false);
                } else if (a.equals("Enabled")) {
                    this.f8941a.setMfaDeleteEnabled(true);
                } else {
                    this.f8941a.setMfaDeleteEnabled(null);
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketAccelerateConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketAccelerateConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketAccelerateConfiguration f8906a = new BucketAccelerateConfiguration((String) null);

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public BucketAccelerateConfiguration m62196c() {
            return this.f8906a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("AccelerateConfiguration") && str2.equals("Status")) {
                this.f8906a.m62960a(m62365a());
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$CompleteMultipartUploadHandler */
    /* loaded from: classes2.dex */
    public static class CompleteMultipartUploadHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {

        /* renamed from: a */
        private CompleteMultipartUploadResult f8946a;

        /* renamed from: b */
        private AmazonS3Exception f8947b;

        /* renamed from: c */
        private String f8948c;

        /* renamed from: d */
        private String f8949d;

        /* renamed from: e */
        private String f8950e;

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractSSEHandler
        /* renamed from: c */
        protected ServerSideEncryptionResult mo62185c() {
            return this.f8946a;
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public Date getExpirationTime() {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult == null) {
                return null;
            }
            return completeMultipartUploadResult.getExpirationTime();
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public void setExpirationTime(Date date) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTime(date);
            }
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public String getExpirationTimeRuleId() {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult == null) {
                return null;
            }
            return completeMultipartUploadResult.getExpirationTimeRuleId();
        }

        @Override // com.amazonaws.services.p092s3.internal.ObjectExpirationResult
        public void setExpirationTimeRuleId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setExpirationTimeRuleId(str);
            }
        }

        @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
        public void setVersionId(String str) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setVersionId(str);
            }
        }

        @Override // com.amazonaws.services.p092s3.internal.S3VersionResult
        public String getVersionId() {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult == null) {
                return null;
            }
            return completeMultipartUploadResult.getVersionId();
        }

        @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
        public boolean isRequesterCharged() {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult == null) {
                return false;
            }
            return completeMultipartUploadResult.isRequesterCharged();
        }

        @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
        public void setRequesterCharged(boolean z) {
            CompleteMultipartUploadResult completeMultipartUploadResult = this.f8946a;
            if (completeMultipartUploadResult != null) {
                completeMultipartUploadResult.setRequesterCharged(z);
            }
        }

        /* renamed from: d */
        public CompleteMultipartUploadResult m62187d() {
            return this.f8946a;
        }

        /* renamed from: e */
        public AmazonS3Exception m62186e() {
            return this.f8947b;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62363b() && str2.equals("CompleteMultipartUploadResult")) {
                this.f8946a = new CompleteMultipartUploadResult();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            AmazonS3Exception amazonS3Exception;
            if (m62363b()) {
                if (str2.equals("Error") && (amazonS3Exception = this.f8947b) != null) {
                    amazonS3Exception.setErrorCode(this.f8950e);
                    this.f8947b.setRequestId(this.f8949d);
                    this.f8947b.setExtendedRequestId(this.f8948c);
                }
            } else if (m62364a("CompleteMultipartUploadResult")) {
                if (str2.equals("Location")) {
                    this.f8946a.setLocation(m62365a());
                } else if (str2.equals("Bucket")) {
                    this.f8946a.setBucketName(m62365a());
                } else if (str2.equals("Key")) {
                    this.f8946a.setKey(m62365a());
                } else if (str2.equals("ETag")) {
                    this.f8946a.setETag(ServiceUtils.m63240e(m62365a()));
                }
            } else if (!m62364a("Error")) {
            } else {
                if (str2.equals("Code")) {
                    this.f8950e = m62365a();
                } else if (str2.equals("Message")) {
                    this.f8947b = new AmazonS3Exception(m62365a());
                } else if (str2.equals("RequestId")) {
                    this.f8949d = m62365a();
                } else if (str2.equals("HostId")) {
                    this.f8948c = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$InitiateMultipartUploadHandler */
    /* loaded from: classes2.dex */
    public static class InitiateMultipartUploadHandler extends AbstractHandler {

        /* renamed from: a */
        private final InitiateMultipartUploadResult f8985a = new InitiateMultipartUploadResult();

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
        }

        /* renamed from: c */
        public InitiateMultipartUploadResult m62172c() {
            return this.f8985a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (!m62364a("InitiateMultipartUploadResult")) {
                return;
            }
            if (str2.equals("Bucket")) {
                this.f8985a.m62882a(m62365a());
            } else if (str2.equals("Key")) {
                this.f8985a.m62878b(m62365a());
            } else if (str2.equals("UploadId")) {
                this.f8985a.m62876c(m62365a());
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListMultipartUploadsHandler */
    /* loaded from: classes2.dex */
    public static class ListMultipartUploadsHandler extends AbstractHandler {

        /* renamed from: a */
        private final MultipartUploadListing f9017a = new MultipartUploadListing();

        /* renamed from: b */
        private MultipartUpload f9018b;

        /* renamed from: c */
        private Owner f9019c;

        /* renamed from: c */
        public MultipartUploadListing m62165c() {
            return this.f9017a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListMultipartUploadsResult")) {
                if (str2.equals("Upload")) {
                    this.f9018b = new MultipartUpload();
                }
            } else if (!m62364a("ListMultipartUploadsResult", "Upload")) {
            } else {
                if (str2.equals("Owner") || str2.equals("Initiator")) {
                    this.f9019c = new Owner();
                }
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListMultipartUploadsResult")) {
                if (str2.equals("Bucket")) {
                    this.f9017a.m62707a(m62365a());
                } else if (str2.equals("KeyMarker")) {
                    this.f9017a.m62703b(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("Delimiter")) {
                    this.f9017a.m62692g(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("Prefix")) {
                    this.f9017a.m62690h(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("UploadIdMarker")) {
                    this.f9017a.m62700c(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("NextKeyMarker")) {
                    this.f9017a.m62698d(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("NextUploadIdMarker")) {
                    this.f9017a.m62696e(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("MaxUploads")) {
                    this.f9017a.m62708a(Integer.parseInt(m62365a()));
                } else if (str2.equals("EncodingType")) {
                    this.f9017a.m62694f(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("IsTruncated")) {
                    this.f9017a.m62705a(Boolean.parseBoolean(m62365a()));
                } else if (str2.equals("Upload")) {
                    this.f9017a.m62689i().add(this.f9018b);
                    this.f9018b = null;
                }
            } else if (m62364a("ListMultipartUploadsResult", "CommonPrefixes")) {
                if (str2.equals("Prefix")) {
                    this.f9017a.m62688j().add(m62365a());
                }
            } else if (m62364a("ListMultipartUploadsResult", "Upload")) {
                if (str2.equals("Key")) {
                    this.f9018b.m62719a(m62365a());
                } else if (str2.equals("UploadId")) {
                    this.f9018b.m62715b(m62365a());
                } else if (str2.equals("Owner")) {
                    this.f9018b.m62720a(this.f9019c);
                    this.f9019c = null;
                } else if (str2.equals("Initiator")) {
                    this.f9018b.m62716b(this.f9019c);
                    this.f9019c = null;
                } else if (str2.equals("StorageClass")) {
                    this.f9018b.m62713c(m62365a());
                } else if (str2.equals("Initiated")) {
                    this.f9018b.m62718a(ServiceUtils.m63247a(m62365a()));
                }
            } else if (!m62364a("ListMultipartUploadsResult", "Upload", "Owner") && !m62364a("ListMultipartUploadsResult", "Upload", "Initiator")) {
            } else {
                if (str2.equals("ID")) {
                    this.f9019c.setId(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("DisplayName")) {
                    this.f9019c.setDisplayName(XmlResponsesSaxParser.m62221d(m62365a()));
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListPartsHandler */
    /* loaded from: classes2.dex */
    public static class ListPartsHandler extends AbstractHandler {

        /* renamed from: a */
        private final PartListing f9025a = new PartListing();

        /* renamed from: b */
        private PartSummary f9026b;

        /* renamed from: c */
        private Owner f9027c;

        /* renamed from: c */
        public PartListing m62162c() {
            return this.f9025a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (!m62364a("ListPartsResult")) {
                return;
            }
            if (str2.equals("Part")) {
                this.f9026b = new PartSummary();
            } else if (str2.equals("Owner") || str2.equals("Initiator")) {
                this.f9027c = new Owner();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListPartsResult")) {
                if (str2.equals("Bucket")) {
                    this.f9025a.m62675a(m62365a());
                } else if (str2.equals("Key")) {
                    this.f9025a.m62668b(m62365a());
                } else if (str2.equals("UploadId")) {
                    this.f9025a.m62665c(m62365a());
                } else if (str2.equals("Owner")) {
                    this.f9025a.m62676a(this.f9027c);
                    this.f9027c = null;
                } else if (str2.equals("Initiator")) {
                    this.f9025a.m62669b(this.f9027c);
                    this.f9027c = null;
                } else if (str2.equals("StorageClass")) {
                    this.f9025a.m62663d(m62365a());
                } else if (str2.equals("PartNumberMarker")) {
                    this.f9025a.m62677a(m62163a(m62365a()).intValue());
                } else if (str2.equals("NextPartNumberMarker")) {
                    this.f9025a.m62670b(m62163a(m62365a()).intValue());
                } else if (str2.equals("MaxParts")) {
                    this.f9025a.m62666c(m62163a(m62365a()).intValue());
                } else if (str2.equals("EncodingType")) {
                    this.f9025a.m62661e(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("IsTruncated")) {
                    this.f9025a.m62672a(Boolean.parseBoolean(m62365a()));
                } else if (str2.equals("Part")) {
                    this.f9025a.m62653l().add(this.f9026b);
                    this.f9026b = null;
                }
            } else if (m62364a("ListPartsResult", "Part")) {
                if (str2.equals("PartNumber")) {
                    this.f9026b.m62649a(Integer.parseInt(m62365a()));
                } else if (str2.equals("LastModified")) {
                    this.f9026b.m62646a(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("ETag")) {
                    this.f9026b.m62647a(ServiceUtils.m63240e(m62365a()));
                } else if (str2.equals("Size")) {
                    this.f9026b.m62648a(Long.parseLong(m62365a()));
                }
            } else if (!m62364a("ListPartsResult", "Owner") && !m62364a("ListPartsResult", "Initiator")) {
            } else {
                if (str2.equals("ID")) {
                    this.f9027c.setId(XmlResponsesSaxParser.m62221d(m62365a()));
                } else if (str2.equals("DisplayName")) {
                    this.f9027c.setDisplayName(XmlResponsesSaxParser.m62221d(m62365a()));
                }
            }
        }

        /* renamed from: a */
        private Integer m62163a(String str) {
            String d = XmlResponsesSaxParser.m62221d(m62365a());
            if (d == null) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(d));
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketReplicationConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketReplicationConfigurationHandler extends AbstractHandler {

        /* renamed from: e */
        private static final String f8924e = "ReplicationConfiguration";

        /* renamed from: f */
        private static final String f8925f = "Role";

        /* renamed from: g */
        private static final String f8926g = "Rule";

        /* renamed from: h */
        private static final String f8927h = "Destination";

        /* renamed from: i */
        private static final String f8928i = "ID";

        /* renamed from: j */
        private static final String f8929j = "Prefix";

        /* renamed from: k */
        private static final String f8930k = "Status";

        /* renamed from: l */
        private static final String f8931l = "Bucket";

        /* renamed from: m */
        private static final String f8932m = "StorageClass";

        /* renamed from: a */
        private final BucketReplicationConfiguration f8933a = new BucketReplicationConfiguration();

        /* renamed from: b */
        private String f8934b;

        /* renamed from: c */
        private ReplicationRule f8935c;

        /* renamed from: d */
        private ReplicationDestinationConfig f8936d;

        /* renamed from: c */
        public BucketReplicationConfiguration m62191c() {
            return this.f8933a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a(f8924e)) {
                if (str2.equals(f8926g)) {
                    this.f8935c = new ReplicationRule();
                }
            } else if (m62364a(f8924e, f8926g) && str2.equals(f8927h)) {
                this.f8936d = new ReplicationDestinationConfig();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a(f8924e)) {
                if (str2.equals(f8926g)) {
                    this.f8933a.addRule(this.f8934b, this.f8935c);
                    this.f8935c = null;
                    this.f8934b = null;
                    this.f8936d = null;
                } else if (str2.equals(f8925f)) {
                    this.f8933a.setRoleARN(m62365a());
                }
            } else if (m62364a(f8924e, f8926g)) {
                if (str2.equals(f8928i)) {
                    this.f8934b = m62365a();
                } else if (str2.equals(f8929j)) {
                    this.f8935c.m62588a(m62365a());
                } else if (str2.equals(f8930k)) {
                    this.f8935c.m62582c(m62365a());
                } else if (str2.equals(f8927h)) {
                    this.f8935c.m62590a(this.f8936d);
                }
            } else if (!m62364a(f8924e, f8926g, f8927h)) {
            } else {
                if (str2.equals(f8931l)) {
                    this.f8936d.m62597a(m62365a());
                } else if (str2.equals(f8932m)) {
                    this.f8936d.m62593c(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketTaggingConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketTaggingConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketTaggingConfiguration f8937a = new BucketTaggingConfiguration();

        /* renamed from: b */
        private Map<String, String> f8938b;

        /* renamed from: c */
        private String f8939c;

        /* renamed from: d */
        private String f8940d;

        /* renamed from: c */
        public BucketTaggingConfiguration m62190c() {
            return this.f8937a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("Tagging") && str2.equals("TagSet")) {
                this.f8938b = new HashMap();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            String str4;
            if (m62364a("Tagging")) {
                if (str2.equals("TagSet")) {
                    this.f8937a.getAllTagSets().add(new TagSet(this.f8938b));
                    this.f8938b = null;
                }
            } else if (m62364a("Tagging", "TagSet")) {
                if (str2.equals("Tag")) {
                    String str5 = this.f8939c;
                    if (!(str5 == null || (str4 = this.f8940d) == null)) {
                        this.f8938b.put(str5, str4);
                    }
                    this.f8939c = null;
                    this.f8940d = null;
                }
            } else if (!m62364a("Tagging", "TagSet", "Tag")) {
            } else {
                if (str2.equals("Key")) {
                    this.f8939c = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8940d = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$GetObjectTaggingHandler */
    /* loaded from: classes2.dex */
    public static class GetObjectTaggingHandler extends AbstractHandler {

        /* renamed from: a */
        private GetObjectTaggingResult f8981a;

        /* renamed from: b */
        private List<Tag> f8982b;

        /* renamed from: c */
        private String f8983c;

        /* renamed from: d */
        private String f8984d;

        /* renamed from: c */
        public GetObjectTaggingResult m62173c() {
            return this.f8981a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("Tagging") && str2.equals("TagSet")) {
                this.f8982b = new ArrayList();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("Tagging") && str2.equals("TagSet")) {
                this.f8981a = new GetObjectTaggingResult(this.f8982b);
                this.f8982b = null;
            }
            if (m62364a("Tagging", "TagSet")) {
                if (str2.equals("Tag")) {
                    this.f8982b.add(new Tag(this.f8984d, this.f8983c));
                    this.f8984d = null;
                    this.f8983c = null;
                }
            } else if (!m62364a("Tagging", "TagSet", "Tag")) {
            } else {
                if (str2.equals("Key")) {
                    this.f8984d = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8983c = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$DeleteObjectsHandler */
    /* loaded from: classes2.dex */
    public static class DeleteObjectsHandler extends AbstractHandler {

        /* renamed from: a */
        private final DeleteObjectsResponse f8957a = new DeleteObjectsResponse();

        /* renamed from: b */
        private DeleteObjectsResult.DeletedObject f8958b = null;

        /* renamed from: c */
        private MultiObjectDeleteException.DeleteError f8959c = null;

        /* renamed from: c */
        public DeleteObjectsResponse m62177c() {
            return this.f8957a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (!m62364a("DeleteResult")) {
                return;
            }
            if (str2.equals("Deleted")) {
                this.f8958b = new DeleteObjectsResult.DeletedObject();
            } else if (str2.equals("Error")) {
                this.f8959c = new MultiObjectDeleteException.DeleteError();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("DeleteResult")) {
                if (str2.equals("Deleted")) {
                    this.f8957a.m63326a().add(this.f8958b);
                    this.f8958b = null;
                } else if (str2.equals("Error")) {
                    this.f8957a.m63324b().add(this.f8959c);
                    this.f8959c = null;
                }
            } else if (m62364a("DeleteResult", "Deleted")) {
                if (str2.equals("Key")) {
                    this.f8958b.setKey(m62365a());
                } else if (str2.equals("VersionId")) {
                    this.f8958b.setVersionId(m62365a());
                } else if (str2.equals("DeleteMarker")) {
                    this.f8958b.setDeleteMarker(m62365a().equals("true"));
                } else if (str2.equals("DeleteMarkerVersionId")) {
                    this.f8958b.setDeleteMarkerVersionId(m62365a());
                }
            } else if (!m62364a("DeleteResult", "Error")) {
            } else {
                if (str2.equals("Key")) {
                    this.f8959c.m62728a(m62365a());
                } else if (str2.equals("VersionId")) {
                    this.f8959c.m62726b(m62365a());
                } else if (str2.equals("Code")) {
                    this.f8959c.m62724c(m62365a());
                } else if (str2.equals("Message")) {
                    this.f8959c.m62722d(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketLifecycleConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketLifecycleConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final BucketLifecycleConfiguration f8913a = new BucketLifecycleConfiguration(new ArrayList());

        /* renamed from: b */
        private BucketLifecycleConfiguration.Rule f8914b;

        /* renamed from: c */
        private BucketLifecycleConfiguration.Transition f8915c;

        /* renamed from: d */
        private BucketLifecycleConfiguration.NoncurrentVersionTransition f8916d;

        /* renamed from: e */
        private AbortIncompleteMultipartUpload f8917e;

        /* renamed from: f */
        private LifecycleFilter f8918f;

        /* renamed from: g */
        private List<LifecycleFilterPredicate> f8919g;

        /* renamed from: h */
        private String f8920h;

        /* renamed from: i */
        private String f8921i;

        /* renamed from: c */
        public BucketLifecycleConfiguration m62194c() {
            return this.f8913a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("LifecycleConfiguration")) {
                if (str2.equals("Rule")) {
                    this.f8914b = new BucketLifecycleConfiguration.Rule();
                }
            } else if (m62364a("LifecycleConfiguration", "Rule")) {
                if (str2.equals("Transition")) {
                    this.f8915c = new BucketLifecycleConfiguration.Transition();
                } else if (str2.equals("NoncurrentVersionTransition")) {
                    this.f8916d = new BucketLifecycleConfiguration.NoncurrentVersionTransition();
                } else if (str2.equals("AbortIncompleteMultipartUpload")) {
                    this.f8917e = new AbortIncompleteMultipartUpload();
                } else if (str2.equals("Filter")) {
                    this.f8918f = new LifecycleFilter();
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Filter") && str2.equals("And")) {
                this.f8919g = new ArrayList();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("LifecycleConfiguration")) {
                if (str2.equals("Rule")) {
                    this.f8913a.getRules().add(this.f8914b);
                    this.f8914b = null;
                }
            } else if (m62364a("LifecycleConfiguration", "Rule")) {
                if (str2.equals("ID")) {
                    this.f8914b.setId(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f8914b.setPrefix(m62365a());
                } else if (str2.equals("Status")) {
                    this.f8914b.setStatus(m62365a());
                } else if (str2.equals("Transition")) {
                    this.f8914b.addTransition(this.f8915c);
                    this.f8915c = null;
                } else if (str2.equals("NoncurrentVersionTransition")) {
                    this.f8914b.addNoncurrentVersionTransition(this.f8916d);
                    this.f8916d = null;
                } else if (str2.equals("AbortIncompleteMultipartUpload")) {
                    this.f8914b.setAbortIncompleteMultipartUpload(this.f8917e);
                    this.f8917e = null;
                } else if (str2.equals("Filter")) {
                    this.f8914b.setFilter(this.f8918f);
                    this.f8918f = null;
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Expiration")) {
                if (str2.equals("Date")) {
                    this.f8914b.setExpirationDate(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("Days")) {
                    this.f8914b.setExpirationInDays(Integer.parseInt(m62365a()));
                } else if (str2.equals("ExpiredObjectDeleteMarker") && "true".equals(m62365a())) {
                    this.f8914b.setExpiredObjectDeleteMarker(true);
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Transition")) {
                if (str2.equals("StorageClass")) {
                    this.f8915c.setStorageClass(m62365a());
                } else if (str2.equals("Date")) {
                    this.f8915c.setDate(ServiceUtils.m63247a(m62365a()));
                } else if (str2.equals("Days")) {
                    this.f8915c.setDays(Integer.parseInt(m62365a()));
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "NoncurrentVersionExpiration")) {
                if (str2.equals("NoncurrentDays")) {
                    this.f8914b.setNoncurrentVersionExpirationInDays(Integer.parseInt(m62365a()));
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "NoncurrentVersionTransition")) {
                if (str2.equals("StorageClass")) {
                    this.f8916d.setStorageClass(m62365a());
                } else if (str2.equals("NoncurrentDays")) {
                    this.f8916d.setDays(Integer.parseInt(m62365a()));
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "AbortIncompleteMultipartUpload")) {
                if (str2.equals("DaysAfterInitiation")) {
                    this.f8917e.setDaysAfterInitiation(Integer.parseInt(m62365a()));
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f8918f.setPredicate(new LifecyclePrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8918f.setPredicate(new LifecycleTagPredicate(new Tag(this.f8920h, this.f8921i)));
                    this.f8920h = null;
                    this.f8921i = null;
                } else if (str2.equals("And")) {
                    this.f8918f.setPredicate(new LifecycleAndOperator(this.f8919g));
                    this.f8919g = null;
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Filter", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8920h = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8921i = m62365a();
                }
            } else if (m62364a("LifecycleConfiguration", "Rule", "Filter", "And")) {
                if (str2.equals("Prefix")) {
                    this.f8919g.add(new LifecyclePrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8919g.add(new LifecycleTagPredicate(new Tag(this.f8920h, this.f8921i)));
                    this.f8920h = null;
                    this.f8921i = null;
                }
            } else if (!m62364a("LifecycleConfiguration", "Rule", "Filter", "And", "Tag")) {
            } else {
                if (str2.equals("Key")) {
                    this.f8920h = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8921i = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$BucketCrossOriginConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class BucketCrossOriginConfigurationHandler extends AbstractHandler {

        /* renamed from: b */
        private CORSRule f8908b;

        /* renamed from: a */
        private final BucketCrossOriginConfiguration f8907a = new BucketCrossOriginConfiguration(new ArrayList());

        /* renamed from: c */
        private List<CORSRule.AllowedMethods> f8909c = null;

        /* renamed from: d */
        private List<String> f8910d = null;

        /* renamed from: e */
        private List<String> f8911e = null;

        /* renamed from: f */
        private List<String> f8912f = null;

        /* renamed from: c */
        public BucketCrossOriginConfiguration m62195c() {
            return this.f8907a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("CORSConfiguration")) {
                if (str2.equals("CORSRule")) {
                    this.f8908b = new CORSRule();
                }
            } else if (!m62364a("CORSConfiguration", "CORSRule")) {
            } else {
                if (str2.equals("AllowedOrigin")) {
                    if (this.f8910d == null) {
                        this.f8910d = new ArrayList();
                    }
                } else if (str2.equals("AllowedMethod")) {
                    if (this.f8909c == null) {
                        this.f8909c = new ArrayList();
                    }
                } else if (str2.equals("ExposeHeader")) {
                    if (this.f8911e == null) {
                        this.f8911e = new ArrayList();
                    }
                } else if (str2.equals("AllowedHeader") && this.f8912f == null) {
                    this.f8912f = new LinkedList();
                }
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("CORSConfiguration")) {
                if (str2.equals("CORSRule")) {
                    this.f8908b.m62936g(this.f8912f);
                    this.f8908b.m62953a(this.f8909c);
                    this.f8908b.m62944c(this.f8910d);
                    this.f8908b.m62939e(this.f8911e);
                    this.f8912f = null;
                    this.f8909c = null;
                    this.f8910d = null;
                    this.f8911e = null;
                    this.f8907a.getRules().add(this.f8908b);
                    this.f8908b = null;
                }
            } else if (!m62364a("CORSConfiguration", "CORSRule")) {
            } else {
                if (str2.equals("ID")) {
                    this.f8908b.m62954a(m62365a());
                } else if (str2.equals("AllowedOrigin")) {
                    this.f8910d.add(m62365a());
                } else if (str2.equals("AllowedMethod")) {
                    this.f8909c.add(CORSRule.AllowedMethods.fromValue(m62365a()));
                } else if (str2.equals("MaxAgeSeconds")) {
                    this.f8908b.m62955a(Integer.parseInt(m62365a()));
                } else if (str2.equals("ExposeHeader")) {
                    this.f8911e.add(m62365a());
                } else if (str2.equals("AllowedHeader")) {
                    this.f8912f.add(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$GetBucketMetricsConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class GetBucketMetricsConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final MetricsConfiguration f8976a = new MetricsConfiguration();

        /* renamed from: b */
        private MetricsFilter f8977b;

        /* renamed from: c */
        private List<MetricsFilterPredicate> f8978c;

        /* renamed from: d */
        private String f8979d;

        /* renamed from: e */
        private String f8980e;

        /* renamed from: c */
        public GetBucketMetricsConfigurationResult m62174c() {
            return new GetBucketMetricsConfigurationResult().withMetricsConfiguration(this.f8976a);
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("MetricsConfiguration")) {
                if (str2.equals("Filter")) {
                    this.f8977b = new MetricsFilter();
                }
            } else if (m62364a("MetricsConfiguration", "Filter") && str2.equals("And")) {
                this.f8978c = new ArrayList();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("MetricsConfiguration")) {
                if (str2.equals("Id")) {
                    this.f8976a.setId(m62365a());
                } else if (str2.equals("Filter")) {
                    this.f8976a.setFilter(this.f8977b);
                    this.f8977b = null;
                }
            } else if (m62364a("MetricsConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f8977b.setPredicate(new MetricsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8977b.setPredicate(new MetricsTagPredicate(new Tag(this.f8979d, this.f8980e)));
                    this.f8979d = null;
                    this.f8980e = null;
                } else if (str2.equals("And")) {
                    this.f8977b.setPredicate(new MetricsAndOperator(this.f8978c));
                    this.f8978c = null;
                }
            } else if (m62364a("MetricsConfiguration", "Filter", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8979d = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8980e = m62365a();
                }
            } else if (m62364a("MetricsConfiguration", "Filter", "And")) {
                if (str2.equals("Prefix")) {
                    this.f8978c.add(new MetricsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8978c.add(new MetricsTagPredicate(new Tag(this.f8979d, this.f8980e)));
                    this.f8979d = null;
                    this.f8980e = null;
                }
            } else if (!m62364a("MetricsConfiguration", "Filter", "And", "Tag")) {
            } else {
                if (str2.equals("Key")) {
                    this.f8979d = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8980e = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListBucketMetricsConfigurationsHandler */
    /* loaded from: classes2.dex */
    public static class ListBucketMetricsConfigurationsHandler extends AbstractHandler {

        /* renamed from: a */
        private final ListBucketMetricsConfigurationsResult f9011a = new ListBucketMetricsConfigurationsResult();

        /* renamed from: b */
        private MetricsConfiguration f9012b;

        /* renamed from: c */
        private MetricsFilter f9013c;

        /* renamed from: d */
        private List<MetricsFilterPredicate> f9014d;

        /* renamed from: e */
        private String f9015e;

        /* renamed from: f */
        private String f9016f;

        /* renamed from: c */
        public ListBucketMetricsConfigurationsResult m62166c() {
            return this.f9011a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListMetricsConfigurationsResult")) {
                if (str2.equals("MetricsConfiguration")) {
                    this.f9012b = new MetricsConfiguration();
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration")) {
                if (str2.equals("Filter")) {
                    this.f9013c = new MetricsFilter();
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration", "Filter") && str2.equals("And")) {
                this.f9014d = new ArrayList();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListMetricsConfigurationsResult")) {
                if (str2.equals("MetricsConfiguration")) {
                    if (this.f9011a.getMetricsConfigurationList() == null) {
                        this.f9011a.setMetricsConfigurationList(new ArrayList());
                    }
                    this.f9011a.getMetricsConfigurationList().add(this.f9012b);
                    this.f9012b = null;
                } else if (str2.equals("IsTruncated")) {
                    this.f9011a.setTruncated("true".equals(m62365a()));
                } else if (str2.equals("ContinuationToken")) {
                    this.f9011a.setContinuationToken(m62365a());
                } else if (str2.equals("NextContinuationToken")) {
                    this.f9011a.setNextContinuationToken(m62365a());
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration")) {
                if (str2.equals("Id")) {
                    this.f9012b.setId(m62365a());
                } else if (str2.equals("Filter")) {
                    this.f9012b.setFilter(this.f9013c);
                    this.f9013c = null;
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f9013c.setPredicate(new MetricsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f9013c.setPredicate(new MetricsTagPredicate(new Tag(this.f9015e, this.f9016f)));
                    this.f9015e = null;
                    this.f9016f = null;
                } else if (str2.equals("And")) {
                    this.f9013c.setPredicate(new MetricsAndOperator(this.f9014d));
                    this.f9014d = null;
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration", "Filter", "Tag")) {
                if (str2.equals("Key")) {
                    this.f9015e = m62365a();
                } else if (str2.equals("Value")) {
                    this.f9016f = m62365a();
                }
            } else if (m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration", "Filter", "And")) {
                if (str2.equals("Prefix")) {
                    this.f9014d.add(new MetricsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f9014d.add(new MetricsTagPredicate(new Tag(this.f9015e, this.f9016f)));
                    this.f9015e = null;
                    this.f9016f = null;
                }
            } else if (!m62364a("ListMetricsConfigurationsResult", "MetricsConfiguration", "Filter", "And", "Tag")) {
            } else {
                if (str2.equals("Key")) {
                    this.f9015e = m62365a();
                } else if (str2.equals("Value")) {
                    this.f9016f = m62365a();
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$GetBucketAnalyticsConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class GetBucketAnalyticsConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final AnalyticsConfiguration f8960a = new AnalyticsConfiguration();

        /* renamed from: b */
        private AnalyticsFilter f8961b;

        /* renamed from: c */
        private List<AnalyticsFilterPredicate> f8962c;

        /* renamed from: d */
        private StorageClassAnalysis f8963d;

        /* renamed from: e */
        private StorageClassAnalysisDataExport f8964e;

        /* renamed from: f */
        private AnalyticsExportDestination f8965f;

        /* renamed from: g */
        private AnalyticsS3BucketDestination f8966g;

        /* renamed from: h */
        private String f8967h;

        /* renamed from: i */
        private String f8968i;

        /* renamed from: c */
        public GetBucketAnalyticsConfigurationResult m62176c() {
            return new GetBucketAnalyticsConfigurationResult().withAnalyticsConfiguration(this.f8960a);
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("AnalyticsConfiguration")) {
                if (str2.equals("Filter")) {
                    this.f8961b = new AnalyticsFilter();
                } else if (str2.equals("StorageClassAnalysis")) {
                    this.f8963d = new StorageClassAnalysis();
                }
            } else if (m62364a("AnalyticsConfiguration", "Filter")) {
                if (str2.equals("And")) {
                    this.f8962c = new ArrayList();
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis")) {
                if (str2.equals("DataExport")) {
                    this.f8964e = new StorageClassAnalysisDataExport();
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis", "DataExport")) {
                if (str2.equals("Destination")) {
                    this.f8965f = new AnalyticsExportDestination();
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination") && str2.equals("S3BucketDestination")) {
                this.f8966g = new AnalyticsS3BucketDestination();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("AnalyticsConfiguration")) {
                if (str2.equals("Id")) {
                    this.f8960a.setId(m62365a());
                } else if (str2.equals("Filter")) {
                    this.f8960a.setFilter(this.f8961b);
                } else if (str2.equals("StorageClassAnalysis")) {
                    this.f8960a.setStorageClassAnalysis(this.f8963d);
                }
            } else if (m62364a("AnalyticsConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f8961b.setPredicate(new AnalyticsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8961b.setPredicate(new AnalyticsTagPredicate(new Tag(this.f8967h, this.f8968i)));
                    this.f8967h = null;
                    this.f8968i = null;
                } else if (str2.equals("And")) {
                    this.f8961b.setPredicate(new AnalyticsAndOperator(this.f8962c));
                    this.f8962c = null;
                }
            } else if (m62364a("AnalyticsConfiguration", "Filter", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8967h = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8968i = m62365a();
                }
            } else if (m62364a("AnalyticsConfiguration", "Filter", "And")) {
                if (str2.equals("Prefix")) {
                    this.f8962c.add(new AnalyticsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8962c.add(new AnalyticsTagPredicate(new Tag(this.f8967h, this.f8968i)));
                    this.f8967h = null;
                    this.f8968i = null;
                }
            } else if (m62364a("AnalyticsConfiguration", "Filter", "And", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8967h = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8968i = m62365a();
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis")) {
                if (str2.equals("DataExport")) {
                    this.f8963d.setDataExport(this.f8964e);
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis", "DataExport")) {
                if (str2.equals("OutputSchemaVersion")) {
                    this.f8964e.setOutputSchemaVersion(m62365a());
                } else if (str2.equals("Destination")) {
                    this.f8964e.setDestination(this.f8965f);
                }
            } else if (m62364a("AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination")) {
                if (str2.equals("S3BucketDestination")) {
                    this.f8965f.setS3BucketDestination(this.f8966g);
                }
            } else if (!m62364a("AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination", "S3BucketDestination")) {
            } else {
                if (str2.equals("Format")) {
                    this.f8966g.setFormat(m62365a());
                } else if (str2.equals("BucketAccountId")) {
                    this.f8966g.setBucketAccountId(m62365a());
                } else if (str2.equals("Bucket")) {
                    this.f8966g.setBucketArn(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f8966g.setPrefix(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListBucketAnalyticsConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class ListBucketAnalyticsConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final ListBucketAnalyticsConfigurationsResult f8989a = new ListBucketAnalyticsConfigurationsResult();

        /* renamed from: b */
        private AnalyticsConfiguration f8990b;

        /* renamed from: c */
        private AnalyticsFilter f8991c;

        /* renamed from: d */
        private List<AnalyticsFilterPredicate> f8992d;

        /* renamed from: e */
        private StorageClassAnalysis f8993e;

        /* renamed from: f */
        private StorageClassAnalysisDataExport f8994f;

        /* renamed from: g */
        private AnalyticsExportDestination f8995g;

        /* renamed from: h */
        private AnalyticsS3BucketDestination f8996h;

        /* renamed from: i */
        private String f8997i;

        /* renamed from: j */
        private String f8998j;

        /* renamed from: c */
        public ListBucketAnalyticsConfigurationsResult m62169c() {
            return this.f8989a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListBucketAnalyticsConfigurationsResult")) {
                if (str2.equals("AnalyticsConfiguration")) {
                    this.f8990b = new AnalyticsConfiguration();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration")) {
                if (str2.equals("Filter")) {
                    this.f8991c = new AnalyticsFilter();
                } else if (str2.equals("StorageClassAnalysis")) {
                    this.f8993e = new StorageClassAnalysis();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "Filter")) {
                if (str2.equals("And")) {
                    this.f8992d = new ArrayList();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis")) {
                if (str2.equals("DataExport")) {
                    this.f8994f = new StorageClassAnalysisDataExport();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis", "DataExport")) {
                if (str2.equals("Destination")) {
                    this.f8995g = new AnalyticsExportDestination();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination") && str2.equals("S3BucketDestination")) {
                this.f8996h = new AnalyticsS3BucketDestination();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListBucketAnalyticsConfigurationsResult")) {
                if (str2.equals("AnalyticsConfiguration")) {
                    if (this.f8989a.getAnalyticsConfigurationList() == null) {
                        this.f8989a.setAnalyticsConfigurationList(new ArrayList());
                    }
                    this.f8989a.getAnalyticsConfigurationList().add(this.f8990b);
                    this.f8990b = null;
                } else if (str2.equals("IsTruncated")) {
                    this.f8989a.setTruncated("true".equals(m62365a()));
                } else if (str2.equals("ContinuationToken")) {
                    this.f8989a.setContinuationToken(m62365a());
                } else if (str2.equals("NextContinuationToken")) {
                    this.f8989a.setNextContinuationToken(m62365a());
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration")) {
                if (str2.equals("Id")) {
                    this.f8990b.setId(m62365a());
                } else if (str2.equals("Filter")) {
                    this.f8990b.setFilter(this.f8991c);
                } else if (str2.equals("StorageClassAnalysis")) {
                    this.f8990b.setStorageClassAnalysis(this.f8993e);
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f8991c.setPredicate(new AnalyticsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8991c.setPredicate(new AnalyticsTagPredicate(new Tag(this.f8997i, this.f8998j)));
                    this.f8997i = null;
                    this.f8998j = null;
                } else if (str2.equals("And")) {
                    this.f8991c.setPredicate(new AnalyticsAndOperator(this.f8992d));
                    this.f8992d = null;
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "Filter", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8997i = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8998j = m62365a();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "Filter", "And")) {
                if (str2.equals("Prefix")) {
                    this.f8992d.add(new AnalyticsPrefixPredicate(m62365a()));
                } else if (str2.equals("Tag")) {
                    this.f8992d.add(new AnalyticsTagPredicate(new Tag(this.f8997i, this.f8998j)));
                    this.f8997i = null;
                    this.f8998j = null;
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "Filter", "And", "Tag")) {
                if (str2.equals("Key")) {
                    this.f8997i = m62365a();
                } else if (str2.equals("Value")) {
                    this.f8998j = m62365a();
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis")) {
                if (str2.equals("DataExport")) {
                    this.f8993e.setDataExport(this.f8994f);
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis", "DataExport")) {
                if (str2.equals("OutputSchemaVersion")) {
                    this.f8994f.setOutputSchemaVersion(m62365a());
                } else if (str2.equals("Destination")) {
                    this.f8994f.setDestination(this.f8995g);
                }
            } else if (m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination")) {
                if (str2.equals("S3BucketDestination")) {
                    this.f8995g.setS3BucketDestination(this.f8996h);
                }
            } else if (!m62364a("ListBucketAnalyticsConfigurationsResult", "AnalyticsConfiguration", "StorageClassAnalysis", "DataExport", "Destination", "S3BucketDestination")) {
            } else {
                if (str2.equals("Format")) {
                    this.f8996h.setFormat(m62365a());
                } else if (str2.equals("BucketAccountId")) {
                    this.f8996h.setBucketAccountId(m62365a());
                } else if (str2.equals("Bucket")) {
                    this.f8996h.setBucketArn(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f8996h.setPrefix(m62365a());
                }
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$GetBucketInventoryConfigurationHandler */
    /* loaded from: classes2.dex */
    public static class GetBucketInventoryConfigurationHandler extends AbstractHandler {

        /* renamed from: a */
        private final GetBucketInventoryConfigurationResult f8969a = new GetBucketInventoryConfigurationResult();

        /* renamed from: b */
        private final InventoryConfiguration f8970b = new InventoryConfiguration();

        /* renamed from: c */
        private List<String> f8971c;

        /* renamed from: d */
        private InventoryDestination f8972d;

        /* renamed from: e */
        private InventoryFilter f8973e;

        /* renamed from: f */
        private InventoryS3BucketDestination f8974f;

        /* renamed from: g */
        private InventorySchedule f8975g;

        /* renamed from: c */
        public GetBucketInventoryConfigurationResult m62175c() {
            return this.f8969a.m62900b(this.f8970b);
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("InventoryConfiguration")) {
                if (str2.equals("Destination")) {
                    this.f8972d = new InventoryDestination();
                } else if (str2.equals("Filter")) {
                    this.f8973e = new InventoryFilter();
                } else if (str2.equals("Schedule")) {
                    this.f8975g = new InventorySchedule();
                } else if (str2.equals("OptionalFields")) {
                    this.f8971c = new ArrayList();
                }
            } else if (m62364a("InventoryConfiguration", "Destination") && str2.equals("S3BucketDestination")) {
                this.f8974f = new InventoryS3BucketDestination();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("InventoryConfiguration")) {
                if (str2.equals("Id")) {
                    this.f8970b.setId(m62365a());
                } else if (str2.equals("Destination")) {
                    this.f8970b.setDestination(this.f8972d);
                    this.f8972d = null;
                } else if (str2.equals("IsEnabled")) {
                    this.f8970b.setEnabled(Boolean.valueOf("true".equals(m62365a())));
                } else if (str2.equals("Filter")) {
                    this.f8970b.setInventoryFilter(this.f8973e);
                    this.f8973e = null;
                } else if (str2.equals("IncludedObjectVersions")) {
                    this.f8970b.setIncludedObjectVersions(m62365a());
                } else if (str2.equals("Schedule")) {
                    this.f8970b.setSchedule(this.f8975g);
                    this.f8975g = null;
                } else if (str2.equals("OptionalFields")) {
                    this.f8970b.setOptionalFields(this.f8971c);
                    this.f8971c = null;
                }
            } else if (m62364a("InventoryConfiguration", "Destination")) {
                if (str2.equals("S3BucketDestination")) {
                    this.f8972d.setS3BucketDestination(this.f8974f);
                    this.f8974f = null;
                }
            } else if (m62364a("InventoryConfiguration", "Destination", "S3BucketDestination")) {
                if (str2.equals("AccountId")) {
                    this.f8974f.setAccountId(m62365a());
                } else if (str2.equals("Bucket")) {
                    this.f8974f.setBucketArn(m62365a());
                } else if (str2.equals("Format")) {
                    this.f8974f.setFormat(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f8974f.setPrefix(m62365a());
                }
            } else if (m62364a("InventoryConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f8973e.setPredicate(new InventoryPrefixPredicate(m62365a()));
                }
            } else if (m62364a("InventoryConfiguration", "Schedule")) {
                if (str2.equals("Frequency")) {
                    this.f8975g.setFrequency(m62365a());
                }
            } else if (m62364a("InventoryConfiguration", "OptionalFields") && str2.equals("Field")) {
                this.f8971c.add(m62365a());
            }
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.XmlResponsesSaxParser$ListBucketInventoryConfigurationsHandler */
    /* loaded from: classes2.dex */
    public static class ListBucketInventoryConfigurationsHandler extends AbstractHandler {

        /* renamed from: a */
        private final ListBucketInventoryConfigurationsResult f9004a = new ListBucketInventoryConfigurationsResult();

        /* renamed from: b */
        private InventoryConfiguration f9005b;

        /* renamed from: c */
        private List<String> f9006c;

        /* renamed from: d */
        private InventoryDestination f9007d;

        /* renamed from: e */
        private InventoryFilter f9008e;

        /* renamed from: f */
        private InventoryS3BucketDestination f9009f;

        /* renamed from: g */
        private InventorySchedule f9010g;

        /* renamed from: c */
        public ListBucketInventoryConfigurationsResult m62167c() {
            return this.f9004a;
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62159a(String str, String str2, String str3, Attributes attributes) {
            if (m62364a("ListInventoryConfigurationsResult")) {
                if (str2.equals("InventoryConfiguration")) {
                    this.f9005b = new InventoryConfiguration();
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration")) {
                if (str2.equals("Destination")) {
                    this.f9007d = new InventoryDestination();
                } else if (str2.equals("Filter")) {
                    this.f9008e = new InventoryFilter();
                } else if (str2.equals("Schedule")) {
                    this.f9010g = new InventorySchedule();
                } else if (str2.equals("OptionalFields")) {
                    this.f9006c = new ArrayList();
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "Destination") && str2.equals("S3BucketDestination")) {
                this.f9009f = new InventoryS3BucketDestination();
            }
        }

        @Override // com.amazonaws.services.p092s3.model.transform.AbstractHandler
        /* renamed from: a */
        protected void mo62160a(String str, String str2, String str3) {
            if (m62364a("ListInventoryConfigurationsResult")) {
                if (str2.equals("InventoryConfiguration")) {
                    if (this.f9004a.getInventoryConfigurationList() == null) {
                        this.f9004a.setInventoryConfigurationList(new ArrayList());
                    }
                    this.f9004a.getInventoryConfigurationList().add(this.f9005b);
                    this.f9005b = null;
                } else if (str2.equals("IsTruncated")) {
                    this.f9004a.setTruncated("true".equals(m62365a()));
                } else if (str2.equals("ContinuationToken")) {
                    this.f9004a.setContinuationToken(m62365a());
                } else if (str2.equals("NextContinuationToken")) {
                    this.f9004a.setNextContinuationToken(m62365a());
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration")) {
                if (str2.equals("Id")) {
                    this.f9005b.setId(m62365a());
                } else if (str2.equals("Destination")) {
                    this.f9005b.setDestination(this.f9007d);
                    this.f9007d = null;
                } else if (str2.equals("IsEnabled")) {
                    this.f9005b.setEnabled(Boolean.valueOf("true".equals(m62365a())));
                } else if (str2.equals("Filter")) {
                    this.f9005b.setInventoryFilter(this.f9008e);
                    this.f9008e = null;
                } else if (str2.equals("IncludedObjectVersions")) {
                    this.f9005b.setIncludedObjectVersions(m62365a());
                } else if (str2.equals("Schedule")) {
                    this.f9005b.setSchedule(this.f9010g);
                    this.f9010g = null;
                } else if (str2.equals("OptionalFields")) {
                    this.f9005b.setOptionalFields(this.f9006c);
                    this.f9006c = null;
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "Destination")) {
                if (str2.equals("S3BucketDestination")) {
                    this.f9007d.setS3BucketDestination(this.f9009f);
                    this.f9009f = null;
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "Destination", "S3BucketDestination")) {
                if (str2.equals("AccountId")) {
                    this.f9009f.setAccountId(m62365a());
                } else if (str2.equals("Bucket")) {
                    this.f9009f.setBucketArn(m62365a());
                } else if (str2.equals("Format")) {
                    this.f9009f.setFormat(m62365a());
                } else if (str2.equals("Prefix")) {
                    this.f9009f.setPrefix(m62365a());
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "Filter")) {
                if (str2.equals("Prefix")) {
                    this.f9008e.setPredicate(new InventoryPrefixPredicate(m62365a()));
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "Schedule")) {
                if (str2.equals("Frequency")) {
                    this.f9010g.setFrequency(m62365a());
                }
            } else if (m62364a("ListInventoryConfigurationsResult", "InventoryConfiguration", "OptionalFields") && str2.equals("Field")) {
                this.f9006c.add(m62365a());
            }
        }
    }
}
