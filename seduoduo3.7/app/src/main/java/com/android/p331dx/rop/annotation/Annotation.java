package com.android.p331dx.rop.annotation;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.MutabilityControl;
import com.android.p331dx.util.ToHuman;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* renamed from: com.android.dx.rop.annotation.Annotation */
/* loaded from: classes.dex */
public final class Annotation extends MutabilityControl implements Comparable<Annotation>, ToHuman {

    /* renamed from: b */
    public final CstType f10463b;

    /* renamed from: c */
    public final AnnotationVisibility f10464c;

    /* renamed from: d */
    public final TreeMap<CstString, NameValuePair> f10465d;

    public Annotation(CstType cstType, AnnotationVisibility annotationVisibility) {
        if (cstType == null) {
            throw new NullPointerException("type == null");
        } else if (annotationVisibility != null) {
            this.f10463b = cstType;
            this.f10464c = annotationVisibility;
            this.f10465d = new TreeMap<>();
        } else {
            throw new NullPointerException("visibility == null");
        }
    }

    /* renamed from: a */
    public int compareTo(Annotation annotation) {
        int a = this.f10463b.compareTo((Constant) annotation.f10463b);
        if (a != 0) {
            return a;
        }
        int compareTo = this.f10464c.compareTo(annotation.f10464c);
        if (compareTo != 0) {
            return compareTo;
        }
        Iterator<NameValuePair> it = this.f10465d.values().iterator();
        Iterator<NameValuePair> it2 = annotation.f10465d.values().iterator();
        while (it.hasNext() && it2.hasNext()) {
            int a2 = it.next().compareTo(it2.next());
            if (a2 != 0) {
                return a2;
            }
        }
        if (it.hasNext()) {
            return 1;
        }
        return it2.hasNext() ? -1 : 0;
    }

    /* renamed from: b */
    public void m34074b(NameValuePair nameValuePair) {
        m33272k();
        if (nameValuePair != null) {
            this.f10465d.put(nameValuePair.m34063a(), nameValuePair);
            return;
        }
        throw new NullPointerException("pair == null");
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10464c.mo33264c());
        sb.append("-annotation ");
        sb.append(this.f10463b.mo33264c());
        sb.append(" {");
        boolean z = true;
        for (NameValuePair nameValuePair : this.f10465d.values()) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(nameValuePair.m34063a().mo33264c());
            sb.append(": ");
            sb.append(nameValuePair.m34061c().mo33264c());
        }
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Annotation)) {
            return false;
        }
        Annotation annotation = (Annotation) obj;
        if (!this.f10463b.equals(annotation.f10463b) || this.f10464c != annotation.f10464c) {
            return false;
        }
        return this.f10465d.equals(annotation.f10465d);
    }

    public CstType getType() {
        return this.f10463b;
    }

    public int hashCode() {
        return (((this.f10463b.hashCode() * 31) + this.f10465d.hashCode()) * 31) + this.f10464c.hashCode();
    }

    /* renamed from: q */
    public Collection<NameValuePair> m34073q() {
        return Collections.unmodifiableCollection(this.f10465d.values());
    }

    /* renamed from: r */
    public AnnotationVisibility m34072r() {
        return this.f10464c;
    }

    public String toString() {
        return mo33264c();
    }

    /* renamed from: a */
    public void m34075a(NameValuePair nameValuePair) {
        m33272k();
        if (nameValuePair != null) {
            CstString a = nameValuePair.m34063a();
            if (this.f10465d.get(a) == null) {
                this.f10465d.put(a, nameValuePair);
                return;
            }
            throw new IllegalArgumentException("name already added: " + a);
        }
        throw new NullPointerException("pair == null");
    }
}
