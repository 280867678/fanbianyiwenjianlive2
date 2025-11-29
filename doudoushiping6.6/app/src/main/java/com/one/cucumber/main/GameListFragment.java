package com.one.cucumber.main;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.GridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.GameInfoBean;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.GridItemDecoration;
import com.tape.applet.C12143a;
import com.tape.applet.C12144b;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class GameListFragment extends BaseRecyclerViewFragment implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: a */
    private BaseQuickAdapter<GameBean, BaseViewHolder> f30341a;

    /* renamed from: b */
    private ArrayList<GameBean> f30342b;

    /* renamed from: c */
    private Gloading.Holder f30343c;

    /* renamed from: d */
    private View f30344d;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static GameListFragment m41032a(ArrayList<GameBean> arrayList) {
        GameListFragment gameListFragment = new GameListFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("data", arrayList);
        gameListFragment.setArguments(bundle);
        return gameListFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f30342b = (ArrayList) getArguments().get("data");
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.f30344d == null) {
            this.f30344d = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.f30343c = Gloading.getDefault().wrap(this.f30344d).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$GameListFragment$caxRrpaUTcOPnHMuW14xd3hiN1M
                @Override // java.lang.Runnable
                public final void run() {
                    GameListFragment.this.m41036a();
                }
            });
            initView();
        }
        return this.f30343c.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41036a() {
        C10680c.m36343a((Activity) getActivity(), (Fragment) this);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f30341a = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_game, this.f30342b) { // from class: com.one.cucumber.main.GameListFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, GameBean gameBean) {
                baseViewHolder.setVisible(C8607R.C8610id.tv_name, true).setText(C8607R.C8610id.tv_name, gameBean.getGameName()).setAlpha(C8607R.C8610id.iv_cover, 1.0f);
                C8930b.m41336b((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_cover), gameBean.getPicUrl());
            }
        };
        this.recyclerView.addItemDecoration(new GridItemDecoration.C10933a(getContext()).m35329c(C8607R.dimen.dp_13).m35328d(C8607R.dimen.dp_24).m35333a(C8607R.color.layer_background).m35335a());
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        this.recyclerView.setAdapter(this.f30341a);
        this.refreshLayout.mo33364c(false);
        this.refreshLayout.mo33368b(false);
        this.refreshLayout.mo33353f(false);
        this.refreshLayout.mo33330r(false);
        this.f30341a.setOnItemClickListener(this);
        if (this.f30342b.size() <= 0) {
            this.f30343c.showEmpty();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_list_game;
    }

    /* renamed from: a */
    private void m41034a(final GameBean gameBean) {
        C8940b.m41306a(C8915i.f29148aQ, GameInfoBean.class).m41250a("id", Integer.valueOf(gameBean.getId())).m41253a(new RequestCallback<GameInfoBean>() { // from class: com.one.cucumber.main.GameListFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GameInfoBean> baseModel2, boolean z) {
                ArrayList<GameInfoBean> arrayList = baseModel2.dataList;
                if (arrayList.size() <= 0) {
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                    return;
                }
                GameInfoBean gameInfoBean = arrayList.get(0);
                Context context = GameListFragment.this.getContext();
                C12144b a = C12143a.m31176a(context, gameInfoBean.getProgramId() + "", gameInfoBean.getSecretKey(), gameInfoBean.getLinkAddr(), gameInfoBean.getAppid());
                if (!a.m31168a() || gameInfoBean.getGameType() != 2) {
                    C10650ay.m36472a(C8607R.string.game_into_fail);
                    return;
                }
                C12143a.m31172a(a, gameInfoBean.getGameId());
                GameListFragment.this.m41035a(gameBean.getId());
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                C10650ay.m36472a(C8607R.string.game_into_fail);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                GameListFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41035a(int i) {
        C8940b.m41307a(C8915i.f29149aR).m41250a("gameId", Integer.valueOf(i)).m41244d();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        final GameBean gameBean = this.f30341a.getData().get(i);
        final C12144b a = C12143a.m31176a(getContext(), gameBean.getProgramId(), gameBean.getSecretKey(), gameBean.getGameLink(), gameBean.getAppid());
        showWaitingDialog(false);
        if (!a.m31168a() || gameBean.getGameType() != 2) {
            C10650ay.m36472a(C8607R.string.game_into_fail);
            hideWaitingDialog();
            return;
        }
        C8940b.m41306a(C8915i.f29282cs, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.main.GameListFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    C12144b bVar = a;
                    String distrId = gameBean.getDistrId();
                    String gameId = gameBean.getGameId();
                    String platform = gameBean.getPlatform();
                    String gamePath = gameBean.getGamePath();
                    C12143a.m31171a(bVar, distrId, gameId, platform, gamePath, C10633an.m36595a().m36558l().getUserId() + "", baseModel2.dataList.get(0).getToken());
                    GameListFragment.this.m41035a(gameBean.getId());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<LiveLoginInfo> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36472a(C8607R.string.game_into_fail);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                GameListFragment.this.hideWaitingDialog();
            }
        });
    }
}
