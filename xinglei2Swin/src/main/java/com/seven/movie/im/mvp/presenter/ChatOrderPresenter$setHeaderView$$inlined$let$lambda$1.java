package com.seven.movie.im.mvp.presenter;

import android.view.View;
import android.widget.ImageView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonservice.ad.service.PlayerBizService;
import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatOrderPresenter$setHeaderView$1$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderPresenter$setHeaderView$$inlined$let$lambda$1 extends HOnClickListener {
    final /* synthetic */ EnterChatOrder $it;
    final /* synthetic */ ChatOrderPresenter this$0;

    ChatOrderPresenter$setHeaderView$$inlined$let$lambda$1(EnterChatOrder enterChatOrder, ChatOrderPresenter chatOrderPresenter) {
        this.$it = enterChatOrder;
        this.this$0 = chatOrderPresenter;
    }

    public void onMultiClick(@Nullable View view) {
        String vodPath;
        PlayerBizService access$getMPlayerBizService$p = ChatOrderPresenter.access$getMPlayerBizService$p(this.this$0);
        IMOrderInfo orderVo = this.$it.getOrderVo();
        if (orderVo != null) {
            vodPath = orderVo.getVodPath();
            if (vodPath != null) {
                if (view == null) {
                    access$getMPlayerBizService$p.showPlayerViewer(vodPath, (ImageView) view);
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
        }
        vodPath = "";
        if (view == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        }
        access$getMPlayerBizService$p.showPlayerViewer(vodPath, (ImageView) view);
    }
}
