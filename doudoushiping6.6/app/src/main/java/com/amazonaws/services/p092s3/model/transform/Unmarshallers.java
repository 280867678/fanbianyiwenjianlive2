package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.services.p092s3.internal.DeleteObjectsResponse;
import com.amazonaws.services.p092s3.model.AccessControlList;
import com.amazonaws.services.p092s3.model.Bucket;
import com.amazonaws.services.p092s3.model.BucketAccelerateConfiguration;
import com.amazonaws.services.p092s3.model.BucketCrossOriginConfiguration;
import com.amazonaws.services.p092s3.model.BucketLifecycleConfiguration;
import com.amazonaws.services.p092s3.model.BucketLoggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketReplicationConfiguration;
import com.amazonaws.services.p092s3.model.BucketTaggingConfiguration;
import com.amazonaws.services.p092s3.model.BucketVersioningConfiguration;
import com.amazonaws.services.p092s3.model.BucketWebsiteConfiguration;
import com.amazonaws.services.p092s3.model.DeleteBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.DeleteObjectTaggingResult;
import com.amazonaws.services.p092s3.model.GetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.GetBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.GetObjectTaggingResult;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ListBucketAnalyticsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketInventoryConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListBucketMetricsConfigurationsResult;
import com.amazonaws.services.p092s3.model.ListObjectsV2Result;
import com.amazonaws.services.p092s3.model.MultipartUploadListing;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.Owner;
import com.amazonaws.services.p092s3.model.PartListing;
import com.amazonaws.services.p092s3.model.RequestPaymentConfiguration;
import com.amazonaws.services.p092s3.model.SetBucketAnalyticsConfigurationResult;
import com.amazonaws.services.p092s3.model.SetBucketInventoryConfigurationResult;
import com.amazonaws.services.p092s3.model.SetBucketMetricsConfigurationResult;
import com.amazonaws.services.p092s3.model.SetObjectTaggingResult;
import com.amazonaws.services.p092s3.model.VersionListing;
import com.amazonaws.services.p092s3.model.transform.XmlResponsesSaxParser;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers */
/* loaded from: classes2.dex */
public class Unmarshallers {

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$InputStreamUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class InputStreamUnmarshaller implements Unmarshaller<InputStream, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public InputStream mo62018a(InputStream inputStream) throws Exception {
            return inputStream;
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListBucketsUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListBucketsUnmarshaller implements Unmarshaller<List<Bucket>, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<Bucket> mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62237a(inputStream).m62171c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListBucketsOwnerUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListBucketsOwnerUnmarshaller implements Unmarshaller<Owner, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Owner mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62237a(inputStream).m62170d();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListObjectsUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListObjectsUnmarshaller implements Unmarshaller<ObjectListing, InputStream> {

        /* renamed from: a */
        private final boolean f8897a;

        public ListObjectsUnmarshaller(boolean z) {
            this.f8897a = z;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ObjectListing mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62236a(inputStream, this.f8897a).m62168c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListObjectsV2Unmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListObjectsV2Unmarshaller implements Unmarshaller<ListObjectsV2Result, InputStream> {

        /* renamed from: a */
        private final boolean f8898a;

        public ListObjectsV2Unmarshaller(boolean z) {
            this.f8898a = z;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ListObjectsV2Result mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62230b(inputStream, this.f8898a).m62164c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$VersionListUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class VersionListUnmarshaller implements Unmarshaller<VersionListing, InputStream> {

        /* renamed from: a */
        private final boolean f8899a;

        public VersionListUnmarshaller(boolean z) {
            this.f8899a = z;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public VersionListing mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62224c(inputStream, this.f8899a).m62161c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$AccessControlListUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class AccessControlListUnmarshaller implements Unmarshaller<AccessControlList, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AccessControlList mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62231b(inputStream).m62197c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketLoggingConfigurationnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketLoggingConfigurationnmarshaller implements Unmarshaller<BucketLoggingConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketLoggingConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62225c(inputStream).m62192c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketLocationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketLocationUnmarshaller implements Unmarshaller<String, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo62018a(InputStream inputStream) throws Exception {
            String f = new XmlResponsesSaxParser().m62218f(inputStream);
            return f == null ? "US" : f;
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketVersioningConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketVersioningConfigurationUnmarshaller implements Unmarshaller<BucketVersioningConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketVersioningConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62216g(inputStream).m62189c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketWebsiteConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketWebsiteConfigurationUnmarshaller implements Unmarshaller<BucketWebsiteConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketWebsiteConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62215h(inputStream).m62188c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketReplicationConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketReplicationConfigurationUnmarshaller implements Unmarshaller<BucketReplicationConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketReplicationConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62214i(inputStream).m62191c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketTaggingConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketTaggingConfigurationUnmarshaller implements Unmarshaller<BucketTaggingConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketTaggingConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62213j(inputStream).m62190c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketAccelerateConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketAccelerateConfigurationUnmarshaller implements Unmarshaller<BucketAccelerateConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketAccelerateConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62212k(inputStream).m62196c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$CopyObjectUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class CopyObjectUnmarshaller implements Unmarshaller<XmlResponsesSaxParser.CopyObjectResultHandler, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public XmlResponsesSaxParser.CopyObjectResultHandler mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62210m(inputStream);
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$CompleteMultipartUploadResultUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class CompleteMultipartUploadResultUnmarshaller implements Unmarshaller<XmlResponsesSaxParser.CompleteMultipartUploadHandler, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public XmlResponsesSaxParser.CompleteMultipartUploadHandler mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62209n(inputStream);
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$InitiateMultipartUploadResultUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class InitiateMultipartUploadResultUnmarshaller implements Unmarshaller<InitiateMultipartUploadResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public InitiateMultipartUploadResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62208o(inputStream).m62172c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListMultipartUploadsResultUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListMultipartUploadsResultUnmarshaller implements Unmarshaller<MultipartUploadListing, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public MultipartUploadListing mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62207p(inputStream).m62165c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListPartsResultUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListPartsResultUnmarshaller implements Unmarshaller<PartListing, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public PartListing mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62206q(inputStream).m62162c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$DeleteObjectsResultUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class DeleteObjectsResultUnmarshaller implements Unmarshaller<DeleteObjectsResponse, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DeleteObjectsResponse mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62211l(inputStream).m62177c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketLifecycleConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketLifecycleConfigurationUnmarshaller implements Unmarshaller<BucketLifecycleConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketLifecycleConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62222d(inputStream).m62194c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$BucketCrossOriginConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class BucketCrossOriginConfigurationUnmarshaller implements Unmarshaller<BucketCrossOriginConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BucketCrossOriginConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62220e(inputStream).m62195c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$RequestPaymentConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class RequestPaymentConfigurationUnmarshaller implements Unmarshaller<RequestPaymentConfiguration, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public RequestPaymentConfiguration mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62198y(inputStream).m62158c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$GetObjectTaggingResponseUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class GetObjectTaggingResponseUnmarshaller implements Unmarshaller<GetObjectTaggingResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public GetObjectTaggingResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62205r(inputStream).m62173c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$SetObjectTaggingResponseUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class SetObjectTaggingResponseUnmarshaller implements Unmarshaller<SetObjectTaggingResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public SetObjectTaggingResult mo62018a(InputStream inputStream) throws Exception {
            return new SetObjectTaggingResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$DeleteObjectTaggingResponseUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class DeleteObjectTaggingResponseUnmarshaller implements Unmarshaller<DeleteObjectTaggingResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DeleteObjectTaggingResult mo62018a(InputStream inputStream) throws Exception {
            return new DeleteObjectTaggingResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$GetBucketAnalyticsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class GetBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller<GetBucketAnalyticsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public GetBucketAnalyticsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62202u(inputStream).m62176c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListBucketAnalyticsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller<ListBucketAnalyticsConfigurationsResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ListBucketAnalyticsConfigurationsResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62201v(inputStream).m62169c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$DeleteBucketAnalyticsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class DeleteBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller<DeleteBucketAnalyticsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DeleteBucketAnalyticsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new DeleteBucketAnalyticsConfigurationResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$SetBucketAnalyticsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class SetBucketAnalyticsConfigurationUnmarshaller implements Unmarshaller<SetBucketAnalyticsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public SetBucketAnalyticsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new SetBucketAnalyticsConfigurationResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$GetBucketMetricsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class GetBucketMetricsConfigurationUnmarshaller implements Unmarshaller<GetBucketMetricsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public GetBucketMetricsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62204s(inputStream).m62174c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListBucketMetricsConfigurationsUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListBucketMetricsConfigurationsUnmarshaller implements Unmarshaller<ListBucketMetricsConfigurationsResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ListBucketMetricsConfigurationsResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62203t(inputStream).m62166c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$DeleteBucketMetricsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class DeleteBucketMetricsConfigurationUnmarshaller implements Unmarshaller<DeleteBucketMetricsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DeleteBucketMetricsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new DeleteBucketMetricsConfigurationResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$SetBucketMetricsConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class SetBucketMetricsConfigurationUnmarshaller implements Unmarshaller<SetBucketMetricsConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public SetBucketMetricsConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new SetBucketMetricsConfigurationResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$GetBucketInventoryConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class GetBucketInventoryConfigurationUnmarshaller implements Unmarshaller<GetBucketInventoryConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public GetBucketInventoryConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62200w(inputStream).m62175c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$ListBucketInventoryConfigurationsUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class ListBucketInventoryConfigurationsUnmarshaller implements Unmarshaller<ListBucketInventoryConfigurationsResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ListBucketInventoryConfigurationsResult mo62018a(InputStream inputStream) throws Exception {
            return new XmlResponsesSaxParser().m62199x(inputStream).m62167c();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$DeleteBucketInventoryConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class DeleteBucketInventoryConfigurationUnmarshaller implements Unmarshaller<DeleteBucketInventoryConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DeleteBucketInventoryConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new DeleteBucketInventoryConfigurationResult();
        }
    }

    /* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$SetBucketInventoryConfigurationUnmarshaller */
    /* loaded from: classes2.dex */
    public static final class SetBucketInventoryConfigurationUnmarshaller implements Unmarshaller<SetBucketInventoryConfigurationResult, InputStream> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public SetBucketInventoryConfigurationResult mo62018a(InputStream inputStream) throws Exception {
            return new SetBucketInventoryConfigurationResult();
        }
    }
}
