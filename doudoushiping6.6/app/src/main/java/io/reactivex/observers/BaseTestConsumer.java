package io.reactivex.observers;

import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.exoplayer2.C6240h;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.C18589y;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.observers.BaseTestConsumer;
import io.reactivex.p468c.AbstractC17784r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements AbstractC17789b {

    /* renamed from: d */
    protected long f59016d;

    /* renamed from: e */
    protected Thread f59017e;

    /* renamed from: f */
    protected boolean f59018f;

    /* renamed from: g */
    protected int f59019g;

    /* renamed from: h */
    protected int f59020h;

    /* renamed from: i */
    protected CharSequence f59021i;

    /* renamed from: j */
    protected boolean f59022j;

    /* renamed from: b */
    protected final List<T> f59014b = new VolatileSizeArrayList();

    /* renamed from: c */
    protected final List<Throwable> f59015c = new VolatileSizeArrayList();

    /* renamed from: a */
    protected final CountDownLatch f59013a = new CountDownLatch(1);

    /* renamed from: q */
    public abstract U mo15557q();

    /* renamed from: r */
    public abstract U mo15556r();

    /* renamed from: a */
    public final Thread m16018a() {
        return this.f59017e;
    }

    /* renamed from: b */
    public final List<T> m15999b() {
        return this.f59014b;
    }

    /* renamed from: c */
    public final List<Throwable> m15990c() {
        return this.f59015c;
    }

    /* renamed from: d */
    public final long m15985d() {
        return this.f59016d;
    }

    /* renamed from: e */
    public final boolean m15984e() {
        return this.f59013a.getCount() == 0;
    }

    /* renamed from: f */
    public final int m15983f() {
        return this.f59014b.size();
    }

    /* renamed from: g */
    public final int m15982g() {
        return this.f59015c.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AssertionError m16003a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 64);
        sb.append(str);
        sb.append(" (");
        sb.append("latch = ");
        sb.append(this.f59013a.getCount());
        sb.append(", ");
        sb.append("values = ");
        sb.append(this.f59014b.size());
        sb.append(", ");
        sb.append("errors = ");
        sb.append(this.f59015c.size());
        sb.append(", ");
        sb.append("completions = ");
        sb.append(this.f59016d);
        if (this.f59022j) {
            sb.append(", timeout!");
        }
        if (isDisposed()) {
            sb.append(", disposed!");
        }
        CharSequence charSequence = this.f59021i;
        if (charSequence != null) {
            sb.append(", tag = ");
            sb.append(charSequence);
        }
        sb.append(')');
        AssertionError assertionError = new AssertionError(sb.toString());
        if (!this.f59015c.isEmpty()) {
            if (this.f59015c.size() == 1) {
                assertionError.initCause(this.f59015c.get(0));
            } else {
                assertionError.initCause(new CompositeException(this.f59015c));
            }
        }
        return assertionError;
    }

    /* renamed from: h */
    public final U m15981h() throws InterruptedException {
        if (this.f59013a.getCount() == 0) {
            return this;
        }
        this.f59013a.await();
        return this;
    }

    /* renamed from: a */
    public final boolean m16012a(long j, TimeUnit timeUnit) throws InterruptedException {
        boolean z = this.f59013a.getCount() == 0 || this.f59013a.await(j, timeUnit);
        this.f59022j = !z;
        return z;
    }

    /* renamed from: i */
    public final U m15980i() {
        long j = this.f59016d;
        if (j == 0) {
            throw m16003a("Not completed");
        } else if (j <= 1) {
            return this;
        } else {
            throw m16003a("Multiple completions: " + j);
        }
    }

    /* renamed from: j */
    public final U m15979j() {
        long j = this.f59016d;
        if (j == 1) {
            throw m16003a("Completed!");
        } else if (j <= 1) {
            return this;
        } else {
            throw m16003a("Multiple completions: " + j);
        }
    }

    /* renamed from: k */
    public final U m15978k() {
        if (this.f59015c.size() == 0) {
            return this;
        }
        throw m16003a("Error(s) present: " + this.f59015c);
    }

    /* renamed from: a */
    public final U m16002a(Throwable th) {
        return m16011a(Functions.m16964c(th));
    }

    /* renamed from: a */
    public final U m16008a(Class<? extends Throwable> cls) {
        return m16011a(Functions.m16968b((Class) cls));
    }

    /* renamed from: a */
    public final U m16011a(AbstractC17784r<Throwable> rVar) {
        int size = this.f59015c.size();
        if (size != 0) {
            boolean z = false;
            Iterator<Throwable> it2 = this.f59015c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                try {
                    if (rVar.test(it2.next())) {
                        z = true;
                        break;
                    }
                } catch (Exception e) {
                    throw ExceptionHelper.m16589a(e);
                }
            }
            if (!z) {
                throw m16003a("Error not present");
            } else if (size == 1) {
                return this;
            } else {
                throw m16003a("Error present but other errors as well");
            }
        } else {
            throw m16003a("No errors");
        }
    }

    /* renamed from: a */
    public final U m16004a(T t) {
        if (this.f59014b.size() == 1) {
            T t2 = this.f59014b.get(0);
            if (C17871a.m16932a(t, t2)) {
                return this;
            }
            throw m16003a("Expected: " + m15987c(t) + ", Actual: " + m15987c(t2));
        }
        throw m16003a("Expected: " + m15987c(t) + ", Actual: " + this.f59014b);
    }

    /* renamed from: b */
    public final U m15994b(T t) {
        int size = this.f59014b.size();
        for (int i = 0; i < size; i++) {
            if (C17871a.m16932a(this.f59014b.get(i), t)) {
                throw m16003a("Value at position " + i + " is equal to " + m15987c(t) + "; Expected them to be different");
            }
        }
        return this;
    }

    /* renamed from: b */
    public final U m15996b(AbstractC17784r<T> rVar) {
        m16016a(0, (AbstractC17784r) rVar);
        if (this.f59014b.size() <= 1) {
            return this;
        }
        throw m16003a("Value present but other values as well");
    }

    /* renamed from: c */
    public final U m15988c(AbstractC17784r<? super T> rVar) {
        int size = this.f59014b.size();
        for (int i = 0; i < size; i++) {
            try {
                if (rVar.test((T) this.f59014b.get(i))) {
                    throw m16003a("Value at position " + i + " matches predicate " + rVar.toString() + ", which was not expected.");
                }
            } catch (Exception e) {
                throw ExceptionHelper.m16589a(e);
            }
        }
        return this;
    }

    @AbstractC17757d
    /* renamed from: a */
    public final U m16015a(int i, T t) {
        int size = this.f59014b.size();
        if (size == 0) {
            throw m16003a("No values");
        } else if (i < size) {
            T t2 = this.f59014b.get(i);
            if (C17871a.m16932a(t, t2)) {
                return this;
            }
            throw m16003a("Expected: " + m15987c(t) + ", Actual: " + m15987c(t2));
        } else {
            throw m16003a("Invalid index: " + i);
        }
    }

    /* renamed from: a */
    public final U m16016a(int i, AbstractC17784r<T> rVar) {
        if (this.f59014b.size() == 0) {
            throw m16003a("No values");
        } else if (i < this.f59014b.size()) {
            try {
                if (rVar.test(this.f59014b.get(i))) {
                    return this;
                }
                throw m16003a("Value not present");
            } catch (Exception e) {
                throw ExceptionHelper.m16589a(e);
            }
        } else {
            throw m16003a("Invalid index: " + i);
        }
    }

    /* renamed from: c */
    public static String m15987c(Object obj) {
        if (obj == null) {
            return Constants.f8361n;
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + ")";
    }

    /* renamed from: a */
    public final U m16017a(int i) {
        int size = this.f59014b.size();
        if (size == i) {
            return this;
        }
        throw m16003a("Value counts differ; Expected: " + i + ", Actual: " + size);
    }

    /* renamed from: l */
    public final U m15977l() {
        return m16017a(0);
    }

    /* renamed from: a */
    public final U m16000a(T... tArr) {
        int size = this.f59014b.size();
        if (size == tArr.length) {
            for (int i = 0; i < size; i++) {
                T t = this.f59014b.get(i);
                T t2 = tArr[i];
                if (!C17871a.m16932a(t2, t)) {
                    throw m16003a("Values at position " + i + " differ; Expected: " + m15987c(t2) + ", Actual: " + m15987c(t));
                }
            }
            return this;
        }
        throw m16003a("Value count differs; Expected: " + tArr.length + ConstantUtils.PLACEHOLDER_STR_ONE + Arrays.toString(tArr) + ", Actual: " + size + ConstantUtils.PLACEHOLDER_STR_ONE + this.f59014b);
    }

    @AbstractC17757d
    /* renamed from: b */
    public final U m15991b(T... tArr) {
        return (U) mo15557q().m16000a(tArr).m15978k().m15979j();
    }

    /* renamed from: a */
    public final U m16001a(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            m15977l();
            return this;
        }
        for (T t : this.f59014b) {
            if (!collection.contains(t)) {
                throw m16003a("Value not in the expected collection: " + m15987c(t));
            }
        }
        return this;
    }

    @AbstractC17757d
    /* renamed from: b */
    public final U m15992b(Collection<? extends T> collection) {
        return (U) mo15557q().m16001a(collection).m15978k().m15979j();
    }

    /* renamed from: a */
    public final U m16005a(Iterable<? extends T> iterable) {
        boolean hasNext;
        boolean hasNext2;
        Iterator<T> it2 = this.f59014b.iterator();
        Iterator<? extends T> it3 = iterable.iterator();
        int i = 0;
        while (true) {
            hasNext = it3.hasNext();
            hasNext2 = it2.hasNext();
            if (!hasNext2 || !hasNext) {
                break;
            }
            T next = it3.next();
            T next2 = it2.next();
            if (C17871a.m16932a(next, next2)) {
                i++;
            } else {
                throw m16003a("Values at position " + i + " differ; Expected: " + m15987c(next) + ", Actual: " + m15987c(next2));
            }
        }
        if (hasNext2) {
            throw m16003a("More values received than expected (" + i + ")");
        } else if (!hasNext) {
            return this;
        } else {
            throw m16003a("Fewer values received than expected (" + i + ")");
        }
    }

    @AbstractC17757d
    /* renamed from: b */
    public final U m15995b(Iterable<? extends T> iterable) {
        return (U) mo15557q().m16005a(iterable).m15978k().m15979j();
    }

    /* renamed from: m */
    public final U m15976m() {
        if (this.f59013a.getCount() == 0) {
            long j = this.f59016d;
            if (j <= 1) {
                int size = this.f59015c.size();
                if (size > 1) {
                    throw m16003a("Terminated with multiple errors: " + size);
                } else if (j == 0 || size == 0) {
                    return this;
                } else {
                    throw m16003a("Terminated with multiple completions and errors: " + j);
                }
            } else {
                throw m16003a("Terminated with multiple completions: " + j);
            }
        } else {
            throw m16003a("Subscriber still running!");
        }
    }

    /* renamed from: n */
    public final U m15975n() {
        if (this.f59013a.getCount() != 0) {
            return this;
        }
        throw m16003a("Subscriber terminated!");
    }

    /* renamed from: o */
    public final boolean m15974o() {
        try {
            m15981h();
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /* renamed from: b */
    public final boolean m15997b(long j, TimeUnit timeUnit) {
        try {
            return m16012a(j, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /* renamed from: b */
    public final U m15993b(String str) {
        int size = this.f59015c.size();
        if (size == 0) {
            throw m16003a("No errors");
        } else if (size == 1) {
            String message = this.f59015c.get(0).getMessage();
            if (C17871a.m16932a((Object) str, (Object) message)) {
                return this;
            }
            throw m16003a("Error message differs; Expected: " + str + ", Actual: " + message);
        } else {
            throw m16003a("Multiple errors");
        }
    }

    /* renamed from: p */
    public final List<List<Object>> m15973p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m15999b());
        arrayList.add(m15990c());
        ArrayList arrayList2 = new ArrayList();
        for (long j = 0; j < this.f59016d; j++) {
            arrayList2.add(C18589y.m15530f());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    /* renamed from: c */
    public final U m15986c(T... tArr) {
        return (U) mo15557q().m16000a(tArr).m15978k().m15980i();
    }

    /* renamed from: a */
    public final U m16006a(Class<? extends Throwable> cls, T... tArr) {
        return (U) mo15557q().m16000a(tArr).m16008a(cls).m15979j();
    }

    /* renamed from: a */
    public final U m16010a(AbstractC17784r<Throwable> rVar, T... tArr) {
        return (U) mo15557q().m16000a(tArr).m16011a(rVar).m15979j();
    }

    /* renamed from: a */
    public final U m16007a(Class<? extends Throwable> cls, String str, T... tArr) {
        return (U) mo15557q().m16000a(tArr).m16008a(cls).m15993b(str).m15979j();
    }

    /* renamed from: c */
    public final U m15989c(long j, TimeUnit timeUnit) {
        try {
            if (!this.f59013a.await(j, timeUnit)) {
                this.f59022j = true;
                dispose();
            }
            return this;
        } catch (InterruptedException e) {
            dispose();
            throw ExceptionHelper.m16589a(e);
        }
    }

    /* renamed from: s */
    public final U m15972s() {
        return (U) mo15557q().m15977l().m15978k().m15979j();
    }

    /* renamed from: a */
    public final U m16009a(CharSequence charSequence) {
        this.f59021i = charSequence;
        return this;
    }

    /* loaded from: classes.dex */
    public enum TestWaitStrategy implements Runnable {
        SPIN { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
            }
        },
        YIELD { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        },
        SLEEP_1MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(1);
            }
        },
        SLEEP_10MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(10);
            }
        },
        SLEEP_100MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(100);
            }
        },
        SLEEP_1000MS { // from class: io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6
            @Override // io.reactivex.observers.BaseTestConsumer.TestWaitStrategy, java.lang.Runnable
            public void run() {
                sleep(1000);
            }
        };

        @Override // java.lang.Runnable
        public abstract void run();

        static void sleep(int i) {
            try {
                Thread.sleep(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: b */
    public final U m15998b(int i) {
        return m16013a(i, TestWaitStrategy.SLEEP_10MS, (long) C6240h.f19327a);
    }

    /* renamed from: a */
    public final U m16014a(int i, Runnable runnable) {
        return m16013a(i, runnable, (long) C6240h.f19327a);
    }

    /* renamed from: a */
    public final U m16013a(int i, Runnable runnable, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j <= 0 || System.currentTimeMillis() - currentTimeMillis < j) {
                if (this.f59013a.getCount() == 0 || this.f59014b.size() >= i) {
                    break;
                }
                runnable.run();
            } else {
                this.f59022j = true;
                break;
            }
        }
        return this;
    }

    /* renamed from: t */
    public final boolean m15971t() {
        return this.f59022j;
    }

    /* renamed from: u */
    public final U m15970u() {
        this.f59022j = false;
        return this;
    }

    /* renamed from: v */
    public final U m15969v() {
        if (this.f59022j) {
            return this;
        }
        throw m16003a("No timeout?!");
    }

    /* renamed from: w */
    public final U m15968w() {
        if (!this.f59022j) {
            return this;
        }
        throw m16003a("Timeout?!");
    }
}
