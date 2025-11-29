package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.type.a */
/* loaded from: classes3.dex */
public final class C5086a {

    /* renamed from: a */
    protected final C5086a f15031a;

    /* renamed from: b */
    protected final Class<?> f15032b;

    /* renamed from: c */
    private ArrayList<ResolvedRecursiveType> f15033c;

    public C5086a(Class<?> cls) {
        this(null, cls);
    }

    private C5086a(C5086a aVar, Class<?> cls) {
        this.f15031a = aVar;
        this.f15032b = cls;
    }

    /* renamed from: a */
    public C5086a m52852a(Class<?> cls) {
        return new C5086a(this, cls);
    }

    /* renamed from: a */
    public void m52853a(ResolvedRecursiveType resolvedRecursiveType) {
        if (this.f15033c == null) {
            this.f15033c = new ArrayList<>();
        }
        this.f15033c.add(resolvedRecursiveType);
    }

    /* renamed from: a */
    public void m52854a(JavaType javaType) {
        ArrayList<ResolvedRecursiveType> arrayList = this.f15033c;
        if (arrayList != null) {
            Iterator<ResolvedRecursiveType> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().setReference(javaType);
            }
        }
    }

    /* renamed from: b */
    public C5086a m52851b(Class<?> cls) {
        if (this.f15032b == cls) {
            return this;
        }
        for (C5086a aVar = this.f15031a; aVar != null; aVar = aVar.f15031a) {
            if (aVar.f15032b == cls) {
                return aVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ClassStack (self-refs: ");
        ArrayList<ResolvedRecursiveType> arrayList = this.f15033c;
        sb.append(arrayList == null ? "0" : String.valueOf(arrayList.size()));
        sb.append(')');
        for (C5086a aVar = this; aVar != null; aVar = aVar.f15031a) {
            sb.append(' ');
            sb.append(aVar.f15032b.getName());
        }
        sb.append(']');
        return sb.toString();
    }
}
