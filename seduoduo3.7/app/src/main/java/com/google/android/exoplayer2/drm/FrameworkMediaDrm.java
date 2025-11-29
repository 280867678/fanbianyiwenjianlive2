package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.drm.FrameworkMediaDrm;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p013c.p017b.p018a.p019a.p023d.C0866n;

/* loaded from: classes.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm {

    /* renamed from: a */
    public static final ExoMediaDrm.Provider f14984a = C0866n.f6749a;

    /* renamed from: b */
    public final UUID f14985b;

    /* renamed from: c */
    public final MediaDrm f14986c;

    /* renamed from: d */
    public int f14987d = 1;

    public FrameworkMediaDrm(UUID uuid) throws UnsupportedSchemeException {
        Assertions.m25717a(uuid);
        Assertions.m25713a(!C2980C.f13729b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f14985b = uuid;
        this.f14986c = new MediaDrm(m29446a(uuid));
        if (C2980C.f13731d.equals(uuid) && m29429e()) {
            m29450a(this.f14986c);
        }
    }

    /* renamed from: c */
    public static FrameworkMediaDrm m29433c(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    /* renamed from: e */
    public static boolean m29429e() {
        return "ASUS_Z00AD".equals(Util.f19580d);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo29449a(@Nullable final ExoMediaDrm.OnEventListener onEventListener) {
        this.f14986c.setOnEventListener(onEventListener == null ? null : new MediaDrm.OnEventListener() { // from class: c.b.a.a.d.o
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                FrameworkMediaDrm.this.m29448a(onEventListener, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: d */
    public byte[] mo29431d() throws MediaDrmException {
        return this.f14986c.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public synchronized void release() {
        int i = this.f14987d - 1;
        this.f14987d = i;
        if (i == 0) {
            this.f14986c.release();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ ExoMediaDrm m29438b(UUID uuid) {
        try {
            return m29433c(uuid);
        } catch (UnsupportedDrmException unused) {
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 53);
            sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(valueOf);
            sb.append(".");
            Log.m25596b("FrameworkMediaDrm", sb.toString());
            return new DummyExoMediaDrm();
        }
    }

    /* renamed from: e */
    public static byte[] m29428e(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int m = parsableByteArray.m25491m();
        short o = parsableByteArray.m25489o();
        short o2 = parsableByteArray.m25489o();
        if (o == 1 && o2 == 1) {
            String a = parsableByteArray.m25513a(parsableByteArray.m25489o(), Charsets.f24392e);
            if (a.contains("<LA_URL>")) {
                return bArr;
            }
            int indexOf = a.indexOf("</DATA>");
            if (indexOf == -1) {
                Log.m25592d("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
            }
            String substring = a.substring(0, indexOf);
            String substring2 = a.substring(indexOf);
            StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 26 + String.valueOf(substring2).length());
            sb.append(substring);
            sb.append("<LA_URL>https://x</LA_URL>");
            sb.append(substring2);
            String sb2 = sb.toString();
            int i = m + 52;
            ByteBuffer allocate = ByteBuffer.allocate(i);
            allocate.order(ByteOrder.LITTLE_ENDIAN);
            allocate.putInt(i);
            allocate.putShort(o);
            allocate.putShort(o2);
            allocate.putShort((short) (sb2.length() * 2));
            allocate.put(sb2.getBytes(Charsets.f24392e));
            return allocate.array();
        }
        Log.m25593c("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
        return bArr;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: d */
    public void mo29430d(byte[] bArr) {
        this.f14986c.closeSession(bArr);
    }

    /* renamed from: a */
    public /* synthetic */ void m29448a(ExoMediaDrm.OnEventListener onEventListener, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        onEventListener.mo29455a(this, bArr, i, i2, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public ExoMediaDrm.ProvisionRequest mo29434c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f14986c.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public ExoMediaDrm.KeyRequest mo29441a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> hashMap) throws NotProvisionedException {
        String str;
        byte[] bArr2;
        DrmInitData.SchemeData schemeData = null;
        if (list != null) {
            schemeData = m29444a(this.f14985b, list);
            UUID uuid = this.f14985b;
            byte[] bArr3 = schemeData.f14964e;
            Assertions.m25717a(bArr3);
            bArr2 = m29437b(uuid, bArr3);
            str = m29445a(this.f14985b, schemeData.f14963d);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f14986c.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] a = m29443a(this.f14985b, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeData != null && !TextUtils.isEmpty(schemeData.f14962c)) {
            defaultUrl = schemeData.f14962c;
        }
        return new ExoMediaDrm.KeyRequest(a, defaultUrl, Util.f19577a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    @Nullable
    /* renamed from: b */
    public byte[] mo29435b(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C2980C.f13730c.equals(this.f14985b)) {
            bArr2 = ClearKeyUtil.m29562b(bArr2);
        }
        return this.f14986c.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: c */
    public void mo29432c(byte[] bArr) throws DeniedByServerException {
        this.f14986c.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public FrameworkMediaCrypto mo29436b(byte[] bArr) throws MediaCryptoException {
        return new FrameworkMediaCrypto(m29446a(this.f14985b), bArr, Util.f19577a < 21 && C2980C.f13731d.equals(this.f14985b) && "L3".equals(m29447a("securityLevel")));
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: b */
    public Class<FrameworkMediaCrypto> mo29439b() {
        return FrameworkMediaCrypto.class;
    }

    /* renamed from: b */
    public static byte[] m29437b(UUID uuid, byte[] bArr) {
        byte[] a;
        if (C2980C.f13732e.equals(uuid)) {
            byte[] a2 = PsshAtomUtil.m29000a(bArr, uuid);
            if (a2 != null) {
                bArr = a2;
            }
            bArr = PsshAtomUtil.m29003a(C2980C.f13732e, m29428e(bArr));
        }
        return (((Util.f19577a >= 23 || !C2980C.f13731d.equals(uuid)) && (!C2980C.f13732e.equals(uuid) || !"Amazon".equals(Util.f19579c) || (!"AFTB".equals(Util.f19580d) && !"AFTS".equals(Util.f19580d) && !"AFTM".equals(Util.f19580d) && !"AFTT".equals(Util.f19580d)))) || (a = PsshAtomUtil.m29000a(bArr, uuid)) == null) ? bArr : a;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public Map<String, String> mo29442a(byte[] bArr) {
        return this.f14986c.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public synchronized void mo29451a() {
        Assertions.m25710b(this.f14987d > 0);
        this.f14987d++;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* renamed from: a */
    public void mo29440a(byte[] bArr, byte[] bArr2) {
        this.f14986c.restoreKeys(bArr, bArr2);
    }

    /* renamed from: a */
    public String m29447a(String str) {
        return this.f14986c.getPropertyString(str);
    }

    /* renamed from: a */
    public static DrmInitData.SchemeData m29444a(UUID uuid, List<DrmInitData.SchemeData> list) {
        boolean z;
        if (!C2980C.f13731d.equals(uuid)) {
            return list.get(0);
        }
        if (Util.f19577a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                DrmInitData.SchemeData schemeData2 = list.get(i2);
                byte[] bArr = schemeData2.f14964e;
                Assertions.m25717a(bArr);
                byte[] bArr2 = bArr;
                if (!Util.m25334a((Object) schemeData2.f14963d, (Object) schemeData.f14963d) || !Util.m25334a((Object) schemeData2.f14962c, (Object) schemeData.f14962c) || !PsshAtomUtil.m29001a(bArr2)) {
                    z = false;
                    break;
                }
                i += bArr2.length;
            }
            z = true;
            if (z) {
                byte[] bArr3 = new byte[i];
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    byte[] bArr4 = list.get(i4).f14964e;
                    Assertions.m25717a(bArr4);
                    byte[] bArr5 = bArr4;
                    int length = bArr5.length;
                    System.arraycopy(bArr5, 0, bArr3, i3, length);
                    i3 += length;
                }
                return schemeData.m29484a(bArr3);
            }
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            DrmInitData.SchemeData schemeData3 = list.get(i5);
            byte[] bArr6 = schemeData3.f14964e;
            Assertions.m25717a(bArr6);
            int d = PsshAtomUtil.m28997d(bArr6);
            if (Util.f19577a < 23 && d == 0) {
                return schemeData3;
            }
            if (Util.f19577a >= 23 && d == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    /* renamed from: a */
    public static UUID m29446a(UUID uuid) {
        return (Util.f19577a >= 27 || !C2980C.f13730c.equals(uuid)) ? uuid : C2980C.f13729b;
    }

    /* renamed from: a */
    public static String m29445a(UUID uuid, String str) {
        return (Util.f19577a >= 26 || !C2980C.f13730c.equals(uuid) || (!"video/mp4".equals(str) && !"audio/mp4".equals(str))) ? str : "cenc";
    }

    /* renamed from: a */
    public static byte[] m29443a(UUID uuid, byte[] bArr) {
        return C2980C.f13730c.equals(uuid) ? ClearKeyUtil.m29564a(bArr) : bArr;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public static void m29450a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }
}
