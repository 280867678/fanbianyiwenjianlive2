package android.support.p014d;

import android.support.p014d.C0088j;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.d.l */
/* loaded from: classes.dex */
public class Scene {

    /* renamed from: a */
    private ViewGroup f742a;

    /* renamed from: b */
    private Runnable f743b;

    /* renamed from: a */
    public void m25747a() {
        Runnable runnable;
        if (m25746a(this.f742a) == this && (runnable = this.f743b) != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25745a(View view, Scene lVar) {
        view.setTag(C0088j.C0089a.transition_current_scene, lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Scene m25746a(View view) {
        return (Scene) view.getTag(C0088j.C0089a.transition_current_scene);
    }
}
