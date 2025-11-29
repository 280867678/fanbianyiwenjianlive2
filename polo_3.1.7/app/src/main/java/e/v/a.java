package e.v;

import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;

/* compiled from: Scene.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f14157a;

    /* renamed from: b  reason: collision with root package name */
    public Runnable f14158b;

    public void a() {
        Runnable runnable;
        if (a(this.f14157a) == this && (runnable = this.f14158b) != null) {
            runnable.run();
        }
    }

    public static void a(View view, a aVar) {
        view.setTag(R$id.current_scene, aVar);
    }

    public static a a(View view) {
        return (a) view.getTag(R$id.current_scene);
    }
}
