package com.niming.weipa.p274ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ScreenUtils;
import com.like.LikeButton;
import com.lili.dwalulu.R;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListListener;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.MyTextView;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.d */
/* loaded from: classes2.dex */
public class RecommendAdapter extends RecyclerView.AbstractC0805a<C5097a> {

    /* renamed from: a */
    OnCommentListListener f27785a;

    /* renamed from: b */
    private final int f27786b;

    /* renamed from: c */
    private Context f27787c;

    /* renamed from: d */
    private List<VideoInfo2> f27788d;

    /* renamed from: e */
    private final int f27789e = ScreenUtils.m26832a();

    public RecommendAdapter(Context context, List<VideoInfo2> list) {
        this.f27787c = context;
        this.f27788d = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f27786b = rect.height();
    }

    /* renamed from: a */
    public C5097a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5097a(LayoutInflater.from(this.f27787c).inflate(R.layout.view_room_item, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C5097a aVar, int i) {
        VideoInfo2 videoInfo2 = this.f27788d.get(i);
        if (videoInfo2.getUser() != null) {
            aVar.f27792F.setLooping(true);
            aVar.f27792F.m8051i();
            aVar.f27792F.getFullscreenButton().setVisibility(8);
            aVar.f27792F.setPlayTag(AbstractC4806a.f26844D);
            aVar.f27792F.setAutoFullWithSize(true);
            aVar.f27792F.setReleaseWhenLossAudio(true);
            aVar.f27792F.setShowFullAnimation(true);
            aVar.f27792F.setIsTouchWiget(false);
            aVar.f27792F.setNeedShowWifiTip(false);
            aVar.f27792F.setKeepScreenOn(true);
            aVar.f27792F.m8058a(videoInfo2.getCover(), R.drawable.icon_img_room2, this.f27789e, this.f27786b);
            aVar.f27793G.setText(videoInfo2.getTitle());
            ImageLoaderUtils.m9144e(this.f27787c, videoInfo2.getUser().getAvatar(), aVar.f27794H);
            aVar.f27800N.setVisibility(4);
            aVar.f27801O.setVisibility(8);
            TextView textView = aVar.f27799M;
            textView.setText("@" + videoInfo2.getUser().getNick());
            m7960a(videoInfo2.getCategory(), aVar);
            ImageLoaderUtils.m9144e(this.f27787c, videoInfo2.getUser().getAvatar(), aVar.f27794H);
        }
    }

    /* renamed from: a */
    private void m7960a(List<VideoInfo2.CategoryBean> list, C5097a aVar) {
        if (list != null && list.size() > 0) {
            int childCount = aVar.f27798L.getChildCount();
            for (int i = 0; i < list.size(); i++) {
                if (i < childCount) {
                    final VideoInfo2.CategoryBean categoryBean = list.get(i);
                    TextView textView = (TextView) aVar.f27798L.getChildAt(i);
                    textView.setVisibility(0);
                    textView.setText(list.get(i).getTitle());
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.d.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (RecommendAdapter.this.f27785a != null) {
                                RecommendAdapter.this.f27785a.mo7909a(categoryBean);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public void m7961a(OnCommentListListener cVar) {
        this.f27785a = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return this.f27788d.size();
    }

    /* compiled from: RecommendAdapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.d$a */
    /* loaded from: classes2.dex */
    public class C5097a extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        public SampleCoverVideo f27792F;

        /* renamed from: G */
        public TextView f27793G;

        /* renamed from: H */
        public CircleImageView f27794H;

        /* renamed from: I */
        public LikeButton f27795I;

        /* renamed from: J */
        public TextView f27796J;

        /* renamed from: K */
        public LinearLayout f27797K;

        /* renamed from: L */
        public LinearLayout f27798L;

        /* renamed from: M */
        public TextView f27799M;

        /* renamed from: N */
        public ImageView f27800N;

        /* renamed from: O */
        public LinearLayout f27801O;

        /* renamed from: P */
        public LinearLayout f27802P;

        /* renamed from: Q */
        public LinearLayout f27803Q;

        /* renamed from: R */
        public TextView f27804R;

        /* renamed from: S */
        public MyTextView f27805S;

        public C5097a(View view) {
            super(view);
            this.f27792F = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f27793G = (TextView) view.findViewById(R.id.titletv);
            this.f27794H = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f27795I = (LikeButton) view.findViewById(R.id.like_view);
            this.f27796J = (TextView) view.findViewById(R.id.tv_like_num);
            this.f27797K = (LinearLayout) view.findViewById(R.id.ll_share);
            this.f27798L = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.f27799M = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.f27800N = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.f27801O = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.f27803Q = (LinearLayout) view.findViewById(R.id.llToolContainer);
            this.f27802P = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.f27804R = (TextView) view.findViewById(R.id.tvVideoTips);
            this.f27805S = (MyTextView) view.findViewById(R.id.tvFishTimeDown);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull C5097a aVar) {
        super.onViewRecycled(aVar);
        if (aVar.f27794H != null) {
            GlideApp.m9644c(this.f27787c).m25347a((View) aVar.f27794H);
        }
        if (aVar.f27792F != null) {
            aVar.f27792F.mo4451a();
        }
    }
}
