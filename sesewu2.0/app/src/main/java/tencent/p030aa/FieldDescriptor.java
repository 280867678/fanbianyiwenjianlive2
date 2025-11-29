package tencent.p030aa;

import java.util.Collections;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: tencent.aa.d */
/* loaded from: classes.dex */
public final class FieldDescriptor {

    /* renamed from: a */
    public final String f5440a;

    /* renamed from: b */
    public final Map<Class<?>, Object> f5441b;

    public FieldDescriptor(String str, Map<Class<?>, Object> map) {
        this.f5440a = str;
        this.f5441b = map;
    }

    /* renamed from: a */
    public static FieldDescriptor m9901a(String str) {
        return new FieldDescriptor(str, Collections.emptyMap());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FieldDescriptor)) {
            return false;
        }
        FieldDescriptor dVar = (FieldDescriptor) obj;
        return this.f5440a.equals(dVar.f5440a) && this.f5441b.equals(dVar.f5441b);
    }

    public int hashCode() {
        return this.f5441b.hashCode() + (this.f5440a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FieldDescriptor{name=");
        T.append(this.f5440a);
        T.append(", properties=");
        T.append(this.f5441b.values());
        T.append("}");
        return T.toString();
    }

    public FieldDescriptor(String str, Map map, C0866a aVar) {
        this.f5440a = str;
        this.f5441b = map;
    }
}
