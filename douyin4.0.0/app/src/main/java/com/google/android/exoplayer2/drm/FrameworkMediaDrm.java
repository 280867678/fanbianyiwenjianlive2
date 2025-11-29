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
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@TargetApi(23)
/* renamed from: com.google.android.exoplayer2.drm.i */
/* loaded from: classes.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm<FrameworkMediaCrypto> {

    /* renamed from: g */
    private static final String f15829g = "cenc";

    /* renamed from: h */
    private final UUID f15830h;

    /* renamed from: i */
    private final MediaDrm f15831i;

    /* renamed from: a */
    public static FrameworkMediaDrm m25876a(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    @SuppressLint({"WrongConstant"})
    private FrameworkMediaDrm(UUID uuid) throws UnsupportedSchemeException {
        Assertions.m22991a(uuid);
        Assertions.m22986a(!C2423C.f15151bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        if (C2855ab.f20360a < 27 && C2423C.f15152bj.equals(uuid)) {
            uuid = C2423C.f15151bi;
        }
        this.f15830h = uuid;
        this.f15831i = new MediaDrm(uuid);
        if (C2423C.f15153bk.equals(uuid) && m25866d()) {
            this.f15831i.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo25881a(final ExoMediaDrm.AbstractC2497f<? super FrameworkMediaCrypto> fVar) {
        this.f15831i.setOnEventListener(fVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.i.1
            @Override // android.media.MediaDrm.OnEventListener
            public void onEvent(@NonNull MediaDrm mediaDrm, @Nullable byte[] bArr, int i, int i2, byte[] bArr2) {
                fVar.mo25888a(FrameworkMediaDrm.this, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo25880a(final ExoMediaDrm.AbstractC2498g<? super FrameworkMediaCrypto> gVar) {
        if (C2855ab.f20360a >= 23) {
            this.f15831i.setOnKeyStatusChangeListener(gVar == null ? null : new MediaDrm.OnKeyStatusChangeListener() { // from class: com.google.android.exoplayer2.drm.i.2
                @Override // android.media.MediaDrm.OnKeyStatusChangeListener
                public void onKeyStatusChange(@NonNull MediaDrm mediaDrm, @NonNull byte[] bArr, @NonNull List<MediaDrm.KeyStatus> list, boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (MediaDrm.KeyStatus keyStatus : list) {
                        arrayList.add(new ExoMediaDrm.C2493b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
                    }
                    gVar.m25887a(FrameworkMediaDrm.this, bArr, arrayList, z);
                }
            }, (Handler) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public byte[] mo25882a() throws MediaDrmException {
        return this.f15831i.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo25875a(byte[] bArr) {
        this.f15831i.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public ExoMediaDrm.AbstractC2495d mo25873a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException {
        byte[] a;
        MediaDrm.KeyRequest keyRequest = this.f15831i.getKeyRequest(bArr, (((C2855ab.f20360a >= 21 || !C2423C.f15153bk.equals(this.f15830h)) && (!C2423C.f15154bl.equals(this.f15830h) || !"Amazon".equals(C2855ab.f20362c) || (!"AFTB".equals(C2855ab.f20363d) && !"AFTS".equals(C2855ab.f20363d) && !"AFTM".equals(C2855ab.f20363d)))) || (a = PsshAtomUtil.m25500a(bArr2, this.f15830h)) == null) ? bArr2 : a, (C2855ab.f20360a >= 26 || !C2423C.f15152bj.equals(this.f15830h) || (!MimeTypes.f20457e.equals(str) && !MimeTypes.f20469q.equals(str))) ? str : "cenc", i, hashMap);
        byte[] data = keyRequest.getData();
        if (C2423C.f15152bj.equals(this.f15830h)) {
            data = ClearKeyUtil.m25937a(data);
        }
        return new ExoMediaDrm.C2492a(data, keyRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public byte[] mo25874a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C2423C.f15152bj.equals(this.f15830h)) {
            bArr2 = ClearKeyUtil.m25935b(bArr2);
        }
        return this.f15831i.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public ExoMediaDrm.AbstractC2499h mo25872b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f15831i.getProvisionRequest();
        return new ExoMediaDrm.C2494c(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public void mo25870b(byte[] bArr) throws DeniedByServerException {
        this.f15831i.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public Map<String, String> mo25867c(byte[] bArr) {
        return this.f15831i.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public void mo25868c() {
        this.f15831i.release();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public void mo25869b(byte[] bArr, byte[] bArr2) {
        this.f15831i.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public String mo25879a(String str) {
        return this.f15831i.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public byte[] mo25871b(String str) {
        return this.f15831i.getPropertyByteArray(str);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo25878a(String str, String str2) {
        this.f15831i.setPropertyString(str, str2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo25877a(String str, byte[] bArr) {
        this.f15831i.setPropertyByteArray(str, bArr);
    }

    /* renamed from: e */
    public FrameworkMediaCrypto mo25865d(byte[] bArr) throws MediaCryptoException {
        return new FrameworkMediaCrypto(new MediaCrypto(this.f15830h, bArr), C2855ab.f20360a < 21 && C2423C.f15153bk.equals(this.f15830h) && "L3".equals(mo25879a("securityLevel")));
    }

    /* renamed from: d */
    private static boolean m25866d() {
        return "ASUS_Z00AD".equals(C2855ab.f20363d);
    }
}
