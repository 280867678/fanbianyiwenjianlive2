package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p329a.C5554v1;

/* renamed from: com.slzhibo.library.ui.view.dialog.LiveMoreDialog */
/* loaded from: classes2.dex */
public class LiveMoreDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public ViewPager f6961f;

    /* renamed from: g */
    public TextView f6962g;

    /* renamed from: h */
    public TextView f6963h;

    /* renamed from: i */
    public LinearLayout f6964i;

    /* renamed from: j */
    public C5554v1 f6965j;

    /* renamed from: k */
    public AbstractC2538a f6966k;

    /* renamed from: l */
    public boolean f6967l = false;

    /* renamed from: m */
    public boolean f6968m = false;

    /* renamed from: n */
    public boolean f6969n = false;

    /* renamed from: com.slzhibo.library.ui.view.dialog.LiveMoreDialog$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2538a {
        /* renamed from: a */
        void mo15472a(int i, MenuEntity menuEntity);
    }

    /* renamed from: a */
    public static LiveMoreDialog m15475a(boolean z, boolean z2, boolean z3, AbstractC2538a aVar) {
        Bundle bundle = new Bundle();
        LiveMoreDialog liveMoreDialog = new LiveMoreDialog();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ITEM, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        liveMoreDialog.setOnItemClickListener(aVar);
        liveMoreDialog.setArguments(bundle);
        return liveMoreDialog;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6967l = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.f6968m = bundle.getBoolean(ConstantUtils.RESULT_ITEM, false);
        this.f6969n = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_game_view;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6961f = (ViewPager) view.findViewById(R$id.view_pager);
        this.f6962g = (TextView) view.findViewById(R$id.tv_loading_view);
        this.f6963h = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.f6964i = (LinearLayout) view.findViewById(R$id.ll_dot_bg);
        m15476a(2);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        C5554v1 v1Var = this.f6965j;
        if (v1Var == null) {
            this.f6965j = new C5554v1(this.mContext, this.f6961f, this.f6964i, m15474r());
            AbstractC2538a aVar = this.f6966k;
            if (aVar != null) {
                this.f6965j.setOnItemClickListener(aVar);
                return;
            }
            return;
        }
        v1Var.m3494a(m15474r());
    }

    /* renamed from: r */
    public final List<MenuEntity> m15474r() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_live_more_menu);
        int[] iArr = {R$drawable.fq_ic_live_more_translate_def, R$drawable.fq_ic_live_more_msg, R$drawable.fq_ic_qm_menu, R$drawable.fq_ic_yy_link_more_connect, R$drawable.fq_ic_hj_shelf, R$drawable.fq_ic_ly_bluetooth};
        int[] iArr2 = {273, 274, 275, 276, 277, 278};
        if (SysConfigInfoManager.getInstance().isEnableTranslation()) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[0];
            menuEntity.menuIcon = iArr[0];
            menuEntity.menuType = iArr2[0];
            menuEntity.isSelected = this.f6967l;
            arrayList.add(menuEntity);
        }
        if (AppUtils.isEnablePrivateMsg()) {
            MenuEntity menuEntity2 = new MenuEntity();
            menuEntity2.menuTitle = stringArray[1];
            menuEntity2.menuIcon = iArr[1];
            menuEntity2.menuType = iArr2[1];
            menuEntity2.isSelected = false;
            arrayList.add(menuEntity2);
        }
        if (AppUtils.isEnableQMInteract()) {
            MenuEntity menuEntity3 = new MenuEntity();
            menuEntity3.menuTitle = stringArray[2];
            menuEntity3.menuIcon = iArr[2];
            menuEntity3.menuType = iArr2[2];
            menuEntity3.isSelected = false;
            arrayList.add(menuEntity3);
        }
        if (AppUtils.isEnableYYLink() && this.f6968m) {
            MenuEntity menuEntity4 = new MenuEntity();
            menuEntity4.menuTitle = stringArray[3];
            menuEntity4.menuIcon = iArr[3];
            menuEntity4.menuType = iArr2[3];
            menuEntity4.isSelected = false;
            arrayList.add(menuEntity4);
        }
        if (this.f6969n) {
            MenuEntity menuEntity5 = new MenuEntity();
            menuEntity5.menuTitle = stringArray[4];
            menuEntity5.menuIcon = iArr[4];
            menuEntity5.menuType = iArr2[4];
            menuEntity5.isSelected = false;
            arrayList.add(menuEntity5);
        }
        if (SysConfigInfoManager.getInstance().isEnableBluetooth()) {
            MenuEntity menuEntity6 = new MenuEntity();
            menuEntity6.menuTitle = stringArray[5];
            menuEntity6.menuIcon = iArr[5];
            menuEntity6.menuType = iArr2[5];
            menuEntity6.isSelected = false;
            arrayList.add(menuEntity6);
        }
        return arrayList;
    }

    public void setOnItemClickListener(AbstractC2538a aVar) {
        this.f6966k = aVar;
    }

    /* renamed from: t */
    public void m15473t() {
        C5554v1 v1Var = this.f6965j;
        if (v1Var != null) {
            v1Var.m3493b();
        }
    }

    /* renamed from: a */
    public final void m15476a(int i) {
        int i2 = 0;
        this.f6962g.setVisibility(i == 1 ? 0 : 4);
        this.f6963h.setVisibility(i == 3 ? 0 : 4);
        ViewPager viewPager = this.f6961f;
        if (i != 2) {
            i2 = 4;
        }
        viewPager.setVisibility(i2);
    }
}
