package p067e.p170j.p171a.p172a.p217v0;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import java.io.IOException;

/* renamed from: e.j.a.a.v0.s */
/* loaded from: classes.dex */
public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {

    /* renamed from: a */
    public final int f16366a;

    public DefaultLoadErrorHandlingPolicy() {
        this(-1);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy
    /* renamed from: a */
    public long mo6414a(int i, long j, IOException iOException, int i2) {
        if (iOException instanceof ParserException) {
            return -9223372036854775807L;
        }
        return Math.min((i2 - 1) * 1000, 5000);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy
    /* renamed from: b */
    public long mo6413b(int i, long j, IOException iOException, int i2) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return -9223372036854775807L;
        }
        int i3 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode;
        return (i3 == 404 || i3 == 410) ? 60000L : -9223372036854775807L;
    }

    public DefaultLoadErrorHandlingPolicy(int i) {
        this.f16366a = i;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.LoadErrorHandlingPolicy
    /* renamed from: a */
    public int mo6415a(int i) {
        int i2 = this.f16366a;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }
}
