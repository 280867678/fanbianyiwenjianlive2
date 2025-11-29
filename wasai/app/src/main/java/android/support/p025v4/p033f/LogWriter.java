package android.support.p025v4.p033f;

import android.util.Log;
import java.io.Writer;

/* renamed from: android.support.v4.f.e */
/* loaded from: classes.dex */
public class LogWriter extends Writer {

    /* renamed from: a */
    private final String f2048a;

    /* renamed from: b */
    private StringBuilder f2049b = new StringBuilder(128);

    public LogWriter(String str) {
        this.f2048a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m24310a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m24310a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m24310a();
            } else {
                this.f2049b.append(c);
            }
        }
    }

    /* renamed from: a */
    private void m24310a() {
        if (this.f2049b.length() > 0) {
            Log.d(this.f2048a, this.f2049b.toString());
            StringBuilder sb = this.f2049b;
            sb.delete(0, sb.length());
        }
    }
}
