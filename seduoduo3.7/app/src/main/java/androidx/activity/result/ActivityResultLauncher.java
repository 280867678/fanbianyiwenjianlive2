package androidx.activity.result;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityOptionsCompat;

/* loaded from: classes.dex */
public abstract class ActivityResultLauncher<I> {
    @MainThread
    /* renamed from: a */
    public abstract void mo38678a();

    /* renamed from: a */
    public void m42774a(@SuppressLint({"UnknownNullness"}) I i) {
        mo38677a(i, null);
    }

    /* renamed from: a */
    public abstract void mo38677a(@SuppressLint({"UnknownNullness"}) I i, @Nullable ActivityOptionsCompat activityOptionsCompat);
}
