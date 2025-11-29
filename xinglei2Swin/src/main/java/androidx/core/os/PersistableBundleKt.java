package androidx.core.os;

import android.os.Build.VERSION;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"persistableBundleOf", "Landroid/os/PersistableBundle;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/os/PersistableBundle;", "core-ktx_release"}, k = 2, mv = {1, 1, 10})
public final class PersistableBundleKt {
    @RequiresApi(21)
    @NotNull
    public static final PersistableBundle persistableBundleOf(@NotNull Pair<String, ? extends Object>... pairArr) {
        Intrinsics.checkParameterIsNotNull(pairArr, "pairs");
        PersistableBundle persistableBundle = new PersistableBundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.component1();
            Object component2 = pair.component2();
            if (component2 == null) {
                persistableBundle.putString(str, null);
            } else if (component2 instanceof Boolean) {
                if (VERSION.SDK_INT >= 22) {
                    persistableBundle.putBoolean(str, ((Boolean) component2).booleanValue());
                } else {
                    r0 = new StringBuilder();
                    r0.append("Illegal value type boolean for key \"");
                    r0.append(str);
                    r0.append(Typography.quote);
                    throw new IllegalArgumentException(r0.toString());
                }
            } else if (component2 instanceof Double) {
                persistableBundle.putDouble(str, ((Number) component2).doubleValue());
            } else if (component2 instanceof Integer) {
                persistableBundle.putInt(str, ((Number) component2).intValue());
            } else if (component2 instanceof Long) {
                persistableBundle.putLong(str, ((Number) component2).longValue());
            } else if (component2 instanceof String) {
                persistableBundle.putString(str, (String) component2);
            } else if (component2 instanceof boolean[]) {
                if (VERSION.SDK_INT >= 22) {
                    persistableBundle.putBooleanArray(str, (boolean[]) component2);
                } else {
                    r0 = new StringBuilder();
                    r0.append("Illegal value type boolean[] for key \"");
                    r0.append(str);
                    r0.append(Typography.quote);
                    throw new IllegalArgumentException(r0.toString());
                }
            } else if (component2 instanceof double[]) {
                persistableBundle.putDoubleArray(str, (double[]) component2);
            } else if (component2 instanceof int[]) {
                persistableBundle.putIntArray(str, (int[]) component2);
            } else if (component2 instanceof long[]) {
                persistableBundle.putLongArray(str, (long[]) component2);
            } else {
                String str2 = " for key \"";
                StringBuilder stringBuilder;
                if (component2 instanceof Object[]) {
                    Class componentType = component2.getClass().getComponentType();
                    if (!String.class.isAssignableFrom(componentType)) {
                        Intrinsics.checkExpressionValueIsNotNull(componentType, "componentType");
                        pairArr = componentType.getCanonicalName();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Illegal value array type ");
                        stringBuilder.append(pairArr);
                        stringBuilder.append(str2);
                        stringBuilder.append(str);
                        stringBuilder.append(Typography.quote);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    } else if (component2 != null) {
                        persistableBundle.putStringArray(str, (String[]) component2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    }
                }
                pairArr = component2.getClass().getCanonicalName();
                stringBuilder = new StringBuilder();
                stringBuilder.append("Illegal value type ");
                stringBuilder.append(pairArr);
                stringBuilder.append(str2);
                stringBuilder.append(str);
                stringBuilder.append(Typography.quote);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return persistableBundle;
    }
}
