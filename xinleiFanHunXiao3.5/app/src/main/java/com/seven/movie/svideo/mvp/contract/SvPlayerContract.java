package com.seven.movie.svideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.List;

/* loaded from: classes4.dex */
public interface SvPlayerContract {

    /* loaded from: classes4.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes4.dex */
    public interface View extends IView {
        void initLikeDataError(String str);

        void initLikeDataSuccess(List<PVideoPage> list, boolean z);

        void svCollect(int i);
    }
}
