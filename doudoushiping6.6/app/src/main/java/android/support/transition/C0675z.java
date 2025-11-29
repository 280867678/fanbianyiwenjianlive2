package android.support.transition;

import android.content.Context;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.transition.z */
/* loaded from: classes3.dex */
public class C0675z {

    /* renamed from: a */
    private Context f2727a;

    /* renamed from: b */
    private int f2728b;

    /* renamed from: c */
    private ViewGroup f2729c;

    /* renamed from: d */
    private View f2730d;

    /* renamed from: e */
    private Runnable f2731e;

    /* renamed from: f */
    private Runnable f2732f;

    @AbstractC0208af
    /* renamed from: a */
    public static C0675z m70538a(@AbstractC0208af ViewGroup viewGroup, @AbstractC0203aa int i, @AbstractC0208af Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C0568R.C0570id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C0568R.C0570id.transition_scene_layoutid_cache, sparseArray);
        }
        C0675z zVar = (C0675z) sparseArray.get(i);
        if (zVar != null) {
            return zVar;
        }
        C0675z zVar2 = new C0675z(viewGroup, i, context);
        sparseArray.put(i, zVar2);
        return zVar2;
    }

    public C0675z(@AbstractC0208af ViewGroup viewGroup) {
        this.f2728b = -1;
        this.f2729c = viewGroup;
    }

    private C0675z(ViewGroup viewGroup, int i, Context context) {
        this.f2728b = -1;
        this.f2727a = context;
        this.f2729c = viewGroup;
        this.f2728b = i;
    }

    public C0675z(@AbstractC0208af ViewGroup viewGroup, @AbstractC0208af View view) {
        this.f2728b = -1;
        this.f2729c = viewGroup;
        this.f2730d = view;
    }

    @AbstractC0208af
    /* renamed from: a */
    public ViewGroup m70541a() {
        return this.f2729c;
    }

    /* renamed from: b */
    public void m70536b() {
        Runnable runnable;
        if (m70540a(this.f2729c) == this && (runnable = this.f2732f) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m70534c() {
        if (this.f2728b > 0 || this.f2730d != null) {
            m70541a().removeAllViews();
            if (this.f2728b > 0) {
                LayoutInflater.from(this.f2727a).inflate(this.f2728b, this.f2729c);
            } else {
                this.f2729c.addView(this.f2730d);
            }
        }
        Runnable runnable = this.f2731e;
        if (runnable != null) {
            runnable.run();
        }
        m70539a(this.f2729c, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70539a(View view, C0675z zVar) {
        view.setTag(C0568R.C0570id.transition_current_scene, zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0675z m70540a(View view) {
        return (C0675z) view.getTag(C0568R.C0570id.transition_current_scene);
    }

    /* renamed from: a */
    public void m70537a(@AbstractC0209ag Runnable runnable) {
        this.f2731e = runnable;
    }

    /* renamed from: b */
    public void m70535b(@AbstractC0209ag Runnable runnable) {
        this.f2732f = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m70533d() {
        return this.f2728b > 0;
    }
}
