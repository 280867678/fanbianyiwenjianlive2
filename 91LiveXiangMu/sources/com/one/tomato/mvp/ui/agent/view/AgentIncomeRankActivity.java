package com.one.tomato.mvp.ui.agent.view;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.entity.AgentIncomeBean;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.UpRankListBean;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.ui.agent.impl.UpContarct$UpIView;
import com.one.tomato.mvp.ui.agent.presenter.UpHomePresenter;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentIncomeRankActivity.kt */
/* loaded from: classes3.dex */
public final class AgentIncomeRankActivity extends MvpBaseActivity<UpContarct$UpIView, UpHomePresenter> implements UpContarct$UpIView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private BaseQuickAdapter<UpRankListBean, BaseViewHolder> adapter;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.up_child_rank_fragment;
    }

    /* compiled from: AgentIncomeRankActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context) {
            Intent intent = new Intent(context, AgentIncomeRankActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public UpHomePresenter createPresenter() {
        return new UpHomePresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        addAdapter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        showWaitingDialog();
        UpHomePresenter mPresenter = getMPresenter();
        if (mPresenter != null) {
            mPresenter.requestUpRankList();
        }
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        hideWaitingDialog();
        setData(null);
    }

    @Override // com.one.tomato.mvp.ui.agent.impl.UpContarct$UpIView
    public void handlerRankList(AgentIncomeBean agentIncomeBean) {
        hideWaitingDialog();
        setData(agentIncomeBean);
    }

    private final void addAdapter() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        }
        this.adapter = new BaseQuickAdapter<UpRankListBean, BaseViewHolder>(R.layout.layout_up_rank_item) { // from class: com.one.tomato.mvp.ui.agent.view.AgentIncomeRankActivity$addAdapter$1
            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, UpRankListBean upRankListBean) {
                TextView textView;
                TextView textView2;
                TextView textView3;
                String str;
                String str2;
                String str3 = null;
                RoundedImageView roundedImageView = baseViewHolder != null ? (RoundedImageView) baseViewHolder.getView(R.id.image_head) : null;
                if (baseViewHolder != null) {
                    textView = (TextView) baseViewHolder.getView(R.id.text_name);
                } else {
                    textView = null;
                }
                if (baseViewHolder != null) {
                    textView2 = (TextView) baseViewHolder.getView(R.id.text_tot_num);
                } else {
                    textView2 = null;
                }
                if (baseViewHolder != null) {
                    textView3 = (TextView) baseViewHolder.getView(R.id.text_number);
                } else {
                    textView3 = null;
                }
                if (roundedImageView != null) {
                    roundedImageView.setImageResource(R.drawable.default_img_head);
                }
                Context context = this.mContext;
                if (upRankListBean != null) {
                    str3 = upRankListBean.getMemberAvatar();
                }
                ImageLoaderUtil.loadHeadImage(context, roundedImageView, new ImageBean(str3));
                if (textView != null) {
                    if (upRankListBean == null || (str2 = upRankListBean.getMemberName()) == null) {
                        str2 = "";
                    }
                    textView.setText(str2);
                }
                if (textView2 != null) {
                    if (upRankListBean == null || (str = String.valueOf(upRankListBean.getTotalEarn())) == null) {
                        str = "0.0";
                    }
                    textView2.setText(str);
                }
                if (textView3 != null) {
                    textView3.setText(String.valueOf(getData().indexOf(upRankListBean) + 4));
                }
            }
        };
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_back);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentIncomeRankActivity$addAdapter$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AgentIncomeRankActivity.this.onBackPressed();
                }
            });
        }
    }

    private final void setData(AgentIncomeBean agentIncomeBean) {
        String str;
        String str2;
        List<UpRankListBean> data;
        hideWaitingDialog();
        BaseQuickAdapter<UpRankListBean, BaseViewHolder> baseQuickAdapter = this.adapter;
        if (!(baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null)) {
            data.clear();
        }
        BaseQuickAdapter<UpRankListBean, BaseViewHolder> baseQuickAdapter2 = this.adapter;
        if (baseQuickAdapter2 != null) {
            baseQuickAdapter2.notifyDataSetChanged();
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_rank_02);
        if (textView != null) {
            textView.setText(AppUtil.getString(R.string.up_rank_empty_name));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_total_num_02);
        if (textView2 != null) {
            textView2.setText("0");
        }
        RoundedImageView roundedImageView = (RoundedImageView) _$_findCachedViewById(R$id.round_view_02);
        if (roundedImageView != null) {
            roundedImageView.setImageResource(R.drawable.default_img_head);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_rank_01);
        if (textView3 != null) {
            textView3.setText(AppUtil.getString(R.string.up_rank_empty_name));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_total_num_01);
        if (textView4 != null) {
            textView4.setText("0");
        }
        RoundedImageView roundedImageView2 = (RoundedImageView) _$_findCachedViewById(R$id.round_view_01);
        if (roundedImageView2 != null) {
            roundedImageView2.setImageResource(R.drawable.default_img_head);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R$id.text_rank_03);
        if (textView5 != null) {
            textView5.setText(AppUtil.getString(R.string.up_rank_empty_name));
        }
        TextView textView6 = (TextView) _$_findCachedViewById(R$id.text_total_num_03);
        if (textView6 != null) {
            textView6.setText("0");
        }
        RoundedImageView roundedImageView3 = (RoundedImageView) _$_findCachedViewById(R$id.round_view_03);
        if (roundedImageView3 != null) {
            roundedImageView3.setImageResource(R.drawable.default_img_head);
        }
        UserInfo userInfo = DBUtil.getUserInfo();
        TextView textView7 = (TextView) _$_findCachedViewById(R$id.text_my_name);
        if (textView7 != null) {
            if (userInfo == null || (str2 = userInfo.getName()) == null) {
                str2 = "";
            }
            textView7.setText(str2);
        }
        ArrayList<UpRankListBean> arrayList = null;
        ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.my_image_head), new ImageBean(userInfo != null ? userInfo.getAvatar() : null));
        if (agentIncomeBean == null || (str = agentIncomeBean.getMyRank()) == null) {
            str = "未上榜";
        }
        TextView textView8 = (TextView) _$_findCachedViewById(R$id.my_number);
        if (textView8 != null) {
            textView8.setText("我的排名：" + str);
        }
        if (agentIncomeBean != null) {
            arrayList = agentIncomeBean.getTops();
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() == 0) {
            for (int i = 0; i <= 9; i++) {
                arrayList.add(new UpRankListBean("", AppUtil.getString(R.string.up_rank_empty_name), 0.0d));
            }
        }
        if (arrayList.size() < 10) {
            for (int i2 = 0; i2 <= 9; i2++) {
                arrayList.add(new UpRankListBean("", AppUtil.getString(R.string.up_rank_empty_name), 0.0d));
                if (arrayList.size() == 10) {
                    break;
                }
            }
        }
        UpRankListBean upRankListBean = arrayList.get(0);
        TextView textView9 = (TextView) _$_findCachedViewById(R$id.text_rank_02);
        if (textView9 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean, "upRankListBean");
            textView9.setText(upRankListBean.getMemberName());
        }
        TextView textView10 = (TextView) _$_findCachedViewById(R$id.text_total_num_02);
        if (textView10 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean, "upRankListBean");
            textView10.setText(String.valueOf(upRankListBean.getTotalEarn()));
        }
        Intrinsics.checkExpressionValueIsNotNull(upRankListBean, "upRankListBean");
        ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.round_view_02), new ImageBean(upRankListBean.getMemberAvatar()));
        TextView textView11 = (TextView) _$_findCachedViewById(R$id.text_rank_02);
        if (textView11 != null) {
            textView11.setTag(Integer.valueOf(upRankListBean.getMemberId()));
        }
        UpRankListBean upRankListBean2 = arrayList.get(2);
        TextView textView12 = (TextView) _$_findCachedViewById(R$id.text_rank_03);
        if (textView12 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean2, "upRankListBean2");
            textView12.setText(upRankListBean2.getMemberName());
        }
        TextView textView13 = (TextView) _$_findCachedViewById(R$id.text_total_num_03);
        if (textView13 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean2, "upRankListBean2");
            textView13.setText(String.valueOf(upRankListBean2.getTotalEarn()));
        }
        Intrinsics.checkExpressionValueIsNotNull(upRankListBean2, "upRankListBean2");
        ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.round_view_03), new ImageBean(upRankListBean2.getMemberAvatar()));
        TextView textView14 = (TextView) _$_findCachedViewById(R$id.text_rank_03);
        if (textView14 != null) {
            textView14.setTag(Integer.valueOf(upRankListBean2.getMemberId()));
        }
        UpRankListBean upRankListBean1 = arrayList.get(1);
        TextView textView15 = (TextView) _$_findCachedViewById(R$id.text_rank_01);
        if (textView15 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean1, "upRankListBean1");
            textView15.setText(upRankListBean1.getMemberName());
        }
        TextView textView16 = (TextView) _$_findCachedViewById(R$id.text_total_num_01);
        if (textView16 != null) {
            Intrinsics.checkExpressionValueIsNotNull(upRankListBean1, "upRankListBean1");
            textView16.setText(String.valueOf(upRankListBean1.getTotalEarn()));
        }
        Intrinsics.checkExpressionValueIsNotNull(upRankListBean1, "upRankListBean1");
        ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.round_view_01), new ImageBean(upRankListBean1.getMemberAvatar()));
        TextView textView17 = (TextView) _$_findCachedViewById(R$id.text_rank_01);
        if (textView17 != null) {
            textView17.setTag(Integer.valueOf(upRankListBean1.getMemberId()));
        }
        List<UpRankListBean> subList = arrayList.subList(3, arrayList.size());
        Intrinsics.checkExpressionValueIsNotNull(subList, "tempList.subList(3, tempList.size)");
        BaseQuickAdapter<UpRankListBean, BaseViewHolder> baseQuickAdapter3 = this.adapter;
        if (baseQuickAdapter3 != null) {
            baseQuickAdapter3.setNewData(subList);
        }
        BaseQuickAdapter<UpRankListBean, BaseViewHolder> baseQuickAdapter4 = this.adapter;
        if (baseQuickAdapter4 != null) {
            baseQuickAdapter4.setEnableLoadMore(false);
        }
    }
}
