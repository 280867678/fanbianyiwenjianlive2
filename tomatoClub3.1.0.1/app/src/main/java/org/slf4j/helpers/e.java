package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.a;
import org.slf4j.b;
import org.slf4j.event.c;

/* compiled from: SubstituteLoggerFactory.java */
/* loaded from: classes2.dex */
public class e implements a {
    boolean a = false;
    final Map<String, d> b = new HashMap();
    final LinkedBlockingQueue<c> c = new LinkedBlockingQueue<>();

    @Override // org.slf4j.a
    public synchronized b a(String str) {
        d dVar;
        dVar = this.b.get(str);
        if (dVar == null) {
            dVar = new d(str, this.c, this.a);
            this.b.put(str, dVar);
        }
        return dVar;
    }

    public LinkedBlockingQueue<c> b() {
        return this.c;
    }

    public List<d> c() {
        return new ArrayList(this.b.values());
    }

    public void d() {
        this.a = true;
    }

    public void a() {
        this.b.clear();
        this.c.clear();
    }
}
