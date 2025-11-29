package tencent.p768y0;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Writer;

/* renamed from: tencent.y0.w0 */
/* loaded from: classes.dex */
public final class LogWriter extends Writer {

    /* renamed from: a */
    public final String f26137a;

    /* renamed from: b */
    public StringBuilder f26138b = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    public LogWriter(String str) {
        this.f26137a = str;
    }

    /* renamed from: b */
    public final void m835b() {
        if (this.f26138b.length() > 0) {
            Log.d(this.f26137a, this.f26138b.toString());
            StringBuilder sb = this.f26138b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m835b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m835b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m835b();
            } else {
                this.f26138b.append(c);
            }
        }
    }
}
