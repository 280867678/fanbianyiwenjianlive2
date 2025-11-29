package com.tencent.cos.xml.transfer;

import android.content.Context;
import android.support.p001v4.media.session.PlaybackStateCompat;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.AbortMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadResult;
import com.tencent.cos.xml.model.object.InitMultipartUploadRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadResult;
import com.tencent.cos.xml.model.object.ListPartsRequest;
import com.tencent.cos.xml.model.object.ListPartsResult;
import com.tencent.cos.xml.model.object.ObjectRequest;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.cos.xml.model.object.PutObjectResult;
import com.tencent.cos.xml.model.object.UploadPartRequest;
import com.tencent.cos.xml.model.object.UploadPartResult;
import com.tencent.cos.xml.model.tag.ListParts;
import com.tencent.cos.xml.utils.SharePreferenceUtils;
import com.tencent.qcloud.core.http.HttpTaskMetrics;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@Deprecated
/* loaded from: classes2.dex */
public class UploadService {
    public static final long SIZE_LIMIT = 2097152;
    public static String TAG = "UploadService";
    public AtomicLong ALREADY_SEND_DATA_LEN;
    public volatile int ERROR_EXIT_FLAG;
    public AtomicInteger UPLOAD_PART_COUNT;
    public String bucket;
    public CompleteMultiUploadRequest completeMultiUploadRequest;
    public String cosPath;
    public CosXmlProgressListener cosXmlProgressListener;
    public CosXmlSimpleService cosXmlService;
    public EncryptionType encryptionType;
    public long endTime;
    public long fileLength;
    public List<String> headers;
    public InitMultipartUploadRequest initMultipartUploadRequest;
    public boolean isNeedMd5;
    public boolean isSupportAccelerate;
    public ListPartsRequest listPartsRequest;
    public Exception mException;
    public byte[] objectSync;
    public OnGetHttpTaskMetrics onGetHttpTaskMetrics;
    public OnSignatureListener onSignatureListener;
    public OnUploadInfoListener onUploadInfoListener;
    public Map<Integer, C3427g> partStructMap;
    public PutObjectRequest putObjectRequest;
    public ResumeData resumeData;
    public SharePreferenceUtils sharePreferenceUtils;
    public long sliceSize;
    public String srcPath;
    public long startTime;
    public String uploadId;
    public Map<UploadPartRequest, Long> uploadPartRequestLongMap;
    public UploadServiceResult uploadServiceResult;

    /* loaded from: classes2.dex */
    public enum EncryptionType {
        SSE,
        SSEC,
        SSEKMS,
        NONE
    }

    /* loaded from: classes2.dex */
    public interface OnGetHttpTaskMetrics {
        void onGetHttpMetrics(String str, HttpTaskMetrics httpTaskMetrics);
    }

    /* loaded from: classes2.dex */
    public interface OnSignatureListener {
        String onGetSign(CosXmlRequest cosXmlRequest);
    }

    /* loaded from: classes2.dex */
    public interface OnUploadInfoListener {
        void onInfo(ResumeData resumeData);
    }

    /* loaded from: classes2.dex */
    public static class ResumeData {
        public String bucket;
        public String cosPath;
        public String customerKeyForSSEC;
        public String customerKeyIdForSSEKMS;
        public String jsonContentForSSEKMS;
        public long sliceSize;
        public String srcPath;
        public String uploadId;
    }

    /* loaded from: classes2.dex */
    public static class UploadServiceResult extends CosXmlResult {
        public String eTag;

        @Override // com.tencent.cos.xml.model.CosXmlResult
        public String printResult() {
            return super.printResult() + "\neTag:" + this.eTag + "\naccessUrl:" + this.accessUrl;
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$a */
    /* loaded from: classes2.dex */
    public class C3421a extends HttpTaskMetrics {

        /* renamed from: a */
        public final /* synthetic */ String f10315a;

        public C3421a(String str) {
            this.f10315a = str;
        }

        @Override // com.tencent.qcloud.core.http.HttpTaskMetrics
        public void onDataReady() {
            super.onDataReady();
            UploadService.this.onGetHttpTaskMetrics.onGetHttpMetrics(this.f10315a, this);
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$b */
    /* loaded from: classes2.dex */
    public class C3422b implements CosXmlResultListener {
        public C3422b() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            synchronized (UploadService.this.objectSync) {
                if (cosXmlClientException != null) {
                    UploadService.this.mException = cosXmlClientException;
                } else {
                    UploadService.this.mException = cosXmlServiceException;
                }
                UploadService.this.ERROR_EXIT_FLAG = 1;
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            synchronized (UploadService.this.objectSync) {
                PutObjectResult putObjectResult = (PutObjectResult) cosXmlResult;
                if (UploadService.this.uploadServiceResult == null) {
                    UploadService.this.uploadServiceResult = new UploadServiceResult();
                }
                UploadService.this.uploadServiceResult.httpCode = putObjectResult.httpCode;
                UploadService.this.uploadServiceResult.httpMessage = putObjectResult.httpMessage;
                UploadService.this.uploadServiceResult.headers = putObjectResult.headers;
                UploadService.this.uploadServiceResult.eTag = putObjectResult.eTag;
            }
            UploadService.this.UPLOAD_PART_COUNT.decrementAndGet();
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$c */
    /* loaded from: classes2.dex */
    public class C3423c implements CosXmlResultListener {

        /* renamed from: a */
        public final /* synthetic */ C3427g f10318a;

        public C3423c(C3427g gVar) {
            this.f10318a = gVar;
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            synchronized (UploadService.this.objectSync) {
                if (cosXmlClientException != null) {
                    UploadService.this.mException = cosXmlClientException;
                } else {
                    UploadService.this.mException = cosXmlServiceException;
                }
                UploadService.this.ERROR_EXIT_FLAG = 1;
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            synchronized (UploadService.this.objectSync) {
                this.f10318a.f10329e = ((UploadPartResult) cosXmlResult).eTag;
                this.f10318a.f10326b = true;
            }
            UploadService.this.UPLOAD_PART_COUNT.decrementAndGet();
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$d */
    /* loaded from: classes2.dex */
    public class C3424d implements CosXmlProgressListener {

        /* renamed from: a */
        public final /* synthetic */ UploadPartRequest f10320a;

        public C3424d(UploadPartRequest uploadPartRequest) {
            this.f10320a = uploadPartRequest;
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            synchronized (UploadService.this.objectSync) {
                try {
                    long addAndGet = UploadService.this.ALREADY_SEND_DATA_LEN.addAndGet(j - ((Long) UploadService.this.uploadPartRequestLongMap.get(this.f10320a)).longValue());
                    UploadService.this.uploadPartRequestLongMap.put(this.f10320a, Long.valueOf(j));
                    if (UploadService.this.cosXmlProgressListener != null) {
                        UploadService.this.cosXmlProgressListener.onProgress(addAndGet, UploadService.this.fileLength);
                    }
                } catch (Exception unused) {
                    if (UploadService.this.ERROR_EXIT_FLAG > 0) {
                        QCloudLogger.m12412d(UploadService.TAG, "upload file has been abort", new Object[0]);
                    }
                }
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$e */
    /* loaded from: classes2.dex */
    public class C3425e implements CosXmlResultListener {

        /* renamed from: a */
        public final /* synthetic */ CosXmlResultListener f10322a;

        public C3425e(CosXmlResultListener cosXmlResultListener) {
            this.f10322a = cosXmlResultListener;
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            this.f10322a.onFail(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            UploadService.this.realCancel();
            UploadService.this.clear();
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            this.f10322a.onSuccess(cosXmlRequest, cosXmlResult);
            UploadService.this.realCancel();
            UploadService.this.clear();
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$f */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3426f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10324a = new int[EncryptionType.values().length];

        static {
            try {
                f10324a[EncryptionType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10324a[EncryptionType.SSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10324a[EncryptionType.SSEC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10324a[EncryptionType.SSEKMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.UploadService$g */
    /* loaded from: classes2.dex */
    public static class C3427g {

        /* renamed from: a */
        public int f10325a;

        /* renamed from: b */
        public boolean f10326b;

        /* renamed from: c */
        public long f10327c;

        /* renamed from: d */
        public long f10328d;

        /* renamed from: e */
        public String f10329e;

        public C3427g() {
        }

        public /* synthetic */ C3427g(C3421a aVar) {
            this();
        }
    }

    public UploadService(CosXmlSimpleService cosXmlSimpleService, ResumeData resumeData) {
        this.sliceSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.objectSync = new byte[0];
        this.startTime = -1L;
        this.endTime = -1L;
        this.headers = new ArrayList();
        this.isNeedMd5 = false;
        this.encryptionType = EncryptionType.NONE;
        this.isSupportAccelerate = false;
        this.cosXmlService = cosXmlSimpleService;
        init(resumeData);
    }

    private void abortMultiUpload(CosXmlResultListener cosXmlResultListener) {
        String str = this.uploadId;
        if (str != null) {
            AbortMultiUploadRequest abortMultiUploadRequest = new AbortMultiUploadRequest(this.bucket, this.cosPath, str);
            OnSignatureListener onSignatureListener = this.onSignatureListener;
            if (onSignatureListener != null) {
                abortMultiUploadRequest.setSign(onSignatureListener.onGetSign(abortMultiUploadRequest));
            } else {
                setSignTime(abortMultiUploadRequest);
            }
            getHttpMetrics(abortMultiUploadRequest, "AbortMultiUploadRequest");
            try {
                setRequestHeaders(abortMultiUploadRequest);
                setSupportAccelerate(abortMultiUploadRequest);
                this.cosXmlService.abortMultiUploadAsync(abortMultiUploadRequest, new C3425e(cosXmlResultListener));
            } catch (CosXmlClientException e) {
                cosXmlResultListener.onFail(abortMultiUploadRequest, e, null);
            }
        }
    }

    private void checkParameter() throws CosXmlClientException {
        String str = this.srcPath;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                this.fileLength = file.length();
                return;
            }
        }
        int code = ClientErrorCode.INVALID_ARGUMENT.getCode();
        throw new CosXmlClientException(code, "srcPath :" + this.srcPath + " is invalid or is not exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clear() {
        this.putObjectRequest = null;
        this.initMultipartUploadRequest = null;
        this.listPartsRequest = null;
        this.completeMultiUploadRequest = null;
        this.partStructMap.clear();
        this.uploadPartRequestLongMap.clear();
    }

    private CompleteMultiUploadResult completeMultiUpload() throws CosXmlServiceException, CosXmlClientException {
        this.completeMultiUploadRequest = new CompleteMultiUploadRequest(this.bucket, this.cosPath, this.uploadId, null);
        for (Map.Entry<Integer, C3427g> entry : this.partStructMap.entrySet()) {
            C3427g value = entry.getValue();
            this.completeMultiUploadRequest.setPartNumberAndETag(value.f10325a, value.f10329e);
        }
        OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
            completeMultiUploadRequest.setSign(onSignatureListener.onGetSign(completeMultiUploadRequest));
        } else {
            setSignTime(this.completeMultiUploadRequest);
        }
        getHttpMetrics(this.completeMultiUploadRequest, "CompleteMultiUploadResult");
        setRequestHeaders(this.completeMultiUploadRequest);
        setSupportAccelerate(this.completeMultiUploadRequest);
        this.completeMultiUploadRequest.setNeedMD5(this.isNeedMd5);
        return this.cosXmlService.completeMultiUpload(this.completeMultiUploadRequest);
    }

    private void getHttpMetrics(CosXmlRequest cosXmlRequest, String str) {
        if (this.onGetHttpTaskMetrics != null) {
            cosXmlRequest.attachMetrics(new C3421a(str));
        }
    }

    private InitMultipartUploadResult initMultiUpload() throws CosXmlServiceException, CosXmlClientException {
        this.initMultipartUploadRequest = new InitMultipartUploadRequest(this.bucket, this.cosPath);
        OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            InitMultipartUploadRequest initMultipartUploadRequest = this.initMultipartUploadRequest;
            initMultipartUploadRequest.setSign(onSignatureListener.onGetSign(initMultipartUploadRequest));
        } else {
            setSignTime(this.initMultipartUploadRequest);
        }
        getHttpMetrics(this.initMultipartUploadRequest, "InitMultipartUploadRequest");
        setRequestHeaders(this.initMultipartUploadRequest);
        setSupportAccelerate(this.initMultipartUploadRequest);
        setEncryption(this.initMultipartUploadRequest);
        return this.cosXmlService.initMultipartUpload(this.initMultipartUploadRequest);
    }

    private void initSlicePart() throws CosXmlClientException {
        String str = this.srcPath;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                this.fileLength = file.length();
            } else {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "upload file does not exist");
            }
        }
        long j = this.fileLength;
        if (j > 0) {
            long j2 = this.sliceSize;
            if (j2 > 0) {
                int i = (int) (j / j2);
                int i2 = 1;
                while (i2 < i) {
                    C3427g gVar = new C3427g(null);
                    gVar.f10326b = false;
                    gVar.f10325a = i2;
                    long j3 = this.sliceSize;
                    gVar.f10327c = (i2 - 1) * j3;
                    gVar.f10328d = j3;
                    this.partStructMap.put(Integer.valueOf(i2), gVar);
                    i2++;
                }
                C3427g gVar2 = new C3427g(null);
                gVar2.f10326b = false;
                gVar2.f10325a = i2;
                gVar2.f10327c = (i2 - 1) * this.sliceSize;
                gVar2.f10328d = this.fileLength - gVar2.f10327c;
                this.partStructMap.put(Integer.valueOf(i2), gVar2);
                this.UPLOAD_PART_COUNT.set(i2);
                return;
            }
        }
        throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "file size or slice size less than 0");
    }

    private ListPartsResult listPart() throws CosXmlServiceException, CosXmlClientException {
        this.listPartsRequest = new ListPartsRequest(this.bucket, this.cosPath, this.uploadId);
        OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            ListPartsRequest listPartsRequest = this.listPartsRequest;
            listPartsRequest.setSign(onSignatureListener.onGetSign(listPartsRequest));
        } else {
            setSignTime(this.listPartsRequest);
        }
        getHttpMetrics(this.listPartsRequest, "ListPartsRequest");
        setRequestHeaders(this.listPartsRequest);
        setSupportAccelerate(this.listPartsRequest);
        return this.cosXmlService.listParts(this.listPartsRequest);
    }

    private UploadServiceResult multiUploadParts() throws CosXmlClientException, CosXmlServiceException {
        initSlicePart();
        if (this.uploadId != null) {
            updateSlicePart(listPart());
        } else {
            this.uploadId = initMultiUpload().initMultipartUpload.uploadId;
        }
        if (this.onUploadInfoListener != null) {
            ResumeData resumeData = new ResumeData();
            resumeData.bucket = this.bucket;
            resumeData.cosPath = this.cosPath;
            resumeData.sliceSize = this.sliceSize;
            resumeData.srcPath = this.srcPath;
            resumeData.uploadId = this.uploadId;
            ResumeData resumeData2 = this.resumeData;
            resumeData.customerKeyForSSEC = resumeData2.customerKeyForSSEC;
            resumeData.customerKeyIdForSSEKMS = resumeData2.customerKeyIdForSSEKMS;
            resumeData.jsonContentForSSEKMS = resumeData2.jsonContentForSSEKMS;
            this.onUploadInfoListener.onInfo(resumeData);
        }
        updateSharePreference(this.uploadId);
        for (Map.Entry<Integer, C3427g> entry : this.partStructMap.entrySet()) {
            C3427g value = entry.getValue();
            if (!value.f10326b) {
                uploadPart(value.f10325a, value.f10327c, value.f10328d, new C3423c(value));
            }
        }
        while (this.UPLOAD_PART_COUNT.get() > 0 && this.ERROR_EXIT_FLAG == 0) {
        }
        clearSharePreference();
        if (this.ERROR_EXIT_FLAG > 0) {
            int i = this.ERROR_EXIT_FLAG;
            if (i == 1) {
                realCancel();
                Exception exc = this.mException;
                if (exc == null) {
                    throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), "unknown exception");
                } else if (exc instanceof CosXmlClientException) {
                    throw ((CosXmlClientException) exc);
                } else if (exc instanceof CosXmlServiceException) {
                    throw ((CosXmlServiceException) exc);
                }
            } else if (i == 2) {
                realCancel();
                clear();
                throw new CosXmlClientException(ClientErrorCode.USER_CANCELLED.getCode(), "request is cancelled by manual pause");
            } else if (i == 3) {
                throw new CosXmlClientException(ClientErrorCode.USER_CANCELLED.getCode(), "request is cancelled by abort request");
            }
        }
        CompleteMultiUploadResult completeMultiUpload = completeMultiUpload();
        if (this.uploadServiceResult == null) {
            this.uploadServiceResult = new UploadServiceResult();
        }
        UploadServiceResult uploadServiceResult = this.uploadServiceResult;
        uploadServiceResult.httpCode = completeMultiUpload.httpCode;
        uploadServiceResult.httpMessage = completeMultiUpload.httpMessage;
        uploadServiceResult.headers = completeMultiUpload.headers;
        uploadServiceResult.eTag = completeMultiUpload.completeMultipartUpload.eTag;
        uploadServiceResult.accessUrl = this.cosXmlService.getAccessUrl(this.completeMultiUploadRequest);
        return this.uploadServiceResult;
    }

    private UploadServiceResult putObject(String str, String str2, String str3) throws CosXmlClientException, CosXmlServiceException {
        this.UPLOAD_PART_COUNT.set(1);
        this.putObjectRequest = new PutObjectRequest(str, str2, str3);
        this.putObjectRequest.setProgressListener(this.cosXmlProgressListener);
        OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            PutObjectRequest putObjectRequest = this.putObjectRequest;
            putObjectRequest.setSign(onSignatureListener.onGetSign(putObjectRequest));
        } else {
            setSignTime(this.putObjectRequest);
        }
        getHttpMetrics(this.putObjectRequest, "PutObjectRequest");
        setRequestHeaders(this.putObjectRequest);
        setSupportAccelerate(this.putObjectRequest);
        setEncryption(this.putObjectRequest);
        this.putObjectRequest.setNeedMD5(this.isNeedMd5);
        this.cosXmlService.putObjectAsync(this.putObjectRequest, new C3422b());
        while (this.UPLOAD_PART_COUNT.get() > 0 && this.ERROR_EXIT_FLAG == 0) {
        }
        if (this.ERROR_EXIT_FLAG > 0) {
            int i = this.ERROR_EXIT_FLAG;
            if (i == 1) {
                realCancel();
                Exception exc = this.mException;
                if (exc == null) {
                    throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), "unknown exception");
                } else if (exc instanceof CosXmlClientException) {
                    throw ((CosXmlClientException) exc);
                } else if (exc instanceof CosXmlServiceException) {
                    throw ((CosXmlServiceException) exc);
                }
            } else if (i == 2) {
                realCancel();
                clear();
                throw new CosXmlClientException(ClientErrorCode.USER_CANCELLED.getCode(), "request is cancelled by manual pause");
            } else if (i == 3) {
                throw new CosXmlClientException(ClientErrorCode.USER_CANCELLED.getCode(), "request is cancelled by abort request");
            }
        }
        this.uploadServiceResult.accessUrl = this.cosXmlService.getAccessUrl(this.putObjectRequest);
        return this.uploadServiceResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realCancel() {
        this.cosXmlService.cancel(this.putObjectRequest);
        this.cosXmlService.cancel(this.initMultipartUploadRequest);
        this.cosXmlService.cancel(this.listPartsRequest);
        this.cosXmlService.cancel(this.completeMultiUploadRequest);
        Map<UploadPartRequest, Long> map = this.uploadPartRequestLongMap;
        if (map != null) {
            for (UploadPartRequest uploadPartRequest : map.keySet()) {
                this.cosXmlService.cancel(uploadPartRequest);
            }
        }
    }

    private void setEncryption(CosXmlRequest cosXmlRequest) throws CosXmlClientException {
        int i;
        if (cosXmlRequest != null && (i = C3426f.f10324a[this.encryptionType.ordinal()]) != 1) {
            if (i == 2) {
                ((ObjectRequest) cosXmlRequest).setCOSServerSideEncryption();
            } else if (i == 3) {
                ((ObjectRequest) cosXmlRequest).setCOSServerSideEncryptionWithCustomerKey(this.resumeData.customerKeyForSSEC);
            } else if (i == 4) {
                ResumeData resumeData = this.resumeData;
                ((ObjectRequest) cosXmlRequest).setCOSServerSideEncryptionWithKMS(resumeData.customerKeyIdForSSEKMS, resumeData.jsonContentForSSEKMS);
            }
        }
    }

    private void setSignTime(CosXmlRequest cosXmlRequest) {
        if (cosXmlRequest != null) {
            long j = this.startTime;
            if (j > 0) {
                long j2 = this.endTime;
                if (j2 >= j) {
                    cosXmlRequest.setSign(j, j2);
                }
            }
        }
    }

    private void setSupportAccelerate(CosXmlRequest cosXmlRequest) {
        boolean z;
        if (cosXmlRequest != null && (z = this.isSupportAccelerate)) {
            cosXmlRequest.isSupportAccelerate(z);
        }
    }

    private void updateSlicePart(ListPartsResult listPartsResult) {
        ListParts listParts;
        List<ListParts.Part> list;
        if (!(listPartsResult == null || (listParts = listPartsResult.listParts) == null || (list = listParts.parts) == null)) {
            for (ListParts.Part part : list) {
                if (this.partStructMap.containsKey(Integer.valueOf(part.partNumber))) {
                    C3427g gVar = this.partStructMap.get(Integer.valueOf(part.partNumber));
                    gVar.f10326b = true;
                    gVar.f10329e = part.eTag;
                    this.UPLOAD_PART_COUNT.decrementAndGet();
                    this.ALREADY_SEND_DATA_LEN.addAndGet(Long.parseLong(part.size));
                }
            }
        }
    }

    private void uploadPart(int i, long j, long j2, CosXmlResultListener cosXmlResultListener) {
        UploadPartRequest uploadPartRequest = new UploadPartRequest(this.bucket, this.cosPath, i, this.srcPath, j, j2, this.uploadId);
        this.uploadPartRequestLongMap.put(uploadPartRequest, 0L);
        uploadPartRequest.setNeedMD5(this.isNeedMd5);
        OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            uploadPartRequest.setSign(onSignatureListener.onGetSign(uploadPartRequest));
        } else {
            setSignTime(uploadPartRequest);
        }
        getHttpMetrics(uploadPartRequest, "UploadPartRequest");
        try {
            setRequestHeaders(uploadPartRequest);
            setSupportAccelerate(uploadPartRequest);
            setEncryption(uploadPartRequest);
            uploadPartRequest.setProgressListener(new C3424d(uploadPartRequest));
            this.cosXmlService.uploadPartAsync(uploadPartRequest, cosXmlResultListener);
        } catch (CosXmlClientException e) {
            cosXmlResultListener.onFail(this.putObjectRequest, e, null);
        }
    }

    public void abort(CosXmlResultListener cosXmlResultListener) {
        this.ERROR_EXIT_FLAG = 3;
        abortMultiUpload(cosXmlResultListener);
    }

    public void clearSharePreference() {
        SharePreferenceUtils sharePreferenceUtils = this.sharePreferenceUtils;
        if (sharePreferenceUtils != null) {
            sharePreferenceUtils.clear(getKey(this.cosXmlService, this.bucket, this.cosPath, this.srcPath, this.sliceSize));
        }
    }

    public String getKey(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, long j) {
        File file = new File(str3);
        String str4 = null;
        if (!file.exists()) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (cosXmlSimpleService != null) {
            str4 = cosXmlSimpleService.getAppid();
        }
        stringBuffer.append(str4);
        stringBuffer.append(";");
        stringBuffer.append(str);
        stringBuffer.append(";");
        stringBuffer.append(str2);
        stringBuffer.append(";");
        stringBuffer.append(str3);
        stringBuffer.append(";");
        stringBuffer.append(file.length());
        stringBuffer.append(";");
        stringBuffer.append(file.lastModified());
        stringBuffer.append(";");
        stringBuffer.append(j);
        return stringBuffer.toString();
    }

    public void init(ResumeData resumeData) {
        this.bucket = resumeData.bucket;
        this.cosPath = resumeData.cosPath;
        this.srcPath = resumeData.srcPath;
        this.sliceSize = resumeData.sliceSize;
        this.uploadId = resumeData.uploadId;
        this.UPLOAD_PART_COUNT = new AtomicInteger(0);
        this.ALREADY_SEND_DATA_LEN = new AtomicLong(0L);
        this.ERROR_EXIT_FLAG = 0;
        this.partStructMap = new LinkedHashMap();
        this.uploadPartRequestLongMap = new LinkedHashMap();
        this.resumeData = resumeData;
    }

    public void isSupportAccelerate(boolean z) {
        this.isSupportAccelerate = z;
    }

    public ResumeData pause() {
        this.ERROR_EXIT_FLAG = 2;
        ResumeData resumeData = new ResumeData();
        resumeData.bucket = this.bucket;
        resumeData.cosPath = this.cosPath;
        resumeData.sliceSize = this.sliceSize;
        resumeData.srcPath = this.srcPath;
        resumeData.uploadId = this.uploadId;
        ResumeData resumeData2 = this.resumeData;
        resumeData.customerKeyForSSEC = resumeData2.customerKeyForSSEC;
        resumeData.customerKeyIdForSSEKMS = resumeData2.customerKeyIdForSSEKMS;
        resumeData.jsonContentForSSEKMS = resumeData2.jsonContentForSSEKMS;
        return resumeData;
    }

    public CosXmlResult resume(ResumeData resumeData) throws CosXmlServiceException, CosXmlClientException {
        init(resumeData);
        return upload();
    }

    public void setCOSServerSideEncryptionType(EncryptionType encryptionType) {
        this.encryptionType = encryptionType;
    }

    public void setNeedMd5(boolean z) {
        this.isNeedMd5 = z;
    }

    public void setOnGetHttpTaskMetrics(OnGetHttpTaskMetrics onGetHttpTaskMetrics) {
        this.onGetHttpTaskMetrics = onGetHttpTaskMetrics;
    }

    public void setOnSignatureListener(OnSignatureListener onSignatureListener) {
        this.onSignatureListener = onSignatureListener;
    }

    public void setOnUploadInfoListener(OnUploadInfoListener onUploadInfoListener) {
        this.onUploadInfoListener = onUploadInfoListener;
    }

    public void setProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.cosXmlProgressListener = cosXmlProgressListener;
    }

    public void setRequestHeaders(String str, String str2) {
        if (str != null && str2 != null) {
            this.headers.add(str);
            this.headers.add(str2);
        }
    }

    public void setSign(long j, long j2) {
        this.startTime = j;
        this.endTime = j2;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public boolean updateSharePreference(String str) {
        SharePreferenceUtils sharePreferenceUtils = this.sharePreferenceUtils;
        if (sharePreferenceUtils != null) {
            return sharePreferenceUtils.updateValue(getKey(this.cosXmlService, this.bucket, this.cosPath, this.srcPath, this.sliceSize), str);
        }
        return false;
    }

    public UploadServiceResult upload() throws CosXmlClientException, CosXmlServiceException {
        checkParameter();
        if (this.fileLength < 2097152) {
            return putObject(this.bucket, this.cosPath, this.srcPath);
        }
        return multiUploadParts();
    }

    private void setRequestHeaders(CosXmlRequest cosXmlRequest) throws CosXmlClientException {
        if (cosXmlRequest != null) {
            int size = this.headers.size();
            for (int i = 0; i < size - 2; i += 2) {
                cosXmlRequest.setRequestHeaders(this.headers.get(i), this.headers.get(i + 1), false);
            }
        }
    }

    public UploadService(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, long j, Context context) {
        String str4;
        this.sliceSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.objectSync = new byte[0];
        this.startTime = -1L;
        this.endTime = -1L;
        this.headers = new ArrayList();
        this.isNeedMd5 = false;
        this.encryptionType = EncryptionType.NONE;
        this.isSupportAccelerate = false;
        if (context != null) {
            this.sharePreferenceUtils = SharePreferenceUtils.instance(context.getApplicationContext());
            String key = getKey(cosXmlSimpleService, str, str2, str3, j);
            if (key != null) {
                str4 = this.sharePreferenceUtils.getValue(key);
                ResumeData resumeData = new ResumeData();
                resumeData.bucket = str;
                resumeData.cosPath = str2;
                resumeData.sliceSize = j;
                resumeData.srcPath = str3;
                resumeData.uploadId = str4;
                this.cosXmlService = cosXmlSimpleService;
                init(resumeData);
            }
        }
        str4 = null;
        ResumeData resumeData2 = new ResumeData();
        resumeData2.bucket = str;
        resumeData2.cosPath = str2;
        resumeData2.sliceSize = j;
        resumeData2.srcPath = str3;
        resumeData2.uploadId = str4;
        this.cosXmlService = cosXmlSimpleService;
        init(resumeData2);
    }
}
