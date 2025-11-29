package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.activity.b */
/* loaded from: classes.dex */
public abstract class OnBackPressedCallback {

    /* renamed from: a */
    private boolean f55a;

    /* renamed from: b */
    private CopyOnWriteArrayList<Cancellable> f56b = new CopyOnWriteArrayList<>();

    @MainThread
    /* renamed from: c */
    public abstract void mo33879c();

    public OnBackPressedCallback(boolean z) {
        this.f55a = z;
    }

    @MainThread
    /* renamed from: a */
    public final void m38909a(boolean z) {
        this.f55a = z;
    }

    @MainThread
    /* renamed from: a */
    public final boolean m38911a() {
        return this.f55a;
    }

    @MainThread
    /* renamed from: b */
    public final void m38908b() {
        Iterator<Cancellable> it = this.f56b.iterator();
        while (it.hasNext()) {
            it.next().mo38912a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m38910a(@NonNull Cancellable aVar) {
        this.f56b.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m38907b(@NonNull Cancellable aVar) {
        this.f56b.remove(aVar);
    }
}
