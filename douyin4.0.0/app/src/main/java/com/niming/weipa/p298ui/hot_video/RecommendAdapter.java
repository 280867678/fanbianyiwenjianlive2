package com.niming.weipa.p298ui.hot_video;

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
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.hot_video.dialog_fragment.OnCommentListListener;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.MyTextView;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.h */
/* loaded from: classes2.dex */
public class RecommendAdapter extends RecyclerView.Adapter<C5878a> {

    /* renamed from: a */
    OnCommentListListener f30856a;

    /* renamed from: b */
    private final int f30857b;

    /* renamed from: c */
    private Context f30858c;

    /* renamed from: d */
    private List<VideoInfo2> f30859d;

    /* renamed from: e */
    private final int f30860e = ScreenUtils.m30387a();

    public RecommendAdapter(Context context, List<VideoInfo2> list) {
        this.f30858c = context;
        this.f30859d = list;
        View findViewById = ((Activity) context).getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        this.f30857b = rect.height();
    }

    /* renamed from: a */
    public C5878a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5878a(LayoutInflater.from(this.f30858c).inflate(R.layout.view_room_item, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C5878a aVar, int i) {
        VideoInfo2 videoInfo2 = this.f30859d.get(i);
        if (videoInfo2.getUser() != null) {
            aVar.f30863a.setLooping(true);
            aVar.f30863a.m9185T_();
            aVar.f30863a.getFullscreenButton().setVisibility(8);
            aVar.f30863a.setPlayTag(AbstractC5211a.f29080E);
            aVar.f30863a.setAutoFullWithSize(true);
            aVar.f30863a.setReleaseWhenLossAudio(true);
            aVar.f30863a.setShowFullAnimation(true);
            aVar.f30863a.setIsTouchWiget(false);
            aVar.f30863a.setNeedShowWifiTip(false);
            aVar.f30863a.setKeepScreenOn(true);
            aVar.f30863a.m9179a(videoInfo2.getCover(), R.drawable.icon_img_room2, this.f30860e, this.f30857b);
            aVar.f30864b.setText(videoInfo2.getTitle());
            ImageLoaderUtils.m11498f(this.f30858c, videoInfo2.getUser().getAvatar(), aVar.f30865c);
            aVar.f30871i.setVisibility(4);
            aVar.f30872j.setVisibility(8);
            TextView textView = aVar.f30870h;
            textView.setText("@" + videoInfo2.getUser().getNick());
            m8905a(videoInfo2.getCategory(), aVar);
            ImageLoaderUtils.m11498f(this.f30858c, videoInfo2.getUser().getAvatar(), aVar.f30865c);
        }
    }

    /* renamed from: a */
    private void m8905a(List<VideoInfo2.CategoryBean> list, C5878a aVar) {
        if (list != null && list.size() > 0) {
            int childCount = aVar.f30869g.getChildCount();
            for (int i = 0; i < list.size(); i++) {
                if (i < childCount) {
                    final VideoInfo2.CategoryBean categoryBean = list.get(i);
                    TextView textView = (TextView) aVar.f30869g.getChildAt(i);
                    textView.setVisibility(0);
                    textView.setText(list.get(i).getTitle());
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.h.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (RecommendAdapter.this.f30856a != null) {
                                RecommendAdapter.this.f30856a.m9001a(categoryBean);
                            }
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public void m8908a(OnCommentListListener cVar) {
        this.f30856a = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f30859d.size();
    }

    /* compiled from: RecommendAdapter.java */
    /* renamed from: com.niming.weipa.ui.hot_video.h$a */
    /* loaded from: classes2.dex */
    public class C5878a extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        public SampleCoverVideo f30863a;

        /* renamed from: b */
        public TextView f30864b;

        /* renamed from: c */
        public CircleImageView f30865c;

        /* renamed from: d */
        public LikeButton f30866d;

        /* renamed from: e */
        public TextView f30867e;

        /* renamed from: f */
        public LinearLayout f30868f;

        /* renamed from: g */
        public LinearLayout f30869g;

        /* renamed from: h */
        public TextView f30870h;

        /* renamed from: i */
        public ImageView f30871i;

        /* renamed from: j */
        public LinearLayout f30872j;

        /* renamed from: k */
        public LinearLayout f30873k;

        /* renamed from: l */
        public LinearLayout f30874l;

        /* renamed from: m */
        public TextView f30875m;

        /* renamed from: n */
        public MyTextView f30876n;

        public C5878a(View view) {
            super(view);
            this.f30863a = (SampleCoverVideo) view.findViewById(R.id.detailVideoPlayer);
            this.f30864b = (TextView) view.findViewById(R.id.titletv);
            this.f30865c = (CircleImageView) view.findViewById(R.id.iv_avatar);
            this.f30866d = (LikeButton) view.findViewById(R.id.like_view);
            this.f30867e = (TextView) view.findViewById(R.id.tv_like_num);
            this.f30868f = (LinearLayout) view.findViewById(R.id.ll_share);
            this.f30869g = (LinearLayout) view.findViewById(R.id.llVideoLabelContainer);
            this.f30870h = (TextView) view.findViewById(R.id.tvVideoUserName2);
            this.f30871i = (ImageView) view.findViewById(R.id.ivQuickAttention);
            this.f30872j = (LinearLayout) view.findViewById(R.id.llActivityItemContainer);
            this.f30874l = (LinearLayout) view.findViewById(R.id.llToolContainer);
            this.f30873k = (LinearLayout) view.findViewById(R.id.llUserNameContainer);
            this.f30875m = (TextView) view.findViewById(R.id.tvVideoTips);
            this.f30876n = (MyTextView) view.findViewById(R.id.tvTimeDown);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull C5878a aVar) {
        super.onViewRecycled(aVar);
        if (aVar.f30865c != null) {
            GlideApp.m12024c(this.f30858c).m28480a((View) aVar.f30865c);
        }
        if (aVar.f30863a != null) {
            aVar.f30863a.mo5033a();
        }
    }
}
