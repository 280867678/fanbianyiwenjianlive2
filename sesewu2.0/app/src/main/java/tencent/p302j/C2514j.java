package tencent.p302j;

import android.view.View;
import tencent.p458o0.OnApplyWindowInsetsListener;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;

/* compiled from: AppCompatDelegateImpl.java */
/* renamed from: tencent.j.j */
/* loaded from: classes.dex */
public class C2514j implements OnApplyWindowInsetsListener {
    public final /* synthetic */ AppCompatDelegateImpl this$0;

    public C2514j(AppCompatDelegateImpl iVar) {
        this.this$0 = iVar;
    }

    @Override // tencent.p458o0.OnApplyWindowInsetsListener
    /* renamed from: a */
    public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
        int e = b0Var.m6588e();
        int Y = this.this$0.m8027Y(b0Var, null);
        if (e != Y) {
            b0Var = b0Var.m6585h(b0Var.m6590c(), Y, b0Var.m6589d(), b0Var.m6591b());
        }
        return ViewCompat.m6528k(view, b0Var);
    }
}
