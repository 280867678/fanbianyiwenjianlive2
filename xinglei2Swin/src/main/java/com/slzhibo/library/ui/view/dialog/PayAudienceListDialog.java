package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.TicketRoomInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.PayAudienceAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.RxViewUtils.RxViewAction;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;

public class PayAudienceListDialog extends BaseDialogFragment {
    private final int CONTENT_TYPE_1 = 1;
    private final int CONTENT_TYPE_2 = 2;
    private int contentType = 1;
    private ImageView ivRankDown;
    private String liveCount;
    private String liveId;
    private LinearLayout llAudienceContentView;
    private LinearLayout llBasicContentView;
    private PayAudienceAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private boolean rankUpSort = false;
    private SimpleUserCardCallback simpleUserCardCallback;
    private SmartRefreshLayout smartRefreshLayout;
    private long startLiveTimeMillis;
    private String switchAction;
    private TicketRoomInfoEntity ticketRoomInfoEntity;
    private TextView tvAudienceList;
    private TextView tvBasicInformation;
    private TextView tvCurrentPersonal;
    private TextView tvLiveIncome;
    private TextView tvLiveTime;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private TextView tvPersonal;
    private TextView tvStopBuy;
    private TextView tvTotalPersonal;

    public PayAudienceListDialog() {
        String str = "";
        this.liveId = str;
        this.liveCount = str;
        this.startLiveTimeMillis = 0;
    }

    public static PayAudienceListDialog newInstance(String str, String str2, long j, SimpleUserCardCallback simpleUserCardCallback) {
        Fragment payAudienceListDialog = new PayAudienceListDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putLong(ConstantUtils.RESULT_ITEM, j);
        payAudienceListDialog.setSimpleUserCardCallback(simpleUserCardCallback);
        payAudienceListDialog.setArguments(bundle);
        return payAudienceListDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.startLiveTimeMillis = bundle.getLong(ConstantUtils.RESULT_ITEM, 0);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_pay_audience_list;
    }

    protected void initView(View view) {
        this.tvBasicInformation = (TextView) view.findViewById(R.id.tv_basic_information);
        this.tvAudienceList = (TextView) view.findViewById(R.id.tv_audience_list);
        this.tvTotalPersonal = (TextView) view.findViewById(R.id.tv_total_personal);
        this.tvCurrentPersonal = (TextView) view.findViewById(R.id.tv_current_personal);
        this.tvLiveTime = (TextView) view.findViewById(R.id.tv_live_time);
        this.tvLiveIncome = (TextView) view.findViewById(R.id.tv_live_income);
        this.tvStopBuy = (TextView) view.findViewById(R.id.tv_stop_buy);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvPersonal = (TextView) view.findViewById(R.id.tv_personal);
        this.ivRankDown = (ImageView) view.findViewById(R.id.iv_rank_down);
        this.llBasicContentView = (LinearLayout) view.findViewById(R.id.ll_basic_content_view);
        this.llAudienceContentView = (LinearLayout) view.findViewById(R.id.ll_list_content_view);
        this.smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.record_refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view_record);
        initAdapter();
    }

    public void onResume() {
        super.onResume();
        this.pageNum = 1;
        sendBaseInfoRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        RxViewUtils.getInstance().throttleFirst(this.tvBasicInformation, 600, new RxViewAction() {
            public void action(Object obj) {
                if (PayAudienceListDialog.this.tvBasicInformation.isSelected() == null) {
                    PayAudienceListDialog.this.sendBaseInfoRequest();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvAudienceList, 600, new RxViewAction() {
            public void action(Object obj) {
                if (PayAudienceListDialog.this.tvAudienceList.isSelected() == null) {
                    obj = PayAudienceListDialog.this;
                    obj.pageNum = 1;
                    obj.sendAudienceListRequest(obj.rankUpSort, PayAudienceListDialog.this.pageNum, false, true);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvStopBuy, 600, new RxViewAction() {
            public void action(Object obj) {
                PayAudienceListDialog.this.sendStopRequest();
            }
        });
        this.smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = PayAudienceListDialog.this;
                refreshLayout.pageNum++;
                refreshLayout.sendAudienceListRequest(refreshLayout.rankUpSort, PayAudienceListDialog.this.pageNum, false, false);
            }
        });
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i);
                if (!(userEntity == null || PayAudienceListDialog.this.simpleUserCardCallback == null)) {
                    PayAudienceListDialog.this.simpleUserCardCallback.onUserItemClickListener(userEntity);
                }
            }
        });
        this.tvLoadingFail.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (PayAudienceListDialog.this.tvBasicInformation.isSelected() != null) {
                    PayAudienceListDialog.this.sendBaseInfoRequest();
                    return;
                }
                if (PayAudienceListDialog.this.tvAudienceList.isSelected() != null) {
                    view = PayAudienceListDialog.this;
                    view.pageNum = 1;
                    view.sendAudienceListRequest(view.rankUpSort, PayAudienceListDialog.this.pageNum, true, true);
                }
            }
        });
        this.ivRankDown.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = PayAudienceListDialog.this;
                view.rankUpSort = view.rankUpSort ^ true;
                view = PayAudienceListDialog.this;
                view.pageNum = 1;
                view.sendAudienceListRequest(view.rankUpSort, PayAudienceListDialog.this.pageNum, false, true);
            }
        });
    }

    public void setSimpleUserCardCallback(SimpleUserCardCallback simpleUserCardCallback) {
        this.simpleUserCardCallback = simpleUserCardCallback;
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_color_transparent, (float) ConvertUtils.dp2px(6.0f)));
        this.mAdapter = new PayAudienceAdapter(R.layout.fq_item_list_pay_audience);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 50));
    }

    private void showContentView(int i) {
        this.contentType = i;
        int i2 = 0;
        this.llBasicContentView.setVisibility(i == 1 ? 0 : 4);
        LinearLayout linearLayout = this.llAudienceContentView;
        if (i != 2) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        this.tvLoadingFail.setVisibility(4);
        this.tvLoading.setVisibility(4);
    }

    private void showLoadingView() {
        this.llBasicContentView.setVisibility(4);
        this.llAudienceContentView.setVisibility(4);
        this.tvLoadingFail.setVisibility(4);
        this.tvLoading.setVisibility(0);
    }

    private void showFailView() {
        this.llBasicContentView.setVisibility(4);
        this.llAudienceContentView.setVisibility(4);
        this.tvLoadingFail.setVisibility(0);
        this.tvLoading.setVisibility(4);
    }

    private void sendBaseInfoRequest() {
        this.tvBasicInformation.setSelected(true);
        this.tvAudienceList.setSelected(false);
        ApiRetrofit.getInstance().getApiService().getTicketRoomBaseInfoService(new RequestParams().getTicketRoomBaseInfoParams(this.liveId, this.liveCount)).map(new ServerResultFunction<TicketRoomInfoEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<TicketRoomInfoEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PayAudienceListDialog.this.showLoadingView();
            }

            public void accept(TicketRoomInfoEntity ticketRoomInfoEntity) {
                if (ticketRoomInfoEntity != null) {
                    PayAudienceListDialog.this.showContentView(1);
                    PayAudienceListDialog.this.initBaseInfo(ticketRoomInfoEntity);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                PayAudienceListDialog.this.showFailView();
            }
        });
    }

    private void sendAudienceListRequest(boolean z, int i, final boolean z2, final boolean z3) {
        this.tvBasicInformation.setSelected(false);
        this.tvAudienceList.setSelected(true);
        ApiRetrofit.getInstance().getApiService().getTicketRoomUserListService(new RequestParams().getTicketRoomBaseInfoParams(this.liveId, this.liveCount, z, i)).map(new ServerResultFunction<HttpResultPageModel<UserEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<UserEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (z2 != null) {
                    PayAudienceListDialog.this.showLoadingView();
                }
            }

            public void accept(HttpResultPageModel<UserEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    Collection collection = httpResultPageModel.dataList;
                    if (collection != null) {
                        int i = httpResultPageModel.totalRowsCount;
                        if (i < 0) {
                            i = 0;
                        }
                        PayAudienceListDialog.this.tvPersonal.setText(PayAudienceListDialog.this.mContext.getString(R.string.fq_pay_current_personal, new Object[]{String.valueOf(i)}));
                        PayAudienceListDialog.this.ivRankDown.setImageResource(PayAudienceListDialog.this.rankUpSort ? R.drawable.fq_ic_pay_audience_rank_up : R.drawable.fq_ic_pay_audience_rank_down);
                        if (z3) {
                            PayAudienceListDialog.this.mAdapter.setNewData(collection);
                        } else {
                            PayAudienceListDialog.this.mAdapter.addData(collection);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(PayAudienceListDialog.this.smartRefreshLayout, httpResultPageModel.isMorePage(), z3);
                        PayAudienceListDialog.this.showContentView(2);
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                PayAudienceListDialog.this.showFailView();
                if (z3 == null) {
                    PayAudienceListDialog.this.smartRefreshLayout.finishLoadMore();
                }
            }
        });
    }

    private void sendStopRequest() {
        TicketRoomInfoEntity ticketRoomInfoEntity = this.ticketRoomInfoEntity;
        String str = ticketRoomInfoEntity != null ? ticketRoomInfoEntity.isOpenTicketEnterEnable() ? "0" : "1" : "";
        this.switchAction = str;
        ApiRetrofit.getInstance().getApiService().getSwitchTicketRoomService(new RequestParams().getSwitchTicketRoomParams(this.liveId, this.liveCount, this.switchAction)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (TextUtils.equals(PayAudienceListDialog.this.switchAction, "1") != null) {
                    PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_open_buying_tickets);
                } else {
                    PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_stopping_buying_tickets);
                }
            }

            public void accept(Object obj) {
                if (obj != null) {
                    Object obj2 = "1";
                    if (TextUtils.equals(PayAudienceListDialog.this.switchAction, obj2) != null) {
                        PayAudienceListDialog.this.ticketRoomInfoEntity.setTicketRoomSwitch(obj2);
                        PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_stop_buying_tickets);
                    } else {
                        PayAudienceListDialog.this.ticketRoomInfoEntity.setTicketRoomSwitch("0");
                        PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_open_tickets);
                        PayAudienceListDialog.this.showToast(R.string.fq_pay_stopped_buying_tickets_tips);
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void initBaseInfo(TicketRoomInfoEntity ticketRoomInfoEntity) {
        long currentTimeMillis = ((System.currentTimeMillis() - this.startLiveTimeMillis) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
        if (currentTimeMillis < 1) {
            currentTimeMillis = 0;
        }
        this.ticketRoomInfoEntity = ticketRoomInfoEntity;
        this.tvTotalPersonal.setText(ticketRoomInfoEntity.totalUserNum);
        this.tvCurrentPersonal.setText(ticketRoomInfoEntity.currentUserNum);
        this.tvLiveTime.setText(this.mContext.getString(R.string.fq_live_time_minute, new Object[]{String.valueOf(currentTimeMillis)}));
        this.tvLiveIncome.setText(AppUtils.formatMoneyUnitStr(this.mContext, ticketRoomInfoEntity.income, true));
        this.tvStopBuy.setText(ticketRoomInfoEntity.isOpenTicketEnterEnable() != null ? R.string.fq_pay_stop_buying_tickets : R.string.fq_pay_open_tickets);
    }
}
