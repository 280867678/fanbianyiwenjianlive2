package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u0016\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, m10020e = {"Lkotlin/collections/ReversedList;", C0460a.f1912er, "Lkotlin/collections/AbstractMutableList;", "delegate", "", "(Ljava/util/List;)V", "size", "", "getSize", "()I", "add", "", C8903d.f28972f, "element", "(ILjava/lang/Object;)V", "clear", "get", "(I)Ljava/lang/Object;", "removeAt", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.collections.bc */
/* loaded from: classes.dex */
final class C19234bc<T> extends AbstractC19267g<T> {

    /* renamed from: a */
    private final List<T> f59834a;

    public C19234bc(@AbstractC21186d List<T> delegate) {
        C19563ae.m10736f(delegate, "delegate");
        this.f59834a = delegate;
    }

    @Override // kotlin.collections.AbstractC19267g
    /* renamed from: a */
    public int mo13552a() {
        return this.f59834a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        int c;
        List<T> list = this.f59834a;
        c = C19205ac.m14019c(this, i);
        return list.get(c);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f59834a.clear();
    }

    @Override // kotlin.collections.AbstractC19267g
    /* renamed from: a */
    public T mo13551a(int i) {
        int c;
        List<T> list = this.f59834a;
        c = C19205ac.m14019c(this, i);
        return list.remove(c);
    }

    @Override // kotlin.collections.AbstractC19267g, java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        int c;
        List<T> list = this.f59834a;
        c = C19205ac.m14019c(this, i);
        return list.set(c, t);
    }

    @Override // kotlin.collections.AbstractC19267g, java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        int d;
        List<T> list = this.f59834a;
        d = C19205ac.m14017d(this, i);
        list.add(d, t);
    }
}
