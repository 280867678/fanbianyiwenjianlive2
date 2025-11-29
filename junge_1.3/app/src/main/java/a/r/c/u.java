package a.r.c;

import a.r.c.b;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class u implements b.AbstractC0028b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1354a;

    public u(RecyclerView recyclerView) {
        this.f1354a = recyclerView;
    }

    public View a(int i) {
        return this.f1354a.getChildAt(i);
    }

    public int b() {
        return this.f1354a.getChildCount();
    }

    public void c(int i) {
        View childAt = this.f1354a.getChildAt(i);
        if (childAt != null) {
            this.f1354a.p(childAt);
            childAt.clearAnimation();
        }
        this.f1354a.removeViewAt(i);
    }
}
