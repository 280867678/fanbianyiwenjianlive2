package com.android.p331dx;

import com.android.p331dx.rop.type.StdTypeList;
import java.util.Arrays;

/* renamed from: com.android.dx.TypeList */
/* loaded from: classes.dex */
public final class TypeList {

    /* renamed from: a */
    public final TypeId<?>[] f9266a;

    /* renamed from: b */
    public final StdTypeList f9267b;

    public TypeList(TypeId<?>[] typeIdArr) {
        this.f9266a = (TypeId[]) typeIdArr.clone();
        this.f9267b = new StdTypeList(typeIdArr.length);
        for (int i = 0; i < typeIdArr.length; i++) {
            this.f9267b.m33741a(i, typeIdArr[i].f9264n);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof TypeList) && Arrays.equals(((TypeList) obj).f9266a, this.f9266a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f9266a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f9266a.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(this.f9266a[i]);
        }
        return sb.toString();
    }
}
