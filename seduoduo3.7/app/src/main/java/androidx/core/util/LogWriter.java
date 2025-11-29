package androidx.core.util;

import android.util.Log;
import java.io.Writer;

@Deprecated
/* loaded from: classes.dex */
public class LogWriter extends Writer {

    /* renamed from: a */
    public final String f3514a;

    /* renamed from: b */
    public StringBuilder f3515b;

    /* renamed from: a */
    public final void m39793a() {
        if (this.f3515b.length() > 0) {
            Log.d(this.f3514a, this.f3515b.toString());
            StringBuilder sb = this.f3515b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m39793a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m39793a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m39793a();
            } else {
                this.f3515b.append(c);
            }
        }
    }
}
