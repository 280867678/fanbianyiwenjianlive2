package kotlin.jvm.internal;

import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0002J\f\u0010\f\u001a\u00020\u0004*\u00020\u0002H\u0014R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m10020e = {"Lkotlin/jvm/internal/FloatSpreadBuilder;", "Lkotlin/jvm/internal/PrimitiveSpreadBuilder;", "", "size", "", "(I)V", "values", "add", "", "value", "", "toArray", "getSize", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.z */
/* loaded from: classes.dex */
public final class C19604z extends AbstractC19569ak<float[]> {

    /* renamed from: a */
    private final float[] f60174a;

    public C19604z(int i) {
        super(i);
        this.f60174a = new float[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo10557a(@AbstractC21186d float[] getSize) {
        C19563ae.m10736f(getSize, "$this$getSize");
        return getSize.length;
    }

    /* renamed from: a */
    public final void m10558a(float f) {
        float[] fArr = this.f60174a;
        int b = m10708b();
        m10707b(b + 1);
        fArr[b] = f;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final float[] m10559a() {
        return m10709a(this.f60174a, new float[m10705c()]);
    }
}
