package com;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* compiled from: ۖۖۢۢۖۢۖۖۢۢۢۢۢۖۢۖۢۢۢۖۖۖۖۢۖۢۢۢۖۢ */
/* renamed from: com.ik */
/* loaded from: classes6.dex */
public final class C7691ik implements WildcardType, Serializable {
    public static final long serialVersionUID = 0;
    public final Type lowerBound;
    public final Type upperBound;

    public C7691ik(Type[] typeArr, Type[] typeArr2) {
        boolean z = true;
        C11458rl.m33498a(typeArr2.length <= 1);
        C11458rl.m33498a(typeArr.length == 1);
        if (typeArr2.length == 1) {
            C11458rl.m33504a(typeArr2[0]);
            C7692il.m44072b(typeArr2[0]);
            C11458rl.m33498a(typeArr[0] != Object.class ? false : z);
            this.lowerBound = C7692il.m44077a(typeArr2[0]);
            this.upperBound = Object.class;
            return;
        }
        C11458rl.m33504a(typeArr[0]);
        C7692il.m44072b(typeArr[0]);
        this.lowerBound = null;
        this.upperBound = C7692il.m44077a(typeArr[0]);
    }

    public boolean equals(Object obj) {
        return (obj instanceof WildcardType) && C7692il.m44073a(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.lowerBound;
        return type != null ? new Type[]{type} : C7692il.f25617a;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    public int hashCode() {
        Type type = this.lowerBound;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
    }

    public String toString() {
        Type type;
        StringBuilder sb;
        if (this.lowerBound != null) {
            sb = C7565hQ.m44562a("? super ");
            type = this.lowerBound;
        } else if (this.upperBound == Object.class) {
            return "?";
        } else {
            sb = C7565hQ.m44562a("? extends ");
            type = this.upperBound;
        }
        sb.append(C7692il.m44069d(type));
        return sb.toString();
    }
}
