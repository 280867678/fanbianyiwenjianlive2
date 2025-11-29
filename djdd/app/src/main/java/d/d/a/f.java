package d.d.a;

import d.d.a.w.a;
import d.d.a.w.c;
import d.d.a.x.b;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Config.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final File f7665a;

    /* renamed from: b  reason: collision with root package name */
    public final c f7666b;

    /* renamed from: c  reason: collision with root package name */
    public final a f7667c;

    /* renamed from: d  reason: collision with root package name */
    public final d.d.a.y.c f7668d;

    /* renamed from: e  reason: collision with root package name */
    public final b f7669e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(File file, c cVar, a aVar, d.d.a.y.c cVar2, b bVar) {
        this.f7665a = file;
        this.f7666b = cVar;
        this.f7667c = aVar;
        this.f7668d = cVar2;
        this.f7669e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a(String str) {
        return new File(this.f7665a, this.f7666b.a(str));
    }
}
