package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Map;
import java.util.UUID;

@TargetApi(23)
public final class FrameworkMediaDrm implements ExoMediaDrm<FrameworkMediaCrypto> {
    private static final String CENC_SCHEME_MIME_TYPE = "cenc";
    private final MediaDrm mediaDrm;
    private final UUID uuid;

    public static FrameworkMediaDrm newInstance(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UUID uuid2) {
            throw new UnsupportedDrmException(1, uuid2);
        } catch (UUID uuid22) {
            throw new UnsupportedDrmException(2, uuid22);
        }
    }

    @SuppressLint({"WrongConstant"})
    private FrameworkMediaDrm(UUID uuid) throws UnsupportedSchemeException {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(C.COMMON_PSSH_UUID.equals(uuid) ^ 1, "Use C.CLEARKEY_UUID instead");
        if (Util.SDK_INT < 27 && C.CLEARKEY_UUID.equals(uuid)) {
            uuid = C.COMMON_PSSH_UUID;
        }
        this.uuid = uuid;
        this.mediaDrm = new MediaDrm(uuid);
        if (C.WIDEVINE_UUID.equals(uuid) != null && needsForceL3Workaround() != null) {
            this.mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    public void setOnEventListener(OnEventListener<? super FrameworkMediaCrypto> onEventListener) {
        this.mediaDrm.setOnEventListener(onEventListener == null ? null : new FrameworkMediaDrm$1(this, onEventListener));
    }

    public void setOnKeyStatusChangeListener(OnKeyStatusChangeListener<? super FrameworkMediaCrypto> onKeyStatusChangeListener) {
        if (Util.SDK_INT >= 23) {
            this.mediaDrm.setOnKeyStatusChangeListener(onKeyStatusChangeListener == null ? null : new FrameworkMediaDrm$2(this, onKeyStatusChangeListener), null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public byte[] openSession() throws MediaDrmException {
        return this.mediaDrm.openSession();
    }

    public void closeSession(byte[] bArr) {
        this.mediaDrm.closeSession(bArr);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest getKeyRequest(byte[] r8, byte[] r9, java.lang.String r10, int r11, java.util.HashMap<java.lang.String, java.lang.String> r12) throws android.media.NotProvisionedException {
        /*
        r7 = this;
        r0 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r1 = 21;
        if (r0 >= r1) goto L_0x0010;
    L_0x0006:
        r0 = com.google.android.exoplayer2.C.WIDEVINE_UUID;
        r1 = r7.uuid;
        r0 = r0.equals(r1);
        if (r0 != 0) goto L_0x0042;
    L_0x0010:
        r0 = com.google.android.exoplayer2.C.PLAYREADY_UUID;
        r1 = r7.uuid;
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x004d;
    L_0x001a:
        r0 = com.google.android.exoplayer2.util.Util.MANUFACTURER;
        r1 = "Amazon";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x004d;
    L_0x0024:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTB";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x0042;
    L_0x002e:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTS";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x0042;
    L_0x0038:
        r0 = com.google.android.exoplayer2.util.Util.MODEL;
        r1 = "AFTM";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x004d;
    L_0x0042:
        r0 = r7.uuid;
        r0 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r9, r0);
        if (r0 != 0) goto L_0x004b;
    L_0x004a:
        goto L_0x004d;
    L_0x004b:
        r3 = r0;
        goto L_0x004e;
    L_0x004d:
        r3 = r9;
    L_0x004e:
        r9 = com.google.android.exoplayer2.util.Util.SDK_INT;
        r0 = 26;
        if (r9 >= r0) goto L_0x0070;
    L_0x0054:
        r9 = com.google.android.exoplayer2.C.CLEARKEY_UUID;
        r0 = r7.uuid;
        r9 = r9.equals(r0);
        if (r9 == 0) goto L_0x0070;
    L_0x005e:
        r9 = "video/mp4";
        r9 = r9.equals(r10);
        if (r9 != 0) goto L_0x006e;
    L_0x0066:
        r9 = "audio/mp4";
        r9 = r9.equals(r10);
        if (r9 == 0) goto L_0x0070;
    L_0x006e:
        r10 = "cenc";
    L_0x0070:
        r4 = r10;
        r1 = r7.mediaDrm;
        r2 = r8;
        r5 = r11;
        r6 = r12;
        r8 = r1.getKeyRequest(r2, r3, r4, r5, r6);
        r9 = r8.getData();
        r10 = com.google.android.exoplayer2.C.CLEARKEY_UUID;
        r11 = r7.uuid;
        r10 = r10.equals(r11);
        if (r10 == 0) goto L_0x008c;
    L_0x0088:
        r9 = com.google.android.exoplayer2.drm.ClearKeyUtil.adjustRequestData(r9);
    L_0x008c:
        r10 = new com.google.android.exoplayer2.drm.ExoMediaDrm$DefaultKeyRequest;
        r8 = r8.getDefaultUrl();
        r10.<init>(r9, r8);
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.FrameworkMediaDrm.getKeyRequest(byte[], byte[], java.lang.String, int, java.util.HashMap):com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest");
    }

    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C.CLEARKEY_UUID.equals(this.uuid)) {
            bArr2 = ClearKeyUtil.adjustResponseData(bArr2);
        }
        return this.mediaDrm.provideKeyResponse(bArr, bArr2);
    }

    public ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new ExoMediaDrm$DefaultProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.mediaDrm.provideProvisionResponse(bArr);
    }

    public Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.mediaDrm.queryKeyStatus(bArr);
    }

    public void release() {
        this.mediaDrm.release();
    }

    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.mediaDrm.restoreKeys(bArr, bArr2);
    }

    public String getPropertyString(String str) {
        return this.mediaDrm.getPropertyString(str);
    }

    public byte[] getPropertyByteArray(String str) {
        return this.mediaDrm.getPropertyByteArray(str);
    }

    public void setPropertyString(String str, String str2) {
        this.mediaDrm.setPropertyString(str, str2);
    }

    public void setPropertyByteArray(String str, byte[] bArr) {
        this.mediaDrm.setPropertyByteArray(str, bArr);
    }

    public FrameworkMediaCrypto createMediaCrypto(byte[] bArr) throws MediaCryptoException {
        boolean z;
        if (Util.SDK_INT < 21 && C.WIDEVINE_UUID.equals(this.uuid)) {
            if ("L3".equals(getPropertyString("securityLevel"))) {
                z = true;
                return new FrameworkMediaCrypto(new MediaCrypto(this.uuid, bArr), z);
            }
        }
        z = false;
        return new FrameworkMediaCrypto(new MediaCrypto(this.uuid, bArr), z);
    }

    private static boolean needsForceL3Workaround() {
        return "ASUS_Z00AD".equals(Util.MODEL);
    }
}
