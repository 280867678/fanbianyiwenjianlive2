package com.cicada.player.utils.media;

import android.annotation.SuppressLint;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Base64;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import java.util.UUID;

@NativeUsed
/* loaded from: classes3.dex */
public class DrmSessionManager {
    public static final String TAG = "DrmSessionManager";
    public static final String WIDEVINE_FORMAT = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    public DrmSession drmSession = null;
    public long mNativeInstance;
    public static final UUID WIDEVINE_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);
    public static int SESSION_STATE_ERROR = -1;
    public static int SESSION_STATE_IDLE = -2;
    public static int SESSION_STATE_OPENED = 0;
    public static int ERROR_CODE_NONE = 0;
    public static int ERROR_CODE_UNSUPPORT_SCHEME = 1;
    public static int ERROR_CODE_RESOURCE_BUSY = 2;
    public static int ERROR_CODE_KEY_RESPONSE_NULL = 3;
    public static int ERROR_CODE_PROVISION_RESPONSE_NULL = 4;
    public static int ERROR_CODE_DENIED_BY_SERVER = 5;
    public static int ERROR_CODE_RELEASED = 6;
    public static int ERROR_CODE_PROVISION_FAIL = 7;

    /* loaded from: classes3.dex */
    public static class DrmInfo {
        public String keyFormat;
        public String keyUrl;
        public String licenseUrl;
        public String mime;

        public DrmInfo() {
            this.licenseUrl = null;
            this.keyUrl = null;
            this.keyFormat = null;
            this.mime = null;
        }

        public static boolean areEqual(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        public boolean isSame(DrmInfo drmInfo) {
            return drmInfo != null && areEqual(this.keyUrl, drmInfo.keyUrl) && areEqual(this.licenseUrl, drmInfo.licenseUrl) && areEqual(this.keyFormat, drmInfo.keyFormat);
        }
    }

    /* loaded from: classes3.dex */
    public class DrmSession {
        public DrmInfo drmInfo;
        public Handler requestHandler;
        public HandlerThread requestHandlerThread;
        public MediaDrm mediaDrm = null;
        public byte[] sessionId = null;
        public int state = DrmSessionManager.SESSION_STATE_IDLE;
        public boolean hasProvideProvision = false;

        public DrmSession(DrmInfo drmInfo) {
            this.drmInfo = null;
            this.requestHandlerThread = null;
            this.requestHandler = null;
            this.drmInfo = drmInfo;
            HandlerThread handlerThread = new HandlerThread("DrmRequestHanderThread");
            this.requestHandlerThread = handlerThread;
            handlerThread.start();
            this.requestHandler = new Handler(this.requestHandlerThread.getLooper()) { // from class: com.cicada.player.utils.media.DrmSessionManager.DrmSession.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    int i = message.what;
                    if (i == 1) {
                        DrmSession.this.requestProvision();
                    } else if (i == 2 || i == 3) {
                        try {
                            DrmSession.this.requestKey();
                        } catch (NotProvisionedException unused) {
                            DrmSession.this.requestProvision();
                        }
                    }
                    super.handleMessage(message);
                }
            };
        }

        private void changeState(int i, int i2) {
            this.state = i;
            String str = DrmSessionManager.TAG;
            Logger.m1026d(str, "changeState " + i);
            DrmSessionManager drmSessionManager = DrmSessionManager.this;
            drmSessionManager.native_changeState(drmSessionManager.mNativeInstance, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestKey() throws NotProvisionedException {
            String str = DrmSessionManager.TAG;
            Logger.m1026d(str, "requestKey state = " + this.state);
            if (this.state != DrmSessionManager.SESSION_STATE_ERROR) {
                try {
                    MediaDrm.KeyRequest keyRequest = this.mediaDrm.getKeyRequest(this.sessionId, Base64.decode(this.drmInfo.keyUrl.substring(this.drmInfo.keyUrl.indexOf(44)), 0), this.drmInfo.mime, 1, null);
                    byte[] native_requestKey = DrmSessionManager.this.native_requestKey(DrmSessionManager.this.mNativeInstance, keyRequest.getDefaultUrl(), keyRequest.getData());
                    String str2 = DrmSessionManager.TAG;
                    Logger.m1023v(str2, "requestKey result = " + new String(native_requestKey));
                    if (native_requestKey == null) {
                        String str3 = DrmSessionManager.TAG;
                        Logger.m1025e(str3, "requestKey fail: data = null , url : " + keyRequest.getDefaultUrl());
                        changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_KEY_RESPONSE_NULL);
                        return;
                    }
                    this.mediaDrm.provideKeyResponse(this.sessionId, native_requestKey);
                    changeState(DrmSessionManager.SESSION_STATE_OPENED, DrmSessionManager.ERROR_CODE_NONE);
                } catch (Exception e) {
                    String str4 = DrmSessionManager.TAG;
                    Logger.m1025e(str4, "requestKey fail: " + e.getMessage());
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_DENIED_BY_SERVER);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestProvision() {
            String str = DrmSessionManager.TAG;
            Logger.m1026d(str, "requestProvision  state = " + this.state);
            if (!this.hasProvideProvision) {
                MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
                DrmSessionManager drmSessionManager = DrmSessionManager.this;
                byte[] native_requestProvision = drmSessionManager.native_requestProvision(drmSessionManager.mNativeInstance, provisionRequest.getDefaultUrl(), provisionRequest.getData());
                if (native_requestProvision == null) {
                    String str2 = DrmSessionManager.TAG;
                    Logger.m1025e(str2, "requestProvision fail: data = null , url : " + provisionRequest.getDefaultUrl());
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_PROVISION_RESPONSE_NULL);
                    return;
                }
                String str3 = DrmSessionManager.TAG;
                Logger.m1026d(str3, "requestProvision : data =  " + new String(native_requestProvision));
                try {
                    this.mediaDrm.provideProvisionResponse(native_requestProvision);
                    this.hasProvideProvision = true;
                    if (this.state == DrmSessionManager.SESSION_STATE_IDLE) {
                        prepare(false);
                    }
                } catch (Exception e) {
                    String str4 = DrmSessionManager.TAG;
                    Logger.m1025e(str4, "requestProvision fail: " + e.getMessage());
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_PROVISION_FAIL);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendRequest(int i, byte[] bArr) {
            this.requestHandler.sendMessage(this.requestHandler.obtainMessage(i, bArr));
        }

        @SuppressLint({"WrongConstant"})
        public boolean isForceInsecureDecoder() {
            MediaDrm mediaDrm = this.mediaDrm;
            return mediaDrm != null && Build.VERSION.SDK_INT < 21 && "L3".equals(mediaDrm.getPropertyString("securityLevel"));
        }

        public boolean prepare(boolean z) {
            if (this.mediaDrm == null) {
                try {
                    if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(this.drmInfo.keyFormat)) {
                        MediaDrm mediaDrm = new MediaDrm(DrmSessionManager.WIDEVINE_UUID);
                        this.mediaDrm = mediaDrm;
                        mediaDrm.setOnEventListener(new MediaDrm.OnEventListener() { // from class: com.cicada.player.utils.media.DrmSessionManager.DrmSession.2
                            @Override // android.media.MediaDrm.OnEventListener
                            public void onEvent(MediaDrm mediaDrm2, byte[] bArr, int i, int i2, byte[] bArr2) {
                                String str = DrmSessionManager.TAG;
                                Logger.m1026d(str, " drm Event = " + i + " , extra = " + i2 + " , sessionId =  " + bArr);
                                DrmSession.this.sendRequest(i, bArr);
                            }
                        });
                    } else {
                        String str = DrmSessionManager.TAG;
                        Logger.m1025e(str, " prepare fail : not support format :" + this.drmInfo.keyFormat);
                        changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_UNSUPPORT_SCHEME);
                        return false;
                    }
                } catch (UnsupportedSchemeException e) {
                    String str2 = DrmSessionManager.TAG;
                    Logger.m1025e(str2, " prepare fail : " + e.getMessage());
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_UNSUPPORT_SCHEME);
                    return false;
                }
            }
            try {
                this.sessionId = this.mediaDrm.openSession();
                DrmSessionManager.this.native_updateSessionId(DrmSessionManager.this.mNativeInstance, this.sessionId);
                changeState(DrmSessionManager.SESSION_STATE_IDLE, DrmSessionManager.ERROR_CODE_NONE);
                sendRequest(2, this.sessionId);
                return true;
            } catch (NotProvisionedException e2) {
                String str3 = DrmSessionManager.TAG;
                Logger.m1025e(str3, " prepare NotProvisionedException : " + e2.getMessage());
                if (z) {
                    sendRequest(1, null);
                } else {
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_PROVISION_FAIL);
                }
                return false;
            } catch (Exception e3) {
                String str4 = DrmSessionManager.TAG;
                Logger.m1025e(str4, " prepare fail : " + e3.getMessage());
                changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_RESOURCE_BUSY);
                return false;
            }
        }

        public boolean release() {
            changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_RELEASED);
            this.requestHandlerThread.quit();
            MediaDrm mediaDrm = this.mediaDrm;
            if (mediaDrm == null) {
                return true;
            }
            try {
                if (this.sessionId != null) {
                    mediaDrm.closeSession(this.sessionId);
                }
            } catch (Exception e) {
                String str = DrmSessionManager.TAG;
                Logger.m1025e(str, " closeSession fail : " + e.getMessage());
            }
            try {
                this.mediaDrm.release();
            } catch (Exception e2) {
                String str2 = DrmSessionManager.TAG;
                Logger.m1025e(str2, " release fail : " + e2.getMessage());
            }
            this.mediaDrm = null;
            return true;
        }
    }

    public DrmSessionManager(long j) {
        this.mNativeInstance = 0L;
        this.mNativeInstance = j;
    }

    private void requireSessionInner(DrmInfo drmInfo) {
        if (this.drmSession == null) {
            DrmSession drmSession = new DrmSession(drmInfo);
            this.drmSession = drmSession;
            drmSession.prepare(true);
        }
    }

    @NativeUsed
    @SuppressLint({"ObsoleteSdkInt"})
    public static boolean supportDrm(String str) {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        return !"urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str) || MediaDrm.isCryptoSchemeSupported(WIDEVINE_UUID);
    }

    @NativeUsed
    public boolean isForceInsecureDecoder() {
        DrmSession drmSession = this.drmSession;
        if (drmSession != null) {
            return drmSession.isForceInsecureDecoder();
        }
        return false;
    }

    public native void native_changeState(long j, int i, int i2);

    public native byte[] native_requestKey(long j, String str, byte[] bArr);

    public native byte[] native_requestProvision(long j, String str, byte[] bArr);

    public native void native_updateSessionId(long j, byte[] bArr);

    @NativeUsed
    public synchronized void releaseSession() {
        Logger.m1026d(TAG, "releaseSession");
        if (this.drmSession != null) {
            this.drmSession.release();
            this.drmSession = null;
        }
    }

    @NativeUsed
    public synchronized void requireSession(String str, String str2, String str3, String str4) {
        String str5 = TAG;
        Logger.m1026d(str5, "requireSessionInner info = " + str2);
        DrmInfo drmInfo = new DrmInfo();
        drmInfo.licenseUrl = str4;
        drmInfo.keyFormat = str2;
        drmInfo.keyUrl = str;
        drmInfo.mime = str3;
        requireSessionInner(drmInfo);
    }
}
