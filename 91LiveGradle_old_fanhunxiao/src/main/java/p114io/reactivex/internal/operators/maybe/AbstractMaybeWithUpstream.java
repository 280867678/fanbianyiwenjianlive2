package p114io.reactivex.internal.operators.maybe;

import p114io.reactivex.Maybe;
import p114io.reactivex.MaybeSource;
import p114io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.maybe.AbstractMaybeWithUpstream */
public abstract class AbstractMaybeWithUpstream<T, R> extends Maybe<R> implements HasUpstreamMaybeSource<T> {
    protected final MaybeSource<T> source;

    AbstractMaybeWithUpstream(MaybeSource<T> maybeSource) {
        this.source = maybeSource;
    }
}
