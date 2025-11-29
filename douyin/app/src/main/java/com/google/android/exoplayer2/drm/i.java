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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.extractor.mp4.e;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: FrameworkMediaDrm.java */
@TargetApi(23)
/* loaded from: classes.dex */
public final class i implements g<h> {
    private static final String i = "cenc";
    private final UUID g;
    private final MediaDrm h;

    /* compiled from: FrameworkMediaDrm.java */
    /* loaded from: classes.dex */
    class a implements MediaDrm.OnEventListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.f f4597a;

        a(g.f fVar) {
            this.f4597a = fVar;
        }

        @Override // android.media.MediaDrm.OnEventListener
        public void onEvent(@NonNull MediaDrm mediaDrm, @Nullable byte[] bArr, int i, int i2, byte[] bArr2) {
            this.f4597a.a(i.this, bArr, i, i2, bArr2);
        }
    }

    /* compiled from: FrameworkMediaDrm.java */
    /* loaded from: classes.dex */
    class b implements MediaDrm.OnKeyStatusChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.AbstractC0184g f4599a;

        b(g.AbstractC0184g gVar) {
            this.f4599a = gVar;
        }

        @Override // android.media.MediaDrm.OnKeyStatusChangeListener
        public void onKeyStatusChange(@NonNull MediaDrm mediaDrm, @NonNull byte[] bArr, @NonNull List<MediaDrm.KeyStatus> list, boolean z) {
            ArrayList arrayList = new ArrayList();
            for (MediaDrm.KeyStatus keyStatus : list) {
                arrayList.add(new g.b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
            }
            this.f4599a.a(i.this, bArr, arrayList, z);
        }
    }

    @SuppressLint({"WrongConstant"})
    private i(UUID uuid) throws UnsupportedSchemeException {
        com.google.android.exoplayer2.util.a.a(uuid);
        com.google.android.exoplayer2.util.a.a(!C.i1.equals(uuid), "Use C.CLEARKEY_UUID instead");
        if (b0.f5637a < 27 && C.j1.equals(uuid)) {
            uuid = C.i1;
        }
        this.g = uuid;
        this.h = new MediaDrm(uuid);
        if (C.k1.equals(uuid) && c()) {
            this.h.setPropertyString("securityLevel", "L3");
        }
    }

    public static i a(UUID uuid) throws UnsupportedDrmException {
        try {
            return new i(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void c(byte[] bArr) {
        this.h.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void d(byte[] bArr) throws DeniedByServerException {
        this.h.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void release() {
        this.h.release();
    }

    private static boolean c() {
        return "ASUS_Z00AD".equals(b0.f5640d);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public byte[] b() throws MediaDrmException {
        return this.h.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.g
    public byte[] b(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C.j1.equals(this.g)) {
            bArr2 = com.google.android.exoplayer2.drm.a.b(bArr2);
        }
        return this.h.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void a(g.f<? super h> fVar) {
        this.h.setOnEventListener(fVar == null ? null : new a(fVar));
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void a(g.AbstractC0184g<? super h> gVar) {
        if (b0.f5637a >= 23) {
            this.h.setOnKeyStatusChangeListener(gVar == null ? null : new b(gVar), (Handler) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.g
    public byte[] b(String str) {
        return this.h.getPropertyByteArray(str);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public h b(byte[] bArr) throws MediaCryptoException {
        return new h(new MediaCrypto(this.g, bArr), b0.f5637a < 21 && C.k1.equals(this.g) && "L3".equals(a("securityLevel")));
    }

    @Override // com.google.android.exoplayer2.drm.g
    public g.d a(byte[] bArr, byte[] bArr2, String str, int i2, HashMap<String, String> hashMap) throws NotProvisionedException {
        byte[] a2;
        byte[] bArr3 = (((b0.f5637a >= 21 || !C.k1.equals(this.g)) && (!C.l1.equals(this.g) || !"Amazon".equals(b0.f5639c) || (!"AFTB".equals(b0.f5640d) && !"AFTS".equals(b0.f5640d) && !"AFTM".equals(b0.f5640d)))) || (a2 = e.a(bArr2, this.g)) == null) ? bArr2 : a2;
        if (b0.f5637a < 26 && C.j1.equals(this.g) && (n.e.equals(str) || n.q.equals(str))) {
            str = "cenc";
        }
        MediaDrm.KeyRequest keyRequest = this.h.getKeyRequest(bArr, bArr3, str, i2, hashMap);
        byte[] data = keyRequest.getData();
        if (C.j1.equals(this.g)) {
            data = com.google.android.exoplayer2.drm.a.a(data);
        }
        return new g.a(data, keyRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.g
    public g.h a() {
        MediaDrm.ProvisionRequest provisionRequest = this.h.getProvisionRequest();
        return new g.c(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.g
    public Map<String, String> a(byte[] bArr) {
        return this.h.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void a(byte[] bArr, byte[] bArr2) {
        this.h.restoreKeys(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public String a(String str) {
        return this.h.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void a(String str, String str2) {
        this.h.setPropertyString(str, str2);
    }

    @Override // com.google.android.exoplayer2.drm.g
    public void a(String str, byte[] bArr) {
        this.h.setPropertyByteArray(str, bArr);
    }
}
