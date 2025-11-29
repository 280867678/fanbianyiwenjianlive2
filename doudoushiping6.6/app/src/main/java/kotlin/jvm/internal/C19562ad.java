package kotlin.jvm.internal;

import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0002J\f\u0010\u000b\u001a\u00020\u0004*\u00020\u0002H\u0014R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m10020e = {"Lkotlin/jvm/internal/IntSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "size", "", "(I)V", "values", "add", "", "value", "toArray", "getSize", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.ad */
/* loaded from: classes.dex */
public final class C19562ad extends AbstractC19569ak<int[]> {

    /* renamed from: a */
    private final int[] f60093a;

    public C19562ad(int i) {
        super(i);
        this.f60093a = new int[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo10557a(@AbstractC21186d int[] getSize) {
        C19563ae.m10736f(getSize, "$this$getSize");
        return getSize.length;
    }

    /* renamed from: a */
    public final void m10772a(int i) {
        int[] iArr = this.f60093a;
        int b = m10708b();
        m10707b(b + 1);
        iArr[b] = i;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final int[] m10773a() {
        return m10709a(this.f60093a, new int[m10705c()]);
    }
}
