package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.event.HJProductUpdateEvent;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.adapter.HJProductConfigAdapter;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback;
import com.slzhibo.library.ui.presenter.HJProductConfigPresenter;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.HJProductListEmptyView;
import com.slzhibo.library.ui.view.iview.IHJProductConfigView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class HJProductConfigActivity extends BaseActivity<HJProductConfigPresenter> implements IHJProductConfigView {
    private final int REQUEST_CODE_ADD = 11000;
    private HJProductActionMenuDialog actionMenuDialog;
    private HJProductListEmptyView emptyView;
    private boolean isAllCheck = false;
    private View llStatusBg;
    private SmartRefreshLayout mSmartRefreshLayout;
    private HJProductConfigAdapter productConfigAdapter;
    private RecyclerView recyclerView;
    private View rlBottomBg;
    private BGATitleBar titleBar;
    private TextView tvAddProduct;
    private TextView tvAllUncheck;
    private TextView tvStatusDel;

    public void onOperationBatchProductFail(int i) {
    }

    public void onOperationSingleProductFail(int i) {
    }

    public void onResultError(int i) {
    }

    protected HJProductConfigPresenter createPresenter() {
        return new HJProductConfigPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_hj_activity_product_config;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.titleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        this.rlBottomBg = findViewById(R.id.rl_bottom_bg);
        this.tvAddProduct = (TextView) findViewById(R.id.tv_add_product);
        this.tvAllUncheck = (TextView) findViewById(R.id.tv_status_all_uncheck);
        this.llStatusBg = findViewById(R.id.ll_status_bg);
        this.tvStatusDel = (TextView) findViewById(R.id.tv_status_del);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        initTitleBar();
        initAdapter();
        sendDataListRequest(true, true);
        if (SysConfigInfoManager.getInstance().isShowHjGuide() != null) {
            SysConfigInfoManager.getInstance().setShowHjGuide(false);
            showGuideDialog();
        }
    }

    public void initListener() {
        super.initListener();
        this.titleBar.setDelegate(new Delegate() {
            public void onClickRightSecondaryCtv() {
            }

            public void onClickTitleCtv() {
            }

            public void onClickLeftCtv() {
                HJProductConfigActivity.this.onBackPressed();
            }

            public void onClickRightCtv() {
                HJProductConfigActivity.this.updateConfigAdapterEditStatus();
            }
        });
        this.tvAddProduct.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HJProductConfigActivity.this.toProductAdd(null);
            }
        });
        findViewById(R.id.tv_status_all_up).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (HJProductConfigActivity.this.isSelectProductNum() == null) {
                    HJProductConfigActivity.this.showToast(R.string.fq_hj_select_product_tips);
                } else {
                    HJProductConfigActivity.this.showAllUpDialog();
                }
            }
        });
        findViewById(R.id.tv_status_all_down).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (HJProductConfigActivity.this.isSelectProductNum() == null) {
                    HJProductConfigActivity.this.showToast(R.string.fq_hj_select_product_tips);
                } else {
                    HJProductConfigActivity.this.showAllDownDialog();
                }
            }
        });
        this.tvStatusDel.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (HJProductConfigActivity.this.isSelectProductNum() == null) {
                    HJProductConfigActivity.this.showToast(R.string.fq_hj_select_product_tips);
                    return;
                }
                view = HJProductConfigActivity.this;
                view.showDeleteDialog(true, -1, null, view.productConfigAdapter.getSelectProductIDList());
            }
        });
        this.tvAllUncheck.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = HJProductConfigActivity.this;
                view.isAllCheck = view.isAllCheck ^ 1;
                HJProductConfigActivity.this.productConfigAdapter.switchAllSelectProductList(HJProductConfigActivity.this.isAllCheck);
                HJProductConfigActivity.this.tvAllUncheck.setText(HJProductConfigActivity.this.isAllCheck ? R.string.fq_hj_product_status_all_uncheck : R.string.fq_hj_product_status_all_check);
                view = HJProductConfigActivity.this;
                view.formatDeleteView(view.getSelectProductNum());
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = HJProductConfigActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendDataListRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductConfigActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                HJProductConfigActivity.this.sendDataListRequest(true, true);
            }
        });
        this.productConfigAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity != null) {
                    if (HJProductConfigActivity.this.productConfigAdapter.isEdit() != null) {
                        HJProductConfigActivity.this.addSelectProduct(hJProductEntity);
                    } else if (hJProductEntity.isForbiddenFlag() != null) {
                        HJProductConfigActivity.this.showToast(R.string.fq_hj_product_is_forbidden_tips);
                    } else {
                        HJProductConfigActivity.this.toProductAdd(hJProductEntity);
                    }
                }
            }
        });
        this.productConfigAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity != null) {
                    view = view.getId();
                    if (view == R.id.iv_more) {
                        HJProductConfigActivity.this.showActionMenuDialog(i, hJProductEntity);
                    } else if (view == R.id.iv_sort_choose) {
                        HJProductConfigActivity.this.addSelectProduct(hJProductEntity);
                    }
                }
            }
        });
    }

    private void initTitleBar() {
        this.titleBar.setLeftDrawable(R.drawable.fq_ic_title_back);
        this.titleBar.setTitleText(getString(R.string.fq_hj_product_config));
        this.titleBar.setRightText(getString(R.string.fq_hj_product_status_batch_eidt));
    }

    private void initAdapter() {
        this.emptyView = new HJProductListEmptyView(this.mContext);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.productConfigAdapter = new HJProductConfigAdapter(R.layout.fq_hj_item_list_product_config, false);
        this.recyclerView.setAdapter(this.productConfigAdapter);
        this.productConfigAdapter.bindToRecyclerView(this.recyclerView);
        this.productConfigAdapter.setEmptyView(this.emptyView);
        this.emptyView.setAddProductClickListener(new OnClickListener() {
            public void onClick(View view) {
                HJProductConfigActivity.this.toProductAdd(null);
            }
        });
        formatDeleteView(0);
    }

    private void sendDataListRequest(boolean z, boolean z2) {
        if (z2) {
            this.pageNum = 1;
        }
        ((HJProductConfigPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z, this.pageNum, z2);
    }

    public void onDataListSuccess(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            int i = 0;
            this.isAllCheck = false;
            this.tvAllUncheck.setText(R.string.fq_hj_product_status_all_check);
            formatDeleteView(0);
            this.productConfigAdapter.clearSelectProductList();
            this.productConfigAdapter.setNewData(list);
            View view = this.rlBottomBg;
            if (list.isEmpty() != null) {
                i = 8;
            }
            view.setVisibility(i);
        } else {
            this.productConfigAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onOperationSingleProductSuccess(int i, int i2, HJProductEntity hJProductEntity) {
        if (i != 1) {
            int i3 = 0;
            if (i == 2) {
                postHJProductUpdateEvent();
                showToast(R.string.fq_hj_shelf_all_down_success_tips);
                hJProductEntity.setPutAwayFlag(false);
                this.productConfigAdapter.setData(i2, hJProductEntity);
                return;
            } else if (i == 3) {
                postHJProductUpdateEvent();
                this.productConfigAdapter.remove(i2);
                i = this.rlBottomBg;
                if (this.productConfigAdapter.getData().isEmpty() != 0) {
                    i3 = 8;
                }
                i.setVisibility(i3);
                return;
            } else {
                return;
            }
        }
        showToast(R.string.fq_hj_shelf_all_up_success_tips);
        hJProductEntity.setPutAwayFlag(true);
        this.productConfigAdapter.setData(i2, hJProductEntity);
    }

    public void onOperationBatchProductSuccess(int i) {
        if (i == 1) {
            showToast(R.string.fq_hj_shelf_all_up_success_tips);
            sendDataListRequest(false, true);
            updateConfigAdapterEditStatus();
        } else if (i == 2) {
            postHJProductUpdateEvent();
            showToast(R.string.fq_hj_shelf_all_down_success_tips);
            sendDataListRequest(false, true);
            updateConfigAdapterEditStatus();
        } else if (i == 3) {
            postHJProductUpdateEvent();
            deleteSelectProductList();
        }
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 11000) {
            sendDataListRequest(0, 1);
        }
    }

    private int getSelectProductNum() {
        return this.productConfigAdapter.getSelectProductNum();
    }

    private boolean isSelectProductNum() {
        return getSelectProductNum() > 0;
    }

    private void formatDeleteView(int i) {
        TextView textView = this.tvStatusDel;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getString(R.string.fq_hj_product_status_del));
        stringBuilder.append("(");
        stringBuilder.append(i);
        stringBuilder.append(")");
        textView.setText(stringBuilder.toString());
    }

    private void showAllUpDialog() {
        SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_hj_shelf_all_up_title_tips), this.mContext.getString(R.string.fq_hj_shelf_all_up_content_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_hj_sure_shelf_all_up), R.color.fq_text_black, new OnClickListener() {
            public void onClick(View view) {
                ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationBatchProduct(1, HJProductConfigActivity.this.productConfigAdapter.getSelectProductIDList());
            }
        }).show(getSupportFragmentManager());
    }

    private void showAllDownDialog() {
        SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_hj_shelf_all_down_title_tips), this.mContext.getString(R.string.fq_hj_shelf_all_down_content_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_hj_sure_shelf_all_down), R.color.fq_text_black, new OnClickListener() {
            public void onClick(View view) {
                ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationBatchProduct(2, HJProductConfigActivity.this.productConfigAdapter.getSelectProductIDList());
            }
        }).show(getSupportFragmentManager());
    }

    private void showDeleteDialog(boolean z, int i, HJProductEntity hJProductEntity, List<String> list) {
        final boolean z2 = z;
        final List<String> list2 = list;
        final int i2 = i;
        final HJProductEntity hJProductEntity2 = hJProductEntity;
        SureCancelDialog.newInstance(null, this.mContext.getString(R.string.fq_hj_product_delete_tips), this.mContext.getString(R.string.fq_btn_cancel), this.mContext.getString(R.string.fq_btn_confirm), R.color.fq_text_black, new OnClickListener() {
            public void onClick(View view) {
                if (z2 != null) {
                    ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationBatchProduct(3, list2);
                } else {
                    ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationSingleProduct(3, i2, hJProductEntity2, list2);
                }
            }
        }).show(getSupportFragmentManager());
    }

    private void showActionMenuDialog(final int i, final HJProductEntity hJProductEntity) {
        OnHJProductCallback anonymousClass15 = new SimpleOnHJProductCallback() {
            public void onProductOperationListener(int i) {
                super.onProductOperationListener(i);
                List arrayList = new ArrayList();
                arrayList.add(hJProductEntity.id);
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            HJProductConfigActivity.this.showDeleteDialog(false, i, hJProductEntity, arrayList);
                        } else if (i == 8) {
                            i = new StringBuilder();
                            i.append(AppUtils.getImgDownloadURl());
                            i.append("build/");
                            i.append("sales-data.html");
                            i.append("?");
                            i.append("productId");
                            i.append("=");
                            i.append(hJProductEntity.id);
                            i = i.toString();
                            Intent intent = new Intent(HJProductConfigActivity.this.mContext, WebViewActivity.class);
                            intent.putExtra("url", i);
                            intent.putExtra("title", HJProductConfigActivity.this.getString(R.string.fq_hj_sales_data));
                            HJProductConfigActivity.this.startActivity(intent);
                        }
                    } else if (hJProductEntity.isForbiddenFlag() != 0) {
                        HJProductConfigActivity.this.showToast(R.string.fq_hj_product_down_fail_tips);
                    } else {
                        ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationSingleProduct(2, i, hJProductEntity, arrayList);
                    }
                } else if (hJProductEntity.isForbiddenFlag() != 0) {
                    HJProductConfigActivity.this.showToast(R.string.fq_hj_product_up_fail_tips);
                } else {
                    ((HJProductConfigPresenter) HJProductConfigActivity.this.mPresenter).sendOperationSingleProduct(1, i, hJProductEntity, arrayList);
                }
            }
        };
        if (this.actionMenuDialog == 0) {
            this.actionMenuDialog = HJProductActionMenuDialog.newInstance(hJProductEntity, anonymousClass15);
            this.actionMenuDialog.show(getSupportFragmentManager());
            return;
        }
        i = new Bundle();
        i.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.actionMenuDialog.setArguments(i);
        this.actionMenuDialog.setCallback(anonymousClass15);
        this.actionMenuDialog.show(getSupportFragmentManager());
    }

    private void switchSelectProductUpDown(boolean z) {
        Observable.just(this.productConfigAdapter.getData()).map(new -$$Lambda$HJProductConfigActivity$s3F3sESi7rvcc0oiRls-1t4wsvk(this, z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                HJProductConfigActivity.this.productConfigAdapter.clearSelectProductList();
                HJProductConfigActivity.this.productConfigAdapter.notifyDataSetChanged();
                HJProductConfigActivity.this.updateConfigAdapterEditStatus();
            }
        });
    }

    public /* synthetic */ Boolean lambda$switchSelectProductUpDown$0$HJProductConfigActivity(boolean z, List list) throws Exception {
        for (HJProductEntity hJProductEntity : list) {
            for (HJProductEntity hJProductEntity2 : this.productConfigAdapter.getSelectedProductList()) {
                if (TextUtils.equals(hJProductEntity.id, hJProductEntity2.id)) {
                    hJProductEntity.setPutAwayFlag(z);
                }
            }
        }
        return Boolean.valueOf(true);
    }

    private void deleteSelectProductList() {
        Observable.just(this.productConfigAdapter.getData()).map(new -$$Lambda$HJProductConfigActivity$IoZf-z38DStNeTqX2VHTX0WNbXk()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() {
            public void accept(Boolean bool) {
                HJProductConfigActivity.this.productConfigAdapter.clearSelectProductList();
                HJProductConfigActivity.this.productConfigAdapter.notifyDataSetChanged();
                HJProductConfigActivity.this.rlBottomBg.setVisibility(HJProductConfigActivity.this.productConfigAdapter.getData().isEmpty() ? 8 : 0);
                HJProductConfigActivity.this.updateConfigAdapterEditStatus();
            }
        });
    }

    public /* synthetic */ Boolean lambda$deleteSelectProductList$1$HJProductConfigActivity(List list) throws Exception {
        list.removeAll(this.productConfigAdapter.getSelectedProductList());
        return Boolean.valueOf(true);
    }

    private void toProductAdd(HJProductEntity hJProductEntity) {
        Intent intent = new Intent(this.mContext, HJProductAddActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductEntity);
        startActivityForResult(intent, 11000);
    }

    private void updateConfigAdapterEditStatus() {
        HJProductConfigAdapter hJProductConfigAdapter = this.productConfigAdapter;
        hJProductConfigAdapter.setEdit(hJProductConfigAdapter.isEdit() ^ 1);
        this.titleBar.setRightText(getString(this.productConfigAdapter.isEdit() ? R.string.fq_btn_cancel : R.string.fq_hj_product_status_batch_eidt));
        int i = 0;
        this.llStatusBg.setVisibility(this.productConfigAdapter.isEdit() ? 0 : 4);
        TextView textView = this.tvAddProduct;
        if (this.productConfigAdapter.isEdit()) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    private void showGuideDialog() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.getImgDownloadURl());
        stringBuilder.append("build/");
        stringBuilder.append("goods-setting-desc.html");
        String stringBuilder2 = stringBuilder.toString();
        ActivityListEntity activityListEntity = new ActivityListEntity();
        activityListEntity.urlLink = stringBuilder2;
        GiftBagWebViewDialog.newInstance(activityListEntity).show(getSupportFragmentManager());
    }

    private void addSelectProduct(HJProductEntity hJProductEntity) {
        this.productConfigAdapter.addSelectProduct(hJProductEntity);
        this.isAllCheck = this.productConfigAdapter.getSelectProductNum() == this.productConfigAdapter.getData().size() ? true : null;
        this.tvAllUncheck.setText(this.isAllCheck ? R.string.fq_hj_product_status_all_uncheck : R.string.fq_hj_product_status_all_check);
        formatDeleteView(getSelectProductNum());
    }

    private void postHJProductUpdateEvent() {
        EventBus.getDefault().post(new HJProductUpdateEvent());
    }
}
