package androidx.core.location;

import androidx.core.location.LocationManagerCompat;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: lambda */
/* renamed from: androidx.core.location.-$$Lambda$LocationManagerCompat$LocationListenerTransport$QJAWzn5huAZOFDXXrtzdeajRRuc  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$LocationManagerCompat$LocationListenerTransport$QJAWzn5huAZOFDXXrtzdeajRRuc implements Predicate {
    public static final /* synthetic */ $$Lambda$LocationManagerCompat$LocationListenerTransport$QJAWzn5huAZOFDXXrtzdeajRRuc INSTANCE = new $$Lambda$LocationManagerCompat$LocationListenerTransport$QJAWzn5huAZOFDXXrtzdeajRRuc();

    private /* synthetic */ $$Lambda$LocationManagerCompat$LocationListenerTransport$QJAWzn5huAZOFDXXrtzdeajRRuc() {
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return LocationManagerCompat.LocationListenerTransport.lambda$unregister$1((WeakReference) obj);
    }
}
