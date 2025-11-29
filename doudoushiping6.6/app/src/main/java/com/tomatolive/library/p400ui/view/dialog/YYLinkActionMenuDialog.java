package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.p400ui.adapter.YYLinkActionMenuAdapter;
import com.tomatolive.library.p400ui.interfaces.YYLinkCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.divider.RVDividerLinear;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog */
/* loaded from: classes5.dex */
public class YYLinkActionMenuDialog extends BaseBottomDialogFragment {
    private YYLinkActionMenuAdapter actionMenuAdapter;
    private YYLinkCallback linkCallback;
    private String liveCount;
    private String liveId;
    private RecyclerView recyclerView;
    private TextView tvUserName;
    private YYLinkApplyEntity userEntity;
    private String userId;
    private View vDivider;

    public static YYLinkActionMenuDialog newInstance(String str, String str2, YYLinkApplyEntity yYLinkApplyEntity, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        YYLinkActionMenuDialog yYLinkActionMenuDialog = new YYLinkActionMenuDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
        yYLinkActionMenuDialog.setLinkCallback(yYLinkCallback);
        yYLinkActionMenuDialog.setArguments(bundle);
        return yYLinkActionMenuDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.userEntity = (YYLinkApplyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        this.userId = yYLinkApplyEntity != null ? yYLinkApplyEntity.userId : null;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_yy_action_menu;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    protected void initView(View view) {
        this.vDivider = view.findViewById(C14375R.C14378id.v_divider);
        this.tvUserName = (TextView) view.findViewById(C14375R.C14378id.tv_user_name);
        this.recyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.rv_operate);
        initActionMenuAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(C14375R.C14378id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYLinkActionMenuDialog.this.dismiss();
            }
        });
        this.actionMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    YYLinkActionMenuDialog yYLinkActionMenuDialog = YYLinkActionMenuDialog.this;
                    yYLinkActionMenuDialog.sendActionMenuRequest(menuEntity, yYLinkActionMenuDialog.userId);
                }
            }
        });
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.actionMenuAdapter.setNewData(getMenuEntityList());
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        if (yYLinkApplyEntity != null) {
            this.tvUserName.setText(yYLinkApplyEntity.userName);
        }
        sendGetLikeNumRequest();
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment, android.support.p019v4.app.DialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    private void initActionMenuAdapter() {
        this.actionMenuAdapter = new YYLinkActionMenuAdapter(C14375R.C14379layout.fq_item_actionsheet_text);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, C14375R.color.fq_view_divider_color));
        this.actionMenuAdapter.bindToRecyclerView(this.recyclerView);
        this.recyclerView.setAdapter(this.actionMenuAdapter);
    }

    private List<MenuEntity> getMenuEntityList() {
        String[] stringArray = getResources().getStringArray(C14375R.array.fq_yy_link_action_menu);
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isCurrentLoginUser(this.userEntity.userId)) {
            String[] stringArray2 = getResources().getStringArray(C14375R.array.fq_yy_link_action_menu_2);
            String str = stringArray2[0];
            YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
            if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                str = this.mContext.getString(C14375R.string.fq_yy_link_cancel_mute);
            }
            arrayList.add(getMenuEntity(str, 3));
            arrayList.add(getMenuEntity(stringArray2[1], 4));
            return arrayList;
        }
        YYLinkApplyEntity yYLinkApplyEntity2 = this.userEntity;
        arrayList.add(getMenuEntity(getDefaultLikeStr(stringArray[0], yYLinkApplyEntity2 != null ? NumberUtils.string2int(yYLinkApplyEntity2.surplusNum) : 0), 1));
        arrayList.add(getMenuEntity(stringArray[1], 4));
        return arrayList;
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDefaultLikeStr(String str, int i) {
        return str + "(" + i + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendActionMenuRequest(final MenuEntity menuEntity, String str) {
        AbstractC18590z zVar;
        int menuType = menuEntity.getMenuType();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkActionMenuParams = new RequestParams().getYYLinkActionMenuParams(this.liveId, this.liveCount, str);
        int i = 1;
        if (menuType == 1) {
            if (NumberUtils.string2int(this.userEntity.surplusNum) > 0) {
                zVar = apiService.voiceRoomLikeActionService(yYLinkActionMenuParams).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.3
                }).m15070v(new HttpResultFunction());
            }
            zVar = null;
        } else {
            if (menuType == 3) {
                YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
                if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                    i = 0;
                }
                zVar = apiService.voiceRoomMuteActionService(new RequestParams().getYYLinkMuteSeatParams(this.liveId, this.liveCount, str, i)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.4
                }).m15070v(new HttpResultFunction());
            }
            zVar = null;
        }
        if (zVar != null) {
            zVar.m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.5
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    super.onSubscribe(bVar);
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                    if (YYLinkActionMenuDialog.this.linkCallback != null) {
                        YYLinkActionMenuDialog.this.linkCallback.onLinkActionMenuListener(menuEntity.getMenuType(), YYLinkActionMenuDialog.this.userEntity);
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
            return;
        }
        YYLinkCallback yYLinkCallback = this.linkCallback;
        if (yYLinkCallback != null) {
            yYLinkCallback.onLinkActionMenuListener(menuEntity.getMenuType(), this.userEntity);
        }
    }

    private void sendGetLikeNumRequest() {
        ApiRetrofit.getInstance().getApiService().voiceRoomGetLikeNumService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).m15073u(new ServerResultFunction<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.7
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYLinkApplyEntity>() { // from class: com.tomatolive.library.ui.view.dialog.YYLinkActionMenuDialog.6
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
            }

            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.surplusNum)) {
                    if (YYLinkActionMenuDialog.this.userEntity != null) {
                        YYLinkActionMenuDialog.this.userEntity.surplusNum = yYLinkApplyEntity.surplusNum;
                    }
                    String[] stringArray = YYLinkActionMenuDialog.this.getResources().getStringArray(C14375R.array.fq_yy_link_action_menu);
                    Iterator<MenuEntity> it2 = YYLinkActionMenuDialog.this.actionMenuAdapter.getData().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        MenuEntity next = it2.next();
                        if (next.getMenuType() == 1) {
                            next.menuTitle = YYLinkActionMenuDialog.this.getDefaultLikeStr(stringArray[0], NumberUtils.string2int(yYLinkApplyEntity.surplusNum));
                            break;
                        }
                    }
                    YYLinkActionMenuDialog.this.actionMenuAdapter.notifyDataSetChanged();
                }
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
            }
        });
    }
}
