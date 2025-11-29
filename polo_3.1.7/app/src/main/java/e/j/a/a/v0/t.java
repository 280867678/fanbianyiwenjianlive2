package e.j.a.a.v0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.FileDataSource;
import e.j.a.a.v0.j;

/* compiled from: FileDataSourceFactory.java */
/* loaded from: classes.dex */
public final class t implements j.a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final a0 f10804a;

    public t() {
        this(null);
    }

    @Override // e.j.a.a.v0.j.a
    public j a() {
        FileDataSource fileDataSource = new FileDataSource();
        a0 a0Var = this.f10804a;
        if (a0Var != null) {
            fileDataSource.a(a0Var);
        }
        return fileDataSource;
    }

    public t(@Nullable a0 a0Var) {
        this.f10804a = a0Var;
    }
}
