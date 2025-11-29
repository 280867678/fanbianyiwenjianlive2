package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a */
    private final Runnable f99a;

    /* renamed from: b */
    final ArrayDeque<AbstractC0046b> f100b = new ArrayDeque<>();

    /* renamed from: androidx.activity.OnBackPressedDispatcher$LifecycleOnBackPressedCancellable */
    /* loaded from: classes.dex */
    public class C0043xa8009b7a implements AbstractC0621f, AbstractC0045a {

        /* renamed from: a */
        private final AbstractC0618e f101a;

        /* renamed from: b */
        private final AbstractC0046b f102b;

        /* renamed from: c */
        private AbstractC0045a f103c;

        C0043xa8009b7a(AbstractC0618e abstractC0618e, AbstractC0046b abstractC0046b) {
            OnBackPressedDispatcher.this = r1;
            this.f101a = abstractC0618e;
            this.f102b = abstractC0046b;
            abstractC0618e.mo24997a(this);
        }

        @Override // androidx.lifecycle.AbstractC0621f
        /* renamed from: c */
        public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
            if (enumC0619a == AbstractC0618e.EnumC0619a.ON_START) {
                this.f103c = OnBackPressedDispatcher.this.m27521b(this.f102b);
            } else if (enumC0619a != AbstractC0618e.EnumC0619a.ON_STOP) {
                if (enumC0619a != AbstractC0618e.EnumC0619a.ON_DESTROY) {
                    return;
                }
                cancel();
            } else {
                AbstractC0045a abstractC0045a = this.f103c;
                if (abstractC0045a == null) {
                    return;
                }
                abstractC0045a.cancel();
            }
        }

        @Override // androidx.activity.AbstractC0045a
        public void cancel() {
            this.f101a.mo24995c(this);
            this.f102b.m27516e(this);
            AbstractC0045a abstractC0045a = this.f103c;
            if (abstractC0045a != null) {
                abstractC0045a.cancel();
                this.f103c = null;
            }
        }
    }

    /* renamed from: androidx.activity.OnBackPressedDispatcher$a */
    /* loaded from: classes.dex */
    public class C0044a implements AbstractC0045a {

        /* renamed from: a */
        private final AbstractC0046b f105a;

        C0044a(AbstractC0046b abstractC0046b) {
            OnBackPressedDispatcher.this = r1;
            this.f105a = abstractC0046b;
        }

        @Override // androidx.activity.AbstractC0045a
        public void cancel() {
            OnBackPressedDispatcher.this.f100b.remove(this.f105a);
            this.f105a.m27516e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f99a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public void m27522a(AbstractC0623h abstractC0623h, AbstractC0046b abstractC0046b) {
        AbstractC0618e lifecycle = abstractC0623h.getLifecycle();
        if (lifecycle.mo24996b() == AbstractC0618e.EnumC0620b.DESTROYED) {
            return;
        }
        abstractC0046b.m27519a(new C0043xa8009b7a(lifecycle, abstractC0046b));
    }

    /* renamed from: b */
    AbstractC0045a m27521b(AbstractC0046b abstractC0046b) {
        this.f100b.add(abstractC0046b);
        C0044a c0044a = new C0044a(abstractC0046b);
        abstractC0046b.m27519a(c0044a);
        return c0044a;
    }

    /* renamed from: c */
    public void m27520c() {
        Iterator<AbstractC0046b> descendingIterator = this.f100b.descendingIterator();
        while (descendingIterator.hasNext()) {
            AbstractC0046b next = descendingIterator.next();
            if (next.m27518c()) {
                next.mo25162b();
                return;
            }
        }
        Runnable runnable = this.f99a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
