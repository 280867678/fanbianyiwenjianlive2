package a.b.v.l;

import a.b.a.o0;
import android.util.Log;
import e.a.a.c.b;
import java.io.Writer;

/* compiled from: LogWriter.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class i extends Writer {

    /* renamed from: a  reason: collision with root package name */
    private final String f604a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f605b = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);

    public i(String str) {
        this.f604a = str;
    }

    private void z() {
        if (this.f605b.length() > 0) {
            Log.d(this.f604a, this.f605b.toString());
            StringBuilder sb = this.f605b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        z();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c2 = cArr[i2 + i4];
            if (c2 == '\n') {
                z();
            } else {
                this.f605b.append(c2);
            }
        }
    }
}
