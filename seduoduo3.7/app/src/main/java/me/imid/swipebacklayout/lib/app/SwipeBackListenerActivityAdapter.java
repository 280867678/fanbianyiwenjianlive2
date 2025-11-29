package me.imid.swipebacklayout.lib.app;

import android.app.Activity;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import me.imid.swipebacklayout.lib.Utils;

/* loaded from: classes.dex */
public class SwipeBackListenerActivityAdapter implements SwipeBackLayout.SwipeListenerEx {
    @NonNull

    /* renamed from: a */
    public final WeakReference<Activity> f41035a;

    public SwipeBackListenerActivityAdapter(@NonNull Activity activity) {
        this.f41035a = new WeakReference<>(activity);
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.SwipeListener
    /* renamed from: a */
    public void mo3550a(int i) {
        Activity activity = this.f41035a.get();
        if (activity != null) {
            Utils.m3610a(activity);
        }
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.SwipeListener
    /* renamed from: a */
    public void mo3549a(int i, float f) {
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.SwipeListener
    /* renamed from: b */
    public void mo3548b() {
    }

    @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.SwipeListenerEx
    /* renamed from: a */
    public void mo3551a() {
        Activity activity = this.f41035a.get();
        if (activity != null && !activity.isFinishing()) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
    }
}
