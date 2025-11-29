package p063c.p104h.p105a.p106a.p115h.p117c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p319io.C4230c;
import com.github.penfeizhou.animation.p319io.Reader;

/* renamed from: c.h.a.a.h.c.a */
/* loaded from: classes.dex */
public class C1581a extends C4230c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7128b = new ThreadLocal<>();

    public C1581a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m7753a() {
        byte[] bArr = f7128b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7128b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int mo6950b() {
        return mo6953e() + 1;
    }

    /* renamed from: c */
    public int mo6951c() {
        byte[] m7753a = m7753a();
        read(m7753a, 0, 4);
        return ((m7753a[3] & 255) << 24) | (m7753a[0] & 255) | ((m7753a[1] & 255) << 8) | ((m7753a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int mo6952d() {
        byte[] m7753a = m7753a();
        read(m7753a, 0, 2);
        return ((m7753a[1] & 255) << 8) | (m7753a[0] & 255);
    }

    /* renamed from: e */
    public int mo6953e() {
        byte[] m7753a = m7753a();
        read(m7753a, 0, 3);
        return ((m7753a[2] & 255) << 16) | (m7753a[0] & 255) | ((m7753a[1] & 255) << 8);
    }

    /* renamed from: f */
    public int mo6954f() {
        byte[] m7753a = m7753a();
        read(m7753a, 0, 4);
        return ((m7753a[3] & 255) << 24) | (m7753a[0] & 255) | ((m7753a[1] & 255) << 8) | ((m7753a[2] & 255) << 16);
    }

    /* renamed from: g */
    public boolean mo6955g(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int mo6951c = mo6951c();
        for (int i = 0; i < 4; i++) {
            if (((mo6951c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
