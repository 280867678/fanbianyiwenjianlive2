package com.transitionseverywhere;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Scene.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private Context f9666a;

    /* renamed from: b  reason: collision with root package name */
    private int f9667b;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f9668c;

    /* renamed from: d  reason: collision with root package name */
    private View f9669d;
    Runnable e;
    Runnable f;

    public h(ViewGroup viewGroup) {
        this.f9667b = -1;
        this.f9668c = viewGroup;
    }

    public static h a(ViewGroup viewGroup, int i, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R.id.scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R.id.scene_layoutid_cache, sparseArray);
        }
        h hVar = (h) sparseArray.get(i);
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(viewGroup, i, context);
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    public void b() {
        Runnable runnable;
        if (a(this.f9668c) == this && (runnable = this.f) != null) {
            runnable.run();
        }
    }

    public ViewGroup c() {
        return this.f9668c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f9667b > 0;
    }

    private h(ViewGroup viewGroup, int i, Context context) {
        this.f9667b = -1;
        this.f9666a = context;
        this.f9668c = viewGroup;
        this.f9667b = i;
    }

    public void b(Runnable runnable) {
        this.f = runnable;
    }

    public void a() {
        if (this.f9667b > 0 || this.f9669d != null) {
            c().removeAllViews();
            if (this.f9667b > 0) {
                LayoutInflater.from(this.f9666a).inflate(this.f9667b, this.f9668c);
            } else {
                this.f9668c.addView(this.f9669d);
            }
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
        a(this.f9668c, this);
    }

    public h(ViewGroup viewGroup, View view) {
        this.f9667b = -1;
        this.f9668c = viewGroup;
        this.f9669d = view;
    }

    public h(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f9667b = -1;
        this.f9668c = viewGroup;
        this.f9669d = viewGroup2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(View view, h hVar) {
        view.setTag(R.id.current_scene, hVar);
    }

    public static h a(View view) {
        return (h) view.getTag(R.id.current_scene);
    }

    public void a(Runnable runnable) {
        this.e = runnable;
    }
}
