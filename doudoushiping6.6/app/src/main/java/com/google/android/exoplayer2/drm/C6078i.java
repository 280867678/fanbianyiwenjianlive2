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
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.AbstractC6068g;
import com.google.android.exoplayer2.extractor.mp4.C6225g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@TargetApi(23)
/* renamed from: com.google.android.exoplayer2.drm.i */
/* loaded from: classes4.dex */
public final class C6078i implements AbstractC6068g<C6077h> {

    /* renamed from: g */
    private static final String f17947g = "cenc";

    /* renamed from: h */
    private final UUID f17948h;

    /* renamed from: i */
    private final MediaDrm f17949i;

    /* renamed from: a */
    public static C6078i m50656a(UUID uuid) throws UnsupportedDrmException {
        try {
            return new C6078i(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    @SuppressLint({"WrongConstant"})
    private C6078i(UUID uuid) throws UnsupportedSchemeException {
        C6808a.m47828a(uuid);
        C6808a.m47823a(!C6011c.f17757bi.equals(uuid), "Use C.CLEARKEY_UUID instead");
        if (C6812ad.f22479a < 27 && C6011c.f17758bj.equals(uuid)) {
            uuid = C6011c.f17757bi;
        }
        this.f17948h = uuid;
        this.f17949i = new MediaDrm(uuid);
        if (C6011c.f17759bk.equals(uuid) && m50646d()) {
            this.f17949i.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    public void setOnEventListener(final AbstractC6068g.AbstractC6074f<? super C6077h> fVar) {
        this.f17949i.setOnEventListener(fVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.i.1
            @Override // android.media.MediaDrm.OnEventListener
            public void onEvent(@AbstractC0208af MediaDrm mediaDrm, @AbstractC0209ag byte[] bArr, int i, int i2, byte[] bArr2) {
                fVar.mo50666a(C6078i.this, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    public void setOnKeyStatusChangeListener(final AbstractC6068g.AbstractC6075g<? super C6077h> gVar) {
        if (C6812ad.f22479a >= 23) {
            this.f17949i.setOnKeyStatusChangeListener(gVar == null ? null : new MediaDrm.OnKeyStatusChangeListener() { // from class: com.google.android.exoplayer2.drm.i.2
                @Override // android.media.MediaDrm.OnKeyStatusChangeListener
                public void onKeyStatusChange(@AbstractC0208af MediaDrm mediaDrm, @AbstractC0208af byte[] bArr, @AbstractC0208af List<MediaDrm.KeyStatus> list, boolean z) {
                    ArrayList arrayList = new ArrayList();
                    for (MediaDrm.KeyStatus keyStatus : list) {
                        arrayList.add(new AbstractC6068g.C6070b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
                    }
                    gVar.m50665a(C6078i.this, bArr, arrayList, z);
                }
            }, (Handler) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public byte[] mo50660a() throws MediaDrmException {
        return this.f17949i.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public void mo50655a(byte[] bArr) {
        this.f17949i.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public AbstractC6068g.AbstractC6072d mo50653a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException {
        byte[] a;
        byte[] bArr3 = (((C6812ad.f22479a >= 21 || !C6011c.f17759bk.equals(this.f17948h)) && (!C6011c.f17760bl.equals(this.f17948h) || !"Amazon".equals(C6812ad.f22481c) || (!"AFTB".equals(C6812ad.f22482d) && !"AFTS".equals(C6812ad.f22482d) && !"AFTM".equals(C6812ad.f22482d)))) || (a = C6225g.m50170a(bArr2, this.f17948h)) == null) ? bArr2 : a;
        if (C6812ad.f22479a < 26 && C6011c.f17758bj.equals(this.f17948h) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) {
            str = "cenc";
        }
        MediaDrm.KeyRequest keyRequest = this.f17949i.getKeyRequest(bArr, bArr3, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (C6011c.f17758bj.equals(this.f17948h)) {
            data = C6053a.m50715a(data);
        }
        return new AbstractC6068g.C6069a(data, keyRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public byte[] mo50654a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C6011c.f17758bj.equals(this.f17948h)) {
            bArr2 = C6053a.m50713b(bArr2);
        }
        return this.f17949i.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: b */
    public AbstractC6068g.AbstractC6076h mo50652b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f17949i.getProvisionRequest();
        return new AbstractC6068g.C6071c(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: b */
    public void mo50650b(byte[] bArr) throws DeniedByServerException {
        this.f17949i.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: c */
    public Map<String, String> mo50647c(byte[] bArr) {
        return this.f17949i.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: c */
    public void mo50648c() {
        this.f17949i.release();
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: b */
    public void mo50649b(byte[] bArr, byte[] bArr2) {
        this.f17949i.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public String mo50659a(String str) {
        return this.f17949i.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: b */
    public byte[] mo50651b(String str) {
        return this.f17949i.getPropertyByteArray(str);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public void mo50658a(String str, String str2) {
        this.f17949i.setPropertyString(str, str2);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6068g
    /* renamed from: a */
    public void mo50657a(String str, byte[] bArr) {
        this.f17949i.setPropertyByteArray(str, bArr);
    }

    /* renamed from: e */
    public C6077h mo50645d(byte[] bArr) throws MediaCryptoException {
        return new C6077h(new MediaCrypto(this.f17948h, bArr), C6812ad.f22479a < 21 && C6011c.f17759bk.equals(this.f17948h) && "L3".equals(mo50659a("securityLevel")));
    }

    /* renamed from: d */
    private static boolean m50646d() {
        return "ASUS_Z00AD".equals(C6812ad.f22482d);
    }
}
