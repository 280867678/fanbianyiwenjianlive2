package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.support.p019v4.util.ArrayMap;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.f */
/* loaded from: classes4.dex */
public class C5556f {

    /* renamed from: a */
    private final ArrayMap<AspectRatio, SortedSet<C5555e>> f16157a = new ArrayMap<>();

    /* renamed from: a */
    public boolean m51891a(C5555e eVar) {
        for (AspectRatio aspectRatio : this.f16157a.keySet()) {
            if (aspectRatio.m51976a(eVar)) {
                SortedSet<C5555e> sortedSet = this.f16157a.get(aspectRatio);
                if (sortedSet.contains(eVar)) {
                    return false;
                }
                sortedSet.add(eVar);
                return true;
            }
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(eVar);
        this.f16157a.put(AspectRatio.m51978a(eVar.m51896a(), eVar.m51894b()), treeSet);
        return true;
    }

    /* renamed from: a */
    public void m51892a(AspectRatio aspectRatio) {
        this.f16157a.remove(aspectRatio);
    }

    /* renamed from: a */
    public Set<AspectRatio> m51893a() {
        return this.f16157a.keySet();
    }

    /* renamed from: b */
    public SortedSet<C5555e> m51889b(AspectRatio aspectRatio) {
        return this.f16157a.get(aspectRatio);
    }

    /* renamed from: b */
    public void m51890b() {
        this.f16157a.clear();
    }
}
