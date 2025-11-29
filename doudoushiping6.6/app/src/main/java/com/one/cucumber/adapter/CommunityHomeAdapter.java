package com.one.cucumber.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3607a;
import com.blankj.utilcode.util.NetworkUtils;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.VideoAttentionRecommendAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.ChangeSnoriInputStateEvent;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.utils.AbstractC10715s;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.C11084p;
import com.one.cucumber.widget.C11133y;
import com.one.cucumber.widget.CustomVideoListPlayView;
import com.one.cucumber.widget.LoadingDialog;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.one.cucumber.widget.component.VideoTagView;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class CommunityHomeAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public static final int f27879a = 21;

    /* renamed from: b */
    public static final int f27880b = 22;

    /* renamed from: c */
    public static final int f27881c = 23;

    /* renamed from: d */
    public static final int f27882d = 24;

    /* renamed from: e */
    public static final int f27883e = 25;

    /* renamed from: f */
    public static final int f27884f = 26;

    /* renamed from: g */
    public static final int f27885g = 100;

    /* renamed from: h */
    public static final int f27886h = 11;

    /* renamed from: i */
    public static final int f27887i = 4;

    /* renamed from: j */
    public static final int f27888j = 2;

    /* renamed from: k */
    public static final int f27889k = 9;

    /* renamed from: m */
    protected LoadingDialog f27891m;

    /* renamed from: n */
    private Context f27892n;

    /* renamed from: o */
    private ArrayList f27893o;

    /* renamed from: p */
    private AbstractC10556h f27894p;

    /* renamed from: q */
    private boolean f27895q;

    /* renamed from: r */
    private ArrayList<AttentionRecommendBean> f27896r;

    /* renamed from: l */
    public Map<Integer, RecyclerView.ViewHolder> f27890l = new HashMap();

    /* renamed from: s */
    private boolean f27897s = true;

    /* renamed from: a */
    public void m41966a(AbstractC10556h hVar, AbstractC10557i iVar, AbstractC10556h hVar2, boolean z) {
        this.f27894p = hVar;
        this.f27895q = z;
        this.f27896r = new ArrayList<>();
        this.f27893o = new ArrayList();
    }

    /* renamed from: a */
    public void m41963a(boolean z) {
        this.f27897s = z;
    }

    /* renamed from: a */
    public void m41964a(ArrayList<AttentionRecommendBean> arrayList) {
        this.f27896r.clear();
        this.f27896r.addAll(arrayList);
    }

    /* renamed from: a */
    public ArrayList<AttentionRecommendBean> m41975a() {
        return this.f27896r;
    }

    public CommunityHomeAdapter(Context context) {
        this.f27892n = context;
    }

    /* renamed from: b */
    public ArrayList m41962b() {
        if (this.f27893o == null) {
            this.f27893o = new ArrayList();
        }
        return this.f27893o;
    }

    /* renamed from: b */
    public void m41959b(ArrayList<CommunityBean> arrayList) {
        this.f27893o = arrayList;
    }

    /* renamed from: c */
    public void m41955c(ArrayList<CommunityBean> arrayList) {
        if (this.f27893o == null) {
            this.f27893o = new ArrayList();
        }
        this.f27893o.addAll(arrayList);
    }

    /* renamed from: c */
    public void m41958c() {
        ArrayList arrayList = this.f27893o;
        if (arrayList != null) {
            arrayList.clear();
            notifyDataSetChanged();
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 24 || i == 11) {
            return new RecyclerItemViewHolder(this.f27892n, LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.item_community_video, viewGroup, false));
        } else if (i == 22 || i == 25) {
            return new GraphicHolder(this.f27892n, LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.item_community_graphic, viewGroup, false));
        } else if (i == 21) {
            return new GifHolder(this.f27892n, LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.item_community_gif, viewGroup, false));
        } else if (i == 23) {
            return new BegNumberHolder(this.f27892n, LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.item_community_beg_number_layout, viewGroup, false));
        } else if (i == 26) {
            return new HeaderHolder(LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.item_header, viewGroup, false));
        } else {
            if (i == 100) {
                return new HotShortVideoViewHolder(viewGroup);
            }
            return new ADViewHolder(this.f27892n, LayoutInflater.from(this.f27892n).inflate(C8607R.C8611layout.list_ad, viewGroup, false));
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof RecyclerItemViewHolder) {
            RecyclerItemViewHolder recyclerItemViewHolder = (RecyclerItemViewHolder) viewHolder;
            recyclerItemViewHolder.m41917a(this);
            recyclerItemViewHolder.m41916a(viewHolder, i, (CommunityBean) this.f27893o.get(i));
            recyclerItemViewHolder.m41919a(i, (CommunityBean) this.f27893o.get(i));
            this.f27890l.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof GraphicHolder) {
            GraphicHolder graphicHolder = (GraphicHolder) viewHolder;
            graphicHolder.m41927a(i, (CommunityBean) this.f27893o.get(i));
            graphicHolder.m41924b(i, (CommunityBean) this.f27893o.get(i));
            this.f27890l.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof GifHolder) {
            GifHolder gifHolder = (GifHolder) viewHolder;
            gifHolder.m41929b(i, (CommunityBean) this.f27893o.get(i));
            gifHolder.m41936a(i, (CommunityBean) this.f27893o.get(i));
            this.f27890l.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof BegNumberHolder) {
            BegNumberHolder begNumberHolder = (BegNumberHolder) viewHolder;
            begNumberHolder.m41938b(i, (CommunityBean) this.f27893o.get(i));
            begNumberHolder.m41944a(i, (CommunityBean) this.f27893o.get(i));
            this.f27890l.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof HeaderHolder) {
            ((HeaderHolder) viewHolder).m41923a((CommunityBean) this.f27893o.get(i));
            this.f27890l.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof ADViewHolder) {
            ((ADViewHolder) viewHolder).m41948a(i, (ADBean) this.f27893o.get(i));
        } else if (viewHolder instanceof HotShortVideoViewHolder) {
            ((HotShortVideoViewHolder) viewHolder).m41921a((CommunityBean) this.f27893o.get(i), i);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList arrayList = this.f27893o;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArrayList arrayList = this.f27893o;
        if (arrayList != null && (((CommunityBean) arrayList.get(i)).getType() == 4 || ((CommunityBean) this.f27893o.get(i)).getType() == 5)) {
            return 23;
        }
        ArrayList arrayList2 = this.f27893o;
        if (arrayList2 != null && ((CommunityBean) arrayList2.get(i)).getType() == 2) {
            return 21;
        }
        ArrayList arrayList3 = this.f27893o;
        if (arrayList3 != null && (((CommunityBean) arrayList3.get(i)).getType() == 7 || ((CommunityBean) this.f27893o.get(i)).getType() == 8 || ((CommunityBean) this.f27893o.get(i)).getType() == 9)) {
            return 24;
        }
        ArrayList arrayList4 = this.f27893o;
        if (arrayList4 != null && (((CommunityBean) arrayList4.get(i)).getType() == 3 || ((CommunityBean) this.f27893o.get(i)).getType() == 6)) {
            return 22;
        }
        ArrayList arrayList5 = this.f27893o;
        if (arrayList5 != null && ((CommunityBean) arrayList5.get(i)).getType() == 10) {
            return 25;
        }
        ArrayList arrayList6 = this.f27893o;
        if (arrayList6 != null && ((CommunityBean) arrayList6.get(i)).getType() == -1) {
            return 26;
        }
        ArrayList arrayList7 = this.f27893o;
        if (arrayList7 != null && ((CommunityBean) arrayList7.get(i)).getType() == 11) {
            return 11;
        }
        ArrayList arrayList8 = this.f27893o;
        return (arrayList8 == null || ((CommunityBean) arrayList8.get(i)).getType() != 100) ? 2 : 100;
    }

    /* renamed from: a */
    public void m41971a(View view) {
        if (this.f27893o == null) {
            this.f27893o = new ArrayList();
        }
        CommunityBean communityBean = new CommunityBean();
        communityBean.setData(view);
        communityBean.setType(-1);
        this.f27893o.add(0, communityBean);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m41973a(int i, RecyclerView recyclerView, RelativeLayout relativeLayout, VideoAttentionRecommendAdapter videoAttentionRecommendAdapter) {
        if (i != 0 || !this.f27895q || this.f27896r.size() <= 0) {
            relativeLayout.setVisibility(8);
            return;
        }
        relativeLayout.setVisibility(0);
        if (videoAttentionRecommendAdapter == null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f27892n);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            VideoAttentionRecommendAdapter videoAttentionRecommendAdapter2 = new VideoAttentionRecommendAdapter(this.f27892n);
            recyclerView.setAdapter(videoAttentionRecommendAdapter2);
            videoAttentionRecommendAdapter2.m41684a(new VideoAttentionRecommendAdapter.AbstractC8762b() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.1
                @Override // com.one.cucumber.adapter.VideoAttentionRecommendAdapter.AbstractC8762b
                /* renamed from: a */
                public void mo41680a(AttentionRecommendBean attentionRecommendBean, int i2) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29994b, attentionRecommendBean.getMyInviteCode(), attentionRecommendBean.getName());
                    UserSpaceActivity.m38661a(CommunityHomeAdapter.this.f27892n, attentionRecommendBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29876f);
                }
            });
            videoAttentionRecommendAdapter2.m41681a(this.f27896r);
            videoAttentionRecommendAdapter2.notifyDataSetChanged();
            return;
        }
        videoAttentionRecommendAdapter.m41681a(this.f27896r);
        videoAttentionRecommendAdapter.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m41972a(Context context, final CommunityBean communityBean, final AttentionStateButton attentionStateButton) {
        C8967c.m41225a(C8987b.C9017f.C9018a.f29718d);
        if (C10537c.m36867b(context)) {
            if (communityBean.isHasAtten()) {
                C11042g.m34867a((Activity) context, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.2
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        FansBean fansBean = new FansBean();
                        fansBean.setMyInviteCode(communityBean.getMyInviteCode());
                        fansBean.setIcon(communityBean.getIcon());
                        fansBean.setName(communityBean.getAliasName());
                        fansBean.setType(0);
                        communityBean.setHasAtten(false);
                        CommunityHomeAdapter.this.m41965a(attentionStateButton, false);
                        EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                        EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 0));
                    }
                }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.3
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                    }
                }, null, context.getResources().getString(C8607R.string.cancel_attention), "", context.getResources().getString(C8607R.string.pay_txt_confirm), context.getResources().getString(C8607R.string.cancel), false);
                return;
            }
            FansBean fansBean = new FansBean();
            fansBean.setMyInviteCode(communityBean.getMyInviteCode());
            fansBean.setIcon(communityBean.getIcon());
            fansBean.setName(communityBean.getAliasName());
            fansBean.setType(2);
            communityBean.setHasAtten(true);
            m41965a(attentionStateButton, true);
            EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
            EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
            EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41965a(AttentionStateButton attentionStateButton, boolean z) {
        if (z) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        } else {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: a */
    public void m41974a(int i) {
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* renamed from: b */
    public void m41961b(int i) {
        C8940b.m41306a(C8915i.f29107C, String.class).m41250a("movId", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* loaded from: classes4.dex */
    public class RecyclerItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, ResponseObserver {

        /* renamed from: C */
        private int f28058C;

        /* renamed from: a */
        Context f28062a;

        /* renamed from: i */
        public long f28070i;

        /* renamed from: s */
        RecyclerView.Adapter f28080s;

        /* renamed from: t */
        public CommunityBean f28081t;

        /* renamed from: w */
        public VideoAttentionRecommendAdapter f28084w;

        /* renamed from: z */
        public TextView f28087z = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_topics_name);

        /* renamed from: A */
        public RecyclerView f28056A = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.labels_recycler);

        /* renamed from: y */
        public TextView f28086y = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_related_original_video);

        /* renamed from: x */
        public CustomVideoListPlayView f28085x = (CustomVideoListPlayView) this.itemView.findViewById(C8607R.C8610id.custom_video_play_view);

        /* renamed from: F */
        private TextView f28061F = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_play_times);

        /* renamed from: r */
        public TextView f28079r = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_small_video_duration);

        /* renamed from: p */
        public TextView f28077p = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_gif);

        /* renamed from: q */
        public ImageView f28078q = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_more);

        /* renamed from: n */
        public ImageView f28075n = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_download);

        /* renamed from: o */
        public TextView f28076o = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_download_num);

        /* renamed from: g */
        public TextView f28068g = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_comment_num);

        /* renamed from: c */
        public TextView f28064c = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_name);

        /* renamed from: d */
        public TextView f28065d = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_upload_time);

        /* renamed from: e */
        public TextView f28066e = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_title);

        /* renamed from: f */
        public ImageView f28067f = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_video_player);

        /* renamed from: h */
        public TextView f28069h = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_favorite_num);

        /* renamed from: b */
        public ImageView f28063b = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_upload_avatar);

        /* renamed from: D */
        private ImageView f28059D = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_favorite);

        /* renamed from: j */
        public ImageView f28071j = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_comment);

        /* renamed from: k */
        public AttentionStateButton f28072k = (AttentionStateButton) this.itemView.findViewById(C8607R.C8610id.focus_button);

        /* renamed from: l */
        public RelativeLayout f28073l = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_item_bottom);

        /* renamed from: m */
        public RelativeLayout f28074m = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_user_info);

        /* renamed from: u */
        public RelativeLayout f28082u = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_attention_recommend);

        /* renamed from: v */
        public RecyclerView f28083v = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_attention_list);

        /* renamed from: E */
        private UserBadgeView f28060E = (UserBadgeView) this.itemView.findViewById(C8607R.C8610id.view_badge);

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleRequestCancel(Message message) {
            return false;
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleTokenTimeOut(Message message) {
            return true;
        }

        /* renamed from: a */
        public void m41917a(RecyclerView.Adapter adapter) {
            this.f28080s = adapter;
        }

        /* renamed from: a */
        public VideoAttentionRecommendAdapter m41920a() {
            return this.f28084w;
        }

        public RecyclerItemViewHolder(Context context, View view) {
            super(view);
            this.f28062a = context;
            this.f28071j.setOnClickListener(this);
            this.f28078q.setOnClickListener(this);
            this.f28072k.setOnClickListener(this);
            this.f28074m.setOnClickListener(this);
            this.f28073l.setOnClickListener(this);
            this.f28075n.setOnClickListener(this);
            this.f28076o.setOnClickListener(this);
            this.f28059D.setOnClickListener(this);
            this.f28069h.setOnClickListener(this);
            this.f28086y.setOnClickListener(this);
            this.f28087z.setOnClickListener(this);
        }

        @SuppressLint({"SetTextI18n"})
        /* renamed from: a */
        public void m41916a(RecyclerView.ViewHolder viewHolder, final int i, final CommunityBean communityBean) {
            C10624ag.m36660a("DDDDDDDDDD", "currentPosition=" + this.f28058C);
            if (communityBean != null) {
                if (!TextUtils.isEmpty(communityBean.getTopicName())) {
                    TextView textView = this.f28087z;
                    textView.setText("#" + communityBean.getTopicName());
                    this.f28087z.setVisibility(0);
                } else {
                    this.f28087z.setVisibility(8);
                }
                if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                    this.f28056A.setVisibility(8);
                } else {
                    CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(this.f28062a);
                    this.f28056A.setAdapter(communityLabelsAdapter);
                    this.f28056A.setLayoutManager(new LinearLayoutManager(this.f28062a, 0, false));
                    communityLabelsAdapter.m41900a(communityBean.getTagName());
                    communityLabelsAdapter.notifyDataSetChanged();
                    this.f28056A.setVisibility(0);
                }
                if (communityBean.getOriginalMovid() > 0) {
                    this.f28086y.setVisibility(0);
                } else {
                    this.f28086y.setVisibility(8);
                }
                CommunityHomeAdapter.this.m41973a(i, this.f28083v, this.f28082u, this.f28084w);
                C8930b.m41333c(this.f28067f, communityBean.getCover().get(0));
                C8930b.m41342a(this.f28063b, communityBean.getIcon());
                this.f28064c.setText(Html.fromHtml(communityBean.getAliasName()));
                TextView textView2 = this.f28061F;
                textView2.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
                TextView textView3 = this.f28065d;
                textView3.setText("发表于" + communityBean.getPublishTime());
                if (!TextUtils.isEmpty(communityBean.getTitle())) {
                    this.f28066e.setVisibility(0);
                    this.f28066e.setText(Html.fromHtml(communityBean.getTitle()));
                } else {
                    this.f28066e.setVisibility(8);
                }
                TextView textView4 = this.f28068g;
                textView4.setText(C10724x.m35986e(communityBean.getDisCnt()) + "");
                TextView textView5 = this.f28069h;
                textView5.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
                this.f28079r.setText(communityBean.getMins());
                if (communityBean.isHasFavo()) {
                    this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                }
                if (communityBean.isHasAtten()) {
                    this.f28072k.setVisibility(8);
                    this.f28072k.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                } else if (C10633an.m36595a().m36558l() != null && !C10633an.m36595a().m36558l().getMyInviteCode().equals(communityBean.getMyInviteCode())) {
                    this.f28072k.setVisibility(0);
                    this.f28072k.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                }
                this.f28060E.m35130b(communityBean);
                if (communityBean.getType() == 8 || communityBean.getType() == 7) {
                    this.f28075n.setVisibility(0);
                    this.f28076o.setVisibility(0);
                    TextView textView6 = this.f28076o;
                    textView6.setText(C10724x.m35986e(communityBean.getDownCnt()) + "");
                    if (communityBean.getIsLimit() == 1 || communityBean.getIsHot() == 1) {
                        this.f28075n.setVisibility(8);
                        this.f28076o.setVisibility(8);
                    } else {
                        this.f28075n.setVisibility(0);
                        this.f28076o.setVisibility(0);
                    }
                } else {
                    this.f28075n.setVisibility(8);
                    this.f28076o.setVisibility(8);
                }
                this.f28067f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (CommunityHomeAdapter.this.f27897s) {
                            RecyclerItemViewHolder.this.m41912a(communityBean, i);
                            return;
                        }
                        RecyclerItemViewHolder recyclerItemViewHolder = RecyclerItemViewHolder.this;
                        recyclerItemViewHolder.m41918a(i, communityBean, recyclerItemViewHolder.f28062a);
                    }
                });
                this.f28063b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
                        if (!TextUtils.isEmpty(communityBean.getMyInviteCode())) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                            UserSpaceActivity.m38661a(RecyclerItemViewHolder.this.f28062a, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
                        }
                    }
                });
                if (CommunityHomeAdapter.this.f27895q && (communityBean.getType() == 8 || communityBean.getType() == 9)) {
                    this.f28078q.setVisibility(0);
                    this.f28072k.setVisibility(8);
                }
                if (communityBean.getType() == 8 || communityBean.getType() == 9) {
                    viewHolder.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(communityBean.getVipFlag() == 1 ? 0 : 8);
                    VideoTagView videoTagView = (VideoTagView) viewHolder.itemView.findViewById(C8607R.C8610id.video_tag_view);
                    if (videoTagView != null) {
                        videoTagView.m34967a(communityBean);
                        videoTagView.setVisibility(0);
                    }
                }
                if (communityBean.getType() == 9) {
                    this.f28077p.setVisibility(0);
                    this.f28077p.setText(this.f28062a.getString(C8607R.string.tab_douyin));
                    this.f28067f.setScaleType(ImageView.ScaleType.FIT_CENTER);
                } else {
                    this.f28067f.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    this.f28077p.setVisibility(8);
                }
                if (communityBean.getType() == 8 || communityBean.getType() == 9) {
                    this.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                    this.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                    this.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                    this.f28085x.getVideoPlayer().setVisibility(8);
                    this.f28085x.m35496a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41918a(int i, CommunityBean communityBean, Context context) {
            if (communityBean != null) {
                int type = communityBean.getType();
                if (type == 7) {
                    CommunityDetailActivity.m37705a(context, communityBean);
                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                } else if (type == 8) {
                    Intent intent = new Intent(context, VideoPlayActivity.class);
                    intent.setFlags(131072);
                    Bundle bundle = new Bundle();
                    bundle.putInt("movid", communityBean.getId());
                    bundle.putString(WonderfulAreaDetailActivity.f35707c, communityBean.getCover().get(0).toString());
                    bundle.putString("movieName", communityBean.getTitle());
                    bundle.putParcelable("movUrl", communityBean.getAddress());
                    intent.setClass(context, VideoPlayActivity.class);
                    intent.putExtras(bundle);
                    C3607a.m59721a(intent);
                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                } else if (type == 9) {
                    ArrayList arrayList = new ArrayList();
                    MyVideoBean myVideoBean = new MyVideoBean();
                    myVideoBean.setUploadIcon(communityBean.getIcon());
                    myVideoBean.setUploadInviteCode(communityBean.getMyInviteCode());
                    myVideoBean.setUploadName(communityBean.getAliasName());
                    myVideoBean.setState(1);
                    myVideoBean.setAddress(communityBean.getAddress());
                    myVideoBean.setMovName(communityBean.getTitle());
                    myVideoBean.setCover(communityBean.getCover().get(0).toString());
                    myVideoBean.setFavorCnt(communityBean.getFavoCnt());
                    myVideoBean.setHasFavor(communityBean.isHasFavor());
                    myVideoBean.setCommentCnt(communityBean.getDisCnt());
                    myVideoBean.setMovDesc(communityBean.getMovDesc());
                    myVideoBean.setMovId(communityBean.getId());
                    myVideoBean.setTag(communityBean.getTag());
                    arrayList.add(myVideoBean);
                    ShortVideoSecondLevelActivity.m37394a(context, arrayList);
                } else if (type == 11) {
                    SquareDetailActivity.m38010a(context, communityBean.getId());
                }
            }
        }

        /* renamed from: a */
        public void m41912a(CommunityBean communityBean, int i) {
            if (!NetworkUtils.m60040b()) {
                C10650ay.m36467a(this.f28062a.getResources().getString(C8607R.string.network_disconnnect));
                C11665e.m33025b();
                return;
            }
            C10624ag.m36660a("ZZZQQQ", "11jumpWonderfulOrVideoDetail.setPlayPosition=" + i);
            this.f28085x.setVideoDate(this.f28062a, communityBean, i, CommunityHomeAdapter.this.f27895q);
            this.f28085x.m35495a(i);
            RecyclerItemViewHolder recyclerItemViewHolder = (RecyclerItemViewHolder) CommunityHomeAdapter.this.f27890l.get(Integer.valueOf(i));
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.tv_gif).setVisibility(8);
            VideoTagView videoTagView = (VideoTagView) recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.setVisibility(8);
            }
            int i2 = i - 1;
            if (i2 >= 0 && CommunityHomeAdapter.this.f27890l.get(Integer.valueOf(i2)) != null) {
                CommunityHomeAdapter communityHomeAdapter = CommunityHomeAdapter.this;
                if (communityHomeAdapter.m41968a((CommunityBean) communityHomeAdapter.f27893o.get(i2))) {
                    RecyclerItemViewHolder recyclerItemViewHolder2 = (RecyclerItemViewHolder) CommunityHomeAdapter.this.f27890l.get(Integer.valueOf(i2));
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.rl_loading).setVisibility(8);
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                    CommunityBean communityBean2 = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(i2);
                    if (communityBean2 == null || communityBean2.getVipFlag() != 1) {
                        recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
                    } else {
                        recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(0);
                    }
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.tv_gif).setVisibility(communityBean2.getType() == 9 ? 0 : 8);
                    VideoTagView videoTagView2 = (VideoTagView) recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.video_tag_view);
                    if (videoTagView2 != null) {
                        videoTagView2.m34967a(communityBean2);
                        videoTagView2.setVisibility(0);
                    }
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.ll_no_net).setVisibility(8);
                    ((CustomVideoListPlayView) recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.custom_video_play_view)).m35496a();
                }
            }
            int i3 = i + 1;
            if (i3 < this.f28080s.getItemCount() && CommunityHomeAdapter.this.f27890l.get(Integer.valueOf(i3)) != null) {
                CommunityHomeAdapter communityHomeAdapter2 = CommunityHomeAdapter.this;
                if (communityHomeAdapter2.m41968a((CommunityBean) communityHomeAdapter2.f27893o.get(i3))) {
                    RecyclerItemViewHolder recyclerItemViewHolder3 = (RecyclerItemViewHolder) CommunityHomeAdapter.this.f27890l.get(Integer.valueOf(i3));
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                    CommunityBean communityBean3 = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(i3);
                    if (communityBean3 == null || communityBean3.getVipFlag() != 1) {
                        recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
                    } else {
                        recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(0);
                    }
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.tv_gif).setVisibility(communityBean3.getType() == 9 ? 0 : 8);
                    VideoTagView videoTagView3 = (VideoTagView) recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.video_tag_view);
                    if (videoTagView3 != null) {
                        videoTagView3.m34967a(communityBean3);
                        videoTagView3.setVisibility(0);
                    }
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.rl_loading).setVisibility(8);
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.ll_no_net).setVisibility(8);
                    ((CustomVideoListPlayView) recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.custom_video_play_view)).m35496a();
                }
            }
        }

        /* renamed from: a */
        void m41919a(int i, CommunityBean communityBean) {
            this.f28059D.setTag(Integer.valueOf(i));
            if (communityBean.isHasFavo()) {
                this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else {
                this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            this.f28075n.setTag(Integer.valueOf(i));
            if (C10712p.m36126a(communityBean.getId())) {
                this.f28075n.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            } else {
                this.f28075n.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
            }
            this.f28071j.setTag(Integer.valueOf(i));
            this.f28072k.setTag(Integer.valueOf(i));
            this.f28074m.setTag(Integer.valueOf(i));
            this.f28073l.setTag(Integer.valueOf(i));
            this.f28075n.setTag(Integer.valueOf(i));
            this.f28076o.setTag(Integer.valueOf(i));
            this.f28078q.setTag(Integer.valueOf(i));
            this.f28086y.setTag(Integer.valueOf(i));
            this.f28087z.setTag(Integer.valueOf(i));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommunityHomeAdapter.this.f27893o != null) {
                if (System.currentTimeMillis() - this.f28070i < 1000) {
                    this.f28070i = System.currentTimeMillis();
                    return;
                }
                this.f28070i = System.currentTimeMillis();
                try {
                    this.f28058C = ((Integer) view.getTag()).intValue();
                    this.f28081t = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28058C);
                    CommunityBean communityBean = this.f28081t;
                    if (communityBean != null) {
                        String obj = communityBean.getCover().get(0).toString();
                        if (view == this.f28059D || view == this.f28069h) {
                            if (C10537c.m36867b(this.f28062a) && !this.f28081t.isHasFavo()) {
                                this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                                TextView textView = this.f28069h;
                                textView.setText(C10724x.m35986e(this.f28081t.getFavoCnt() + 1) + "");
                                if (CommunityHomeAdapter.this.f27893o.size() > this.f28058C) {
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28058C)).setFavoCnt(this.f28081t.getFavoCnt() + 1);
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28058C)).setHasFavo(true);
                                }
                                if (this.f28081t.getType() == 7) {
                                    CommunityHomeAdapter.this.m41974a(this.f28081t.getId());
                                } else {
                                    CommunityHomeAdapter.this.m41961b(this.f28081t.getId());
                                }
                            }
                        } else if (view == this.f28075n || view == this.f28076o) {
                            CommunityBean communityBean2 = this.f28081t;
                            if (communityBean2 != null) {
                                if (communityBean2.getType() == 7) {
                                    C10624ag.m36660a("DDDDDDD", "网红明星下载=" + this.f28081t.getTitle());
                                    if (!C10712p.m36126a(this.f28081t.getId())) {
                                        m41911a(this.f28081t, this.f28076o, this.f28075n, this.f28058C);
                                        C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, this.f28081t.getId() + C10724x.m35987d(this.f28081t.getTitle()));
                                    }
                                } else if (!C10712p.m36126a(this.f28081t.getId())) {
                                    UserInfoBean l = C10633an.m36595a().m36558l();
                                    if (l == null || l.getIsExpired() == 1) {
                                        if (CommunityHomeAdapter.this.f27895q) {
                                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29999g, this.f28081t.getId() + C10724x.m35987d(this.f28081t.getTitle()));
                                        } else {
                                            C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, this.f28081t.getId() + C10724x.m35987d(this.f28081t.getTitle()));
                                        }
                                        C10537c.m36887a(this.f28081t.getId(), obj, this, 4);
                                        return;
                                    }
                                    C11042g.m34867a((Activity) this.f28062a, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.3
                                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                        public void refreshAction(Object obj2) {
                                            C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                                            PromoteActivity.m38495a(RecyclerItemViewHolder.this.f28062a);
                                        }
                                    }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.4
                                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                        public void refreshAction(Object obj2) {
                                            C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                                            VipRechargeActivity.m38389a(RecyclerItemViewHolder.this.f28062a);
                                        }
                                    }, null, this.f28062a.getString(C8607R.string.null_remaining_download_times), this.f28062a.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", this.f28062a.getString(C8607R.string.txt_purchase_vip), true);
                                }
                            }
                        } else {
                            AttentionStateButton attentionStateButton = this.f28072k;
                            if (view == attentionStateButton) {
                                CommunityHomeAdapter.this.m41972a(this.f28062a, this.f28081t, attentionStateButton);
                            } else if (view == this.f28071j) {
                                m41918a(this.f28058C, this.f28081t, this.f28062a);
                            } else if (view == this.f28074m || view == this.f28073l) {
                                m41918a(this.f28058C, this.f28081t, this.f28062a);
                            } else if (view == this.f28078q) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30000h, this.f28081t.getId() + C10724x.m35987d(this.f28081t.getTitle()));
                                C11133y.m34551a((Activity) this.f28062a, this.f28081t, this.f28058C, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.5
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj2) {
                                    }
                                });
                            } else if (view == this.f28086y) {
                                if (this.f28081t.getOriginalMovid() > 0) {
                                    this.f28086y.setVisibility(0);
                                    VideoPlayActivity.m37182a(this.f28062a, this.f28081t.getOriginalMovid());
                                    EventBus.getDefault().post(new GirlMovChangeEvent(this.f28081t.getId(), this.f28081t.getAddress()));
                                    return;
                                }
                                this.f28086y.setVisibility(8);
                            } else if (view == this.f28087z) {
                                C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
                                TopicDetailsActivity.m37940a(this.f28062a, this.f28081t.getTopicId());
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public void handleResponse(Message message) {
            BaseModel baseModel = (BaseModel) message.obj;
            int i = message.what;
            if (i == 3) {
                this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else if (i == 4) {
                if (baseModel.code == 0) {
                    ArrayList arrayList = (ArrayList) baseModel.obj;
                    if (((DownloadMove) arrayList.get(0)).getState() == 1) {
                        this.f28075n.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                        ((DownloadMove) arrayList.get(0)).getMovAddress();
                        CommunityBean communityBean = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28058C);
                        C9989d.m38529a().m38523a(communityBean.getMovName(), communityBean.getId(), ((DownloadMove) arrayList.get(0)).getDownId(), communityBean.getCover().get(0).toString(), ((DownloadMove) arrayList.get(0)).getMovSize(), ((DownloadMove) arrayList.get(0)).getMovAddress(), ((DownloadMove) arrayList.get(0)).getEncryKey(), communityBean.getVipFlag(), communityBean.getMins());
                        return;
                    }
                    CommunityHomeAdapter.this.m41967a(this.f28081t, (DownloadMove) arrayList.get(0));
                    return;
                }
                C10650ay.m36467a(baseModel.msg);
            }
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleResponseError(Message message) {
            int i = message.what;
            if (i == 3) {
                this.f28059D.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            } else if (i == 4) {
                C10650ay.m36464b(((BaseModel) message.obj).msg, 1);
                return false;
            }
            return false;
        }

        /* renamed from: a */
        private void m41911a(final CommunityBean communityBean, final TextView textView, final ImageView imageView, final int i) {
            C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(communityBean.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.RecyclerItemViewHolder.6
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                    RecyclerItemViewHolder.this.m41910a(baseModel2.dataList, communityBean, textView, imageView, i);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    if (!TextUtils.isEmpty(baseModel2.msg)) {
                        C10650ay.m36464b(baseModel2.msg, 1);
                    }
                    RecyclerItemViewHolder.this.f28059D.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    CommunityHomeAdapter.this.m41951f();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41910a(ArrayList<GIfBean> arrayList, CommunityBean communityBean, TextView textView, ImageView imageView, int i) {
            if (arrayList != null && arrayList.size() != 0) {
                imageView.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                textView.setText(C10724x.m35986e(communityBean.getDownCnt() + 1) + "");
                if (CommunityHomeAdapter.this.f27893o.size() > this.f28058C) {
                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(i)).setDownCnt(communityBean.getDownCnt() + 1);
                }
                C9989d.m38529a().m38523a(communityBean.getTitle(), communityBean.getId(), 0, communityBean.getCover().get(0).toString(), arrayList.get(0).getSize(), arrayList.get(0).getDownAddr(), "0", communityBean.getVipFlag(), communityBean.getMins());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class ADViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f27912a = (ImageView) this.itemView.findViewById(C8607R.C8610id.video_ad);

        /* renamed from: b */
        public ImageView f27913b = (ImageView) this.itemView.findViewById(C8607R.C8610id.share_image);

        /* renamed from: c */
        public Button f27914c = (Button) this.itemView.findViewById(C8607R.C8610id.know_detail);

        /* renamed from: d */
        public TextView f27915d = (TextView) this.itemView.findViewById(C8607R.C8610id.play_name);

        /* renamed from: e */
        Context f27916e;

        /* renamed from: g */
        private int f27918g;

        public ADViewHolder(Context context, View view) {
            super(view);
            this.f27916e = context;
        }

        /* renamed from: a */
        public void m41948a(int i, ADBean aDBean) {
            this.f27918g = i;
            this.f27915d.setText(aDBean.getAdName());
            C8930b.m41336b(this.f27912a, aDBean.getThumbnail());
            m41949a();
        }

        /* renamed from: a */
        public void m41949a() {
            this.f27912a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.ADViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ADViewHolder aDViewHolder = ADViewHolder.this;
                    aDViewHolder.m41946a((ADBean) CommunityHomeAdapter.this.f27893o.get(ADViewHolder.this.f27918g));
                }
            });
            this.f27914c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.ADViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ADViewHolder aDViewHolder = ADViewHolder.this;
                    aDViewHolder.m41946a((ADBean) CommunityHomeAdapter.this.f27893o.get(ADViewHolder.this.f27918g));
                }
            });
            this.f27913b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.ADViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10537c.m36884a(ADViewHolder.this.f27916e);
                }
            });
        }

        /* renamed from: a */
        public void m41946a(ADBean aDBean) {
            C10606a.m36735a(this.f27916e, aDBean);
        }
    }

    /* loaded from: classes4.dex */
    public class GraphicHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        Context f28017a;

        /* renamed from: p */
        public VideoAttentionRecommendAdapter f28032p;

        /* renamed from: x */
        private int f28040x;

        /* renamed from: y */
        private long f28041y;

        /* renamed from: v */
        public LinearLayout f28038v = (LinearLayout) this.itemView.findViewById(C8607R.C8610id.ll_graphic);

        /* renamed from: t */
        public TextView f28036t = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_short_essay_title);

        /* renamed from: u */
        public TextView f28037u = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_short_essay_content);

        /* renamed from: r */
        public TextView f28034r = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_topics_name);

        /* renamed from: s */
        public RecyclerView f28035s = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.labels_recycler);

        /* renamed from: q */
        public TextView f28033q = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_related_original_video);

        /* renamed from: B */
        private TextView f28016B = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_play_times);

        /* renamed from: m */
        public ImageView f28029m = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_more);

        /* renamed from: g */
        public TextView f28023g = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_comment_num);

        /* renamed from: c */
        public TextView f28019c = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_name);

        /* renamed from: d */
        public TextView f28020d = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_upload_time);

        /* renamed from: e */
        public TextView f28021e = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_title);

        /* renamed from: h */
        public TextView f28024h = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_favorite_num);

        /* renamed from: f */
        public RecyclerView f28022f = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_graphic_list);

        /* renamed from: b */
        public ImageView f28018b = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_upload_avatar);

        /* renamed from: z */
        private ImageView f28042z = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_favorite);

        /* renamed from: i */
        public ImageView f28025i = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_comment);

        /* renamed from: j */
        public AttentionStateButton f28026j = (AttentionStateButton) this.itemView.findViewById(C8607R.C8610id.focus_button);

        /* renamed from: k */
        public RelativeLayout f28027k = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_item_bottom);

        /* renamed from: l */
        public RelativeLayout f28028l = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_user_info);

        /* renamed from: A */
        private UserBadgeView f28015A = (UserBadgeView) this.itemView.findViewById(C8607R.C8610id.view_badge);

        /* renamed from: n */
        public RelativeLayout f28030n = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_attention_recommend);

        /* renamed from: o */
        public RecyclerView f28031o = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_attention_list);

        public GraphicHolder(Context context, View view) {
            super(view);
            this.f28017a = context;
            this.f28025i.setOnClickListener(this);
            this.f28026j.setOnClickListener(this);
            this.f28028l.setOnClickListener(this);
            this.f28027k.setOnClickListener(this);
            this.f28042z.setOnClickListener(this);
            this.f28029m.setOnClickListener(this);
            this.f28024h.setOnClickListener(this);
            this.f28033q.setOnClickListener(this);
            this.f28036t.setOnClickListener(this);
            this.f28037u.setOnClickListener(this);
            this.f28034r.setOnClickListener(this);
            this.f28038v.setOnClickListener(this);
        }

        /* renamed from: a */
        public VideoAttentionRecommendAdapter m41928a() {
            return this.f28032p;
        }

        /* renamed from: a */
        public void m41927a(int i, final CommunityBean communityBean) {
            if (communityBean != null) {
                if (communityBean.getType() == 10) {
                    this.f28022f.setVisibility(8);
                    this.f28021e.setVisibility(8);
                    this.f28036t.setVisibility(0);
                    this.f28037u.setVisibility(0);
                    this.f28036t.setText(Html.fromHtml(communityBean.getTitle()));
                    this.f28037u.setText(Html.fromHtml(communityBean.getContent()));
                } else {
                    this.f28022f.setVisibility(0);
                    m41926a(communityBean);
                    this.f28021e.setText(Html.fromHtml(communityBean.getTitle()));
                    this.f28021e.setVisibility(0);
                    this.f28036t.setVisibility(8);
                    this.f28037u.setVisibility(8);
                }
                if (!TextUtils.isEmpty(communityBean.getTopicName())) {
                    TextView textView = this.f28034r;
                    textView.setText("#" + communityBean.getTopicName());
                    this.f28034r.setVisibility(0);
                } else {
                    this.f28034r.setVisibility(8);
                }
                if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                    this.f28035s.setVisibility(8);
                } else {
                    CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(this.f28017a);
                    this.f28035s.setAdapter(communityLabelsAdapter);
                    this.f28035s.setLayoutManager(new LinearLayoutManager(this.f28017a, 0, false));
                    communityLabelsAdapter.m41900a(communityBean.getTagName());
                    communityLabelsAdapter.notifyDataSetChanged();
                    this.f28035s.setVisibility(0);
                }
                if (communityBean.getOriginalMovid() > 0) {
                    this.f28033q.setVisibility(0);
                } else {
                    this.f28033q.setVisibility(8);
                }
                CommunityHomeAdapter.this.m41973a(i, this.f28031o, this.f28030n, this.f28032p);
                C8930b.m41342a(this.f28018b, communityBean.getIcon());
                this.f28019c.setText(Html.fromHtml(communityBean.getAliasName()));
                TextView textView2 = this.f28016B;
                textView2.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
                TextView textView3 = this.f28020d;
                textView3.setText("发表于" + communityBean.getPublishTime());
                TextView textView4 = this.f28023g;
                textView4.setText(C10724x.m35986e(communityBean.getDisCnt()) + "");
                TextView textView5 = this.f28024h;
                textView5.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
                if (communityBean.isHasFavo()) {
                    this.f28042z.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                }
                if (communityBean.isHasAtten()) {
                    this.f28026j.setVisibility(8);
                    this.f28026j.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                } else if (C10633an.m36595a().m36558l() != null && !C10633an.m36595a().m36558l().getMyInviteCode().equals(communityBean.getMyInviteCode())) {
                    C10624ag.m36660a("ZZZZZZZZZ", "PreferencesUtil.getInstance().getUserInfo().getMyInviteCode()=" + C10633an.m36595a().m36558l().getMyInviteCode() + ",communityBean.getMyInviteCode()=" + communityBean.getMyInviteCode());
                    this.f28026j.setVisibility(0);
                    this.f28026j.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                }
                this.f28015A.m35130b(communityBean);
                this.f28018b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GraphicHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
                        if (!TextUtils.isEmpty(communityBean.getMyInviteCode())) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                            UserSpaceActivity.m38661a(GraphicHolder.this.f28017a, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
                        }
                    }
                });
                if (CommunityHomeAdapter.this.f27895q) {
                    this.f28029m.setVisibility(0);
                    this.f28026j.setVisibility(8);
                }
            }
        }

        /* renamed from: b */
        void m41924b(int i, CommunityBean communityBean) {
            this.f28029m.setTag(Integer.valueOf(i));
            this.f28042z.setTag(Integer.valueOf(i));
            if (communityBean.isHasFavo()) {
                this.f28042z.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else {
                this.f28042z.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            this.f28025i.setTag(Integer.valueOf(i));
            this.f28026j.setTag(Integer.valueOf(i));
            this.f28028l.setTag(Integer.valueOf(i));
            this.f28027k.setTag(Integer.valueOf(i));
            this.f28033q.setTag(Integer.valueOf(i));
            this.f28036t.setTag(Integer.valueOf(i));
            this.f28037u.setTag(Integer.valueOf(i));
            this.f28034r.setTag(Integer.valueOf(i));
            this.f28038v.setTag(Integer.valueOf(i));
        }

        /* renamed from: a */
        private void m41926a(CommunityBean communityBean) {
            final CommunityGraphicAdapter communityGraphicAdapter = new CommunityGraphicAdapter(this.f28017a);
            this.f28022f.setAdapter(communityGraphicAdapter);
            communityGraphicAdapter.m41981b(communityBean.getjCover());
            final boolean[] zArr = {false};
            if (communityBean.getCover().size() == 1) {
                this.f28022f.setLayoutManager(new StaggeredGridLayoutManager(1, 1));
            } else {
                this.f28022f.setLayoutManager(new GridLayoutManager(this.f28017a, 3) { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GraphicHolder.2
                    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
                    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
                        super.onMeasure(recycler, state, i, i2);
                        if (!zArr[0]) {
                            int measuredWidth = GraphicHolder.this.f28022f.getMeasuredWidth();
                            int measuredWidth2 = GraphicHolder.this.f28022f.getMeasuredWidth();
                            communityGraphicAdapter.m41991a(measuredWidth / 3);
                            communityGraphicAdapter.notifyDataSetChanged();
                            setMeasuredDimension(measuredWidth, measuredWidth2);
                            zArr[0] = true;
                        }
                    }
                });
            }
            communityGraphicAdapter.m41985a(communityBean.getCover());
            communityGraphicAdapter.notifyDataSetChanged();
        }

        /* renamed from: a */
        public void m41925a(String str) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setFlags(C16398a.f51297ad);
                intent.setData(Uri.parse(str));
                C3607a.m59721a(intent);
            } catch (ActivityNotFoundException e) {
                e.getMessage();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommunityHomeAdapter.this.f27893o != null) {
                if (System.currentTimeMillis() - this.f28041y < 1000) {
                    this.f28041y = System.currentTimeMillis();
                    return;
                }
                this.f28041y = System.currentTimeMillis();
                try {
                    this.f28040x = ((Integer) view.getTag()).intValue();
                    CommunityBean communityBean = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28040x);
                    if (communityBean != null) {
                        if (view == this.f28042z || view == this.f28024h) {
                            if (C10537c.m36867b(this.f28017a) && !communityBean.isHasFavo()) {
                                this.f28042z.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                                TextView textView = this.f28024h;
                                textView.setText(C10724x.m35986e(communityBean.getFavoCnt() + 1) + "");
                                if (CommunityHomeAdapter.this.f27893o.size() > this.f28040x) {
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28040x)).setFavoCnt(communityBean.getFavoCnt() + 1);
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f28040x)).setHasFavo(true);
                                }
                                CommunityHomeAdapter.this.m41974a(communityBean.getId());
                            }
                        } else if (view == this.f28025i) {
                            CommunityDetailActivity.m37705a(this.f28017a, communityBean);
                        } else if (view == this.f28028l || view == this.f28027k) {
                            CommunityDetailActivity.m37705a(this.f28017a, communityBean);
                        } else {
                            AttentionStateButton attentionStateButton = this.f28026j;
                            if (view == attentionStateButton) {
                                CommunityHomeAdapter.this.m41972a(this.f28017a, communityBean, attentionStateButton);
                            } else if (view == this.f28029m) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30000h, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                                C11133y.m34551a((Activity) this.f28017a, communityBean, this.f28040x, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GraphicHolder.3
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj) {
                                    }
                                });
                            } else if (view == this.f28033q) {
                                if (communityBean.getOriginalMovid() > 0) {
                                    this.f28033q.setVisibility(0);
                                    VideoPlayActivity.m37182a(this.f28017a, communityBean.getOriginalMovid());
                                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                                    return;
                                }
                                this.f28033q.setVisibility(8);
                            } else if (view == this.f28036t) {
                                CommunityDetailActivity.m37705a(this.f28017a, communityBean);
                            } else if (view == this.f28037u) {
                                CommunityDetailActivity.m37705a(this.f28017a, communityBean);
                            } else if (view == this.f28034r) {
                                C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
                                TopicDetailsActivity.m37940a(this.f28017a, communityBean.getTopicId());
                            } else if (view == this.f28038v) {
                                CommunityDetailActivity.m37705a(this.f28017a, communityBean);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class GifHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        Context f27973a;

        /* renamed from: q */
        public ImageView f27989q;

        /* renamed from: t */
        public VideoAttentionRecommendAdapter f27992t;

        /* renamed from: y */
        private int f27997y;

        /* renamed from: z */
        private long f27998z;

        /* renamed from: v */
        public TextView f27994v = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_topics_name);

        /* renamed from: w */
        public RecyclerView f27995w = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.labels_recycler);

        /* renamed from: u */
        public TextView f27993u = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_related_original_video);

        /* renamed from: C */
        private TextView f27972C = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_play_times);

        /* renamed from: o */
        public TextView f27987o = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_gif);

        /* renamed from: p */
        public ImageView f27988p = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_more);

        /* renamed from: g */
        public TextView f27979g = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_comment_num);

        /* renamed from: c */
        public TextView f27975c = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_name);

        /* renamed from: d */
        public TextView f27976d = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_upload_time);

        /* renamed from: e */
        public TextView f27977e = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_title);

        /* renamed from: f */
        public ImageView f27978f = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_graphic);

        /* renamed from: h */
        public TextView f27980h = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_favorite_num);

        /* renamed from: b */
        public ImageView f27974b = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_upload_avatar);

        /* renamed from: A */
        private ImageView f27970A = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_favorite);

        /* renamed from: i */
        public ImageView f27981i = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_comment);

        /* renamed from: j */
        public AttentionStateButton f27982j = (AttentionStateButton) this.itemView.findViewById(C8607R.C8610id.focus_button);

        /* renamed from: k */
        public RelativeLayout f27983k = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_item_bottom);

        /* renamed from: l */
        public RelativeLayout f27984l = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_user_info);

        /* renamed from: m */
        public ImageView f27985m = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_download);

        /* renamed from: n */
        public TextView f27986n = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_download_num);

        /* renamed from: B */
        private UserBadgeView f27971B = (UserBadgeView) this.itemView.findViewById(C8607R.C8610id.view_badge);

        /* renamed from: r */
        public RelativeLayout f27990r = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_attention_recommend);

        /* renamed from: s */
        public RecyclerView f27991s = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_attention_list);

        /* renamed from: a */
        public VideoAttentionRecommendAdapter m41937a() {
            return this.f27992t;
        }

        public GifHolder(Context context, View view) {
            super(view);
            this.f27973a = context;
            this.f27981i.setOnClickListener(this);
            this.f27982j.setOnClickListener(this);
            this.f27984l.setOnClickListener(this);
            this.f27983k.setOnClickListener(this);
            this.f27985m.setOnClickListener(this);
            this.f27986n.setOnClickListener(this);
            this.f27988p.setOnClickListener(this);
            this.f27970A.setOnClickListener(this);
            this.f27980h.setOnClickListener(this);
            this.f27993u.setOnClickListener(this);
            this.f27994v.setOnClickListener(this);
        }

        /* renamed from: b */
        public ImageView m41930b() {
            return this.f27989q;
        }

        /* renamed from: a */
        void m41936a(int i, CommunityBean communityBean) {
            this.f27970A.setTag(Integer.valueOf(i));
            if (communityBean.isHasFavo()) {
                this.f27970A.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else {
                this.f27970A.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            this.f27985m.setImageResource(C8607R.C8609drawable.icon_save_normal);
            this.f27981i.setTag(Integer.valueOf(i));
            this.f27982j.setTag(Integer.valueOf(i));
            this.f27984l.setTag(Integer.valueOf(i));
            this.f27983k.setTag(Integer.valueOf(i));
            this.f27985m.setTag(Integer.valueOf(i));
            this.f27986n.setTag(Integer.valueOf(i));
            this.f27988p.setTag(Integer.valueOf(i));
            this.f27993u.setTag(Integer.valueOf(i));
            this.f27994v.setTag(Integer.valueOf(i));
        }

        /* renamed from: b */
        public void m41929b(int i, final CommunityBean communityBean) {
            if (communityBean != null) {
                if (!TextUtils.isEmpty(communityBean.getTopicName())) {
                    TextView textView = this.f27994v;
                    textView.setText("#" + communityBean.getTopicName());
                    this.f27994v.setVisibility(0);
                } else {
                    this.f27994v.setVisibility(8);
                }
                if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                    this.f27995w.setVisibility(8);
                } else {
                    CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(this.f27973a);
                    this.f27995w.setAdapter(communityLabelsAdapter);
                    this.f27995w.setLayoutManager(new LinearLayoutManager(this.f27973a, 0, false));
                    communityLabelsAdapter.m41900a(communityBean.getTagName());
                    communityLabelsAdapter.notifyDataSetChanged();
                    this.f27995w.setVisibility(0);
                }
                if (communityBean.getOriginalMovid() > 0) {
                    this.f27993u.setVisibility(0);
                } else {
                    this.f27993u.setVisibility(8);
                }
                this.f27978f.setVisibility(0);
                CommunityHomeAdapter.this.m41973a(i, this.f27991s, this.f27990r, this.f27992t);
                C8930b.m41342a(this.f27974b, communityBean.getIcon());
                this.f27975c.setText(Html.fromHtml(communityBean.getAliasName()));
                TextView textView2 = this.f27972C;
                textView2.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
                TextView textView3 = this.f27976d;
                textView3.setText("发表于" + communityBean.getPublishTime());
                if (!TextUtils.isEmpty(communityBean.getTitle())) {
                    this.f27977e.setVisibility(0);
                    this.f27977e.setText(communityBean.getTitle());
                } else {
                    this.f27977e.setVisibility(8);
                }
                TextView textView4 = this.f27979g;
                textView4.setText(C10724x.m35986e(communityBean.getDisCnt()) + "");
                TextView textView5 = this.f27980h;
                textView5.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
                if (communityBean.isHasFavo()) {
                    this.f27970A.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                }
                if (communityBean.isHasAtten()) {
                    this.f27982j.setVisibility(8);
                    this.f27982j.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                } else if (C10633an.m36595a().m36558l() != null && !C10633an.m36595a().m36558l().getMyInviteCode().equals(communityBean.getMyInviteCode())) {
                    this.f27982j.setVisibility(0);
                    this.f27982j.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                }
                this.f27985m.setVisibility(0);
                this.f27986n.setVisibility(0);
                TextView textView6 = this.f27986n;
                textView6.setText(C10724x.m35986e(communityBean.getDownCnt()) + "");
                this.f27978f.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.f27971B.m35130b(communityBean);
                if (communityBean.isShowGif()) {
                    C8930b.m41335b(this.f27978f, communityBean.getCover().get(0).toString(), C8930b.m41352a(10));
                    this.f27989q = this.f27978f;
                } else {
                    C8930b.m41335b(this.f27978f, communityBean.getCover().get(0).toString(), C8930b.m41352a(10));
                }
                this.f27978f.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GifHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        CommunityDetailActivity.m37705a(GifHolder.this.f27973a, communityBean);
                    }
                });
                this.f27974b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GifHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
                        if (!TextUtils.isEmpty(communityBean.getMyInviteCode())) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                            UserSpaceActivity.m38661a(GifHolder.this.f27973a, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
                        }
                    }
                });
                if (CommunityHomeAdapter.this.f27895q) {
                    this.f27988p.setVisibility(0);
                    this.f27982j.setVisibility(8);
                }
                this.f27987o.setVisibility(0);
                this.f27987o.setText(this.f27973a.getString(C8607R.string.gif));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommunityHomeAdapter.this.f27893o != null) {
                if (System.currentTimeMillis() - this.f27998z < 1000) {
                    this.f27998z = System.currentTimeMillis();
                    return;
                }
                this.f27998z = System.currentTimeMillis();
                try {
                    this.f27997y = ((Integer) view.getTag()).intValue();
                    CommunityBean communityBean = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27997y);
                    if (communityBean != null) {
                        if (view == this.f27970A || view == this.f27980h) {
                            if (C10537c.m36867b(this.f27973a) && !communityBean.isHasFavo()) {
                                this.f27970A.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                                TextView textView = this.f27980h;
                                textView.setText(C10724x.m35986e(communityBean.getFavoCnt() + 1) + "");
                                if (CommunityHomeAdapter.this.f27893o.size() > this.f27997y) {
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27997y)).setFavoCnt(communityBean.getFavoCnt() + 1);
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27997y)).setHasFavo(true);
                                }
                                CommunityHomeAdapter.this.m41974a(communityBean.getId());
                            }
                        } else if (view == this.f27981i) {
                            CommunityDetailActivity.m37705a(this.f27973a, communityBean);
                        } else if (view == this.f27984l || view == this.f27983k) {
                            CommunityDetailActivity.m37705a(this.f27973a, communityBean);
                        } else if (view != this.f27974b) {
                            AttentionStateButton attentionStateButton = this.f27982j;
                            if (view == attentionStateButton) {
                                CommunityHomeAdapter.this.m41972a(this.f27973a, communityBean, attentionStateButton);
                            } else if (view == this.f27985m || view == this.f27986n) {
                                C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, "保存GIF到相册");
                                m41933a(communityBean, this.f27985m, this.f27986n, this.f27997y);
                            } else if (view == this.f27988p) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30000h, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                                C11133y.m34551a((Activity) this.f27973a, communityBean, this.f27997y, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GifHolder.3
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj) {
                                    }
                                });
                            } else if (view == this.f27993u) {
                                if (communityBean.getOriginalMovid() > 0) {
                                    this.f27993u.setVisibility(0);
                                    VideoPlayActivity.m37182a(this.f27973a, communityBean.getOriginalMovid());
                                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                                    return;
                                }
                                this.f27993u.setVisibility(8);
                            } else if (view == this.f27994v) {
                                C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
                                TopicDetailsActivity.m37940a(this.f27973a, communityBean.getTopicId());
                            }
                        } else if (!TextUtils.isEmpty(communityBean.getMyInviteCode())) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                            UserSpaceActivity.m38661a(this.f27973a, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: a */
        private void m41933a(final CommunityBean communityBean, final ImageView imageView, final TextView textView, final int i) {
            C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(communityBean.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GifHolder.4
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                    GifHolder.this.m41931a(baseModel2.dataList, communityBean, imageView, textView, i, false);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    CommunityHomeAdapter.this.m41951f();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41931a(ArrayList<GIfBean> arrayList, CommunityBean communityBean, ImageView imageView, TextView textView, int i, boolean z) {
            if (arrayList != null && arrayList.size() != 0) {
                m41932a(arrayList.get(0).getDownAddr(), communityBean, imageView, textView, i, z);
            }
        }

        /* renamed from: a */
        private void m41932a(String str, final CommunityBean communityBean, final ImageView imageView, final TextView textView, final int i, final boolean z) {
            new C10716t().m36087a(this.f27973a, str, communityBean.getTitle(), communityBean.getSize(), new AbstractC10715s() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.GifHolder.5
                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36076a() {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36075a(int i2) {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36069a(String str2) {
                    CommunityBean communityBean2;
                    CommunityBean communityBean3;
                    C10650ay.m36467a(GifHolder.this.f27973a.getString(C8607R.string.txt_pic_downloaded));
                    if (!z) {
                        TextView textView2 = textView;
                        textView2.setText(C10724x.m35986e(communityBean.getDownCnt() + 1) + "");
                        CommunityBean communityBean4 = communityBean;
                        communityBean4.setData((communityBean.getDownCnt() + 1) + "");
                        if (CommunityHomeAdapter.this.f27893o.size() > i && (communityBean2 = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(i)) != null && (communityBean3 = communityBean) != null) {
                            communityBean2.setDownCnt(communityBean3.getDownCnt() + 1);
                        }
                    }
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: b */
                public void mo36068b() {
                    C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
                    imageView.setImageResource(C8607R.C8609drawable.icon_save_normal);
                }
            });
        }

        /* renamed from: a */
        private String m41934a(CommunityBean communityBean) {
            String _$1080p = communityBean.getAddress().get_$1080P();
            if (!TextUtils.isEmpty(_$1080p)) {
                return _$1080p;
            }
            String _$720p = communityBean.getAddress().get_$720P();
            if (!TextUtils.isEmpty(_$720p)) {
                return _$720p;
            }
            String _$480p = communityBean.getAddress().get_$480P();
            if (!TextUtils.isEmpty(_$480p)) {
                return _$480p;
            }
            String _$360p = communityBean.getAddress().get_$360P();
            if (!TextUtils.isEmpty(_$360p)) {
                return _$360p;
            }
            String _$240p = communityBean.getAddress().get_$240P();
            return !TextUtils.isEmpty(_$240p) ? _$240p : communityBean.getjCover().get(0).toString();
        }
    }

    /* loaded from: classes4.dex */
    public class HeaderHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f28049a;

        public HeaderHolder(View view) {
            super(view);
            this.f28049a = (LinearLayout) view.findViewById(C8607R.C8610id.ll_header);
        }

        /* renamed from: a */
        public void m41923a(CommunityBean communityBean) {
            this.f28049a.removeAllViews();
            this.f28049a.addView((View) communityBean.getData());
        }
    }

    /* loaded from: classes4.dex */
    public class BegNumberHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: B */
        private int f27923B;

        /* renamed from: C */
        private long f27924C;

        /* renamed from: a */
        Context f27927a;

        /* renamed from: s */
        public ImageView f27945s;

        /* renamed from: v */
        public VideoAttentionRecommendAdapter f27948v;

        /* renamed from: y */
        public TextView f27951y = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_topics_name);

        /* renamed from: z */
        public RecyclerView f27952z = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.labels_recycler);

        /* renamed from: w */
        public ImageView f27949w = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_download);

        /* renamed from: x */
        public TextView f27950x = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_download_num);

        /* renamed from: E */
        private TextView f27926E = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_play_times);

        /* renamed from: r */
        public TextView f27944r = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_small_video_duration);

        /* renamed from: p */
        public TextView f27942p = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_gif);

        /* renamed from: q */
        public ImageView f27943q = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_more);

        /* renamed from: i */
        public TextView f27935i = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_comment_num);

        /* renamed from: c */
        public TextView f27929c = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_name);

        /* renamed from: d */
        public TextView f27930d = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_upload_time);

        /* renamed from: f */
        public TextView f27932f = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_video_title);

        /* renamed from: g */
        public ImageView f27933g = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_video_player);

        /* renamed from: j */
        public TextView f27936j = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_favorite_num);

        /* renamed from: b */
        public ImageView f27928b = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_upload_avatar);

        /* renamed from: h */
        public ImageView f27934h = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_favorite);

        /* renamed from: k */
        public ImageView f27937k = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_comment);

        /* renamed from: e */
        public AttentionStateButton f27931e = (AttentionStateButton) this.itemView.findViewById(C8607R.C8610id.focus_button);

        /* renamed from: l */
        public RelativeLayout f27938l = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_item_bottom);

        /* renamed from: m */
        public RelativeLayout f27939m = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_community_user_info);

        /* renamed from: n */
        public TextView f27940n = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_provide_number);

        /* renamed from: o */
        public ImageView f27941o = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_item_start);

        /* renamed from: D */
        private UserBadgeView f27925D = (UserBadgeView) this.itemView.findViewById(C8607R.C8610id.view_badge);

        /* renamed from: t */
        public RelativeLayout f27946t = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_attention_recommend);

        /* renamed from: u */
        public RecyclerView f27947u = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_attention_list);

        public BegNumberHolder(Context context, View view) {
            super(view);
            this.f27927a = context;
            this.f27937k.setOnClickListener(this);
            this.f27931e.setOnClickListener(this);
            this.f27939m.setOnClickListener(this);
            this.f27938l.setOnClickListener(this);
            this.f27940n.setOnClickListener(this);
            this.f27941o.setOnClickListener(this);
            this.f27943q.setOnClickListener(this);
            this.f27934h.setOnClickListener(this);
            this.f27936j.setOnClickListener(this);
            this.f27949w.setOnClickListener(this);
            this.f27950x.setOnClickListener(this);
            this.f27951y.setOnClickListener(this);
        }

        /* renamed from: a */
        public VideoAttentionRecommendAdapter m41945a() {
            return this.f27948v;
        }

        /* renamed from: a */
        void m41944a(int i, CommunityBean communityBean) {
            this.f27949w.setTag(Integer.valueOf(i));
            this.f27950x.setTag(Integer.valueOf(i));
            this.f27934h.setTag(Integer.valueOf(i));
            if (communityBean.isHasFavo()) {
                this.f27934h.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else {
                this.f27934h.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            this.f27937k.setTag(Integer.valueOf(i));
            this.f27931e.setTag(Integer.valueOf(i));
            this.f27939m.setTag(Integer.valueOf(i));
            this.f27938l.setTag(Integer.valueOf(i));
            this.f27940n.setTag(Integer.valueOf(i));
            this.f27941o.setTag(Integer.valueOf(i));
            this.f27943q.setTag(Integer.valueOf(i));
            this.f27951y.setTag(Integer.valueOf(i));
        }

        /* renamed from: b */
        public ImageView m41939b() {
            return this.f27945s;
        }

        /* renamed from: b */
        public void m41938b(int i, final CommunityBean communityBean) {
            if (communityBean != null) {
                if (!TextUtils.isEmpty(communityBean.getTopicName())) {
                    TextView textView = this.f27951y;
                    textView.setText("#" + communityBean.getTopicName());
                    this.f27951y.setVisibility(0);
                } else {
                    this.f27951y.setVisibility(8);
                }
                if (communityBean.getTagName() == null || communityBean.getTagName().size() <= 0) {
                    this.f27952z.setVisibility(8);
                } else {
                    CommunityLabelsAdapter communityLabelsAdapter = new CommunityLabelsAdapter(this.f27927a);
                    this.f27952z.setAdapter(communityLabelsAdapter);
                    this.f27952z.setLayoutManager(new LinearLayoutManager(this.f27927a, 0, false));
                    communityLabelsAdapter.m41900a(communityBean.getTagName());
                    communityLabelsAdapter.notifyDataSetChanged();
                    this.f27952z.setVisibility(0);
                }
                this.f27933g.setVisibility(0);
                CommunityHomeAdapter.this.m41973a(i, this.f27947u, this.f27946t, this.f27948v);
                if (communityBean.getType() != 4 || !communityBean.isShowGif()) {
                    C8930b.m41335b(this.f27933g, communityBean.getCover().get(0).toString(), C8930b.m41352a(10));
                } else {
                    C8930b.m41335b(this.f27933g, communityBean.getCover().get(0).toString(), C8930b.m41352a(10));
                    this.f27945s = this.f27933g;
                }
                this.f27925D.m35130b(communityBean);
                C8930b.m41342a(this.f27928b, communityBean.getIcon());
                this.f27929c.setText(Html.fromHtml(communityBean.getAliasName()));
                TextView textView2 = this.f27926E;
                textView2.setText(C10724x.m35986e(communityBean.getPlayCnt()) + "播放次数");
                TextView textView3 = this.f27930d;
                textView3.setText("发表于" + communityBean.getPublishTime());
                if (!TextUtils.isEmpty(communityBean.getTitle())) {
                    this.f27932f.setVisibility(0);
                    this.f27932f.setText(communityBean.getTitle());
                } else {
                    this.f27932f.setVisibility(8);
                }
                TextView textView4 = this.f27935i;
                textView4.setText(C10724x.m35986e(communityBean.getDisCnt()) + "");
                TextView textView5 = this.f27936j;
                textView5.setText(C10724x.m35986e(communityBean.getFavoCnt()) + "");
                this.f27944r.setText(communityBean.getMins());
                if (communityBean.isHasFavo()) {
                    this.f27934h.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                }
                if (communityBean.isHasAtten()) {
                    this.f27931e.setVisibility(8);
                    this.f27931e.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
                } else if (C10633an.m36595a().m36558l() != null && !C10633an.m36595a().m36558l().getMyInviteCode().equals(communityBean.getMyInviteCode())) {
                    this.f27931e.setVisibility(0);
                    this.f27931e.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
                }
                this.f27940n.setVisibility(0);
                if (communityBean.getOriginalMovid() > 0) {
                    this.f27940n.setText(C9025c.C9066f.C9068b.f29929d);
                } else {
                    this.f27940n.setText("提供番号");
                }
                if (communityBean.getType() == 4) {
                    this.f27941o.setVisibility(8);
                    this.f27942p.setVisibility(0);
                    this.f27942p.setText(this.f27927a.getResources().getString(C8607R.string.gif));
                    this.f27949w.setVisibility(0);
                    this.f27950x.setVisibility(0);
                    TextView textView6 = this.f27950x;
                    textView6.setText(C10724x.m35986e(communityBean.getDownCnt()) + "");
                } else {
                    this.f27941o.setVisibility(0);
                    this.f27942p.setVisibility(8);
                    this.f27949w.setVisibility(8);
                    this.f27950x.setVisibility(8);
                }
                this.f27933g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        CommunityDetailActivity.m37705a(BegNumberHolder.this.f27927a, communityBean);
                    }
                });
                this.f27928b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
                        if (!TextUtils.isEmpty(communityBean.getMyInviteCode())) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                            UserSpaceActivity.m38661a(BegNumberHolder.this.f27927a, communityBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29877g);
                        }
                    }
                });
                if (CommunityHomeAdapter.this.f27895q) {
                    this.f27943q.setVisibility(0);
                    this.f27931e.setVisibility(8);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommunityHomeAdapter.this.f27893o != null) {
                if (System.currentTimeMillis() - this.f27924C < 1000) {
                    this.f27924C = System.currentTimeMillis();
                    return;
                }
                this.f27924C = System.currentTimeMillis();
                try {
                    this.f27923B = ((Integer) view.getTag()).intValue();
                    CommunityBean communityBean = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27923B);
                    if (communityBean != null) {
                        if (view == this.f27934h || view == this.f27936j) {
                            if (C10537c.m36867b(this.f27927a) && !communityBean.isHasFavo()) {
                                this.f27934h.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                                TextView textView = this.f27936j;
                                textView.setText(C10724x.m35986e(communityBean.getFavoCnt() + 1) + "");
                                if (CommunityHomeAdapter.this.f27893o.size() > this.f27923B) {
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27923B)).setFavoCnt(communityBean.getFavoCnt() + 1);
                                    ((CommunityBean) CommunityHomeAdapter.this.f27893o.get(this.f27923B)).setHasFavo(true);
                                }
                                CommunityHomeAdapter.this.m41974a(communityBean.getId());
                            }
                        } else if (view == this.f27937k) {
                            CommunityDetailActivity.m37705a(this.f27927a, communityBean);
                        } else if (view == this.f27939m || view == this.f27938l || view == this.f27941o) {
                            CommunityDetailActivity.m37705a(this.f27927a, communityBean);
                        } else {
                            AttentionStateButton attentionStateButton = this.f27931e;
                            if (view == attentionStateButton) {
                                CommunityHomeAdapter.this.m41972a(this.f27927a, communityBean, attentionStateButton);
                            } else if (view == this.f27940n) {
                                if (communityBean.getOriginalMovid() != -1) {
                                    VideoPlayActivity.m37182a(this.f27927a, communityBean.getOriginalMovid());
                                    EventBus.getDefault().post(new GirlMovChangeEvent(communityBean.getId(), communityBean.getAddress()));
                                    return;
                                }
                                CommunityDetailActivity.m37705a(this.f27927a, communityBean);
                                new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        EventBus.getDefault().post(new ChangeSnoriInputStateEvent(true));
                                    }
                                }, 700L);
                            } else if (view == this.f27943q) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30000h, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                                C11133y.m34551a((Activity) this.f27927a, communityBean, this.f27923B, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.4
                                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                    public void refreshAction(Object obj) {
                                    }
                                });
                            } else if (view == this.f27949w || view == this.f27950x) {
                                if (communityBean.getType() == 4) {
                                    m41942a(communityBean, this.f27949w, this.f27950x, this.f27923B);
                                    C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, communityBean.getId() + C10724x.m35987d(communityBean.getTitle()));
                                }
                            } else if (view == this.f27951y) {
                                C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
                                TopicDetailsActivity.m37940a(this.f27927a, communityBean.getTopicId());
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* renamed from: a */
        private void m41942a(final CommunityBean communityBean, final ImageView imageView, final TextView textView, final int i) {
            C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(communityBean.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.5
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                    BegNumberHolder.this.m41940a(baseModel2.dataList, communityBean, imageView, textView, i, false);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41940a(ArrayList<GIfBean> arrayList, CommunityBean communityBean, ImageView imageView, TextView textView, int i, boolean z) {
            if (arrayList != null && arrayList.size() != 0) {
                m41941a(arrayList.get(0).getDownAddr(), communityBean, imageView, textView, i, z);
            }
        }

        /* renamed from: a */
        private void m41941a(String str, final CommunityBean communityBean, final ImageView imageView, final TextView textView, final int i, final boolean z) {
            new C10716t().m36087a(this.f27927a, str, communityBean.getTitle(), communityBean.getSize(), new AbstractC10715s() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.BegNumberHolder.6
                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36076a() {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36075a(int i2) {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36069a(String str2) {
                    CommunityBean communityBean2;
                    CommunityBean communityBean3;
                    C10650ay.m36467a(BegNumberHolder.this.f27927a.getString(C8607R.string.txt_pic_downloaded));
                    if (!z) {
                        TextView textView2 = textView;
                        textView2.setText(C10724x.m35986e(communityBean.getDownCnt() + 1) + "");
                        CommunityBean communityBean4 = communityBean;
                        communityBean4.setData((communityBean.getDownCnt() + 1) + "");
                        if (CommunityHomeAdapter.this.f27893o.size() > i && (communityBean2 = (CommunityBean) CommunityHomeAdapter.this.f27893o.get(i)) != null && (communityBean3 = communityBean) != null) {
                            communityBean2.setDownCnt(communityBean3.getDownCnt() + 1);
                        }
                    }
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: b */
                public void mo36068b() {
                    C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
                    imageView.setImageResource(C8607R.C8609drawable.icon_save_normal);
                }
            });
        }
    }

    /* loaded from: classes4.dex */
    public static class HotShortVideoViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        private TextView f28051a = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_title);

        /* renamed from: b */
        private CommunityHotShortVideoAdapter f28052b;

        public HotShortVideoViewHolder(final ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_community_hot_short_video, viewGroup, false));
            RecyclerView recyclerView = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.recycler_short_video);
            recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.HotShortVideoViewHolder.1

                /* renamed from: c */
                private final int f28055c;

                {
                    this.f28055c = viewGroup.getContext().getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
                }

                @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    rect.left = this.f28055c;
                    if (recyclerView2.getChildAdapterPosition(view) == recyclerView2.getAdapter().getItemCount() - 1) {
                        rect.right = this.f28055c;
                    }
                }
            });
            this.f28052b = new CommunityHotShortVideoAdapter(viewGroup.getContext().getResources().getDisplayMetrics().widthPixels / 4);
            recyclerView.setAdapter(this.f28052b);
            this.f28051a.setOnClickListener(View$OnClickListenerC8624xcd8afc7e.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m41922a(View view) {
            MainActivity.m39413b(view.getContext(), 100);
        }

        /* renamed from: a */
        public void m41921a(CommunityBean<List<ShortVideoBean>> communityBean, int i) {
            this.f28051a.setText(communityBean.getTitle());
            this.f28052b.m41906a(communityBean.getData());
        }
    }

    /* renamed from: a */
    public void m41967a(final CommunityBean communityBean, final DownloadMove downloadMove) {
        m41954d();
        final int id = communityBean.getId();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.6
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    C11084p.m34772a((Activity) CommunityHomeAdapter.this.f27892n, baseModel2.dataList.get(0), id, communityBean.getTitle(), communityBean.getType(), downloadMove.getVipPrice(), downloadMove.getOrignalPrice(), new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.6.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            CommunityHomeAdapter.this.m41957c(id);
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.6.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommunityHomeAdapter.this.m41951f();
                C10650ay.m36464b(baseModel2.msg, 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityHomeAdapter.this.m41951f();
            }
        });
    }

    /* renamed from: c */
    public void m41957c(int i) {
        m41954d();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.CommunityHomeAdapter.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                CommunityHomeAdapter.this.m41951f();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommunityHomeAdapter.this.m41951f();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityHomeAdapter.this.m41951f();
            }
        });
    }

    /* renamed from: d */
    public void m41954d() {
        m41950g();
        if (!this.f27891m.isShowing()) {
            try {
                this.f27891m.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public boolean m41952e() {
        m41950g();
        return this.f27891m.isShowing();
    }

    /* renamed from: f */
    public void m41951f() {
        m41950g();
        LoadingDialog loadingDialog = this.f27891m;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            try {
                this.f27891m.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    private void m41950g() {
        if (this.f27891m == null) {
            this.f27891m = new LoadingDialog(this.f27892n);
        }
    }

    /* renamed from: a */
    public boolean m41968a(CommunityBean communityBean) {
        C10624ag.m36660a("ZZZQQQ", "communityBean000000communityBean.getType()=" + communityBean.getType());
        if ((communityBean == null || communityBean.getType() != 8) && communityBean.getType() != 9) {
            return false;
        }
        C10624ag.m36660a("ZZZQQQ", "communityBean1111,communityBean.getType()=" + communityBean.getType());
        return true;
    }
}
