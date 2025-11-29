package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: BaseSpringSystem.java */
/* renamed from: co  reason: default package */
/* loaded from: classes2.dex */
public class co {
    private final jo c;
    private final Map<String, fo> a = new HashMap();
    private final Set<fo> b = new CopyOnWriteArraySet();
    private final CopyOnWriteArraySet<lo> d = new CopyOnWriteArraySet<>();
    private boolean e = true;

    public co(jo joVar) {
        if (joVar != null) {
            this.c = joVar;
            this.c.a(this);
            return;
        }
        throw new IllegalArgumentException("springLooper is required");
    }

    public fo a() {
        fo foVar = new fo(this);
        a(foVar);
        return foVar;
    }

    public boolean b() {
        return this.e;
    }

    public void b(double d) {
        Iterator<lo> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().b(this);
        }
        a(d);
        if (this.b.isEmpty()) {
            this.e = true;
        }
        Iterator<lo> it3 = this.d.iterator();
        while (it3.hasNext()) {
            it3.next().a(this);
        }
        if (this.e) {
            this.c.b();
        }
    }

    void a(fo foVar) {
        if (foVar == null) {
            throw new IllegalArgumentException("spring is required");
        } else if (!this.a.containsKey(foVar.c())) {
            this.a.put(foVar.c(), foVar);
        } else {
            throw new IllegalArgumentException("spring is already registered");
        }
    }

    void a(double d) {
        for (fo foVar : this.b) {
            if (foVar.g()) {
                foVar.a(d / 1000.0d);
            } else {
                this.b.remove(foVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        fo foVar = this.a.get(str);
        if (foVar != null) {
            this.b.add(foVar);
            if (b()) {
                this.e = false;
                this.c.a();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("springId " + str + " does not reference a registered spring");
    }
}
