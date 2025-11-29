package a.h.i;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
public class a extends Writer {

    /* renamed from: b  reason: collision with root package name */
    public final String f886b;

    /* renamed from: c  reason: collision with root package name */
    public StringBuilder f887c = new StringBuilder(128);

    public a(String str) {
        this.f886b = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        y();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c2 = cArr[i + i3];
            if (c2 == '\n') {
                y();
            } else {
                this.f887c.append(c2);
            }
        }
    }

    public final void y() {
        if (this.f887c.length() > 0) {
            Log.d(this.f886b, this.f887c.toString());
            StringBuilder sb = this.f887c;
            sb.delete(0, sb.length());
        }
    }
}
