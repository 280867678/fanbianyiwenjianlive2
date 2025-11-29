package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.p018ui.adapter.ActionSheetDialogAdapter;
import com.slzhibo.library.p018ui.view.dialog.LiveActionBottomDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog */
/* loaded from: classes2.dex */
public class LiveActionBottomDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public AbstractC2521b f6914f;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog$a */
    /* loaded from: classes2.dex */
    public class C2520a implements BaseQuickAdapter.OnItemClickListener {
        public C2520a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (LiveActionBottomDialog.this.f6914f != null) {
                LiveActionBottomDialog.this.dismiss();
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    LiveActionBottomDialog.this.f6914f.mo4310a(menuEntity.menuType, !menuEntity.isSelected);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2521b {
        /* renamed from: a */
        void mo4310a(int i, boolean z);
    }

    /* renamed from: b */
    public final MenuEntity m15518b(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_action;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_operate);
        ActionSheetDialogAdapter actionSheetDialogAdapter = new ActionSheetDialogAdapter(R$layout.fq_item_actionsheet_text, m15517r());
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        actionSheetDialogAdapter.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(actionSheetDialogAdapter);
        actionSheetDialogAdapter.setOnItemClickListener(new C2520a());
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LiveActionBottomDialog.this.m15525a(view2);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: r */
    public final List<MenuEntity> m15517r() {
        char c;
        ArrayList arrayList = new ArrayList();
        String argumentsString = getArgumentsString(ConstantUtils.ROLE_ICON_KEY);
        boolean argumentsBoolean = getArgumentsBoolean("isCtrl");
        boolean argumentsBoolean2 = getArgumentsBoolean("isBanned");
        boolean argumentsBoolean3 = getArgumentsBoolean("isShielded");
        boolean argumentsBoolean4 = getArgumentsBoolean("isCreateChat");
        boolean argumentsBoolean5 = getArgumentsBoolean("isPayLive");
        switch (argumentsString.hashCode()) {
            case 49:
                if (argumentsString.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (argumentsString.equals("2")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (argumentsString.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 52:
            default:
                c = 65535;
                break;
            case 53:
                if (argumentsString.equals("5")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
        }
        if (c == 0) {
            arrayList.add(m15518b(getString(R$string.fq_btn_banned_forever), 2));
            arrayList.add(m15518b(getString(R$string.fq_btn_kick_out_forever), 4));
            return arrayList;
        } else if (c == 1) {
            if (argumentsBoolean4 && AppUtils.isEnablePrivateMsg()) {
                arrayList.add(m15518b(getString(R$string.fq_create_chat), 5));
            }
            arrayList.add(m15523a(getString(argumentsBoolean ? R$string.fq_my_live_house_manager_cancel : R$string.fq_my_live_house_manager), 1, argumentsBoolean));
            arrayList.add(m15523a(getString(argumentsBoolean2 ? R$string.btn_cancel_banned : R$string.btn_banned), 2, argumentsBoolean2));
            arrayList.add(m15518b(getString(R$string.btn_kick_out), 4));
            arrayList.add(m15523a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else if (c == 2) {
            arrayList.add(m15523a(getString(argumentsBoolean2 ? R$string.btn_cancel_banned : R$string.btn_banned), 2, argumentsBoolean2));
            if (!argumentsBoolean5) {
                arrayList.add(m15518b(getString(R$string.btn_kick_out), 4));
            }
            arrayList.add(m15523a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else if (c != 3) {
            arrayList.add(m15523a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        } else {
            arrayList.add(m15523a(getString(argumentsBoolean3 ? R$string.fq_btn_shielded_cancel : R$string.fq_btn_shielded), 3, argumentsBoolean3));
            return arrayList;
        }
    }

    public void setOnLiveActionListener(AbstractC2521b bVar) {
        this.f6914f = bVar;
    }

    /* renamed from: a */
    public static LiveActionBottomDialog m15522a(String str, AbstractC2521b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    /* renamed from: a */
    public static LiveActionBottomDialog m15521a(String str, boolean z, AbstractC2521b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    /* renamed from: a */
    public static LiveActionBottomDialog m15520a(String str, boolean z, boolean z2, boolean z3, AbstractC2521b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isShielded", z);
        bundle.putBoolean("isBanned", z2);
        bundle.putBoolean("isPayLive", z3);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    /* renamed from: a */
    public static LiveActionBottomDialog m15519a(String str, boolean z, boolean z2, boolean z3, boolean z4, AbstractC2521b bVar) {
        LiveActionBottomDialog liveActionBottomDialog = new LiveActionBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.ROLE_ICON_KEY, str);
        bundle.putBoolean("isCtrl", z);
        bundle.putBoolean("isShielded", z2);
        bundle.putBoolean("isBanned", z3);
        bundle.putBoolean("isCreateChat", z4);
        liveActionBottomDialog.setArguments(bundle);
        liveActionBottomDialog.setOnLiveActionListener(bVar);
        return liveActionBottomDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15525a(View view) {
        dismiss();
    }

    /* renamed from: a */
    public final MenuEntity m15523a(String str, int i, boolean z) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        menuEntity.isSelected = z;
        return menuEntity;
    }
}
