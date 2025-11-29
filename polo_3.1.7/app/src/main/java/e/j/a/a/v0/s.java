package e.j.a.a.v0;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import java.io.IOException;

/* compiled from: DefaultLoadErrorHandlingPolicy.java */
/* loaded from: classes.dex */
public class s implements v {

    /* renamed from: a  reason: collision with root package name */
    public final int f10803a;

    public s() {
        this(-1);
    }

    @Override // e.j.a.a.v0.v
    public long a(int i2, long j, IOException iOException, int i3) {
        if (iOException instanceof ParserException) {
            return -9223372036854775807L;
        }
        return Math.min((i3 - 1) * 1000, 5000);
    }

    @Override // e.j.a.a.v0.v
    public long b(int i2, long j, IOException iOException, int i3) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return -9223372036854775807L;
        }
        int i4 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode;
        return (i4 == 404 || i4 == 410) ? 60000L : -9223372036854775807L;
    }

    public s(int i2) {
        this.f10803a = i2;
    }

    @Override // e.j.a.a.v0.v
    public int a(int i2) {
        int i3 = this.f10803a;
        return i3 == -1 ? i2 == 7 ? 6 : 3 : i3;
    }
}
