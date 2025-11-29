package p007c;

/* renamed from: c.h */
/* loaded from: classes.dex */
public class TaskCompletionSource<TResult> {

    /* renamed from: a */
    public final Task<TResult> f125a = new Task<>();

    /* renamed from: a */
    public Task<TResult> m21504a() {
        return this.f125a;
    }

    /* renamed from: b */
    public boolean m21499b(TResult tresult) {
        return this.f125a.m21521a((Task<TResult>) tresult);
    }

    /* renamed from: c */
    public boolean m21498c() {
        return this.f125a.m21507g();
    }

    /* renamed from: a */
    public void m21502a(TResult tresult) {
        if (!m21499b((TaskCompletionSource<TResult>) tresult)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    /* renamed from: b */
    public boolean m21500b(Exception exc) {
        return this.f125a.m21522a(exc);
    }

    /* renamed from: b */
    public void m21501b() {
        if (!m21498c()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    /* renamed from: a */
    public void m21503a(Exception exc) {
        if (!m21500b(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }
}
