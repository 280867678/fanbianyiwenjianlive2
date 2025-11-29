package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.p510a.AbstractC19550a;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH$J\b\u0010\n\u001a\u00020\tH\u0004J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\fH\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m10020e = {"Lkotlin/collections/AbstractIterator;", C0460a.f1912er, "", "()V", "nextValue", "Ljava/lang/Object;", TransferTable.f7661e, "Lkotlin/collections/State;", "computeNext", "", "done", "hasNext", "", "next", "()Ljava/lang/Object;", "setNext", "value", "(Ljava/lang/Object;)V", "tryToComputeNext", "kotlin-stdlib"})
/* renamed from: kotlin.collections.b */
/* loaded from: classes.dex */
public abstract class AbstractC19231b<T> implements Iterator<T>, AbstractC19550a {

    /* renamed from: a */
    private State f59830a = State.NotReady;

    /* renamed from: b */
    private T f59831b;

    /* renamed from: a */
    protected abstract void mo10277a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f59830a != State.Failed) {
            int i = C19254c.f59849a[this.f59830a.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                return m13671c();
            }
            return true;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            this.f59830a = State.NotReady;
            return this.f59831b;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: c */
    private final boolean m13671c() {
        this.f59830a = State.Failed;
        mo10277a();
        return this.f59830a == State.Ready;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m13673a(T t) {
        this.f59831b = t;
        this.f59830a = State.Ready;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m13672b() {
        this.f59830a = State.Done;
    }
}
