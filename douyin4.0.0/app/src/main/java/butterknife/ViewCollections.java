package butterknife;

import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.util.List;

/* loaded from: classes.dex */
public final class ViewCollections {
    @SafeVarargs
    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34312a(@NonNull List<T> list, @NonNull Action<? super T>... actionArr) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            for (Action<? super T> action : actionArr) {
                action.m34330a(list.get(i), i);
            }
        }
    }

    @SafeVarargs
    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34308a(@NonNull T[] tArr, @NonNull Action<? super T>... actionArr) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            for (Action<? super T> action : actionArr) {
                action.m34330a(tArr[i], i);
            }
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34314a(@NonNull List<T> list, @NonNull Action<? super T> action) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            action.m34330a(list.get(i), i);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34310a(@NonNull T[] tArr, @NonNull Action<? super T> action) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            action.m34330a(tArr[i], i);
        }
    }

    @SafeVarargs
    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34316a(@NonNull T t, @NonNull Action<? super T>... actionArr) {
        for (Action<? super T> action : actionArr) {
            action.m34330a(t, 0);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View> void m34318a(@NonNull T t, @NonNull Action<? super T> action) {
        action.m34330a(t, 0);
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34313a(@NonNull List<T> list, @NonNull Setter<? super T, V> setter, @Nullable V v) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            setter.m34321a(list.get(i), v, i);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34309a(@NonNull T[] tArr, @NonNull Setter<? super T, V> setter, @Nullable V v) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            setter.m34321a(tArr[i], v, i);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34317a(@NonNull T t, @NonNull Setter<? super T, V> setter, @Nullable V v) {
        setter.m34321a(t, v, 0);
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34315a(@NonNull List<T> list, @NonNull Property<? super T, V> property, @Nullable V v) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            property.set(list.get(i), v);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34311a(@NonNull T[] tArr, @NonNull Property<? super T, V> property, @Nullable V v) {
        for (T t : tArr) {
            property.set(t, v);
        }
    }

    @UiThread
    /* renamed from: a */
    public static <T extends View, V> void m34319a(@NonNull T t, @NonNull Property<? super T, V> property, @Nullable V v) {
        property.set(t, v);
    }

    private ViewCollections() {
    }
}
