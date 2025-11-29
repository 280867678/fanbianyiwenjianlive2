package b.b.a.a.n;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* loaded from: classes.dex */
public class i extends RecyclerView.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f2174a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialButton f2175b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f2176c;

    public i(f fVar, r rVar, MaterialButton materialButton) {
        this.f2176c = fVar;
        this.f2174a = rVar;
        this.f2175b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f2175b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager c0 = this.f2176c.c0();
        int j1 = i < 0 ? c0.j1() : c0.l1();
        this.f2176c.Z = this.f2174a.g(j1);
        this.f2175b.setText(this.f2174a.f2195c.f2141b.h(j1).f2183c);
    }
}
