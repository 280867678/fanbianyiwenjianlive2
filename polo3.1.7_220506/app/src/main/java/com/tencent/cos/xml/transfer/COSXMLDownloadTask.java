package com.tencent.cos.xml.transfer;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.p016db.DBHelper;
import com.tencent.cos.xml.BeaconService;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.GetObjectRequest;
import com.tencent.cos.xml.model.object.HeadObjectRequest;
import com.tencent.cos.xml.transfer.COSXMLTask;
import com.tencent.cos.xml.utils.DigestUtils;
import com.tencent.cos.xml.utils.FileUtils;
import com.tencent.cos.xml.utils.TimeUtils;
import com.tencent.qcloud.core.common.QCloudTaskStateListener;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class COSXMLDownloadTask extends COSXMLTask {
    public static final String TAG = COSXMLUploadTask.class.getSimpleName();
    public long downloadComplete;
    public String eTag;
    public long fileOffset;
    public GetObjectRequest getObjectRequest;
    public long hasWriteDataLen;
    public HeadObjectRequest headObjectRequest;
    public String localSaveDirPath;
    public String localSaveFileName;
    public long rangeEnd;
    public long rangeStart;
    public SharedPreferences sharedPreferences;
    public long startTime;

    /* loaded from: classes2.dex */
    public static class COSXMLDownloadTaskRequest extends GetObjectRequest {
        public COSXMLDownloadTaskRequest(String str, String str2, String str3, String str4, String str5, Map<String, List<String>> map, Map<String, String> map2) {
            super(str2, str3, str4, str5);
            setRegion(str);
            setRequestHeaders(map);
            setQueryParameters(map2);
        }
    }

    /* loaded from: classes2.dex */
    public static class COSXMLDownloadTaskResult extends CosXmlResult {
        public String eTag;
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLDownloadTask$a */
    /* loaded from: classes2.dex */
    public class C3395a implements CosXmlProgressListener {
        public C3395a() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
        public void onProgress(long j, long j2) {
            COSXMLDownloadTask.this.downloadComplete = j;
            COSXMLDownloadTask cOSXMLDownloadTask = COSXMLDownloadTask.this;
            CosXmlProgressListener cosXmlProgressListener = cOSXMLDownloadTask.cosXmlProgressListener;
            if (cosXmlProgressListener != null) {
                cosXmlProgressListener.onProgress(cOSXMLDownloadTask.hasWriteDataLen + j, COSXMLDownloadTask.this.hasWriteDataLen + j2);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLDownloadTask$b */
    /* loaded from: classes2.dex */
    public class C3396b implements CosXmlResultListener {
        public C3396b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLDownloadTask.this.getObjectRequest && !COSXMLDownloadTask.this.IS_EXIT.get()) {
                COSXMLDownloadTask.this.IS_EXIT.set(true);
                if (cosXmlClientException != null) {
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_GET, cosXmlClientException);
                } else if (cosXmlServiceException != 0) {
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_GET, cosXmlServiceException);
                    cosXmlClientException = cosXmlServiceException;
                } else {
                    cosXmlClientException = new CosXmlClientException(ClientErrorCode.UNKNOWN.getCode(), "Unknown Error");
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_GET, cosXmlClientException);
                }
                cosXmlClientException.printStackTrace();
                COSXMLDownloadTask.this.updateState(TransferState.FAILED, cosXmlClientException, null, false);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLDownloadTask.this.getObjectRequest && !COSXMLDownloadTask.this.IS_EXIT.get()) {
                COSXMLDownloadTask.this.IS_EXIT.set(true);
                BeaconService instance = BeaconService.getInstance();
                COSXMLDownloadTask cOSXMLDownloadTask = COSXMLDownloadTask.this;
                instance.reportDownload(cOSXMLDownloadTask.region, cOSXMLDownloadTask.downloadComplete, TimeUtils.getTookTime(COSXMLDownloadTask.this.startTime));
                COSXMLDownloadTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLDownloadTask$c */
    /* loaded from: classes2.dex */
    public class C3397c implements QCloudTaskStateListener {
        public C3397c() {
        }

        @Override // com.tencent.qcloud.core.common.QCloudTaskStateListener
        public void onStateChanged(String str, int i) {
            if (!COSXMLDownloadTask.this.IS_EXIT.get()) {
                COSXMLDownloadTask.this.updateState(TransferState.IN_PROGRESS, null, null, false);
            }
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLDownloadTask$d */
    /* loaded from: classes2.dex */
    public class C3398d implements CosXmlResultListener {

        /* renamed from: a */
        public final /* synthetic */ String f10283a;

        public C3398d(String str) {
            this.f10283a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
            if (cosXmlRequest == COSXMLDownloadTask.this.headObjectRequest && !COSXMLDownloadTask.this.IS_EXIT.get()) {
                if (cosXmlClientException != null) {
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_HEAD, cosXmlClientException);
                } else if (cosXmlServiceException != 0) {
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_HEAD, cosXmlServiceException);
                    cosXmlClientException = cosXmlServiceException;
                } else {
                    cosXmlClientException = new CosXmlClientException(ClientErrorCode.UNKNOWN.getCode(), "Unknown Error");
                    BeaconService.getInstance().reportDownload(COSXMLDownloadTask.this.region, BeaconService.EVENT_PARAMS_NODE_HEAD, cosXmlClientException);
                }
                String str = COSXMLDownloadTask.TAG;
                QCloudLogger.m12408i(str, "head " + COSXMLDownloadTask.this.cosPath + "failed !, exception is " + cosXmlClientException.getMessage(), new Object[0]);
                FileUtils.deleteFileIfExist(this.f10283a);
                COSXMLDownloadTask.this.hasWriteDataLen = 0L;
                COSXMLDownloadTask cOSXMLDownloadTask = COSXMLDownloadTask.this;
                cOSXMLDownloadTask.realDownload(cOSXMLDownloadTask.rangeStart, COSXMLDownloadTask.this.rangeEnd, COSXMLDownloadTask.this.fileOffset);
            }
        }

        @Override // com.tencent.cos.xml.listener.CosXmlResultListener
        public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
            if (cosXmlRequest == COSXMLDownloadTask.this.headObjectRequest && !COSXMLDownloadTask.this.IS_EXIT.get()) {
                List<String> list = cosXmlResult.headers.get(HttpHeaders.HEAD_KEY_E_TAG);
                if (list != null && list.size() > 0) {
                    COSXMLDownloadTask.this.eTag = list.get(0);
                }
                String hasExisted = COSXMLDownloadTask.this.hasExisted();
                if (hasExisted != null) {
                    File file = new File(hasExisted);
                    if (file.exists()) {
                        long length = file.length();
                        List<String> list2 = cosXmlResult.headers.get("Content-Length");
                        if (list2 == null || list2.size() <= 0 || Long.valueOf(list2.get(0)).longValue() != length) {
                            COSXMLDownloadTask cOSXMLDownloadTask = COSXMLDownloadTask.this;
                            cOSXMLDownloadTask.hasWriteDataLen = length - cOSXMLDownloadTask.fileOffset;
                            COSXMLDownloadTask cOSXMLDownloadTask2 = COSXMLDownloadTask.this;
                            cOSXMLDownloadTask2.realDownload(cOSXMLDownloadTask2.rangeStart + COSXMLDownloadTask.this.hasWriteDataLen, COSXMLDownloadTask.this.rangeEnd, COSXMLDownloadTask.this.fileOffset + COSXMLDownloadTask.this.hasWriteDataLen);
                            return;
                        }
                        CosXmlProgressListener cosXmlProgressListener = COSXMLDownloadTask.this.cosXmlProgressListener;
                        if (cosXmlProgressListener != null) {
                            cosXmlProgressListener.onProgress(length, length);
                        }
                        COSXMLDownloadTask.this.IS_EXIT.set(true);
                        COSXMLDownloadTask.this.updateState(TransferState.COMPLETED, null, cosXmlResult, false);
                        return;
                    }
                }
                FileUtils.deleteFileIfExist(this.f10283a);
                COSXMLDownloadTask cOSXMLDownloadTask3 = COSXMLDownloadTask.this;
                cOSXMLDownloadTask3.save(cOSXMLDownloadTask3.getDownloadPath());
                COSXMLDownloadTask.this.hasWriteDataLen = 0L;
                COSXMLDownloadTask cOSXMLDownloadTask4 = COSXMLDownloadTask.this;
                cOSXMLDownloadTask4.realDownload(cOSXMLDownloadTask4.rangeStart, COSXMLDownloadTask.this.rangeEnd, COSXMLDownloadTask.this.fileOffset);
            }
        }
    }

    public COSXMLDownloadTask(Context context, CosXmlSimpleService cosXmlSimpleService, String str, String str2, String str3, String str4, String str5) {
        this.rangeStart = 0L;
        this.rangeEnd = -1L;
        this.fileOffset = 0L;
        this.hasWriteDataLen = 0L;
        this.startTime = 0L;
        this.region = str;
        this.bucket = str2;
        this.cosPath = str3;
        this.localSaveDirPath = str4;
        this.localSaveFileName = str5;
        this.cosXmlService = cosXmlSimpleService;
        if (context != null) {
            this.sharedPreferences = context.getSharedPreferences("COSXMLDOWNLOADTASK", 0);
        }
    }

    private void cancelAllRequest() {
        this.cosXmlService.cancel(this.headObjectRequest);
        this.cosXmlService.cancel(this.getObjectRequest);
    }

    private synchronized void clear() {
        if (this.sharedPreferences != null) {
            this.sharedPreferences.edit().remove(getKey()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDownloadPath() {
        String str;
        int lastIndexOf;
        String str2 = this.localSaveDirPath;
        if (str2 == null) {
            return null;
        }
        if (!str2.endsWith("/")) {
            str = this.localSaveDirPath + "/";
        } else {
            str = this.localSaveDirPath;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (this.localSaveFileName != null) {
            return str + this.localSaveFileName;
        }
        String str3 = this.cosPath;
        if (str3 == null) {
            return str;
        }
        if (str3.lastIndexOf("/") >= 0) {
            return str + this.cosPath.substring(lastIndexOf + 1);
        }
        return str + this.cosPath;
    }

    private String getKey() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(DBHelper.TABLE_DOWNLOAD);
        stringBuffer.append("_");
        stringBuffer.append(this.region);
        stringBuffer.append("_");
        stringBuffer.append(this.bucket);
        stringBuffer.append("_");
        stringBuffer.append(this.cosPath);
        stringBuffer.append("_");
        stringBuffer.append(this.rangeStart);
        stringBuffer.append("_");
        stringBuffer.append(this.rangeEnd);
        stringBuffer.append("_");
        stringBuffer.append(this.fileOffset);
        stringBuffer.append("_");
        stringBuffer.append(this.localSaveDirPath);
        stringBuffer.append("_");
        stringBuffer.append(this.localSaveFileName);
        stringBuffer.append("_");
        stringBuffer.append(this.eTag);
        try {
            return DigestUtils.getSha1(stringBuffer.toString());
        } catch (CosXmlClientException unused) {
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized String hasExisted() {
        if (this.sharedPreferences == null) {
            return null;
        }
        return this.sharedPreferences.getString(getKey(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realDownload(long j, long j2, long j3) {
        this.getObjectRequest = new GetObjectRequest(this.bucket, this.cosPath, this.localSaveDirPath, this.localSaveFileName);
        this.getObjectRequest.setRegion(this.region);
        this.getObjectRequest.setFileOffset(j3);
        this.getObjectRequest.setQueryParameters(this.queries);
        this.getObjectRequest.setRequestHeaders(this.headers);
        if (j2 > 0 || j > 0) {
            this.getObjectRequest.setRange(j, j2);
        }
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            GetObjectRequest getObjectRequest = this.getObjectRequest;
            getObjectRequest.setSign(onSignatureListener.onGetSign(getObjectRequest));
        }
        getHttpMetrics(this.getObjectRequest, BeaconService.EVENT_PARAMS_NODE_GET);
        this.getObjectRequest.setProgressListener(new C3395a());
        this.cosXmlService.getObjectAsync(this.getObjectRequest, new C3396b());
    }

    private synchronized String removeIfExist() {
        if (this.sharedPreferences == null) {
            return null;
        }
        String string = this.sharedPreferences.getString(getKey(), null);
        if (string == null) {
            FileUtils.deleteFileIfExist(getDownloadPath());
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void save(String str) {
        if (this.sharedPreferences != null) {
            this.sharedPreferences.edit().putString(getKey(), str).commit();
        }
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlRequest buildCOSXMLTaskRequest() {
        return new COSXMLDownloadTaskRequest(this.region, this.bucket, this.cosPath, this.localSaveDirPath, this.localSaveFileName, this.headers, this.queries);
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public CosXmlResult buildCOSXMLTaskResult(CosXmlResult cosXmlResult) {
        COSXMLDownloadTaskResult cOSXMLDownloadTaskResult = new COSXMLDownloadTaskResult();
        if (cosXmlResult != null) {
            cOSXMLDownloadTaskResult.httpCode = cosXmlResult.httpCode;
            cOSXMLDownloadTaskResult.httpMessage = cosXmlResult.httpMessage;
            cOSXMLDownloadTaskResult.headers = cosXmlResult.headers;
            cOSXMLDownloadTaskResult.eTag = this.eTag;
            cOSXMLDownloadTaskResult.accessUrl = cosXmlResult.accessUrl;
        }
        return cOSXMLDownloadTaskResult;
    }

    public void download() {
        this.startTime = System.nanoTime();
        run();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalCancel() {
        cancelAllRequest();
        clear();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalCompleted() {
        clear();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalFailed() {
        cancelAllRequest();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalPause() {
        BeaconService.getInstance().reportDownload(this.region, this.downloadComplete, TimeUtils.getTookTime(this.startTime));
        cancelAllRequest();
    }

    @Override // com.tencent.cos.xml.transfer.COSXMLTask
    public void internalResume() {
        this.taskState = TransferState.WAITING;
        this.IS_EXIT.set(false);
        download();
    }

    public void run() {
        this.headObjectRequest = new HeadObjectRequest(this.bucket, this.cosPath);
        this.headObjectRequest.setRequestHeaders(this.headers);
        this.headObjectRequest.setQueryParameters(this.queries);
        this.headObjectRequest.setRegion(this.region);
        String downloadPath = getDownloadPath();
        COSXMLTask.OnSignatureListener onSignatureListener = this.onSignatureListener;
        if (onSignatureListener != null) {
            HeadObjectRequest headObjectRequest = this.headObjectRequest;
            headObjectRequest.setSign(onSignatureListener.onGetSign(headObjectRequest));
        }
        getHttpMetrics(this.headObjectRequest, BeaconService.EVENT_PARAMS_NODE_HEAD);
        this.headObjectRequest.setTaskStateListener(new C3397c());
        this.cosXmlService.headObjectAsync(this.headObjectRequest, new C3398d(downloadPath));
    }

    public COSXMLDownloadTask(Context context, CosXmlSimpleService cosXmlSimpleService, GetObjectRequest getObjectRequest) {
        this(context, cosXmlSimpleService, getObjectRequest.getRegion(), getObjectRequest.getBucket(), getObjectRequest.getPath(cosXmlSimpleService.getConfig()), getObjectRequest.getSavePath(), getObjectRequest.getSaveFileName());
        this.queries = getObjectRequest.getQueryString();
        this.headers = getObjectRequest.getRequestHeaders();
        this.isNeedMd5 = getObjectRequest.isNeedMD5();
        Map<String, List<String>> map = this.headers;
        if (map != null && map.containsKey("Range")) {
            String str = this.headers.get("Range").get(0);
            int indexOf = str.indexOf("=");
            int indexOf2 = str.indexOf("-");
            this.rangeStart = Long.valueOf(str.substring(indexOf + 1, indexOf2)).longValue();
            String substring = str.substring(indexOf2 + 1);
            if (!TextUtils.isEmpty(substring)) {
                this.rangeEnd = Long.valueOf(substring).longValue();
            }
        }
        this.fileOffset = getObjectRequest.getFileOffset();
    }
}
