package com.tomatolive.library.p400ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.download.NobilityDownLoadManager;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.NobilityEntity;
import com.tomatolive.library.p400ui.activity.noble.NobilityOpenOrderActivity;
import com.tomatolive.library.p400ui.adapter.NobilityOpenAdapter;
import com.tomatolive.library.p400ui.view.dialog.LoadingDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerNobilityOpenGrid;
import com.tomatolive.library.p400ui.view.headview.NobilityOpenHeadView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.FileUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.RxViewUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.fragment.NobilityOpenFragment */
/* loaded from: classes5.dex */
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

    @Override // com.tomatolive.library.base.BaseFragment
    protected C14432a createPresenter() {
        return null;
    }

    public static NobilityOpenFragment newInstance(NobilityEntity nobilityEntity) {
        Bundle bundle = new Bundle();
        NobilityOpenFragment nobilityOpenFragment = new NobilityOpenFragment();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, nobilityEntity);
        nobilityOpenFragment.setArguments(bundle);
        return nobilityOpenFragment;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public int getLayoutId() {
        return C14375R.C14379layout.fq_fragment_nobility_open;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.nobilityEntity = (NobilityEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        NobilityEntity nobilityEntity = this.nobilityEntity;
        this.nobleGrade = nobilityEntity != null ? NumberUtils.string2int(nobilityEntity.type) : 0;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initView(View view, @AbstractC0209ag Bundle bundle) {
        this.tvFirstOpen = (TextView) view.findViewById(C14375R.C14378id.tv_first_open);
        this.tvRenewalFee = (TextView) view.findViewById(C14375R.C14378id.tv_renewal_fee);
        this.tvOpen = (TextView) view.findViewById(C14375R.C14378id.tv_open);
        this.tvTips = (TextView) view.findViewById(C14375R.C14378id.tv_tips);
        this.llOpenBg = (LinearLayout) view.findViewById(C14375R.C14378id.ll_open_bg);
        this.mRecyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.recycler_view);
        this.loadingDialog = new LoadingDialog(this.mContext, getString(C14375R.string.fq_nobility_open_loading_tips));
        this.tvOpen.setEnabled(AppUtils.isEnableNobility());
        initAdapter();
        if (this.nobilityEntity != null) {
            this.tvFirstOpen.setText(Html.fromHtml(getString(C14375R.string.fq_nobility_open_first_tips, getPriceStr(this.nobilityEntity.getOpenPrice()), AppUtils.formatDisplayPrice(this.nobilityEntity.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            this.tvRenewalFee.setText(Html.fromHtml(getString(C14375R.string.fq_nobility_open_fee_tips, getPriceStr(this.nobilityEntity.getRenewPrice()), AppUtils.formatDisplayPrice(this.nobilityEntity.getRebatePrice(), false), AppUtils.getNobilityGoldUnitStr(this.mContext))));
            int i = 4;
            this.tvTips.setVisibility(this.nobilityEntity.isBanBuy() ? 0 : 4);
            LinearLayout linearLayout = this.llOpenBg;
            if (!this.nobilityEntity.isBanBuy()) {
                i = 0;
            }
            linearLayout.setVisibility(i);
            if (!this.nobilityEntity.isBanBuy()) {
                this.tvOpen.setText(this.nobilityEntity.isRenew() ? C14375R.string.fq_nobility_renewal_fee : C14375R.string.fq_btn_open);
            }
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.getInstance().throttleFirst(this.tvOpen, 500, new RxViewUtils.RxViewAction() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$NobilityOpenFragment$LC8lZQIgQk1uJBeolsbtXwldlso
            @Override // com.tomatolive.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                NobilityOpenFragment.this.lambda$initListener$0$NobilityOpenFragment(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityOpenFragment(Object obj) {
        if (!AppUtils.isCanShowOpenNobilityAnim(this.nobleGrade)) {
            toNobilityOpenOrderActivity();
        } else if (!FileUtils.isFileExists(NobilityDownLoadManager.getInstance().getNobilityFilePath(this.nobleGrade))) {
            NobilityDownLoadManager.getInstance().updateAnimOnlineSingleRes(this.nobleGrade, this.loadingDialog, new ResultCallBack<String>() { // from class: com.tomatolive.library.ui.fragment.NobilityOpenFragment.1
                public void onSuccess(String str) {
                    NobilityOpenFragment.this.dismissDialog();
                    NobilityOpenFragment.this.toNobilityOpenOrderActivity();
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i, String str) {
                    NobilityOpenFragment.this.dismissDialog();
                    NobilityOpenFragment.this.showToast(C14375R.string.fq_nobility_open_loading_fail_tips);
                }
            });
        } else {
            toNobilityOpenOrderActivity();
        }
    }

    private void initAdapter() {
        this.mHeadView = new NobilityOpenHeadView(this.mContext);
        this.mAdapter = new NobilityOpenAdapter(C14375R.C14379layout.fq_item_grid_nobility_open);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        this.mRecyclerView.addItemDecoration(new RVDividerNobilityOpenGrid(getContext(), C14375R.color.fq_colorWhite));
        this.mRecyclerView.setLayoutManager(gridLayoutManager);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.setNewData(getList());
        this.mHeadView.initData(this.nobleGrade);
    }

    private List<MenuEntity> getList() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {C14375R.C14377drawable.fq_ic_nobility_privilege_label_2, C14375R.C14377drawable.fq_ic_nobility_privilege_label_5, C14375R.C14377drawable.fq_ic_nobility_privilege_label_4, C14375R.C14377drawable.fq_ic_nobility_privilege_label_3, C14375R.C14377drawable.fq_ic_nobility_privilege_label_1, C14375R.C14377drawable.fq_ic_nobility_privilege_label_6, C14375R.C14377drawable.fq_ic_nobility_privilege_label_7, C14375R.C14377drawable.fq_ic_nobility_privilege_label_8, C14375R.C14377drawable.fq_ic_nobility_privilege_label_12, C14375R.C14377drawable.fq_ic_nobility_stealth_in_list, C14375R.C14377drawable.fq_ic_nobility_privilege_label_11, C14375R.C14377drawable.fq_ic_nobility_privilege_label_10, C14375R.C14377drawable.fq_ic_nobility_privilege_label_9, C14375R.C14377drawable.fq_ic_nobility_privilege_label_14};
        String[] desc = getDesc();
        String[] stringArray = getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips);
        for (int i = 0; i < desc.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.menuDesc = desc[i];
            menuEntity.menuIcon = iArr[i];
            if (this.nobleGrade == 1 && i >= 5) {
                menuEntity.isSelected = true;
            }
            if (this.nobleGrade == 2 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.nobleGrade == 3 && i >= 6) {
                menuEntity.isSelected = true;
            }
            if (this.nobleGrade == 4 && i >= 8) {
                menuEntity.isSelected = true;
            }
            if (this.nobleGrade == 5 && i >= 9) {
                menuEntity.isSelected = true;
            }
            if (this.nobleGrade == 6 && i >= 10) {
                menuEntity.isSelected = true;
            }
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private String[] getDesc() {
        switch (this.nobleGrade) {
            case 1:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_1);
            case 2:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_2);
            case 3:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_3);
            case 4:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_4);
            case 5:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_5);
            case 6:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_6);
            case 7:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_7);
            default:
                return getResources().getStringArray(C14375R.array.fq_nobility_privilege_open_tips_desc_1);
        }
    }

    private String getPriceStr(String str) {
        return AppUtils.formatMoneyUnitStr(this.mContext, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog() {
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.loadingDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toNobilityOpenOrderActivity() {
        Intent intent = new Intent(this.mContext, NobilityOpenOrderActivity.class);
        intent.putExtra(ConstantUtils.RESULT_ITEM, this.nobilityEntity);
        startActivity(intent);
    }
}
