package com.transitionseverywhere;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Scene.java */
/* renamed from: com.transitionseverywhere.h */
/* loaded from: classes2.dex */
public final class C6875h {

    /* renamed from: a */
    Runnable f34704a;

    /* renamed from: b */
    Runnable f34705b;

    /* renamed from: c */
    private Context f34706c;

    /* renamed from: d */
    private int f34707d;

    /* renamed from: e */
    private ViewGroup f34708e;

    /* renamed from: f */
    private View f34709f;

    /* renamed from: a */
    public static C6875h m4549a(ViewGroup viewGroup, int i, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C6833R.C6834id.scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C6833R.C6834id.scene_layoutid_cache, sparseArray);
        }
        C6875h hVar = (C6875h) sparseArray.get(i);
        if (hVar != null) {
            return hVar;
        }
        C6875h hVar2 = new C6875h(viewGroup, i, context);
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    public C6875h(ViewGroup viewGroup) {
        this.f34707d = -1;
        this.f34708e = viewGroup;
    }

    private C6875h(ViewGroup viewGroup, int i, Context context) {
        this.f34707d = -1;
        this.f34706c = context;
        this.f34708e = viewGroup;
        this.f34707d = i;
    }

    public C6875h(ViewGroup viewGroup, View view) {
        this.f34707d = -1;
        this.f34708e = viewGroup;
        this.f34709f = view;
    }

    public C6875h(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f34707d = -1;
        this.f34708e = viewGroup;
        this.f34709f = viewGroup2;
    }

    /* renamed from: a */
    public ViewGroup m4552a() {
        return this.f34708e;
    }

    /* renamed from: b */
    public void m4547b() {
        Runnable runnable;
        if (m4551a(this.f34708e) == this && (runnable = this.f34705b) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m4545c() {
        if (this.f34707d > 0 || this.f34709f != null) {
            m4552a().removeAllViews();
            if (this.f34707d > 0) {
                LayoutInflater.from(this.f34706c).inflate(this.f34707d, this.f34708e);
            } else {
                this.f34708e.addView(this.f34709f);
            }
        }
        Runnable runnable = this.f34704a;
        if (runnable != null) {
            runnable.run();
        }
        m4550a(this.f34708e, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4550a(View view, C6875h hVar) {
        view.setTag(C6833R.C6834id.current_scene, hVar);
    }

    /* renamed from: a */
    public static C6875h m4551a(View view) {
        return (C6875h) view.getTag(C6833R.C6834id.current_scene);
    }

    /* renamed from: a */
    public void m4548a(Runnable runnable) {
        this.f34704a = runnable;
    }

    /* renamed from: b */
    public void m4546b(Runnable runnable) {
        this.f34705b = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m4544d() {
        return this.f34707d > 0;
    }
}
