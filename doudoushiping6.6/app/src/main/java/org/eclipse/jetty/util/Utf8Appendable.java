package org.eclipse.jetty.util;

import java.io.IOException;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public abstract class Utf8Appendable {

    /* renamed from: b */
    public static final char f64994b = 65533;

    /* renamed from: e */
    private static final int f64995e = 0;

    /* renamed from: f */
    private static final int f64996f = 12;

    /* renamed from: c */
    protected final Appendable f64999c;

    /* renamed from: d */
    protected int f65000d = 0;

    /* renamed from: i */
    private int f65001i;

    /* renamed from: a */
    protected static final AbstractC20904e f64993a = C20902d.m3444a(Utf8Appendable.class);

    /* renamed from: g */
    private static final byte[] f64997g = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 10, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, 11, 6, 6, 6, 5, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};

    /* renamed from: h */
    private static final byte[] f64998h = {0, 12, 24, 36, 60, 96, 84, 12, 12, 12, 48, 72, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 0, 12, 12, 12, 12, 12, 0, 12, 0, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* renamed from: a */
    public abstract int mo2918a();

    public Utf8Appendable(Appendable appendable) {
        this.f64999c = appendable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo2917b() {
        this.f65000d = 0;
    }

    /* renamed from: a */
    public void m3610a(byte b) {
        try {
            m3607b(b);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m3609a(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            try {
                m3607b(bArr[i]);
                i++;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: a */
    public boolean m3608a(byte[] bArr, int i, int i2, int i3) {
        int i4 = i2 + i;
        while (i < i4) {
            try {
                if (mo2918a() > i3) {
                    return false;
                }
                m3607b(bArr[i]);
                i++;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }

    /* renamed from: b */
    protected void m3607b(byte b) throws IOException {
        if (b <= 0 || this.f65000d != 0) {
            int i = b & 255;
            byte b2 = f64997g[i];
            this.f65001i = this.f65000d == 0 ? (255 >> b2) & i : (i & 63) | (this.f65001i << 6);
            byte b3 = f64998h[this.f65000d + b2];
            if (b3 == 0) {
                this.f65000d = b3;
                int i2 = this.f65001i;
                if (i2 < 55296) {
                    this.f64999c.append((char) i2);
                    return;
                }
                for (char c : Character.toChars(i2)) {
                    this.f64999c.append(c);
                }
            } else if (b3 != 12) {
                this.f65000d = b3;
            } else {
                String str = "byte " + C20976v.m2933b(b) + " in state " + (this.f65000d / 12);
                this.f65001i = 0;
                this.f65000d = 0;
                this.f64999c.append(f64994b);
                throw new NotUtf8Exception(str);
            }
        } else {
            this.f64999c.append((char) (b & 255));
        }
    }

    /* renamed from: c */
    public boolean m3606c() {
        return this.f65000d == 0;
    }

    /* loaded from: classes.dex */
    public static class NotUtf8Exception extends IllegalArgumentException {
        public NotUtf8Exception(String str) {
            super("Not valid UTF8! " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m3605d() {
        if (!m3606c()) {
            this.f65001i = 0;
            this.f65000d = 0;
            try {
                this.f64999c.append(f64994b);
                throw new NotUtf8Exception("incomplete UTF8 sequence");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: e */
    public String m3604e() {
        if (!m3606c()) {
            this.f65001i = 0;
            this.f65000d = 0;
            try {
                this.f64999c.append(f64994b);
                NotUtf8Exception notUtf8Exception = new NotUtf8Exception("incomplete UTF8 sequence");
                f64993a.mo3414a(notUtf8Exception.toString(), new Object[0]);
                f64993a.mo3393c(notUtf8Exception);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return this.f64999c.toString();
    }
}
