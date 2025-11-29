package kotlin;

import android.support.p014f.C0460a;
import java.io.Serializable;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.p509a.AbstractC19517a;
import org.aspectj.lang.AbstractC20324c;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0088\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, m10020e = {"Lkotlin/SynchronizedLazyImpl;", C0460a.f1912er, "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initializer", "Lkotlin/Function0;", AbstractC20324c.f62673k, "", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)V", "_value", "value", "getValue", "()Ljava/lang/Object;", "isInitialized", "", "toString", "", "writeReplace", "kotlin-stdlib"})
/* loaded from: classes.dex */
public final class SynchronizedLazyImpl<T> implements Serializable, AbstractC19639o<T> {
    private volatile Object _value;
    private AbstractC19517a<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(@AbstractC21186d AbstractC19517a<? extends T> initializer, @AbstractC21187e Object obj) {
        C19563ae.m10736f(initializer, "initializer");
        this.initializer = initializer;
        this._value = C19185bc.f59800a;
        this.lock = obj == null ? this : obj;
    }

    public /* synthetic */ SynchronizedLazyImpl(AbstractC19517a aVar, Object obj, int i, C19599u uVar) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }

    @Override // kotlin.AbstractC19639o
    public T getValue() {
        T t;
        T t2 = (T) this._value;
        if (t2 != C19185bc.f59800a) {
            return t2;
        }
        synchronized (this.lock) {
            t = (T) this._value;
            if (t == C19185bc.f59800a) {
                AbstractC19517a<? extends T> aVar = this.initializer;
                if (aVar == null) {
                    C19563ae.m10770a();
                }
                t = aVar.invoke();
                this._value = t;
                this.initializer = null;
            }
        }
        return t;
    }

    @Override // kotlin.AbstractC19639o
    public boolean isInitialized() {
        return this._value != C19185bc.f59800a;
    }

    @AbstractC21186d
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }
}
