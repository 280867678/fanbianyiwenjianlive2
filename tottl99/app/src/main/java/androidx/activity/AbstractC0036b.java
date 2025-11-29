package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: androidx.activity.b */
/* loaded from: classes.dex */
public abstract class AbstractC0036b {

    /* renamed from: a */
    private boolean f107a;

    /* renamed from: b */
    private CopyOnWriteArrayList<AbstractC0035a> f108b = new CopyOnWriteArrayList<>();

    public AbstractC0036b(boolean z) {
        this.f107a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo146a(AbstractC0035a abstractC0035a) {
        this.f108b.add(abstractC0035a);
    }

    /* renamed from: b */
    public abstract void mo147b();

    /* renamed from: c */
    public final boolean mo148c() {
        return this.f107a;
    }

    /* renamed from: d */
    public final void mo149d() {
        Iterator<AbstractC0035a> it = this.f108b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo150e(AbstractC0035a abstractC0035a) {
        this.f108b.remove(abstractC0035a);
    }

    /* renamed from: f */
    public final void mo151f(boolean z) {
        this.f107a = z;
    }
}
