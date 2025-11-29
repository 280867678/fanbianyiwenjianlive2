package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAchieveAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.headview.UserAchieveHeadView;
import com.slzhibo.library.ui.view.headview.UserAchieveHeadView.OnAchieveTagClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;

public class UserAchieveDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_1 = 1;
    private final int CONTENT_TYPE_2 = 2;
    private int contentType = 1;
    private boolean isDimAmount = false;
    private ImageView ivClose;
    private ImageView ivDetailAchieve;
    private ImageView ivHelp;
    private ImageView ivStaBg;
    private RecyclerView recyclerView;
    private NestedScrollView rlAchieveDetailBg;
    private String role;
    private SmartRefreshLayout smartRefreshLayout;
    private String totalAchieveCount = "0";
    private TextView tvAchieveTitle;
    private TextView tvActivityTime;
    private TextView tvActivityTitle;
    private TextView tvDialogTitle;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private UserAchieveAdapter userAchieveAdapter;
    private UserAchieveHeadView userAchieveHeadView;
    private UserEntity userEntity;
    private String userId;

    protected double getHeightScale() {
        return 0.6d;
    }

    public static UserAchieveDialog newInstance(UserEntity userEntity, String str) {
        Fragment userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    public static UserAchieveDialog newInstance(UserEntity userEntity, String str, boolean z) {
        Fragment userAchieveDialog = new UserAchieveDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_COUNT, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        userAchieveDialog.setArguments(bundle);
        return userAchieveDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.totalAchieveCount = bundle.getString(ConstantUtils.RESULT_COUNT, "0");
        this.isDimAmount = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.userEntity = (UserEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        bundle = this.userEntity;
        String str = "";
        this.userId = bundle == null ? str : bundle.getUserId();
        bundle = this.userEntity;
        if (bundle != null) {
            str = TextUtils.isEmpty(bundle.getUserRole()) != null ? this.userEntity.getRole() : this.userEntity.getUserRole();
        }
        this.role = str;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_achieve_ta_achieve_view;
    }

    protected void initView(View view) {
        this.ivClose = (ImageView) view.findViewById(R.id.iv_close);
        this.ivHelp = (ImageView) view.findViewById(R.id.iv_help);
        this.ivDetailAchieve = (ImageView) view.findViewById(R.id.iv_detail_achieve);
        this.ivStaBg = (ImageView) view.findViewById(R.id.iv_star_bg);
        this.tvDialogTitle = (TextView) view.findViewById(R.id.tv_dialog_title);
        this.tvAchieveTitle = (TextView) view.findViewById(R.id.tv_achieve_title);
        this.tvActivityTitle = (TextView) view.findViewById(R.id.tv_activity_title);
        this.tvActivityTime = (TextView) view.findViewById(R.id.tv_activity_time);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.rlAchieveDetailBg = (NestedScrollView) view.findViewById(R.id.rl_achieve_detail_bg);
        this.smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.record_refreshLayout);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view_record);
        initUserAchieveAdapter();
    }

    public void onResume() {
        super.onResume();
        if (this.userEntity != null) {
            UserAchieveHeadView userAchieveHeadView = this.userAchieveHeadView;
            if (userAchieveHeadView != null) {
                userAchieveHeadView.initData(AppUtils.isAnchor(this.role), this.userEntity.getName(), this.userEntity.getAvatar(), this.totalAchieveCount);
            }
        }
        this.pageNum = 1;
        sendRequest(this.role, this.pageNum, true, true);
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivClose.setOnClickListener(new -$$Lambda$UserAchieveDialog$W1YFJjm8-SfMeU-QGW7CeHMKyi8());
        this.userAchieveHeadView.setOnAchieveTagClickListener(new OnAchieveTagClickListener() {
            public void onAnchorAchieveListener() {
                UserAchieveDialog.this.role = "1";
                BaseRxDialogFragment baseRxDialogFragment = UserAchieveDialog.this;
                baseRxDialogFragment.pageNum = 1;
                baseRxDialogFragment.sendRequest(baseRxDialogFragment.role, UserAchieveDialog.this.pageNum, false, true);
            }

            public void onUserAchieveListener() {
                UserAchieveDialog.this.role = "2";
                BaseRxDialogFragment baseRxDialogFragment = UserAchieveDialog.this;
                baseRxDialogFragment.pageNum = 1;
                baseRxDialogFragment.sendRequest(baseRxDialogFragment.role, UserAchieveDialog.this.pageNum, false, true);
            }
        });
        this.userAchieveAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                UserAchieveEntity userAchieveEntity = (UserAchieveEntity) baseQuickAdapter.getItem(i);
                if (userAchieveEntity != null) {
                    UserAchieveDialog.this.showContentView(2);
                    UserAchieveDialog.this.showAchieveDetail(userAchieveEntity);
                }
            }
        });
        this.ivHelp.setOnClickListener(new -$$Lambda$UserAchieveDialog$z54AFUOot40wa-6i8YywNN01Ylg());
        this.smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = UserAchieveDialog.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest(refreshLayout.role, UserAchieveDialog.this.pageNum, false, false);
            }
        });
        this.tvLoadingFail.setOnClickListener(new -$$Lambda$UserAchieveDialog$Vb6AmZa6MG4HkVaxDIYbXIbJdI4());
    }

    public /* synthetic */ void lambda$initListener$0$UserAchieveDialog(View view) {
        if (this.contentType == 1) {
            dismiss();
        } else {
            showContentView(1);
        }
    }

    public /* synthetic */ void lambda$initListener$1$UserAchieveDialog(View view) {
        CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_ACHIEVEMENT_DESC, getString(R.string.fq_achieve_rule_tips), true, 0.46d).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$initListener$2$UserAchieveDialog(View view) {
        this.pageNum = 1;
        sendRequest(this.role, this.pageNum, true, true);
    }

    public float getDimAmount() {
        return this.isDimAmount ? super.getDimAmount() : 0.0f;
    }

    private void initUserAchieveAdapter() {
        this.userAchieveHeadView = new UserAchieveHeadView(this.mContext);
        this.userAchieveAdapter = new UserAchieveAdapter(R.layout.fq_item_grid_achieve_ta_achieve_view);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.setAdapter(this.userAchieveAdapter);
        this.userAchieveAdapter.bindToRecyclerView(this.recyclerView);
        this.userAchieveAdapter.addHeaderView(this.userAchieveHeadView);
        if (this.userEntity != null) {
            UserAchieveHeadView userAchieveHeadView = this.userAchieveHeadView;
            if (userAchieveHeadView != null) {
                userAchieveHeadView.initData(AppUtils.isAnchor(this.role), this.userEntity.getName(), this.userEntity.getAvatar(), this.totalAchieveCount);
            }
        }
    }

    private void sendRequest(String str, int i, final boolean z, final boolean z2) {
        ApiRetrofit.getInstance().getApiService().getAchieveWallService(new RequestParams().getAchievementWallParams(this.userId, str, i)).map(new ServerResultFunction<HttpResultPageModel<UserAchieveEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<UserAchieveEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (z != null) {
                    UserAchieveDialog.this.showLoading();
                }
            }

            public void accept(HttpResultPageModel<UserAchieveEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    Collection collection = httpResultPageModel.dataList;
                    if (collection != null) {
                        if (z2) {
                            UserAchieveDialog.this.userAchieveAdapter.setNewData(collection);
                        } else {
                            UserAchieveDialog.this.userAchieveAdapter.addData(collection);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(UserAchieveDialog.this.smartRefreshLayout, httpResultPageModel.isMorePage(), z2);
                        UserAchieveDialog.this.showContentView(1);
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                UserAchieveDialog.this.showFailView();
                if (z2 == null) {
                    UserAchieveDialog.this.smartRefreshLayout.finishLoadMore();
                }
            }
        });
    }

    private void showContentView(int i) {
        this.contentType = i;
        int i2 = 4;
        this.tvLoading.setVisibility(4);
        this.tvLoadingFail.setVisibility(4);
        this.tvDialogTitle.setVisibility(i == 1 ? 0 : 4);
        this.smartRefreshLayout.setVisibility(i == 1 ? 0 : 4);
        FrameLayout frameLayout = this.rlAchieveDetailBg;
        if (i == 2) {
            i2 = 0;
        }
        frameLayout.setVisibility(i2);
        this.ivClose.setImageResource(i == 1 ? R.drawable.fq_ic_achieve_close_white : R.drawable.fq_ic_achieve_back_white);
        this.ivStaBg.setImageResource(i == 1 ? R.drawable.fq_ic_achieve_star_bg : R.drawable.fq_ic_achieve_star_bg_2);
    }

    private void showLoading() {
        this.tvLoading.setVisibility(0);
        this.tvLoadingFail.setVisibility(4);
        this.smartRefreshLayout.setVisibility(4);
        this.rlAchieveDetailBg.setVisibility(4);
    }

    private void showFailView() {
        this.tvLoadingFail.setVisibility(0);
        this.tvLoading.setVisibility(4);
        this.smartRefreshLayout.setVisibility(4);
        this.rlAchieveDetailBg.setVisibility(4);
    }

    private void showAchieveDetail(UserAchieveEntity userAchieveEntity) {
        GlideUtils.loadImage(this.mContext, this.ivDetailAchieve, userAchieveEntity.url);
        this.tvAchieveTitle.setText(userAchieveEntity.name);
        this.tvActivityTitle.setText(userAchieveEntity.remark);
        if (userAchieveEntity.isForeverValid()) {
            this.tvActivityTime.setText(this.mContext.getString(R.string.fq_achieve_get_achieve_time_desc, new Object[]{userAchieveEntity.getCreateTime(), getString(R.string.fq_achieve_get_achieve_forever_valid)}));
            return;
        }
        TextView textView = this.tvActivityTime;
        Context context = this.mContext;
        int i = R.string.fq_achieve_get_achieve_time_desc;
        Object[] objArr = new Object[2];
        objArr[0] = userAchieveEntity.getCreateTime();
        objArr[1] = getString(R.string.fq_achieve_get_achieve_valid_days, new Object[]{userAchieveEntity.getDays()});
        textView.setText(context.getString(i, objArr));
    }
}
