package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ArrayQueue.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0013\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\r\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0014R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m3936d2 = {"Lkotlinx/coroutines/internal/ArrayQueue;", ExifInterface.f4753er, "", "()V", "elements", "", "[Ljava/lang/Object;", "head", "", "isEmpty", "", "()Z", "tail", "addLast", "", "element", "(Ljava/lang/Object;)V", "clear", "ensureCapacity", "removeFirstOrNull", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class ArrayQueue<T> {

    /* renamed from: a */
    private Object[] f32515a = new Object[16];

    /* renamed from: b */
    private int f32516b;

    /* renamed from: c */
    private int f32517c;

    /* renamed from: a */
    public final boolean m2462a() {
        return this.f32516b == this.f32517c;
    }

    /* renamed from: a */
    public final void m2461a(@NotNull T element) {
        Intrinsics.checkParameterIsNotNull(element, "element");
        Object[] objArr = this.f32515a;
        int i = this.f32517c;
        objArr[i] = element;
        this.f32517c = (objArr.length - 1) & (i + 1);
        if (this.f32517c == this.f32516b) {
            m2458d();
        }
    }

    @Nullable
    /* renamed from: b */
    public final T m2460b() {
        int i = this.f32516b;
        if (i == this.f32517c) {
            return null;
        }
        Object[] objArr = this.f32515a;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.f32516b = (i + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    /* renamed from: c */
    public final void m2459c() {
        this.f32516b = 0;
        this.f32517c = 0;
        this.f32515a = new Object[this.f32515a.length];
    }

    /* renamed from: d */
    private final void m2458d() {
        Object[] objArr = this.f32515a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        ArraysKt.copyInto$default(objArr, objArr2, 0, this.f32516b, 0, 10, (Object) null);
        Object[] objArr3 = this.f32515a;
        int length2 = objArr3.length;
        int i = this.f32516b;
        ArraysKt.copyInto$default(objArr3, objArr2, length2 - i, 0, i, 4, (Object) null);
        this.f32515a = objArr2;
        this.f32516b = 0;
        this.f32517c = length;
    }
}
