package p063c.p104h.p105a.p106a.p107b.p109c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p319io.C4230c;
import com.github.penfeizhou.animation.p319io.Reader;

/* renamed from: c.h.a.a.b.c.a */
/* loaded from: classes.dex */
public class C1534a extends C4230c {

    /* renamed from: b */
    private static ThreadLocal<byte[]> f7032b = new ThreadLocal<>();

    public C1534a(Reader reader) {
        super(reader);
    }

    /* renamed from: a */
    protected static byte[] m7648a() {
        byte[] bArr = f7032b.get();
        if (bArr == null) {
            byte[] bArr2 = new byte[4];
            f7032b.set(bArr2);
            return bArr2;
        }
        return bArr;
    }

    /* renamed from: b */
    public boolean mo6894b(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int mo6895c = mo6895c();
        for (int i = 0; i < 4; i++) {
            if (((mo6895c >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public int mo6895c() {
        byte[] m7648a = m7648a();
        read(m7648a, 0, 4);
        return ((m7648a[3] & 255) << 24) | (m7648a[0] & 255) | ((m7648a[1] & 255) << 8) | ((m7648a[2] & 255) << 16);
    }

    /* renamed from: d */
    public int mo6896d() {
        byte[] m7648a = m7648a();
        read(m7648a, 0, 4);
        return ((m7648a[0] & 255) << 24) | (m7648a[3] & 255) | ((m7648a[2] & 255) << 8) | ((m7648a[1] & 255) << 16);
    }

    /* renamed from: e */
    public short mo6897e() {
        byte[] m7648a = m7648a();
        read(m7648a, 0, 2);
        return (short) (((m7648a[0] & 255) << 8) | (m7648a[1] & 255));
    }
}
