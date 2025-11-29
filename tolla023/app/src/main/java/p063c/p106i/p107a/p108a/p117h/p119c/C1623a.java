package p063c.p106i.p107a.p108a.p117h.p119c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p323io.C4325c;
import com.github.penfeizhou.animation.p323io.Reader;

/* renamed from: c.i.a.a.h.c.a */
/* loaded from: classes.dex */
public class C1623a extends C4325c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7162b = new ThreadLocal<>();

    public C1623a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m21369a() {
        byte[] bArr = f7162b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7162b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public int m21368b() {
        return m21365e() + 1;
    }

    /* renamed from: c */
    public int m21367c() {
        byte[] m21369a = m21369a();
        read(m21369a, 0, 4);
        return ((m21369a[3] & 255) << 24) | (m21369a[0] & 255) | ((m21369a[1] & 255) << 8) | ((m21369a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int m21366d() {
        byte[] m21369a = m21369a();
        read(m21369a, 0, 2);
        return ((m21369a[1] & 255) << 8) | (m21369a[0] & 255);
    }

    /* renamed from: e */
    public int m21365e() {
        byte[] m21369a = m21369a();
        read(m21369a, 0, 3);
        return ((m21369a[2] & 255) << 16) | (m21369a[0] & 255) | ((m21369a[1] & 255) << 8);
    }

    /* renamed from: f */
    public int m21364f() {
        byte[] m21369a = m21369a();
        read(m21369a, 0, 4);
        return ((m21369a[3] & 255) << 24) | (m21369a[0] & 255) | ((m21369a[1] & 255) << 8) | ((m21369a[2] & 255) << 16);
    }

    /* renamed from: g */
    public boolean m21363g(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int m21367c = m21367c();
        for (int i = 0; i < 4; i++) {
            if (((m21367c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
