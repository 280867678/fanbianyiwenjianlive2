package com.tomatolive.library.p400ui.view.dialog;

import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.PopularCardEntity;
import com.tomatolive.library.p400ui.adapter.PopularCardAdapter;
import com.tomatolive.library.p400ui.view.dialog.UsePopularCardDialog;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.AbstractC17741af;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.dialog.PopularCardDialog */
/* loaded from: classes5.dex */
public class PopularCardDialog extends BaseBottomDialogFragment {
    private PopularCardAdapter adapter;
    private PopularCardAdapter.OnPopularCardListener listener;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RecyclerView recyclerView;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.45d;
    }

    public void setListener(PopularCardAdapter.OnPopularCardListener onPopularCardListener) {
        this.listener = onPopularCardListener;
    }

    public static PopularCardDialog newInstance(PopularCardAdapter.OnPopularCardListener onPopularCardListener) {
        PopularCardDialog popularCardDialog = new PopularCardDialog();
        popularCardDialog.setListener(onPopularCardListener);
        return popularCardDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_layout_bottom_popular_card_view;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C14375R.C14378id.refreshLayout);
        this.adapter = new PopularCardAdapter(C14375R.C14379layout.fq_item_list_popular_card_view);
        this.recyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.rv_operate);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 46));
        this.adapter.setHeaderAndEmpty(true);
        this.adapter.setOnPopularCardListener(new PopularCardAdapter.OnPopularCardListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$PopularCardDialog$HW0Ae9cw2bNgQ0cZTUg0Abh3SdI
            @Override // com.tomatolive.library.p400ui.adapter.PopularCardAdapter.OnPopularCardListener
            public final void onItemClick(PopularCardEntity popularCardEntity) {
                PopularCardDialog.this.lambda$initView$1$PopularCardDialog(popularCardEntity);
            }
        });
        view.findViewById(C14375R.C14378id.iv_ask).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$PopularCardDialog$TJu-DMm83OrDOAyzmxfvFd0kt7w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PopularCardDialog.this.lambda$initView$2$PopularCardDialog(view2);
            }
        });
        this.mSmartRefreshLayout.mo33368b(false);
        this.mSmartRefreshLayout.mo33374a(new AbstractC11541d() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$PopularCardDialog$5nH2oEg_Y1a7S5-Afpk_KN0u9m8
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                PopularCardDialog.this.lambda$initView$3$PopularCardDialog(jVar);
            }
        });
        this.mSmartRefreshLayout.mo33349h();
        sendRequest();
    }

    public /* synthetic */ void lambda$initView$1$PopularCardDialog(final PopularCardEntity popularCardEntity) {
        UsePopularCardDialog.newInstance(popularCardEntity, new UsePopularCardDialog.PopularClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$PopularCardDialog$uExgNyjDN-WsP8TjJjufVHxn0UI
            @Override // com.tomatolive.library.p400ui.view.dialog.UsePopularCardDialog.PopularClickListener
            public final void onClick() {
                PopularCardDialog.this.lambda$null$0$PopularCardDialog(popularCardEntity);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$null$0$PopularCardDialog(PopularCardEntity popularCardEntity) {
        dismiss();
        this.listener.onItemClick(popularCardEntity);
    }

    public /* synthetic */ void lambda$initView$2$PopularCardDialog(View view) {
        CommonRuleTipsDialog.newInstance(ConstantUtils.APP_PARAM_POPULARITY_CARD_DESC, getString(C14375R.string.fq_popular_card)).show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$initView$3$PopularCardDialog(AbstractC11536j jVar) {
        sendRequest();
        jVar.mo33366c();
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getPopularityCardListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<PopularCardEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.PopularCardDialog.2
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<List<PopularCardEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.PopularCardDialog.1
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(List<PopularCardEntity> list) {
                if (list != null) {
                    PopularCardDialog.this.adapter.setNewData(list);
                }
            }
        }));
    }

    public void refresh() {
        this.mSmartRefreshLayout.mo33349h();
        sendRequest();
    }
}
