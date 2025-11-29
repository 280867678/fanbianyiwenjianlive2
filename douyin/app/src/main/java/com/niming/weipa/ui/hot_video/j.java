package com.niming.weipa.ui.hot_video;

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
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.t;
import com.blankj.utilcode.util.v0;
import com.like.LikeButton;
import com.niming.framework.basedb.h;
import com.niming.weipa.model.ActivityModel;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.CoinsLabelLayout;
import com.niming.weipa.widget.MyTextView;
import com.niming.weipa.widget.ResizableImageView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: RecommendV2Adapter.java */
/* loaded from: classes2.dex */
public class j extends RecyclerView.Adapter<e> {
    private static final int h = 1;
    private static final int i = 2;

    /* renamed from: a  reason: collision with root package name */
    private final int f8862a;

    /* renamed from: b  reason: collision with root package name */
    private Context f8863b;

    /* renamed from: c  reason: collision with root package name */
    private List<HomeData2> f8864c;
    private ActivityModel f;
    com.niming.weipa.ui.hot_video.dialog_fragment.d g;
    private final String e = h.a().c(com.niming.weipa.b.a.f);

    /* renamed from: d  reason: collision with root package name */
    private final int f8865d = v0.f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Adapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        final /* synthetic */ HomeData2 o0;

        a(HomeData2 homeData2) {
            this.o0 = homeData2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.niming.weipa.ui.hot_video.dialog_fragment.d dVar = j.this.g;
            if (dVar != null) {
                dVar.a(this.o0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Adapter.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        final /* synthetic */ VideoInfo2.CategoryBean o0;

        b(VideoInfo2.CategoryBean categoryBean) {
            this.o0 = categoryBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.niming.weipa.ui.hot_video.dialog_fragment.d dVar = j.this.g;
            if (dVar != null) {
                dVar.a(this.o0);
            }
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* loaded from: classes2.dex */
    public class c extends e {
        private TextView j;
        public TextView k;
        private ResizableImageView l;

        public c(View view) {
            super(view);
            this.j = (TextView) view.findViewById(R.id.go_to_ad);
            this.k = (TextView) view.findViewById(R.id.tv_ad_remark);
            this.l = (ResizableImageView) view.findViewById(R.id.ivAdImage);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* loaded from: classes2.dex */
    public class d extends e {
        public FrameLayout j;
        public FrameLayout k;
        public TextView l;
        public LinearLayout m;
        public TextView n;
        public TextView o;
        public ImageView p;
        public LinearLayout q;
        public LinearLayout r;
        public CoinsLabelLayout s;
        public MyTextView t;

        public d(View view) {
            super(view);
            this.j = (FrameLayout) view.findViewById(R.id.flActivityItem);
            this.l = (TextView) view.findViewById(R.id.tvActivity);
            this.m = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.n = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.p = (ImageView) view.findViewById(R.id.ivActivityItemIcon);
            this.q = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.s = (CoinsLabelLayout) view.findViewById(R.id.coinsLabelLayout);
            this.r = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.o = (TextView) view.findViewById(R.id.tvVideoTips);
            this.k = (FrameLayout) view.findViewById(R.id.flLikeContainer);
            this.t = (MyTextView) view.findViewById(R.id.tvTimeDown);
        }
    }

    /* compiled from: RecommendV2Adapter.java */
    /* loaded from: classes2.dex */
    public class e extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        public SampleCoverVideo f8866a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f8867b;

        /* renamed from: c  reason: collision with root package name */
        public CircleImageView f8868c;

        /* renamed from: d  reason: collision with root package name */
        public LikeButton f8869d;
        public TextView e;
        public LinearLayout f;
        public ImageView g;
        public LinearLayout h;

        public e(View view) {
            super(view);
            this.f8866a = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f8867b = (TextView) view.findViewById(R.id.titletv);
            this.f8868c = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f8869d = (LikeButton) view.findViewById(R.id.like_view);
            this.e = (TextView) view.findViewById(R.id.tv_like_num);
            this.f = (LinearLayout) view.findViewById(R.id.ll_share);
            this.g = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.h = (LinearLayout) view.findViewById(R.id.llToolContainer);
        }
    }

    public j(Context context, List<HomeData2> list) {
        this.f8863b = context;
        this.f8864c = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f8862a = rect.height();
    }

    /* renamed from: a */
    public void onBindViewHolder(e eVar, int i2) {
        if (eVar instanceof d) {
            a((d) eVar, this.f8864c.get(i2), i2);
        } else {
            a((c) eVar, this.f8864c.get(i2), i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f8864c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return this.f8864c.get(i2).getType().equals("v") ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public e onCreateViewHolder(ViewGroup viewGroup, int i2) {
        if (i2 == 1) {
            return new d(LayoutInflater.from(this.f8863b).inflate(R.layout.view_room_item, viewGroup, false));
        }
        return new c(LayoutInflater.from(this.f8863b).inflate(R.layout.view_room_item_video_ad, viewGroup, false));
    }

    private void a(c cVar, HomeData2 homeData2, int i2) {
        Ad2 ad = homeData2.getAd();
        if (ad.getType() == 1) {
            com.niming.framework.image.a.c(this.f8863b).a(ad.getCover()).a((ImageView) cVar.l);
            cVar.l.setVisibility(0);
            cVar.f8866a.setVisibility(8);
            cVar.f8866a.getGSYVideoManager().pause();
            cVar.f8866a.a("", false, (File) null, (Map<String, String>) null, "这是title");
        } else {
            cVar.f8866a.setVisibility(0);
            String play = ad.getPlay();
            cVar.l.setVisibility(8);
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", ad.getId() + "");
            cVar.f8866a.setLooping(true);
            cVar.f8866a.a(play, false, (File) null, (Map<String, String>) hashMap, "这是title");
            cVar.f8866a.getFullscreenButton().setVisibility(8);
            cVar.f8866a.setPlayTag(com.niming.weipa.b.a.E);
            cVar.f8866a.setAutoFullWithSize(true);
            cVar.f8866a.setReleaseWhenLossAudio(true);
            cVar.f8866a.setShowFullAnimation(true);
            cVar.f8866a.setIsTouchWiget(false);
            cVar.f8866a.setNeedShowWifiTip(false);
            cVar.f8866a.setKeepScreenOn(true);
            cVar.f8866a.a(ad.getCover(), R.drawable.icon_img_room2, this.f8865d, this.f8862a);
        }
        cVar.f8867b.setText(ad.getTitle());
        cVar.f8868c.setImageDrawable(com.niming.framework.widget.c.a().f().d(t.d(14.0f)).b().f(Color.argb(255, 235, 214, 11)).a(t.a(0.0f)).a().b("广告", Color.argb(255, 60, 60, 72)));
        cVar.j.setOnClickListener(new a(homeData2));
    }

    private void a(d dVar, HomeData2 homeData2, int i2) {
        VideoInfo2 video = homeData2.getVideo();
        dVar.f8866a.setVisibility(0);
        dVar.f8866a.R0();
        dVar.f8866a.setLooping(homeData2.getAd() != null);
        if (homeData2.getAd() != null) {
            dVar.f8866a.setLooping(true);
            HashMap hashMap = new HashMap();
            hashMap.put("Video-id", video.getId() + "");
            dVar.f8866a.a(video.getSmu(), false, (File) null, (Map<String, String>) hashMap, "");
        }
        dVar.f8866a.S0();
        dVar.f8866a.getFullscreenButton().setVisibility(8);
        dVar.f8866a.setPlayTag(com.niming.weipa.b.a.E);
        dVar.f8866a.setAutoFullWithSize(true);
        dVar.f8866a.setReleaseWhenLossAudio(true);
        dVar.f8866a.setShowFullAnimation(true);
        dVar.f8866a.setIsTouchWiget(false);
        dVar.f8866a.setNeedShowWifiTip(false);
        dVar.f8866a.setKeepScreenOn(true);
        dVar.f8866a.a(video.getCover(), R.drawable.icon_img_room2);
        dVar.f8867b.setText(video.getTitle());
        com.niming.weipa.c.a.a(this.f8863b, video.getUser().getAvatar(), dVar.f8868c);
        TextView textView = dVar.n;
        textView.setText("@" + video.getUser().getNick());
        com.niming.weipa.c.a.a(this.f8863b, homeData2.getVideo().getUser().getAvatar(), dVar.f8868c);
        a(homeData2.getVideo().getCategory(), dVar);
    }

    private void a(List<VideoInfo2.CategoryBean> list, d dVar) {
        if (list.size() > 0) {
            int childCount = dVar.m.getChildCount();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (i2 < childCount) {
                    TextView textView = (TextView) dVar.m.getChildAt(i2);
                    textView.setVisibility(0);
                    textView.setText(list.get(i2).getTitle());
                    textView.setOnClickListener(new b(list.get(i2)));
                }
            }
        }
    }

    public void a(com.niming.weipa.ui.hot_video.dialog_fragment.d dVar) {
        this.g = dVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull e eVar) {
        super.onViewRecycled(eVar);
        LogUtils.b("RecommendV2Adapter onViewRecycled");
        if (eVar.f8868c != null) {
            Activity activity = (Activity) this.f8863b;
            if (!com.niming.weipa.c.a.a(activity)) {
                com.niming.framework.image.a.a(activity).a((View) eVar.f8868c);
            }
        }
        SampleCoverVideo sampleCoverVideo = eVar.f8866a;
        if (sampleCoverVideo != null) {
            sampleCoverVideo.I();
        }
    }
}
