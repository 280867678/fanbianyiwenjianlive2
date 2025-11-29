package p063c.p104h.p105a.p106a.p115h.p117c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p318io.C4252c;
import com.github.penfeizhou.animation.p318io.Reader;

/* renamed from: c.h.a.a.h.c.a */
/* loaded from: classes.dex */
public class C1599a extends C4252c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7134b = new ThreadLocal<>();

    public C1599a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m20362a() {
        byte[] bArr = f7134b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7134b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int m20361b() {
        return m20358e() + 1;
    }

    /* renamed from: c */
    public int m20360c() {
        byte[] m20362a = m20362a();
        read(m20362a, 0, 4);
        return ((m20362a[3] & 255) << 24) | (m20362a[0] & 255) | ((m20362a[1] & 255) << 8) | ((m20362a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int m20359d() {
        byte[] m20362a = m20362a();
        read(m20362a, 0, 2);
        return ((m20362a[1] & 255) << 8) | (m20362a[0] & 255);
    }

    /* renamed from: e */
    public int m20358e() {
        byte[] m20362a = m20362a();
        read(m20362a, 0, 3);
        return ((m20362a[2] & 255) << 16) | (m20362a[0] & 255) | ((m20362a[1] & 255) << 8);
    }

    /* renamed from: f */
    public int m20357f() {
        byte[] m20362a = m20362a();
        read(m20362a, 0, 4);
        return ((m20362a[3] & 255) << 24) | (m20362a[0] & 255) | ((m20362a[1] & 255) << 8) | ((m20362a[2] & 255) << 16);
    }

    /* renamed from: g */
    public boolean m20356g(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int m20360c = m20360c();
        for (int i = 0; i < 4; i++) {
            if (((m20360c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
