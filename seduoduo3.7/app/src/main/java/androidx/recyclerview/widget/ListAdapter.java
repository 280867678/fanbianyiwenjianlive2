package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ListAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: c */
    public final AsyncListDiffer<T> f5234c;

    /* renamed from: androidx.recyclerview.widget.ListAdapter$1 */
    /* loaded from: classes.dex */
    public class C05531 implements AsyncListDiffer.ListListener<T> {
        public final /* synthetic */ ListAdapter this$0;

        @Override // androidx.recyclerview.widget.AsyncListDiffer.ListListener
        /* renamed from: a */
        public void mo37637a(@NonNull List<T> list, @NonNull List<T> list2) {
            this.this$0.m37638a(list, list2);
        }
    }

    /* renamed from: a */
    public void m37638a(@NonNull List<T> list, @NonNull List<T> list2) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f5234c.m37923a().size();
    }
}
