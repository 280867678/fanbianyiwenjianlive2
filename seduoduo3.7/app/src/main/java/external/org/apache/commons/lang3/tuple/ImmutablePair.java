package external.org.apache.commons.lang3.tuple;

/* loaded from: classes2.dex */
public final class ImmutablePair<L, R> extends Pair<L, R> {

    /* renamed from: a */
    public final L f35338a;

    /* renamed from: b */
    public final R f35339b;

    @Override // external.org.apache.commons.lang3.tuple.Pair
    /* renamed from: c */
    public L mo5943c() {
        return this.f35338a;
    }

    @Override // external.org.apache.commons.lang3.tuple.Pair
    /* renamed from: d */
    public R mo5942d() {
        return this.f35339b;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r) {
        throw new UnsupportedOperationException();
    }
}
