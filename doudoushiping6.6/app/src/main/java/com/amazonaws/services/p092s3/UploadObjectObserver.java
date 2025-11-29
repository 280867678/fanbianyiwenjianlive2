package com.amazonaws.services.p092s3;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.internal.PartCreationEvent;
import com.amazonaws.services.p092s3.internal.S3DirectSpi;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.EncryptedInitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.UploadObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: com.amazonaws.services.s3.UploadObjectObserver */
/* loaded from: classes2.dex */
public class UploadObjectObserver {

    /* renamed from: a */
    private final List<Future<UploadPartResult>> f8323a = new ArrayList();

    /* renamed from: b */
    private UploadObjectRequest f8324b;

    /* renamed from: c */
    private String f8325c;

    /* renamed from: d */
    private S3DirectSpi f8326d;

    /* renamed from: e */
    private AmazonS3 f8327e;

    /* renamed from: f */
    private ExecutorService f8328f;

    /* renamed from: a */
    public UploadObjectObserver m63351a(UploadObjectRequest uploadObjectRequest, S3DirectSpi s3DirectSpi, AmazonS3 amazonS3, ExecutorService executorService) {
        this.f8324b = uploadObjectRequest;
        this.f8326d = s3DirectSpi;
        this.f8327e = amazonS3;
        this.f8328f = executorService;
        return this;
    }

    /* renamed from: a */
    protected InitiateMultipartUploadRequest m63352a(UploadObjectRequest uploadObjectRequest) {
        return (InitiateMultipartUploadRequest) new EncryptedInitiateMultipartUploadRequest(uploadObjectRequest.getBucketName(), uploadObjectRequest.getKey(), uploadObjectRequest.getMetadata()).withMaterialsDescription(uploadObjectRequest.getMaterialsDescription()).withRedirectLocation(uploadObjectRequest.getRedirectLocation()).withSSEAwsKeyManagementParams(uploadObjectRequest.getSSEAwsKeyManagementParams()).withSSECustomerKey(uploadObjectRequest.getSSECustomerKey()).withStorageClass(uploadObjectRequest.getStorageClass()).withAccessControlList(uploadObjectRequest.getAccessControlList()).withCannedACL(uploadObjectRequest.getCannedAcl()).withGeneralProgressListener(uploadObjectRequest.getGeneralProgressListener()).withRequestMetricCollector(uploadObjectRequest.getRequestMetricCollector());
    }

    /* renamed from: b */
    public String m63347b(UploadObjectRequest uploadObjectRequest) {
        this.f8325c = this.f8327e.mo63277a(m63352a(uploadObjectRequest)).m62877c();
        return this.f8325c;
    }

    /* renamed from: a */
    public void m63354a(PartCreationEvent partCreationEvent) {
        final File a = partCreationEvent.m63296a();
        final UploadPartRequest a2 = m63353a(partCreationEvent, a);
        final OnFileDelete d = partCreationEvent.m63293d();
        m63355a((UploadObjectObserver) a2, AmazonS3EncryptionClient.f8222k);
        this.f8323a.add(this.f8328f.submit(new Callable<UploadPartResult>() { // from class: com.amazonaws.services.s3.UploadObjectObserver.1
            /* renamed from: a */
            public UploadPartResult call() {
                try {
                    UploadPartResult a3 = UploadObjectObserver.this.m63350a(a2);
                    if (!a.delete()) {
                        Log a4 = LogFactory.m65837a(getClass());
                        a4.mo65850b("Ignoring failure to delete file " + a + " which has already been uploaded");
                    } else {
                        OnFileDelete onFileDelete = d;
                        if (onFileDelete != null) {
                            onFileDelete.mo63313a(null);
                        }
                    }
                    return a3;
                } catch (Throwable th) {
                    if (a.delete()) {
                        OnFileDelete onFileDelete2 = d;
                        if (onFileDelete2 != null) {
                            onFileDelete2.mo63313a(null);
                        }
                    } else {
                        Log a5 = LogFactory.m65837a(getClass());
                        a5.mo65850b("Ignoring failure to delete file " + a + " which has already been uploaded");
                    }
                    throw th;
                }
            }
        }));
    }

    /* renamed from: a */
    public CompleteMultipartUploadResult m63349a(List<PartETag> list) {
        return this.f8327e.mo63281a(new CompleteMultipartUploadRequest(this.f8324b.getBucketName(), this.f8324b.getKey(), this.f8325c, list));
    }

    /* renamed from: a */
    public void m63356a() {
        for (Future<UploadPartResult> future : m63348b()) {
            future.cancel(true);
        }
        if (this.f8325c != null) {
            try {
                this.f8327e.mo63282a(new AbortMultipartUploadRequest(this.f8324b.getBucketName(), this.f8324b.getKey(), this.f8325c));
            } catch (Exception e) {
                Log a = LogFactory.m65837a(getClass());
                a.mo65849b("Failed to abort multi-part upload: " + this.f8325c, e);
            }
        }
    }

    /* renamed from: a */
    protected UploadPartRequest m63353a(PartCreationEvent partCreationEvent, File file) {
        return new UploadPartRequest().withBucketName(this.f8324b.getBucketName()).withFile(file).withKey(this.f8324b.getKey()).withPartNumber(partCreationEvent.m63295b()).withPartSize(file.length()).withLastPart(partCreationEvent.m63294c()).withUploadId(this.f8325c).withObjectMetadata(this.f8324b.getUploadPartMetadata());
    }

    /* renamed from: a */
    protected UploadPartResult m63350a(UploadPartRequest uploadPartRequest) {
        return this.f8326d.mo63275a(uploadPartRequest);
    }

    /* renamed from: a */
    protected <X extends AmazonWebServiceRequest> X m63355a(X x, String str) {
        x.getRequestClientOptions().m66307b(str);
        return x;
    }

    /* renamed from: b */
    public List<Future<UploadPartResult>> m63348b() {
        return this.f8323a;
    }

    /* renamed from: c */
    protected UploadObjectRequest m63346c() {
        return this.f8324b;
    }

    /* renamed from: d */
    protected String m63345d() {
        return this.f8325c;
    }

    /* renamed from: e */
    protected S3DirectSpi m63344e() {
        return this.f8326d;
    }

    /* renamed from: f */
    protected AmazonS3 m63343f() {
        return this.f8327e;
    }

    /* renamed from: g */
    protected ExecutorService m63342g() {
        return this.f8328f;
    }
}
