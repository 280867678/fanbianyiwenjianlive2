package c;

/* compiled from: TaskCompletionSource.java */
/* loaded from: classes.dex */
public class h<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final g<TResult> f65a = new g<>();

    public g<TResult> a() {
        return this.f65a;
    }

    public boolean b(TResult tresult) {
        return this.f65a.a((g<TResult>) tresult);
    }

    public boolean c() {
        return this.f65a.g();
    }

    public void a(TResult tresult) {
        if (!b((h<TResult>) tresult)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean b(Exception exc) {
        return this.f65a.a(exc);
    }

    public void b() {
        if (!c()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void a(Exception exc) {
        if (!b(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }
}
