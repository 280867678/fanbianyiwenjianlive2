package com.seven.movie.home.mvp.ui.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/ui/adapter/UpItemProvider$convert$1$6", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpItemProvider$convert$$inlined$let$lambda$4 extends HOnClickListener {
    final /* synthetic */ ObjectRef $model$inlined;
    final /* synthetic */ int $position$inlined;
    final /* synthetic */ HLWBaseViewHolder $viewHolder$inlined;
    final /* synthetic */ UpItemProvider this$0;

    UpItemProvider$convert$$inlined$let$lambda$4(int i, UpItemProvider upItemProvider, HLWBaseViewHolder hLWBaseViewHolder, ObjectRef objectRef, int i2) {
        this.this$0 = upItemProvider;
        this.$viewHolder$inlined = hLWBaseViewHolder;
        this.$model$inlined = objectRef;
        this.$position$inlined = i2;
        super(i);
    }

    public void onMultiClick(@Nullable View view) {
        view = this.this$0.getOperaListener();
        if (view != null) {
            view.goDetail(((UpFilePoster) this.$model$inlined.element).getId(), false, this.$position$inlined);
        }
    }
}
