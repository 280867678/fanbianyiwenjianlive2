package androidx.startup;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes.dex */
public interface Initializer<T> {
    @NonNull
    /* renamed from: a */
    T mo6271a(@NonNull Context context);

    @NonNull
    /* renamed from: a */
    List<Class<? extends Initializer<?>>> mo6272a();
}
