package androidx.core.i;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

/* compiled from: LogWriter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@Deprecated
/* loaded from: classes.dex */
public class d extends Writer {
    private final String o0;
    private StringBuilder p0 = new StringBuilder(128);

    public d(String str) {
        this.o0 = str;
    }

    private void Q() {
        if (this.p0.length() > 0) {
            Log.d(this.o0, this.p0.toString());
            StringBuilder sb = this.p0;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Q();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Q();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c2 = cArr[i + i3];
            if (c2 == '\n') {
                Q();
            } else {
                this.p0.append(c2);
            }
        }
    }
}
