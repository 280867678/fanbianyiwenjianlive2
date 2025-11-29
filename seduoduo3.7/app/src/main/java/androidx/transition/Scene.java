package androidx.transition;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class Scene {

    /* renamed from: a */
    public ViewGroup f6045a;

    /* renamed from: b */
    public Runnable f6046b;

    /* renamed from: a */
    public void m36540a() {
        Runnable runnable;
        if (m36539a(this.f6045a) == this && (runnable = this.f6046b) != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static void m36538a(@NonNull ViewGroup viewGroup, @Nullable Scene scene) {
        viewGroup.setTag(C0661R.C0664id.transition_current_scene, scene);
    }

    @Nullable
    /* renamed from: a */
    public static Scene m36539a(@NonNull ViewGroup viewGroup) {
        return (Scene) viewGroup.getTag(C0661R.C0664id.transition_current_scene);
    }
}
