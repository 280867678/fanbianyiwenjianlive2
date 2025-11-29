package com.niming.weipa.p298ui.hot_video;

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
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.widget.TextDrawable;
import com.niming.weipa.model.ActivityModel;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.hot_video.dialog_fragment.OnCommentListV2Listener;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.CoinsLabelLayout;
import com.niming.weipa.widget.MyTextView;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.j */
/* loaded from: classes2.dex */
public class RecommendV2Adapter extends RecyclerView.Adapter<C5896c> {

    /* renamed from: h */
    private static final int f30902h = 1;

    /* renamed from: i */
    private static final int f30903i = 2;

    /* renamed from: a */
    OnCommentListV2Listener f30904a;

    /* renamed from: b */
    private final int f30905b;

    /* renamed from: c */
    private Context f30906c;

    /* renamed from: d */
    private List<HomeData2> f30907d;

    /* renamed from: g */
    private ActivityModel f30910g;

    /* renamed from: f */
    private final String f30909f = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29088f);

    /* renamed from: e */
    private final int f30908e = ScreenUtils.m30387a();

    public RecommendV2Adapter(Context context, List<HomeData2> list) {
        this.f30906c = context;
        this.f30907d = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f30905b = rect.height();
    }

    /* renamed from: a */
    public C5896c onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new C5895b(LayoutInflater.from(this.f30906c).inflate(R.layout.view_room_item, viewGroup, false));
        }
        return new C5894a(LayoutInflater.from(this.f30906c).inflate(R.layout.view_room_item_video_ad, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C5896c cVar, int i) {
        if (cVar instanceof C5895b) {
            m8878a((C5895b) cVar, this.f30907d.get(i), i);
        } else {
            m8879a((C5894a) cVar, this.f30907d.get(i), i);
        }
    }

    /* renamed from: a */
    private void m8879a(C5894a aVar, final HomeData2 homeData2, int i) {
        Ad2 ad = homeData2.getAd();
        if (ad.getType() == 1) {
            GlideApp.m12024c(this.f30906c).mo11805b(ad.getCover()).m28499a((ImageView) aVar.f30918d);
            aVar.f30918d.setVisibility(0);
            aVar.f30931m.setVisibility(8);
            aVar.f30931m.getGSYVideoManager().mo4958v();
            aVar.f30931m.m5003b("", false, null, null, "这是title");
        } else {
            aVar.f30931m.setVisibility(0);
            String play = ad.getPlay();
            aVar.f30918d.setVisibility(8);
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", ad.getId() + "");
            aVar.f30931m.setLooping(true);
            aVar.f30931m.m5003b(play, false, null, hashMap, "这是title");
            aVar.f30931m.getFullscreenButton().setVisibility(8);
            aVar.f30931m.setPlayTag(AbstractC5211a.f29080E);
            aVar.f30931m.setAutoFullWithSize(true);
            aVar.f30931m.setReleaseWhenLossAudio(true);
            aVar.f30931m.setShowFullAnimation(true);
            aVar.f30931m.setIsTouchWiget(false);
            aVar.f30931m.setNeedShowWifiTip(false);
            aVar.f30931m.setKeepScreenOn(true);
            aVar.f30931m.m9179a(ad.getCover(), R.drawable.icon_img_room2, this.f30908e, this.f30905b);
        }
        aVar.f30932n.setText(ad.getTitle());
        aVar.f30933o.setImageDrawable(TextDrawable.m11715a().mo11687c().mo11691f(ConvertUtils.m29057c(14.0f)).mo11696b().mo11694c(Color.argb(255, 235, 214, 11)).mo11692e(ConvertUtils.m29091a(0.0f)).mo11693d().mo11688b("广告", Color.argb(255, 60, 60, 72)));
        aVar.f30917c.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.j.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecommendV2Adapter.this.f30904a != null) {
                    RecommendV2Adapter.this.f30904a.mo8912a(homeData2);
                }
            }
        });
    }

    /* renamed from: a */
    private void m8878a(C5895b bVar, HomeData2 homeData2, int i) {
        VideoInfo2 video = homeData2.getVideo();
        bVar.f30931m.setVisibility(0);
        bVar.f30931m.m9186S_();
        bVar.f30931m.setLooping(homeData2.getAd() != null);
        if (homeData2.getAd() != null) {
            bVar.f30931m.setLooping(true);
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", video.getId() + "");
            bVar.f30931m.m5003b(video.getSmu(), false, null, hashMap, "");
        }
        bVar.f30931m.m9185T_();
        bVar.f30931m.getFullscreenButton().setVisibility(8);
        bVar.f30931m.setPlayTag(AbstractC5211a.f29080E);
        bVar.f30931m.setAutoFullWithSize(true);
        bVar.f30931m.setReleaseWhenLossAudio(true);
        bVar.f30931m.setShowFullAnimation(true);
        bVar.f30931m.setIsTouchWiget(false);
        bVar.f30931m.setNeedShowWifiTip(false);
        bVar.f30931m.setKeepScreenOn(true);
        bVar.f30931m.m9180a(video.getCover(), R.drawable.icon_img_room2);
        bVar.f30932n.setText(video.getTitle());
        ImageLoaderUtils.m11498f(this.f30906c, video.getUser().getAvatar(), bVar.f30933o);
        TextView textView = bVar.f30923e;
        textView.setText("@" + video.getUser().getNick());
        ImageLoaderUtils.m11498f(this.f30906c, homeData2.getVideo().getUser().getAvatar(), bVar.f30933o);
        m8875a(homeData2.getVideo().getCategory(), bVar);
    }

    /* renamed from: a */
    private void m8875a(List<VideoInfo2.CategoryBean> list, C5895b bVar) {
        if (list.size() > 0) {
            int childCount = bVar.f30922d.getChildCount();
            for (int i = 0; i < list.size(); i++) {
                if (i < childCount) {
                    final VideoInfo2.CategoryBean categoryBean = list.get(i);
                    TextView textView = (TextView) bVar.f30922d.getChildAt(i);
                    textView.setVisibility(0);
                    textView.setText(list.get(i).getTitle());
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.j.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (RecommendV2Adapter.this.f30904a != null) {
                                RecommendV2Adapter.this.f30904a.mo8911a(categoryBean);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public void m8880a(OnCommentListV2Listener dVar) {
        this.f30904a = dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f30907d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f30907d.get(i).getType().equals("v") ? 1 : 2;
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.j$c */
    /* loaded from: classes2.dex */
    public class C5896c extends RecyclerView.AbstractC0959t {

        /* renamed from: m */
        public SampleCoverVideo f30931m;

        /* renamed from: n */
        public TextView f30932n;

        /* renamed from: o */
        public CircleImageView f30933o;

        /* renamed from: p */
        public LikeButton f30934p;

        /* renamed from: q */
        public TextView f30935q;

        /* renamed from: r */
        public LinearLayout f30936r;

        /* renamed from: s */
        public ImageView f30937s;

        /* renamed from: t */
        public LinearLayout f30938t;

        public C5896c(View view) {
            super(view);
            this.f30931m = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f30932n = (TextView) view.findViewById(R.id.titletv);
            this.f30933o = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f30934p = (LikeButton) view.findViewById(R.id.like_view);
            this.f30935q = (TextView) view.findViewById(R.id.tv_like_num);
            this.f30936r = (LinearLayout) view.findViewById(R.id.ll_share);
            this.f30937s = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.f30938t = (LinearLayout) view.findViewById(R.id.llToolContainer);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.j$b */
    /* loaded from: classes2.dex */
    public class C5895b extends C5896c {

        /* renamed from: a */
        public FrameLayout f30919a;

        /* renamed from: b */
        public FrameLayout f30920b;

        /* renamed from: c */
        public TextView f30921c;

        /* renamed from: d */
        public LinearLayout f30922d;

        /* renamed from: e */
        public TextView f30923e;

        /* renamed from: f */
        public TextView f30924f;

        /* renamed from: g */
        public ImageView f30925g;

        /* renamed from: h */
        public LinearLayout f30926h;

        /* renamed from: i */
        public LinearLayout f30927i;

        /* renamed from: j */
        public CoinsLabelLayout f30928j;

        /* renamed from: k */
        public MyTextView f30929k;

        public C5895b(View view) {
            super(view);
            this.f30919a = (FrameLayout) view.findViewById(R.id.flActivityItem);
            this.f30921c = (TextView) view.findViewById(R.id.tvActivity);
            this.f30922d = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.f30923e = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.f30925g = (ImageView) view.findViewById(R.id.ivActivityItemIcon);
            this.f30926h = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.f30928j = (CoinsLabelLayout) view.findViewById(R.id.coinsLabelLayout);
            this.f30927i = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.f30924f = (TextView) view.findViewById(R.id.tvVideoTips);
            this.f30920b = (FrameLayout) view.findViewById(R.id.flLikeContainer);
            this.f30929k = (MyTextView) view.findViewById(R.id.tvTimeDown);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.j$a */
    /* loaded from: classes2.dex */
    public class C5894a extends C5896c {

        /* renamed from: a */
        public TextView f30915a;

        /* renamed from: c */
        private TextView f30917c;

        /* renamed from: d */
        private ResizableImageView f30918d;

        public C5894a(View view) {
            super(view);
            this.f30917c = (TextView) view.findViewById(R.id.go_to_ad);
            this.f30915a = (TextView) view.findViewById(R.id.tv_ad_remark);
            this.f30918d = (ResizableImageView) view.findViewById(R.id.ivAdImage);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull C5896c cVar) {
        super.onViewRecycled(cVar);
        LogUtils.m31413b("RecommendV2Adapter onViewRecycled");
        if (cVar.f30933o != null) {
            Activity activity = (Activity) this.f30906c;
            if (!ImageLoaderUtils.m11524a(activity)) {
                GlideApp.m12034a(activity).m28480a((View) cVar.f30933o);
            }
        }
        if (cVar.f30931m != null) {
            cVar.f30931m.mo5033a();
        }
    }
}
