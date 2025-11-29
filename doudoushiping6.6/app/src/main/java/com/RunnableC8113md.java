package com;

import android.view.View;
import java.util.ArrayList;

/* compiled from: ۖۖۢۢۖۖۢۢۢۖۢۖۢۖۢۖۖۢۢۢۢۢۢۖۢۢۖۖۖۢ */
/* renamed from: com.md */
/* loaded from: classes6.dex */
public class RunnableC8113md implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f26398a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f26399b;

    /* renamed from: c */
    public final /* synthetic */ ArrayList f26400c;

    /* renamed from: d */
    public final /* synthetic */ ArrayList f26401d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f26402e;

    public RunnableC8113md(AbstractC7981kD kDVar, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f26398a = i;
        this.f26399b = arrayList;
        this.f26400c = arrayList2;
        this.f26401d = arrayList3;
        this.f26402e = arrayList4;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f26398a; i++) {
            C7558hJ.m44584a((View) this.f26399b.get(i), (String) this.f26400c.get(i));
            C7558hJ.m44584a((View) this.f26401d.get(i), (String) this.f26402e.get(i));
        }
    }
}
