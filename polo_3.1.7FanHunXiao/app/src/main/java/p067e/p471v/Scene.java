package p067e.p471v;

import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;

/* renamed from: e.v.a */
/* loaded from: classes2.dex */
public final class Scene {

    /* renamed from: a */
    public ViewGroup f20420a;

    /* renamed from: b */
    public Runnable f20421b;

    /* renamed from: a */
    public void m930a() {
        Runnable runnable;
        if (m929a(this.f20420a) == this && (runnable = this.f20421b) != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static void m928a(View view, Scene aVar) {
        view.setTag(R$id.current_scene, aVar);
    }

    /* renamed from: a */
    public static Scene m929a(View view) {
        return (Scene) view.getTag(R$id.current_scene);
    }
}
