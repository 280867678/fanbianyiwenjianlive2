package com.tencent.cos.xml.transfer;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.cos.xml.BeaconService;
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
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.cos.xml.model.object.PutObjectResult;
import com.tencent.cos.xml.model.object.UploadPartRequest;
import com.tencent.cos.xml.model.object.UploadPartResult;
import com.tencent.cos.xml.model.tag.ListParts;
import com.tencent.cos.xml.model.tag.pic.PicUploadResult;
import com.tencent.cos.xml.transfer.COSXMLTask;
import com.tencent.cos.xml.utils.TimeUtils;
import com.tencent.qcloud.core.common.QCloudTaskStateListener;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.util.ContextHolder;
import com.tencent.qcloud.core.util.QCloudUtils;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p067e.p452u.p455b.p456a.p461b.TaskStateMonitor;

/* loaded from: classes2.dex */
public final class COSXMLUploadTask extends COSXMLTask {
    public AtomicLong ALREADY_SEND_DATA_LEN;
    public Object SYNC_UPLOAD_PART;
    public AtomicInteger UPLOAD_PART_COUNT;
    public byte[] bytes;
    public CompleteMultiUploadRequest completeMultiUploadRequest;
    public long fileLength;
    public boolean forceSimpleUpload;
    public InitMultipartUploadRequest initMultipartUploadRequest;
    public InputStream inputStream;
    public boolean isSliceUpload;
    public ListPartsRequest listPartsRequest;
    public long multiUploadSizeDivision;
    public AbstractC3415o multiUploadsStateListenerHandler;
    public Map<Integer, C3416p> partStructMap;
    public PutObjectRequest putObjectRequest;
    public AtomicBoolean sendingCompleteRequest;
    public long simpleAlreadySendDataLen;
    public long sliceSize;
    public String srcPath;
    public long startTime;
    public String uploadId;
    public Map<UploadPartRequest, Long> uploadPartRequestLongMap;
    public Uri uri;
    public C3417q weightStrategy;

    /* loaded from: classes2.dex */
    public static class COSXMLUploadTaskRequest extends PutObjectRequest {
        public COSXMLUploadTaskRequest(String str, String str2, String str3, String str4, Map<String, List<String>> map, Map<String, String> map2) {
            super(str2, str3, str4);
            setRegion(str);
            setRequestHeaders(map);
            setQueryParameters(map2);
        }
    }

    /* loaded from: classes2.dex */
    public static class COSXMLUploadTaskResult extends CosXmlResult {
        public String eTag;
        public PicUploadResult picUploadResult;
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$a */
    /* loaded from: classes2.dex */
    public class C3401a implements CosXmlProgressListener {

        /* renamed from: a */
        public final /* synthetic */ UploadPartRequest f10288a;

        public C3401a(UploadPartRequest uploadPartRequest) {
            this.f10288a = uploadPartRequest;
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                try {
                    long addAndGet = COSXMLUploadTask.this.ALREADY_SEND_DATA_LEN.addAndGet(j - ((Long) COSXMLUploadTask.this.uploadPartRequestLongMap.get(this.f10288a)).longValue());
                    COSXMLUploadTask.this.uploadPartRequestLongMap.put(this.f10288a, Long.valueOf(j));
                    COSXMLUploadTask.this.dispatchProgressChange(addAndGet, COSXMLUploadTask.this.fileLength);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$b */
    /* loaded from: classes2.dex */
    public class C3402b implements CosXmlResultListener {

        /* renamed from: a */
        public final /* synthetic */ UploadPartRequest f10290a;

        /* renamed from: b */
        public final /* synthetic */ C3416p f10291b;

        public C3402b(UploadPartRequest uploadPartRequest, C3416p pVar) {
            this.f10290a = uploadPartRequest;
            this.f10291b = pVar;
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == this.f10290a && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12448a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == this.f10290a && !COSXMLUploadTask.this.IS_EXIT.get()) {
                C3416p pVar = this.f10291b;
                pVar.f10307e = ((UploadPartResult) cosXmlResult).eTag;
                pVar.f10304b = true;
                synchronized (COSXMLUploadTask.this.SYNC_UPLOAD_PART) {
                    COSXMLUploadTask.this.UPLOAD_PART_COUNT.decrementAndGet();
                    if (COSXMLUploadTask.this.UPLOAD_PART_COUNT.get() == 0) {
                        COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12445c();
                    }
                }
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$c */
    /* loaded from: classes2.dex */
    public class C3403c implements CosXmlResultListener {
        public C3403c() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.completeMultiUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12448a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
                COSXMLUploadTask.this.sendingCompleteRequest.set(false);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.completeMultiUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                BeaconService instance = BeaconService.getInstance();
                COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
                instance.reportUpload(cOSXMLUploadTask.region, cOSXMLUploadTask.ALREADY_SEND_DATA_LEN.get(), TimeUtils.getTookTime(COSXMLUploadTask.this.startTime));
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12447a(cosXmlRequest, cosXmlResult);
                COSXMLUploadTask.this.sendingCompleteRequest.set(false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$d */
    /* loaded from: classes2.dex */
    public class C3404d implements CosXmlResultListener {
        public C3404d(COSXMLUploadTask cOSXMLUploadTask) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$e */
    /* loaded from: classes2.dex */
    public class C3405e implements Comparator<ListParts.Part> {
        public C3405e(COSXMLUploadTask cOSXMLUploadTask) {
        }

        /* renamed from: a */
        public int compare(ListParts.Part part, ListParts.Part part2) {
            int intValue = Integer.valueOf(part.partNumber).intValue();
            int intValue2 = Integer.valueOf(part2.partNumber).intValue();
            if (intValue > intValue2) {
                return 1;
            }
            return intValue < intValue2 ? -1 : 0;
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$f */
    /* loaded from: classes2.dex */
    public class C3406f implements AbstractC3415o {
        public C3406f() {
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.AbstractC3415o
        /* renamed from: a */
        public void mo12449a() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.multiUploadPart(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.AbstractC3415o
        /* renamed from: b */
        public void mo12446b() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.multiUploadPart(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.AbstractC3415o
        /* renamed from: c */
        public void mo12445c() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.completeMultiUpload(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.AbstractC3415o
        /* renamed from: a */
        public void mo12447a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            COSXMLUploadTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.AbstractC3415o
        /* renamed from: a */
        public void mo12448a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlClientException != null) {
                BeaconService.getInstance().reportUpload(COSXMLUploadTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlClientException);
            } else if (cosXmlServiceException != 0) {
                BeaconService.getInstance().reportUpload(COSXMLUploadTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlServiceException);
                cosXmlClientException = cosXmlServiceException;
            } else {
                cosXmlClientException = new CosXmlClientException(ClientErrorCode.UNKNOWN.getCode(), "Unknown Error");
                BeaconService.getInstance().reportUpload(COSXMLUploadTask.this.region, cosXmlRequest.getClass().getSimpleName(), cosXmlClientException);
            }
            COSXMLUploadTask.this.updateState(TransferState.FAILED, cosXmlClientException, null, false);
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$g */
    /* loaded from: classes2.dex */
    public class C3407g implements QCloudTaskStateListener {
        public C3407g() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$h */
    /* loaded from: classes2.dex */
    public class C3408h implements CosXmlProgressListener {
        public C3408h() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            COSXMLUploadTask.this.simpleAlreadySendDataLen = j;
            COSXMLUploadTask.this.dispatchProgressChange(j, j2);
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$i */
    /* loaded from: classes2.dex */
    public class C3409i implements CosXmlResultListener {
        public C3409i() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.putObjectRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12448a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.putObjectRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                BeaconService instance = BeaconService.getInstance();
                COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
                instance.reportUpload(cOSXMLUploadTask.region, cOSXMLUploadTask.simpleAlreadySendDataLen, TimeUtils.getTookTime(COSXMLUploadTask.this.startTime));
                COSXMLUploadTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$j */
    /* loaded from: classes2.dex */
    public class C3410j implements QCloudTaskStateListener {
        public C3410j() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$k */
    /* loaded from: classes2.dex */
    public class C3411k implements CosXmlResultListener {
        public C3411k() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.initMultipartUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12448a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.initMultipartUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.uploadId = ((InitMultipartUploadResult) cosXmlResult).initMultipartUpload.uploadId;
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12446b();
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$l */
    /* loaded from: classes2.dex */
    public class C3412l implements QCloudTaskStateListener {
        public C3412l() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$m */
    /* loaded from: classes2.dex */
    public class C3413m implements CosXmlResultListener {
        public C3413m() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.listPartsRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12448a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.listPartsRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateSlicePart((ListPartsResult) cosXmlResult);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.mo12449a();
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$n */
    /* loaded from: classes2.dex */
    public class C3414n implements CosXmlRequest.OnRequestWeightListener {
        public C3414n() {
        }

        @Override // com.tencent.cos.xml.model.CosXmlRequest.OnRequestWeightListener
        public int onWeight() {
            return COSXMLUploadTask.this.weightStrategy.m12444a(COSXMLUploadTask.this.ALREADY_SEND_DATA_LEN.get());
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$o */
    /* loaded from: classes2.dex */
    public interface AbstractC3415o {
        /* renamed from: a */
        void mo12449a();

        /* renamed from: a */
        void mo12448a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException);

        /* renamed from: a */
        void mo12447a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult);

        /* renamed from: b */
        void mo12446b();

        /* renamed from: c */
        void mo12445c();
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$p */
    /* loaded from: classes2.dex */
    public static class C3416p {

        /* renamed from: a */
        public int f10303a;

        /* renamed from: b */
        public boolean f10304b;

        /* renamed from: c */
        public long f10305c;

        /* renamed from: d */
        public long f10306d;

        /* renamed from: e */
        public String f10307e;

        public C3416p() {
        }

        public /* synthetic */ C3416p(C3406f fVar) {
            this();
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLUploadTask$q */
    /* loaded from: classes2.dex */
    public static class C3417q {

        /* renamed from: a */
        public long f10308a;

        /* renamed from: b */
        public long f10309b;

        public /* synthetic */ C3417q(C3406f fVar) {
            this();
        }

        public C3417q() {
            this.f10308a = 83886080L;
            this.f10309b = 157286400L;
        }

        /* renamed from: a */
        public final int m12444a(long j) {
            if (j > this.f10309b) {
                return 2;
            }
            return j > this.f10308a ? 1 : 0;
        }
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3) {
        this.isSliceUpload = false;
        this.SYNC_UPLOAD_PART = new Object();
        this.startTime = 0L;
        this.simpleAlreadySendDataLen = 0L;
        this.sendingCompleteRequest = new AtomicBoolean(false);
        this.weightStrategy = new C3417q(null);
        this.multiUploadsStateListenerHandler = new C3406f();
        this.cosXmlService = cosXmlSimpleService;
        this.region = str;
        this.bucket = str2;
        this.cosPath = str3;
    }

    private void abortMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        String str = this.uploadId;
        if (str != null) {
            AbortMultiUploadRequest abortMultiUploadRequest = new AbortMultiUploadRequest(this.bucket, this.cosPath, str);
            abortMultiUploadRequest.setRegion(this.region);
            COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
            if (onSignatureListener != null) {
                abortMultiUploadRequest.setSign(onSignatureListener.onGetSign(abortMultiUploadRequest));
            }
            getHttpMetrics(abortMultiUploadRequest, "AbortMultiUploadRequest");
            cosXmlSimpleService.abortMultiUploadAsync(abortMultiUploadRequest, new C3404d(this));
        }
    }

    private void clear() {
        Map<UploadPartRequest, Long> map = this.uploadPartRequestLongMap;
        if (map != null) {
            map.clear();
        }
        Map<Integer, C3416p> map2 = this.partStructMap;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.sendingCompleteRequest.set(true);
        this.completeMultiUploadRequest = new CompleteMultiUploadRequest(this.bucket, this.cosPath, this.uploadId, null);
        this.completeMultiUploadRequest.setRegion(this.region);
        for (Map.Entry<Integer, C3416p> entry : this.partStructMap.entrySet()) {
            C3416p value = entry.getValue();
            this.completeMultiUploadRequest.setPartNumberAndETag(value.f10303a, value.f10307e);
        }
        this.completeMultiUploadRequest.setNeedMD5(this.isNeedMd5);
        this.completeMultiUploadRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
            completeMultiUploadRequest.setSign(onSignatureListener.onGetSign(completeMultiUploadRequest));
        }
        getHttpMetrics(this.completeMultiUploadRequest, "CompleteMultiUploadRequest");
        cosXmlSimpleService.completeMultiUploadAsync(this.completeMultiUploadRequest, new C3403c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchProgressChange(long j, long j2) {
        CosXmlProgressListener cosXmlProgressListener = this.cosXmlProgressListener;
        if (cosXmlProgressListener != null) {
            cosXmlProgressListener.onProgress(j, j2);
        }
        CosXmlProgressListener cosXmlProgressListener2 = this.internalProgressListener;
        if (cosXmlProgressListener2 != null) {
            cosXmlProgressListener2.onProgress(j, j2);
        }
    }

    private int getIndexOfParts(List<ListParts.Part> list) {
        if (Integer.valueOf(list.get(0).partNumber).intValue() != 1) {
            return -1;
        }
        int size = list.size();
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (i < size) {
            ListParts.Part part = list.get(i);
            if (Integer.valueOf(part.partNumber).intValue() != i2 + 1) {
                break;
            }
            i2 = Integer.valueOf(part.partNumber).intValue();
            i++;
            i3 = i;
        }
        return i3;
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
        this.initMultipartUploadRequest.setTaskStateListener(new C3410j());
        cosXmlSimpleService.initMultipartUploadAsync(this.initMultipartUploadRequest, new C3411k());
    }

    private void initSlicePart(long j, long j2, int i) {
        int i2 = (int) (j2 / this.sliceSize);
        for (int i3 = 0; i3 < i2; i3++) {
            C3416p pVar = new C3416p(null);
            pVar.f10304b = false;
            pVar.f10303a = i + i3;
            long j3 = this.sliceSize;
            pVar.f10305c = (i3 * j3) + j;
            pVar.f10306d = j3;
            this.partStructMap.put(Integer.valueOf(pVar.f10303a), pVar);
        }
        if (j2 % this.sliceSize != 0) {
            C3416p pVar2 = new C3416p(null);
            pVar2.f10304b = false;
            pVar2.f10303a = i + i2;
            pVar2.f10305c = (i2 * this.sliceSize) + j;
            pVar2.f10306d = (j + j2) - pVar2.f10305c;
            this.partStructMap.put(Integer.valueOf(pVar2.f10303a), pVar2);
            i2++;
        }
        this.UPLOAD_PART_COUNT.set((i + i2) - 1);
        if (this.IS_EXIT.get()) {
        }
    }

    private boolean isFixSliceSize(List<ListParts.Part> list) {
        for (ListParts.Part part : list) {
            if (this.partStructMap.containsKey(Integer.valueOf(part.partNumber)) && this.partStructMap.get(Integer.valueOf(part.partNumber)).f10306d != Long.valueOf(part.size).longValue()) {
                return false;
            }
        }
        return true;
    }

    private void listMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.listPartsRequest = new ListPartsRequest(this.bucket, this.cosPath, this.uploadId);
        this.listPartsRequest.setRegion(this.region);
        this.listPartsRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            ListPartsRequest listPartsRequest = this.listPartsRequest;
            listPartsRequest.setSign(onSignatureListener.onGetSign(listPartsRequest));
        }
        getHttpMetrics(this.listPartsRequest, "ListPartsRequest");
        this.listPartsRequest.setTaskStateListener(new C3412l());
        cosXmlSimpleService.listPartsAsync(this.listPartsRequest, new C3413m());
    }

    private void multiUpload(CosXmlSimpleService cosXmlSimpleService) {
        initSlicePart(0L, this.fileLength, 1);
        if (!TextUtils.isEmpty(this.uploadId)) {
            listMultiUpload(cosXmlSimpleService);
        } else {
            initMultiUpload(cosXmlSimpleService);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void multiUploadPart(CosXmlSimpleService cosXmlSimpleService) {
        boolean z = true;
        for (Map.Entry<Integer, C3416p> entry : this.partStructMap.entrySet()) {
            C3416p value = entry.getValue();
            if (!value.f10304b && !this.IS_EXIT.get()) {
                z = false;
                String str = this.srcPath;
                UploadPartRequest uploadPartRequest = str != null ? new UploadPartRequest(this.bucket, this.cosPath, value.f10303a, str, value.f10305c, value.f10306d, this.uploadId) : new UploadPartRequest(this.bucket, this.cosPath, value.f10303a, this.uri, value.f10305c, value.f10306d, this.uploadId);
                uploadPartRequest.setRegion(this.region);
                uploadPartRequest.setNeedMD5(this.isNeedMd5);
                uploadPartRequest.setRequestHeaders(this.headers);
                uploadPartRequest.setOnRequestWeightListener(new C3414n());
                COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
                if (onSignatureListener != null) {
                    uploadPartRequest.setSign(onSignatureListener.onGetSign(uploadPartRequest));
                }
                getHttpMetrics(uploadPartRequest, "UploadPartRequest");
                this.uploadPartRequestLongMap.put(uploadPartRequest, 0L);
                uploadPartRequest.setProgressListener(new C3401a(uploadPartRequest));
                cosXmlSimpleService.uploadPartAsync(uploadPartRequest, new C3402b(uploadPartRequest, value));
            }
        }
        if (z && !this.IS_EXIT.get()) {
            long j = this.fileLength;
            dispatchProgressChange(j, j);
            this.multiUploadsStateListenerHandler.mo12445c();
        }
    }

    private void simpleUpload(CosXmlSimpleService cosXmlSimpleService) {
        byte[] bArr = this.bytes;
        if (bArr != null) {
            this.putObjectRequest = new PutObjectRequest(this.bucket, this.cosPath, bArr);
        } else {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                this.putObjectRequest = new PutObjectRequest(this.bucket, this.cosPath, inputStream);
            } else {
                Uri uri = this.uri;
                if (uri != null) {
                    this.putObjectRequest = new PutObjectRequest(this.bucket, this.cosPath, uri);
                } else {
                    this.putObjectRequest = new PutObjectRequest(this.bucket, this.cosPath, this.srcPath);
                }
            }
        }
        this.putObjectRequest.setRegion(this.region);
        this.putObjectRequest.setNeedMD5(this.isNeedMd5);
        this.putObjectRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            PutObjectRequest putObjectRequest = this.putObjectRequest;
            putObjectRequest.setSign(onSignatureListener.onGetSign(putObjectRequest));
        }
        getHttpMetrics(this.putObjectRequest, "PutObjectRequest");
        QCloudLogger.m12408i("UT", "simpleUpload", new Object[0]);
        this.putObjectRequest.setTaskStateListener(new C3407g());
        this.putObjectRequest.setProgressListener(new C3408h());
        cosXmlSimpleService.putObjectAsync(this.putObjectRequest, new C3409i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSlicePart(ListPartsResult listPartsResult) {
        ListParts listParts;
        List<ListParts.Part> list;
        if (!(listPartsResult == null || (listParts = listPartsResult.listParts) == null || (list = listParts.parts) == null || list.size() <= 0)) {
            if (isFixSliceSize(list)) {
                for (ListParts.Part part : list) {
                    if (this.partStructMap.containsKey(Integer.valueOf(part.partNumber))) {
                        C3416p pVar = this.partStructMap.get(Integer.valueOf(part.partNumber));
                        pVar.f10304b = true;
                        pVar.f10307e = part.eTag;
                        this.UPLOAD_PART_COUNT.decrementAndGet();
                        this.ALREADY_SEND_DATA_LEN.addAndGet(Long.parseLong(part.size));
                    }
                }
                return;
            }
            Collections.sort(list, new C3405e(this));
            int indexOfParts = getIndexOfParts(list);
            if (indexOfParts >= 0) {
                this.partStructMap.clear();
                long j = 0;
                int i = 0;
                while (i <= indexOfParts) {
                    ListParts.Part part2 = list.get(i);
                    C3416p pVar2 = new C3416p(null);
                    i++;
                    pVar2.f10303a = i;
                    pVar2.f10305c = j;
                    pVar2.f10306d = Long.parseLong(part2.size);
                    pVar2.f10307e = part2.eTag;
                    pVar2.f10304b = true;
                    j += pVar2.f10306d;
                    this.partStructMap.put(Integer.valueOf(i), pVar2);
                }
                this.ALREADY_SEND_DATA_LEN.addAndGet(j);
                initSlicePart(j, this.fileLength - j, indexOfParts + 2);
                for (int i2 = 0; i2 <= indexOfParts; i2++) {
                    this.UPLOAD_PART_COUNT.decrementAndGet();
                }
            }
        }
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlRequest buildCOSXMLTaskRequest() {
        return new COSXMLUploadTaskRequest(this.region, this.bucket, this.cosPath, this.srcPath, this.headers, this.queries);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlResult buildCOSXMLTaskResult(CosXmlResult cosXmlResult) {
        COSXMLUploadTaskResult cOSXMLUploadTaskResult = new COSXMLUploadTaskResult();
        if (cosXmlResult != null && (cosXmlResult instanceof PutObjectResult)) {
            PutObjectResult putObjectResult = (PutObjectResult) cosXmlResult;
            cOSXMLUploadTaskResult.httpCode = putObjectResult.httpCode;
            cOSXMLUploadTaskResult.httpMessage = putObjectResult.httpMessage;
            cOSXMLUploadTaskResult.headers = putObjectResult.headers;
            cOSXMLUploadTaskResult.eTag = putObjectResult.eTag;
            cOSXMLUploadTaskResult.accessUrl = putObjectResult.accessUrl;
            cOSXMLUploadTaskResult.picUploadResult = putObjectResult.picUploadResult();
        } else if (cosXmlResult != null && (cosXmlResult instanceof CompleteMultiUploadResult)) {
            CompleteMultiUploadResult completeMultiUploadResult = (CompleteMultiUploadResult) cosXmlResult;
            cOSXMLUploadTaskResult.httpCode = completeMultiUploadResult.httpCode;
            cOSXMLUploadTaskResult.httpMessage = completeMultiUploadResult.httpMessage;
            cOSXMLUploadTaskResult.headers = completeMultiUploadResult.headers;
            cOSXMLUploadTaskResult.eTag = completeMultiUploadResult.completeMultipartUpload.eTag;
            cOSXMLUploadTaskResult.accessUrl = completeMultiUploadResult.accessUrl;
        }
        return cOSXMLUploadTaskResult;
    }

    public void cancelAllRequest(CosXmlSimpleService cosXmlSimpleService) {
        PutObjectRequest putObjectRequest = this.putObjectRequest;
        if (putObjectRequest != null) {
            cosXmlSimpleService.cancel(putObjectRequest);
        }
        InitMultipartUploadRequest initMultipartUploadRequest = this.initMultipartUploadRequest;
        if (initMultipartUploadRequest != null) {
            cosXmlSimpleService.cancel(initMultipartUploadRequest);
        }
        ListPartsRequest listPartsRequest = this.listPartsRequest;
        if (listPartsRequest != null) {
            cosXmlSimpleService.cancel(listPartsRequest);
        }
        Map<UploadPartRequest, Long> map = this.uploadPartRequestLongMap;
        if (map != null) {
            for (UploadPartRequest uploadPartRequest : map.keySet()) {
                cosXmlSimpleService.cancel(uploadPartRequest);
            }
        }
        CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
        if (completeMultiUploadRequest != null) {
            cosXmlSimpleService.cancel(completeMultiUploadRequest);
        }
    }

    public boolean checkParameter() {
        Context appContext;
        if (this.bytes != null || this.inputStream != null || this.srcPath != null || this.uri != null) {
            String str = this.srcPath;
            if (str != null) {
                File file = new File(str);
                if (file.exists() && !file.isDirectory() && file.canRead()) {
                    this.fileLength = file.length();
                } else if (this.IS_EXIT.get()) {
                    return false;
                } else {
                    TaskStateMonitor aVar = COSXMLTask.monitor;
                    TransferState transferState = TransferState.FAILED;
                    int code = ClientErrorCode.INVALID_ARGUMENT.getCode();
                    aVar.m954a(this, transferState, new CosXmlClientException(code, "srcPath is is invalid: " + this.srcPath), (CosXmlResult) null, 1);
                    this.IS_EXIT.set(true);
                    return false;
                }
            }
            if (!(this.uri == null || (appContext = ContextHolder.getAppContext()) == null)) {
                this.fileLength = QCloudUtils.getUriContentLength(this.uri, appContext.getContentResolver());
            }
            return true;
        } else if (this.IS_EXIT.get()) {
            return false;
        } else {
            COSXMLTask.monitor.m954a(this, TransferState.FAILED, new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "source is is invalid: nulll"), (CosXmlResult) null, 1);
            this.IS_EXIT.set(true);
            return false;
        }
    }

    public boolean getSendingCompleteRequest() {
        return this.sendingCompleteRequest.get();
    }

    public String getUploadId() {
        return this.uploadId;
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalCancel() {
        cancelAllRequest(this.cosXmlService);
        if (this.isSliceUpload) {
            abortMultiUpload(this.cosXmlService);
        }
        clear();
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
        BeaconService.getInstance().reportUpload(this.region, this.ALREADY_SEND_DATA_LEN.get(), TimeUtils.getTookTime(this.startTime));
        cancelAllRequest(this.cosXmlService);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalResume() {
        this.taskState = TransferState.WAITING;
        this.IS_EXIT.set(false);
        upload();
    }

    public boolean pauseSafely() {
        if (this.sendingCompleteRequest.get()) {
            return false;
        }
        pause();
        return true;
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void resume() {
        if (this.inputStream == null) {
            super.resume();
        } else if (!this.IS_EXIT.get()) {
            this.IS_EXIT.set(true);
            this.multiUploadsStateListenerHandler.mo12448a(buildCOSXMLTaskRequest(), new CosXmlClientException(ClientErrorCode.SINK_SOURCE_NOT_FOUND.getCode(), "inputStream closed"), null);
        }
    }

    public void run() {
        if (this.bytes != null || this.inputStream != null) {
            simpleUpload(this.cosXmlService);
        } else if (this.fileLength < this.multiUploadSizeDivision || this.forceSimpleUpload) {
            simpleUpload(this.cosXmlService);
        } else {
            this.isSliceUpload = true;
            this.UPLOAD_PART_COUNT = new AtomicInteger(0);
            this.ALREADY_SEND_DATA_LEN = new AtomicLong(0L);
            this.partStructMap = new LinkedHashMap();
            this.uploadPartRequestLongMap = new LinkedHashMap();
            multiUpload(this.cosXmlService);
        }
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public void upload() {
        if (checkParameter()) {
            this.startTime = System.nanoTime();
            run();
        }
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, String str4, String str5) {
        this(cosXmlSimpleService, str, str2, str3);
        this.srcPath = str4;
        this.uploadId = str5;
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, Uri uri, String str4) {
        this(cosXmlSimpleService, str, str2, str3);
        this.uri = uri;
        this.uploadId = str4;
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, byte[] bArr) {
        this(cosXmlSimpleService, str, str2, str3);
        this.bytes = bArr;
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, InputStream inputStream) {
        this(cosXmlSimpleService, str, str2, str3);
        this.inputStream = inputStream;
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, PutObjectRequest putObjectRequest, String str) {
        this(cosXmlSimpleService, putObjectRequest.getRegion(), putObjectRequest.getBucket(), putObjectRequest.getPath(cosXmlSimpleService.getConfig()));
        this.uri = putObjectRequest.getUri();
        this.srcPath = putObjectRequest.getSrcPath();
        this.bytes = putObjectRequest.getData();
        this.inputStream = putObjectRequest.getInputStream();
        this.queries = putObjectRequest.getQueryString();
        this.headers = putObjectRequest.getRequestHeaders();
        this.isNeedMd5 = putObjectRequest.isNeedMD5();
        this.uploadId = str;
    }
}
