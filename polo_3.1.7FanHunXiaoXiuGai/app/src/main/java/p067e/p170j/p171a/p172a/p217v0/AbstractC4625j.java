package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: DataSource.java */
/* renamed from: e.j.a.a.v0.j */
/* loaded from: classes.dex */
public interface AbstractC4625j {

    /* compiled from: DataSource.java */
    /* renamed from: e.j.a.a.v0.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC4626a {
        /* renamed from: a */
        AbstractC4625j mo6417a();
    }

    /* renamed from: a */
    long mo6398a(DataSpec lVar) throws IOException;

    /* renamed from: a */
    Map<String, List<String>> mo6400a();

    /* renamed from: a */
    void mo6399a(AbstractC4617a0 a0Var);

    @Nullable
    /* renamed from: b */
    Uri mo6397b();

    void close() throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
