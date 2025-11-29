package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p067e.slzhibo.library.ui.p325d.YYLinkCallback;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog */
/* loaded from: classes2.dex */
public class YYLinkActionMenuDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f7588f;

    /* renamed from: g */
    public RecyclerView f7589g;

    /* renamed from: h */
    public YYLinkActionMenuAdapter f7590h;

    /* renamed from: i */
    public YYLinkCallback f7591i;

    /* renamed from: j */
    public String f7592j;

    /* renamed from: k */
    public String f7593k;

    /* renamed from: l */
    public String f7594l;

    /* renamed from: m */
    public YYLinkApplyEntity f7595m;

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2750a implements View.OnClickListener {
        public View$OnClickListenerC2750a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkActionMenuDialog.this.dismiss();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$b */
    /* loaded from: classes2.dex */
    public class C2751b implements BaseQuickAdapter.OnItemClickListener {
        public C2751b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
            if (menuEntity != null) {
                YYLinkActionMenuDialog yYLinkActionMenuDialog = YYLinkActionMenuDialog.this;
                yYLinkActionMenuDialog.m14780a(menuEntity, yYLinkActionMenuDialog.f7594l);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$c */
    /* loaded from: classes2.dex */
    public class C2752c extends ServerResultFunction<Object> {
        public C2752c(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$d */
    /* loaded from: classes2.dex */
    public class C2753d extends ServerResultFunction<Object> {
        public C2753d(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$e */
    /* loaded from: classes2.dex */
    public class C2754e extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ MenuEntity f7598b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2754e(Context context, MenuEntity menuEntity) {
            super(context);
            this.f7598b = menuEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkActionMenuDialog.this.f7591i != null) {
                YYLinkActionMenuDialog.this.f7591i.mo4226a(this.f7598b.getMenuType(), YYLinkActionMenuDialog.this.f7595m);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$f */
    /* loaded from: classes2.dex */
    public class C2755f extends SimpleRxObserver<YYLinkApplyEntity> {
        public C2755f(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.surplusNum)) {
                if (YYLinkActionMenuDialog.this.f7595m != null) {
                    YYLinkActionMenuDialog.this.f7595m.surplusNum = yYLinkApplyEntity.surplusNum;
                }
                String[] stringArray = YYLinkActionMenuDialog.this.getResources().getStringArray(R$array.fq_yy_link_action_menu);
                Iterator<MenuEntity> it = YYLinkActionMenuDialog.this.f7590h.getData().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    MenuEntity next = it.next();
                    if (next.getMenuType() == 1) {
                        next.menuTitle = YYLinkActionMenuDialog.this.m14773b(stringArray[0], NumberUtils.string2int(yYLinkApplyEntity.surplusNum));
                        break;
                    }
                }
                YYLinkActionMenuDialog.this.f7590h.notifyDataSetChanged();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i, String str) {
            super.onError(i, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog$g */
    /* loaded from: classes2.dex */
    public class C2756g extends ServerResultFunction<YYLinkApplyEntity> {
        public C2756g(YYLinkActionMenuDialog yYLinkActionMenuDialog) {
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7592j = bundle.getString(ConstantUtils.RESULT_ID);
        this.f7593k = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.f7595m = (YYLinkApplyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        YYLinkApplyEntity yYLinkApplyEntity = this.f7595m;
        this.f7594l = yYLinkApplyEntity != null ? yYLinkApplyEntity.userId : null;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_action_menu;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View$OnClickListenerC2750a());
        this.f7590h.setOnItemClickListener(new C2751b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        view.findViewById(R$id.v_divider);
        this.f7588f = (TextView) view.findViewById(R$id.tv_user_name);
        this.f7589g = (RecyclerView) view.findViewById(R$id.rv_operate);
        m14768t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f7590h.setNewData(m14769r());
        YYLinkApplyEntity yYLinkApplyEntity = this.f7595m;
        if (yYLinkApplyEntity != null) {
            this.f7588f.setText(yYLinkApplyEntity.userName);
        }
        m14767v();
    }

    /* renamed from: r */
    public final List<MenuEntity> m14769r() {
        String[] stringArray = getResources().getStringArray(R$array.fq_yy_link_action_menu);
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isCurrentLoginUser(this.f7595m.userId)) {
            String[] stringArray2 = getResources().getStringArray(R$array.fq_yy_link_action_menu_2);
            String str = stringArray2[0];
            YYLinkApplyEntity yYLinkApplyEntity = this.f7595m;
            if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                str = this.mContext.getString(R$string.fq_yy_link_cancel_mute);
            }
            arrayList.add(m14771c(str, 3));
            arrayList.add(m14771c(stringArray2[1], 4));
            return arrayList;
        }
        YYLinkApplyEntity yYLinkApplyEntity2 = this.f7595m;
        arrayList.add(m14771c(m14773b(stringArray[0], yYLinkApplyEntity2 != null ? NumberUtils.string2int(yYLinkApplyEntity2.surplusNum) : 0), 1));
        arrayList.add(m14771c(stringArray[1], 4));
        return arrayList;
    }

    /* renamed from: t */
    public final void m14768t() {
        this.f7590h = new YYLinkActionMenuAdapter(R$layout.fq_item_actionsheet_text);
        this.f7589g.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f7589g.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f7590h.bindToRecyclerView(this.f7589g);
        this.f7589g.setAdapter(this.f7590h);
    }

    /* renamed from: v */
    public final void m14767v() {
        ApiRetrofit.getInstance().getApiService().voiceRoomGetLikeNumService(new RequestParams().getLiveIdCountParams(this.f7592j, this.f7593k)).m484c(new C2756g(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2755f(this.mContext));
    }

    /* renamed from: b */
    public final String m14773b(String str, int i) {
        return str + "(" + i + ")";
    }

    /* renamed from: c */
    public final MenuEntity m14771c(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    /* renamed from: a */
    public static YYLinkActionMenuDialog m14775a(String str, String str2, YYLinkApplyEntity yYLinkApplyEntity, YYLinkCallback pVar) {
        Bundle bundle = new Bundle();
        YYLinkActionMenuDialog yYLinkActionMenuDialog = new YYLinkActionMenuDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
        yYLinkActionMenuDialog.m14776a(pVar);
        yYLinkActionMenuDialog.setArguments(bundle);
        return yYLinkActionMenuDialog;
    }

    /* renamed from: a */
    public void m14776a(YYLinkCallback pVar) {
        this.f7591i = pVar;
    }

    /* renamed from: a */
    public final void m14780a(MenuEntity menuEntity, String str) {
        Observable mVar;
        int menuType = menuEntity.getMenuType();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkActionMenuParams = new RequestParams().getYYLinkActionMenuParams(this.f7592j, this.f7593k, str);
        int i = 1;
        if (menuType == 1) {
            if (NumberUtils.string2int(this.f7595m.surplusNum) > 0) {
                mVar = apiService.voiceRoomLikeActionService(yYLinkActionMenuParams).m484c(new C2752c(this)).m479d(new HttpResultFunction());
            }
            mVar = null;
        } else {
            if (menuType == 3) {
                YYLinkApplyEntity yYLinkApplyEntity = this.f7595m;
                if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                    i = 0;
                }
                mVar = apiService.voiceRoomMuteActionService(new RequestParams().getYYLinkMuteSeatParams(this.f7592j, this.f7593k, str, i)).m484c(new C2753d(this)).m479d(new HttpResultFunction());
            }
            mVar = null;
        }
        if (mVar != null) {
            mVar.m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindUntilEvent(FragmentEvent.DESTROY)).mo118a((Observer) new C2754e(this.mContext, menuEntity));
            return;
        }
        YYLinkCallback pVar = this.f7591i;
        if (pVar != null) {
            pVar.mo4226a(menuEntity.getMenuType(), this.f7595m);
        }
    }
}
