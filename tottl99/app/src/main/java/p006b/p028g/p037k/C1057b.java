package p006b.p028g.p037k;

import android.util.Log;
import java.io.Writer;

@Deprecated
/* renamed from: b.g.k.b */
/* loaded from: classes.dex */
public class C1057b extends Writer {

    /* renamed from: a */
    private final String f5632a;

    /* renamed from: b */
    private StringBuilder f5633b = new StringBuilder(128);

    public C1057b(String str) {
        this.f5632a = str;
    }

    /* renamed from: b */
    private void m5953b() {
        if (this.f5633b.length() > 0) {
            Log.d(this.f5632a, this.f5633b.toString());
            StringBuilder sb = this.f5633b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m5953b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m5953b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m5953b();
            } else {
                this.f5633b.append(c);
            }
        }
    }
}
