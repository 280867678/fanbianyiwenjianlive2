package tencent.p348ke;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import tencent.p379le.ComicContentAdapter;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ke.g */
/* loaded from: classes.dex */
public final class ComicReaderFragment extends RecyclerView.AbstractC0178t {
    public final /* synthetic */ C2900h this$0;

    public ComicReaderFragment(C2900h hVar) {
        this.this$0 = hVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C5964j.m2153e(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ComicContentAdapter bVar = this.this$0.f12807l0;
            if (bVar == null) {
                C5964j.m2147k("comicContentAdapter");
                throw null;
            } else if (!bVar.f8752a.isEmpty()) {
                RecyclerView.AbstractC0169o layoutManager = recyclerView.getLayoutManager();
                Objects.requireNonNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                ComicContentAdapter bVar2 = this.this$0.f12807l0;
                if (bVar2 != null) {
                    this.this$0.m7362h1(bVar2.m8743g(findFirstVisibleItemPosition));
                    return;
                }
                C5964j.m2147k("comicContentAdapter");
                throw null;
            }
        }
    }
}
