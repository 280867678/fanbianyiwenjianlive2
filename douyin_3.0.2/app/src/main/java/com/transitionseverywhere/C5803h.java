package com.transitionseverywhere;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Scene.java */
/* renamed from: com.transitionseverywhere.h */
/* loaded from: classes2.dex */
public final class C5803h {

    /* renamed from: a */
    Runnable f31071a;

    /* renamed from: b */
    Runnable f31072b;

    /* renamed from: c */
    private Context f31073c;

    /* renamed from: d */
    private int f31074d;

    /* renamed from: e */
    private ViewGroup f31075e;

    /* renamed from: f */
    private View f31076f;

    /* renamed from: a */
    public static C5803h m4633a(ViewGroup viewGroup, int i, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C5761R.C5762id.scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C5761R.C5762id.scene_layoutid_cache, sparseArray);
        }
        C5803h hVar = (C5803h) sparseArray.get(i);
        if (hVar != null) {
            return hVar;
        }
        C5803h hVar2 = new C5803h(viewGroup, i, context);
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    public C5803h(ViewGroup viewGroup) {
        this.f31074d = -1;
        this.f31075e = viewGroup;
    }

    private C5803h(ViewGroup viewGroup, int i, Context context) {
        this.f31074d = -1;
        this.f31073c = context;
        this.f31075e = viewGroup;
        this.f31074d = i;
    }

    public C5803h(ViewGroup viewGroup, View view) {
        this.f31074d = -1;
        this.f31075e = viewGroup;
        this.f31076f = view;
    }

    public C5803h(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f31074d = -1;
        this.f31075e = viewGroup;
        this.f31076f = viewGroup2;
    }

    /* renamed from: a */
    public ViewGroup m4636a() {
        return this.f31075e;
    }

    /* renamed from: b */
    public void m4631b() {
        Runnable runnable;
        if (m4635a(this.f31075e) == this && (runnable = this.f31072b) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m4629c() {
        if (this.f31074d > 0 || this.f31076f != null) {
            m4636a().removeAllViews();
            if (this.f31074d > 0) {
                LayoutInflater.from(this.f31073c).inflate(this.f31074d, this.f31075e);
            } else {
                this.f31075e.addView(this.f31076f);
            }
        }
        Runnable runnable = this.f31071a;
        if (runnable != null) {
            runnable.run();
        }
        m4634a(this.f31075e, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4634a(View view, C5803h hVar) {
        view.setTag(C5761R.C5762id.current_scene, hVar);
    }

    /* renamed from: a */
    public static C5803h m4635a(View view) {
        return (C5803h) view.getTag(C5761R.C5762id.current_scene);
    }

    /* renamed from: a */
    public void m4632a(Runnable runnable) {
        this.f31071a = runnable;
    }

    /* renamed from: b */
    public void m4630b(Runnable runnable) {
        this.f31072b = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m4628d() {
        return this.f31074d > 0;
    }
}
