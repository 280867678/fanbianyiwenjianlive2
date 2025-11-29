package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PlateColumnManager;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.service.MarqueeService;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.mvp.contract.HomeContract$Model;
import com.seven.movie.home.mvp.contract.HomeContract$View;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class HomePresenter extends HLWBasePresenter<HomeContract$Model, HomeContract$View> {
    public static final String ARGS_COLUMN_PLATE_ID = "column_plate_id";
    private int columnPlateId = null;
    private PlateColumn curPlateColumn;
    private PlateColumn lastPlateColumn;
    private MarqueeService mMarqueeService;
    private List<PlateColumn> mPlateColumns;
    private List<PlateColumn> plateColumnList;

    @Inject
    public HomePresenter(HomeContract$Model homeContract$Model, HomeContract$View homeContract$View) {
        super(homeContract$Model, homeContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mMarqueeService = (MarqueeService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_MARQUEE_SERVICE);
        loadColumnData();
        if (bundle != null) {
            this.columnPlateId = bundle.getInt(ARGS_COLUMN_PLATE_ID);
        }
        if (this.columnPlateId == null) {
            topNoticeAD();
        } else {
            ((HomeContract$View) this.mRootView).showSecondPage();
        }
    }

    public void loadColumnData() {
        ((HomeContract$Model) this.mModel).queryPlate().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new HomePresenter$1(this, this.mApplication));
    }

    private void createTestNewUp(List<PlateColumn> list) {
        PlateColumn plateColumn;
        String str = "createTestNewUp";
        Log.e(str, str);
        try {
            plateColumn = (PlateColumn) ((PlateColumn) list.get(0)).clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            plateColumn = null;
        }
        plateColumn.setPlateName("测试用户专区");
        plateColumn.setPlateType(4);
        list.add(0, plateColumn);
    }

    private void columnPosition() {
        if (!ArrayUtils.isEmpty(this.plateColumnList) && this.columnPlateId != 0) {
            int i = 0;
            for (int i2 = 0; i2 < this.plateColumnList.size(); i2++) {
                PlateColumn plateColumn = (PlateColumn) this.plateColumnList.get(i2);
                if (plateColumn != null) {
                    if (plateColumn.getPlateId() == this.columnPlateId) {
                        i = i2;
                        break;
                    }
                }
            }
            this.lastPlateColumn = (PlateColumn) this.plateColumnList.get(i);
            ((HomeContract$View) this.mRootView).showColumn(i);
        }
    }

    public void handlePlateColumnData() {
        List list = this.mPlateColumns;
        if (list != null) {
            PlateColumnManager.INSTANCE.handleNewData(list);
        }
    }

    public void selectTab(int i) {
        if (!ArrayUtils.hasNotItem(this.plateColumnList, i)) {
            this.curPlateColumn = (PlateColumn) this.plateColumnList.get(i);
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
        ((HomeContract$View) this.mRootView).showTopNotice(this.mMarqueeService.getMarqueeData());
    }

    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        this.mMarqueeService.setMarqueeText(sessionNotice, view);
    }

    public void topNoticeToAD(int i) {
        this.mMarqueeService.topNoticeToAD(i);
    }

    @Subscriber(tag = "model")
    public void showGameModel(int i) {
        HomeContract$View homeContract$View = (HomeContract$View) this.mRootView;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        homeContract$View.showGameModel(z);
    }

    @Subscriber(tag = "refresh_timber_notice_data")
    public void refreshNotice(int i) {
        topNoticeAD();
    }

    @Subscriber(tag = "refresh_main_channel")
    public void refreshAddChannel(ArrayList<PlateColumn> arrayList) {
        ((HomeContract$View) this.mRootView).resetFragment(arrayList);
    }

    @Subscriber(tag = "refresh_main_reset_channel")
    public void refreshResetChannel(boolean z) {
        ((HomeContract$View) this.mRootView).resetFragment(PlateColumnManager.INSTANCE.fetchDefaultPlateColumn());
    }

    @Subscriber(tag = "refresh_index_channel")
    public void changeItemChannel(int i) {
        ((HomeContract$View) this.mRootView).setCurrentItem(i);
    }
}
