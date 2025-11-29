package com.tencent.cos.xml.transfer;

import com.tencent.cos.xml.BeaconService;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.qcloud.core.http.HttpTaskMetrics;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p067e.p452u.p455b.p456a.p461b.TaskStateMonitor;

/* loaded from: classes2.dex */
public abstract class COSXMLTask {
    public static final String TAG = "COSXMLTask";
    public static TaskStateMonitor monitor = TaskStateMonitor.m947f();
    public String bucket;
    public String cosPath;
    public CosXmlProgressListener cosXmlProgressListener;
    public CosXmlResultListener cosXmlResultListener;
    public CosXmlSimpleService cosXmlService;
    public Map<String, List<String>> headers;
    public CosXmlProgressListener internalProgressListener;
    public TransferStateListener internalStateListener;
    public Exception mException;
    public CosXmlResult mResult;
    public OnGetHttpTaskMetrics onGetHttpTaskMetrics;
    public OnSignatureListener onSignatureListener;
    public Map<String, String> queries;
    public String region;
    public TransferStateListener transferStateListener;
    public boolean isNeedMd5 = true;
    public volatile TransferState taskState = TransferState.WAITING;
    public AtomicBoolean IS_EXIT = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    public interface OnGetHttpTaskMetrics {
        void onGetHttpMetrics(String str, HttpTaskMetrics httpTaskMetrics);
    }

    @Deprecated
    /* loaded from: classes2.dex */
    public interface OnSignatureListener {
        String onGetSign(CosXmlRequest cosXmlRequest);
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLTask$a */
    /* loaded from: classes2.dex */
    public class C3399a extends HttpTaskMetrics {

        /* renamed from: a */
        public final /* synthetic */ String f10285a;

        public C3399a(String str) {
            this.f10285a = str;
        }

        @Override // com.tencent.qcloud.core.http.HttpTaskMetrics
        public void onDataReady() {
            super.onDataReady();
            COSXMLTask.this.onGetHttpTaskMetrics.onGetHttpMetrics(this.f10285a, this);
        }
    }

    /* renamed from: com.tencent.cos.xml.transfer.COSXMLTask$b */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3400b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10287a = new int[TransferState.values().length];

        static {
            try {
                f10287a[TransferState.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10287a[TransferState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10287a[TransferState.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10287a[TransferState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10287a[TransferState.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10287a[TransferState.CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10287a[TransferState.RESUMED_WAITING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10287a[TransferState.CONSTRAINED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void dispatchStateChange(TransferState transferState) {
        TransferStateListener transferStateListener = this.transferStateListener;
        if (transferStateListener != null) {
            transferStateListener.onStateChanged(transferState);
        }
        TransferStateListener transferStateListener2 = this.internalStateListener;
        if (transferStateListener2 != null) {
            transferStateListener2.onStateChanged(transferState);
        }
    }

    public abstract CosXmlRequest buildCOSXMLTaskRequest();

    public abstract CosXmlResult buildCOSXMLTaskResult(CosXmlResult cosXmlResult);

    public void cancel() {
        if (!this.IS_EXIT.get()) {
            this.IS_EXIT.set(true);
            monitor.m954a(this, TransferState.CANCELED, new CosXmlClientException(ClientErrorCode.USER_CANCELLED.getCode(), "canceled by user"), (CosXmlResult) null, 2);
        }
    }

    public void clearResultAndException() {
        this.mException = null;
        this.mResult = null;
    }

    public void constraintSatisfied() {
        monitor.m954a(this, TransferState.RESUMED_WAITING, (Exception) null, (CosXmlResult) null, 5);
    }

    public void constraintUnSatisfied() {
        monitor.m954a(this, TransferState.CONSTRAINED, (Exception) null, (CosXmlResult) null, 5);
    }

    public Exception getException() {
        return this.mException;
    }

    public void getHttpMetrics(CosXmlRequest cosXmlRequest, String str) {
        if (this.onGetHttpTaskMetrics != null) {
            cosXmlRequest.attachMetrics(new C3399a(str));
        }
    }

    public CosXmlResult getResult() {
        return this.mResult;
    }

    public TransferState getTaskState() {
        return this.taskState;
    }

    public void internalCancel() {
    }

    public void internalCompleted() {
    }

    public void internalFailed() {
    }

    public void internalPause() {
    }

    public void internalResume() {
    }

    public void pause() {
        if (!this.IS_EXIT.get()) {
            this.IS_EXIT.set(true);
            monitor.m954a(this, TransferState.PAUSED, (Exception) null, (CosXmlResult) null, 2);
        }
    }

    public void resume() {
        monitor.m954a(this, TransferState.RESUMED_WAITING, (Exception) null, (CosXmlResult) null, 2);
    }

    public void setCosXmlProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.cosXmlProgressListener = cosXmlProgressListener;
    }

    public void setCosXmlResultListener(CosXmlResultListener cosXmlResultListener) {
        this.cosXmlResultListener = cosXmlResultListener;
        monitor.m954a(this, (TransferState) null, this.mException, this.mResult, 4);
    }

    public void setCosXmlService(CosXmlSimpleService cosXmlSimpleService) {
        this.cosXmlService = cosXmlSimpleService;
    }

    public void setInternalProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.internalProgressListener = cosXmlProgressListener;
    }

    public void setInternalStateListener(TransferStateListener transferStateListener) {
        this.internalStateListener = transferStateListener;
    }

    public void setOnGetHttpTaskMetrics(OnGetHttpTaskMetrics onGetHttpTaskMetrics) {
        this.onGetHttpTaskMetrics = onGetHttpTaskMetrics;
    }

    public void setOnSignatureListener(OnSignatureListener onSignatureListener) {
        this.onSignatureListener = onSignatureListener;
    }

    public void setTransferStateListener(TransferStateListener transferStateListener) {
        this.transferStateListener = transferStateListener;
        monitor.m954a(this, this.taskState, (Exception) null, (CosXmlResult) null, 4);
    }

    public synchronized void updateState(TransferState transferState, Exception exc, CosXmlResult cosXmlResult, boolean z) {
        if (z) {
            if (exc != null) {
                if (this.cosXmlResultListener != null) {
                    if (exc instanceof CosXmlClientException) {
                        this.cosXmlResultListener.onFail(buildCOSXMLTaskRequest(), (CosXmlClientException) exc, null);
                    } else {
                        this.cosXmlResultListener.onFail(buildCOSXMLTaskRequest(), null, (CosXmlServiceException) exc);
                    }
                }
            } else if (cosXmlResult != null) {
                if (this.cosXmlResultListener != null) {
                    this.cosXmlResultListener.onSuccess(buildCOSXMLTaskRequest(), cosXmlResult);
                }
            } else if (transferState != null) {
                dispatchStateChange(this.taskState);
            }
            return;
        }
        switch (C3400b.f10287a[transferState.ordinal()]) {
            case 1:
                if (this.taskState == TransferState.RESUMED_WAITING) {
                    this.taskState = TransferState.WAITING;
                    dispatchStateChange(this.taskState);
                }
                return;
            case 2:
                if (this.taskState == TransferState.WAITING) {
                    this.taskState = TransferState.IN_PROGRESS;
                    dispatchStateChange(this.taskState);
                }
                return;
            case 3:
                if (this.taskState == TransferState.IN_PROGRESS) {
                    this.taskState = TransferState.COMPLETED;
                    this.mResult = buildCOSXMLTaskResult(cosXmlResult);
                    if (this.cosXmlResultListener != null) {
                        this.cosXmlResultListener.onSuccess(buildCOSXMLTaskRequest(), this.mResult);
                    }
                    dispatchStateChange(this.taskState);
                    internalCompleted();
                }
                return;
            case 4:
                if (this.taskState == TransferState.WAITING || this.taskState == TransferState.IN_PROGRESS) {
                    this.taskState = TransferState.FAILED;
                    this.mException = exc;
                    if (this.cosXmlResultListener != null) {
                        if (exc instanceof CosXmlClientException) {
                            this.cosXmlResultListener.onFail(buildCOSXMLTaskRequest(), (CosXmlClientException) exc, null);
                        } else {
                            this.cosXmlResultListener.onFail(buildCOSXMLTaskRequest(), null, (CosXmlServiceException) exc);
                        }
                    }
                    dispatchStateChange(this.taskState);
                    internalFailed();
                }
                return;
            case 5:
                if (this.taskState == TransferState.WAITING || this.taskState == TransferState.IN_PROGRESS) {
                    this.taskState = TransferState.PAUSED;
                    dispatchStateChange(this.taskState);
                    internalPause();
                }
                return;
            case 6:
                if (!(this.taskState == TransferState.CANCELED || this.taskState == TransferState.COMPLETED)) {
                    this.taskState = TransferState.CANCELED;
                    dispatchStateChange(this.taskState);
                    this.mException = exc;
                    if (this.cosXmlResultListener != null) {
                        this.cosXmlResultListener.onFail(buildCOSXMLTaskRequest(), (CosXmlClientException) exc, null);
                    }
                    internalCancel();
                }
                return;
            case 7:
                if (this.taskState == TransferState.PAUSED || this.taskState == TransferState.FAILED || this.taskState == TransferState.CONSTRAINED) {
                    this.taskState = TransferState.RESUMED_WAITING;
                    dispatchStateChange(this.taskState);
                    internalResume();
                }
                return;
            case 8:
                if (this.taskState == TransferState.WAITING || this.taskState == TransferState.RESUMED_WAITING || this.taskState == TransferState.IN_PROGRESS) {
                    this.taskState = TransferState.CONSTRAINED;
                    dispatchStateChange(this.taskState);
                    internalPause();
                }
                IllegalStateException illegalStateException = new IllegalStateException("invalid state: " + transferState);
                BeaconService.getInstance().reportError(TAG, illegalStateException);
                throw illegalStateException;
            default:
                IllegalStateException illegalStateException2 = new IllegalStateException("invalid state: " + transferState);
                BeaconService.getInstance().reportError(TAG, illegalStateException2);
                throw illegalStateException2;
        }
    }
}
