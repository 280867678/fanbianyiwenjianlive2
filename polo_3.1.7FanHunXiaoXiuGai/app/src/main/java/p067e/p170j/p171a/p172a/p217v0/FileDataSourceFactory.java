package p067e.p170j.p171a.p172a.p217v0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.FileDataSource;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;

/* renamed from: e.j.a.a.v0.t */
/* loaded from: classes.dex */
public final class FileDataSourceFactory implements AbstractC4625j.AbstractC4626a {
    @Nullable

    /* renamed from: a */
    public final AbstractC4617a0 f16367a;

    public FileDataSourceFactory() {
        this(null);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j.AbstractC4626a
    /* renamed from: a */
    public AbstractC4625j mo6417a() {
        FileDataSource fileDataSource = new FileDataSource();
        AbstractC4617a0 a0Var = this.f16367a;
        if (a0Var != null) {
            fileDataSource.mo6399a(a0Var);
        }
        return fileDataSource;
    }

    public FileDataSourceFactory(@Nullable AbstractC4617a0 a0Var) {
        this.f16367a = a0Var;
    }
}
