package p006b.p028g.p037k;

import android.util.Log;
import java.io.Writer;

@Deprecated
/* renamed from: b.g.k.b */
/* loaded from: classes.dex */
public class C1075b extends Writer {

    /* renamed from: a */
    private final String f5638a;

    /* renamed from: b */
    private StringBuilder f5639b = new StringBuilder(128);

    public C1075b(String str) {
        this.f5638a = str;
    }

    /* renamed from: b */
    private void m21857b() {
        if (this.f5639b.length() > 0) {
            Log.d(this.f5638a, this.f5639b.toString());
            StringBuilder sb = this.f5639b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m21857b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m21857b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m21857b();
            } else {
                this.f5639b.append(c);
            }
        }
    }
}
