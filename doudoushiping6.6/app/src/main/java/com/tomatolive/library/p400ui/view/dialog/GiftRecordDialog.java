package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.ReceiveGiftRecordEntity;
import com.tomatolive.library.model.ReceiveGiftRecordPageEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.p400ui.adapter.GiftRecordAdapter;
import com.tomatolive.library.p400ui.interfaces.impl.SimpleUserCardCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.Collection;

/* renamed from: com.tomatolive.library.ui.view.dialog.GiftRecordDialog */
/* loaded from: classes5.dex */
public class GiftRecordDialog extends BaseBottomDialogFragment {
    private GiftRecordAdapter adapter;
    private boolean isDownFresh;
    private int liveCount;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RecyclerView recyclerView;
    private SimpleUserCardCallback simpleUserCardCallback;
    private TextView tv_expected_profits;
    private TextView tv_rewards_personal;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    public static GiftRecordDialog newInstance(int i, SimpleUserCardCallback simpleUserCardCallback) {
        GiftRecordDialog giftRecordDialog = new GiftRecordDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        giftRecordDialog.setArguments(bundle);
        giftRecordDialog.setSimpleUserCardCallback(simpleUserCardCallback);
        return giftRecordDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveCount = bundle.getInt(ConstantUtils.RESULT_COUNT);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_layout_bottom_gift_record_view;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C14375R.C14378id.refreshLayout);
        this.recyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.rv_operate);
        this.tv_expected_profits = (TextView) view.findViewById(C14375R.C14378id.tv_expected_profits);
        this.tv_rewards_personal = (TextView) view.findViewById(C14375R.C14378id.tv_rewards_personal);
        initAdapter();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.isDownFresh = true;
        this.pageNum = 1;
        this.mSmartRefreshLayout.mo33349h();
        sendRequest();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mSmartRefreshLayout.mo33373a(new AbstractC11542e() { // from class: com.tomatolive.library.ui.view.dialog.GiftRecordDialog.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                GiftRecordDialog.this.isDownFresh = false;
                GiftRecordDialog.this.pageNum++;
                GiftRecordDialog.this.sendRequest();
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                GiftRecordDialog.this.isDownFresh = true;
                GiftRecordDialog giftRecordDialog = GiftRecordDialog.this;
                giftRecordDialog.pageNum = 1;
                giftRecordDialog.sendRequest();
                jVar.mo33366c();
            }
        });
        this.adapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GiftRecordDialog.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                ReceiveGiftRecordEntity receiveGiftRecordEntity = (ReceiveGiftRecordEntity) baseQuickAdapter.getItem(i);
                if (receiveGiftRecordEntity != null && GiftRecordDialog.this.simpleUserCardCallback != null) {
                    UserEntity userEntity = new UserEntity();
                    userEntity.setUserId(receiveGiftRecordEntity.userId);
                    userEntity.setAvatar(receiveGiftRecordEntity.avatar);
                    userEntity.setName(receiveGiftRecordEntity.name);
                    userEntity.setSex(receiveGiftRecordEntity.sex);
                    userEntity.setExpGrade(receiveGiftRecordEntity.expGrade);
                    userEntity.setGuardType(NumberUtils.string2int(receiveGiftRecordEntity.guardType));
                    userEntity.setRole(receiveGiftRecordEntity.role);
                    userEntity.setNobilityType(receiveGiftRecordEntity.nobilityType);
                    userEntity.setUserRole(receiveGiftRecordEntity.userRole);
                    GiftRecordDialog.this.simpleUserCardCallback.onUserItemClickListener(userEntity);
                }
            }
        });
    }

    private void initAdapter() {
        this.adapter = new GiftRecordAdapter(C14375R.C14379layout.fq_item_list_gift_record_view);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 40));
        this.adapter.setHeaderAndEmpty(true);
    }

    public void setSimpleUserCardCallback(SimpleUserCardCallback simpleUserCardCallback) {
        this.simpleUserCardCallback = simpleUserCardCallback;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.maxHeightScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getLiveCountPageService(new RequestParams().getLiveCountPageService(this.pageNum, this.liveCount)).m15073u(new ServerResultFunction<ReceiveGiftRecordPageEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GiftRecordDialog.4
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<ReceiveGiftRecordPageEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GiftRecordDialog.3
            public void accept(ReceiveGiftRecordPageEntity receiveGiftRecordPageEntity) {
                if (receiveGiftRecordPageEntity != null) {
                    ReceiveGiftRecordPageEntity.GiftStatisticsEntity giftStatisticsEntity = receiveGiftRecordPageEntity.statis;
                    if (giftStatisticsEntity != null) {
                        GiftRecordDialog.this.tv_expected_profits.setText(GiftRecordDialog.this.mContext.getString(C14375R.string.fq_git_expected_profits, AppUtils.formatDisplayPrice(giftStatisticsEntity.totalPracticalPrice, false)));
                        GiftRecordDialog.this.tv_rewards_personal.setText(GiftRecordDialog.this.mContext.getString(C14375R.string.fq_git_rewards_personal, String.valueOf(giftStatisticsEntity.payMemberCount)));
                    }
                    HttpResultPageModel<ReceiveGiftRecordEntity> httpResultPageModel = receiveGiftRecordPageEntity.page;
                    if (httpResultPageModel != null) {
                        if (GiftRecordDialog.this.isDownFresh) {
                            GiftRecordDialog.this.adapter.setNewData(httpResultPageModel.dataList);
                        } else {
                            GiftRecordDialog.this.adapter.addData((Collection) httpResultPageModel.dataList);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(GiftRecordDialog.this.mSmartRefreshLayout, httpResultPageModel.isMorePage(), GiftRecordDialog.this.isDownFresh);
                    }
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                if (!GiftRecordDialog.this.isDownFresh) {
                    GiftRecordDialog.this.mSmartRefreshLayout.mo33363d();
                }
            }
        });
    }
}
