package tencent.p081bu;

import javax.annotation.Nullable;

/* renamed from: tencent.bu.u */
/* loaded from: classes.dex */
public class ParameterHandler extends AbstractC1201w<Iterable<T>> {
    public final /* synthetic */ AbstractC1201w this$0;

    public ParameterHandler(AbstractC1201w wVar) {
        this.this$0 = wVar;
    }

    @Override // tencent.p081bu.AbstractC1201w
    /* renamed from: a */
    public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
        Iterable<Object> iterable = (Iterable) obj;
        if (iterable != null) {
            for (Object obj2 : iterable) {
                this.this$0.mo9572a(yVar, obj2);
            }
        }
    }
}
