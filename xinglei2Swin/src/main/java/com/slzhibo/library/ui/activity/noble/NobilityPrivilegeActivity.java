package com.slzhibo.library.ui.activity.noble;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.blankj.utilcode.util.ConvertUtils;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.adapter.NobilityPrivilegeAdapter;
import com.slzhibo.library.ui.presenter.NobilityPrivilegePresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView;
import com.slzhibo.library.ui.view.iview.INobilityPrivilegeView;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.ArrayList;
import java.util.List;

public class NobilityPrivilegeActivity extends BaseActivity<NobilityPrivilegePresenter> implements INobilityPrivilegeView {
    private BGATitleBar bgaTitleBar;
    private int bgaTitleBarHeight;
    private LinearLayout llTitleBarBg;
    private NobilityPrivilegeAdapter mAdapter;
    private NobilityPrivilegeHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private int nobleGrade = -1;

    public void onDataFail() {
    }

    public void onResultError(int i) {
    }

    protected NobilityPrivilegePresenter createPresenter() {
        return new NobilityPrivilegePresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_nobility_privilege;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(false).init();
    }

    public void initView(Bundle bundle) {
        this.llTitleBarBg = (LinearLayout) findViewById(R.id.ll_title_bar_bg);
        this.bgaTitleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.bgaTitleBarHeight = ConvertUtils.dp2px(50.0f);
        this.bgaTitleBar.setLeftDrawable(R.drawable.fq_ic_title_back_white);
        this.bgaTitleBar.setRightDrawable(R.drawable.fq_ic_my_live_car_help_white);
        initAdapter();
        ((NobilityPrivilegePresenter) this.mPresenter).getInitData(this.mStateView);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$NobilityPrivilegeActivity$pjclRfODvE3cpc3ahZ90D-deCzw());
        this.bgaTitleBar.setDelegate(new Delegate() {
            public void onClickRightSecondaryCtv() {
            }

            public void onClickTitleCtv() {
            }

            public void onClickLeftCtv() {
                NobilityPrivilegeActivity.this.onBackPressed();
            }

            public void onClickRightCtv() {
                Intent intent = new Intent(NobilityPrivilegeActivity.this.mContext, WebViewActivity.class);
                intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
                intent.putExtra("url", ConstantUtils.APP_PARAM_NOBLE_DESC);
                intent.putExtra("title", NobilityPrivilegeActivity.this.getString(R.string.fq_nobility_desc_faq));
                NobilityPrivilegeActivity.this.startActivity(intent);
            }
        });
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            private int totalDy = null;

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                this.totalDy += i2;
                if (this.totalDy < null) {
                    this.totalDy = 0;
                }
                if (this.totalDy < NobilityPrivilegeActivity.this.bgaTitleBarHeight) {
                    NobilityPrivilegeActivity.this.llTitleBarBg.setBackgroundColor(Color.argb((int) ((((float) this.totalDy) / ((float) NobilityPrivilegeActivity.this.bgaTitleBarHeight)) * 1132396544), 255, 255, 255));
                    NobilityPrivilegeActivity.this.bgaTitleBar.setLeftDrawable(R.drawable.fq_ic_title_back_white);
                    NobilityPrivilegeActivity.this.bgaTitleBar.setRightDrawable(R.drawable.fq_ic_my_live_car_help_white);
                    NobilityPrivilegeActivity.this.bgaTitleBar.setTitleText("");
                    NobilityPrivilegeActivity.this.mImmersionBar.statusBarDarkFont(false).init();
                    return;
                }
                NobilityPrivilegeActivity.this.llTitleBarBg.setBackgroundColor(Color.argb(255, 255, 255, 255));
                NobilityPrivilegeActivity.this.bgaTitleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
                NobilityPrivilegeActivity.this.bgaTitleBar.setRightDrawable(R.drawable.fq_ic_my_live_car_help);
                NobilityPrivilegeActivity.this.bgaTitleBar.setTitleText(NobilityPrivilegeActivity.this.getString(R.string.fq_nobility_my));
                NobilityPrivilegeActivity.this.mImmersionBar.statusBarDarkFont(1).init();
            }
        });
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    view = new Intent(NobilityPrivilegeActivity.this.mContext, WebViewActivity.class);
                    view.putExtra("url", NobilityPrivilegeActivity.this.getH5Url(i));
                    view.putExtra("title", menuEntity.menuTitle);
                    NobilityPrivilegeActivity.this.mContext.startActivity(view);
                }
            }
        });
        this.mHeadView.setOnEnterHideListener(new -$$Lambda$NobilityPrivilegeActivity$sGoBCOrBb0cE5K3bO2a1WATEBXo());
    }

    public /* synthetic */ void lambda$initListener$0$NobilityPrivilegeActivity() {
        ((NobilityPrivilegePresenter) this.mPresenter).getInitData(this.mStateView);
    }

    public /* synthetic */ void lambda$initListener$1$NobilityPrivilegeActivity(boolean z) {
        if (this.nobleGrade > 4) {
            ((NobilityPrivilegePresenter) this.mPresenter).setEnterHide(z);
        }
    }

    private void initAdapter() {
        this.mHeadView = new NobilityPrivilegeHeadView(this.mContext);
        this.mAdapter = new NobilityPrivilegeAdapter(R.layout.fq_item_list_nobility_privilege);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.addFooterView(new NobilityPrivilegeFooterView(this.mContext));
    }

    private List<MenuEntity> getList() {
        List<MenuEntity> arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R.array.fq_nobility_privilege_tips);
        r2 = new int[11];
        int i = 0;
        r2[0] = R.drawable.fq_ic_nobility_privilege_label_1;
        r2[1] = R.drawable.fq_ic_nobility_privilege_label_2;
        r2[2] = R.drawable.fq_ic_nobility_privilege_label_3;
        r2[3] = R.drawable.fq_ic_nobility_privilege_label_4;
        r2[4] = R.drawable.fq_ic_nobility_privilege_label_5;
        r2[5] = R.drawable.fq_ic_nobility_privilege_label_6;
        r2[6] = R.drawable.fq_ic_nobility_privilege_label_7;
        r2[7] = R.drawable.fq_ic_nobility_privilege_label_8;
        r2[8] = R.drawable.fq_ic_nobility_privilege_label_9;
        r2[9] = R.drawable.fq_ic_nobility_privilege_label_10;
        r2[10] = R.drawable.fq_ic_nobility_privilege_label_11;
        while (i < getListLen(r2)) {
            arrayList.add(new MenuEntity(stringArray[i], r2[i]));
            i++;
        }
        return arrayList;
    }

    private int getListLen(int[] iArr) {
        switch (this.nobleGrade) {
            case 1:
                return 5;
            case 2:
            case 3:
                return 6;
            case 4:
            case 5:
            case 6:
                return 8;
            case 7:
                return iArr.length;
            default:
                return 5;
        }
    }

    public void onDataSuccess(MyNobilityEntity myNobilityEntity) {
        this.nobleGrade = NumberUtils.string2int(myNobilityEntity.nobilityType);
        this.mHeadView.initData(myNobilityEntity);
        this.mAdapter.setNewData(getList());
    }

    public void onEnterHideSuccess(boolean z) {
        UserInfoManager.getInstance().setEnterHide(z);
    }

    public void onEnterHideFail(String str) {
        showToast(str);
        this.mHeadView.toggleEnterHideCheckBox();
        UserInfoManager.getInstance().setEnterHide(this.mHeadView.isEnterHide());
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                showToast(nobilityOpenEvent.toastTips);
            }
            ((NobilityPrivilegePresenter) this.mPresenter).getInitData(this.mStateView);
        }
    }

    private String getH5Url(int i) {
        i = getResources().getStringArray(R.array.fq_nobility_h5_url)[i];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.getUploadUrl());
        stringBuilder.append(PayResultp.HTML);
        stringBuilder.append("/");
        stringBuilder.append(i);
        stringBuilder.append("?");
        stringBuilder.append(System.currentTimeMillis());
        return stringBuilder.toString();
    }
}
