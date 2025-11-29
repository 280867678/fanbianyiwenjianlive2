package butterknife;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* loaded from: classes.dex */
public interface Setter<T extends View, V> {
    @UiThread
    /* renamed from: a */
    void m34321a(@NonNull T t, @Nullable V v, int i);
}
