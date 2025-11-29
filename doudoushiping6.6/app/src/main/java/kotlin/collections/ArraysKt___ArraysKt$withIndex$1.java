package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19586h;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "invoke"})
/* loaded from: classes.dex */
final class ArraysKt___ArraysKt$withIndex$1 extends Lambda implements AbstractC19517a<Iterator<? extends T>> {
    final /* synthetic */ Object[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArraysKt___ArraysKt$withIndex$1(Object[] objArr) {
        super(0);
        this.$this_withIndex = objArr;
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    @AbstractC21186d
    public final Iterator<T> invoke() {
        return C19586h.m10608a(this.$this_withIndex);
    }
}
