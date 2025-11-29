package p067e.p157g.p158a;

import java.io.File;
import p067e.p157g.p158a.p159r.DiskUsage;
import p067e.p157g.p158a.p159r.FileNameGenerator;
import p067e.p157g.p158a.p160s.HeaderInjector;
import p067e.p157g.p158a.p161t.SourceInfoStorage;

/* compiled from: Config.java */
/* renamed from: e.g.a.c */
/* loaded from: classes.dex */
public class C4335c {

    /* renamed from: a */
    public final File f13264a;

    /* renamed from: b */
    public final FileNameGenerator f13265b;

    /* renamed from: c */
    public final DiskUsage f13266c;

    /* renamed from: d */
    public final SourceInfoStorage f13267d;

    /* renamed from: e */
    public final HeaderInjector f13268e;

    public C4335c(File file, FileNameGenerator cVar, DiskUsage aVar, SourceInfoStorage cVar2, HeaderInjector bVar) {
        this.f13264a = file;
        this.f13265b = cVar;
        this.f13266c = aVar;
        this.f13267d = cVar2;
        this.f13268e = bVar;
    }

    /* renamed from: a */
    public File m8972a(String str) {
        return new File(this.f13264a, this.f13265b.mo8858a(str));
    }
}
