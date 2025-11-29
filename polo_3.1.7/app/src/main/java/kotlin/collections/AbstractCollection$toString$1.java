package kotlin.collections;

import g.i.a.b;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractCollection.kt */
/* loaded from: classes2.dex */
public final class AbstractCollection$toString$1 extends Lambda implements b<E, CharSequence> {
    public final /* synthetic */ AbstractCollection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractCollection$toString$1(AbstractCollection abstractCollection) {
        super(1);
        this.this$0 = abstractCollection;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // g.i.a.b
    public final CharSequence invoke(E e2) {
        return e2 == this.this$0 ? "(this Collection)" : String.valueOf(e2);
    }
}
