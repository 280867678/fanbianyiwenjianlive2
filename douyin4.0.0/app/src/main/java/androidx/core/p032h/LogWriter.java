package androidx.core.p032h;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@Deprecated
/* renamed from: androidx.core.h.d */
/* loaded from: classes.dex */
public class LogWriter extends Writer {

    /* renamed from: a */
    private final String f4869a;

    /* renamed from: b */
    private StringBuilder f4870b = new StringBuilder(128);

    public LogWriter(String str) {
        this.f4869a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m39348a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m39348a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m39348a();
            } else {
                this.f4870b.append(c);
            }
        }
    }

    /* renamed from: a */
    private void m39348a() {
        if (this.f4870b.length() > 0) {
            Log.d(this.f4869a, this.f4870b.toString());
            StringBuilder sb = this.f4870b;
            sb.delete(0, sb.length());
        }
    }
}
