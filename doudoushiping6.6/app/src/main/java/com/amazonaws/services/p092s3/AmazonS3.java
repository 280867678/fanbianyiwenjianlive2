package com.amazonaws.services.p092s3;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.HttpMethod;
import com.amazonaws.services.p092s3.internal.S3DirectSpi;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.AccessControlList;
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
import com.amazonaws.services.p092s3.model.GetS3AccountOwnerRequest;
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
import com.amazonaws.services.p092s3.model.MultipartUploadListing;
import com.amazonaws.services.p092s3.model.ObjectListing;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.Owner;
import com.amazonaws.services.p092s3.model.PartListing;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.Region;
import com.amazonaws.services.p092s3.model.RestoreObjectRequest;
import com.amazonaws.services.p092s3.model.S3Object;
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
import com.amazonaws.services.p092s3.model.StorageClass;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import com.amazonaws.services.p092s3.model.VersionListing;
import com.amazonaws.services.p092s3.model.analytics.AnalyticsConfiguration;
import com.amazonaws.services.p092s3.model.inventory.InventoryConfiguration;
import com.amazonaws.services.p092s3.model.metrics.MetricsConfiguration;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.Date;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.AmazonS3 */
/* loaded from: classes2.dex */
public interface AmazonS3 extends S3DirectSpi {
    /* renamed from: A */
    BucketAccelerateConfiguration mo63611A(String str) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    AccessControlList mo63562a(GetBucketAclRequest getBucketAclRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    AccessControlList mo63548a(GetObjectAclRequest getObjectAclRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    Bucket mo63578a(CreateBucketRequest createBucketRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    Bucket mo63497a(String str, Region region) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    BucketAccelerateConfiguration mo63563a(GetBucketAccelerateConfigurationRequest getBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    BucketCrossOriginConfiguration mo63560a(GetBucketCrossOriginConfigurationRequest getBucketCrossOriginConfigurationRequest);

    /* renamed from: a */
    BucketLifecycleConfiguration mo63558a(GetBucketLifecycleConfigurationRequest getBucketLifecycleConfigurationRequest);

    /* renamed from: a */
    BucketLoggingConfiguration mo63556a(GetBucketLoggingConfigurationRequest getBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    BucketNotificationConfiguration mo63554a(GetBucketNotificationConfigurationRequest getBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    BucketPolicy mo63553a(GetBucketPolicyRequest getBucketPolicyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    BucketReplicationConfiguration mo63552a(GetBucketReplicationConfigurationRequest getBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    BucketTaggingConfiguration mo63551a(GetBucketTaggingConfigurationRequest getBucketTaggingConfigurationRequest);

    /* renamed from: a */
    BucketVersioningConfiguration mo63550a(GetBucketVersioningConfigurationRequest getBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    BucketWebsiteConfiguration mo63549a(GetBucketWebsiteConfigurationRequest getBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CopyObjectResult mo63579a(CopyObjectRequest copyObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CopyObjectResult mo63479a(String str, String str2, String str3, String str4) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    CopyPartResult mo63280a(CopyPartRequest copyPartRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DeleteBucketAnalyticsConfigurationResult mo63577a(DeleteBucketAnalyticsConfigurationRequest deleteBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    DeleteBucketInventoryConfigurationResult mo63575a(DeleteBucketInventoryConfigurationRequest deleteBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    DeleteBucketMetricsConfigurationResult mo63573a(DeleteBucketMetricsConfigurationRequest deleteBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    DeleteObjectTaggingResult mo63567a(DeleteObjectTaggingRequest deleteObjectTaggingRequest);

    /* renamed from: a */
    DeleteObjectsResult mo63566a(DeleteObjectsRequest deleteObjectsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetBucketAnalyticsConfigurationResult mo63561a(GetBucketAnalyticsConfigurationRequest getBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    GetBucketInventoryConfigurationResult mo63559a(GetBucketInventoryConfigurationRequest getBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    GetBucketMetricsConfigurationResult mo63555a(GetBucketMetricsConfigurationRequest getBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    GetObjectTaggingResult mo63546a(GetObjectTaggingRequest getObjectTaggingRequest);

    /* renamed from: a */
    HeadBucketResult mo63543a(HeadBucketRequest headBucketRequest) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListBucketAnalyticsConfigurationsResult mo63542a(ListBucketAnalyticsConfigurationsRequest listBucketAnalyticsConfigurationsRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    ListBucketInventoryConfigurationsResult mo63541a(ListBucketInventoryConfigurationsRequest listBucketInventoryConfigurationsRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    ListBucketMetricsConfigurationsResult mo63540a(ListBucketMetricsConfigurationsRequest listBucketMetricsConfigurationsRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    ListObjectsV2Result mo63534a(ListObjectsV2Request listObjectsV2Request) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    MultipartUploadListing mo63538a(ListMultipartUploadsRequest listMultipartUploadsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ObjectListing mo63537a(ListNextBatchOfObjectsRequest listNextBatchOfObjectsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ObjectListing mo63535a(ListObjectsRequest listObjectsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ObjectListing mo63531a(ObjectListing objectListing) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ObjectMetadata mo63547a(GetObjectMetadataRequest getObjectMetadataRequest) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    ObjectMetadata mo63278a(GetObjectRequest getObjectRequest, File file) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    Owner mo63606a() throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    Owner mo63544a(GetS3AccountOwnerRequest getS3AccountOwnerRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    PartListing mo63533a(ListPartsRequest listPartsRequest) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    PutObjectResult mo63276a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    PutObjectResult mo63487a(String str, String str2, File file) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    PutObjectResult mo63486a(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) throws AmazonClientException, AmazonServiceException;

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    S3Object mo63279a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SetBucketAnalyticsConfigurationResult mo63526a(SetBucketAnalyticsConfigurationRequest setBucketAnalyticsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetBucketAnalyticsConfigurationResult mo63496a(String str, AnalyticsConfiguration analyticsConfiguration) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetBucketInventoryConfigurationResult mo63524a(SetBucketInventoryConfigurationRequest setBucketInventoryConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetBucketInventoryConfigurationResult mo63495a(String str, InventoryConfiguration inventoryConfiguration) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetBucketMetricsConfigurationResult mo63521a(SetBucketMetricsConfigurationRequest setBucketMetricsConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetBucketMetricsConfigurationResult mo63494a(String str, MetricsConfiguration metricsConfiguration) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    SetObjectTaggingResult mo63513a(SetObjectTaggingRequest setObjectTaggingRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    UploadPartResult mo63275a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VersionListing mo63536a(ListNextBatchOfVersionsRequest listNextBatchOfVersionsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VersionListing mo63532a(ListVersionsRequest listVersionsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VersionListing mo63511a(VersionListing versionListing) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VersionListing mo63478a(String str, String str2, String str3, String str4, String str5, Integer num) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    String mo63557a(GetBucketLocationRequest getBucketLocationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    URL mo63564a(GeneratePresignedUrlRequest generatePresignedUrlRequest) throws AmazonClientException;

    /* renamed from: a */
    URL mo63476a(String str, String str2, Date date) throws AmazonClientException;

    /* renamed from: a */
    URL mo63475a(String str, String str2, Date date, HttpMethod httpMethod) throws AmazonClientException;

    /* renamed from: a */
    List<Bucket> mo63539a(ListBucketsRequest listBucketsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63583a(com.amazonaws.regions.Region region) throws IllegalArgumentException;

    /* renamed from: a */
    void mo63581a(S3ClientOptions s3ClientOptions);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63576a(DeleteBucketCrossOriginConfigurationRequest deleteBucketCrossOriginConfigurationRequest);

    /* renamed from: a */
    void mo63574a(DeleteBucketLifecycleConfigurationRequest deleteBucketLifecycleConfigurationRequest);

    /* renamed from: a */
    void mo63572a(DeleteBucketPolicyRequest deleteBucketPolicyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63571a(DeleteBucketReplicationConfigurationRequest deleteBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    void mo63570a(DeleteBucketRequest deleteBucketRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63569a(DeleteBucketTaggingConfigurationRequest deleteBucketTaggingConfigurationRequest);

    /* renamed from: a */
    void mo63568a(DeleteBucketWebsiteConfigurationRequest deleteBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63392a(DeleteObjectRequest deleteObjectRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63565a(DeleteVersionRequest deleteVersionRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63529a(RestoreObjectRequest restoreObjectRequest) throws AmazonServiceException;

    /* renamed from: a */
    void mo63528a(SetBucketAccelerateConfigurationRequest setBucketAccelerateConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    void mo63527a(SetBucketAclRequest setBucketAclRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63525a(SetBucketCrossOriginConfigurationRequest setBucketCrossOriginConfigurationRequest);

    /* renamed from: a */
    void mo63523a(SetBucketLifecycleConfigurationRequest setBucketLifecycleConfigurationRequest);

    /* renamed from: a */
    void mo63522a(SetBucketLoggingConfigurationRequest setBucketLoggingConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63520a(SetBucketNotificationConfigurationRequest setBucketNotificationConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63519a(SetBucketPolicyRequest setBucketPolicyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63518a(SetBucketReplicationConfigurationRequest setBucketReplicationConfigurationRequest) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    void mo63517a(SetBucketTaggingConfigurationRequest setBucketTaggingConfigurationRequest);

    /* renamed from: a */
    void mo63516a(SetBucketVersioningConfigurationRequest setBucketVersioningConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63515a(SetBucketWebsiteConfigurationRequest setBucketWebsiteConfigurationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63514a(SetObjectAclRequest setObjectAclRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63509a(String str);

    /* renamed from: a */
    void mo63508a(String str, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63506a(String str, BucketAccelerateConfiguration bucketAccelerateConfiguration) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    void mo63505a(String str, BucketCrossOriginConfiguration bucketCrossOriginConfiguration);

    /* renamed from: a */
    void mo63504a(String str, BucketLifecycleConfiguration bucketLifecycleConfiguration);

    /* renamed from: a */
    void mo63503a(String str, BucketNotificationConfiguration bucketNotificationConfiguration) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63502a(String str, BucketReplicationConfiguration bucketReplicationConfiguration) throws AmazonServiceException, AmazonClientException;

    /* renamed from: a */
    void mo63501a(String str, BucketTaggingConfiguration bucketTaggingConfiguration);

    /* renamed from: a */
    void mo63500a(String str, BucketWebsiteConfiguration bucketWebsiteConfiguration) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63499a(String str, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63493a(String str, String str2, int i) throws AmazonServiceException;

    /* renamed from: a */
    void mo63490a(String str, String str2, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63489a(String str, String str2, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63488a(String str, String str2, StorageClass storageClass) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63485a(String str, String str2, String str3, AccessControlList accessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63482a(String str, String str2, String str3, CannedAccessControlList cannedAccessControlList) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a_ */
    ObjectListing mo63473a_(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a_ */
    void mo63472a_(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException;

    /* renamed from: b */
    S3ResponseMetadata mo63471b(AmazonWebServiceRequest amazonWebServiceRequest);

    /* renamed from: b */
    AccessControlList mo63463b(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException;

    /* renamed from: b */
    ListObjectsV2Result mo63464b(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: b */
    ObjectListing mo63467b(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: c */
    ListObjectsV2Result mo63458c(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: c */
    PutObjectResult mo63456c(String str, String str2, String str3) throws AmazonServiceException, AmazonClientException;

    /* renamed from: c */
    VersionListing mo63457c(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: d */
    Bucket mo63450d(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: d */
    String mo63454d();

    /* renamed from: d */
    void mo63449d(String str, String str2, String str3) throws AmazonClientException, AmazonServiceException;

    /* renamed from: d */
    boolean mo63451d(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: e */
    AccessControlList mo63445e(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: e */
    String mo63446e(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: f */
    Bucket mo63444f(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: f */
    ObjectMetadata mo63443f(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: g */
    AccessControlList mo63442g(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: g */
    S3Object mo63441g(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: g_ */
    List<Bucket> mo63440g_() throws AmazonClientException, AmazonServiceException;

    /* renamed from: h */
    String mo63438h(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: h */
    void mo63439h(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: h_ */
    Region mo63437h_();

    /* renamed from: i */
    BucketLoggingConfiguration mo63436i(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: i */
    void mo63435i(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: j */
    BucketVersioningConfiguration mo63434j(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: j */
    void mo63433j(String str, String str2) throws AmazonClientException, AmazonServiceException;

    /* renamed from: k */
    BucketLifecycleConfiguration mo63432k(String str);

    /* renamed from: k */
    boolean mo63431k(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: l */
    DeleteBucketMetricsConfigurationResult mo63429l(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: l */
    void mo63430l(String str);

    /* renamed from: m */
    BucketCrossOriginConfiguration mo63428m(String str);

    /* renamed from: m */
    GetBucketMetricsConfigurationResult mo63427m(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: n */
    DeleteBucketAnalyticsConfigurationResult mo63425n(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: n */
    void mo63426n(String str);

    /* renamed from: o */
    BucketTaggingConfiguration mo63423o(String str);

    /* renamed from: o */
    GetBucketAnalyticsConfigurationResult mo63422o(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: p */
    DeleteBucketInventoryConfigurationResult mo63419p(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: p */
    void mo63420p(String str);

    /* renamed from: q */
    BucketNotificationConfiguration mo63417q(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: q */
    GetBucketInventoryConfigurationResult mo63416q(String str, String str2) throws AmazonServiceException, AmazonClientException;

    /* renamed from: r */
    BucketWebsiteConfiguration mo63414r(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: r */
    URL mo63413r(String str, String str2);

    /* renamed from: s */
    void mo63412s(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: t */
    BucketPolicy mo63410t(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: u */
    void mo63408u(String str) throws AmazonClientException, AmazonServiceException;

    /* renamed from: v */
    void mo63407v(String str) throws AmazonServiceException, AmazonClientException;

    /* renamed from: w */
    void mo63406w(String str) throws AmazonServiceException, AmazonClientException;

    /* renamed from: x */
    boolean mo63405x(String str) throws AmazonServiceException, AmazonClientException;

    /* renamed from: y */
    BucketReplicationConfiguration mo63404y(String str) throws AmazonServiceException, AmazonClientException;

    /* renamed from: z */
    void mo63403z(String str) throws AmazonServiceException, AmazonClientException;
}
