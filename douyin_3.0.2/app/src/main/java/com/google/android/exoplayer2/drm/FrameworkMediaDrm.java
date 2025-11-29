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
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final String f13803g = "cenc";

    /* renamed from: h */
    private final UUID f13804h;

    /* renamed from: i */
    private final MediaDrm f13805i;

    /* renamed from: a */
    public static FrameworkMediaDrm m23291a(UUID uuid) throws UnsupportedDrmException {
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
        Assertions.m20406a(uuid);
        Assertions.m20401a(!C2061C.f13125bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        if (C2493ab.f18334a < 27 && C2061C.f13126bj.equals(uuid)) {
            uuid = C2061C.f13125bi;
        }
        this.f13804h = uuid;
        this.f13805i = new MediaDrm(uuid);
        if (C2061C.f13127bk.equals(uuid) && m23281d()) {
            this.f13805i.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo23296a(final ExoMediaDrm.AbstractC2135f<? super FrameworkMediaCrypto> fVar) {
        this.f13805i.setOnEventListener(fVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.i.1
            @Override // android.media.MediaDrm.OnEventListener
            public void onEvent(@NonNull MediaDrm mediaDrm, @Nullable byte[] bArr, int i, int i2, byte[] bArr2) {
                fVar.mo23303a(FrameworkMediaDrm.this, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo23295a(final ExoMediaDrm.AbstractC2136g<? super FrameworkMediaCrypto> gVar) {
        if (C2493ab.f18334a >= 23) {
            this.f13805i.setOnKeyStatusChangeListener(gVar == null ? null : new MediaDrm.OnKeyStatusChangeListener() { // from class: com.google.android.exoplayer2.drm.i.2
                @Override // android.media.MediaDrm.OnKeyStatusChangeListener
                public void onKeyStatusChange(@NonNull MediaDrm mediaDrm, @NonNull byte[] bArr, @NonNull List<MediaDrm.KeyStatus> list, boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (MediaDrm.KeyStatus keyStatus : list) {
                        arrayList.add(new ExoMediaDrm.C2131b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
                    }
                    gVar.m23302a(FrameworkMediaDrm.this, bArr, arrayList, z);
                }
            }, (Handler) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public byte[] mo23297a() throws MediaDrmException {
        return this.f13805i.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo23290a(byte[] bArr) {
        this.f13805i.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public ExoMediaDrm.AbstractC2133d mo23288a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException {
        byte[] a;
        MediaDrm.KeyRequest keyRequest = this.f13805i.getKeyRequest(bArr, (((C2493ab.f18334a >= 21 || !C2061C.f13127bk.equals(this.f13804h)) && (!C2061C.f13128bl.equals(this.f13804h) || !"Amazon".equals(C2493ab.f18336c) || (!"AFTB".equals(C2493ab.f18337d) && !"AFTS".equals(C2493ab.f18337d) && !"AFTM".equals(C2493ab.f18337d)))) || (a = PsshAtomUtil.m22915a(bArr2, this.f13804h)) == null) ? bArr2 : a, (C2493ab.f18334a >= 26 || !C2061C.f13126bj.equals(this.f13804h) || (!MimeTypes.f18431e.equals(str) && !MimeTypes.f18443q.equals(str))) ? str : "cenc", i, hashMap);
        byte[] data = keyRequest.getData();
        if (C2061C.f13126bj.equals(this.f13804h)) {
            data = ClearKeyUtil.m23352a(data);
        }
        return new ExoMediaDrm.C2130a(data, keyRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public byte[] mo23289a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C2061C.f13126bj.equals(this.f13804h)) {
            bArr2 = ClearKeyUtil.m23350b(bArr2);
        }
        return this.f13805i.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public ExoMediaDrm.AbstractC2137h mo23287b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f13805i.getProvisionRequest();
        return new ExoMediaDrm.C2132c(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public void mo23285b(byte[] bArr) throws DeniedByServerException {
        this.f13805i.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public Map<String, String> mo23282c(byte[] bArr) {
        return this.f13805i.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public void mo23283c() {
        this.f13805i.release();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public void mo23284b(byte[] bArr, byte[] bArr2) {
        this.f13805i.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public String mo23294a(String str) {
        return this.f13805i.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public byte[] mo23286b(String str) {
        return this.f13805i.getPropertyByteArray(str);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo23293a(String str, String str2) {
        this.f13805i.setPropertyString(str, str2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo23292a(String str, byte[] bArr) {
        this.f13805i.setPropertyByteArray(str, bArr);
    }

    /* renamed from: e */
    public FrameworkMediaCrypto mo23280d(byte[] bArr) throws MediaCryptoException {
        return new FrameworkMediaCrypto(new MediaCrypto(this.f13804h, bArr), C2493ab.f18334a < 21 && C2061C.f13127bk.equals(this.f13804h) && "L3".equals(mo23294a("securityLevel")));
    }

    /* renamed from: d */
    private static boolean m23281d() {
        return "ASUS_Z00AD".equals(C2493ab.f18337d);
    }
}
