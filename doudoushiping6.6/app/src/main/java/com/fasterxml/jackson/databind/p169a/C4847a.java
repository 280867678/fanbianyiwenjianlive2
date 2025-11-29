package com.fasterxml.jackson.databind.p169a;

import com.fasterxml.jackson.annotation.AbstractC4765z;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;

@Deprecated
/* renamed from: com.fasterxml.jackson.databind.a.a */
/* loaded from: classes3.dex */
public class C4847a {

    /* renamed from: a */
    private final C5040q f14514a;

    @JsonCreator
    public C4847a(C5040q qVar) {
        this.f14514a = qVar;
    }

    @AbstractC4765z
    /* renamed from: a */
    public C5040q m53864a() {
        return this.f14514a;
    }

    public String toString() {
        return this.f14514a.toString();
    }

    public int hashCode() {
        return this.f14514a.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C4847a)) {
            return false;
        }
        C4847a aVar = (C4847a) obj;
        C5040q qVar = this.f14514a;
        if (qVar == null) {
            return aVar.f14514a == null;
        }
        return qVar.equals(aVar.f14514a);
    }

    /* renamed from: b */
    public static AbstractC4920e m53863b() {
        C5040q objectNode = JsonNodeFactory.instance.objectNode();
        objectNode.m53087a("type", "any");
        return objectNode;
    }
}
