package e.g.a;

import e.g.a.r.a;
import e.g.a.s.b;
import java.io.File;

/* compiled from: Config.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final File f8785a;

    /* renamed from: b  reason: collision with root package name */
    public final e.g.a.r.c f8786b;

    /* renamed from: c  reason: collision with root package name */
    public final a f8787c;

    /* renamed from: d  reason: collision with root package name */
    public final e.g.a.t.c f8788d;

    /* renamed from: e  reason: collision with root package name */
    public final b f8789e;

    public c(File file, e.g.a.r.c cVar, a aVar, e.g.a.t.c cVar2, b bVar) {
        this.f8785a = file;
        this.f8786b = cVar;
        this.f8787c = aVar;
        this.f8788d = cVar2;
        this.f8789e = bVar;
    }

    public File a(String str) {
        return new File(this.f8785a, this.f8786b.a(str));
    }
}
