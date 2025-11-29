package kotlin;

import android.support.p014f.C0460a;
import java.io.Serializable;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0088\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, m10020e = {"Lkotlin/UnsafeLazyImpl;", C0460a.f1912er, "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initializer", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "_value", "", "value", "getValue", "()Ljava/lang/Object;", "isInitialized", "", "toString", "", "writeReplace", "kotlin-stdlib"})
/* loaded from: classes.dex */
public final class UnsafeLazyImpl<T> implements Serializable, AbstractC19639o<T> {
    private Object _value = C19185bc.f59800a;
    private AbstractC19517a<? extends T> initializer;

    public UnsafeLazyImpl(@AbstractC21186d AbstractC19517a<? extends T> initializer) {
        C19563ae.m10736f(initializer, "initializer");
        this.initializer = initializer;
    }

    @Override // kotlin.AbstractC19639o
    public T getValue() {
        if (this._value == C19185bc.f59800a) {
            AbstractC19517a<? extends T> aVar = this.initializer;
            if (aVar == null) {
                C19563ae.m10770a();
            }
            this._value = aVar.invoke();
            this.initializer = null;
        }
        return (T) this._value;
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
