package kotlin.collections;

import kotlin.jvm.internal.Lambda;
import p509g.p514i.p515a.AbstractC6237b;

/* compiled from: AbstractCollection.kt */
/* loaded from: classes2.dex */
public final class AbstractCollection$toString$1 extends Lambda implements AbstractC6237b<E, CharSequence> {
    public final /* synthetic */ AbstractCollection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractCollection$toString$1(AbstractCollection abstractCollection) {
        super(1);
        this.this$0 = abstractCollection;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p509g.p514i.p515a.AbstractC6237b
    public final CharSequence invoke(E e) {
        return e == this.this$0 ? "(this Collection)" : String.valueOf(e);
    }
}
