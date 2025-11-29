package tencent.p187f8;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* compiled from: MaterialCalendar.java */
/* renamed from: tencent.f8.j */
/* loaded from: classes.dex */
public class C1917j extends RecyclerView.AbstractC0178t {

    /* renamed from: a */
    public final /* synthetic */ C1927v f9091a;

    /* renamed from: b */
    public final /* synthetic */ MaterialButton f9092b;
    public final /* synthetic */ MaterialCalendar this$0;

    public C1917j(MaterialCalendar gVar, C1927v vVar, MaterialButton materialButton) {
        this.this$0 = gVar;
        this.f9091a = vVar;
        this.f9092b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f9092b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        if (i < 0) {
            i3 = this.this$0.m8636Z0().findFirstVisibleItemPosition();
        } else {
            i3 = this.this$0.m8636Z0().findLastVisibleItemPosition();
        }
        this.this$0.f9077i0 = this.f9091a.m8612a(i3);
        MaterialButton materialButton = this.f9092b;
        C1927v vVar = this.f9091a;
        materialButton.setText(vVar.f9131b.f9039a.m8620w(i3).m8621t(vVar.f9130a));
    }
}
