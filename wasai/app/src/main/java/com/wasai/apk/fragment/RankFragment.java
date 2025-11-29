package com.wasai.apk.fragment;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.activity.ReceiveGiftListActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.BeautyDetailBean;
import com.wasai.apk.bean.RankBean;
import com.wasai.apk.p426a.RankRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class RankFragment extends BaseFragment implements View.OnClickListener {
    private boolean isGetDetail;
    private RankRecyclerAdapter mAdapter;
    private TextView mNoMoreTv;
    private final String[] methods = {ChatApi.f21789aK, ChatApi.f21790aL, ChatApi.f21791aM, ChatApi.f21792aN, ChatApi.f21793aO};
    private final int[] goldIds = {R.id.one_gold_tv, R.id.two_gold_tv, R.id.three_gold_tv};
    private int[] ids = {R.id.day_tv, R.id.week_tv, R.id.month_tv, R.id.total_tv};
    private int type = 0;
    private int mSelectType = 1;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_beauty_rank_layout;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        onClick(getView().findViewById(this.ids[3]));
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.type = getArguments().getInt("type");
        this.mNoMoreTv = (TextView) view.findViewById(R.id.no_more_tv);
        if (this.type == 4) {
            ((LinearLayout) view.findViewById(R.id.rank_filter)).setVisibility(4);
        }
        boolean z = false;
        int i = 0;
        while (true) {
            int[] iArr = this.goldIds;
            if (i >= iArr.length) {
                break;
            }
            TextView textView = (TextView) view.findViewById(iArr[i]);
            i++;
        }
        for (int i2 : this.ids) {
            view.findViewById(i2).setOnClickListener(this);
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        BaseActivity baseActivity = this.mContext;
        if (this.type == 1) {
            z = true;
        }
        this.mAdapter = new RankRecyclerAdapter(baseActivity, z);
        recyclerView.setAdapter(this.mAdapter);
        this.mAdapter.m4983a(new RankRecyclerAdapter.AbstractC4652c() { // from class: com.wasai.apk.fragment.RankFragment.1
            @Override // com.wasai.apk.p426a.RankRecyclerAdapter.AbstractC4652c
            /* renamed from: a */
            public void mo4101a(RankBean rankBean) {
                RankFragment.this.goldClick(rankBean);
            }
        });
        this.mAdapter.m4984a(new RankRecyclerAdapter.AbstractC4651b() { // from class: com.wasai.apk.fragment.RankFragment.2
            @Override // com.wasai.apk.p426a.RankRecyclerAdapter.AbstractC4651b
            /* renamed from: a */
            public void mo4100a(RankBean rankBean) {
                RankFragment.this.userClick(rankBean);
            }
        });
    }

    private void getGlamourList(int i) {
        this.mSelectType = i;
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("queryType", String.valueOf(i));
        OkHttpUtils.m387e().m380a(this.methods[this.type]).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<RankBean>>() { // from class: com.wasai.apk.fragment.RankFragment.3
            /* renamed from: a */
            public void onResponse(BaseListResponse<RankBean> baseListResponse, int i2) {
                List<RankBean> list;
                if (RankFragment.this.getActivity() != null && !RankFragment.this.getActivity().isFinishing() && baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null) {
                    RankFragment.this.dealBean(list);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goldClick(RankBean rankBean) {
        int i = this.type;
        if (i == 0) {
            getDetail(rankBean.t_id, rankBean);
        } else if (i == 2) {
            Intent intent = new Intent(this.mContext, ReceiveGiftListActivity.class);
            intent.putExtra("actor_id", rankBean.t_id);
            intent.putExtra("nick_name", rankBean.t_nickName);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void userClick(RankBean rankBean) {
        ActorUserInfoActivity.start(this.mContext, rankBean.t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealBean(List<RankBean> list) {
        int[] iArr = {R.id.one_nick_tv, R.id.two_nick_tv, R.id.three_nick_tv};
        int[] iArr2 = {R.id.one_chat_number_tv, R.id.two_chat_number_tv, R.id.three_chat_number_tv};
        int[] iArr3 = {R.id.one_head_iv, R.id.two_head_iv, R.id.three_head_iv};
        for (int i = 0; i < iArr.length; i++) {
            TextView textView = (TextView) getView().findViewById(iArr[i]);
            TextView textView2 = (TextView) getView().findViewById(iArr2[i]);
            ImageView imageView = (ImageView) getView().findViewById(iArr3[i]);
            TextView textView3 = (TextView) getView().findViewById(this.goldIds[i]);
            imageView.setImageResource(0);
            imageView.setOnClickListener(null);
            textView.setOnClickListener(null);
            textView3.setOnClickListener(null);
            if (list == null || list.size() <= i) {
                textView3.setText((CharSequence) null);
                textView.setText((CharSequence) null);
                textView2.setText((CharSequence) null);
                Glide.m11477a(getActivity()).m11134a(Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11385c(imageView.getWidth(), imageView.getHeight()).m11396a((Transformation<Bitmap>) new GlideCircleTransform(getActivity())).m11167a(imageView);
            } else {
                final RankBean rankBean = list.get(i);
                textView.setText(rankBean.t_nickName);
                textView2.setText(R.string.chat_number_one);
                textView2.append(String.valueOf(rankBean.t_idcard));
                Glide.m11477a(getActivity()).m11133a(!TextUtils.isEmpty(rankBean.t_handImg) ? rankBean.t_handImg : Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11385c(imageView.getWidth(), imageView.getHeight()).m11396a((Transformation<Bitmap>) new GlideCircleTransform(getActivity())).m11167a(imageView);
                if (i == 0) {
                    textView3.setText(String.valueOf(0));
                } else if (i == 1) {
                    textView3.setText(String.valueOf(list.get(0).gold - rankBean.gold));
                } else {
                    textView3.setText(String.valueOf(list.get(1).gold - rankBean.gold));
                }
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.RankFragment.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RankFragment.this.goldClick(rankBean);
                    }
                });
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.fragment.RankFragment.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RankFragment.this.userClick(rankBean);
                    }
                };
                imageView.setOnClickListener(onClickListener);
                textView.setOnClickListener(onClickListener);
            }
        }
        if (list.size() > 3) {
            this.mAdapter.m4985a(list.get(2).gold);
            this.mAdapter.m4981a(list.subList(3, list.size()));
            this.mNoMoreTv.setVisibility(0);
            return;
        }
        this.mAdapter.m4981a(new ArrayList());
        this.mNoMoreTv.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!view.isSelected()) {
            int[] iArr = this.ids;
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                getView().findViewById(i2).setSelected(view.getId() == i2);
            }
            switchRank(view.getId());
        }
    }

    private void switchRank(int i) {
        if (i == R.id.day_tv) {
            getGlamourList(1);
        } else if (i == R.id.week_tv) {
            getGlamourList(2);
        } else if (i == R.id.month_tv) {
            getGlamourList(3);
        } else if (i == R.id.total_tv) {
            getGlamourList(4);
        }
    }

    private void getDetail(int i, final RankBean rankBean) {
        if (!this.isGetDetail) {
            this.isGetDetail = true;
            HashMap hashMap = new HashMap();
            hashMap.put("userId", String.valueOf(i));
            hashMap.put("queryType", String.valueOf(this.mSelectType));
            OkHttpUtils.m387e().m380a(ChatApi.f21794aP).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<BeautyDetailBean>>() { // from class: com.wasai.apk.fragment.RankFragment.6
                /* renamed from: a */
                public void onResponse(BaseListResponse<BeautyDetailBean> baseListResponse, int i2) {
                    List<BeautyDetailBean> list;
                    if (RankFragment.this.getActivity() != null && !RankFragment.this.getActivity().isFinishing()) {
                        RankFragment.this.isGetDetail = false;
                        if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                            RankFragment.this.showBeautyDetailDialog(list, rankBean);
                        }
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i2) {
                    RankFragment.this.isGetDetail = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBeautyDetailDialog(List<BeautyDetailBean> list, RankBean rankBean) {
        Dialog dialog = new Dialog(this.mContext, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.dialog_beauty_detail_layout, (ViewGroup) null);
        setDialogView(inflate, list, rankBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        this.mContext.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!this.mContext.isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, List<BeautyDetailBean> list, RankBean rankBean) {
        ImageView imageView = (ImageView) view.findViewById(R.id.head_iv);
        if (!TextUtils.isEmpty(rankBean.t_handImg)) {
            ImageLoadHelper.m4391b(this.mContext, rankBean.t_handImg, imageView, DevicesUtil.m3873a(this.mContext, 40.0f), DevicesUtil.m3873a(this.mContext, 40.0f));
        } else {
            imageView.setImageResource(R.drawable.default_head_img);
        }
        ((TextView) view.findViewById(R.id.nick_tv)).setText(rankBean.t_nickName);
        ((TextView) view.findViewById(R.id.chat_number_tv)).setText(this.mContext.getResources().getString(R.string.chat_number_one) + rankBean.t_idcard);
        TextView textView = (TextView) view.findViewById(R.id.text_tv);
        TextView textView2 = (TextView) view.findViewById(R.id.video_chat_tv);
        TextView textView3 = (TextView) view.findViewById(R.id.picture_tv);
        TextView textView4 = (TextView) view.findViewById(R.id.video_tv);
        TextView textView5 = (TextView) view.findViewById(R.id.phone_tv);
        TextView textView6 = (TextView) view.findViewById(R.id.we_chat_tv);
        for (BeautyDetailBean beautyDetailBean : list) {
            if (beautyDetailBean.t_change_category == 1) {
                textView.setText(String.valueOf(beautyDetailBean.gold));
            } else if (beautyDetailBean.t_change_category == 2) {
                textView2.setText(String.valueOf(beautyDetailBean.gold));
            } else if (beautyDetailBean.t_change_category == 3) {
                textView3.setText(String.valueOf(beautyDetailBean.gold));
            } else if (beautyDetailBean.t_change_category == 4) {
                textView4.setText(String.valueOf(beautyDetailBean.gold));
            } else if (beautyDetailBean.t_change_category == 5) {
                textView5.setText(String.valueOf(beautyDetailBean.gold));
            } else if (beautyDetailBean.t_change_category == 6) {
                textView6.setText(String.valueOf(beautyDetailBean.gold));
            }
        }
    }
}
