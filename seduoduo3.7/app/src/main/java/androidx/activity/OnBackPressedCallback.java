package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class OnBackPressedCallback {

    /* renamed from: a */
    public boolean f45a;

    /* renamed from: b */
    public CopyOnWriteArrayList<Cancellable> f46b = new CopyOnWriteArrayList<>();

    public OnBackPressedCallback(boolean z) {
        this.f45a = z;
    }

    @MainThread
    /* renamed from: a */
    public abstract void mo38479a();

    @MainThread
    /* renamed from: a */
    public final void m42789a(boolean z) {
        this.f45a = z;
    }

    @MainThread
    /* renamed from: b */
    public final boolean m42788b() {
        return this.f45a;
    }

    @MainThread
    /* renamed from: c */
    public final void m42786c() {
        Iterator<Cancellable> it = this.f46b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* renamed from: a */
    public void m42790a(@NonNull Cancellable cancellable) {
        this.f46b.add(cancellable);
    }

    /* renamed from: b */
    public void m42787b(@NonNull Cancellable cancellable) {
        this.f46b.remove(cancellable);
    }
}
