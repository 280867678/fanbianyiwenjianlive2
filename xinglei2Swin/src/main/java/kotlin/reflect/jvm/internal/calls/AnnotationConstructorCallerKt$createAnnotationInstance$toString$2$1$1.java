package kotlin.reflect.jvm.internal.calls;

import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import java.util.Arrays;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "T", "", "entry", "", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1 extends Lambda implements Function1<Entry<? extends String, ? extends Object>, CharSequence> {
    public static final AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1 INSTANCE = new AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1();

    AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(@NotNull Entry<String, ? extends Object> entry) {
        Intrinsics.checkNotNullParameter(entry, ConnectSocketParams.MESSAGE_ENTER_TYPE);
        String str = (String) entry.getKey();
        entry = entry.getValue();
        if (entry instanceof boolean[]) {
            entry = Arrays.toString((boolean[]) entry);
        } else if (entry instanceof char[]) {
            entry = Arrays.toString((char[]) entry);
        } else if (entry instanceof byte[]) {
            entry = Arrays.toString((byte[]) entry);
        } else if (entry instanceof short[]) {
            entry = Arrays.toString((short[]) entry);
        } else if (entry instanceof int[]) {
            entry = Arrays.toString((int[]) entry);
        } else if (entry instanceof float[]) {
            entry = Arrays.toString((float[]) entry);
        } else if (entry instanceof long[]) {
            entry = Arrays.toString((long[]) entry);
        } else if (entry instanceof double[]) {
            entry = Arrays.toString((double[]) entry);
        } else if (entry instanceof Object[]) {
            entry = Arrays.toString((Object[]) entry);
        } else {
            entry = entry.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append('=');
        stringBuilder.append(entry);
        return stringBuilder.toString();
    }
}
