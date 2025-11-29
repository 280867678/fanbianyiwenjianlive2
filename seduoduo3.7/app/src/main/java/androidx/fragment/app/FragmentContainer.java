package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class FragmentContainer {
    @Nullable
    /* renamed from: a */
    public abstract View mo38634a(@IdRes int i);

    @NonNull
    @Deprecated
    /* renamed from: a */
    public Fragment m38664a(@NonNull Context context, @NonNull String str, @Nullable Bundle bundle) {
        return Fragment.m38777a(context, str, bundle);
    }

    /* renamed from: a */
    public abstract boolean mo38635a();
}
