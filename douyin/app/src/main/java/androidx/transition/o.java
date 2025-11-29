package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Scene.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private Context f2022a;

    /* renamed from: b  reason: collision with root package name */
    private int f2023b;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f2024c;

    /* renamed from: d  reason: collision with root package name */
    private View f2025d;
    private Runnable e;
    private Runnable f;

    public o(@NonNull ViewGroup viewGroup) {
        this.f2023b = -1;
        this.f2024c = viewGroup;
    }

    @NonNull
    public static o a(@NonNull ViewGroup viewGroup, @LayoutRes int i, @NonNull Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R.id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R.id.transition_scene_layoutid_cache, sparseArray);
        }
        o oVar = (o) sparseArray.get(i);
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = new o(viewGroup, i, context);
        sparseArray.put(i, oVar2);
        return oVar2;
    }

    public void b() {
        Runnable runnable;
        if (a(this.f2024c) == this && (runnable = this.f) != null) {
            runnable.run();
        }
    }

    @NonNull
    public ViewGroup c() {
        return this.f2024c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f2023b > 0;
    }

    private o(ViewGroup viewGroup, int i, Context context) {
        this.f2023b = -1;
        this.f2022a = context;
        this.f2024c = viewGroup;
        this.f2023b = i;
    }

    public void b(@Nullable Runnable runnable) {
        this.f = runnable;
    }

    public void a() {
        if (this.f2023b > 0 || this.f2025d != null) {
            c().removeAllViews();
            if (this.f2023b > 0) {
                LayoutInflater.from(this.f2022a).inflate(this.f2023b, this.f2024c);
            } else {
                this.f2024c.addView(this.f2025d);
            }
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
        a(this.f2024c, this);
    }

    public o(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f2023b = -1;
        this.f2024c = viewGroup;
        this.f2025d = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(View view, o oVar) {
        view.setTag(R.id.transition_current_scene, oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o a(View view) {
        return (o) view.getTag(R.id.transition_current_scene);
    }

    public void a(@Nullable Runnable runnable) {
        this.e = runnable;
    }
}
