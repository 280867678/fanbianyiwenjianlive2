package p063c.p106i.p107a.p108a.p109b.p111c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p323io.C4325c;
import com.github.penfeizhou.animation.p323io.Reader;

/* renamed from: c.i.a.a.b.c.a */
/* loaded from: classes.dex */
public class C1576a extends C4325c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7066b = new ThreadLocal<>();

    public C1576a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m21438a() {
        byte[] bArr = f7066b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7066b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public boolean m21437b(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int m21436c = m21436c();
        for (int i = 0; i < 4; i++) {
            if (((m21436c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public int m21436c() {
        byte[] m21438a = m21438a();
        read(m21438a, 0, 4);
        return ((m21438a[3] & 255) << 24) | (m21438a[0] & 255) | ((m21438a[1] & 255) << 8) | ((m21438a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int m21435d() {
        byte[] m21438a = m21438a();
        read(m21438a, 0, 4);
        return ((m21438a[0] & 255) << 24) | (m21438a[3] & 255) | ((m21438a[2] & 255) << 8) | ((m21438a[1] & 255) << 16);
    }

    /* renamed from: e */
    public short m21434e() {
        byte[] m21438a = m21438a();
        read(m21438a, 0, 2);
        return (short) (((m21438a[0] & 255) << 8) | (m21438a[1] & 255));
    }
}
