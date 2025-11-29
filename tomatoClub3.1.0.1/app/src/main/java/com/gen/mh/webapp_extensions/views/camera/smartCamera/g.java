package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.support.v4.util.ArrayMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class g {
    private final ArrayMap<a, SortedSet<f>> a = new ArrayMap<>();

    public Set<a> a() {
        return this.a.keySet();
    }

    public void a(a aVar) {
        this.a.remove(aVar);
    }

    public boolean a(f fVar) {
        for (a aVar : this.a.keySet()) {
            if (aVar.a(fVar)) {
                SortedSet<f> sortedSet = this.a.get(aVar);
                if (sortedSet.contains(fVar)) {
                    return false;
                }
                sortedSet.add(fVar);
                return true;
            }
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(fVar);
        this.a.put(a.a(fVar.a(), fVar.b()), treeSet);
        return true;
    }

    public SortedSet<f> b(a aVar) {
        return this.a.get(aVar);
    }

    public void b() {
        this.a.clear();
    }
}
