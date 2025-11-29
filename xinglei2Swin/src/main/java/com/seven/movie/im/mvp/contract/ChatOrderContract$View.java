package com.seven.movie.im.mvp.contract;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "showFinishOrderView", "", "showMsgListPosition", "msgPosition", "", "showOrderInfo", "orderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface ChatOrderContract$View extends IPageView {
    void showFinishOrderView();

    void showMsgListPosition(int i);

    void showOrderInfo(@NotNull IMOrderInfo iMOrderInfo);
}
