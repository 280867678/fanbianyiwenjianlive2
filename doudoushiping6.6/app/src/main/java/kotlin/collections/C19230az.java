package kotlin.collections;

import com.one.cucumber.constants.C8903d;
import java.util.List;
import java.util.RandomAccess;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\tH\u0096\u0002¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, m10020e = {"Lkotlin/collections/MovingSubList;", "E", "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "list", "", "(Ljava/util/List;)V", "_size", "", "fromIndex", "size", "getSize", "()I", "get", C8903d.f28972f, "(I)Ljava/lang/Object;", "move", "", "toIndex", "kotlin-stdlib"})
/* renamed from: kotlin.collections.az */
/* loaded from: classes.dex */
public final class C19230az<E> extends AbstractC19255d<E> implements RandomAccess {

    /* renamed from: b */
    private int f59827b;

    /* renamed from: c */
    private int f59828c;

    /* renamed from: d */
    private final List<E> f59829d;

    /* JADX WARN: Multi-variable type inference failed */
    public C19230az(@AbstractC21186d List<? extends E> list) {
        C19563ae.m10736f(list, "list");
        this.f59829d = list;
    }

    /* renamed from: a */
    public final void m13674a(int i, int i2) {
        AbstractC19255d.f59850a.m13572a(i, i2, this.f59829d.size());
        this.f59827b = i;
        this.f59828c = i2 - i;
    }

    @Override // kotlin.collections.AbstractC19255d, java.util.List
    public E get(int i) {
        AbstractC19255d.f59850a.m13573a(i, this.f59828c);
        return this.f59829d.get(this.f59827b + i);
    }

    @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
    /* renamed from: a */
    public int mo9908a() {
        return this.f59828c;
    }
}
