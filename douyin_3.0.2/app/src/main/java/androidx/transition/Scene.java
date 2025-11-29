package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.transition.o */
/* loaded from: classes.dex */
public class Scene {

    /* renamed from: a */
    private Context f7436a;

    /* renamed from: b */
    private int f7437b;

    /* renamed from: c */
    private ViewGroup f7438c;

    /* renamed from: d */
    private View f7439d;

    /* renamed from: e */
    private Runnable f7440e;

    /* renamed from: f */
    private Runnable f7441f;

    @NonNull
    /* renamed from: a */
    public static Scene m31432a(@NonNull ViewGroup viewGroup, @LayoutRes int i, @NonNull Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C0984R.C0986id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C0984R.C0986id.transition_scene_layoutid_cache, sparseArray);
        }
        Scene oVar = (Scene) sparseArray.get(i);
        if (oVar != null) {
            return oVar;
        }
        Scene oVar2 = new Scene(viewGroup, i, context);
        sparseArray.put(i, oVar2);
        return oVar2;
    }

    public Scene(@NonNull ViewGroup viewGroup) {
        this.f7437b = -1;
        this.f7438c = viewGroup;
    }

    private Scene(ViewGroup viewGroup, int i, Context context) {
        this.f7437b = -1;
        this.f7436a = context;
        this.f7438c = viewGroup;
        this.f7437b = i;
    }

    public Scene(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f7437b = -1;
        this.f7438c = viewGroup;
        this.f7439d = view;
    }

    @NonNull
    /* renamed from: a */
    public ViewGroup m31435a() {
        return this.f7438c;
    }

    /* renamed from: b */
    public void m31430b() {
        Runnable runnable;
        if (m31434a(this.f7438c) == this && (runnable = this.f7441f) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m31428c() {
        if (this.f7437b > 0 || this.f7439d != null) {
            m31435a().removeAllViews();
            if (this.f7437b > 0) {
                LayoutInflater.from(this.f7436a).inflate(this.f7437b, this.f7438c);
            } else {
                this.f7438c.addView(this.f7439d);
            }
        }
        Runnable runnable = this.f7440e;
        if (runnable != null) {
            runnable.run();
        }
        m31433a(this.f7438c, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31433a(View view, Scene oVar) {
        view.setTag(C0984R.C0986id.transition_current_scene, oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Scene m31434a(View view) {
        return (Scene) view.getTag(C0984R.C0986id.transition_current_scene);
    }

    /* renamed from: a */
    public void m31431a(@Nullable Runnable runnable) {
        this.f7440e = runnable;
    }

    /* renamed from: b */
    public void m31429b(@Nullable Runnable runnable) {
        this.f7441f = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m31427d() {
        return this.f7437b > 0;
    }
}
