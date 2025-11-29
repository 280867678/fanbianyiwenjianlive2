package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Map;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010&\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003 \u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005H\n¢\u0006\u0002\b\u0006"}, m10020e = {"<anonymous>", "", "K", C0460a.f1906el, "it", "", "invoke"})
/* loaded from: classes.dex */
final class AbstractMap$toString$1 extends Lambda implements AbstractC19518b<Map.Entry<? extends K, ? extends V>, String> {
    final /* synthetic */ AbstractC19260e this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractMap$toString$1(AbstractC19260e eVar) {
        super(1);
        this.this$0 = eVar;
    }

    @AbstractC21186d
    public final String invoke(@AbstractC21186d Map.Entry<? extends K, ? extends V> it2) {
        String b;
        C19563ae.m10736f(it2, "it");
        b = this.this$0.m13559b((Map.Entry) it2);
        return b;
    }
}
