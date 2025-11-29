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
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1935l;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.C2623c;

/* renamed from: c.i.a.a.g2.f0 */
/* loaded from: classes.dex */
public final class C1784f0 implements AbstractC1776d0 {

    /* renamed from: a */
    public static final AbstractC1776d0.AbstractC1779c f7811a = C1795l.f7834a;

    /* renamed from: b */
    private final UUID f7812b;

    /* renamed from: c */
    private final MediaDrm f7813c;

    /* renamed from: d */
    private int f7814d = 1;

    private C1784f0(UUID uuid) {
        C2427f.m11766e(uuid);
        C2427f.m11763b(!C1838i0.f7944b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7812b = uuid;
        MediaDrm mediaDrm = new MediaDrm(m8613p(uuid));
        this.f7813c = mediaDrm;
        if (!C1838i0.f7946d.equals(uuid) || !m8618x()) {
            return;
        }
        m8614r(mediaDrm);
    }

    /* renamed from: l */
    private static byte[] m8609l(byte[] bArr) {
        C2419b0 c2419b0 = new C2419b0(bArr);
        int mo8883q = c2419b0.mo8883q();
        short mo8885s = c2419b0.mo8885s();
        short mo8885s2 = c2419b0.mo8885s();
        if (mo8885s != 1 || mo8885s2 != 1) {
            C2467u.m12052f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short mo8885s3 = c2419b0.mo8885s();
        Charset charset = C2623c.f11984e;
        String mo8851B = c2419b0.mo8851B(mo8885s3, charset);
        if (mo8851B.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = mo8851B.indexOf("</DATA>");
        if (indexOf == -1) {
            C2467u.m12054h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String substring = mo8851B.substring(0, indexOf);
        String substring2 = mo8851B.substring(indexOf);
        StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 26 + String.valueOf(substring2).length());
        sb.append(substring);
        sb.append("<LA_URL>https://x</LA_URL>");
        sb.append(substring2);
        String sb2 = sb.toString();
        int i = mo8883q + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i);
        allocate.putShort(mo8885s);
        allocate.putShort(mo8885s2);
        allocate.putShort((short) (sb2.length() * 2));
        allocate.put(sb2.getBytes(charset));
        return allocate.array();
    }

    /* renamed from: m */
    private static byte[] m8610m(UUID uuid, byte[] bArr) {
        return C1838i0.f7945c.equals(uuid) ? C1801p.m8647a(bArr) : bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
        if ("AFTT".equals(r0) == false) goto L15;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m8611n(UUID uuid, byte[] bArr) {
        UUID uuid2 = C1838i0.f7947e;
        if (uuid2.equals(uuid)) {
            byte[] m9360e = C1935l.m9360e(bArr, uuid);
            if (m9360e != null) {
                bArr = m9360e;
            }
            bArr = C1935l.m9356a(uuid2, m8609l(bArr));
        }
        if (C2458p0.f10466a >= 23 || !C1838i0.f7946d.equals(uuid)) {
            if (uuid2.equals(uuid) && "Amazon".equals(C2458p0.f10468c)) {
                String str = C2458p0.f10469d;
                if (!"AFTB".equals(str)) {
                    if (!"AFTS".equals(str)) {
                        if (!"AFTM".equals(str)) {
                        }
                    }
                }
            }
        }
        byte[] m9360e2 = C1935l.m9360e(bArr, uuid);
        return m9360e2 != null ? m9360e2 : bArr;
    }

    /* renamed from: o */
    private static String m8612o(UUID uuid, String str) {
        return (C2458p0.f10466a >= 26 || !C1838i0.f7945c.equals(uuid) || (!"video/mp4".equals(str) && !"audio/mp4".equals(str))) ? str : "cenc";
    }

    /* renamed from: p */
    private static UUID m8613p(UUID uuid) {
        return (C2458p0.f10466a >= 27 || !C1838i0.f7945c.equals(uuid)) ? uuid : C1838i0.f7944b;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    private static void m8614r(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: t */
    private static C1818t.C1820b m8615t(UUID uuid, List<C1818t.C1820b> list) {
        boolean z;
        if (C1838i0.f7946d.equals(uuid)) {
            if (C2458p0.f10466a >= 28 && list.size() > 1) {
                C1818t.C1820b c1820b = list.get(0);
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C1818t.C1820b c1820b2 = list.get(i2);
                    byte[] bArr = (byte[]) C2427f.m11766e(c1820b2.f7918e);
                    if (!C2458p0.m11948b(c1820b2.f7917d, c1820b.f7917d) || !C2458p0.m11948b(c1820b2.f7916c, c1820b.f7916c) || !C1935l.m9358c(bArr)) {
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
                        byte[] bArr3 = (byte[]) C2427f.m11766e(list.get(i4).f7918e);
                        int length = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i3, length);
                        i3 += length;
                    }
                    return c1820b.mo7533C(bArr2);
                }
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                C1818t.C1820b c1820b3 = list.get(i5);
                int m9362g = C1935l.m9362g((byte[]) C2427f.m11766e(c1820b3.f7918e));
                int i6 = C2458p0.f10466a;
                if (i6 < 23 && m9362g == 0) {
                    return c1820b3;
                }
                if (i6 >= 23 && m9362g == 1) {
                    return c1820b3;
                }
            }
        }
        return list.get(0);
    }

    /* renamed from: u */
    public /* synthetic */ void mo7485v(AbstractC1776d0.AbstractC1778b abstractC1778b, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        abstractC1778b.mo7477a(this, bArr, i, i2, bArr2);
    }

    /* renamed from: w */
    public static /* synthetic */ AbstractC1776d0 m8617w(UUID uuid) {
        try {
            return m8619y(uuid);
        } catch (C1794k0 unused) {
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 53);
            sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(valueOf);
            sb.append(".");
            C2467u.m12049c("FrameworkMediaDrm", sb.toString());
            return new C1770a0();
        }
    }

    /* renamed from: x */
    private static boolean m8618x() {
        return "ASUS_Z00AD".equals(C2458p0.f10469d);
    }

    /* renamed from: y */
    public static C1784f0 m8619y(UUID uuid) {
        try {
            return new C1784f0(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new C1794k0(1, e);
        } catch (Exception e2) {
            throw new C1794k0(2, e2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: a */
    public Class<C1782e0> mo7454a() {
        return C1782e0.class;
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: b */
    public Map<String, String> mo7455b(byte[] bArr) {
        return this.f7813c.queryKeyStatus(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: d */
    public AbstractC1776d0.C1780d mo7457d() {
        MediaDrm.ProvisionRequest provisionRequest = this.f7813c.getProvisionRequest();
        return new AbstractC1776d0.C1780d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: e */
    public byte[] mo7458e() {
        return this.f7813c.openSession();
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: f */
    public void mo7459f(byte[] bArr, byte[] bArr2) {
        this.f7813c.restoreKeys(bArr, bArr2);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: g */
    public void mo7460g(byte[] bArr) {
        this.f7813c.closeSession(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: h */
    public void mo7461h(final AbstractC1776d0.AbstractC1778b abstractC1778b) {
        this.f7813c.setOnEventListener(abstractC1778b == null ? null : new MediaDrm.OnEventListener() { // from class: c.i.a.a.g2.m
            {
                C1784f0.this = this;
            }

            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                C1784f0.this.mo7485v(abstractC1778b, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: i */
    public byte[] mo7462i(byte[] bArr, byte[] bArr2) {
        if (C1838i0.f7945c.equals(this.f7812b)) {
            bArr2 = C1801p.m8648b(bArr2);
        }
        return this.f7813c.provideKeyResponse(bArr, bArr2);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: j */
    public void mo7463j(byte[] bArr) {
        this.f7813c.provideProvisionResponse(bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: k */
    public AbstractC1776d0.C1777a mo7464k(byte[] bArr, List<C1818t.C1820b> list, int i, HashMap<String, String> hashMap) {
        byte[] bArr2;
        String str;
        C1818t.C1820b c1820b = null;
        if (list != null) {
            c1820b = m8615t(this.f7812b, list);
            bArr2 = m8611n(this.f7812b, (byte[]) C2427f.m11766e(c1820b.f7918e));
            str = m8612o(this.f7812b, c1820b.f7917d);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f7813c.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] m8610m = m8610m(this.f7812b, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && c1820b != null && !TextUtils.isEmpty(c1820b.f7916c)) {
            defaultUrl = c1820b.f7916c;
        }
        return new AbstractC1776d0.C1777a(m8610m, defaultUrl, C2458p0.f10466a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    /* renamed from: q */
    public C1782e0 mo7456c(byte[] bArr) {
        return new C1782e0(m8613p(this.f7812b), bArr, C2458p0.f10466a < 21 && C1838i0.f7946d.equals(this.f7812b) && "L3".equals(mo7484s("securityLevel")));
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1776d0
    public synchronized void release() {
        int i = this.f7814d - 1;
        this.f7814d = i;
        if (i == 0) {
            this.f7813c.release();
        }
    }

    /* renamed from: s */
    public String mo7484s(String str) {
        return this.f7813c.getPropertyString(str);
    }
}
