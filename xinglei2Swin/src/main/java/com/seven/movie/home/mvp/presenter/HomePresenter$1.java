package com.seven.movie.home.mvp.presenter;

import android.content.Context;
import com.common.use.util.ArrayUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.PlateColumnManager;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.home.mvp.contract.HomeContract$View;
import java.util.List;

class HomePresenter$1 extends ResultHandleSubscriber<List<PlateColumn>> {
    final /* synthetic */ HomePresenter this$0;

    HomePresenter$1(HomePresenter homePresenter, Context context) {
        this.this$0 = homePresenter;
        super(context);
    }

    public void onSuccessHandler(List<PlateColumn> list) throws Exception {
        HomePresenter.access$002(this.this$0, list);
        PlateColumnManager.INSTANCE.savePlateColumnDefaultInfo(list);
        PlateColumnManager.INSTANCE.handlePlateColumnData(list);
        ((HomeContract$View) HomePresenter.access$100(this.this$0)).showNewData(PlateColumnManager.INSTANCE.isNewData(list));
        list = PlateColumnManager.INSTANCE.fetchPlateColumnInfo();
        if (ArrayUtils.isEmpty(list)) {
            ((HomeContract$View) HomePresenter.access$200(this.this$0)).showEmptyView();
            return;
        }
        HomePresenter.access$302(this.this$0, list);
        ((HomeContract$View) HomePresenter.access$400(this.this$0)).initTabView(list);
        HomePresenter.access$500(this.this$0);
    }

    public void onErrorHandlerCode(String str) {
        ((HomeContract$View) HomePresenter.access$600(this.this$0)).showErrorView();
    }
}
