package com.transitionseverywhere;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.transitionseverywhere.h */
/* loaded from: classes5.dex */
public final class C15883h {

    /* renamed from: a */
    Runnable f49375a;

    /* renamed from: b */
    Runnable f49376b;

    /* renamed from: c */
    private Context f49377c;

    /* renamed from: d */
    private int f49378d;

    /* renamed from: e */
    private ViewGroup f49379e;

    /* renamed from: f */
    private View f49380f;

    /* renamed from: a */
    public static C15883h m24951a(ViewGroup viewGroup, int i, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(C15837R.C15838id.scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(C15837R.C15838id.scene_layoutid_cache, sparseArray);
        }
        C15883h hVar = (C15883h) sparseArray.get(i);
        if (hVar != null) {
            return hVar;
        }
        C15883h hVar2 = new C15883h(viewGroup, i, context);
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    public C15883h(ViewGroup viewGroup) {
        this.f49378d = -1;
        this.f49379e = viewGroup;
    }

    private C15883h(ViewGroup viewGroup, int i, Context context) {
        this.f49378d = -1;
        this.f49377c = context;
        this.f49379e = viewGroup;
        this.f49378d = i;
    }

    public C15883h(ViewGroup viewGroup, View view) {
        this.f49378d = -1;
        this.f49379e = viewGroup;
        this.f49380f = view;
    }

    public C15883h(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f49378d = -1;
        this.f49379e = viewGroup;
        this.f49380f = viewGroup2;
    }

    /* renamed from: a */
    public ViewGroup m24954a() {
        return this.f49379e;
    }

    /* renamed from: b */
    public void m24949b() {
        Runnable runnable;
        if (m24953a(this.f49379e) == this && (runnable = this.f49376b) != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public void m24947c() {
        if (this.f49378d > 0 || this.f49380f != null) {
            m24954a().removeAllViews();
            if (this.f49378d > 0) {
                LayoutInflater.from(this.f49377c).inflate(this.f49378d, this.f49379e);
            } else {
                this.f49379e.addView(this.f49380f);
            }
        }
        Runnable runnable = this.f49375a;
        if (runnable != null) {
            runnable.run();
        }
        m24952a(this.f49379e, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m24952a(View view, C15883h hVar) {
        view.setTag(C15837R.C15838id.current_scene, hVar);
    }

    /* renamed from: a */
    public static C15883h m24953a(View view) {
        return (C15883h) view.getTag(C15837R.C15838id.current_scene);
    }

    /* renamed from: a */
    public void m24950a(Runnable runnable) {
        this.f49375a = runnable;
    }

    /* renamed from: b */
    public void m24948b(Runnable runnable) {
        this.f49376b = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m24946d() {
        return this.f49378d > 0;
    }
}
