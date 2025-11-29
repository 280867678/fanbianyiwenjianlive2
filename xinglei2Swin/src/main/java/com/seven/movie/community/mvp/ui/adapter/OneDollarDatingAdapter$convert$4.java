package com.seven.movie.community.mvp.ui.adapter;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.CountDownManager.TimeClickListener;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/OneDollarDatingAdapter$convert$4", "Lcom/seven/movie/commonres/utils/CountDownManager$TimeClickListener;", "countDownCompelete", "", "getTime", "time", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingAdapter$convert$4 implements TimeClickListener {
    final /* synthetic */ HLWBaseViewHolder $holder;
    final /* synthetic */ IntRef $position;
    final /* synthetic */ OneDollarDatingAdapter this$0;

    OneDollarDatingAdapter$convert$4(OneDollarDatingAdapter oneDollarDatingAdapter, IntRef intRef, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$0 = oneDollarDatingAdapter;
        this.$position = intRef;
        this.$holder = hLWBaseViewHolder;
    }

    public void countDownCompelete() {
        ((OneDollarResponse) this.this$0.getData().get(this.$position.element)).setAptStatus(OneDollarResponse.Companion.getACTIVITY_END());
        Adapter adapter = this.this$0;
        ViewHolder viewHolder = this.$holder;
        Integer valueOf = viewHolder != null ? Integer.valueOf(viewHolder.getLayoutPosition()) : null;
        Intrinsics.checkNotNull(valueOf);
        adapter.notifyItemChanged(valueOf.intValue() + this.this$0.getHeaderLayoutCount());
    }

    public void getTime(long j) {
        ((OneDollarResponse) this.this$0.getData().get(this.$position.element)).setRemainingSeconds(j);
    }
}
