package external.org.apache.commons.lang3.tuple;

import external.org.apache.commons.lang3.ObjectUtils;
import external.org.apache.commons.lang3.builder.CompareToBuilder;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class Pair<L, R> implements Map.Entry<L, R>, Comparable<Pair<L, R>>, Serializable {
    /* renamed from: a */
    public int compareTo(Pair<L, R> pair) {
        return new CompareToBuilder().m6031a(mo5943c(), pair.mo5943c()).m6031a(mo5942d(), pair.mo5942d()).m6038a();
    }

    /* renamed from: c */
    public abstract L mo5943c();

    /* renamed from: d */
    public abstract R mo5942d();

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return ObjectUtils.m6050a(getKey(), entry.getKey()) && ObjectUtils.m6050a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return mo5943c();
    }

    @Override // java.util.Map.Entry
    public R getValue() {
        return mo5942d();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i = 0;
        int hashCode = getKey() == null ? 0 : getKey().hashCode();
        if (getValue() != null) {
            i = getValue().hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(mo5943c());
        sb.append(',');
        sb.append(mo5942d());
        sb.append(')');
        return sb.toString();
    }
}
