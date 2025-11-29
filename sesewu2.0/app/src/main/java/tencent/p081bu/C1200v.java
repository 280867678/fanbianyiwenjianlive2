package tencent.p081bu;

import java.lang.reflect.Array;
import javax.annotation.Nullable;

/* compiled from: ParameterHandler.java */
/* renamed from: tencent.bu.v */
/* loaded from: classes.dex */
public class C1200v extends AbstractC1201w<Object> {
    public final /* synthetic */ AbstractC1201w this$0;

    public C1200v(AbstractC1201w wVar) {
        this.this$0 = wVar;
    }

    @Override // tencent.p081bu.AbstractC1201w
    /* renamed from: a */
    public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
        if (obj != null) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.this$0.mo9572a(yVar, Array.get(obj, i));
            }
        }
    }
}
