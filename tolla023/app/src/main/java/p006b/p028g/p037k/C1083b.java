package p006b.p028g.p037k;

import android.util.Log;
import java.io.Writer;

@Deprecated
/* renamed from: b.g.k.b */
/* loaded from: classes.dex */
public class C1083b extends Writer {

    /* renamed from: a */
    private final String f5623a;

    /* renamed from: b */
    private StringBuilder f5624b = new StringBuilder(128);

    public C1083b(String str) {
        this.f5623a = str;
    }

    /* renamed from: b */
    private void m22902b() {
        if (this.f5624b.length() > 0) {
            Log.d(this.f5623a, this.f5624b.toString());
            StringBuilder sb = this.f5624b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m22902b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m22902b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m22902b();
            } else {
                this.f5624b.append(c);
            }
        }
    }
}
