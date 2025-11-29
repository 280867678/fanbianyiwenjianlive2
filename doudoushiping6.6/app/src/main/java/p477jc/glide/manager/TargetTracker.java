package p477jc.glide.manager;

import android.support.annotation.AbstractC0208af;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p477jc.glide.request.target.Target;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.manager.TargetTracker */
/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {
    private final Set<Target<?>> targets = Collections.newSetFromMap(new WeakHashMap());

    public void track(@AbstractC0208af Target<?> target) {
        this.targets.add(target);
    }

    public void untrack(@AbstractC0208af Target<?> target) {
        this.targets.remove(target);
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStart() {
        for (Target target : Util.getSnapshot(this.targets)) {
            target.onStart();
        }
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStop() {
        for (Target target : Util.getSnapshot(this.targets)) {
            target.onStop();
        }
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onDestroy() {
        for (Target target : Util.getSnapshot(this.targets)) {
            target.onDestroy();
        }
    }

    @AbstractC0208af
    public List<Target<?>> getAll() {
        return Util.getSnapshot(this.targets);
    }

    public void clear() {
        this.targets.clear();
    }
}
