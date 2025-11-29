package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.widget.HorizontalRecyclerView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract;
import com.seven.movie.lvideo.mvp.model.HotHeaderVIewModel;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import com.seven.movie.lvideo.mvp.p093ui.adapter.HotRankTagAdapter;
import com.seven.movie.lvideo.mvp.presenter.HotHeaderVIewPresenter;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView */
/* loaded from: classes14.dex */
public class LVHotHeaderView extends LinearLayout implements HotHeaderVIewContract.View {
    HotRankTagAdapter adapter;
    @BindView(2131427478)
    CircleImageView civHotHead1;
    @BindView(2131427479)
    CircleImageView civHotHead2;
    HImageConfig hImageConfig;
    private HotHeaderVIewPresenter hotHeaderVIewPresenter;
    @BindView(2131427652)
    ImageView imgBanneer;
    @BindView(2131427813)
    LinearLayout layoutFound;
    @BindView(2131427815)
    LinearLayout layoutFullRank;
    @BindView(2131427818)
    LinearLayout layoutHot;
    @BindView(2131427819)
    LinearLayout layoutHot1;
    @BindView(2131427820)
    LinearLayout layoutHot2;
    @BindView(2131427826)
    LinearLayout layoutRank;
    @BindView(2131427831)
    LinearLayout layoutTop;
    @BindView(2131427832)
    LinearLayout layoutTop1;
    @BindView(2131427833)
    LinearLayout layoutTop2;
    @BindView(2131427834)
    LinearLayout layoutTop3;
    @BindView(2131428095)
    HorizontalRecyclerView recyclerRank;
    @BindView(2131428302)
    TextView textHotName1;
    @BindView(2131428303)
    TextView textHotName2;
    @BindView(2131428304)
    TextView textHotType1;
    @BindView(2131428305)
    TextView textHotType2;

    @Override // com.jess.arms.mvp.IView
    public Activity getHActivity() {
        return null;
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void hiddenLoading() {
        IView.CC.$default$hiddenLoading(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void killMyself() {
        IView.CC.$default$killMyself(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showDefaultView() {
        IView.CC.$default$showDefaultView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showEmptyView() {
        IView.CC.$default$showEmptyView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showEmptyView(String str) {
        IView.CC.$default$showEmptyView(this, str);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showErrorView() {
        IView.CC.$default$showErrorView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showLoadingView() {
        IView.CC.$default$showLoadingView(this);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showMessage(@NonNull String str) {
        IView.CC.$default$showMessage(this, str);
    }

    @Override // com.jess.arms.mvp.IView
    public /* synthetic */ void showNoNetworkView() {
        IView.CC.$default$showNoNetworkView(this);
    }

    public LVHotHeaderView(Context context) {
        super(context);
        initView(context);
    }

    public LVHotHeaderView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
        initView(context);
    }

    public void initPresenter() {
        this.hotHeaderVIewPresenter = new HotHeaderVIewPresenter(new HotHeaderVIewModel(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager()), this);
        requestData();
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C4721R.C4728layout.hot_header_view, this);
        ButterKnife.bind(this);
        initPresenter();
        this.recyclerRank.setLayoutManager(new LinearLayoutManager(getContext(), 0, false) { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.adapter = new HotRankTagAdapter();
        this.recyclerRank.setAdapter(this.adapter);
        this.hImageConfig = new HImageConfig(context);
    }

    public void requestData() {
        this.hotHeaderVIewPresenter.queryRankTopOne();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract.View
    public void showTopOne(List<HotTopBean> list) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int i3 = 8;
            if (i2 >= list.size()) {
                break;
            }
            if (list.get(i2).getType() < 3) {
                showHotRank(list.get(i2).getType(), list.get(i2).getInfo());
                if (list.get(i2).getInfo() != null) {
                    z = true;
                }
            } else {
                LinearLayout linearLayout = this.layoutTop;
                if (list.get(i2).isShow()) {
                    i3 = 0;
                }
                linearLayout.setVisibility(i3);
            }
            i2++;
        }
        LinearLayout linearLayout2 = this.layoutHot;
        if (!z) {
            i = 8;
        }
        linearLayout2.setVisibility(i);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract.View
    public void showRank(List<LVideoPage> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).getShowState() == 0) {
                list.remove(size);
            }
        }
        this.layoutRank.setVisibility(list.isEmpty() ? 8 : 0);
        this.adapter.setNewData(list);
    }

    public void showHotRank(int i, HotRankBean hotRankBean) {
        if (hotRankBean != null) {
            CircleImageView circleImageView = i == 1 ? this.civHotHead1 : this.civHotHead2;
            if (StringUtils.isNotEmpty(hotRankBean.getUpAvatar())) {
                this.hImageConfig.loadSelfPlaceholderImg(circleImageView, hotRankBean.getUpAvatar(), true);
            } else {
                circleImageView.setImageResource(C4721R.mipmap.my_profile_nor);
            }
            (i == 1 ? this.textHotName1 : this.textHotName2).setText(hotRankBean.getUpName());
        }
    }

    public void showLayoutFound(boolean z) {
        this.layoutFound.setVisibility(z ? 0 : 8);
    }

    @OnClick({2131427652, 2131427819, 2131427820, 2131427815, 2131427832, 2131427833, 2131427834})
    public void onClick(View view) {
        int id = view.getId();
        if (!AntiShake.check(Integer.valueOf(id))) {
            if (id == C4721R.C4726id.img_banneer) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_UPLOADLAREA_ACTIVITY);
            } else if (id == C4721R.C4726id.layout_hot1) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 1);
                StartActivityUtils.hotRank(bundle);
            } else if (id == C4721R.C4726id.layout_hot2) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", 2);
                StartActivityUtils.hotRank(bundle2);
            } else if (id == C4721R.C4726id.layout_full_rank) {
                Bundle bundle3 = new Bundle();
                bundle3.putInt("type", SortRankRule.TYPE_PLAY);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.HOT_TOP_ACTIVITY, bundle3);
            } else if (id == C4721R.C4726id.layout_top1) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt("type", SortRankRule.TYPE_LIKE);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.HOT_TOP_ACTIVITY, bundle4);
            } else if (id == C4721R.C4726id.layout_top2) {
                Bundle bundle5 = new Bundle();
                bundle5.putInt("type", SortRankRule.TYPE_COMMENT);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.HOT_TOP_ACTIVITY, bundle5);
            } else if (id == C4721R.C4726id.layout_top3) {
                Bundle bundle6 = new Bundle();
                bundle6.putInt("type", SortRankRule.TYPE_NEW);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.HOT_TOP_ACTIVITY, bundle6);
            }
        }
    }
}
