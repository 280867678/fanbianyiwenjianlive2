package com.seven.movie.uploadfilm.mvp.model.data;

import com.amazonaws.services.p025s3.AmazonS3;
import com.amazonaws.services.p025s3.model.AbortMultipartUploadRequest;
import kotlin.Metadata;
import timber.log.Timber;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "run"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class UploadManager$abort$1 implements Runnable {
    public static final UploadManager$abort$1 INSTANCE = new UploadManager$abort$1();

    UploadManager$abort$1() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        try {
            UploadManager.INSTANCE.clearCacheUpload();
            if (UploadManager.access$getS3Client$p(UploadManager.INSTANCE) != null) {
                AmazonS3 access$getS3Client$p = UploadManager.access$getS3Client$p(UploadManager.INSTANCE);
                UploadManager uploadManager = UploadManager.INSTANCE;
                str = UploadManager.bucket;
                UploadManager uploadManager2 = UploadManager.INSTANCE;
                str2 = UploadManager.key;
                UploadManager uploadManager3 = UploadManager.INSTANCE;
                str3 = UploadManager.uploadId;
                access$getS3Client$p.abortMultipartUpload(new AbortMultipartUploadRequest(str, str2, str3));
            }
        } catch (Exception e) {
            Timber.tag("kkk").mo18i(e.getMessage(), new Object[0]);
        }
    }
}
