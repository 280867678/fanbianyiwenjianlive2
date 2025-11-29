package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.user.bean.MessageListp;
import java.util.List;

/* loaded from: classes5.dex */
public interface SystemMessageContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void setData(List<MessageListp> list);

        void setMoreData(List<MessageListp> list);

        void showError();
    }
}
