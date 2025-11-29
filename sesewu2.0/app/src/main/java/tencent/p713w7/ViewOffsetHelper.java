package tencent.p713w7;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.w7.i */
/* loaded from: classes.dex */
public class ViewOffsetHelper {

    /* renamed from: a */
    public final View f23599a;

    /* renamed from: b */
    public int f23600b;

    /* renamed from: c */
    public int f23601c;

    /* renamed from: d */
    public int f23602d;

    /* renamed from: e */
    public int f23603e;

    public ViewOffsetHelper(View view) {
        this.f23599a = view;
    }

    /* renamed from: a */
    public void m1831a() {
        View view = this.f23599a;
        int top = this.f23602d - (view.getTop() - this.f23600b);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.offsetTopAndBottom(top);
        View view2 = this.f23599a;
        view2.offsetLeftAndRight(this.f23603e - (view2.getLeft() - this.f23601c));
    }

    /* renamed from: b */
    public boolean m1830b(int i) {
        if (this.f23602d == i) {
            return false;
        }
        this.f23602d = i;
        m1831a();
        return true;
    }
}
