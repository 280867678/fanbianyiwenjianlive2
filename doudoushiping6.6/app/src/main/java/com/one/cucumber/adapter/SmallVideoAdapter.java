package com.one.cucumber.adapter;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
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
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.GoodColumnEvent;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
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
import com.one.cucumber.widget.component.VideoTagView;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.net.dplus.C16398a;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SmallVideoAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public static final int f28295a = 4;

    /* renamed from: b */
    public static final int f28296b = 1;

    /* renamed from: c */
    public static final int f28297c = 2;

    /* renamed from: d */
    public static final int f28298d = 9;

    /* renamed from: e */
    public static final int f28299e = 31;

    /* renamed from: f */
    public Map<Integer, RecyclerView.ViewHolder> f28300f = new HashMap();

    /* renamed from: g */
    protected LoadingDialog f28301g;

    /* renamed from: h */
    private Context f28302h;

    /* renamed from: i */
    private ArrayList f28303i;

    /* renamed from: j */
    private AbstractC10556h f28304j;

    /* renamed from: k */
    private AbstractC10557i f28305k;

    /* renamed from: l */
    private AbstractC10556h f28306l;

    /* renamed from: m */
    private boolean f28307m;

    /* renamed from: n */
    private ArrayList<AttentionRecommendBean> f28308n;

    /* renamed from: o */
    private CustomVideoListPlayView f28309o;

    /* renamed from: a */
    public void m41761a(AbstractC10556h hVar, AbstractC10557i iVar, AbstractC10556h hVar2, boolean z) {
        this.f28304j = hVar;
        this.f28305k = iVar;
        this.f28306l = hVar2;
        this.f28307m = z;
        this.f28308n = new ArrayList<>();
    }

    public SmallVideoAdapter(Context context) {
        this.f28302h = context;
    }

    /* renamed from: a */
    public ArrayList m41766a() {
        return this.f28303i;
    }

    /* renamed from: a */
    public void m41760a(ArrayList<MovBean> arrayList) {
        this.f28303i = arrayList;
    }

    /* renamed from: b */
    public void m41757b(ArrayList<AttentionRecommendBean> arrayList) {
        this.f28308n.clear();
        this.f28308n.addAll(arrayList);
    }

    /* renamed from: b */
    public ArrayList<AttentionRecommendBean> m41759b() {
        return this.f28308n;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new RecyclerItemViewHolder(this.f28302h, LayoutInflater.from(this.f28302h).inflate(C8607R.C8611layout.item_small_video_layout, viewGroup, false));
        } else if (i == 31) {
            return new PicDEsHolder(this.f28302h, LayoutInflater.from(this.f28302h).inflate(C8607R.C8611layout.item_pic_des_layout, viewGroup, false));
        } else {
            return new ADViewHolder(this.f28302h, LayoutInflater.from(this.f28302h).inflate(C8607R.C8611layout.list_ad, viewGroup, false));
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof RecyclerItemViewHolder) {
            RecyclerItemViewHolder recyclerItemViewHolder = (RecyclerItemViewHolder) viewHolder;
            recyclerItemViewHolder.m41737a(this);
            recyclerItemViewHolder.m41736a(viewHolder, i, (MovBean) this.f28303i.get(i));
            recyclerItemViewHolder.m41740a(i, (MovBean) this.f28303i.get(i));
            this.f28300f.put(Integer.valueOf(i), viewHolder);
        } else if (viewHolder instanceof PicDEsHolder) {
            ((PicDEsHolder) viewHolder).m41744a(i, (MovBean) this.f28303i.get(i));
        } else {
            ((ADViewHolder) viewHolder).m41748a(i, (ADBean) this.f28303i.get(i));
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList arrayList = this.f28303i;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArrayList arrayList = this.f28303i;
        if (arrayList != null && (arrayList.get(i) instanceof MovBean) && ((MovBean) this.f28303i.get(i)).getType() == 1) {
            return 1;
        }
        ArrayList arrayList2 = this.f28303i;
        return (arrayList2 == null || !(arrayList2.get(i) instanceof MovBean) || ((MovBean) this.f28303i.get(i)).getType() != 31) ? 2 : 31;
    }

    /* loaded from: classes4.dex */
    public class RecyclerItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, ResponseObserver {

        /* renamed from: a */
        public static final String f28338a = "RecyclerItemViewHolder";

        /* renamed from: A */
        public VideoAttentionRecommendAdapter f28339A;

        /* renamed from: D */
        private int f28342D;

        /* renamed from: E */
        private MovBean f28343E;

        /* renamed from: b */
        protected Context f28344b;

        /* renamed from: g */
        RecyclerView.Adapter f28349g;

        /* renamed from: v */
        public long f28364v;

        /* renamed from: f */
        int f28348f = 0;

        /* renamed from: B */
        public CustomVideoListPlayView f28340B = (CustomVideoListPlayView) this.itemView.findViewById(C8607R.C8610id.custom_video_play_view);

        /* renamed from: z */
        public TextView f28368z = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_gif);

        /* renamed from: c */
        ImageView f28345c = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_video_player);

        /* renamed from: w */
        public RelativeLayout f28365w = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_attention_recommend);

        /* renamed from: d */
        public ImageView f28346d = (ImageView) this.itemView.findViewById(C8607R.C8610id.favor_image);

        /* renamed from: e */
        public View f28347e = this.itemView.findViewById(C8607R.C8610id.white_label);

        /* renamed from: l */
        public ImageView f28354l = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_download);

        /* renamed from: m */
        public ImageView f28355m = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_vip_mark);

        /* renamed from: x */
        public VideoTagView f28366x = (VideoTagView) this.itemView.findViewById(C8607R.C8610id.video_tag_view);

        /* renamed from: n */
        public ImageView f28356n = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_more);

        /* renamed from: h */
        public TextView f28350h = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_small_video_name);

        /* renamed from: i */
        public TextView f28351i = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_player_counts);

        /* renamed from: j */
        public TextView f28352j = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_small_video_duration);

        /* renamed from: k */
        LinearLayout f28353k = (LinearLayout) this.itemView.findViewById(C8607R.C8610id.ll_no_net);

        /* renamed from: o */
        public RelativeLayout f28357o = (RelativeLayout) this.itemView.findViewById(C8607R.C8610id.rl_upload_video);

        /* renamed from: p */
        public TextView f28358p = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_time);

        /* renamed from: q */
        public TextView f28359q = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_video_name);

        /* renamed from: r */
        public TextView f28360r = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_upload_username);

        /* renamed from: s */
        public ImageView f28361s = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_praise);

        /* renamed from: t */
        public CircleImageView f28362t = (CircleImageView) this.itemView.findViewById(C8607R.C8610id.img_avatar);

        /* renamed from: u */
        public ImageView f28363u = (ImageView) this.itemView.findViewById(C8607R.C8610id.img_avatar_click);

        /* renamed from: y */
        public RecyclerView f28367y = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_attention_list);

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleRequestCancel(Message message) {
            return false;
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleTokenTimeOut(Message message) {
            return true;
        }

        /* renamed from: a */
        public void m41737a(RecyclerView.Adapter adapter) {
            this.f28349g = adapter;
        }

        /* renamed from: a */
        public VideoAttentionRecommendAdapter m41742a() {
            return this.f28339A;
        }

        public RecyclerItemViewHolder(Context context, View view) {
            super(view);
            this.f28344b = null;
            this.f28344b = context;
            this.f28356n.setOnClickListener(this);
            this.f28346d.setOnClickListener(this);
            this.f28347e.setOnClickListener(this);
            this.f28354l.setOnClickListener(this);
            this.f28361s.setOnClickListener(this);
            this.f28363u.setOnClickListener(this);
        }

        /* renamed from: a */
        public void m41736a(RecyclerView.ViewHolder viewHolder, final int i, MovBean movBean) {
            if (movBean != null) {
                if (i != 0 || !SmallVideoAdapter.this.f28307m || SmallVideoAdapter.this.f28308n.size() <= 0) {
                    this.f28365w.setVisibility(8);
                } else {
                    this.f28365w.setVisibility(0);
                    VideoAttentionRecommendAdapter videoAttentionRecommendAdapter = this.f28339A;
                    if (videoAttentionRecommendAdapter == null) {
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f28344b);
                        linearLayoutManager.setOrientation(0);
                        this.f28367y.setLayoutManager(linearLayoutManager);
                        this.f28339A = new VideoAttentionRecommendAdapter(this.f28344b);
                        this.f28367y.setAdapter(this.f28339A);
                        this.f28339A.m41684a(new VideoAttentionRecommendAdapter.AbstractC8762b() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.1
                            @Override // com.one.cucumber.adapter.VideoAttentionRecommendAdapter.AbstractC8762b
                            /* renamed from: a */
                            public void mo41680a(AttentionRecommendBean attentionRecommendBean, int i2) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29994b, attentionRecommendBean.getMyInviteCode(), attentionRecommendBean.getName());
                                UserSpaceActivity.m38661a(RecyclerItemViewHolder.this.f28344b, attentionRecommendBean.getMyInviteCode(), C9025c.C9052b.C9055c.f29876f);
                            }
                        });
                        this.f28339A.m41681a(SmallVideoAdapter.this.f28308n);
                        this.f28339A.notifyDataSetChanged();
                    } else {
                        videoAttentionRecommendAdapter.m41681a(SmallVideoAdapter.this.f28308n);
                        this.f28339A.notifyDataSetChanged();
                    }
                }
                final MovBean movBean2 = (MovBean) SmallVideoAdapter.this.f28303i.get(i);
                String sb = new StringBuilder(movBean2.getMovName()).toString();
                viewHolder.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(movBean2.getVipFlag() == 1 ? 0 : 8);
                VideoTagView videoTagView = (VideoTagView) viewHolder.itemView.findViewById(C8607R.C8610id.video_tag_view);
                if (videoTagView != null) {
                    videoTagView.m34956a(movBean2);
                }
                viewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                viewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RecyclerItemViewHolder recyclerItemViewHolder = RecyclerItemViewHolder.this;
                        recyclerItemViewHolder.m41738a(recyclerItemViewHolder.f28344b, movBean2, i);
                    }
                });
                viewHolder.itemView.findViewById(C8607R.C8610id.img_video_player).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RecyclerItemViewHolder recyclerItemViewHolder = RecyclerItemViewHolder.this;
                        recyclerItemViewHolder.m41738a(recyclerItemViewHolder.f28344b, movBean2, i);
                    }
                });
                viewHolder.itemView.findViewById(C8607R.C8610id.tv_no_net).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RecyclerItemViewHolder recyclerItemViewHolder = RecyclerItemViewHolder.this;
                        recyclerItemViewHolder.m41738a(recyclerItemViewHolder.f28344b, movBean2, i);
                    }
                });
                TextView textView = this.f28352j;
                textView.setText(movBean2.getMins() + "");
                this.f28351i.setText(movBean2.getPlayCntStr());
                if (SmallVideoAdapter.this.f28307m) {
                    this.f28357o.setVisibility(0);
                    this.f28359q.setVisibility(0);
                    this.f28358p.setText(movBean2.getGmtCreate());
                    this.f28359q.setText(sb);
                    this.f28360r.setText(movBean2.getAliasName());
                    if (!TextUtils.isEmpty(movBean2.getIcon())) {
                        C8930b.m41342a(this.f28362t, movBean2.getIcon());
                    }
                    if (movBean2.getIsUped() == 1) {
                        this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_selected);
                    } else {
                        this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_normal);
                    }
                    this.f28350h.setText("");
                } else {
                    this.f28345c.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    TextView textView2 = this.f28350h;
                    textView2.setText(movBean2.getMovName() + "");
                    C8930b.m41333c(this.f28345c, movBean.getCover());
                }
                if (movBean.getIsLimit() == 1 || movBean.getIsHot() == 1 || movBean.getResourceType() == 3) {
                    this.f28354l.setVisibility(8);
                } else {
                    this.f28354l.setVisibility(0);
                }
                if (movBean.getResourceType() == 2) {
                    this.f28345c.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    viewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(8);
                    C8930b.m41333c(this.f28345c, m41733a(movBean2));
                    this.f28368z.setVisibility(0);
                    this.f28368z.setText(this.f28344b.getString(C8607R.string.tab_douyin));
                } else if (movBean.getResourceType() == 3) {
                    this.f28345c.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    this.f28368z.setVisibility(0);
                    this.f28368z.setText(this.f28344b.getString(C8607R.string.gif));
                    C8930b.m41333c(this.f28345c, movBean.getCover());
                }
                this.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                this.itemView.findViewById(C8607R.C8610id.tv_small_video_name).setVisibility(0);
                this.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                this.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                this.f28340B.getVideoPlayer().setVisibility(8);
                this.f28340B.m35496a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41738a(Context context, MovBean movBean, int i) {
            int resourceType = movBean.getResourceType();
            if (!(resourceType == 0 || resourceType == 1)) {
                if (resourceType == 2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(movBean.getCover());
                    CommunityDetailActivity.m37706a(context, movBean.getId(), movBean.getType(), arrayList);
                    return;
                } else if (resourceType != 3) {
                    return;
                }
            }
            RecyclerItemViewHolder recyclerItemViewHolder = (RecyclerItemViewHolder) SmallVideoAdapter.this.f28300f.get(Integer.valueOf(i));
            if (SmallVideoAdapter.this.f28307m) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29996d, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            } else {
                C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30033g, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            }
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.tv_small_video_name).setVisibility(8);
            recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(8);
            VideoTagView videoTagView = (VideoTagView) recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.video_tag_view);
            if (videoTagView != null) {
                videoTagView.setVisibility(8);
            }
            int i2 = i - 1;
            if (i2 >= 0 && SmallVideoAdapter.this.f28300f.get(Integer.valueOf(i2)) != null) {
                RecyclerItemViewHolder recyclerItemViewHolder2 = (RecyclerItemViewHolder) SmallVideoAdapter.this.f28300f.get(Integer.valueOf(i2));
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.tv_small_video_name).setVisibility(0);
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.rl_loading).setVisibility(8);
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                MovBean movBean2 = (MovBean) SmallVideoAdapter.this.f28303i.get(i2);
                if (movBean2 == null || movBean2.getVipFlag() != 1) {
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
                } else {
                    recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(0);
                }
                VideoTagView videoTagView2 = (VideoTagView) recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.video_tag_view);
                if (videoTagView2 != null) {
                    videoTagView2.m34956a(movBean2);
                    videoTagView2.setVisibility(0);
                }
                recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.ll_no_net).setVisibility(8);
                ((CustomVideoListPlayView) recyclerItemViewHolder2.itemView.findViewById(C8607R.C8610id.custom_video_play_view)).m35496a();
            }
            int i3 = i + 1;
            if (i3 < this.f28349g.getItemCount() && SmallVideoAdapter.this.f28300f.get(Integer.valueOf(i3)) != null) {
                RecyclerItemViewHolder recyclerItemViewHolder3 = (RecyclerItemViewHolder) SmallVideoAdapter.this.f28300f.get(Integer.valueOf(i3));
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.tv_small_video_name).setVisibility(0);
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_video_player).setVisibility(0);
                MovBean movBean3 = (MovBean) SmallVideoAdapter.this.f28303i.get(i3);
                if (movBean3 == null || movBean3.getVipFlag() != 1) {
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(8);
                } else {
                    recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.img_vip_mark).setVisibility(0);
                }
                VideoTagView videoTagView3 = (VideoTagView) recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.video_tag_view);
                if (videoTagView3 != null) {
                    videoTagView3.m34956a(movBean3);
                    videoTagView3.setVisibility(0);
                }
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.rl_loading).setVisibility(8);
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.tv_small_video_duration).setVisibility(0);
                recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.ll_no_net).setVisibility(8);
                ((CustomVideoListPlayView) recyclerItemViewHolder3.itemView.findViewById(C8607R.C8610id.custom_video_play_view)).m35496a();
            }
            if (!NetworkUtils.m60040b()) {
                C10650ay.m36467a(context.getResources().getString(C8607R.string.network_disconnnect));
                C11665e.m33025b();
                recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.ll_no_net).setVisibility(0);
                return;
            }
            this.f28340B.setVideoDate(context, movBean, i, SmallVideoAdapter.this.f28307m);
            this.f28340B.m35495a(i);
            SmallVideoAdapter.this.f28309o = this.f28340B;
        }

        /* renamed from: a */
        private String m41733a(MovBean movBean) {
            String _$1080p = movBean.getAddress().get_$1080P();
            if (!TextUtils.isEmpty(_$1080p)) {
                return _$1080p;
            }
            String _$720p = movBean.getAddress().get_$720P();
            if (!TextUtils.isEmpty(_$720p)) {
                return _$720p;
            }
            String _$480p = movBean.getAddress().get_$480P();
            if (!TextUtils.isEmpty(_$480p)) {
                return _$480p;
            }
            String _$360p = movBean.getAddress().get_$360P();
            if (!TextUtils.isEmpty(_$360p)) {
                return _$360p;
            }
            String _$240p = movBean.getAddress().get_$240P();
            return !TextUtils.isEmpty(_$240p) ? _$240p : movBean.getjCover();
        }

        /* renamed from: a */
        public void m41741a(int i) {
            CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29112H);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("movId", i);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            cucumberParams.setBodyContent(jSONObject.toString());
            cucumberParams.setAsJsonContent(true);
            cucumberParams.post(new CucumberCallback(this, 9));
        }

        /* renamed from: b */
        public void m41730b(int i) {
            C8940b.m41306a(C8915i.f29253cP, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41250a("type", (Object) 1).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.7
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    RecyclerItemViewHolder.this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_selected);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(Throwable th) {
                    super.onFail(th);
                    RecyclerItemViewHolder.this.f28361s.setClickable(true);
                    RecyclerItemViewHolder.this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_normal);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                }
            });
        }

        /* renamed from: c */
        public void m41729c(int i) {
            C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.8
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                    RecyclerItemViewHolder.this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(Throwable th) {
                    super.onFail(th);
                    RecyclerItemViewHolder.this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                }
            });
        }

        /* renamed from: a */
        void m41740a(int i, MovBean movBean) {
            int i2;
            this.f28346d.setTag(Integer.valueOf(i));
            if (movBean.getHasFavor()) {
                this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else {
                this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            }
            this.f28354l.setTag(Integer.valueOf(i));
            if (SmallVideoAdapter.this.f28307m) {
                i2 = movBean.getMovId();
            } else {
                i2 = movBean.getId();
            }
            if (C10712p.m36126a(i2)) {
                this.f28354l.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            } else {
                this.f28354l.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
            }
            this.f28361s.setTag(Integer.valueOf(i));
            this.f28347e.setTag(Integer.valueOf(i));
            this.f28356n.setTag(Integer.valueOf(i));
            this.f28363u.setTag(Integer.valueOf(i));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmallVideoAdapter.this.f28303i != null) {
                this.f28342D = ((Integer) view.getTag()).intValue();
                MovBean movBean = (MovBean) SmallVideoAdapter.this.f28303i.get(this.f28342D);
                if (SmallVideoAdapter.this.f28307m) {
                    this.f28348f = movBean.getMovId();
                } else {
                    this.f28348f = movBean.getId();
                }
                String cover = movBean.getCover();
                if (view == this.f28346d) {
                    if (C10537c.m36867b(this.f28344b)) {
                        this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                        if (SmallVideoAdapter.this.f28307m) {
                            C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29998f, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                        } else {
                            C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30031e, this.f28348f + C10724x.m35987d(movBean.getMovName()));
                        }
                        if (movBean.getResourceType() == 2) {
                            this.f28346d.setClickable(false);
                            m41729c(movBean.getId());
                            return;
                        }
                        C10537c.m36889a(this.f28348f, this);
                    }
                } else if (view == this.f28354l) {
                    this.f28343E = movBean;
                    if (movBean != null) {
                        if (movBean.getResourceType() == 2) {
                            C8932e.m41311a("发现", C9025c.C9066f.C9071e.f29943a, "保存GIF到相册");
                            m41739a(movBean.getId(), movBean.getMovName(), movBean.getSize());
                        } else if (!C10712p.m36126a(this.f28348f)) {
                            UserInfoBean l = C10633an.m36595a().m36558l();
                            if (l == null || l.getIsExpired() == 1) {
                                if (SmallVideoAdapter.this.f28307m) {
                                    C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29999g, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                                } else {
                                    C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30032f, this.f28348f + C10724x.m35987d(movBean.getMovName()));
                                }
                                C10537c.m36887a(this.f28348f, cover, this, 4);
                                return;
                            }
                            C11042g.m34867a((Activity) this.f28344b, new AbstractC10556h() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.9
                                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                public void refreshAction(Object obj) {
                                    C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                                    PromoteActivity.m38495a(RecyclerItemViewHolder.this.f28344b);
                                }
                            }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.10
                                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                                public void refreshAction(Object obj) {
                                    C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b);
                                    VipRechargeActivity.m38389a(RecyclerItemViewHolder.this.f28344b);
                                }
                            }, null, this.f28344b.getString(C8607R.string.null_remaining_download_times), this.f28344b.getString(C8607R.string.null_remaining_download_times_des), "推广获得VIP", this.f28344b.getString(C8607R.string.txt_purchase_vip), true);
                        }
                    }
                } else if (view == this.f28347e) {
                    C11665e.m33025b();
                    int resourceType = movBean.getResourceType();
                    if (!(resourceType == 0 || resourceType == 1)) {
                        if (resourceType == 2) {
                            UserInfoBean l2 = C10633an.m36595a().m36558l();
                            if (!TextUtils.isEmpty(l2.getAliasName())) {
                                l2.getAliasName();
                            } else if (!TextUtils.isEmpty(l2.getName())) {
                                l2.getName();
                            } else {
                                C10724x.m35991b(l2.getPhone());
                            }
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(movBean.getCover());
                            CommunityDetailActivity.m37706a(this.f28344b, movBean.getId(), movBean.getType(), arrayList);
                            return;
                        } else if (resourceType != 3) {
                            if (resourceType == 44) {
                                ArrayList arrayList2 = new ArrayList();
                                MyVideoBean myVideoBean = new MyVideoBean();
                                if (movBean != null) {
                                    myVideoBean.setUploadIcon(movBean.getIcon());
                                    myVideoBean.setUploadInviteCode(movBean.getInviteCode());
                                    myVideoBean.setUploadName(movBean.getAliasName());
                                    myVideoBean.setState(1);
                                    myVideoBean.setAddress(movBean.getAddress());
                                    myVideoBean.setMovName(movBean.getMovName());
                                    myVideoBean.setCover(movBean.getCover());
                                    myVideoBean.setFavorCnt(movBean.getFavorCnt());
                                    myVideoBean.setHasFavor(movBean.getHasFavor());
                                    myVideoBean.setCommentCnt(movBean.getCommentCnt());
                                    myVideoBean.setMovDesc(movBean.getMovDesc());
                                    myVideoBean.setMovId(movBean.getMovId());
                                    myVideoBean.setTag(movBean.getTag());
                                    C10624ag.m36660a("PAPATTT", "movBean.getMovId()=" + movBean.getMovId());
                                    arrayList2.add(myVideoBean);
                                    Context context = this.f28344b;
                                    ShortVideoSecondLevelActivity.m37396a(context, movBean.getInviteCode() + "", arrayList2, 0, false, 1, myVideoBean);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    Intent intent = new Intent(this.f28344b, VideoPlayActivity.class);
                    intent.setFlags(131072);
                    Bundle bundle = new Bundle();
                    bundle.putInt("movid", movBean.getId());
                    bundle.putString(WonderfulAreaDetailActivity.f35707c, movBean.getCover());
                    bundle.putString("movieName", movBean.getMovName());
                    bundle.putParcelable("movUrl", movBean.getAddress());
                    intent.setClass(this.f28344b, VideoPlayActivity.class);
                    intent.putExtras(bundle);
                    C3607a.m59721a(intent);
                    EventBus.getDefault().post(new GirlMovChangeEvent(movBean.getId(), movBean.getAddress()));
                } else if (view == this.f28356n) {
                    if (System.currentTimeMillis() - this.f28364v < 1000) {
                        this.f28364v = System.currentTimeMillis();
                        return;
                    }
                    this.f28364v = System.currentTimeMillis();
                    C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30000h, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                    C11133y.m34551a((Activity) this.f28344b, null, this.f28342D, new AbstractC10556h() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.11
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    });
                } else if (view == this.f28361s) {
                    if (movBean.getIsUped() != 1) {
                        if (C10537c.m36867b(this.f28344b)) {
                            if (movBean.getResourceType() == 2) {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29997e, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                                this.f28361s.setClickable(false);
                                m41730b(movBean.getId());
                            } else {
                                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f29997e, this.f28348f + C10724x.m35987d(movBean.getMovName()));
                                m41741a(this.f28348f);
                            }
                        }
                        this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_selected);
                    }
                } else if (view == this.f28363u) {
                    C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30001i, this.f28348f + C10724x.m35987d(movBean.getMovName()));
                    UserSpaceActivity.m38661a(this.f28344b, movBean.getInviteCode(), C9025c.C9052b.C9055c.f29877g);
                }
            }
        }

        /* renamed from: a */
        private void m41739a(int i, final String str, final long j) {
            C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(i)).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.2
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                    RecyclerItemViewHolder.this.m41731a(baseModel2.dataList, str, j);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    SmallVideoAdapter.this.m41752e();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m41731a(ArrayList<GIfBean> arrayList, String str, long j) {
            if (arrayList != null && arrayList.size() != 0) {
                m41732a(arrayList.get(0).getDownAddr(), str, j);
            }
        }

        /* renamed from: a */
        private void m41732a(String str, String str2, long j) {
            new C10716t().m36087a(this.f28344b, str, str2, j, new AbstractC10715s() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.RecyclerItemViewHolder.3
                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36076a() {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36075a(int i) {
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: a */
                public void mo36069a(String str3) {
                    C10650ay.m36467a(RecyclerItemViewHolder.this.f28344b.getString(C8607R.string.txt_pic_downloaded));
                    GoodColumnEvent goodColumnEvent = new GoodColumnEvent();
                    goodColumnEvent.type = 2;
                    EventBus.getDefault().post(goodColumnEvent);
                }

                @Override // com.one.cucumber.utils.AbstractC10715s
                /* renamed from: b */
                public void mo36068b() {
                    C10650ay.m36467a(C9025c.C9102z.C9105c.f30094k);
                }
            });
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public void handleResponse(Message message) {
            BaseModel baseModel = (BaseModel) message.obj;
            int i = message.what;
            if (i == 3) {
                MovBean movBean = (MovBean) SmallVideoAdapter.this.f28303i.get(this.f28342D);
                this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            } else if (i != 4) {
                if (i == 7) {
                    this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_selected);
                }
            } else if (baseModel.code == 0) {
                ArrayList arrayList = (ArrayList) baseModel.obj;
                if (((DownloadMove) arrayList.get(0)).getState() == 1) {
                    this.f28354l.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                    ((DownloadMove) arrayList.get(0)).getMovAddress();
                    MovBean movBean2 = (MovBean) SmallVideoAdapter.this.f28303i.get(this.f28342D);
                    C9989d.m38529a().m38525a(movBean2.getMovName(), movBean2.getId(), ((DownloadMove) arrayList.get(0)).getDownId(), movBean2.getCover(), ((DownloadMove) arrayList.get(0)).getMovSize(), ((DownloadMove) arrayList.get(0)).getMovAddress(), ((DownloadMove) arrayList.get(0)).getEncryKey(), movBean2.getVipFlag(), movBean2.getMovPackageId(), movBean2.getMins());
                    return;
                }
                SmallVideoAdapter.this.m41762a(this.f28343E, (DownloadMove) arrayList.get(0));
            } else {
                C10650ay.m36467a(baseModel.msg);
            }
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleResponseError(Message message) {
            int i = message.what;
            if (i == 3) {
                this.f28346d.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            } else if (i == 4) {
                C10650ay.m36464b(((BaseModel) message.obj).msg, 1);
                return false;
            } else if (i == 7) {
                this.f28361s.setImageResource(C8607R.C8609drawable.video_up_icon_normal);
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class ADViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f28317a = (ImageView) this.itemView.findViewById(C8607R.C8610id.video_ad);

        /* renamed from: b */
        public ImageView f28318b = (ImageView) this.itemView.findViewById(C8607R.C8610id.share_image);

        /* renamed from: c */
        public Button f28319c = (Button) this.itemView.findViewById(C8607R.C8610id.know_detail);

        /* renamed from: d */
        public TextView f28320d = (TextView) this.itemView.findViewById(C8607R.C8610id.play_name);

        /* renamed from: e */
        Context f28321e;

        /* renamed from: g */
        private int f28323g;

        public ADViewHolder(Context context, View view) {
            super(view);
            this.f28321e = context;
        }

        /* renamed from: a */
        public void m41748a(int i, ADBean aDBean) {
            this.f28323g = i;
            this.f28320d.setText(aDBean.getAdName());
            C8930b.m41336b(this.f28317a, aDBean.getThumbnail());
            m41749a();
        }

        /* renamed from: a */
        public void m41749a() {
            this.f28317a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.ADViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ADViewHolder aDViewHolder = ADViewHolder.this;
                    aDViewHolder.m41746a((ADBean) SmallVideoAdapter.this.f28303i.get(ADViewHolder.this.f28323g));
                }
            });
            this.f28319c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.ADViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ADViewHolder aDViewHolder = ADViewHolder.this;
                    aDViewHolder.m41746a((ADBean) SmallVideoAdapter.this.f28303i.get(ADViewHolder.this.f28323g));
                }
            });
            this.f28318b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.ADViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10537c.m36884a(ADViewHolder.this.f28321e);
                }
            });
        }

        /* renamed from: a */
        public void m41746a(ADBean aDBean) {
            C10606a.m36735a(this.f28321e, aDBean);
        }
    }

    /* loaded from: classes4.dex */
    public class PicDEsHolder extends RecyclerView.ViewHolder {

        /* renamed from: e */
        Context f28331e;

        /* renamed from: h */
        private int f28334h;

        /* renamed from: f */
        public RecyclerView f28332f = (RecyclerView) this.itemView.findViewById(C8607R.C8610id.rv_pic_list);

        /* renamed from: a */
        public ImageView f28327a = (ImageView) this.itemView.findViewById(C8607R.C8610id.video_ad);

        /* renamed from: b */
        public ImageView f28328b = (ImageView) this.itemView.findViewById(C8607R.C8610id.share_image);

        /* renamed from: c */
        public Button f28329c = (Button) this.itemView.findViewById(C8607R.C8610id.know_detail);

        /* renamed from: d */
        public TextView f28330d = (TextView) this.itemView.findViewById(C8607R.C8610id.play_name);

        public PicDEsHolder(Context context, View view) {
            super(view);
            this.f28331e = context;
        }

        /* renamed from: a */
        public void m41744a(int i, MovBean movBean) {
            this.f28334h = i;
        }

        /* renamed from: a */
        public void m41745a() {
            this.f28327a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.PicDEsHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f28329c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.PicDEsHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            this.f28328b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.PicDEsHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10537c.m36884a(PicDEsHolder.this.f28331e);
                }
            });
        }

        /* renamed from: a */
        public void m41743a(String str) {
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
    }

    /* renamed from: a */
    public void m41762a(final MovBean movBean, final DownloadMove downloadMove) {
        final int i;
        m41756c();
        if (this.f28307m) {
            i = movBean.getMovId();
        } else {
            i = movBean.getId();
        }
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    C11084p.m34772a((Activity) SmallVideoAdapter.this.f28302h, baseModel2.dataList.get(0), i, movBean.getMovName(), movBean.getResourceType(), downloadMove.getVipPrice(), downloadMove.getOrignalPrice(), new AbstractC10556h() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.1.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                            SmallVideoAdapter.this.m41765a(i);
                        }
                    }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.1.2
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj) {
                        }
                    }, true);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                SmallVideoAdapter.this.m41752e();
                C10650ay.m36464b(baseModel2.msg, 1);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SmallVideoAdapter.this.m41752e();
            }
        });
    }

    /* renamed from: a */
    public void m41765a(int i) {
        m41756c();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.SmallVideoAdapter.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                SmallVideoAdapter.this.m41752e();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                SmallVideoAdapter.this.m41752e();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SmallVideoAdapter.this.m41752e();
            }
        });
    }

    /* renamed from: c */
    public void m41756c() {
        m41750g();
        if (!this.f28301g.isShowing()) {
            try {
                this.f28301g.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public boolean m41754d() {
        m41750g();
        return this.f28301g.isShowing();
    }

    /* renamed from: e */
    public void m41752e() {
        m41750g();
        LoadingDialog loadingDialog = this.f28301g;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            try {
                this.f28301g.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    private void m41750g() {
        if (this.f28301g == null) {
            this.f28301g = new LoadingDialog(this.f28302h);
        }
    }

    /* renamed from: f */
    public void m41751f() {
        CustomVideoListPlayView customVideoListPlayView = this.f28309o;
        if (customVideoListPlayView != null) {
            customVideoListPlayView.m35466d();
        }
    }
}
