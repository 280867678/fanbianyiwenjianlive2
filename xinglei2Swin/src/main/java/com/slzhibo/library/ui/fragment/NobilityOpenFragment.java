package com.slzhibo.library.ui.fragment;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.download.NobilityDownLoadManager;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenOrderActivity;
import com.slzhibo.library.ui.adapter.NobilityOpenAdapter;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenGrid;
import com.slzhibo.library.ui.view.headview.NobilityOpenHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import java.util.ArrayList;
import java.util.List;

public class NobilityOpenFragment extends BaseFragment {
    private LinearLayout llOpenBg;
    private LoadingDialog loadingDialog;
    private NobilityOpenAdapter mAdapter;
    private NobilityOpenHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private NobilityEntity nobilityEntity;
    private int nobleGrade = -1;
    private TextView tvFirstOpen;
    private TextView tvOpen;
    private TextView tvRenewalFee;
    private TextView tvTips;

    protected BasePresenter createPresenter() {
        return null;
    }

    public static NobilityOpenFragment newInstance(NobilityEntity nobilityEntity) {
        Bundle bundle = new Bundle();
        Fragment nobilityOpenFragment = new NobilityOpenFragment();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, nobilityEntity);
        nobilityOpenFragment.setArguments(bundle);
        return nobilityOpenFragment;
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_nobility_open;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.nobilityEntity = (NobilityEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        bundle = this.nobilityEntity;
        this.nobleGrade = bundle != null ? NumberUtils.string2int(bundle.type) : null;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.tvFirstOpen = (TextView) view.findViewById(R.id.tv_first_open);
        this.tvRenewalFee = (TextView) view.findViewById(R.id.tv_renewal_fee);
        this.tvOpen = (TextView) view.findViewById(R.id.tv_open);
        this.tvTips = (TextView) view.findViewById(R.id.tv_tips);
        this.llOpenBg = (LinearLayout) view.findViewById(R.id.ll_open_bg);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.loadingDialog = new LoadingDialog(this.mContext, getString(R.string.fq_nobility_open_loading_tips));
        this.tvOpen.setEnabled(AppUtils.isEnableNobility());
        initAdapter();
        if (this.nobilityEntity != null) {
            this.tvFirstOpen.setText(Html.fromHtml(getString(R.string.fq_nobility_open_first_tips, new Object[]{getPriceStr(this.nobilityEntity.getOpenPrice()), AppUtils.formatDisplayPrice(this.nobilityEntity.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext)})));
            this.tvRenewalFee.setText(Html.fromHtml(getString(R.string.fq_nobility_open_fee_tips, new Object[]{getPriceStr(this.nobilityEntity.getRenewPrice()), AppUtils.formatDisplayPrice(this.nobilityEntity.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext)})));
            int i = 4;
            this.tvTips.setVisibility(this.nobilityEntity.isBanBuy() != null ? null : 4);
            view = this.llOpenBg;
            if (this.nobilityEntity.isBanBuy() == null) {
                i = 0;
            }
            view.setVisibility(i);
            if (this.nobilityEntity.isBanBuy() == null) {
                this.tvOpen.setText(this.nobilityEntity.isRenew() != null ? R.string.fq_nobility_renewal_fee : R.string.fq_btn_open);
            }
        }
    }

    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.getInstance().throttleFirst(this.tvOpen, 500, new -$$Lambda$NobilityOpenFragment$axDglJHDxEPmB8xMmQAVigbNQic());
    }

    public /* synthetic */ void lambda$initListener$0$NobilityOpenFragment(Object obj) {
        if (AppUtils.isCanShowOpenNobilityAnim(this.nobleGrade) == null) {
            toNobilityOpenOrderActivity();
        } else if (FileUtils.isFileExists(NobilityDownLoadManager.getInstance().getNobilityFilePath(this.nobleGrade)) == null) {
            NobilityDownLoadManager.getInstance().updateAnimOnlineSingleRes(this.nobleGrade, this.loadingDialog, new ResultCallBack<String>() {
                public void onSuccess(String str) {
                    NobilityOpenFragment.this.dismissDialog();
                    NobilityOpenFragment.this.toNobilityOpenOrderActivity();
                }

                public void onError(int i, String str) {
                    NobilityOpenFragment.this.dismissDialog();
                    NobilityOpenFragment.this.showToast(R.string.fq_nobility_open_loading_fail_tips);
                }
            });
        } else {
            toNobilityOpenOrderActivity();
        }
    }

    private void initAdapter() {
        this.mHeadView = new NobilityOpenHeadView(this.mContext);
        this.mAdapter = new NobilityOpenAdapter(R.layout.fq_item_grid_nobility_open);
        LayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        this.mRecyclerView.addItemDecoration(new RVDividerNobilityOpenGrid(getContext(), R.color.fq_colorWhite));
        this.mRecyclerView.setLayoutManager(gridLayoutManager);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.setNewData(getList());
        this.mHeadView.initData(this.nobleGrade);
    }

    private List<MenuEntity> getList() {
        NobilityOpenFragment nobilityOpenFragment = this;
        List<MenuEntity> arrayList = new ArrayList();
        r2 = new int[14];
        int i = 0;
        r2[0] = R.drawable.fq_ic_nobility_privilege_label_2;
        r2[1] = R.drawable.fq_ic_nobility_privilege_label_5;
        r2[2] = R.drawable.fq_ic_nobility_privilege_label_4;
        r2[3] = R.drawable.fq_ic_nobility_privilege_label_3;
        r2[4] = R.drawable.fq_ic_nobility_privilege_label_1;
        r2[5] = R.drawable.fq_ic_nobility_privilege_label_6;
        r2[6] = R.drawable.fq_ic_nobility_privilege_label_7;
        r2[7] = R.drawable.fq_ic_nobility_privilege_label_8;
        r2[8] = R.drawable.fq_ic_nobility_privilege_label_12;
        r2[9] = R.drawable.fq_ic_nobility_stealth_in_list;
        r2[10] = R.drawable.fq_ic_nobility_privilege_label_11;
        r2[11] = R.drawable.fq_ic_nobility_privilege_label_10;
        r2[12] = R.drawable.fq_ic_nobility_privilege_label_9;
        r2[13] = R.drawable.fq_ic_nobility_privilege_label_14;
        String[] desc = getDesc();
        String[] stringArray = getResources().getStringArray(R.array.fq_nobility_privilege_open_tips);
        while (i < desc.length) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.menuDesc = desc[i];
            menuEntity.menuIcon = r2[i];
            if (nobilityOpenFragment.nobleGrade == 1 && i >= 5) {
                menuEntity.isSelected = true;
            }
            if (nobilityOpenFragment.nobleGrade == 2 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (nobilityOpenFragment.nobleGrade == 3 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (nobilityOpenFragment.nobleGrade == 4 && i >= 8) {
                menuEntity.isSelected = true;
            }
            if (nobilityOpenFragment.nobleGrade == 5 && i >= 9) {
                menuEntity.isSelected = true;
            }
            if (nobilityOpenFragment.nobleGrade == 6) {
                if (i >= 10) {
                    menuEntity.isSelected = true;
                }
            }
            arrayList.add(menuEntity);
            i++;
        }
        return arrayList;
    }

    private String[] getDesc() {
        switch (this.nobleGrade) {
            case 1:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_1);
            case 2:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_2);
            case 3:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_3);
            case 4:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_4);
            case 5:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_5);
            case 6:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_6);
            case 7:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_7);
            default:
                return getResources().getStringArray(R.array.fq_nobility_privilege_open_tips_desc_1);
        }
    }

    private String getPriceStr(String str) {
        return AppUtils.formatMoneyUnitStr(this.mContext, str, false);
    }

    private void dismissDialog() {
        Dialog dialog = this.loadingDialog;
        if (dialog != null && dialog.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }

    private void toNobilityOpenOrderActivity() {
        Intent intent = new Intent(this.mContext, NobilityOpenOrderActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, this.nobilityEntity);
        startActivity(intent);
    }
}
