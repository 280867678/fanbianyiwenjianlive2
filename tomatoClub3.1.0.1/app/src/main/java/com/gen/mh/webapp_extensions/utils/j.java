package com.gen.mh.webapp_extensions.utils;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class j {
    private static ArrayList<j> b = new ArrayList<>();
    private ArrayList<a> a = new ArrayList<>();

    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    static {
        b.add(new j());
    }

    public j() {
        b(this);
    }

    static void a(j jVar) {
        if (jVar != null && b.contains(jVar)) {
            b.remove(jVar);
        }
    }

    public static j b() {
        ArrayList<j> arrayList = b;
        return arrayList.get(arrayList.size() - 1);
    }

    private static void b(j jVar) {
        if (jVar != null && !b.contains(jVar)) {
            b.add(jVar);
        }
    }

    public void a() {
        Iterator<a> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.a.clear();
        a(this);
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }
}
