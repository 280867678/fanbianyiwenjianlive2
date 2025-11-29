package com.seven.movie.commonres.widget;

import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.List;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SelectView$setData$1 implements Runnable {
    final /* synthetic */ List $datas;
    final /* synthetic */ int $select;
    final /* synthetic */ SelectView this$0;

    SelectView$setData$1(SelectView selectView, List list, int i) {
        this.this$0 = selectView;
        this.$datas = list;
        this.$select = i;
    }

    public final void run() {
        BaseQuickAdapter access$getAdapter$p = this.this$0.adapter;
        if (access$getAdapter$p != null) {
            access$getAdapter$p.setNewData(this.this$0.getData(this.$datas, this.$select));
        }
    }
}
