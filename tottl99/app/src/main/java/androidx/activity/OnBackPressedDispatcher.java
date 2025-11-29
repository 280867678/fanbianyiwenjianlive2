package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a */
    private final Runnable f99a;

    /* renamed from: b */
    final ArrayDeque<AbstractC0036b> f100b = new ArrayDeque<>();

    /* renamed from: androidx.activity.OnBackPressedDispatcher$LifecycleOnBackPressedCancellable */
    /* loaded from: classes.dex */
    public class C7843xa8009b7a implements AbstractC0608f, AbstractC0035a {

        /* renamed from: a */
        private final AbstractC0605e f101a;

        /* renamed from: b */
        private final AbstractC0036b f102b;

        /* renamed from: c */
        private AbstractC0035a f103c;

        C7843xa8009b7a(AbstractC0605e abstractC0605e, AbstractC0036b abstractC0036b) {
            OnBackPressedDispatcher.this = r1;
            this.f101a = abstractC0605e;
            this.f102b = abstractC0036b;
            abstractC0605e.mo3578a(this);
        }

        @Override // androidx.lifecycle.AbstractC0608f
        /* renamed from: c */
        public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
            if (enumC0606a == AbstractC0605e.EnumC0606a.ON_START) {
                this.f103c = OnBackPressedDispatcher.this.mo143b(this.f102b);
            } else if (enumC0606a != AbstractC0605e.EnumC0606a.ON_STOP) {
                if (enumC0606a != AbstractC0605e.EnumC0606a.ON_DESTROY) {
                    return;
                }
                cancel();
            } else {
                AbstractC0035a abstractC0035a = this.f103c;
                if (abstractC0035a == null) {
                    return;
                }
                abstractC0035a.cancel();
            }
        }

        @Override // androidx.activity.AbstractC0035a
        public void cancel() {
            this.f101a.mo3580c(this);
            this.f102b.mo150e(this);
            AbstractC0035a abstractC0035a = this.f103c;
            if (abstractC0035a != null) {
                abstractC0035a.cancel();
                this.f103c = null;
            }
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    /* loaded from: classes.dex */
    public class C0034a implements AbstractC0035a {

        /* renamed from: a */
        private final AbstractC0036b f105a;

        C0034a(AbstractC0036b abstractC0036b) {
            OnBackPressedDispatcher.this = r1;
            this.f105a = abstractC0036b;
        }

        @Override // androidx.activity.AbstractC0035a
        public void cancel() {
            OnBackPressedDispatcher.this.f100b.remove(this.f105a);
            this.f105a.mo150e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f99a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public void mo142a(AbstractC0610h abstractC0610h, AbstractC0036b abstractC0036b) {
        AbstractC0605e lifecycle = abstractC0610h.getLifecycle();
        if (lifecycle.mo3579b() == AbstractC0605e.EnumC0607b.DESTROYED) {
            return;
        }
        abstractC0036b.mo146a(new C7843xa8009b7a(lifecycle, abstractC0036b));
    }

    /* renamed from: b */
    AbstractC0035a mo143b(AbstractC0036b abstractC0036b) {
        this.f100b.add(abstractC0036b);
        C0034a c0034a = new C0034a(abstractC0036b);
        abstractC0036b.mo146a(c0034a);
        return c0034a;
    }

    /* renamed from: c */
    public void mo144c() {
        Iterator<AbstractC0036b> descendingIterator = this.f100b.descendingIterator();
        while (descendingIterator.hasNext()) {
            AbstractC0036b next = descendingIterator.next();
            if (next.mo148c()) {
                next.mo147b();
                return;
            }
        }
        Runnable runnable = this.f99a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
