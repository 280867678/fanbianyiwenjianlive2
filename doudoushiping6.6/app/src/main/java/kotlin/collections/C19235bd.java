package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0012\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m10020e = {"Lkotlin/collections/ReversedListReadOnly;", C0460a.f1912er, "Lkotlin/collections/AbstractList;", "delegate", "", "(Ljava/util/List;)V", "size", "", "getSize", "()I", "get", C8903d.f28972f, "(I)Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.collections.bd */
/* loaded from: classes.dex */
class C19235bd<T> extends AbstractC19255d<T> {

    /* renamed from: b */
    private final List<T> f59835b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19235bd(@AbstractC21186d List<? extends T> delegate) {
        C19563ae.m10736f(delegate, "delegate");
        this.f59835b = delegate;
    }

    @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
    /* renamed from: a */
    public int mo9908a() {
        return this.f59835b.size();
    }

    @Override // kotlin.collections.AbstractC19255d, java.util.List
    public T get(int i) {
        int c;
        List<T> list = this.f59835b;
        c = C19205ac.m14019c(this, i);
        return list.get(c);
    }
}
