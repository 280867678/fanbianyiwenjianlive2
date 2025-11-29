package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.custom.ComponentsPanelControl;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class ComponentsDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private ComponentsPanelControl componentsPanelControl;
    private int contentType = 1;
    private boolean isLotteryBoomStatus = false;
    private LinearLayout llDotBg;
    private OnGameItemClickListener onItemClickListener;
    private TextView tvFail;
    private TextView tvLoading;
    private ViewPager viewPagerGame;

    public interface OnGameItemClickListener {
        void onItemClick(int i, ComponentsEntity componentsEntity);
    }

    public float getDimAmount() {
        return 0.0f;
    }

    public static ComponentsDialog newInstance(boolean z, OnGameItemClickListener onGameItemClickListener) {
        Bundle bundle = new Bundle();
        Fragment componentsDialog = new ComponentsDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        componentsDialog.setOnItemClickListener(onGameItemClickListener);
        componentsDialog.setArguments(bundle);
        return componentsDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_live_game_view;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isLotteryBoomStatus = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    protected void initView(View view) {
        this.viewPagerGame = (ViewPager) view.findViewById(R.id.view_pager);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading_view);
        this.tvFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.llDotBg = (LinearLayout) view.findViewById(R.id.ll_dot_bg);
        sendRequest();
    }

    public void onResume() {
        super.onResume();
        ComponentsPanelControl componentsPanelControl = this.componentsPanelControl;
        if (componentsPanelControl != null) {
            componentsPanelControl.notifyDataAdapter(this.isLotteryBoomStatus);
        }
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.tvFail.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                ComponentsDialog.this.sendRequest();
            }
        });
    }

    public void setOnItemClickListener(OnGameItemClickListener onGameItemClickListener) {
        this.onItemClickListener = onGameItemClickListener;
    }

    private void showLoading(int i) {
        this.contentType = i;
        int i2 = 0;
        this.tvLoading.setVisibility(i == 1 ? 0 : 4);
        this.tvFail.setVisibility(i == 3 ? 0 : 4);
        ViewGroup viewGroup = this.viewPagerGame;
        if (i != 2) {
            i2 = 4;
        }
        viewGroup.setVisibility(i2);
    }

    private void sendRequest() {
        sendDataRequest();
    }

    private void sendDataRequest() {
        List localCacheComponentsList = CacheUtils.getLocalCacheComponentsList();
        showLoading(2);
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            initComponentsPanelControlView(formatDataList(null));
        } else {
            initComponentsPanelControlView(formatDataList(localCacheComponentsList));
        }
    }

    private void showDefaultComponents() {
        initComponentsPanelControlView(null);
    }

    private void initComponentsPanelControlView(List<ComponentsEntity> list) {
        if (list == null || list.isEmpty()) {
            list = formatDataList(null);
        }
        ComponentsPanelControl componentsPanelControl = this.componentsPanelControl;
        if (componentsPanelControl == null) {
            this.componentsPanelControl = new ComponentsPanelControl(this.mContext, this.viewPagerGame, this.llDotBg, list);
            list = this.onItemClickListener;
            if (list != null) {
                this.componentsPanelControl.setOnItemClickListener(list);
                return;
            }
            return;
        }
        componentsPanelControl.updateDataList(list);
    }

    private List<ComponentsEntity> formatDataList(List<ComponentsEntity> list) {
        List<ComponentsEntity> arrayList = new ArrayList();
        if (!(list == null || list.isEmpty())) {
            for (ComponentsEntity componentsEntity : list) {
                if (componentsEntity.isCacheLotteryComponents()) {
                    componentsEntity.name = this.mContext.getString(R.string.fq_lottery_menu);
                }
                arrayList.add(componentsEntity);
            }
        }
        return arrayList;
    }
}
