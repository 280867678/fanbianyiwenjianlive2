package p063c.p118i.p119a.p120a.p126g2;

import android.annotation.SuppressLint;
import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1953l;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.C2641c;

/* renamed from: c.i.a.a.g2.f0 */
/* loaded from: classes.dex */
public final class C1802f0 implements AbstractC1794d0 {

    /* renamed from: a */
    public static final AbstractC1794d0.AbstractC1797c f7817a = C1813l.f7840a;

    /* renamed from: b */
    private final UUID f7818b;

    /* renamed from: c */
    private final MediaDrm f7819c;

    /* renamed from: d */
    private int f7820d = 1;

    private C1802f0(UUID uuid) {
        C2445f.m17560e(uuid);
        C2445f.m17563b(!C1856i0.f7950b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7818b = uuid;
        MediaDrm mediaDrm = new MediaDrm(m19735p(uuid));
        this.f7819c = mediaDrm;
        if (!C1856i0.f7952d.equals(uuid) || !m19727x()) {
            return;
        }
        m19733r(mediaDrm);
    }

    /* renamed from: l */
    private static byte[] m19739l(byte[] bArr) {
        C2437b0 c2437b0 = new C2437b0(bArr);
        int m17591q = c2437b0.m17591q();
        short m17589s = c2437b0.m17589s();
        short m17589s2 = c2437b0.m17589s();
        if (m17589s != 1 || m17589s2 != 1) {
            C2485u.m17298f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short m17589s3 = c2437b0.m17589s();
        Charset charset = C2641c.f11990e;
        String m17623B = c2437b0.m17623B(m17589s3, charset);
        if (m17623B.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = m17623B.indexOf("</DATA>");
        if (indexOf == -1) {
            C2485u.m17296h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String substring = m17623B.substring(0, indexOf);
        String substring2 = m17623B.substring(indexOf);
        StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 26 + String.valueOf(substring2).length());
        sb.append(substring);
        sb.append("<LA_URL>https://x</LA_URL>");
        sb.append(substring2);
        String sb2 = sb.toString();
        int i = m17591q + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i);
        allocate.putShort(m17589s);
        allocate.putShort(m17589s2);
        allocate.putShort((short) (sb2.length() * 2));
        allocate.put(sb2.getBytes(charset));
        return allocate.array();
    }

    /* renamed from: m */
    private static byte[] m19738m(UUID uuid, byte[] bArr) {
        return C1856i0.f7951c.equals(uuid) ? C1819p.m19717a(bArr) : bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
        if ("AFTT".equals(r0) == false) goto L15;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m19737n(UUID uuid, byte[] bArr) {
        UUID uuid2 = C1856i0.f7953e;
        if (uuid2.equals(uuid)) {
            byte[] m19217e = C1953l.m19217e(bArr, uuid);
            if (m19217e != null) {
                bArr = m19217e;
            }
            bArr = C1953l.m19221a(uuid2, m19739l(bArr));
        }
        if (C2476p0.f10472a >= 23 || !C1856i0.f7952d.equals(uuid)) {
            if (uuid2.equals(uuid) && "Amazon".equals(C2476p0.f10474c)) {
                String str = C2476p0.f10475d;
                if (!"AFTB".equals(str)) {
                    if (!"AFTS".equals(str)) {
                        if (!"AFTM".equals(str)) {
                        }
                    }
                }
            }
        }
        byte[] m19217e2 = C1953l.m19217e(bArr, uuid);
        return m19217e2 != null ? m19217e2 : bArr;
    }

    /* renamed from: o */
    private static String m19736o(UUID uuid, String str) {
        return (C2476p0.f10472a >= 26 || !C1856i0.f7951c.equals(uuid) || (!"video/mp4".equals(str) && !"audio/mp4".equals(str))) ? str : "cenc";
    }

    /* renamed from: p */
    private static UUID m19735p(UUID uuid) {
        return (C2476p0.f10472a >= 27 || !C1856i0.f7951c.equals(uuid)) ? uuid : C1856i0.f7950b;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    private static void m19733r(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: t */
    private static C1836t.C1838b m19731t(UUID uuid, List<C1836t.C1838b> list) {
        boolean z;
        if (C1856i0.f7952d.equals(uuid)) {
            if (C2476p0.f10472a >= 28 && list.size() > 1) {
                C1836t.C1838b c1838b = list.get(0);
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C1836t.C1838b c1838b2 = list.get(i2);
                    byte[] bArr = (byte[]) C2445f.m17560e(c1838b2.f7924e);
                    if (!C2476p0.m17401b(c1838b2.f7923d, c1838b.f7923d) || !C2476p0.m17401b(c1838b2.f7922c, c1838b.f7922c) || !C1953l.m19219c(bArr)) {
                        z = false;
                        break;
                    }
                    i += bArr.length;
                }
                z = true;
                if (z) {
                    byte[] bArr2 = new byte[i];
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        byte[] bArr3 = (byte[]) C2445f.m17560e(list.get(i4).f7924e);
                        int length = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i3, length);
                        i3 += length;
                    }
                    return c1838b.m19651C(bArr2);
                }
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                C1836t.C1838b c1838b3 = list.get(i5);
                int m19215g = C1953l.m19215g((byte[]) C2445f.m17560e(c1838b3.f7924e));
                int i6 = C2476p0.f10472a;
                if (i6 < 23 && m19215g == 0) {
                    return c1838b3;
                }
                if (i6 >= 23 && m19215g == 1) {
                    return c1838b3;
                }
            }
        }
        return list.get(0);
    }

    /* renamed from: u */
    public /* synthetic */ void m19729v(AbstractC1794d0.AbstractC1796b abstractC1796b, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        abstractC1796b.mo19667a(this, bArr, i, i2, bArr2);
    }

    /* renamed from: w */
    public static /* synthetic */ AbstractC1794d0 m19728w(UUID uuid) {
        try {
            return m19726y(uuid);
        } catch (C1812k0 unused) {
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 53);
            sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(valueOf);
            sb.append(".");
            C2485u.m17301c("FrameworkMediaDrm", sb.toString());
            return new C1788a0();
        }
    }

    /* renamed from: x */
    private static boolean m19727x() {
        return "ASUS_Z00AD".equals(C2476p0.f10475d);
    }

    /* renamed from: y */
    public static C1802f0 m19726y(UUID uuid) {
        try {
            return new C1802f0(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new C1812k0(1, e);
        } catch (Exception e2) {
            throw new C1812k0(2, e2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: a */
    public Class<C1800e0> mo19750a() {
        return C1800e0.class;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: b */
    public Map<String, String> mo19749b(byte[] bArr) {
        return this.f7819c.queryKeyStatus(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: d */
    public AbstractC1794d0.C1798d mo19747d() {
        MediaDrm.ProvisionRequest provisionRequest = this.f7819c.getProvisionRequest();
        return new AbstractC1794d0.C1798d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: e */
    public byte[] mo19746e() {
        return this.f7819c.openSession();
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: f */
    public void mo19745f(byte[] bArr, byte[] bArr2) {
        this.f7819c.restoreKeys(bArr, bArr2);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: g */
    public void mo19744g(byte[] bArr) {
        this.f7819c.closeSession(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: h */
    public void mo19743h(final AbstractC1794d0.AbstractC1796b abstractC1796b) {
        this.f7819c.setOnEventListener(abstractC1796b == null ? null : new MediaDrm.OnEventListener() { // from class: c.i.a.a.g2.m
            {
                C1802f0.this = this;
            }

            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                C1802f0.this.m19729v(abstractC1796b, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: i */
    public byte[] mo19742i(byte[] bArr, byte[] bArr2) {
        if (C1856i0.f7951c.equals(this.f7818b)) {
            bArr2 = C1819p.m19716b(bArr2);
        }
        return this.f7819c.provideKeyResponse(bArr, bArr2);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: j */
    public void mo19741j(byte[] bArr) {
        this.f7819c.provideProvisionResponse(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: k */
    public AbstractC1794d0.C1795a mo19740k(byte[] bArr, List<C1836t.C1838b> list, int i, HashMap<String, String> hashMap) {
        byte[] bArr2;
        String str;
        C1836t.C1838b c1838b = null;
        if (list != null) {
            c1838b = m19731t(this.f7818b, list);
            bArr2 = m19737n(this.f7818b, (byte[]) C2445f.m17560e(c1838b.f7924e));
            str = m19736o(this.f7818b, c1838b.f7923d);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f7819c.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] m19738m = m19738m(this.f7818b, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && c1838b != null && !TextUtils.isEmpty(c1838b.f7922c)) {
            defaultUrl = c1838b.f7922c;
        }
        return new AbstractC1794d0.C1795a(m19738m, defaultUrl, C2476p0.f10472a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    /* renamed from: q */
    public C1800e0 mo19748c(byte[] bArr) {
        return new C1800e0(m19735p(this.f7818b), bArr, C2476p0.f10472a < 21 && C1856i0.f7952d.equals(this.f7818b) && "L3".equals(m19732s("securityLevel")));
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1794d0
    public synchronized void release() {
        int i = this.f7820d - 1;
        this.f7820d = i;
        if (i == 0) {
            this.f7819c.release();
        }
    }

    /* renamed from: s */
    public String m19732s(String str) {
        return this.f7819c.getPropertyString(str);
    }
}
