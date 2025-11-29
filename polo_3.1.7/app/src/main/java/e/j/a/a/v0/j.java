package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: DataSource.java */
/* loaded from: classes.dex */
public interface j {

    /* compiled from: DataSource.java */
    /* loaded from: classes.dex */
    public interface a {
        j a();
    }

    long a(l lVar) throws IOException;

    Map<String, List<String>> a();

    void a(a0 a0Var);

    @Nullable
    Uri b();

    void close() throws IOException;

    int read(byte[] bArr, int i2, int i3) throws IOException;
}
