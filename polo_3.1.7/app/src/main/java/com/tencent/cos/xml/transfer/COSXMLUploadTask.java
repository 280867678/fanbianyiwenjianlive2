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
    public o multiUploadsStateListenerHandler;
    public Map<Integer, p> partStructMap;
    public PutObjectRequest putObjectRequest;
    public AtomicBoolean sendingCompleteRequest;
    public long simpleAlreadySendDataLen;
    public long sliceSize;
    public String srcPath;
    public long startTime;
    public String uploadId;
    public Map<UploadPartRequest, Long> uploadPartRequestLongMap;
    public Uri uri;
    public q weightStrategy;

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

    /* loaded from: classes2.dex */
    public class a implements CosXmlProgressListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ UploadPartRequest f6313a;

        public a(UploadPartRequest uploadPartRequest) {
            this.f6313a = uploadPartRequest;
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                try {
                    long addAndGet = COSXMLUploadTask.this.ALREADY_SEND_DATA_LEN.addAndGet(j - ((Long) COSXMLUploadTask.this.uploadPartRequestLongMap.get(this.f6313a)).longValue());
                    COSXMLUploadTask.this.uploadPartRequestLongMap.put(this.f6313a, Long.valueOf(j));
                    COSXMLUploadTask.this.dispatchProgressChange(addAndGet, COSXMLUploadTask.this.fileLength);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements CosXmlResultListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ UploadPartRequest f6315a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ p f6316b;

        public b(UploadPartRequest uploadPartRequest, p pVar) {
            this.f6315a = uploadPartRequest;
            this.f6316b = pVar;
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == this.f6315a && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == this.f6315a && !COSXMLUploadTask.this.IS_EXIT.get()) {
                p pVar = this.f6316b;
                pVar.f6332e = ((UploadPartResult) cosXmlResult).eTag;
                pVar.f6329b = true;
                synchronized (COSXMLUploadTask.this.SYNC_UPLOAD_PART) {
                    COSXMLUploadTask.this.UPLOAD_PART_COUNT.decrementAndGet();
                    if (COSXMLUploadTask.this.UPLOAD_PART_COUNT.get() == 0) {
                        COSXMLUploadTask.this.multiUploadsStateListenerHandler.c();
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements CosXmlResultListener {
        public c() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.completeMultiUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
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
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlResult);
                COSXMLUploadTask.this.sendingCompleteRequest.set(false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements CosXmlResultListener {
        public d(COSXMLUploadTask cOSXMLUploadTask) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Comparator<ListParts.Part> {
        public e(COSXMLUploadTask cOSXMLUploadTask) {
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

    /* loaded from: classes2.dex */
    public class f implements o {
        public f() {
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.o
        public void a() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.multiUploadPart(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.o
        public void b() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.multiUploadPart(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.o
        public void c() {
            COSXMLUploadTask cOSXMLUploadTask = COSXMLUploadTask.this;
            cOSXMLUploadTask.completeMultiUpload(cOSXMLUploadTask.cosXmlService);
        }

        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.o
        public void a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            COSXMLUploadTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.cos.xml.transfer.COSXMLUploadTask.o
        public void a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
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

    /* loaded from: classes2.dex */
    public class g implements QCloudTaskStateListener {
        public g() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i2) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements CosXmlProgressListener {
        public h() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            COSXMLUploadTask.this.simpleAlreadySendDataLen = j;
            COSXMLUploadTask.this.dispatchProgressChange(j, j2);
        }
    }

    /* loaded from: classes2.dex */
    public class i implements CosXmlResultListener {
        public i() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.putObjectRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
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

    /* loaded from: classes2.dex */
    public class j implements QCloudTaskStateListener {
        public j() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i2) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements CosXmlResultListener {
        public k() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.initMultipartUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.initMultipartUploadRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.uploadId = ((InitMultipartUploadResult) cosXmlResult).initMultipartUpload.uploadId;
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class l implements QCloudTaskStateListener {
        public l() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i2) {
            if (!COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m implements CosXmlResultListener {
        public m() {
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLUploadTask.this.listPartsRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.IS_EXIT.set(true);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a(cosXmlRequest, cosXmlClientException, cosXmlServiceException);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLUploadTask.this.listPartsRequest && !COSXMLUploadTask.this.IS_EXIT.get()) {
                COSXMLUploadTask.this.updateSlicePart((ListPartsResult) cosXmlResult);
                COSXMLUploadTask.this.multiUploadsStateListenerHandler.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class n implements CosXmlRequest.OnRequestWeightListener {
        public n() {
        }

        @Override // com.tencent.cos.xml.model.CosXmlRequest.OnRequestWeightListener
        public int onWeight() {
            return COSXMLUploadTask.this.weightStrategy.a(COSXMLUploadTask.this.ALREADY_SEND_DATA_LEN.get());
        }
    }

    /* loaded from: classes2.dex */
    public interface o {
        void a();

        void a(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException);

        void a(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult);

        void b();

        void c();
    }

    /* loaded from: classes2.dex */
    public static class p {

        /* renamed from: a  reason: collision with root package name */
        public int f6328a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f6329b;

        /* renamed from: c  reason: collision with root package name */
        public long f6330c;

        /* renamed from: d  reason: collision with root package name */
        public long f6331d;

        /* renamed from: e  reason: collision with root package name */
        public String f6332e;

        public p() {
        }

        public /* synthetic */ p(f fVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static class q {

        /* renamed from: a  reason: collision with root package name */
        public long f6333a;

        /* renamed from: b  reason: collision with root package name */
        public long f6334b;

        public /* synthetic */ q(f fVar) {
            this();
        }

        public q() {
            this.f6333a = 83886080L;
            this.f6334b = 157286400L;
        }

        public final int a(long j) {
            if (j > this.f6334b) {
                return 2;
            }
            return j > this.f6333a ? 1 : 0;
        }
    }

    public COSXMLUploadTask(CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3) {
        this.isSliceUpload = false;
        this.SYNC_UPLOAD_PART = new Object();
        this.startTime = 0L;
        this.simpleAlreadySendDataLen = 0L;
        this.sendingCompleteRequest = new AtomicBoolean(false);
        this.weightStrategy = new q(null);
        this.multiUploadsStateListenerHandler = new f();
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
            cosXmlSimpleService.abortMultiUploadAsync(abortMultiUploadRequest, new d(this));
        }
    }

    private void clear() {
        Map<UploadPartRequest, Long> map = this.uploadPartRequestLongMap;
        if (map != null) {
            map.clear();
        }
        Map<Integer, p> map2 = this.partStructMap;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeMultiUpload(CosXmlSimpleService cosXmlSimpleService) {
        this.sendingCompleteRequest.set(true);
        this.completeMultiUploadRequest = new CompleteMultiUploadRequest(this.bucket, this.cosPath, this.uploadId, null);
        this.completeMultiUploadRequest.setRegion(this.region);
        for (Map.Entry<Integer, p> entry : this.partStructMap.entrySet()) {
            p value = entry.getValue();
            this.completeMultiUploadRequest.setPartNumberAndETag(value.f6328a, value.f6332e);
        }
        this.completeMultiUploadRequest.setNeedMD5(this.isNeedMd5);
        this.completeMultiUploadRequest.setRequestHeaders(this.headers);
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            CompleteMultiUploadRequest completeMultiUploadRequest = this.completeMultiUploadRequest;
            completeMultiUploadRequest.setSign(onSignatureListener.onGetSign(completeMultiUploadRequest));
        }
        getHttpMetrics(this.completeMultiUploadRequest, "CompleteMultiUploadRequest");
        cosXmlSimpleService.completeMultiUploadAsync(this.completeMultiUploadRequest, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchProgressChange(long j2, long j3) {
        CosXmlProgressListener cosXmlProgressListener = this.cosXmlProgressListener;
        if (cosXmlProgressListener != null) {
            cosXmlProgressListener.onProgress(j2, j3);
        }
        CosXmlProgressListener cosXmlProgressListener2 = this.internalProgressListener;
        if (cosXmlProgressListener2 != null) {
            cosXmlProgressListener2.onProgress(j2, j3);
        }
    }

    private int getIndexOfParts(List<ListParts.Part> list) {
        if (Integer.valueOf(list.get(0).partNumber).intValue() != 1) {
            return -1;
        }
        int size = list.size();
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i2 < size) {
            ListParts.Part part = list.get(i2);
            if (Integer.valueOf(part.partNumber).intValue() != i3 + 1) {
                break;
            }
            i3 = Integer.valueOf(part.partNumber).intValue();
            i2++;
            i4 = i2;
        }
        return i4;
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
        this.initMultipartUploadRequest.setTaskStateListener(new j());
        cosXmlSimpleService.initMultipartUploadAsync(this.initMultipartUploadRequest, new k());
    }

    private void initSlicePart(long j2, long j3, int i2) {
        int i3 = (int) (j3 / this.sliceSize);
        for (int i4 = 0; i4 < i3; i4++) {
            p pVar = new p(null);
            pVar.f6329b = false;
            pVar.f6328a = i2 + i4;
            long j4 = this.sliceSize;
            pVar.f6330c = (i4 * j4) + j2;
            pVar.f6331d = j4;
            this.partStructMap.put(Integer.valueOf(pVar.f6328a), pVar);
        }
        if (j3 % this.sliceSize != 0) {
            p pVar2 = new p(null);
            pVar2.f6329b = false;
            pVar2.f6328a = i2 + i3;
            pVar2.f6330c = (i3 * this.sliceSize) + j2;
            pVar2.f6331d = (j2 + j3) - pVar2.f6330c;
            this.partStructMap.put(Integer.valueOf(pVar2.f6328a), pVar2);
            i3++;
        }
        this.UPLOAD_PART_COUNT.set((i2 + i3) - 1);
        if (this.IS_EXIT.get()) {
        }
    }

    private boolean isFixSliceSize(List<ListParts.Part> list) {
        for (ListParts.Part part : list) {
            if (this.partStructMap.containsKey(Integer.valueOf(part.partNumber)) && this.partStructMap.get(Integer.valueOf(part.partNumber)).f6331d != Long.valueOf(part.size).longValue()) {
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
        this.listPartsRequest.setTaskStateListener(new l());
        cosXmlSimpleService.listPartsAsync(this.listPartsRequest, new m());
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
        for (Map.Entry<Integer, p> entry : this.partStructMap.entrySet()) {
            p value = entry.getValue();
            if (!value.f6329b && !this.IS_EXIT.get()) {
                z = false;
                String str = this.srcPath;
                UploadPartRequest uploadPartRequest = str != null ? new UploadPartRequest(this.bucket, this.cosPath, value.f6328a, str, value.f6330c, value.f6331d, this.uploadId) : new UploadPartRequest(this.bucket, this.cosPath, value.f6328a, this.uri, value.f6330c, value.f6331d, this.uploadId);
                uploadPartRequest.setRegion(this.region);
                uploadPartRequest.setNeedMD5(this.isNeedMd5);
                uploadPartRequest.setRequestHeaders(this.headers);
                uploadPartRequest.setOnRequestWeightListener(new n());
                COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
                if (onSignatureListener != null) {
                    uploadPartRequest.setSign(onSignatureListener.onGetSign(uploadPartRequest));
                }
                getHttpMetrics(uploadPartRequest, "UploadPartRequest");
                this.uploadPartRequestLongMap.put(uploadPartRequest, 0L);
                uploadPartRequest.setProgressListener(new a(uploadPartRequest));
                cosXmlSimpleService.uploadPartAsync(uploadPartRequest, new b(uploadPartRequest, value));
            }
        }
        if (z && !this.IS_EXIT.get()) {
            long j2 = this.fileLength;
            dispatchProgressChange(j2, j2);
            this.multiUploadsStateListenerHandler.c();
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
        QCloudLogger.i("UT", "simpleUpload", new Object[0]);
        this.putObjectRequest.setTaskStateListener(new g());
        this.putObjectRequest.setProgressListener(new h());
        cosXmlSimpleService.putObjectAsync(this.putObjectRequest, new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSlicePart(ListPartsResult listPartsResult) {
        ListParts listParts;
        List<ListParts.Part> list;
        if (!(listPartsResult == null || (listParts = listPartsResult.listParts) == null || (list = listParts.parts) == null || list.size() <= 0)) {
            if (isFixSliceSize(list)) {
                for (ListParts.Part part : list) {
                    if (this.partStructMap.containsKey(Integer.valueOf(part.partNumber))) {
                        p pVar = this.partStructMap.get(Integer.valueOf(part.partNumber));
                        pVar.f6329b = true;
                        pVar.f6332e = part.eTag;
                        this.UPLOAD_PART_COUNT.decrementAndGet();
                        this.ALREADY_SEND_DATA_LEN.addAndGet(Long.parseLong(part.size));
                    }
                }
                return;
            }
            Collections.sort(list, new e(this));
            int indexOfParts = getIndexOfParts(list);
            if (indexOfParts >= 0) {
                this.partStructMap.clear();
                long j2 = 0;
                int i2 = 0;
                while (i2 <= indexOfParts) {
                    ListParts.Part part2 = list.get(i2);
                    p pVar2 = new p(null);
                    i2++;
                    pVar2.f6328a = i2;
                    pVar2.f6330c = j2;
                    pVar2.f6331d = Long.parseLong(part2.size);
                    pVar2.f6332e = part2.eTag;
                    pVar2.f6329b = true;
                    j2 += pVar2.f6331d;
                    this.partStructMap.put(Integer.valueOf(i2), pVar2);
                }
                this.ALREADY_SEND_DATA_LEN.addAndGet(j2);
                initSlicePart(j2, this.fileLength - j2, indexOfParts + 2);
                for (int i3 = 0; i3 <= indexOfParts; i3++) {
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
                    e.u.b.a.b.a aVar = COSXMLTask.monitor;
                    TransferState transferState = TransferState.FAILED;
                    int code = ClientErrorCode.INVALID_ARGUMENT.getCode();
                    aVar.a(this, transferState, new CosXmlClientException(code, "srcPath is is invalid: " + this.srcPath), (CosXmlResult) null, 1);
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
            COSXMLTask.monitor.a(this, TransferState.FAILED, new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "source is is invalid: nulll"), (CosXmlResult) null, 1);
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
            this.multiUploadsStateListenerHandler.a(buildCOSXMLTaskRequest(), new CosXmlClientException(ClientErrorCode.SINK_SOURCE_NOT_FOUND.getCode(), "inputStream closed"), null);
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
