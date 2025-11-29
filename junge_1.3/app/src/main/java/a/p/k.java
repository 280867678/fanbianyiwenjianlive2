package a.p;

import a.p.p;
import android.os.Bundle;
import b.a.a.a.a;

@p.b("navigation")
/* loaded from: classes.dex */
public class k extends p<j> {

    /* renamed from: a  reason: collision with root package name */
    public final q f1205a;

    public k(q qVar) {
        this.f1205a = qVar;
    }

    @Override // a.p.p
    public j a() {
        return new j(this);
    }

    @Override // a.p.p
    public i b(j jVar, Bundle bundle, n nVar, p.a aVar) {
        String str;
        j jVar2 = jVar;
        int i = jVar2.j;
        if (i == 0) {
            StringBuilder i2 = a.i("no start destination defined via app:startDestination for ");
            int i3 = jVar2.f1195d;
            if (i3 != 0) {
                if (jVar2.f1196e == null) {
                    jVar2.f1196e = Integer.toString(i3);
                }
                str = jVar2.f1196e;
            } else {
                str = "the root navigation";
            }
            i2.append(str);
            throw new IllegalStateException(i2.toString());
        }
        i h = jVar2.h(i, false);
        if (h != null) {
            return this.f1205a.c(h.f1193b).b(h, h.a(bundle), nVar, aVar);
        }
        if (jVar2.k == null) {
            jVar2.k = Integer.toString(jVar2.j);
        }
        throw new IllegalArgumentException(a.f("navigation destination ", jVar2.k, " is not a direct child of this NavGraph"));
    }

    @Override // a.p.p
    public boolean e() {
        return true;
    }
}
