package com.tencent.cos.xml.transfer;

import com.tencent.cos.xml.BeaconService;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.AbortMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadRequest;
import com.tencent.cos.xml.model.object.CompleteMultiUploadResult;
import com.tencent.cos.xml.model.object.CopyObjectRequest;
import com.tencent.cos.xml.model.object.CopyObjectResult;
import com.tencent.cos.xml.model.object.HeadObjectRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadResult;
import com.tencent.cos.xml.model.object.ListPartsRequest;
import com.tencent.cos.xml.model.object.ListPartsResult;
import com.tencent.cos.xml.model.object.UploadPartCopyRequest;
import com.tencent.cos.xml.model.object.UploadPartCopyResult;
import com.tencent.cos.xml.model.tag.ListParts;
import com.tencent.cos.xml.transfer.COSXMLTask;
import com.tencent.qcloud.core.common.QCloudTaskStateListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class COSXMLCopyTask extends COSXMLTask {
    public AtomicBoolean IS_EXIT;
    public Object SYNC_UPLOAD_PART;
    public AtomicInteger UPLOAD_PART_COUNT;
    public CompleteMultiUploadRequest completeMultiUploadRequest;
    public CopyObjectRequest copyObjectRequest;
    public Map<Integer, C3393j> copyPartStructMap;
    public CopyObjectRequest.CopySourceStruct copySourceStruct;
    public long fileLength;
    public HeadObjectRequest headObjectRequest;
    public InitMultipartUploadRequest initMultipartUploadRequest;
    public boolean isLargeCopy;
    public AbstractC3394k largeCopyStateListenerHandler;
    public ListPartsRequest listPartsRequest;
    public long multiCopySizeDivision;
    public long sliceSize;
    public String uploadId;
    public List<UploadPartCopyRequest> uploadPartCopyRequestList;

    /* loaded from: classes2.dex */
    public static class COSXMLCopyTaskRequest extends CopyObjectRequest {
        public COSXMLCopyTaskRequest(String str, String str2, String str3, CopyObjectRequest.CopySourceStruct copySourceStruct, Map<String, List<String>> map, Map<String, String> map2) {
            super(str2, str3, copySourceStruct);
            setRegion(str);
            setRequestHeaders(map);
            setQueryParameters(map2);
        }
    }

    /* loaded from: classes2.dex */
    public static class COSXMLCopyTaskResult extends CosXmlResult {
        public String eTag;
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$a */
    /* loaded from: classes2.dex */
    public class C3384a implements AbstractC3394k {
        public C3384a() {
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLCopyTask.AbstractC3394k
        /* renamed from: a */
        public void mo12455a() {
            COSXMLCopyTask cOSXMLCopyTask = COSXMLCopyTask.this;
            cOSXMLCopyTask.uploadPartCopy(cOSXMLCopyTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLCopyTask.AbstractC3394k
        /* renamed from: b */
        public void mo12452b() {
            COSXMLCopyTask cOSXMLCopyTask = COSXMLCopyTask.this;
            cOSXMLCopyTask.uploadPartCopy(cOSXMLCopyTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLCopyTask.AbstractC3394k
        /* renamed from: c */
        public void mo12451c() {
            COSXMLCopyTask cOSXMLCopyTask = COSXMLCopyTask.this;
            cOSXMLCopyTask.completeMultiUpload(cOSXMLCopyTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLCopyTask.AbstractC3394k
        /* renamed from: a */
        public void mo12453a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            COSXMLCopyTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.cos.xml.transfer.COSXMLCopyTask.AbstractC3394k
        /* renamed from: a */
        public void mo12454a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlClientException != null) {
                BeaconService.getInstance().reportCopy(COSXMLCopyTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlClientException);
            } else if (cosXmlServiceException != 0) {
                BeaconService.getInstance().reportCopy(COSXMLCopyTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlServiceException);
                cosXmlClientException = cosXmlServiceException;
            } else {
                cosXmlClientException = new CosXmlClientException(ClientErrorCode.UNKNOWN.getCode(), "Unknown Error");
                BeaconService.getInstance().reportCopy(COSXMLCopyTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlClientException);
            }
            COSXMLCopyTask.this.updateState(TransferState.FAILED, cosXmlClientException, null, false);
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$b */
    /* loaded from: classes2.dex */
    public class C3385b implements CosXmlResultListener {
        public C3385b() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLCopyTask.this.copyObjectRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLCopyTask.this.copyObjectRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                BeaconService.getInstance().reportCopy(COSXMLCopyTask.this.region);
                COSXMLCopyTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$c */
    /* loaded from: classes2.dex */
    public class C3386c implements CosXmlResultListener {
        public C3386c() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLCopyTask.this.initMultipartUploadRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLCopyTask.this.initMultipartUploadRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.uploadId = ((InitMultipartUploadResult) cosXmlResult).initMultipartUpload.uploadId;
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12452b();
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$d */
    /* loaded from: classes2.dex */
    public class C3387d implements CosXmlResultListener {
        public C3387d() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLCopyTask.this.listPartsRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLCopyTask.this.listPartsRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.updateSlicePart((ListPartsResult) cosXmlResult);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12455a();
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$e */
    /* loaded from: classes2.dex */
    public class C3388e implements CosXmlResultListener {

        /* renamed from: a */
        public final /* synthetic */ UploadPartCopyRequest f10269a;

        /* renamed from: b */
        public final /* synthetic */ C3393j f10270b;

        public C3388e(UploadPartCopyRequest uploadPartCopyRequest, C3393j jVar) {
            this.f10269a = uploadPartCopyRequest;
            this.f10270b = jVar;
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == this.f10269a && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == this.f10269a && !COSXMLCopyTask.this.IS_EXIT.get()) {
                C3393j jVar = this.f10270b;
                jVar.f10279e = ((UploadPartCopyResult) cosXmlResult).copyObject.eTag;
                jVar.f10276b = true;
                synchronized (COSXMLCopyTask.this.SYNC_UPLOAD_PART) {
                    COSXMLCopyTask.this.UPLOAD_PART_COUNT.decrementAndGet();
                    if (COSXMLCopyTask.this.UPLOAD_PART_COUNT.get() == 0) {
                        COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12451c();
                    }
                }
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$f */
    /* loaded from: classes2.dex */
    public class C3389f implements CosXmlResultListener {
        public C3389f() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLCopyTask.this.completeMultiUploadRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLCopyTask.this.completeMultiUploadRequest && !COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                BeaconService.getInstance().reportCopy(COSXMLCopyTask.this.region);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12453a(cosXmlRequest, cosXmlResult);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$g */
    /* loaded from: classes2.dex */
    public class C3390g implements CosXmlResultListener {
        public C3390g(COSXMLCopyTask cOSXMLCopyTask) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$h */
    /* loaded from: classes2.dex */
    public class C3391h implements QCloudTaskStateListener {
        public C3391h() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i) {
            if (!COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$i */
    /* loaded from: classes2.dex */
    public class C3392i implements CosXmlResultListener {
        public C3392i() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (!COSXMLCopyTask.this.IS_EXIT.get()) {
                COSXMLCopyTask.this.IS_EXIT.set(true);
                COSXMLCopyTask.this.largeCopyStateListenerHandler.mo12454a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (!COSXMLCopyTask.this.IS_EXIT.get()) {
                List<String> list = cosXmlResult.headers.get("Content-Length");
                if (list != null && list.size() > 0) {
                    COSXMLCopyTask.this.fileLength = Long.parseLong(list.get(0));
                }
                long j = COSXMLCopyTask.this.fileLength;
                COSXMLCopyTask cOSXMLCopyTask = COSXMLCopyTask.this;
                if (j > cOSXMLCopyTask.multiCopySizeDivision) {
                    cOSXMLCopyTask.isLargeCopy = true;
                    if (COSXMLCopyTask.this.copyPartStructMap != null) {
                        COSXMLCopyTask.this.copyPartStructMap.clear();
                    } else {
                        COSXMLCopyTask.this.copyPartStructMap = new LinkedHashMap();
                    }
                    if (COSXMLCopyTask.this.uploadPartCopyRequestList != null) {
                        COSXMLCopyTask.this.uploadPartCopyRequestList.clear();
                    } else {
                        COSXMLCopyTask.this.uploadPartCopyRequestList = new ArrayList();
                    }
                    if (COSXMLCopyTask.this.UPLOAD_PART_COUNT != null) {
                        COSXMLCopyTask.this.UPLOAD_PART_COUNT.set(0);
                    } else {
                        COSXMLCopyTask.this.UPLOAD_PART_COUNT = new AtomicInteger(0);
                    }
                    COSXMLCopyTask cOSXMLCopyTask2 = COSXMLCopyTask.this;
                    cOSXMLCopyTask2.largeFileCopy(cOSXMLCopyTask2.cosXmlService);
                    return;
                }
                cOSXMLCopyTask.smallFileCopy();
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$j */
    /* loaded from: classes2.dex */
    public static class C3393j {

        /* renamed from: a */
        public int f10275a;

        /* renamed from: b */
        public boolean f10276b;

        /* renamed from: c */
        public long f10277c;

        /* renamed from: d */
        public long f10278d;

        /* renamed from: e */
        public String f10279e;

        public C3393j() {
        }

        public /* synthetic */ C3393j(C3384a aVar) {
            this();
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLCopyTask$k */
    /* loaded from: classes2.dex */
    public interface AbstractC3394k {
        /* renamed from: a */
        void mo12455a();

        /* renamed from: a */
        void mo12454a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException);

        /* renamed from: a */
        void mo12453a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult);

        /* renamed from: b */
        void mo12452b();

        /* renamed from: c */
        void mo12451c();
    }

    public COSXMLCopyTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, CopyObjectRequest.CopySourceStruct copySourceStruct) {
        this.isLargeCopy = false;
        this.IS_EXIT = new AtomicBoolean(false);
        this.SYNC_UPLOAD_PART = new Object();
        this.largeCopyStateListenerHandler = new C3384a();
        this.cosXmlService = cosXmlSimpleService;
        this.region = str;
        this.bucket = str2;
        this.cosPath = str3;
        this.copySourceStruct = copySourceStruct;
    }

    private void abortMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        String str = this.uploadId;
        if (str != null) {
            AbortMultiUploadRequest abortMultiUploadRequest = new AbortMultiUploadRequest(this.bucket, this.cosPath, str);
            COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
            if (onSignatureListener != null) {
                abortMultiUploadRequest.setSign(onSignatureListener.onGetSign(abortMultiUploadRequest));
            }
            getHttpMetrics(abortMultiUploadRequest, "AbortMultiUploadRequest");
            cosXmlSimpleService.abortMultiUploadAsync(abortMultiUploadRequest, new C3390g(this));
        }
    }

    private void cancelAllRequest(CosXmlSimpleService cosXmlSimpleService) {
        HeadObjectRequest headObjectRequest = this.headObjectRequest;
        if (headObjectRequest != null) {
            cosXmlSimpleService.cancel(headObjectRequest);
        }
        CopyObjectRequest copyObjectRequest = this.copyObjectRequest;
        if (copyObjectRequest != null) {
            cosXmlSimpleService.cancel(copyObjectRequest);
        }
        InitMultipartUploadRequest initMultipartUploadRequest = this.initMultipartUploadRequest;
        if (initMultipartUploadRequest != null) {
            cosXmlSimpleService.cancel(initMultipartUploadRequest);
        }
        ListPartsRequest listPartsRequest = this.listPartsRequest;
        if (listPartsRequest != null) {
            cosXmlSimpleService.cancel(listPartsRequest);
        }
        List<UploadPartCopyRequest> list = this.uploadPartCopyRequestList;
        if (list != null) {
            for (UploadPartCopyRequest uploadPartCopyRequest : list) {
                cosXmlSimpleService.cancel(uploadPartCopyRequest);
            }
        }
        CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
        if (completeMultiUploadRequest != null) {
            cosXmlSimpleService.cancel(completeMultiUploadRequest);
        }
    }

    private void clear() {
        List<UploadPartCopyRequest> list = this.uploadPartCopyRequestList;
        if (list != null) {
            list.clear();
        }
        Map<Integer, C3393j> map = this.copyPartStructMap;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.completeMultiUploadRequest = new CompleteMultiUploadRequest(this.bucket, this.cosPath, this.uploadId, null);
        for (Map.Entry<Integer, C3393j> entry : this.copyPartStructMap.entrySet()) {
            C3393j value = entry.getValue();
            this.completeMultiUploadRequest.setPartNumberAndETag(value.f10275a, value.f10279e);
        }
        this.completeMultiUploadRequest.setNeedMD5(this.isNeedMd5);
        this.completeMultiUploadRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
            completeMultiUploadRequest.setSign(onSignatureListener.onGetSign(completeMultiUploadRequest));
        }
        getHttpMetrics(this.completeMultiUploadRequest, "CompleteMultiUploadRequest");
        cosXmlSimpleService.completeMultiUploadAsync(this.completeMultiUploadRequest, new C3389f());
    }

    private synchronized void initCopyPart() {
        int i = (int) (this.fileLength / this.sliceSize);
        int i2 = 1;
        while (i2 < i) {
            C3393j jVar = new C3393j(null);
            jVar.f10276b = false;
            jVar.f10275a = i2;
            jVar.f10277c = (i2 - 1) * this.sliceSize;
            long j = i2;
            long j2 = this.sliceSize;
            Long.signum(j);
            jVar.f10278d = (j * j2) - 1;
            this.copyPartStructMap.put(Integer.valueOf(i2), jVar);
            i2++;
        }
        C3393j jVar2 = new C3393j(null);
        jVar2.f10276b = false;
        jVar2.f10275a = i2;
        jVar2.f10277c = (i2 - 1) * this.sliceSize;
        jVar2.f10278d = this.fileLength - 1;
        this.copyPartStructMap.put(Integer.valueOf(i2), jVar2);
        this.UPLOAD_PART_COUNT.set(i2);
    }

    private void initMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.initMultipartUploadRequest = new InitMultipartUploadRequest(this.bucket, this.cosPath);
        this.initMultipartUploadRequest.setRegion(this.region);
        this.initMultipartUploadRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            InitMultipartUploadRequest initMultipartUploadRequest = this.initMultipartUploadRequest;
            initMultipartUploadRequest.setSign(onSignatureListener.onGetSign(initMultipartUploadRequest));
        }
        getHttpMetrics(this.initMultipartUploadRequest, "InitMultipartUploadRequest");
        cosXmlSimpleService.initMultipartUploadAsync(this.initMultipartUploadRequest, new C3386c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void largeFileCopy(CosXmlSimpleService cosXmlSimpleService) {
        initCopyPart();
        if (this.uploadId == null) {
            initMultiUpload(cosXmlSimpleService);
        } else {
            listMultiUpload(cosXmlSimpleService);
        }
    }

    private void listMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.listPartsRequest = new ListPartsRequest(this.bucket, this.cosPath, this.uploadId);
        this.listPartsRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            ListPartsRequest listPartsRequest = this.listPartsRequest;
            listPartsRequest.setSign(onSignatureListener.onGetSign(listPartsRequest));
        }
        getHttpMetrics(this.listPartsRequest, "ListPartsRequest");
        cosXmlSimpleService.listPartsAsync(this.listPartsRequest, new C3387d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smallFileCopy() {
        this.copyObjectRequest = new CopyObjectRequest(this.bucket, this.cosPath, this.copySourceStruct);
        this.copyObjectRequest.setRegion(this.region);
        this.copyObjectRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            CopyObjectRequest copyObjectRequest = this.copyObjectRequest;
            copyObjectRequest.setSign(onSignatureListener.onGetSign(copyObjectRequest));
        }
        getHttpMetrics(this.copyObjectRequest, "CopyObjectRequest");
        this.cosXmlService.copyObjectAsync(this.copyObjectRequest, new C3385b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSlicePart(ListPartsResult listPartsResult) {
        ListParts listParts;
        List<ListParts.Part> list;
        if (!(listPartsResult == null || (listParts = listPartsResult.listParts) == null || (list = listParts.parts) == null)) {
            for (ListParts.Part part : list) {
                if (this.copyPartStructMap.containsKey(Integer.valueOf(part.partNumber))) {
                    C3393j jVar = this.copyPartStructMap.get(Integer.valueOf(part.partNumber));
                    jVar.f10276b = true;
                    jVar.f10279e = part.eTag;
                    this.UPLOAD_PART_COUNT.decrementAndGet();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadPartCopy(CosXmlSimpleService cosXmlSimpleService) {
        boolean z = true;
        for (Map.Entry<Integer, C3393j> entry : this.copyPartStructMap.entrySet()) {
            C3393j value = entry.getValue();
            if (!value.f10276b && !this.IS_EXIT.get()) {
                z = false;
                UploadPartCopyRequest uploadPartCopyRequest = new UploadPartCopyRequest(this.bucket, this.cosPath, value.f10275a, this.uploadId, this.copySourceStruct, value.f10277c, value.f10278d);
                uploadPartCopyRequest.setRegion(this.region);
                uploadPartCopyRequest.setRequestHeaders(this.headers);
                COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
                if (onSignatureListener != null) {
                    uploadPartCopyRequest.setSign(onSignatureListener.onGetSign(uploadPartCopyRequest));
                }
                getHttpMetrics(uploadPartCopyRequest, "UploadPartCopyRequest");
                this.uploadPartCopyRequestList.add(uploadPartCopyRequest);
                cosXmlSimpleService.copyObjectAsync(uploadPartCopyRequest, (CosXmlResultListener) new C3388e(uploadPartCopyRequest, value));
            }
        }
        if (z && !this.IS_EXIT.get()) {
            this.largeCopyStateListenerHandler.mo12451c();
        }
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlRequest buildCOSXMLTaskRequest() {
        return new COSXMLCopyTaskRequest(this.region, this.bucket, this.cosPath, this.copySourceStruct, this.headers, this.queries);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlResult buildCOSXMLTaskResult(CosXmlResult cosXmlResult) {
        COSXMLCopyTaskResult cOSXMLCopyTaskResult = new COSXMLCopyTaskResult();
        if (cosXmlResult != null && (cosXmlResult instanceof CopyObjectResult)) {
            CopyObjectResult copyObjectResult = (CopyObjectResult) cosXmlResult;
            cOSXMLCopyTaskResult.httpCode = copyObjectResult.httpCode;
            cOSXMLCopyTaskResult.httpMessage = copyObjectResult.httpMessage;
            cOSXMLCopyTaskResult.headers = copyObjectResult.headers;
            cOSXMLCopyTaskResult.eTag = copyObjectResult.copyObject.eTag;
            cOSXMLCopyTaskResult.accessUrl = copyObjectResult.accessUrl;
        } else if (cosXmlResult != null && (cosXmlResult instanceof CompleteMultiUploadResult)) {
            CompleteMultiUploadResult completeMultiUploadResult = (CompleteMultiUploadResult) cosXmlResult;
            cOSXMLCopyTaskResult.httpCode = completeMultiUploadResult.httpCode;
            cOSXMLCopyTaskResult.httpMessage = completeMultiUploadResult.httpMessage;
            cOSXMLCopyTaskResult.headers = completeMultiUploadResult.headers;
            cOSXMLCopyTaskResult.eTag = completeMultiUploadResult.completeMultipartUpload.eTag;
            cOSXMLCopyTaskResult.accessUrl = completeMultiUploadResult.accessUrl;
        }
        return cOSXMLCopyTaskResult;
    }

    public void copy() {
        run();
    }

    public String getUploadId() {
        return this.uploadId;
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalCancel() {
        cancelAllRequest(this.cosXmlService);
        if (this.isLargeCopy) {
            abortMultiUpload(this.cosXmlService);
        }
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalCompleted() {
        clear();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalFailed() {
        cancelAllRequest(this.cosXmlService);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalPause() {
        BeaconService.getInstance().reportCopy(this.region);
        cancelAllRequest(this.cosXmlService);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalResume() {
        this.taskState = TransferState.WAITING;
        this.IS_EXIT.set(false);
        copy();
    }

    public void run() {
        CopyObjectRequest.CopySourceStruct copySourceStruct = this.copySourceStruct;
        this.headObjectRequest = new HeadObjectRequest(copySourceStruct.bucket, copySourceStruct.cosPath);
        this.headObjectRequest.setRegion(this.copySourceStruct.region);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            HeadObjectRequest headObjectRequest = this.headObjectRequest;
            headObjectRequest.setSign(onSignatureListener.onGetSign(headObjectRequest));
        }
        getHttpMetrics(this.headObjectRequest, BeaconService.EVENT_PARAMS_NODE_HEAD);
        this.headObjectRequest.setTaskStateListener(new C3391h());
        this.cosXmlService.headObjectAsync(this.headObjectRequest, new C3392i());
    }

    public COSXMLCopyTask(CosXmlSimpleService cosXmlSimpleService, CopyObjectRequest copyObjectRequest) {
        this(cosXmlSimpleService, copyObjectRequest.getRegion(), copyObjectRequest.getBucket(), copyObjectRequest.getPath(cosXmlSimpleService.getConfig()), copyObjectRequest.getCopySource());
        this.queries = copyObjectRequest.getQueryString();
        this.headers = copyObjectRequest.getRequestHeaders();
        this.isNeedMd5 = copyObjectRequest.isNeedMD5();
    }
}
