package com.google.gson.internal.m;

import com.google.gson.e;
import com.google.gson.internal.m.i;
import com.google.gson.s;
import com.google.gson.stream.a;
import com.google.gson.stream.c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* loaded from: classes.dex */
public final class m<T> extends s<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e f7269a;

    /* renamed from: b  reason: collision with root package name */
    private final s<T> f7270b;

    /* renamed from: c  reason: collision with root package name */
    private final Type f7271c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(e eVar, s<T> sVar, Type type) {
        this.f7269a = eVar;
        this.f7270b = sVar;
        this.f7271c = type;
    }

    @Override // com.google.gson.s
    public T a(a aVar) throws IOException {
        return this.f7270b.a(aVar);
    }

    @Override // com.google.gson.s
    public void a(c cVar, T t) throws IOException {
        s<T> sVar = this.f7270b;
        Type a2 = a(this.f7271c, t);
        if (a2 != this.f7271c) {
            sVar = this.f7269a.a((com.google.gson.u.a) com.google.gson.u.a.b(a2));
            if (sVar instanceof i.b) {
                s<T> sVar2 = this.f7270b;
                if (!(sVar2 instanceof i.b)) {
                    sVar = sVar2;
                }
            }
        }
        sVar.a(cVar, (c) t);
    }

    private Type a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }
}
