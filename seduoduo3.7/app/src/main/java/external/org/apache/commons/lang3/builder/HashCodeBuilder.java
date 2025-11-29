package external.org.apache.commons.lang3.builder;

import java.util.Set;

/* loaded from: classes2.dex */
public class HashCodeBuilder implements Builder<Integer> {

    /* renamed from: a */
    public static final ThreadLocal<Set<IDKey>> f35297a = new ThreadLocal<>();

    /* renamed from: b */
    public final int f35298b = 37;

    /* renamed from: c */
    public int f35299c;

    public HashCodeBuilder() {
        this.f35299c = 0;
        this.f35299c = 17;
    }

    /* renamed from: a */
    public int m6018a() {
        return this.f35299c;
    }

    public int hashCode() {
        return m6018a();
    }
}
