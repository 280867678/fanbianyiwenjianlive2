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
    private Context f8822a;

    /* renamed from: b */
    private int f8823b;

    /* renamed from: c */
    private ViewGroup f8824c;

    /* renamed from: d */
    private View f8825d;

    /* renamed from: e */
    private Runnable f8826e;

    /* renamed from: f */
    private Runnable f8827f;

    @NonNull
    /* renamed from: a */
    public static Scene m35418a(@NonNull ViewGroup viewGroup, @LayoutRes int i, @NonNull Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C1145R.C1147id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C1145R.C1147id.transition_scene_layoutid_cache, sparseArray);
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
        this.f8823b = -1;
        this.f8824c = viewGroup;
    }

    private Scene(ViewGroup viewGroup, int i, Context context) {
        this.f8823b = -1;
        this.f8822a = context;
        this.f8824c = viewGroup;
        this.f8823b = i;
    }

    public Scene(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f8823b = -1;
        this.f8824c = viewGroup;
        this.f8825d = view;
    }

    @NonNull
    /* renamed from: a */
    public ViewGroup m35421a() {
        return this.f8824c;
    }

    /* renamed from: b */
    public void m35416b() {
        Runnable runnable;
        if (m35420a(this.f8824c) == this && (runnable = this.f8827f) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m35414c() {
        if (this.f8823b > 0 || this.f8825d != null) {
            m35421a().removeAllViews();
            if (this.f8823b > 0) {
                LayoutInflater.from(this.f8822a).inflate(this.f8823b, this.f8824c);
            } else {
                this.f8824c.addView(this.f8825d);
            }
        }
        Runnable runnable = this.f8826e;
        if (runnable != null) {
            runnable.run();
        }
        m35419a(this.f8824c, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35419a(View view, Scene oVar) {
        view.setTag(C1145R.C1147id.transition_current_scene, oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Scene m35420a(View view) {
        return (Scene) view.getTag(C1145R.C1147id.transition_current_scene);
    }

    /* renamed from: a */
    public void m35417a(@Nullable Runnable runnable) {
        this.f8826e = runnable;
    }

    /* renamed from: b */
    public void m35415b(@Nullable Runnable runnable) {
        this.f8827f = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m35413d() {
        return this.f8823b > 0;
    }
}
