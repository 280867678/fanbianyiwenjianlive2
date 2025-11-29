package p063c.p120j.p121a.p122a.p128g2;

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
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1977l;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.C2665c;

/* renamed from: c.j.a.a.g2.f0 */
/* loaded from: classes.dex */
public final class C1826f0 implements AbstractC1818d0 {

    /* renamed from: a */
    public static final AbstractC1818d0.AbstractC1821c f7845a = C1837l.f7868a;

    /* renamed from: b */
    private final UUID f7846b;

    /* renamed from: c */
    private final MediaDrm f7847c;

    /* renamed from: d */
    private int f7848d = 1;

    private C1826f0(UUID uuid) {
        C2469f.m18567e(uuid);
        C2469f.m18570b(!C1880i0.f7978b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f7846b = uuid;
        MediaDrm mediaDrm = new MediaDrm(m20742p(uuid));
        this.f7847c = mediaDrm;
        if (!C1880i0.f7980d.equals(uuid) || !m20734x()) {
            return;
        }
        m20740r(mediaDrm);
    }

    /* renamed from: l */
    private static byte[] m20746l(byte[] bArr) {
        C2461b0 c2461b0 = new C2461b0(bArr);
        int m18598q = c2461b0.m18598q();
        short m18596s = c2461b0.m18596s();
        short m18596s2 = c2461b0.m18596s();
        if (m18596s != 1 || m18596s2 != 1) {
            C2509u.m18305f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short m18596s3 = c2461b0.m18596s();
        Charset charset = C2665c.f12018e;
        String m18630B = c2461b0.m18630B(m18596s3, charset);
        if (m18630B.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = m18630B.indexOf("</DATA>");
        if (indexOf == -1) {
            C2509u.m18303h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String substring = m18630B.substring(0, indexOf);
        String substring2 = m18630B.substring(indexOf);
        StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 26 + String.valueOf(substring2).length());
        sb.append(substring);
        sb.append("<LA_URL>https://x</LA_URL>");
        sb.append(substring2);
        String sb2 = sb.toString();
        int i = m18598q + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i);
        allocate.putShort(m18596s);
        allocate.putShort(m18596s2);
        allocate.putShort((short) (sb2.length() * 2));
        allocate.put(sb2.getBytes(charset));
        return allocate.array();
    }

    /* renamed from: m */
    private static byte[] m20745m(UUID uuid, byte[] bArr) {
        return C1880i0.f7979c.equals(uuid) ? C1843p.m20724a(bArr) : bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
        if ("AFTT".equals(r0) == false) goto L15;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m20744n(UUID uuid, byte[] bArr) {
        UUID uuid2 = C1880i0.f7981e;
        if (uuid2.equals(uuid)) {
            byte[] m20224e = C1977l.m20224e(bArr, uuid);
            if (m20224e != null) {
                bArr = m20224e;
            }
            bArr = C1977l.m20228a(uuid2, m20746l(bArr));
        }
        if (C2500p0.f10500a >= 23 || !C1880i0.f7980d.equals(uuid)) {
            if (uuid2.equals(uuid) && "Amazon".equals(C2500p0.f10502c)) {
                String str = C2500p0.f10503d;
                if (!"AFTB".equals(str)) {
                    if (!"AFTS".equals(str)) {
                        if (!"AFTM".equals(str)) {
                        }
                    }
                }
            }
        }
        byte[] m20224e2 = C1977l.m20224e(bArr, uuid);
        return m20224e2 != null ? m20224e2 : bArr;
    }

    /* renamed from: o */
    private static String m20743o(UUID uuid, String str) {
        return (C2500p0.f10500a >= 26 || !C1880i0.f7979c.equals(uuid) || (!"video/mp4".equals(str) && !"audio/mp4".equals(str))) ? str : "cenc";
    }

    /* renamed from: p */
    private static UUID m20742p(UUID uuid) {
        return (C2500p0.f10500a >= 27 || !C1880i0.f7979c.equals(uuid)) ? uuid : C1880i0.f7978b;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    private static void m20740r(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: t */
    private static C1860t.C1862b m20738t(UUID uuid, List<C1860t.C1862b> list) {
        boolean z;
        if (C1880i0.f7980d.equals(uuid)) {
            if (C2500p0.f10500a >= 28 && list.size() > 1) {
                C1860t.C1862b c1862b = list.get(0);
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C1860t.C1862b c1862b2 = list.get(i2);
                    byte[] bArr = (byte[]) C2469f.m18567e(c1862b2.f7952e);
                    if (!C2500p0.m18408b(c1862b2.f7951d, c1862b.f7951d) || !C2500p0.m18408b(c1862b2.f7950c, c1862b.f7950c) || !C1977l.m20226c(bArr)) {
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
                        byte[] bArr3 = (byte[]) C2469f.m18567e(list.get(i4).f7952e);
                        int length = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i3, length);
                        i3 += length;
                    }
                    return c1862b.m20658C(bArr2);
                }
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                C1860t.C1862b c1862b3 = list.get(i5);
                int m20222g = C1977l.m20222g((byte[]) C2469f.m18567e(c1862b3.f7952e));
                int i6 = C2500p0.f10500a;
                if (i6 < 23 && m20222g == 0) {
                    return c1862b3;
                }
                if (i6 >= 23 && m20222g == 1) {
                    return c1862b3;
                }
            }
        }
        return list.get(0);
    }

    /* renamed from: u */
    public /* synthetic */ void m20736v(AbstractC1818d0.AbstractC1820b abstractC1820b, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        abstractC1820b.mo20674a(this, bArr, i, i2, bArr2);
    }

    /* renamed from: w */
    public static /* synthetic */ AbstractC1818d0 m20735w(UUID uuid) {
        try {
            return m20733y(uuid);
        } catch (C1836k0 unused) {
            String valueOf = String.valueOf(uuid);
            StringBuilder sb = new StringBuilder(valueOf.length() + 53);
            sb.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb.append(valueOf);
            sb.append(".");
            C2509u.m18308c("FrameworkMediaDrm", sb.toString());
            return new C1812a0();
        }
    }

    /* renamed from: x */
    private static boolean m20734x() {
        return "ASUS_Z00AD".equals(C2500p0.f10503d);
    }

    /* renamed from: y */
    public static C1826f0 m20733y(UUID uuid) {
        try {
            return new C1826f0(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new C1836k0(1, e);
        } catch (Exception e2) {
            throw new C1836k0(2, e2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: a */
    public Class<C1824e0> mo20757a() {
        return C1824e0.class;
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: b */
    public Map<String, String> mo20756b(byte[] bArr) {
        return this.f7847c.queryKeyStatus(bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: d */
    public AbstractC1818d0.C1822d mo20754d() {
        MediaDrm.ProvisionRequest provisionRequest = this.f7847c.getProvisionRequest();
        return new AbstractC1818d0.C1822d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: e */
    public byte[] mo20753e() {
        return this.f7847c.openSession();
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: f */
    public void mo20752f(byte[] bArr, byte[] bArr2) {
        this.f7847c.restoreKeys(bArr, bArr2);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: g */
    public void mo20751g(byte[] bArr) {
        this.f7847c.closeSession(bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: h */
    public void mo20750h(final AbstractC1818d0.AbstractC1820b abstractC1820b) {
        this.f7847c.setOnEventListener(abstractC1820b == null ? null : new MediaDrm.OnEventListener() { // from class: c.j.a.a.g2.m
            {
                C1826f0.this = this;
            }

            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                C1826f0.this.m20736v(abstractC1820b, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: i */
    public byte[] mo20749i(byte[] bArr, byte[] bArr2) {
        if (C1880i0.f7979c.equals(this.f7846b)) {
            bArr2 = C1843p.m20723b(bArr2);
        }
        return this.f7847c.provideKeyResponse(bArr, bArr2);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: j */
    public void mo20748j(byte[] bArr) {
        this.f7847c.provideProvisionResponse(bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: k */
    public AbstractC1818d0.C1819a mo20747k(byte[] bArr, List<C1860t.C1862b> list, int i, HashMap<String, String> hashMap) {
        byte[] bArr2;
        String str;
        C1860t.C1862b c1862b = null;
        if (list != null) {
            c1862b = m20738t(this.f7846b, list);
            bArr2 = m20744n(this.f7846b, (byte[]) C2469f.m18567e(c1862b.f7952e));
            str = m20743o(this.f7846b, c1862b.f7951d);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f7847c.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] m20745m = m20745m(this.f7846b, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && c1862b != null && !TextUtils.isEmpty(c1862b.f7950c)) {
            defaultUrl = c1862b.f7950c;
        }
        return new AbstractC1818d0.C1819a(m20745m, defaultUrl, C2500p0.f10500a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    /* renamed from: q */
    public C1824e0 mo20755c(byte[] bArr) {
        return new C1824e0(m20742p(this.f7846b), bArr, C2500p0.f10500a < 21 && C1880i0.f7980d.equals(this.f7846b) && "L3".equals(m20739s("securityLevel")));
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1818d0
    public synchronized void release() {
        int i = this.f7848d - 1;
        this.f7848d = i;
        if (i == 0) {
            this.f7847c.release();
        }
    }

    /* renamed from: s */
    public String m20739s(String str) {
        return this.f7847c.getPropertyString(str);
    }
}
