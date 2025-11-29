package com.seven.movie.user.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.EditingSkillp;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-J\b\u0010.\u001a\u00020*H\u0016J\u0010\u0010/\u001a\u00020*2\u0006\u0010\u001a\u001a\u000200H\u0016J\u0006\u00101\u001a\u00020*J\b\u00102\u001a\u00020*H\u0016J\b\u00103\u001a\u00020*H\u0016J\u0006\u00104\u001a\u00020*J\b\u00105\u001a\u00020*H\u0002J\u000e\u00106\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020\u001bH\u0002J\u000e\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020;R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006<"}, m104d2 = {"Lcom/seven/movie/user/widget/SkillVideoView;", "Landroid/widget/RelativeLayout;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttr", "()Landroid/util/AttributeSet;", "ivLearn", "Landroid/widget/ImageView;", "ivPlay", "getIvPlay", "()Landroid/widget/ImageView;", "setIvPlay", "(Landroid/widget/ImageView;)V", "ivPoster", "llContainer", "Landroid/widget/LinearLayout;", "getLlContainer", "()Landroid/widget/LinearLayout;", "setLlContainer", "(Landroid/widget/LinearLayout;)V", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "tvLearn", "Landroid/widget/TextView;", "tvTitle", "videoView", "Lcom/seven/movie/user/widget/SkillPlayerVideoView;", "getVideoView", "()Lcom/seven/movie/user/widget/SkillPlayerVideoView;", "setVideoView", "(Lcom/seven/movie/user/widget/SkillPlayerVideoView;)V", "addPlayerView", "", "bindData", "model", "Lcom/seven/movie/user/mvp/model/entity/rep/EditingSkillp;", "buyComplete", PlayRecord.FLOW_TAG_COMPLETE, "", "doPlay", "finishPlay", "fullScreen", "initData", "resetPlay", "setOperationListener", "setType", "type", "startPlay", "url", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class SkillVideoView extends RelativeLayout implements UpPlayerControl {
    private HashMap _$_findViewCache;
    @Nullable
    private final AttributeSet attr;
    private ImageView ivLearn;
    @NotNull
    private ImageView ivPlay;
    private ImageView ivPoster;
    @NotNull
    private LinearLayout llContainer;
    private VideoOperationListener operationListener;
    private int position;
    private TextView tvLearn;
    private TextView tvTitle;
    @NotNull
    private SkillPlayerVideoView videoView;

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
    public SkillVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attr = attributeSet;
        int dip2px = ArmsUtils.dip2px(context, 12.0f);
        int dip2px2 = ArmsUtils.dip2px(context, 8.0f);
        int dip2px3 = ArmsUtils.dip2px(context, 4.0f);
        int dip2px4 = ArmsUtils.dip2px(context, 32.0f);
        int dip2px5 = ArmsUtils.dip2px(context, 112.0f);
        int dip2px6 = ArmsUtils.dip2px(context, 36.0f);
        this.ivPoster = new ImageView(context);
        addView(this.ivPoster, new RelativeLayout.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setImageResource(C5753R.C5757drawable.video_up_poster_cover);
        addView(imageView, layoutParams);
        this.tvTitle = new TextView(context);
        TextView textView = this.tvTitle;
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(dip2px, dip2px2, dip2px, 0);
        TextViewCompat.setTextAppearance(textView, C5753R.C5762style.text_white_16_bold_shadow);
        addView(this.tvTitle, new RelativeLayout.LayoutParams(-1, -2));
        this.llContainer = new LinearLayout(context);
        LinearLayout linearLayout = this.llContainer;
        linearLayout.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dip2px5, dip2px6);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(C5753R.C5757drawable.bg_skill_learn);
        layoutParams2.addRule(13, -1);
        addView(this.llContainer, layoutParams2);
        this.ivPlay = new ImageView(context);
        ImageView imageView2 = this.ivPlay;
        imageView2.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dip2px4, dip2px4);
        layoutParams3.addRule(13, -1);
        imageView2.setImageResource(C4053R.mipmap.home_lv_ic_play);
        imageView2.setVisibility(8);
        addView(this.ivPlay, layoutParams3);
        this.videoView = new SkillPlayerVideoView(context, null, 2, null);
        SkillPlayerVideoView skillPlayerVideoView = this.videoView;
        skillPlayerVideoView.setPlayerControl(this);
        skillPlayerVideoView.setVisibility(8);
        addView(this.videoView, new RelativeLayout.LayoutParams(-1, -1));
        this.tvLearn = new TextView(context);
        TextView textView2 = this.tvLearn;
        TextViewCompat.setTextAppearance(textView2, C5753R.C5762style.text_white_14_regular);
        textView2.setText("立即学习");
        textView2.setPadding(0, 0, dip2px3, 0);
        this.llContainer.addView(textView2);
        this.ivLearn = new ImageView(context);
        ImageView imageView3 = this.ivLearn;
        imageView3.setId(View.generateViewId());
        imageView3.setImageResource(C5753R.mipmap.common_arrow_12_white);
        this.llContainer.addView(imageView3);
    }

    public /* synthetic */ SkillVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final AttributeSet getAttr() {
        return this.attr;
    }

    @NotNull
    public final ImageView getIvPlay() {
        return this.ivPlay;
    }

    public final void setIvPlay(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivPlay = imageView;
    }

    @NotNull
    public final LinearLayout getLlContainer() {
        return this.llContainer;
    }

    public final void setLlContainer(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.llContainer = linearLayout;
    }

    @NotNull
    public final SkillPlayerVideoView getVideoView() {
        return this.videoView;
    }

    public final void setVideoView(@NotNull SkillPlayerVideoView skillPlayerVideoView) {
        Intrinsics.checkNotNullParameter(skillPlayerVideoView, "<set-?>");
        this.videoView = skillPlayerVideoView;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setOperationListener(@NotNull VideoOperationListener operationListener) {
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        this.operationListener = operationListener;
    }

    public final void doPlay() {
        this.videoView.setVisibility(0);
    }

    public final void addPlayerView() {
        addView(this.videoView);
    }

    public final void startPlay(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SkillPlayerVideoView skillPlayerVideoView = this.videoView;
        skillPlayerVideoView.setVisibility(0);
        ProxyCacheDefaultManager instance = ProxyCacheDefaultManager.getInstance();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        skillPlayerVideoView.playUrl(instance.getProxyUrl(appManager.getApp(), url), true, null);
        skillPlayerVideoView.setTitle(this.tvTitle.getText().toString());
    }

    public final void initData() {
        this.tvTitle.setText("如何通过封面吸引大量用户");
        new HImageConfig(getContext());
        this.ivPoster.setBackgroundColor(-16711936);
    }

    public final void bindData(@Nullable EditingSkillp editingSkillp) {
        if (editingSkillp != null) {
            this.tvTitle.setText(editingSkillp.getTitle());
            new HImageConfig(getContext()).loadImg(this.ivPoster, editingSkillp.getImgUrl());
            setType(editingSkillp.getTargetType());
        }
    }

    private final void setType(int i) {
        if (i == 3) {
            this.ivPlay.setVisibility(0);
            this.llContainer.setVisibility(8);
            return;
        }
        this.ivPlay.setVisibility(8);
        this.llContainer.setVisibility(0);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void fullScreen() {
        SkillPlayerVideoView skillPlayerVideoView = this.videoView;
        VideoOperationListener videoOperationListener = this.operationListener;
        if (videoOperationListener != null) {
            videoOperationListener.onFullScreen(skillPlayerVideoView);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void finishPlay() {
        SkillPlayerVideoView skillPlayerVideoView = this.videoView;
        if (Intrinsics.areEqual(skillPlayerVideoView.getParent(), this)) {
            skillPlayerVideoView.release();
            skillPlayerVideoView.setVisibility(8);
        }
    }

    private final void resetPlay() {
        SkillPlayerVideoView skillPlayerVideoView = this.videoView;
        if (Intrinsics.areEqual(skillPlayerVideoView.getParent(), this)) {
            skillPlayerVideoView.setVisibility(8);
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
}
