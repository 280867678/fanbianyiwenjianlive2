package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData.SchemeData;
import com.google.android.exoplayer2.drm.DrmSession.DrmSessionException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@TargetApi(18)
class DefaultDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {
    private static final int MAX_LICENSE_DURATION_TO_RENEW = 60;
    private static final int MSG_KEYS = 1;
    private static final int MSG_PROVISION = 0;
    private static final String TAG = "DefaultDrmSession";
    final MediaDrmCallback callback;
    private Object currentKeyRequest;
    private Object currentProvisionRequest;
    private final DefaultDrmSessionEventListener$EventDispatcher eventDispatcher;
    private final int initialDrmRequestRetryCount;
    private DrmSessionException lastException;
    private T mediaCrypto;
    private final ExoMediaDrm<T> mediaDrm;
    private final int mode;
    private byte[] offlineLicenseKeySetId;
    private int openCount;
    private final HashMap<String, String> optionalKeyRequestParameters;
    private DefaultDrmSession$PostRequestHandler postRequestHandler;
    final DefaultDrmSession$PostResponseHandler postResponseHandler;
    private final DefaultDrmSession$ProvisioningManager<T> provisioningManager;
    private HandlerThread requestHandlerThread;
    private final SchemeData schemeData;
    private byte[] sessionId;
    private int state;
    final UUID uuid;

    public DefaultDrmSession(UUID uuid, ExoMediaDrm<T> exoMediaDrm, DefaultDrmSession$ProvisioningManager<T> defaultDrmSession$ProvisioningManager, @Nullable SchemeData schemeData, int i, @Nullable byte[] bArr, HashMap<String, String> hashMap, MediaDrmCallback mediaDrmCallback, Looper looper, DefaultDrmSessionEventListener$EventDispatcher defaultDrmSessionEventListener$EventDispatcher, int i2) {
        this.uuid = uuid;
        this.provisioningManager = defaultDrmSession$ProvisioningManager;
        this.mediaDrm = exoMediaDrm;
        this.mode = i;
        this.offlineLicenseKeySetId = bArr;
        if (bArr != null) {
            schemeData = null;
        }
        this.schemeData = schemeData;
        this.optionalKeyRequestParameters = hashMap;
        this.callback = mediaDrmCallback;
        this.initialDrmRequestRetryCount = i2;
        this.eventDispatcher = defaultDrmSessionEventListener$EventDispatcher;
        this.state = 2;
        this.postResponseHandler = new DefaultDrmSession$PostResponseHandler(this, looper);
        this.requestHandlerThread = new HandlerThread("DrmRequestHandler");
        this.requestHandlerThread.start();
        this.postRequestHandler = new DefaultDrmSession$PostRequestHandler(this, this.requestHandlerThread.getLooper());
    }

    public void acquire() {
        int i = this.openCount + 1;
        this.openCount = i;
        if (i == 1 && this.state != 1 && openInternal(true)) {
            doLicense(true);
        }
    }

    public boolean release() {
        int i = this.openCount - 1;
        this.openCount = i;
        if (i != 0) {
            return false;
        }
        this.state = 0;
        this.postResponseHandler.removeCallbacksAndMessages(null);
        this.postRequestHandler.removeCallbacksAndMessages(null);
        this.postRequestHandler = null;
        this.requestHandlerThread.quit();
        this.requestHandlerThread = null;
        this.mediaCrypto = null;
        this.lastException = null;
        this.currentKeyRequest = null;
        this.currentProvisionRequest = null;
        byte[] bArr = this.sessionId;
        if (bArr != null) {
            this.mediaDrm.closeSession(bArr);
            this.sessionId = null;
        }
        return true;
    }

    public boolean hasInitData(byte[] bArr) {
        SchemeData schemeData = this.schemeData;
        return Arrays.equals(schemeData != null ? schemeData.data : null, bArr);
    }

    public boolean hasSessionId(byte[] bArr) {
        return Arrays.equals(this.sessionId, bArr);
    }

    public void onMediaDrmEvent(int i) {
        if (isOpen()) {
            if (i == 1) {
                this.state = 3;
                this.provisioningManager.provisionRequired(this);
            } else if (i == 2) {
                doLicense(0);
            } else if (i == 3) {
                onKeysExpired();
            }
        }
    }

    public void provision() {
        this.currentProvisionRequest = this.mediaDrm.getProvisionRequest();
        this.postRequestHandler.post(0, this.currentProvisionRequest, true);
    }

    public void onProvisionCompleted() {
        if (openInternal(false)) {
            doLicense(true);
        }
    }

    public void onProvisionError(Exception exception) {
        onError(exception);
    }

    public final int getState() {
        return this.state;
    }

    public final DrmSessionException getError() {
        return this.state == 1 ? this.lastException : null;
    }

    public final T getMediaCrypto() {
        return this.mediaCrypto;
    }

    public Map<String, String> queryKeyStatus() {
        byte[] bArr = this.sessionId;
        return bArr == null ? null : this.mediaDrm.queryKeyStatus(bArr);
    }

    public byte[] getOfflineLicenseKeySetId() {
        return this.offlineLicenseKeySetId;
    }

    private boolean openInternal(boolean z) {
        if (isOpen()) {
            return true;
        }
        try {
            this.sessionId = this.mediaDrm.openSession();
            this.mediaCrypto = this.mediaDrm.createMediaCrypto(this.sessionId);
            this.state = 3;
            return true;
        } catch (Exception e) {
            if (z) {
                this.provisioningManager.provisionRequired(this);
            } else {
                onError(e);
            }
            return false;
        } catch (boolean z2) {
            onError(z2);
            return false;
        }
    }

    private void onProvisionResponse(Object obj, Object obj2) {
        if (obj == this.currentProvisionRequest) {
            if (this.state == 2 || isOpen() != null) {
                this.currentProvisionRequest = null;
                if ((obj2 instanceof Exception) != null) {
                    this.provisioningManager.onProvisionError((Exception) obj2);
                    return;
                }
                try {
                    this.mediaDrm.provideProvisionResponse((byte[]) obj2);
                    this.provisioningManager.onProvisionCompleted();
                } catch (Object obj3) {
                    this.provisioningManager.onProvisionError(obj3);
                }
            }
        }
    }

    private void doLicense(boolean z) {
        int i = this.mode;
        if (i == 0 || i == 1) {
            if (this.offlineLicenseKeySetId == null) {
                postKeyRequest(1, z);
            } else if (this.state == 4 || restoreKeys()) {
                long licenseDurationRemainingSec = getLicenseDurationRemainingSec();
                if (this.mode == 0 && licenseDurationRemainingSec <= 60) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Offline license has expired or will expire soon. Remaining seconds: ");
                    stringBuilder.append(licenseDurationRemainingSec);
                    Log.d(TAG, stringBuilder.toString());
                    postKeyRequest(2, z);
                } else if (licenseDurationRemainingSec <= 0) {
                    onError(new KeysExpiredException());
                } else {
                    this.state = 4;
                    this.eventDispatcher.drmKeysRestored();
                }
            }
        } else if (i != 2) {
            if (i == 3) {
                if (restoreKeys()) {
                    postKeyRequest(3, z);
                }
            }
        } else if (this.offlineLicenseKeySetId == null) {
            postKeyRequest(2, z);
        } else if (restoreKeys()) {
            postKeyRequest(2, z);
        }
    }

    private boolean restoreKeys() {
        try {
            this.mediaDrm.restoreKeys(this.sessionId, this.offlineLicenseKeySetId);
            return true;
        } catch (Throwable e) {
            Log.e(TAG, "Error trying to restore Widevine keys.", e);
            onError(e);
            return false;
        }
    }

    private long getLicenseDurationRemainingSec() {
        if (!C.WIDEVINE_UUID.equals(this.uuid)) {
            return Long.MAX_VALUE;
        }
        Pair licenseDurationRemainingSec = WidevineUtil.getLicenseDurationRemainingSec(this);
        return Math.min(((Long) licenseDurationRemainingSec.first).longValue(), ((Long) licenseDurationRemainingSec.second).longValue());
    }

    private void postKeyRequest(int i, boolean z) {
        Object obj;
        String str;
        byte[] bArr;
        byte[] bArr2 = i == 3 ? this.offlineLicenseKeySetId : this.sessionId;
        SchemeData schemeData = this.schemeData;
        if (schemeData != null) {
            byte[] bArr3 = schemeData.data;
            String str2 = schemeData.mimeType;
            obj = schemeData.licenseServerUrl;
            str = str2;
            bArr = bArr3;
        } else {
            obj = null;
            bArr = obj;
            str = bArr;
        }
        try {
            this.currentKeyRequest = Pair.create(this.mediaDrm.getKeyRequest(bArr2, bArr, str, i, this.optionalKeyRequestParameters), obj);
            this.postRequestHandler.post(1, this.currentKeyRequest, z);
        } catch (int i2) {
            onKeysError(i2);
        }
    }

    private void onKeyResponse(Object obj, Object obj2) {
        if (obj == this.currentKeyRequest) {
            if (isOpen() != null) {
                this.currentKeyRequest = null;
                if ((obj2 instanceof Exception) != null) {
                    onKeysError((Exception) obj2);
                    return;
                }
                try {
                    byte[] bArr = (byte[]) obj2;
                    if (this.mode == 3) {
                        this.mediaDrm.provideKeyResponse(this.offlineLicenseKeySetId, bArr);
                        this.eventDispatcher.drmKeysRemoved();
                    } else {
                        obj = this.mediaDrm.provideKeyResponse(this.sessionId, bArr);
                        if (!((this.mode != 2 && (this.mode != null || this.offlineLicenseKeySetId == null)) || obj == null || obj.length == null)) {
                            this.offlineLicenseKeySetId = obj;
                        }
                        this.state = 4;
                        this.eventDispatcher.drmKeysLoaded();
                    }
                } catch (Object obj3) {
                    onKeysError(obj3);
                }
            }
        }
    }

    private void onKeysExpired() {
        if (this.state == 4) {
            this.state = 3;
            onError(new KeysExpiredException());
        }
    }

    private void onKeysError(Exception exception) {
        if (exception instanceof NotProvisionedException) {
            this.provisioningManager.provisionRequired(this);
        } else {
            onError(exception);
        }
    }

    private void onError(Exception exception) {
        this.lastException = new DrmSessionException(exception);
        this.eventDispatcher.drmSessionManagerError(exception);
        if (this.state != 4) {
            this.state = 1;
        }
    }

    private boolean isOpen() {
        int i = this.state;
        if (i != 3) {
            if (i != 4) {
                return false;
            }
        }
        return true;
    }
}
