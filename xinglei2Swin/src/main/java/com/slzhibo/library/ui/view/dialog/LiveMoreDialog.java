package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.custom.LiveMorePanelView;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import java.util.ArrayList;
import java.util.List;

public class LiveMoreDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private LiveMorePanelView componentsPanelControl;
    private int contentType = 1;
    private boolean isOpenShelf = false;
    private boolean isTranOpen = false;
    private boolean isVideoLink = false;
    private LinearLayout llDotBg;
    private OnMenuItemClickListener onItemClickListener;
    private TextView tvFail;
    private TextView tvLoading;
    private ViewPager viewPagerGame;

    public interface OnMenuItemClickListener {
        void onItemClick(int i, MenuEntity menuEntity);
    }

    public float getDimAmount() {
        return 0.0f;
    }

    public static LiveMoreDialog newInstance(boolean z, boolean z2, boolean z3, OnMenuItemClickListener onMenuItemClickListener) {
        Bundle bundle = new Bundle();
        Fragment liveMoreDialog = new LiveMoreDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ITEM, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        liveMoreDialog.setOnItemClickListener(onMenuItemClickListener);
        liveMoreDialog.setArguments(bundle);
        return liveMoreDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_live_game_view;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isTranOpen = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.isVideoLink = bundle.getBoolean(ConstantUtils.RESULT_ITEM, false);
        this.isOpenShelf = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
    }

    protected void initView(View view) {
        this.viewPagerGame = (ViewPager) view.findViewById(R.id.view_pager);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading_view);
        this.tvFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.llDotBg = (LinearLayout) view.findViewById(R.id.ll_dot_bg);
        showLoading(2);
    }

    protected void initListener(View view) {
        super.initListener(view);
    }

    public void onResume() {
        super.onResume();
        LiveMorePanelView liveMorePanelView = this.componentsPanelControl;
        if (liveMorePanelView == null) {
            this.componentsPanelControl = new LiveMorePanelView(this.mContext, this.viewPagerGame, this.llDotBg, getMenuList());
            OnMenuItemClickListener onMenuItemClickListener = this.onItemClickListener;
            if (onMenuItemClickListener != null) {
                this.componentsPanelControl.setOnItemClickListener(onMenuItemClickListener);
                return;
            }
            return;
        }
        liveMorePanelView.updateDataList(getMenuList());
    }

    public void setOnItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.onItemClickListener = onMenuItemClickListener;
    }

    public void updateShowPrivateMsgRedDot() {
        LiveMorePanelView liveMorePanelView = this.componentsPanelControl;
        if (liveMorePanelView != null) {
            liveMorePanelView.notifyDataAdapterByPrivateMsgRedDot();
        }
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

    private List<MenuEntity> getMenuList() {
        MenuEntity menuEntity;
        List<MenuEntity> arrayList = new ArrayList();
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_live_more_menu);
        int[] iArr = new int[]{R.drawable.fq_ic_live_more_translate_def, R.drawable.fq_ic_live_more_msg, R.drawable.fq_ic_live_more_line_change, R.drawable.fq_ic_qm_menu, R.drawable.fq_ic_yy_link_more_connect, R.drawable.fq_ic_hj_shelf, R.drawable.fq_ic_ly_bluetooth, R.drawable.fq_ic_sj_set_card};
        int[] iArr2 = new int[]{273, 274, 279, 275, 276, 277, 278, 280};
        if (SysConfigInfoManager.getInstance().isEnableTranslation()) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[0];
            menuEntity.menuIcon = iArr[0];
            menuEntity.menuType = iArr2[0];
            menuEntity.isSelected = this.isTranOpen;
            arrayList.add(menuEntity);
        }
        if (AppUtils.isEnablePrivateMsg()) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[1];
            menuEntity.menuIcon = iArr[1];
            menuEntity.menuType = iArr2[1];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        menuEntity = new MenuEntity();
        menuEntity.menuTitle = stringArray[2];
        menuEntity.menuIcon = iArr[2];
        menuEntity.menuType = iArr2[2];
        menuEntity.isSelected = false;
        arrayList.add(menuEntity);
        if (AppUtils.isEnableQMInteract()) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[3];
            menuEntity.menuIcon = iArr[3];
            menuEntity.menuType = iArr2[3];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        if (AppUtils.isEnableYYLink() && this.isVideoLink) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[4];
            menuEntity.menuIcon = iArr[4];
            menuEntity.menuType = iArr2[4];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        if (this.isOpenShelf) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[5];
            menuEntity.menuIcon = iArr[5];
            menuEntity.menuType = iArr2[5];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        if (SysConfigInfoManager.getInstance().isEnableBluetooth()) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[6];
            menuEntity.menuIcon = iArr[6];
            menuEntity.menuType = iArr2[6];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        if (SysConfigInfoManager.getInstance().isEnableCardSetup()) {
            menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[7];
            menuEntity.menuIcon = iArr[7];
            menuEntity.menuType = iArr2[7];
            menuEntity.isSelected = false;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }
}
