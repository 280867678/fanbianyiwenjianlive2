package android.arch.lifecycle;

import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
public abstract class Lifecycle {

    /* loaded from: classes3.dex */
    public enum Event {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY
    }

    @AbstractC0205ac
    @AbstractC0208af
    /* renamed from: a */
    public abstract State mo72528a();

    @AbstractC0205ac
    /* renamed from: a */
    public abstract void mo72524a(@AbstractC0208af AbstractC0033d dVar);

    @AbstractC0205ac
    /* renamed from: b */
    public abstract void mo72519b(@AbstractC0208af AbstractC0033d dVar);

    /* loaded from: classes3.dex */
    public enum State {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public boolean isAtLeast(@AbstractC0208af State state) {
            return compareTo(state) >= 0;
        }
    }
}
