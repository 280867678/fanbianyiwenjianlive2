package androidx.core.p029h;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.h.d */
/* loaded from: classes.dex */
public class LogWriter extends Writer {

    /* renamed from: a */
    private final String f3495a;

    /* renamed from: b */
    private StringBuilder f3496b = new StringBuilder(128);

    public LogWriter(String str) {
        this.f3495a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m35573a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m35573a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m35573a();
            } else {
                this.f3496b.append(c);
            }
        }
    }

    /* renamed from: a */
    private void m35573a() {
        if (this.f3496b.length() > 0) {
            Log.d(this.f3495a, this.f3496b.toString());
            StringBuilder sb = this.f3496b;
            sb.delete(0, sb.length());
        }
    }
}
