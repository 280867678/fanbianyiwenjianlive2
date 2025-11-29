package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.fragment.app.c */
/* loaded from: classes.dex */
public abstract class FragmentContainer {
    @Nullable
    /* renamed from: a */
    public abstract View mo37718a(@IdRes int i);

    /* renamed from: a */
    public abstract boolean mo37719a();

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Fragment m37765a(@NonNull Context context, @NonNull String str, @Nullable Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }
}
