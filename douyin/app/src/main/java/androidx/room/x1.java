package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.k.a.d;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SQLiteCopyOpenHelperFactory.java */
/* loaded from: classes.dex */
public class x1 implements d.c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f1929a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final File f1930b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Callable<InputStream> f1931c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final d.c f1932d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x1(@Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, @NonNull d.c cVar) {
        this.f1929a = str;
        this.f1930b = file;
        this.f1931c = callable;
        this.f1932d = cVar;
    }

    @Override // b.k.a.d.c
    @NonNull
    public d a(d.b bVar) {
        return new w1(bVar.f2544a, this.f1929a, this.f1930b, this.f1931c, bVar.f2546c.f2543a, this.f1932d.a(bVar));
    }
}
