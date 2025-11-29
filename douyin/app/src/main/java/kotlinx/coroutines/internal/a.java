package kotlinx.coroutines.internal;

import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayQueue.kt */
/* loaded from: classes2.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private Object[] f10156a = new Object[16];

    /* renamed from: b  reason: collision with root package name */
    private int f10157b;

    /* renamed from: c  reason: collision with root package name */
    private int f10158c;

    private final void d() {
        Object[] objArr = this.f10156a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        ArraysKt___ArraysJvmKt.copyInto$default(objArr, objArr2, 0, this.f10157b, 0, 10, (Object) null);
        Object[] objArr3 = this.f10156a;
        int length2 = objArr3.length;
        int i = this.f10157b;
        ArraysKt___ArraysJvmKt.copyInto$default(objArr3, objArr2, length2 - i, 0, i, 4, (Object) null);
        this.f10156a = objArr2;
        this.f10157b = 0;
        this.f10158c = length;
    }

    public final void a(@NotNull T element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        Object[] objArr = this.f10156a;
        int i = this.f10158c;
        objArr[i] = element;
        this.f10158c = (objArr.length - 1) & (i + 1);
        if (this.f10158c == this.f10157b) {
            d();
        }
    }

    public final boolean b() {
        return this.f10157b == this.f10158c;
    }

    @Nullable
    public final T c() {
        int i = this.f10157b;
        if (i == this.f10158c) {
            return null;
        }
        Object[] objArr = this.f10156a;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.f10157b = (i + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    public final void a() {
        this.f10157b = 0;
        this.f10158c = 0;
        this.f10156a = new Object[this.f10156a.length];
    }
}
