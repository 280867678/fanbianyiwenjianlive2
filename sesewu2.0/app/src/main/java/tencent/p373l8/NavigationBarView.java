package tencent.p373l8;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p342k8.AbstractC2872r;
import tencent.p342k8.C2873s;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;

/* renamed from: tencent.l8.c */
/* loaded from: classes.dex */
public class NavigationBarView implements AbstractC2872r {
    public NavigationBarView(com.google.android.material.navigation.NavigationBarView navigationBarView) {
    }

    @Override // tencent.p342k8.AbstractC2872r
    /* renamed from: a */
    public WindowInsetsCompat mo7194a(View view, WindowInsetsCompat b0Var, C2873s sVar) {
        sVar.f12733d = b0Var.m6591b() + sVar.f12733d;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z = true;
        if (view.getLayoutDirection() != 1) {
            z = false;
        }
        int c = b0Var.m6590c();
        int d = b0Var.m6589d();
        int i = sVar.f12730a + (z ? d : c);
        sVar.f12730a = i;
        int i2 = sVar.f12732c;
        if (!z) {
            c = d;
        }
        int i3 = i2 + c;
        sVar.f12732c = i3;
        view.setPaddingRelative(i, sVar.f12731b, i3, sVar.f12733d);
        return b0Var;
    }
}
