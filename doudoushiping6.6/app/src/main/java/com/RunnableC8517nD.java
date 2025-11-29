package com;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: ۖۖۖۖۖۖۢۢۢۢۢۢۢۢۢۖۢۢۖۖۢۢۖۢۢۢۢۖۢۖ */
/* renamed from: com.nD */
/* loaded from: classes6.dex */
public class RunnableC8517nD implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f27509a;

    /* renamed from: b */
    public final /* synthetic */ Map f27510b;

    public RunnableC8517nD(AbstractC7981kD kDVar, ArrayList arrayList, Map map) {
        this.f27509a = arrayList;
        this.f27510b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f27509a.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f27509a.get(i);
            C7558hJ.m44584a(view, (String) this.f27510b.get(C7558hJ.m44576e(view)));
        }
    }
}
