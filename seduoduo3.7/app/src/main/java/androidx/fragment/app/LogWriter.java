package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
public final class LogWriter extends Writer {

    /* renamed from: a */
    public final String f4538a;

    /* renamed from: b */
    public StringBuilder f4539b = new StringBuilder(128);

    public LogWriter(String str) {
        this.f4538a = str;
    }

    /* renamed from: a */
    public final void m38311a() {
        if (this.f4539b.length() > 0) {
            Log.d(this.f4538a, this.f4539b.toString());
            StringBuilder sb = this.f4539b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m38311a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m38311a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m38311a();
            } else {
                this.f4539b.append(c);
            }
        }
    }
}
