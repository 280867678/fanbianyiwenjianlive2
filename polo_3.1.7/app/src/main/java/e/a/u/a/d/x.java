package e.a.u.a.d;

import e.a.m.f;
import e.a.u.a.d.y;

/* compiled from: S3VersionHeaderHandler.java */
/* loaded from: classes.dex */
public class x<T extends y> implements e<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.a.u.a.d.e
    public /* bridge */ /* synthetic */ void a(Object obj, f fVar) {
        a((x<T>) ((y) obj), fVar);
    }

    public void a(T t, f fVar) {
        t.setVersionId(fVar.b().get("x-amz-version-id"));
    }
}
