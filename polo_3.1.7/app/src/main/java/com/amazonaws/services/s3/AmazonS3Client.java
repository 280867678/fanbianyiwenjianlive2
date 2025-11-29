package com.amazonaws.services.s3;

import com.amazonaws.AbortedException;
import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.services.s3.internal.BucketNameUtils;
import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.AccessControlList;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.ObjectTagging;
import com.amazonaws.services.s3.model.Permission;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.SSEAwsKeyManagementParams;
import com.amazonaws.services.s3.model.Tag;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.Base64;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import e.a.a;
import e.a.f;
import e.a.j.d;
import e.a.j.n;
import e.a.j.u;
import e.a.j.v;
import e.a.m.h;
import e.a.o.c;
import e.a.u.a.b;
import e.a.u.a.d.b0;
import e.a.u.a.d.d0;
import e.a.u.a.d.g;
import e.a.u.a.d.p;
import e.a.u.a.d.r;
import e.a.u.a.d.s;
import e.a.u.a.d.t;
import e.a.u.a.d.w;
import e.a.u.a.d.x;
import e.a.u.a.d.z;
import e.a.u.a.f.j;
import e.a.u.a.f.m;
import e.a.u.a.f.o;
import e.a.u.a.f.r.e;
import e.a.u.a.f.r.i;
import e.a.w.i;
import e.a.w.k;
import e.a.w.l;
import e.a.w.q;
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

/* loaded from: classes.dex */
public class AmazonS3Client extends a implements e.a.u.a.a {
    public static c p = LogFactory.a(AmazonS3Client.class);
    public static final Map<String, String> q = Collections.synchronizedMap(new LinkedHashMap<String, String>(300, 1.1f, true) { // from class: com.amazonaws.services.s3.AmazonS3Client.1
        public static final long serialVersionUID = 23453;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 300;
        }
    });

    /* renamed from: i  reason: collision with root package name */
    public final p f146i;
    public final z<Void> j;
    public b k;
    public final d l;
    public volatile String m;
    public int n;
    public final e.a.u.a.d.c o;

    static {
        AwsSdkMetrics.addAll(Arrays.asList(e.a.u.a.e.a.a()));
        v.a("S3SignerType", w.class);
        v.a("AWSS3V4SignerType", e.a.u.a.d.a.class);
        new e.a.u.a.f.r.c();
        new e();
    }

    @Deprecated
    public AmazonS3Client() {
        this(new n());
    }

    public static void c(f<?> fVar, String str, String str2) {
        if (str2 != null) {
            fVar.b(str, str2);
        }
    }

    public static boolean f(String str) {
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

    public final void a(e.a.s.a aVar, e.a.d dVar) {
        if (this.l == null) {
            throw new IllegalArgumentException("Credentials cannot be null. Credentials is required to sign the request");
        } else if (aVar != null) {
            this.f7516c = dVar;
            this.f7521h = "s3";
            a("s3.amazonaws.com");
            a(aVar);
            e.a.l.b bVar = new e.a.l.b();
            this.f7518e.addAll(bVar.b("/com/amazonaws/services/s3/request.handlers"));
            this.f7518e.addAll(bVar.a("/com/amazonaws/services/s3/request.handler2s"));
            c cVar = p;
            cVar.a("initialized with endpoint = " + this.f7514a);
        } else {
            throw new IllegalArgumentException("Region cannot be null. Region is required to sign the request");
        }
    }

    public u b(f<?> fVar, String str, String str2) {
        String str3;
        u a2 = a(this.k.a() ? this.f7514a : fVar.i());
        if (!k()) {
            if ((a2 instanceof e.a.u.a.d.a) && b(fVar)) {
                String str4 = this.m == null ? q.get(str) : this.m;
                if (str4 != null) {
                    a(fVar, str, str2, k.a(e.a.s.d.a(str4).a("s3"), this.f7516c));
                    e.a.u.a.d.a aVar = (e.a.u.a.d.a) a2;
                    a(aVar, str4);
                    return aVar;
                } else if (fVar.d() instanceof GeneratePresignedUrlRequest) {
                    return a(fVar, str, str2);
                }
            }
            if (e() == null) {
                str3 = this.m == null ? q.get(str) : this.m;
            } else {
                str3 = e();
            }
            if (str3 != null) {
                e.a.u.a.d.a aVar2 = new e.a.u.a.d.a();
                a(aVar2, str3);
                return aVar2;
            }
        }
        return a2 instanceof w ? a(fVar, str, str2) : a2;
    }

    public final String d(String str) {
        String str2 = null;
        try {
            str2 = ((e.a.u.a.f.d) a(a(str, null, new e.a.u.a.f.c(str), HttpMethodName.HEAD, new URI("https://s3-us-west-1.amazonaws.com")), new e.a.u.a.f.r.d(), str, (String) null)).a();
        } catch (AmazonS3Exception e2) {
            if (e2.getAdditionalDetails() != null) {
                str2 = e2.getAdditionalDetails().get("x-amz-bucket-region");
            }
        } catch (URISyntaxException unused) {
            p.c("Error while creating URI");
        }
        if (str2 == null && p.a()) {
            c cVar = p;
            cVar.a("Not able to derive region of the " + str + " from the HEAD Bucket requests.");
        }
        return str2;
    }

    public final String e(String str) {
        if (str == null || !str.startsWith("/")) {
            return str;
        }
        return "/" + str;
    }

    public final String i() {
        String e2 = e();
        return e2 == null ? this.m : e2;
    }

    @Deprecated
    public final void j() {
        a("s3.amazonaws.com");
        this.f7521h = "s3";
        e.a.l.b bVar = new e.a.l.b();
        this.f7518e.addAll(bVar.b("/com/amazonaws/services/s3/request.handlers"));
        this.f7518e.addAll(bVar.a("/com/amazonaws/services/s3/request.handler2s"));
    }

    public final boolean k() {
        e.a.d dVar = this.f7516c;
        return (dVar == null || dVar.e() == null) ? false : true;
    }

    @Deprecated
    public AmazonS3Client(d dVar) {
        this(dVar, new e.a.d());
    }

    public final void c(f<?> fVar) {
        fVar.b("Content-Length", String.valueOf(0));
    }

    @Deprecated
    public AmazonS3Client(d dVar, e.a.d dVar2) {
        this(dVar, dVar2, new h(dVar2));
    }

    public final String c(String str) {
        String str2 = q.get(str);
        if (str2 == null) {
            if (p.a()) {
                c cVar = p;
                cVar.a("Bucket region cache doesn't have an entry for " + str + ". Trying to get bucket region from Amazon S3.");
            }
            str2 = d(str);
            if (str2 != null) {
                q.put(str, str2);
            }
        }
        if (p.a()) {
            c cVar2 = p;
            cVar2.a("Region for " + str + " is " + str2);
        }
        return str2;
    }

    @Deprecated
    public AmazonS3Client(d dVar, e.a.d dVar2, e.a.m.c cVar) {
        super(dVar2, cVar);
        this.f146i = new p();
        this.j = new z<>(null);
        this.k = new b();
        this.n = 1024;
        this.o = new e.a.u.a.d.c();
        this.l = dVar;
        j();
    }

    public AmazonS3Client(e.a.j.c cVar, e.a.s.a aVar, e.a.d dVar) {
        this(cVar, aVar, dVar, new h(dVar));
    }

    @Override // e.a.a, e.a.u.a.a
    public void a(String str) {
        if (!str.endsWith("s3-accelerate.amazonaws.com")) {
            super.a(str);
            if (!str.endsWith("s3.amazonaws.com")) {
                this.m = e.a.w.b.a(this.f7514a.getHost(), "s3");
                return;
            }
            return;
        }
        throw new IllegalStateException("To enable accelerate mode, please use AmazonS3Client.setS3ClientOptions(S3ClientOptions.builder().setAccelerateModeEnabled(true).build());");
    }

    public AmazonS3Client(e.a.j.c cVar, e.a.s.a aVar, e.a.d dVar, e.a.m.c cVar2) {
        this(new e.a.n.e(cVar), aVar, dVar, cVar2);
    }

    public AmazonS3Client(d dVar, e.a.s.a aVar, e.a.d dVar2, e.a.m.c cVar) {
        super(dVar2, cVar);
        this.f146i = new p();
        this.j = new z<>(null);
        this.k = new b();
        this.n = 1024;
        this.o = new e.a.u.a.d.c();
        this.l = dVar;
        a(aVar, dVar2);
    }

    @Override // e.a.a, e.a.u.a.a
    public void a(e.a.s.a aVar) {
        super.a(aVar);
        this.m = aVar.d();
    }

    @Override // e.a.u.a.a
    public void a(b bVar) {
        this.k = new b(bVar);
    }

    @Override // e.a.u.a.a
    public S3Object a(GetObjectRequest getObjectRequest) throws AmazonClientException, AmazonServiceException {
        e.a.k.d dVar;
        FilterInputStream filterInputStream;
        q.a(getObjectRequest, "The GetObjectRequest parameter must be specified when requesting an object");
        q.a(getObjectRequest.getBucketName(), "The bucket name parameter must be specified when requesting an object");
        q.a(getObjectRequest.getKey(), "The key parameter must be specified when requesting an object");
        f a2 = a(getObjectRequest.getBucketName(), getObjectRequest.getKey(), (String) getObjectRequest, HttpMethodName.GET);
        if (getObjectRequest.getVersionId() != null) {
            a2.a("versionId", getObjectRequest.getVersionId());
        }
        long[] range = getObjectRequest.getRange();
        if (range != null) {
            String str = "bytes=" + Long.toString(range[0]) + "-";
            if (range[1] >= 0) {
                str = str + Long.toString(range[1]);
            }
            a2.b("Range", str);
        }
        a(a2, getObjectRequest.isRequesterPays());
        a(a2, getObjectRequest.getResponseHeaders());
        a(a2, "If-Modified-Since", getObjectRequest.getModifiedSinceConstraint());
        a(a2, COSRequestHeaderKey.IF_UNMODIFIED_SINCE, getObjectRequest.getUnmodifiedSinceConstraint());
        a(a2, COSRequestHeaderKey.IF_MATCH, getObjectRequest.getMatchingETagConstraints());
        a(a2, "If-None-Match", getObjectRequest.getNonmatchingETagConstraints());
        a(a2, getObjectRequest.getSSECustomerKey());
        e.a.k.c a3 = e.a.k.c.a(getObjectRequest.getGeneralProgressListener());
        try {
            S3Object s3Object = (S3Object) a(a2, new t(), getObjectRequest.getBucketName(), getObjectRequest.getKey());
            s3Object.setBucketName(getObjectRequest.getBucketName());
            s3Object.setKey(getObjectRequest.getKey());
            FilterInputStream lVar = new l(s3Object.getObjectContent(), this);
            if (a3 != null) {
                e.a.k.d dVar2 = new e.a.k.d(lVar, a3);
                dVar2.a(true);
                dVar2.b(this.n);
                a(a3, 2);
                dVar = dVar2;
            } else {
                dVar = lVar;
            }
            if (d0.a(getObjectRequest, this.k) || d0.a(s3Object.getObjectMetadata(), this.k)) {
                filterInputStream = new e.a.w.h(dVar, s3Object.getObjectMetadata().getContentLength(), true);
            } else {
                String eTag = s3Object.getObjectMetadata().getETag();
                FilterInputStream filterInputStream2 = dVar;
                if (eTag != null) {
                    filterInputStream2 = dVar;
                    if (!d0.a(eTag)) {
                        try {
                            filterInputStream2 = new e.a.u.a.d.d(dVar, MessageDigest.getInstance(LitePalSupport.MD5), e.a.w.d.b(s3Object.getObjectMetadata().getETag()));
                        } catch (NoSuchAlgorithmException e2) {
                            p.b("No MD5 digest algorithm available. Unable to calculate checksum and verify data integrity.", e2);
                            filterInputStream2 = dVar;
                        }
                    }
                }
                filterInputStream = filterInputStream2;
            }
            s3Object.setObjectContent(new m(filterInputStream));
            return s3Object;
        } catch (AmazonS3Exception e3) {
            if (e3.getStatusCode() == 412 || e3.getStatusCode() == 304) {
                a(a3, 16);
                return null;
            }
            a(a3, 8);
            throw e3;
        }
    }

    public final boolean b(f<?> fVar) {
        return b(fVar.i()) && i() == null;
    }

    public final boolean b(URI uri) {
        return uri.getHost().endsWith("s3.amazonaws.com");
    }

    public final e.a.m.b b(e.a.b bVar) {
        return new e.a.u.a.d.q(this.f7518e, a(bVar) || a.h(), this);
    }

    public final ByteArrayInputStream b(InputStream inputStream) {
        int i2 = 262144;
        byte[] bArr = new byte[262144];
        int i3 = 0;
        while (i2 > 0) {
            try {
                int read = inputStream.read(bArr, i3, i2);
                if (read == -1) {
                    break;
                }
                i3 += read;
                i2 -= read;
            } catch (IOException e2) {
                throw new AmazonClientException("Failed to read from inputstream", e2);
            }
        }
        if (inputStream.read() == -1) {
            inputStream.close();
            return new ByteArrayInputStream(bArr, 0, i3);
        }
        throw new AmazonClientException("Input stream exceeds 256k buffer.");
    }

    public final boolean b(URI uri, String str) {
        return !this.k.d() && BucketNameUtils.isDNSBucketName(str) && !f(uri.getHost());
    }

    @Override // e.a.u.a.a
    public j a(PutObjectRequest putObjectRequest) throws AmazonClientException, AmazonServiceException {
        e.a.w.h hVar;
        q.a(putObjectRequest, "The PutObjectRequest parameter must be specified when uploading an object");
        String bucketName = putObjectRequest.getBucketName();
        String key = putObjectRequest.getKey();
        ObjectMetadata metadata = putObjectRequest.getMetadata();
        InputStream inputStream = putObjectRequest.getInputStream();
        e.a.k.c a2 = e.a.k.c.a(putObjectRequest.getGeneralProgressListener());
        if (metadata == null) {
            metadata = new ObjectMetadata();
        }
        q.a(bucketName, "The bucket name parameter must be specified when uploading an object");
        q.a(key, "The key parameter must be specified when uploading an object");
        boolean a3 = d0.a(putObjectRequest, this.k);
        if (putObjectRequest.getFile() != null) {
            File file = putObjectRequest.getFile();
            metadata.setContentLength(file.length());
            boolean z = metadata.getContentMD5() == null;
            if (metadata.getContentType() == null) {
                metadata.setContentType(e.a.u.a.g.a.a().a(file));
            }
            if (z && !a3) {
                try {
                    metadata.setContentMD5(i.b(file));
                } catch (Exception e2) {
                    throw new AmazonClientException("Unable to calculate MD5 hash: " + e2.getMessage(), e2);
                }
            }
            try {
                inputStream = new e.a.u.a.d.l(file);
            } catch (FileNotFoundException e3) {
                throw new AmazonClientException("Unable to find file to upload", e3);
            }
        }
        f<?> a4 = a(bucketName, key, (String) putObjectRequest, HttpMethodName.PUT);
        if (putObjectRequest.getAccessControlList() != null) {
            a((f<? extends e.a.b>) a4, putObjectRequest.getAccessControlList());
        } else if (putObjectRequest.getCannedAcl() != null) {
            a4.b("x-amz-acl", putObjectRequest.getCannedAcl().toString());
        }
        if (putObjectRequest.getStorageClass() != null) {
            a4.b("x-amz-storage-class", putObjectRequest.getStorageClass());
        }
        ByteArrayInputStream byteArrayInputStream = inputStream;
        if (putObjectRequest.getRedirectLocation() != null) {
            a4.b("x-amz-website-redirect-location", putObjectRequest.getRedirectLocation());
            byteArrayInputStream = inputStream;
            if (inputStream == null) {
                c(a4);
                byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
            }
        }
        c(a4, "x-amz-tagging", a(putObjectRequest.getTagging()));
        a(a4, putObjectRequest.isRequesterPays());
        a(a4, putObjectRequest.getSSECustomerKey());
        Long l = (Long) metadata.getRawMetadataValue("Content-Length");
        if (l != null) {
            long longValue = l.longValue();
            hVar = byteArrayInputStream;
            if (longValue >= 0) {
                e.a.w.h hVar2 = new e.a.w.h(byteArrayInputStream, longValue, false);
                a4.b("Content-Length", l.toString());
                hVar = hVar2;
            }
        } else if (!byteArrayInputStream.markSupported()) {
            p.c("No content length specified for stream data.  Stream contents will be buffered in memory and could result in out of memory errors.");
            ByteArrayInputStream b2 = b(byteArrayInputStream);
            a4.b("Content-Length", String.valueOf(b2.available()));
            a4.a(true);
            hVar = b2;
        } else {
            a4.b("Content-Length", String.valueOf(a(byteArrayInputStream)));
            hVar = byteArrayInputStream;
        }
        if (a2 != null) {
            e.a.k.d dVar = new e.a.k.d(hVar, a2);
            dVar.b(this.n);
            a(a2, 2);
            hVar = dVar;
        }
        g gVar = null;
        g gVar2 = hVar;
        gVar2 = hVar;
        if (metadata.getContentMD5() == null && !a3) {
            gVar = new g(hVar);
            gVar2 = gVar;
        }
        if (metadata.getContentType() == null) {
            metadata.setContentType(COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        }
        a(a4, metadata);
        a(a4, putObjectRequest.getSSEAwsKeyManagementParams());
        a4.a(gVar2);
        try {
            try {
                ObjectMetadata objectMetadata = (ObjectMetadata) a(a4, new s(), bucketName, key);
                try {
                    gVar2.close();
                } catch (AbortedException unused) {
                } catch (Exception e4) {
                    c cVar = p;
                    cVar.a("Unable to cleanly close input stream: " + e4.getMessage(), e4);
                }
                String contentMD5 = metadata.getContentMD5();
                if (gVar != null) {
                    contentMD5 = e.a.w.d.a(gVar.d());
                }
                if (objectMetadata == null || contentMD5 == null || a3 || Arrays.equals(e.a.w.d.a(contentMD5), e.a.w.d.b(objectMetadata.getETag()))) {
                    a(a2, 4);
                    j jVar = new j();
                    jVar.setVersionId(objectMetadata.getVersionId());
                    jVar.setSSEAlgorithm(objectMetadata.getSSEAlgorithm());
                    jVar.setSSECustomerAlgorithm(objectMetadata.getSSECustomerAlgorithm());
                    jVar.setSSECustomerKeyMd5(objectMetadata.getSSECustomerKeyMd5());
                    jVar.setExpirationTime(objectMetadata.getExpirationTime());
                    jVar.setExpirationTimeRuleId(objectMetadata.getExpirationTimeRuleId());
                    jVar.setETag(objectMetadata.getETag());
                    jVar.a(objectMetadata);
                    jVar.setRequesterCharged(objectMetadata.isRequesterCharged());
                    jVar.a(contentMD5);
                    return jVar;
                }
                a(a2, 8);
                throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
            } catch (AmazonClientException e5) {
                a(a2, 8);
                throw e5;
            }
        } catch (Throwable th) {
            try {
                gVar2.close();
            } catch (AbortedException unused2) {
            } catch (Exception e6) {
                c cVar2 = p;
                cVar2.a("Unable to cleanly close input stream: " + e6.getMessage(), e6);
            }
            throw th;
        }
    }

    public final long a(InputStream inputStream) {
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
            } catch (IOException e2) {
                throw new AmazonClientException("Could not calculate content length.", e2);
            }
        }
    }

    public static void a(f<? extends e.a.b> fVar, AccessControlList accessControlList) {
        Permission[] values;
        Set<e.a.u.a.f.a> grants = accessControlList.getGrants();
        HashMap hashMap = new HashMap();
        for (e.a.u.a.f.a aVar : grants) {
            if (!hashMap.containsKey(aVar.b())) {
                hashMap.put(aVar.b(), new LinkedList());
            }
            ((Collection) hashMap.get(aVar.b())).add(aVar.a());
        }
        for (Permission permission : Permission.values()) {
            if (hashMap.containsKey(permission)) {
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (e.a.u.a.f.b bVar : (Collection) hashMap.get(permission)) {
                    if (!z) {
                        z = true;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(bVar.b());
                    sb.append("=");
                    sb.append("\"");
                    sb.append(bVar.a());
                    sb.append("\"");
                }
                fVar.b(permission.getHeaderName(), sb.toString());
            }
        }
    }

    @Override // e.a.u.a.a
    public void a(AbortMultipartUploadRequest abortMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        q.a(abortMultipartUploadRequest, "The request parameter must be specified when aborting a multipart upload");
        q.a(abortMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when aborting a multipart upload");
        q.a(abortMultipartUploadRequest.getKey(), "The key parameter must be specified when aborting a multipart upload");
        q.a(abortMultipartUploadRequest.getUploadId(), "The upload ID parameter must be specified when aborting a multipart upload");
        String bucketName = abortMultipartUploadRequest.getBucketName();
        String key = abortMultipartUploadRequest.getKey();
        f a2 = a(bucketName, key, (String) abortMultipartUploadRequest, HttpMethodName.DELETE);
        a2.a("uploadId", abortMultipartUploadRequest.getUploadId());
        a(a2, abortMultipartUploadRequest.isRequesterPays());
        a(a2, this.j, bucketName, key);
    }

    @Override // e.a.u.a.a
    public CompleteMultipartUploadResult a(CompleteMultipartUploadRequest completeMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        q.a(completeMultipartUploadRequest, "The request parameter must be specified when completing a multipart upload");
        String bucketName = completeMultipartUploadRequest.getBucketName();
        String key = completeMultipartUploadRequest.getKey();
        String uploadId = completeMultipartUploadRequest.getUploadId();
        q.a(bucketName, "The bucket name parameter must be specified when completing a multipart upload");
        q.a(key, "The key parameter must be specified when completing a multipart upload");
        q.a(uploadId, "The upload ID parameter must be specified when completing a multipart upload");
        q.a(completeMultipartUploadRequest.getPartETags(), "The part ETags parameter must be specified when completing a multipart upload");
        int i2 = 0;
        while (true) {
            f a2 = a(bucketName, key, (String) completeMultipartUploadRequest, HttpMethodName.POST);
            a2.a("uploadId", uploadId);
            a(a2, completeMultipartUploadRequest.isRequesterPays());
            byte[] a3 = e.a.u.a.f.r.f.a(completeMultipartUploadRequest.getPartETags());
            a2.b("Content-Type", "application/xml");
            a2.b("Content-Length", String.valueOf(a3.length));
            a2.a(new ByteArrayInputStream(a3));
            i.a aVar = (i.a) a(a2, new e.a.u.a.d.m(new e.a.u.a.f.r.g(), new b0(), new e.a.u.a.d.h(), new x(), new e.a.u.a.d.u()), bucketName, key);
            if (aVar.e() != null) {
                return aVar.e();
            }
            i2++;
            if (!a(completeMultipartUploadRequest, aVar.d(), i2)) {
                throw aVar.d();
            }
        }
    }

    public final boolean a(e.a.b bVar, AmazonS3Exception amazonS3Exception, int i2) {
        e.a.t.b d2 = this.f7516c.d();
        if (d2 == null || d2.c() == null || d2 == e.a.t.a.f7741a) {
            return false;
        }
        return this.o.a(bVar, amazonS3Exception, i2);
    }

    @Override // e.a.u.a.a
    public e.a.u.a.f.e a(InitiateMultipartUploadRequest initiateMultipartUploadRequest) throws AmazonClientException, AmazonServiceException {
        q.a(initiateMultipartUploadRequest, "The request parameter must be specified when initiating a multipart upload");
        q.a(initiateMultipartUploadRequest.getBucketName(), "The bucket name parameter must be specified when initiating a multipart upload");
        q.a(initiateMultipartUploadRequest.getKey(), "The key parameter must be specified when initiating a multipart upload");
        f<?> a2 = a(initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey(), (String) initiateMultipartUploadRequest, HttpMethodName.POST);
        a2.a("uploads", null);
        if (initiateMultipartUploadRequest.getStorageClass() != null) {
            a2.b("x-amz-storage-class", initiateMultipartUploadRequest.getStorageClass().toString());
        }
        if (initiateMultipartUploadRequest.getRedirectLocation() != null) {
            a2.b("x-amz-website-redirect-location", initiateMultipartUploadRequest.getRedirectLocation());
        }
        if (initiateMultipartUploadRequest.getAccessControlList() != null) {
            a((f<? extends e.a.b>) a2, initiateMultipartUploadRequest.getAccessControlList());
        } else if (initiateMultipartUploadRequest.getCannedACL() != null) {
            a2.b("x-amz-acl", initiateMultipartUploadRequest.getCannedACL().toString());
        }
        ObjectMetadata objectMetadata = initiateMultipartUploadRequest.objectMetadata;
        if (objectMetadata != null) {
            a(a2, objectMetadata);
        }
        c(a2, "x-amz-tagging", a(initiateMultipartUploadRequest.getTagging()));
        a(a2, initiateMultipartUploadRequest.isRequesterPays());
        a(a2, initiateMultipartUploadRequest.getSSECustomerKey());
        a(a2, initiateMultipartUploadRequest.getSSEAwsKeyManagementParams());
        c(a2);
        a2.a(new ByteArrayInputStream(new byte[0]));
        return (e.a.u.a.f.e) a(a2, new e.a.u.a.d.m(new e.a.u.a.f.r.h(), new b0()), initiateMultipartUploadRequest.getBucketName(), initiateMultipartUploadRequest.getKey());
    }

    @Override // e.a.u.a.a
    public e.a.u.a.f.q a(UploadPartRequest uploadPartRequest) throws AmazonClientException, AmazonServiceException {
        e.a.k.d dVar;
        q.a(uploadPartRequest, "The request parameter must be specified when uploading a part");
        String bucketName = uploadPartRequest.getBucketName();
        String key = uploadPartRequest.getKey();
        String uploadId = uploadPartRequest.getUploadId();
        int partNumber = uploadPartRequest.getPartNumber();
        long partSize = uploadPartRequest.getPartSize();
        q.a(bucketName, "The bucket name parameter must be specified when uploading a part");
        q.a(key, "The key parameter must be specified when uploading a part");
        q.a(uploadId, "The upload ID parameter must be specified when uploading a part");
        q.a(Integer.valueOf(partNumber), "The part number parameter must be specified when uploading a part");
        q.a(Long.valueOf(partSize), "The part size parameter must be specified when uploading a part");
        f a2 = a(bucketName, key, (String) uploadPartRequest, HttpMethodName.PUT);
        a2.a("uploadId", uploadId);
        a2.a("partNumber", Integer.toString(partNumber));
        ObjectMetadata objectMetadata = uploadPartRequest.getObjectMetadata();
        if (objectMetadata != null) {
            a(a2, objectMetadata);
        }
        c(a2, HttpConstants.Header.CONTENT_MD5, uploadPartRequest.getMd5Digest());
        a2.b("Content-Length", Long.toString(partSize));
        a(a2, uploadPartRequest.isRequesterPays());
        a(a2, uploadPartRequest.getSSECustomerKey());
        if (uploadPartRequest.getInputStream() != null) {
            dVar = uploadPartRequest.getInputStream();
        } else if (uploadPartRequest.getFile() != null) {
            try {
                dVar = new e.a.u.a.d.f(new e.a.u.a.d.l(uploadPartRequest.getFile()), uploadPartRequest.getFileOffset(), partSize, true);
            } catch (FileNotFoundException e2) {
                throw new IllegalArgumentException("The specified file doesn't exist", e2);
            }
        } else {
            throw new IllegalArgumentException("A File or InputStream must be specified when uploading part");
        }
        g gVar = null;
        if (uploadPartRequest.getMd5Digest() == null && !d0.a(uploadPartRequest, this.k)) {
            gVar = new g(dVar);
            dVar = gVar;
        }
        e.a.k.c a3 = e.a.k.c.a(uploadPartRequest.getGeneralProgressListener());
        if (a3 != null) {
            e.a.k.d dVar2 = new e.a.k.d(dVar, a3);
            dVar2.b(this.n);
            a(a3, 1024);
            dVar = dVar2;
        }
        try {
            try {
                a2.a(dVar);
                ObjectMetadata objectMetadata2 = (ObjectMetadata) a(a2, new s(), bucketName, key);
                if (objectMetadata2 != null && gVar != null && !d0.a(objectMetadata2, this.k) && !Arrays.equals(gVar.d(), e.a.w.d.b(objectMetadata2.getETag()))) {
                    throw new AmazonClientException("Unable to verify integrity of data upload.  Client calculated content hash didn't match hash calculated by Amazon S3.  You may need to delete the data stored in Amazon S3.");
                }
                a(a3, 2048);
                e.a.u.a.f.q qVar = new e.a.u.a.f.q();
                qVar.setETag(objectMetadata2.getETag());
                qVar.a(partNumber);
                qVar.setSSEAlgorithm(objectMetadata2.getSSEAlgorithm());
                qVar.setSSECustomerAlgorithm(objectMetadata2.getSSECustomerAlgorithm());
                qVar.setSSECustomerKeyMd5(objectMetadata2.getSSECustomerKeyMd5());
                qVar.setRequesterCharged(objectMetadata2.isRequesterCharged());
                return qVar;
            } catch (AmazonClientException e3) {
                a(a3, 4096);
                throw e3;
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

    public final void a(e.a.k.c cVar, int i2) {
        if (cVar != null) {
            e.a.k.a aVar = new e.a.k.a(0L);
            aVar.a(i2);
            cVar.a(aVar);
        }
    }

    public final void a(e.a.u.a.d.a aVar, String str) {
        aVar.a(d());
        aVar.b(str);
    }

    @Deprecated
    public final w a(f<?> fVar, String str, String str2) {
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
        return new w(fVar.f().toString(), sb.toString());
    }

    public final URI a(URI uri, String str) {
        try {
            return new URI(uri.getScheme() + "://" + str + InstructionFileId.DOT + uri.getAuthority());
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Invalid bucket name: " + str, e2);
        }
    }

    public static void a(f<?> fVar, ObjectMetadata objectMetadata) {
        Map<String, Object> rawMetadata = objectMetadata.getRawMetadata();
        if (rawMetadata.get("x-amz-server-side-encryption-aws-kms-key-id") == null || ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION.equals(rawMetadata.get("x-amz-server-side-encryption"))) {
            if (rawMetadata != null) {
                for (Map.Entry<String, Object> entry : rawMetadata.entrySet()) {
                    fVar.b(entry.getKey(), entry.getValue().toString());
                }
            }
            Date httpExpiresDate = objectMetadata.getHttpExpiresDate();
            if (httpExpiresDate != null) {
                fVar.b("Expires", e.a.w.f.b(httpExpiresDate));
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
                        fVar.b("x-amz-meta-" + key, value);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("If you specify a KMS key id for server side encryption, you must also set the SSEAlgorithm to ObjectMetadata.KMS_SERVER_SIDE_ENCRYPTION");
    }

    public static void a(f<?> fVar, o oVar) {
        if (oVar != null) {
            c(fVar, "x-amz-server-side-encryption-customer-algorithm", oVar.a());
            c(fVar, "x-amz-server-side-encryption-customer-key", oVar.b());
            c(fVar, "x-amz-server-side-encryption-customer-key-MD5", oVar.c());
            if (oVar.b() != null && oVar.c() == null) {
                fVar.b("x-amz-server-side-encryption-customer-key-MD5", e.a.w.i.b(Base64.decode(oVar.b())));
            }
        }
    }

    public static void a(f<?> fVar, SSEAwsKeyManagementParams sSEAwsKeyManagementParams) {
        if (sSEAwsKeyManagementParams != null) {
            c(fVar, "x-amz-server-side-encryption", sSEAwsKeyManagementParams.getEncryption());
            c(fVar, "x-amz-server-side-encryption-aws-kms-key-id", sSEAwsKeyManagementParams.getAwsKmsKeyId());
        }
    }

    public static void a(f<?> fVar, String str, Date date) {
        if (date != null) {
            fVar.b(str, d0.a(date));
        }
    }

    public static void a(f<?> fVar, String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            fVar.b(str, d0.a(list));
        }
    }

    public static void a(f<?> fVar, e.a.u.a.f.k kVar) {
        if (kVar != null) {
            kVar.a();
            throw null;
        }
    }

    public <X extends e.a.b> f<X> a(String str, String str2, X x, HttpMethodName httpMethodName) {
        return a(str, str2, x, httpMethodName, null);
    }

    public <X extends e.a.b> f<X> a(String str, String str2, X x, HttpMethodName httpMethodName, URI uri) {
        e.a.e eVar = new e.a.e(x, "Amazon S3");
        if (this.k.a()) {
            eVar.d();
            if (this.k.c()) {
                uri = k.a("s3-accelerate.dualstack.amazonaws.com", this.f7516c);
            } else {
                uri = k.a("s3-accelerate.amazonaws.com", this.f7516c);
            }
        }
        eVar.a(httpMethodName);
        a(eVar, str, str2, uri);
        return eVar;
    }

    public final <X, Y extends e.a.b> X a(f<Y> fVar, e.a.m.g<e.a.c<X>> gVar, String str, String str2) {
        e.a.b d2 = fVar.d();
        e.a.m.b b2 = b(d2);
        AWSRequestMetrics a2 = b2.a();
        fVar.a(a2);
        a2.c(AWSRequestMetrics.Field.ClientExecuteTime);
        e.a.g<?> gVar2 = null;
        try {
            try {
                fVar.a(this.f7519f);
                if (!fVar.getHeaders().containsKey("Content-Type")) {
                    fVar.b("Content-Type", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
                }
                if (str != null) {
                    fVar.d();
                    if (b((f<?>) fVar)) {
                        c(str);
                    }
                }
                e.a.j.c credentials = this.l.getCredentials();
                if (d2.getRequestCredentials() != null) {
                    credentials = d2.getRequestCredentials();
                }
                b2.a(b(fVar, str, str2));
                b2.a(credentials);
                gVar2 = this.f7517d.a((f<?>) fVar, (e.a.m.g) gVar, (e.a.m.g<AmazonServiceException>) this.f146i, b2);
                return (X) gVar2.a();
            } catch (AmazonS3Exception e2) {
                if (e2.getStatusCode() == 301 && e2.getAdditionalDetails() != null) {
                    String str3 = e2.getAdditionalDetails().get("x-amz-bucket-region");
                    q.put(str, str3);
                    e2.setErrorMessage("The bucket is in this region: " + str3 + ". Please use this region to retry the request");
                }
                throw e2;
            }
        } finally {
            a(a2, (f<?>) fVar, gVar2);
        }
    }

    public final String a(ObjectTagging objectTagging) {
        if (objectTagging == null || objectTagging.getTagSet() == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Tag> it = objectTagging.getTagSet().iterator();
        while (it.hasNext()) {
            Tag next = it.next();
            sb.append(r.a(next.getKey(), false));
            sb.append('=');
            sb.append(r.a(next.getValue(), false));
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public static void a(f<?> fVar, boolean z) {
        if (z) {
            fVar.b("x-amz-request-payer", "requester");
        }
    }

    public void a(f<?> fVar, String str, String str2, URI uri) {
        if (uri == null) {
            uri = this.f7514a;
        }
        if (b(uri, str)) {
            c cVar = p;
            cVar.a("Using virtual style addressing. Endpoint = " + uri);
            fVar.a(a(uri, str));
            fVar.a(e(str2));
        } else {
            c cVar2 = p;
            cVar2.a("Using path style addressing. Endpoint = " + uri);
            fVar.a(uri);
            if (str != null) {
                fVar.a(a(str, str2));
            }
        }
        c cVar3 = p;
        cVar3.a("Key: " + str2 + "; Request: " + fVar);
    }

    public final String a(String str, String str2) {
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
