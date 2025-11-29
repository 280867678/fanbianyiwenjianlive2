package androidx.activity.contextaware;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class ContextAwareHelper {

    /* renamed from: a */
    public final Set<OnContextAvailableListener> f53a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public volatile Context f54b;

    /* renamed from: a */
    public void m42780a(@NonNull OnContextAvailableListener onContextAvailableListener) {
        if (this.f54b != null) {
            onContextAvailableListener.mo38669a(this.f54b);
        }
        this.f53a.add(onContextAvailableListener);
    }

    @Nullable
    /* renamed from: b */
    public Context m42779b() {
        return this.f54b;
    }

    /* renamed from: b */
    public void m42778b(@NonNull OnContextAvailableListener onContextAvailableListener) {
        this.f53a.remove(onContextAvailableListener);
    }

    /* renamed from: a */
    public void m42781a(@NonNull Context context) {
        this.f54b = context;
        for (OnContextAvailableListener onContextAvailableListener : this.f53a) {
            onContextAvailableListener.mo38669a(context);
        }
    }

    /* renamed from: a */
    public void m42782a() {
        this.f54b = null;
    }
}
