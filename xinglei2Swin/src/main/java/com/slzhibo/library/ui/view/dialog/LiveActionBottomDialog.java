package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.adapter.ActionSheetDialogAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;

public class LiveActionBottomDialog extends BaseBottomDialogFragment {
    public static final int LIVE_ACTION_BANNED = 2;
    private static final String LIVE_ACTION_BANNED_STR = "isBanned";
    public static final int LIVE_ACTION_CREATE_CHAT = 5;
    private static final String LIVE_ACTION_CREATE_CHAT_STR = "isCreateChat";
    private static final String LIVE_ACTION_CREATE_PAY_LIVE = "isPayLive";
    public static final int LIVE_ACTION_CTRL = 1;
    private static final String LIVE_ACTION_CTRL_STR = "isCtrl";
    public static final int LIVE_ACTION_KICK_OUT = 4;
    private static final String LIVE_ACTION_ROLE = "role";
    public static final int LIVE_ACTION_SHIELDED = 3;
    private static final String LIVE_ACTION_SHIELDED_STR = "isShielded";
    private OnLiveActionListener onLiveActionListener;

    public interface OnLiveActionListener {
        void onLiveAction(int i, boolean z);
    }

    public static LiveActionBottomDialog create(String str, OnLiveActionListener onLiveActionListener) {
        Fragment liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("role", str);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, OnLiveActionListener onLiveActionListener) {
        Fragment liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("role", str);
        bundle.putBoolean(LIVE_ACTION_SHIELDED_STR, z);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, boolean z2, OnLiveActionListener onLiveActionListener) {
        return create(str, z, z2, false, onLiveActionListener);
    }

    public static LiveActionBottomDialog create(String str, boolean z, boolean z2, boolean z3, OnLiveActionListener onLiveActionListener) {
        Fragment liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("role", str);
        bundle.putBoolean(LIVE_ACTION_SHIELDED_STR, z);
        bundle.putBoolean(LIVE_ACTION_BANNED_STR, z2);
        bundle.putBoolean(LIVE_ACTION_CREATE_PAY_LIVE, z3);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener);
        return liveActionBottomDialog;
    }

    public static LiveActionBottomDialog create(String str, boolean z, boolean z2, boolean z3, boolean z4, OnLiveActionListener onLiveActionListener) {
        Fragment liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("role", str);
        bundle.putBoolean(LIVE_ACTION_CTRL_STR, z);
        bundle.putBoolean(LIVE_ACTION_SHIELDED_STR, z2);
        bundle.putBoolean(LIVE_ACTION_BANNED_STR, z3);
        bundle.putBoolean(LIVE_ACTION_CREATE_CHAT_STR, z4);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(onLiveActionListener);
        return liveActionBottomDialog;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_live_action;
    }

    protected void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_operate);
        Adapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R.layout.fq_item_actionsheet_text, getMenuList());
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (LiveActionBottomDialog.this.onLiveActionListener != null) {
                    LiveActionBottomDialog.this.dismiss();
                    MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                    if (menuEntity != null) {
                        LiveActionBottomDialog.this.onLiveActionListener.onLiveAction(menuEntity.menuType, menuEntity.isSelected ^ 1);
                    }
                }
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$LiveActionBottomDialog$7oygmIeKRJUjjG2s5FyYlqDtvXk());
    }

    public /* synthetic */ void lambda$initView$0$LiveActionBottomDialog(View view) {
        dismiss();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.slzhibo.library.model.MenuEntity> getMenuList() {
        /*
        r11 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = "role";
        r1 = r11.getArgumentsString(r1);
        r2 = "isCtrl";
        r2 = r11.getArgumentsBoolean(r2);
        r3 = "isBanned";
        r3 = r11.getArgumentsBoolean(r3);
        r4 = "isShielded";
        r4 = r11.getArgumentsBoolean(r4);
        r5 = "isCreateChat";
        r5 = r11.getArgumentsBoolean(r5);
        r6 = "isPayLive";
        r6 = r11.getArgumentsBoolean(r6);
        r7 = r1.hashCode();
        r8 = 1;
        r9 = 2;
        r10 = 3;
        switch(r7) {
            case 49: goto L_0x0052;
            case 50: goto L_0x0048;
            case 51: goto L_0x003e;
            case 52: goto L_0x0033;
            case 53: goto L_0x0034;
            default: goto L_0x0033;
        };
    L_0x0033:
        goto L_0x005c;
    L_0x0034:
        r7 = "5";
        r1 = r1.equals(r7);
        if (r1 == 0) goto L_0x005c;
    L_0x003c:
        r1 = 0;
        goto L_0x005d;
    L_0x003e:
        r7 = "3";
        r1 = r1.equals(r7);
        if (r1 == 0) goto L_0x005c;
    L_0x0046:
        r1 = 2;
        goto L_0x005d;
    L_0x0048:
        r7 = "2";
        r1 = r1.equals(r7);
        if (r1 == 0) goto L_0x005c;
    L_0x0050:
        r1 = 3;
        goto L_0x005d;
    L_0x0052:
        r7 = "1";
        r1 = r1.equals(r7);
        if (r1 == 0) goto L_0x005c;
    L_0x005a:
        r1 = 1;
        goto L_0x005d;
    L_0x005c:
        r1 = -1;
    L_0x005d:
        r7 = 4;
        if (r1 == 0) goto L_0x011a;
    L_0x0060:
        if (r1 == r8) goto L_0x00c0;
    L_0x0062:
        if (r1 == r9) goto L_0x008c;
    L_0x0064:
        if (r1 == r10) goto L_0x0079;
    L_0x0066:
        if (r4 == 0) goto L_0x006b;
    L_0x0068:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded_cancel;
        goto L_0x006d;
    L_0x006b:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded;
    L_0x006d:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r10, r4);
        r0.add(r1);
        return r0;
    L_0x0079:
        if (r4 == 0) goto L_0x007e;
    L_0x007b:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded_cancel;
        goto L_0x0080;
    L_0x007e:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded;
    L_0x0080:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r10, r4);
        r0.add(r1);
        return r0;
    L_0x008c:
        if (r3 == 0) goto L_0x0091;
    L_0x008e:
        r1 = com.slzhibo.library.R.string.btn_cancel_banned;
        goto L_0x0093;
    L_0x0091:
        r1 = com.slzhibo.library.R.string.btn_banned;
    L_0x0093:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r9, r3);
        r0.add(r1);
        if (r6 != 0) goto L_0x00ad;
    L_0x00a0:
        r1 = com.slzhibo.library.R.string.btn_kick_out;
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r7);
        r0.add(r1);
    L_0x00ad:
        if (r4 == 0) goto L_0x00b2;
    L_0x00af:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded_cancel;
        goto L_0x00b4;
    L_0x00b2:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded;
    L_0x00b4:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r10, r4);
        r0.add(r1);
        return r0;
    L_0x00c0:
        if (r5 == 0) goto L_0x00d6;
    L_0x00c2:
        r1 = com.slzhibo.library.utils.AppUtils.isEnablePrivateMsg();
        if (r1 == 0) goto L_0x00d6;
    L_0x00c8:
        r1 = com.slzhibo.library.R.string.fq_create_chat;
        r1 = r11.getString(r1);
        r5 = 5;
        r1 = r11.getMenuEntity(r1, r5);
        r0.add(r1);
    L_0x00d6:
        if (r2 == 0) goto L_0x00db;
    L_0x00d8:
        r1 = com.slzhibo.library.R.string.fq_my_live_house_manager_cancel;
        goto L_0x00dd;
    L_0x00db:
        r1 = com.slzhibo.library.R.string.fq_my_live_house_manager;
    L_0x00dd:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r8, r2);
        r0.add(r1);
        if (r3 == 0) goto L_0x00ed;
    L_0x00ea:
        r1 = com.slzhibo.library.R.string.btn_cancel_banned;
        goto L_0x00ef;
    L_0x00ed:
        r1 = com.slzhibo.library.R.string.btn_banned;
    L_0x00ef:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r9, r3);
        r0.add(r1);
        r1 = com.slzhibo.library.R.string.btn_kick_out;
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r7);
        r0.add(r1);
        if (r4 == 0) goto L_0x010c;
    L_0x0109:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded_cancel;
        goto L_0x010e;
    L_0x010c:
        r1 = com.slzhibo.library.R.string.fq_btn_shielded;
    L_0x010e:
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r10, r4);
        r0.add(r1);
        return r0;
    L_0x011a:
        r1 = com.slzhibo.library.R.string.fq_btn_banned_forever;
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r9);
        r0.add(r1);
        r1 = com.slzhibo.library.R.string.fq_btn_kick_out_forever;
        r1 = r11.getString(r1);
        r1 = r11.getMenuEntity(r1, r7);
        r0.add(r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.getMenuList():java.util.List<com.slzhibo.library.model.MenuEntity>");
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    private MenuEntity getMenuEntity(String str, int i, boolean z) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        menuEntity.isSelected = z;
        return menuEntity;
    }

    public OnLiveActionListener getOnLiveActionListener() {
        return this.onLiveActionListener;
    }

    public void setOnLiveActionListener(OnLiveActionListener onLiveActionListener) {
        this.onLiveActionListener = onLiveActionListener;
    }
}
