package com.seven.movie.uploadfilm.mvp.model.data;

import android.util.Log;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.BasicSessionCredentials;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.services.p025s3.AmazonS3;
import com.amazonaws.services.p025s3.AmazonS3Client;
import com.amazonaws.services.p025s3.S3ClientOptions;
import com.amazonaws.services.p025s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p025s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p025s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p025s3.model.ObjectMetadata;
import com.amazonaws.services.p025s3.model.PartETag;
import com.amazonaws.services.p025s3.model.UploadPartRequest;
import com.amazonaws.services.p025s3.model.UploadPartResult;
import com.luck.picture.lib.config.PictureConfig;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0011J\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u0017H\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u0015H\u0002J\u0012\u0010 \u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0002J.\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J \u0010'\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m104d2 = {"Lcom/seven/movie/uploadfilm/mvp/model/data/UploadManager;", "", "()V", "UPLOAD_FILE_OFFSET", "", "UPLOAD_ID", "UPLOAD_PART_NUMBER", "bucket", "key", "partETags", "Ljava/util/ArrayList;", "Lcom/amazonaws/services/s3/model/PartETag;", "Lkotlin/collections/ArrayList;", "s3Client", "Lcom/amazonaws/services/s3/AmazonS3;", "uploadId", "abort", "", "cacheUploadId", "cacheUploadPartInfo", "partNumber", "", "fileOffset", "", "clearCacheUpload", "exeUploadFile", PictureConfig.EXTRA_VIDEO_PATH, "callback", "Lcom/seven/movie/commonservice/lvideo/service/DownloadCallBack;", "getCacheUploadFileOffset", "getCacheUploadId", "getCacheUploadPartNumber", "getType", "video", "initUpLoad", "accessKey", "secretKey", "endPoint", "token", "uploadFile", "writeToFile", "text", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class UploadManager {
    @NotNull
    public static final String UPLOAD_FILE_OFFSET = "upload_file_offset";
    @NotNull
    public static final String UPLOAD_ID = "upload_id";
    @NotNull
    public static final String UPLOAD_PART_NUMBER = "upload_part_number";
    private static AmazonS3 s3Client;
    private static String uploadId;
    public static final UploadManager INSTANCE = new UploadManager();
    private static String key = "";
    private static ArrayList<PartETag> partETags = new ArrayList<>();
    private static String bucket = "";

    private UploadManager() {
    }

    public static final /* synthetic */ AmazonS3 access$getS3Client$p(UploadManager uploadManager) {
        AmazonS3 amazonS3 = s3Client;
        if (amazonS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("s3Client");
        }
        return amazonS3;
    }

    public final void initUpLoad(@NotNull String accessKey, @NotNull String secretKey, @NotNull String endPoint, @NotNull String token, @NotNull String bucket2) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(bucket2, "bucket");
        bucket = bucket2;
        BasicSessionCredentials basicSessionCredentials = new BasicSessionCredentials(accessKey, secretKey, token);
        ClientConfiguration clientConfiguration = new ClientConfiguration();
        clientConfiguration.setProtocol(Protocol.HTTP);
        clientConfiguration.setConnectionTimeout(50000);
        clientConfiguration.setSocketTimeout(50000);
        s3Client = new AmazonS3Client(basicSessionCredentials, clientConfiguration);
        AmazonS3 amazonS3 = s3Client;
        if (amazonS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("s3Client");
        }
        amazonS3.setEndpoint(endPoint);
        S3ClientOptions s3ClientOptions = new S3ClientOptions();
        s3ClientOptions.setPathStyleAccess(true);
        AmazonS3 amazonS32 = s3Client;
        if (amazonS32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("s3Client");
        }
        amazonS32.setS3ClientOptions(s3ClientOptions);
    }

    public final void exeUploadFile(@NotNull String videoPath, @NotNull String key2, @NotNull DownloadCallBack callback) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(key2, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            uploadFile(videoPath, key2, callback);
        } catch (AmazonServiceException e) {
            e.printStackTrace();
            callback.onFail(e.getErrorCode());
        } catch (Exception e2) {
            e2.printStackTrace();
            if (e2 instanceof HttpException) {
                callback.onFail(String.valueOf(((HttpException) e2).code()));
                return;
            }
            callback.onFail("500 " + e2.getMessage());
        }
    }

    private final void uploadFile(String str, String str2, final DownloadCallBack downloadCallBack) {
        String str3;
        long j;
        int i;
        long j2 = 5242880;
        key = str2;
        uploadId = getCacheUploadId();
        String str4 = uploadId;
        boolean z = str4 == null || str4.length() == 0;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        ObjectMetadata objectMetadata = new ObjectMetadata();
        objectMetadata.setContentType(getType(str));
        InitiateMultipartUploadRequest initiateMultipartUploadRequest = new InitiateMultipartUploadRequest(bucket, str2);
        initiateMultipartUploadRequest.setObjectMetadata(objectMetadata);
        AmazonS3 amazonS3 = s3Client;
        if (amazonS3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("s3Client");
        }
        InitiateMultipartUploadResult initResponse = amazonS3.initiateMultipartUpload(initiateMultipartUploadRequest);
        if (z) {
            Intrinsics.checkNotNullExpressionValue(initResponse, "initResponse");
            uploadId = initResponse.getUploadId();
            String str5 = uploadId;
            Intrinsics.checkNotNull(str5);
            cacheUploadId(str5);
            str3 = "s3Client";
            i = 1;
            j = 0;
        } else {
            Log.i("UUU", "uploadId: " + uploadId + " key: " + str2 + ' ');
            Intrinsics.checkNotNullExpressionValue(initResponse, "initResponse");
            initResponse.setUploadId(uploadId);
            i = getCacheUploadPartNumber();
            j = getCacheUploadFileOffset();
            longRef.element = j;
            StringBuilder sb = new StringBuilder();
            str3 = "s3Client";
            sb.append("partNumber: ");
            sb.append(i);
            sb.append(" uploadFileOffset: ");
            sb.append(j);
            sb.append(" initResponse.uploadId: ");
            sb.append(initResponse);
            sb.append(".uploadId");
            Log.i("UUU", sb.toString());
        }
        Log.i("UUU", "uploadId: " + uploadId + " key: " + str2 + ' ');
        File file = new File(str);
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = file.length();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        while (true) {
            long j3 = longRef2.element;
            if (j >= j3) {
                break;
            }
            UploadPartRequest withPartSize = new UploadPartRequest().withBucketName(bucket).withKey(str2).withUploadId(uploadId).withPartNumber(i).withFileOffset(j).withFile(file).withObjectMetadata(objectMetadata).withPartSize(Math.min(j2, j3 - j));
            withPartSize.setGeneralProgressListener(new ProgressListener() { // from class: com.seven.movie.uploadfilm.mvp.model.data.UploadManager$uploadFile$1
                @Override // com.amazonaws.event.ProgressListener
                public final void progressChanged(ProgressEvent it2) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    int eventCode = it2.getEventCode();
                    if (eventCode == 0) {
                        Ref.LongRef.this.element += it2.getBytesTransferred();
                        intRef.element = (int) ((Ref.LongRef.this.element * 100) / longRef2.element);
                    } else if (eventCode != 4 && eventCode == 8) {
                        Timber.tag("kkk").mo18i("上传失败,请稍后重试", new Object[0]);
                    }
                    Ref.IntRef intRef2 = intRef;
                    if (intRef2.element >= 100) {
                        intRef2.element = 100;
                    }
                    Timber.tag("kkk").mo18i("progress = " + intRef.element, new Object[0]);
                    downloadCallBack.onProgress(intRef.element);
                }
            });
            AmazonS3 amazonS32 = s3Client;
            if (amazonS32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
            }
            UploadPartResult uploadResult = amazonS32.uploadPart(withPartSize);
            ArrayList<PartETag> arrayList = partETags;
            Intrinsics.checkNotNullExpressionValue(uploadResult, "uploadResult");
            arrayList.add(uploadResult.getPartETag());
            cacheUploadPartInfo(i, j);
            Log.i("UUU", " save partNumber: " + i + " uploadFileOffset: " + j + ' ');
            j += j2;
            i++;
            Log.i("UUU", "uploadFileOffset: " + j + ' ');
            Log.i("UUU", "uploadResult:" + uploadResult.getPartNumber() + " curNumber:" + i);
            j2 = j2;
        }
        CompleteMultipartUploadRequest completeMultipartUploadRequest = new CompleteMultipartUploadRequest(bucket, str2, uploadId, partETags);
        AmazonS3 amazonS33 = s3Client;
        if (amazonS33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
        }
        amazonS33.completeMultipartUpload(completeMultipartUploadRequest);
        clearCacheUpload();
        downloadCallBack.success(IOUtils.DIR_SEPARATOR_UNIX + bucket + IOUtils.DIR_SEPARATOR_UNIX + str2);
    }

    private final void cacheUploadId(String str) {
        SessionManager.getDefault().putCommonCache(UPLOAD_ID, str);
    }

    private final String getCacheUploadId() {
        return SessionManager.getDefault().getCommonCache(UPLOAD_ID);
    }

    private final void cacheUploadPartInfo(int i, long j) {
        SessionManager.getDefault().putCommonCache(UPLOAD_PART_NUMBER, i);
        SessionManager.getDefault().putCommonCache(UPLOAD_FILE_OFFSET, j);
    }

    private final int getCacheUploadPartNumber() {
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(UPLOAD_PART_NUMBER);
        if (commonIntegerCache == -1) {
            return 1;
        }
        return commonIntegerCache;
    }

    private final long getCacheUploadFileOffset() {
        return SessionManager.getDefault().getCommonLongCache(UPLOAD_FILE_OFFSET);
    }

    public final void clearCacheUpload() {
        SessionManager.getDefault().putCommonCache(UPLOAD_ID, "");
        SessionManager.getDefault().putCommonCache(UPLOAD_PART_NUMBER, -1);
        SessionManager.getDefault().putCommonCache(UPLOAD_FILE_OFFSET, -1);
        partETags = new ArrayList<>();
    }

    public final void abort() {
        new Thread(UploadManager$abort$1.INSTANCE).start();
    }

    private final String getType(String str) {
        boolean contains;
        boolean contains2;
        boolean contains3;
        boolean contains4;
        boolean contains5;
        boolean contains6;
        boolean contains7;
        boolean contains8;
        boolean contains9;
        boolean contains10;
        boolean contains11;
        if (str == null) {
            return "image/jpeg";
        }
        contains = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".jpg", true);
        if (contains) {
            return "image/jpeg";
        }
        contains2 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".png", true);
        if (contains2) {
            return "image/png";
        }
        contains3 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".mp4", true);
        if (contains3) {
            return "video/mp4";
        }
        contains4 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".3gp", true);
        if (contains4) {
            return "video/3gp";
        }
        contains5 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".mpg", true);
        if (contains5) {
            return "video/mpeg";
        }
        contains6 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".avi", true);
        if (contains6) {
            return "video/avi";
        }
        contains7 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".mov", true);
        if (contains7) {
            return "video/mov";
        }
        contains8 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".mkv", true);
        if (contains8) {
            return DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_MATROSKA;
        }
        contains9 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".txt", true);
        if (!contains9) {
            contains10 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".log", true);
            if (!contains10) {
                contains11 = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) ".zip", true);
                return contains11 ? "application/x-zip-compressed" : "image/jpeg";
            }
        }
        return "text/plain";
    }

    private final void writeToFile(String str) {
        FileUtil.textToFile(str);
    }
}
