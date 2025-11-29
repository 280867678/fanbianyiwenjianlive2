package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19212ah;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/jvm/internal/ArrayFloatIterator;", "Lkotlin/collections/FloatIterator;", "array", "", "([F)V", C8903d.f28972f, "", "hasNext", "", "nextFloat", "", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.e */
/* loaded from: classes.dex */
final class C19583e extends AbstractC19212ah {

    /* renamed from: a */
    private int f60127a;

    /* renamed from: b */
    private final float[] f60128b;

    public C19583e(@AbstractC21186d float[] array) {
        C19563ae.m10736f(array, "array");
        this.f60128b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60127a < this.f60128b.length;
    }

    @Override // kotlin.collections.AbstractC19212ah
    /* renamed from: b */
    public float mo10611b() {
        try {
            float[] fArr = this.f60128b;
            int i = this.f60127a;
            this.f60127a = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60127a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
