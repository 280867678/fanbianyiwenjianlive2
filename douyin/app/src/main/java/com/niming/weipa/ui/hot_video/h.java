package com.niming.weipa.ui.hot_video;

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
import com.blankj.utilcode.util.v0;
import com.like.LikeButton;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.dialog_fragment.c;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.MyTextView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* compiled from: RecommendAdapter.java */
/* loaded from: classes2.dex */
public class h extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final int f8838a;

    /* renamed from: b  reason: collision with root package name */
    private Context f8839b;

    /* renamed from: c  reason: collision with root package name */
    private List<VideoInfo2> f8840c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8841d = v0.f();
    c e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        final /* synthetic */ VideoInfo2.CategoryBean o0;

        a(VideoInfo2.CategoryBean categoryBean) {
            this.o0 = categoryBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = h.this.e;
            if (cVar != null) {
                cVar.a(this.o0);
            }
        }
    }

    /* compiled from: RecommendAdapter.java */
    /* loaded from: classes2.dex */
    public class b extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        public SampleCoverVideo f8842a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f8843b;

        /* renamed from: c  reason: collision with root package name */
        public CircleImageView f8844c;

        /* renamed from: d  reason: collision with root package name */
        public LikeButton f8845d;
        public TextView e;
        public LinearLayout f;
        public LinearLayout g;
        public TextView h;
        public ImageView i;
        public LinearLayout j;
        public LinearLayout k;
        public LinearLayout l;
        public TextView m;
        public MyTextView n;

        public b(View view) {
            super(view);
            this.f8842a = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f8843b = (TextView) view.findViewById(R.id.titletv);
            this.f8844c = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f8845d = (LikeButton) view.findViewById(R.id.like_view);
            this.e = (TextView) view.findViewById(R.id.tv_like_num);
            this.f = (LinearLayout) view.findViewById(R.id.ll_share);
            this.g = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.h = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.i = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.j = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.l = (LinearLayout) view.findViewById(R.id.llToolContainer);
            this.k = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.m = (TextView) view.findViewById(R.id.tvVideoTips);
            this.n = (MyTextView) view.findViewById(R.id.tvTimeDown);
        }
    }

    public h(Context context, List<VideoInfo2> list) {
        this.f8839b = context;
        this.f8840c = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f8838a = rect.height();
    }

    /* renamed from: a */
    public void onBindViewHolder(b bVar, int i) {
        VideoInfo2 videoInfo2 = this.f8840c.get(i);
        if (videoInfo2.getUser() != null) {
            bVar.f8842a.setLooping(true);
            bVar.f8842a.S0();
            bVar.f8842a.getFullscreenButton().setVisibility(8);
            bVar.f8842a.setPlayTag(com.niming.weipa.b.a.E);
            bVar.f8842a.setAutoFullWithSize(true);
            bVar.f8842a.setReleaseWhenLossAudio(true);
            bVar.f8842a.setShowFullAnimation(true);
            bVar.f8842a.setIsTouchWiget(false);
            bVar.f8842a.setNeedShowWifiTip(false);
            bVar.f8842a.setKeepScreenOn(true);
            bVar.f8842a.a(videoInfo2.getCover(), R.drawable.icon_img_room2, this.f8841d, this.f8838a);
            bVar.f8843b.setText(videoInfo2.getTitle());
            com.niming.weipa.c.a.a(this.f8839b, videoInfo2.getUser().getAvatar(), bVar.f8844c);
            bVar.i.setVisibility(4);
            bVar.j.setVisibility(8);
            TextView textView = bVar.h;
            textView.setText("@" + videoInfo2.getUser().getNick());
            a(videoInfo2.getCategory(), bVar);
            com.niming.weipa.c.a.a(this.f8839b, videoInfo2.getUser().getAvatar(), bVar.f8844c);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f8840c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(this.f8839b).inflate(R.layout.view_room_item, viewGroup, false));
    }

    private void a(List<VideoInfo2.CategoryBean> list, b bVar) {
        if (list != null && list.size() > 0) {
            int childCount = bVar.g.getChildCount();
            for (int i = 0; i < list.size(); i++) {
                if (i < childCount) {
                    TextView textView = (TextView) bVar.g.getChildAt(i);
                    textView.setVisibility(0);
                    textView.setText(list.get(i).getTitle());
                    textView.setOnClickListener(new a(list.get(i)));
                }
            }
        }
    }

    public void a(c cVar) {
        this.e = cVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull b bVar) {
        super.onViewRecycled(bVar);
        if (bVar.f8844c != null) {
            com.niming.framework.image.a.c(this.f8839b).a((View) bVar.f8844c);
        }
        SampleCoverVideo sampleCoverVideo = bVar.f8842a;
        if (sampleCoverVideo != null) {
            sampleCoverVideo.I();
        }
    }
}
