package kotlin.text;

import com.one.cucumber.constants.C8903d;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p505i.C19455o;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m10020e = {"<anonymous>", "R", C8903d.f28972f, "", "invoke", "(I)Ljava/lang/Object;"})
/* loaded from: classes.dex */
final class StringsKt___StringsKt$windowedSequence$2 extends Lambda implements AbstractC19518b<Integer, R> {
    final /* synthetic */ int $size;
    final /* synthetic */ CharSequence $this_windowedSequence;
    final /* synthetic */ AbstractC19518b $transform;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt___StringsKt$windowedSequence$2(CharSequence charSequence, AbstractC19518b bVar, int i) {
        super(1);
        this.$this_windowedSequence = charSequence;
        this.$transform = bVar;
        this.$size = i;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* synthetic */ Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [R, java.lang.Object] */
    public final R invoke(int i) {
        AbstractC19518b bVar = this.$transform;
        CharSequence charSequence = this.$this_windowedSequence;
        return bVar.invoke(charSequence.subSequence(i, C19455o.m11069d(this.$size + i, charSequence.length())));
    }
}
