package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.CoroutineContext$Key;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "count", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 1, 16})
final class SafeCollector_commonKt$checkContext$result$1 extends Lambda implements Function2<Integer, Element, Integer> {
    final /* synthetic */ SafeCollector $this_checkContext;

    SafeCollector_commonKt$checkContext$result$1(SafeCollector safeCollector) {
        this.$this_checkContext = safeCollector;
        super(2);
    }

    public final int invoke(int i, @NotNull Element element) {
        CoroutineContext$Key key = element.getKey();
        Element element2 = this.$this_checkContext.collectContext.get(key);
        if (key != Job.Key) {
            return element != element2 ? Integer.MIN_VALUE : i + 1;
        }
        element2 = (Job) element2;
        if (element != null) {
            element = SafeCollector_commonKt.transitiveCoroutineParent((Job) element, element2);
            if (element == element2) {
                if (element2 != null) {
                    i++;
                }
                return i;
            }
            i = new StringBuilder();
            i.append("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n");
            i.append("\t\tChild of ");
            i.append(element);
            i.append(", expected child of ");
            i.append(element2);
            i.append(".\n");
            i.append("\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n");
            i.append("\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'");
            throw new IllegalStateException(i.toString().toString());
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Job");
    }
}
