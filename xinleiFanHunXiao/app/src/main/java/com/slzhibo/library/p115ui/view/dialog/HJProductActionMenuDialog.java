package com.slzhibo.library.p115ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.p115ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.p115ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.p115ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p115ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog */
/* loaded from: classes11.dex */
public class HJProductActionMenuDialog extends BaseBottomDialogFragment {
    private YYLinkActionMenuAdapter actionMenuAdapter;
    private OnHJProductCallback callback;
    private HJProductEntity productEntity;
    private RecyclerView recyclerView;

    public static HJProductActionMenuDialog newInstance(HJProductEntity hJProductEntity, OnHJProductCallback onHJProductCallback) {
        Bundle bundle = new Bundle();
        HJProductActionMenuDialog hJProductActionMenuDialog = new HJProductActionMenuDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductActionMenuDialog.setArguments(bundle);
        hJProductActionMenuDialog.setCallback(onHJProductCallback);
        return hJProductActionMenuDialog;
    }

    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.productEntity = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseBottomDialogFragment
    protected int getLayoutRes() {
        return C6128R.C6135layout.fq_hj_dialog_action_menu;
    }

    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseBottomDialogFragment
    protected void initView(View view) {
        this.recyclerView = (RecyclerView) view.findViewById(C6128R.C6133id.rv_operate);
        initActionMenuAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.p115ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(C6128R.C6133id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HJProductActionMenuDialog.this.dismiss();
            }
        });
        this.actionMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.dialog.HJProductActionMenuDialog.2
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null && HJProductActionMenuDialog.this.callback != null) {
                    HJProductActionMenuDialog.this.callback.onProductOperationListener(menuEntity.getMenuType());
                    HJProductActionMenuDialog.this.dismiss();
                }
            }
        });
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.actionMenuAdapter.setNewData(getMenuEntityList());
    }

    public void setCallback(OnHJProductCallback onHJProductCallback) {
        this.callback = onHJProductCallback;
    }

    private void initActionMenuAdapter() {
        this.actionMenuAdapter = new YYLinkActionMenuAdapter(C6128R.C6135layout.fq_item_actionsheet_text);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, C6128R.C6131color.fq_view_divider_color));
        this.actionMenuAdapter.bindToRecyclerView(this.recyclerView);
        this.recyclerView.setAdapter(this.actionMenuAdapter);
    }

    private List<MenuEntity> getMenuEntityList() {
        int i;
        String[] stringArray = getResources().getStringArray(C6128R.array.fq_hj_product_action_menu);
        ArrayList arrayList = new ArrayList();
        String str = stringArray[0];
        HJProductEntity hJProductEntity = this.productEntity;
        if (hJProductEntity == null || !hJProductEntity.isPutAwayFlag()) {
            i = 1;
        } else {
            str = this.mContext.getString(C6128R.string.fq_hj_product_shelf_down);
            i = 2;
        }
        arrayList.add(getMenuEntity(str, i));
        arrayList.add(getMenuEntity(stringArray[1], 8));
        arrayList.add(getMenuEntity(stringArray[2], 3));
        return arrayList;
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }
}
