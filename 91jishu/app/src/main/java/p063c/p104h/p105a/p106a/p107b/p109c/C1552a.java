package p063c.p104h.p105a.p106a.p107b.p109c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p318io.C4252c;
import com.github.penfeizhou.animation.p318io.Reader;

/* renamed from: c.h.a.a.b.c.a */
/* loaded from: classes.dex */
public class C1552a extends C4252c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7038b = new ThreadLocal<>();

    public C1552a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m20431a() {
        byte[] bArr = f7038b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7038b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public boolean m20430b(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int m20429c = m20429c();
        for (int i = 0; i < 4; i++) {
            if (((m20429c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public int m20429c() {
        byte[] m20431a = m20431a();
        read(m20431a, 0, 4);
        return ((m20431a[3] & 255) << 24) | (m20431a[0] & 255) | ((m20431a[1] & 255) << 8) | ((m20431a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int m20428d() {
        byte[] m20431a = m20431a();
        read(m20431a, 0, 4);
        return ((m20431a[0] & 255) << 24) | (m20431a[3] & 255) | ((m20431a[2] & 255) << 8) | ((m20431a[1] & 255) << 16);
    }

    /* renamed from: e */
    public short m20427e() {
        byte[] m20431a = m20431a();
        read(m20431a, 0, 2);
        return (short) (((m20431a[0] & 255) << 8) | (m20431a[1] & 255));
    }
}
