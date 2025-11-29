package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.TimeUtils;
import com.flyco.roundview.RoundTextView;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4334R;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\u001fH\u0016J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001fH\u0016J\b\u0010(\u001a\u00020\u001fH\u0016J\b\u0010)\u001a\u00020\u001fH\u0002J\u000e\u0010*\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001c\u0010-\u001a\u00020\u001f2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u000202R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00063"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "Landroid/widget/FrameLayout;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttr", "()Landroid/util/AttributeSet;", "isEdit", "", "ivPlay", "Landroid/widget/ImageView;", "ivPoster", "movieCanClick", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "rlBottomContainer", "Landroid/widget/RelativeLayout;", "tvDuration", "Lcom/flyco/roundview/RoundTextView;", "tvPlayCount", "Landroid/widget/TextView;", "videoView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityVideoView;", "getVideoView", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityVideoView;", "setVideoView", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityVideoView;)V", "addPlayerView", "", "bindData", "model", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "buyComplete", PlayRecord.FLOW_TAG_COMPLETE, "position", "", "finishPlay", "fullScreen", "resetPlay", "setEdit", "setMovieClick", "setOperationListener", "startPlay", "list", "", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "title", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView */
/* loaded from: classes11.dex */
public final class CommunityMovieItemView extends FrameLayout implements UpPlayerControl {
    private HashMap _$_findViewCache;
    @Nullable
    private final AttributeSet attr;
    private boolean isEdit;
    private ImageView ivPlay;
    private ImageView ivPoster;
    private boolean movieCanClick;
    private VideoOperationListener operationListener;
    private RelativeLayout rlBottomContainer;
    private RoundTextView tvDuration;
    private TextView tvPlayCount;
    @NotNull
    private CommunityVideoView videoView;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void buyComplete() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityMovieItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attr = attributeSet;
        this.movieCanClick = true;
        int dip2px = ArmsUtils.dip2px(context, 1.0f);
        int dip2px2 = ArmsUtils.dip2px(context, 3.0f);
        int dip2px3 = ArmsUtils.dip2px(context, 8.0f);
        int dip2px4 = ArmsUtils.dip2px(context, 32.0f);
        this.ivPoster = new ImageView(context);
        addView(this.ivPoster, new FrameLayout.LayoutParams(-1, -1));
        this.ivPlay = new ImageView(context);
        this.ivPlay.setImageResource(C4334R.mipmap.home_lv_ic_play);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.ivPlay, layoutParams);
        this.rlBottomContainer = new RelativeLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, dip2px4);
        layoutParams2.gravity = 80;
        this.rlBottomContainer.setGravity(16);
        this.rlBottomContainer.setBackground(ContextCompat.getDrawable(context, C4334R.C4338drawable.poster_sharp_bottom));
        this.rlBottomContainer.setPadding(dip2px3, 0, dip2px3, 0);
        addView(this.rlBottomContainer, layoutParams2);
        this.tvPlayCount = new TextView(context);
        TextViewCompat.setTextAppearance(this.tvPlayCount, C4334R.C4342style.text_white_10_regular);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.tvPlayCount.setSingleLine();
        this.rlBottomContainer.addView(this.tvPlayCount, layoutParams3);
        this.tvDuration = new RoundTextView(context);
        TextViewCompat.setTextAppearance(this.tvDuration, C4334R.C4342style.text_white_10_regular);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11, -1);
        this.tvDuration.setPadding(dip2px2, dip2px, dip2px2, dip2px);
        RoundViewDelegate delegate = this.tvDuration.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "tvDuration.delegate");
        delegate.setBackgroundColor(ContextCompat.getColor(context, C4334R.C4337color.black_transparent_40));
        RoundViewDelegate delegate2 = this.tvDuration.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate2, "tvDuration.delegate");
        delegate2.setCornerRadius(dip2px);
        this.rlBottomContainer.addView(this.tvDuration, layoutParams4);
        this.videoView = new CommunityVideoView(context, null, 2, null);
        this.videoView.setPlayerControl(this);
        this.videoView.setVisibility(8);
        addView(this.videoView, new FrameLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ CommunityMovieItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final AttributeSet getAttr() {
        return this.attr;
    }

    @NotNull
    public final CommunityVideoView getVideoView() {
        return this.videoView;
    }

    public final void setVideoView(@NotNull CommunityVideoView communityVideoView) {
        Intrinsics.checkNotNullParameter(communityVideoView, "<set-?>");
        this.videoView = communityVideoView;
    }

    public final void bindData(@NotNull final PageResponse model) {
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = this.tvPlayCount;
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        Integer videoPayNum = model.getVideoPayNum();
        int i = 0;
        textView.setText(rankDataHelper.checkPlayCount(videoPayNum != null ? videoPayNum.intValue() : 0));
        Integer duration = model.getDuration();
        RoundTextView roundTextView = this.tvDuration;
        if (duration != null) {
            i = duration.intValue() * 1000;
        }
        roundTextView.setText(TimeUtils.stringForTime(i));
        ImageView imageView = this.ivPoster;
        if (imageView != null) {
            HImageConfig hImageConfig = new HImageConfig(imageView.getContext());
            String coverImg = model.getCoverImg();
            if (coverImg == null) {
                coverImg = "";
            }
            hImageConfig.loadImg(imageView, coverImg);
        }
        this.ivPlay.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView$bindData$$inlined$let$lambda$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoOperationListener videoOperationListener;
                VideoOperationListener videoOperationListener2;
                boolean z;
                boolean z2;
                videoOperationListener = CommunityMovieItemView.this.operationListener;
                if (videoOperationListener == null) {
                    z = CommunityMovieItemView.this.movieCanClick;
                    if (z) {
                        z2 = CommunityMovieItemView.this.isEdit;
                        if (z2) {
                            if (model.isApplyMovie()) {
                                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), -1);
                                return;
                            } else {
                                StartActivityUtils.startCommunityDetail(model.getId(), null);
                                return;
                            }
                        } else if (model.isApplyMovie()) {
                            StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), -1);
                            return;
                        } else {
                            StartActivityUtils.startCommunityDetail(model.getId(), model);
                            return;
                        }
                    }
                }
                videoOperationListener2 = CommunityMovieItemView.this.operationListener;
                if (videoOperationListener2 != null) {
                    int postsMsgType = model.getPostsMsgType();
                    if (postsMsgType == 3) {
                        Integer vodId = model.getVodId();
                        StartActivityUtils.playerActivity(vodId != null ? vodId.intValue() : 0, false, 0, 10);
                    } else if (postsMsgType != 4) {
                        videoOperationListener2.onPlay();
                    } else {
                        Integer vodId2 = model.getVodId();
                        StartActivityUtils.openLVideoPlayerActivity(vodId2 != null ? vodId2.intValue() : 0, 0);
                    }
                }
            }
        });
        this.ivPoster.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView$bindData$$inlined$let$lambda$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                VideoOperationListener videoOperationListener;
                boolean z;
                boolean z2;
                videoOperationListener = CommunityMovieItemView.this.operationListener;
                if (videoOperationListener == null) {
                    z = CommunityMovieItemView.this.movieCanClick;
                    if (z) {
                        z2 = CommunityMovieItemView.this.isEdit;
                        if (z2) {
                            if (model.isApplyMovie()) {
                                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), -1);
                            } else {
                                StartActivityUtils.startCommunityDetail(model.getId(), null);
                            }
                        } else if (model.isApplyMovie()) {
                            StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), -1);
                        } else {
                            StartActivityUtils.startCommunityDetail(model.getId(), model);
                        }
                    }
                }
            }
        });
    }

    public final void startPlay(@NotNull List<? extends ResourceEntity> list, @NotNull String title) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(title, "title");
        CommunityVideoView communityVideoView = this.videoView;
        communityVideoView.setVisibility(0);
        communityVideoView.setResourceAndPlay(list, title);
    }

    public final void addPlayerView() {
        addView(this.videoView);
    }

    public final void setOperationListener(@NotNull VideoOperationListener operationListener) {
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        this.operationListener = operationListener;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void fullScreen() {
        CommunityVideoView communityVideoView = this.videoView;
        VideoOperationListener videoOperationListener = this.operationListener;
        if (videoOperationListener != null) {
            videoOperationListener.onFullScreen(communityVideoView);
        }
        ImageView imageView = this.videoView.imgClingTV;
        Intrinsics.checkNotNullExpressionValue(imageView, "videoView.imgClingTV");
        imageView.setVisibility(8);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void finishPlay() {
        CommunityVideoView communityVideoView = this.videoView;
        if (Intrinsics.areEqual(communityVideoView.getParent(), this)) {
            communityVideoView.release();
            communityVideoView.setVisibility(8);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void complete(long j) {
        resetPlay();
        VideoOperationListener videoOperationListener = this.operationListener;
        if (videoOperationListener != null) {
            videoOperationListener.onClosePlay(1, j);
        }
    }

    private final void resetPlay() {
        CommunityVideoView communityVideoView = this.videoView;
        if (Intrinsics.areEqual(communityVideoView.getParent(), this)) {
            communityVideoView.setVisibility(8);
        }
    }

    public final void setMovieClick(boolean z) {
        this.movieCanClick = z;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }
}
