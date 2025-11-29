package com.niming.weipa.p274ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.like.LikeButton;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.widget.TextDrawable;
import com.niming.weipa.model.ActivityModel;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListV2Listener;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.CoinsLabelLayout;
import com.niming.weipa.widget.MyTextView;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.f */
/* loaded from: classes2.dex */
public class RecommendV2Adapter extends RecyclerView.AbstractC0805a<C5137c> {

    /* renamed from: h */
    private static final int f27891h = 1;

    /* renamed from: i */
    private static final int f27892i = 2;

    /* renamed from: a */
    OnCommentListV2Listener f27893a;

    /* renamed from: b */
    private final int f27894b;

    /* renamed from: c */
    private Context f27895c;

    /* renamed from: d */
    private List<HomeData2> f27896d;

    /* renamed from: g */
    private ActivityModel f27899g;

    /* renamed from: f */
    private final String f27898f = ConfigUtil.m9667a().m9659d(AbstractC4806a.f26850f);

    /* renamed from: e */
    private final int f27897e = ScreenUtils.m26832a();

    public RecommendV2Adapter(Context context, List<HomeData2> list) {
        this.f27895c = context;
        this.f27896d = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f27894b = rect.height();
    }

    /* renamed from: a */
    public C5137c onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new C5136b(LayoutInflater.from(this.f27895c).inflate(R.layout.view_room_item, viewGroup, false));
        }
        return new C5135a(LayoutInflater.from(this.f27895c).inflate(R.layout.view_room_item_video_ad, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C5137c cVar, int i) {
        if (cVar instanceof C5136b) {
            m7876a((C5136b) cVar, this.f27896d.get(i), i);
        } else {
            m7877a((C5135a) cVar, this.f27896d.get(i), i);
        }
    }

    /* renamed from: a */
    private void m7877a(C5135a aVar, final HomeData2 homeData2, int i) {
        Ad2 ad = homeData2.getAd();
        if (ad.getType() == 1) {
            ImageLoaderUtils.m9148c(this.f27895c, ad.getCover(), aVar.f27907I);
        } else {
            String play = ad.getPlay();
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", ad.getId() + "");
            aVar.f27920R.setLooping(true);
            aVar.f27920R.m5088b(play, false, null, hashMap, "这是title");
            aVar.f27920R.getFullscreenButton().setVisibility(8);
            aVar.f27920R.setPlayTag(AbstractC4806a.f26844D);
            aVar.f27920R.setAutoFullWithSize(true);
            aVar.f27920R.setReleaseWhenLossAudio(true);
            aVar.f27920R.setShowFullAnimation(true);
            aVar.f27920R.setIsTouchWiget(false);
            aVar.f27920R.setNeedShowWifiTip(false);
            aVar.f27920R.setKeepScreenOn(true);
            aVar.f27920R.m8058a(ad.getCover(), R.drawable.icon_img_room2, this.f27897e, this.f27894b);
        }
        aVar.f27921S.setText(ad.getTitle());
        aVar.f27922T.setImageDrawable(TextDrawable.m9335a().mo9307c().mo9311f(ConvertUtils.m26031c(14.0f)).mo9316b().mo9314c(Color.argb(255, 235, 214, 11)).mo9312e(ConvertUtils.m26054a(0.0f)).mo9313d().mo9308b("广告", Color.argb(255, 60, 60, 72)));
        aVar.f27906H.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecommendV2Adapter.this.f27893a != null) {
                    RecommendV2Adapter.this.f27893a.mo7908a(homeData2);
                }
            }
        });
    }

    /* renamed from: a */
    private void m7876a(C5136b bVar, HomeData2 homeData2, int i) {
        VideoInfo2 video = homeData2.getVideo();
        bVar.f27920R.m8052h();
        bVar.f27920R.setLooping(homeData2.getAd() != null);
        if (homeData2.getAd() != null) {
            bVar.f27920R.setLooping(true);
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", video.getId() + "");
            bVar.f27920R.m5088b(video.getSmu(), false, null, hashMap, "");
        }
        bVar.f27920R.m8051i();
        bVar.f27920R.getFullscreenButton().setVisibility(8);
        bVar.f27920R.setPlayTag(AbstractC4806a.f26844D);
        bVar.f27920R.setAutoFullWithSize(true);
        bVar.f27920R.setReleaseWhenLossAudio(true);
        bVar.f27920R.setShowFullAnimation(true);
        bVar.f27920R.setIsTouchWiget(false);
        bVar.f27920R.setNeedShowWifiTip(false);
        bVar.f27920R.setKeepScreenOn(true);
        bVar.f27920R.m8059a(video.getCover(), R.drawable.icon_img_room2);
        bVar.f27921S.setText(video.getTitle());
        ImageLoaderUtils.m9144e(this.f27895c, video.getUser().getAvatar(), bVar.f27922T);
        TextView textView = bVar.f27912J;
        textView.setText("@" + video.getUser().getNick());
        ImageLoaderUtils.m9144e(this.f27895c, homeData2.getVideo().getUser().getAvatar(), bVar.f27922T);
        m7873a(homeData2.getVideo().getCategory(), bVar);
    }

    /* renamed from: a */
    private void m7873a(List<VideoInfo2.CategoryBean> list, C5136b bVar) {
        if (list.size() > 0) {
            int childCount = bVar.f27911I.getChildCount();
            for (int i = 0; i < list.size(); i++) {
                if (i < childCount) {
                    final VideoInfo2.CategoryBean categoryBean = list.get(i);
                    TextView textView = (TextView) bVar.f27911I.getChildAt(i);
                    textView.setVisibility(0);
                    textView.setText(list.get(i).getTitle());
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.f.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (RecommendV2Adapter.this.f27893a != null) {
                                RecommendV2Adapter.this.f27893a.mo7907a(categoryBean);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public void m7878a(OnCommentListV2Listener dVar) {
        this.f27893a = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return this.f27896d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        return this.f27896d.get(i).getType().equals("v") ? 1 : 2;
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.f$c */
    /* loaded from: classes2.dex */
    public class C5137c extends RecyclerView.AbstractC0832u {

        /* renamed from: R */
        public SampleCoverVideo f27920R;

        /* renamed from: S */
        public TextView f27921S;

        /* renamed from: T */
        public CircleImageView f27922T;

        /* renamed from: U */
        public LikeButton f27923U;

        /* renamed from: V */
        public TextView f27924V;

        /* renamed from: W */
        public LinearLayout f27925W;

        /* renamed from: X */
        public ImageView f27926X;

        /* renamed from: Y */
        public LinearLayout f27927Y;

        public C5137c(View view) {
            super(view);
            this.f27920R = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f27921S = (TextView) view.findViewById(R.id.titletv);
            this.f27922T = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f27923U = (LikeButton) view.findViewById(R.id.like_view);
            this.f27924V = (TextView) view.findViewById(R.id.tv_like_num);
            this.f27925W = (LinearLayout) view.findViewById(R.id.ll_share);
            this.f27926X = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.f27927Y = (LinearLayout) view.findViewById(R.id.llToolContainer);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.f$b */
    /* loaded from: classes2.dex */
    public class C5136b extends C5137c {

        /* renamed from: F */
        public FrameLayout f27908F;

        /* renamed from: G */
        public FrameLayout f27909G;

        /* renamed from: H */
        public TextView f27910H;

        /* renamed from: I */
        public LinearLayout f27911I;

        /* renamed from: J */
        public TextView f27912J;

        /* renamed from: K */
        public TextView f27913K;

        /* renamed from: L */
        public ImageView f27914L;

        /* renamed from: M */
        public LinearLayout f27915M;

        /* renamed from: N */
        public LinearLayout f27916N;

        /* renamed from: O */
        public CoinsLabelLayout f27917O;

        /* renamed from: P */
        public MyTextView f27918P;

        public C5136b(View view) {
            super(view);
            this.f27908F = (FrameLayout) view.findViewById(R.id.flActivityItem);
            this.f27910H = (TextView) view.findViewById(R.id.tvActivity);
            this.f27911I = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.f27912J = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.f27914L = (ImageView) view.findViewById(R.id.ivActivityItemIcon);
            this.f27915M = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.f27917O = (CoinsLabelLayout) view.findViewById(R.id.coinsLabelLayout);
            this.f27916N = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.f27913K = (TextView) view.findViewById(R.id.tvVideoTips);
            this.f27909G = (FrameLayout) view.findViewById(R.id.flLikeContainer);
            this.f27918P = (MyTextView) view.findViewById(R.id.tvFishTimeDown);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.f$a */
    /* loaded from: classes2.dex */
    public class C5135a extends C5137c {

        /* renamed from: F */
        public TextView f27904F;

        /* renamed from: H */
        private TextView f27906H;

        /* renamed from: I */
        private ImageView f27907I;

        public C5135a(View view) {
            super(view);
            this.f27906H = (TextView) view.findViewById(R.id.go_to_ad);
            this.f27904F = (TextView) view.findViewById(R.id.tv_ad_remark);
            this.f27907I = (ImageView) view.findViewById(R.id.ivAdImage);
        }
    }

    /* renamed from: a */
    public UserInfo m7880a() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull C5137c cVar) {
        super.onViewRecycled(cVar);
        LogUtils.m27671b("RecommendV2Adapter onViewRecycled");
        if (cVar.f27922T != null) {
            Activity activity = (Activity) this.f27895c;
            if (!ImageLoaderUtils.m9167a(activity)) {
                GlideApp.m9654a(activity).m25347a((View) cVar.f27922T);
            }
        }
        if (cVar.f27920R != null) {
            cVar.f27920R.mo4451a();
        }
    }
}
