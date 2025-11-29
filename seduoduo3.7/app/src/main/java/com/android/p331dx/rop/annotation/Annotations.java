package com.android.p331dx.rop.annotation;

import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.MutabilityControl;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.android.dx.rop.annotation.Annotations */
/* loaded from: classes.dex */
public final class Annotations extends MutabilityControl implements Comparable<Annotations> {

    /* renamed from: b */
    public static final Annotations f10472b = new Annotations();

    /* renamed from: c */
    public final TreeMap<CstType, Annotation> f10473c = new TreeMap<>();

    static {
        f10472b.mo33273j();
    }

    /* renamed from: a */
    public static Annotations m34068a(Annotations annotations, Annotations annotations2) {
        Annotations annotations3 = new Annotations();
        annotations3.m34070a(annotations);
        annotations3.m34070a(annotations2);
        annotations3.mo33273j();
        return annotations3;
    }

    /* renamed from: b */
    public int compareTo(Annotations annotations) {
        Iterator<Annotation> it = this.f10473c.values().iterator();
        Iterator<Annotation> it2 = annotations.f10473c.values().iterator();
        while (it.hasNext() && it2.hasNext()) {
            int a = it.next().compareTo(it2.next());
            if (a != 0) {
                return a;
            }
        }
        if (it.hasNext()) {
            return 1;
        }
        return it2.hasNext() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Annotations)) {
            return false;
        }
        return this.f10473c.equals(((Annotations) obj).f10473c);
    }

    public int hashCode() {
        return this.f10473c.hashCode();
    }

    /* renamed from: q */
    public Collection<Annotation> m34066q() {
        return Collections.unmodifiableCollection(this.f10473c.values());
    }

    public int size() {
        return this.f10473c.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("annotations{");
        boolean z = true;
        for (Annotation annotation : this.f10473c.values()) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(annotation.mo33264c());
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public static Annotations m34069a(Annotations annotations, Annotation annotation) {
        Annotations annotations2 = new Annotations();
        annotations2.m34070a(annotations);
        annotations2.m34071a(annotation);
        annotations2.mo33273j();
        return annotations2;
    }

    /* renamed from: a */
    public void m34071a(Annotation annotation) {
        m33272k();
        if (annotation != null) {
            CstType type = annotation.getType();
            if (!this.f10473c.containsKey(type)) {
                this.f10473c.put(type, annotation);
                return;
            }
            throw new IllegalArgumentException("duplicate type: " + type.mo33264c());
        }
        throw new NullPointerException("annotation == null");
    }

    /* renamed from: a */
    public void m34070a(Annotations annotations) {
        m33272k();
        if (annotations != null) {
            for (Annotation annotation : annotations.f10473c.values()) {
                m34071a(annotation);
            }
            return;
        }
        throw new NullPointerException("toAdd == null");
    }
}
