package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public class CycleDetector {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-components@@16.0.0 */
    /* loaded from: classes2.dex */
    public static class ComponentNode {

        /* renamed from: a */
        public final Component<?> f26789a;

        /* renamed from: b */
        public final Set<ComponentNode> f26790b = new HashSet();

        /* renamed from: c */
        public final Set<ComponentNode> f26791c = new HashSet();

        public ComponentNode(Component<?> component) {
            this.f26789a = component;
        }

        /* renamed from: a */
        public void m16587a(ComponentNode componentNode) {
            this.f26790b.add(componentNode);
        }

        /* renamed from: b */
        public void m16585b(ComponentNode componentNode) {
            this.f26791c.add(componentNode);
        }

        /* renamed from: c */
        public void m16583c(ComponentNode componentNode) {
            this.f26791c.remove(componentNode);
        }

        /* renamed from: d */
        public boolean m16582d() {
            return this.f26791c.isEmpty();
        }

        /* renamed from: a */
        public Component<?> m16588a() {
            return this.f26789a;
        }

        /* renamed from: b */
        public Set<ComponentNode> m16586b() {
            return this.f26790b;
        }

        /* renamed from: c */
        public boolean m16584c() {
            return this.f26790b.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-components@@16.0.0 */
    /* loaded from: classes2.dex */
    public static class Dep {

        /* renamed from: a */
        public final Class<?> f26792a;

        /* renamed from: b */
        public final boolean f26793b;

        public boolean equals(Object obj) {
            if (!(obj instanceof Dep)) {
                return false;
            }
            Dep dep = (Dep) obj;
            return dep.f26792a.equals(this.f26792a) && dep.f26793b == this.f26793b;
        }

        public int hashCode() {
            return ((this.f26792a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f26793b).hashCode();
        }

        public Dep(Class<?> cls, boolean z) {
            this.f26792a = cls;
            this.f26793b = z;
        }
    }

    /* renamed from: a */
    public static void m16591a(List<Component<?>> list) {
        Set<ComponentNode> b = m16589b(list);
        Set<ComponentNode> a = m16590a(b);
        int i = 0;
        while (!a.isEmpty()) {
            ComponentNode next = a.iterator().next();
            a.remove(next);
            i++;
            for (ComponentNode componentNode : next.m16586b()) {
                componentNode.m16583c(next);
                if (componentNode.m16582d()) {
                    a.add(componentNode);
                }
            }
        }
        if (i != list.size()) {
            ArrayList arrayList = new ArrayList();
            for (ComponentNode componentNode2 : b) {
                if (!componentNode2.m16582d() && !componentNode2.m16584c()) {
                    arrayList.add(componentNode2.m16588a());
                }
            }
            throw new DependencyCycleException(arrayList);
        }
    }

    /* renamed from: b */
    public static Set<ComponentNode> m16589b(List<Component<?>> list) {
        Set<ComponentNode> set;
        HashMap hashMap = new HashMap(list.size());
        for (Component<?> component : list) {
            ComponentNode componentNode = new ComponentNode(component);
            for (Class<? super Object> cls : component.m16622c()) {
                Dep dep = new Dep(cls, !component.m16617g());
                if (!hashMap.containsKey(dep)) {
                    hashMap.put(dep, new HashSet());
                }
                Set set2 = (Set) hashMap.get(dep);
                if (set2.isEmpty() || dep.f26793b) {
                    set2.add(componentNode);
                } else {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
            }
        }
        for (Set<ComponentNode> set3 : hashMap.values()) {
            for (ComponentNode componentNode2 : set3) {
                for (Dependency dependency : componentNode2.m16588a().m16631a()) {
                    if (dependency.m16578b() && (set = (Set) hashMap.get(new Dep(dependency.m16580a(), dependency.m16574d()))) != null) {
                        for (ComponentNode componentNode3 : set) {
                            componentNode2.m16587a(componentNode3);
                            componentNode3.m16585b(componentNode2);
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        return hashSet;
    }

    /* renamed from: a */
    public static Set<ComponentNode> m16590a(Set<ComponentNode> set) {
        HashSet hashSet = new HashSet();
        for (ComponentNode componentNode : set) {
            if (componentNode.m16582d()) {
                hashSet.add(componentNode);
            }
        }
        return hashSet;
    }
}
