package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.entity.PlateColumnManager;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.p069ad.service.MarqueeService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.mvp.contract.HomeContract;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class HomePresenter extends HLWBasePresenter<HomeContract.Model, HomeContract.View> {
    public static final String ARGS_COLUMN_PLATE_ID = "column_plate_id";
    private int columnPlateId = 0;
    private PlateColumn curPlateColumn;
    private PlateColumn lastPlateColumn;
    private MarqueeService mMarqueeService;
    private List<PlateColumn> mPlateColumns;
    private List<PlateColumn> plateColumnList;

    @Inject
    public HomePresenter(HomeContract.Model model, HomeContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mMarqueeService = (MarqueeService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_MARQUEE_SERVICE);
        loadColumnData();
        if (bundle != null) {
            this.columnPlateId = bundle.getInt(ARGS_COLUMN_PLATE_ID);
        }
        if (this.columnPlateId == 0) {
            topNoticeAD();
        } else {
            ((HomeContract.View) this.mRootView).showSecondPage();
        }
    }

    public void loadColumnData() {
        ((HomeContract.Model) this.mModel).queryPlate().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<PlateColumn>>(this.mApplication) { // from class: com.seven.movie.home.mvp.presenter.HomePresenter.1
            public void onSuccessHandler(List<PlateColumn> list) throws Exception {
                HomePresenter.this.mPlateColumns = list;
                PlateColumnManager.INSTANCE.savePlateColumnDefaultInfo(list);
                PlateColumnManager.INSTANCE.handlePlateColumnData(list);
                ((HomeContract.View) ((BasePresenter) HomePresenter.this).mRootView).showNewData(PlateColumnManager.INSTANCE.isNewData(list));
                ArrayList<PlateColumn> fetchPlateColumnInfo = PlateColumnManager.INSTANCE.fetchPlateColumnInfo();
                if (ArrayUtils.isEmpty(fetchPlateColumnInfo)) {
                    ((HomeContract.View) ((BasePresenter) HomePresenter.this).mRootView).showEmptyView();
                    return;
                }
                HomePresenter.this.plateColumnList = fetchPlateColumnInfo;
                ((HomeContract.View) ((BasePresenter) HomePresenter.this).mRootView).initTabView(fetchPlateColumnInfo);
                HomePresenter.this.columnPosition();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((HomeContract.View) ((BasePresenter) HomePresenter.this).mRootView).showErrorView();
            }
        });
    }

    private void createTestNewUp(List<PlateColumn> list) {
        PlateColumn plateColumn;
        Log.e("createTestNewUp", "createTestNewUp");
        try {
            plateColumn = (PlateColumn) list.get(0).clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            plateColumn = null;
        }
        plateColumn.setPlateName("测试用户专区");
        plateColumn.setPlateType(4);
        list.add(0, plateColumn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void columnPosition() {
        if (!ArrayUtils.isEmpty(this.plateColumnList) && this.columnPlateId != 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= this.plateColumnList.size()) {
                    break;
                }
                PlateColumn plateColumn = this.plateColumnList.get(i2);
                if (plateColumn != null && plateColumn.getPlateId() == this.columnPlateId) {
                    i = i2;
                    break;
                }
                i2++;
            }
            this.lastPlateColumn = this.plateColumnList.get(i);
            ((HomeContract.View) this.mRootView).showColumn(i);
        }
    }

    public void handlePlateColumnData() {
        List<PlateColumn> list = this.mPlateColumns;
        if (list != null) {
            PlateColumnManager.INSTANCE.handleNewData(list);
        }
    }

    public void selectTab(int i) {
        if (!ArrayUtils.hasNotItem(this.plateColumnList, i)) {
            this.curPlateColumn = this.plateColumnList.get(i);
        }
    }

    public void setLastPlateColumn(PlateColumn plateColumn) {
        this.lastPlateColumn = plateColumn;
    }

    public int getContentType() {
        PlateColumn plateColumn = this.curPlateColumn;
        if (plateColumn == null) {
            return 1;
        }
        return plateColumn.getContentType();
    }

    public boolean isUpPlate() {
        return this.curPlateColumn.getPlateType() == 4;
    }

    public boolean fromUpPlate() {
        return this.lastPlateColumn.getPlateType() == 4;
    }

    public void topNoticeAD() {
        ((HomeContract.View) this.mRootView).showTopNotice(this.mMarqueeService.getMarqueeData());
    }

    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        this.mMarqueeService.setMarqueeText(sessionNotice, view);
    }

    public void topNoticeToAD(int i) {
        this.mMarqueeService.topNoticeToAD(i);
    }

    @Subscriber(tag = "model")
    public void showGameModel(int i) {
        HomeContract.View view = (HomeContract.View) this.mRootView;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        view.showGameModel(z);
    }

    @Subscriber(tag = EventBusHub.MAIN.REFRESH_TIMBER_NOTICE_DATA)
    public void refreshNotice(int i) {
        topNoticeAD();
    }

    @Subscriber(tag = EventBusHub.REFRESH_MAIN_CHANNEL)
    public void refreshAddChannel(ArrayList<PlateColumn> arrayList) {
        ((HomeContract.View) this.mRootView).resetFragment(arrayList);
    }

    @Subscriber(tag = EventBusHub.REFRESH_MAIN_RESET_CHANNEL)
    public void refreshResetChannel(boolean z) {
        ((HomeContract.View) this.mRootView).resetFragment(PlateColumnManager.INSTANCE.fetchDefaultPlateColumn());
    }

    @Subscriber(tag = EventBusHub.REFRESH_INDEX_CHANNEL)
    public void changeItemChannel(int i) {
        ((HomeContract.View) this.mRootView).setCurrentItem(i);
    }
}
