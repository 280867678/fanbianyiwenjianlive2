package com.seven.movie.home.mvp.ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.common.use.util.TimeUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commondata.entity.rep.UpFilePoster;
import com.seven.movie.commondata.entity.rep.UpFilePoster.UpIdInfoBean;
import com.seven.movie.commondata.entity.rep.UpFilePoster.VodImgRsBean;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.home.R;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerControl;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020KJ\b\u0010L\u001a\u00020HH\u0016J\u0006\u0010M\u001a\u00020HJ\u0006\u0010N\u001a\u00020HJ\u0006\u0010O\u001a\u00020HJ\u0010\u0010P\u001a\u00020H2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010Q\u001a\u00020H2\u0006\u0010J\u001a\u00020KH\u0002J\u0006\u0010R\u001a\u00020\u000bJ\u0010\u0010S\u001a\u00020H2\u0006\u0010*\u001a\u00020TH\u0016J\u000e\u0010U\u001a\u00020H2\u0006\u0010V\u001a\u00020\u000bJ\b\u0010W\u001a\u00020HH\u0016J\b\u0010X\u001a\u00020HH\u0016J\u0006\u0010Y\u001a\u00020KJ\u0006\u0010Z\u001a\u00020+J\u0006\u0010[\u001a\u00020\u000bJ\b\u0010\\\u001a\u00020HH\u0002J\u000e\u0010]\u001a\u00020H2\u0006\u0010(\u001a\u00020)J\u000e\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020`J\u000e\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020+J\u0010\u0010c\u001a\u00020H2\u0006\u0010d\u001a\u00020eH\u0002J\u000e\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u000e\u0010\u0017\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\u001e\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001a\u0010!\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u000e\u0010'\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\u0001X\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0001X\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0001X\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000204X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000204X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u000204X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00107\"\u0004\b@\u00109R\u001a\u0010A\u001a\u00020BX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006h"}, d2 = {"Lcom/seven/movie/home/mvp/ui/view/VideoPlayerView;", "Landroid/widget/RelativeLayout;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttr", "()Landroid/util/AttributeSet;", "isChangeUrl", "", "ivComment", "Landroid/widget/ImageView;", "getIvComment", "()Landroid/widget/ImageView;", "setIvComment", "(Landroid/widget/ImageView;)V", "ivCreatorFlag", "getIvCreatorFlag$annotations", "()V", "getIvCreatorFlag", "setIvCreatorFlag", "ivPlay", "ivPoster", "getIvPoster", "setIvPoster", "ivShare", "getIvShare", "setIvShare", "ivUp", "getIvUp", "setIvUp", "ivUpOfficialFlag", "getIvUpOfficialFlag", "setIvUpOfficialFlag", "ivUpVip", "getIvUpVip", "setIvUpVip", "mContext", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "rlInfoContainer", "rlPoster", "rlUpHeader", "tvComment", "Landroid/widget/TextView;", "tvFellow", "getTvFellow", "()Landroid/widget/TextView;", "setTvFellow", "(Landroid/widget/TextView;)V", "tvPlayTimes", "tvPrice", "tvTimes", "tvTitle", "tvUpName", "getTvUpName", "setTvUpName", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "getVideoView", "()Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "setVideoView", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "addPlayerView", "", "bindData", "model", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "buyComplete", "changeBuyStatus", "changeFellow", "changeUrl", "checkBuy", "checkFellow", "checkParent", "complete", "", "doPlay", "isFree", "finishPlay", "fullScreen", "getModel", "getPlayPosition", "isFellow", "resetPlay", "setOperationListener", "setStatusListener", "listener", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesListener;", "setUserType", "userType", "startPlay", "url", "", "stopAll", "msg", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayerView extends RelativeLayout implements UpPlayerControl {
    private HashMap _$_findViewCache;
    @Nullable
    private final AttributeSet attr;
    private boolean isChangeUrl;
    @NotNull
    private ImageView ivComment;
    @NotNull
    private ImageView ivCreatorFlag;
    private ImageView ivPlay;
    @NotNull
    private ImageView ivPoster;
    @NotNull
    private ImageView ivShare;
    @NotNull
    private ImageView ivUp;
    @NotNull
    private ImageView ivUpOfficialFlag;
    @NotNull
    private ImageView ivUpVip;
    private final Context mContext;
    private VideoOperationListener operationListener;
    private int position;
    private RelativeLayout rlInfoContainer;
    private RelativeLayout rlPoster;
    private RelativeLayout rlUpHeader;
    private TextView tvComment;
    @NotNull
    private TextView tvFellow;
    private TextView tvPlayTimes;
    private TextView tvPrice;
    private TextView tvTimes;
    private TextView tvTitle;
    @NotNull
    private TextView tvUpName;
    @NotNull
    private UpPlayerVideoView videoView;

    @Deprecated(message = "replace with @ivUpOfficialFlag")
    public static /* synthetic */ void getIvCreatorFlag$annotations() {
    }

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public final void stopAll(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
    }

    public VideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.attr = attributeSet;
        this.mContext = context;
        this.position = -1;
        this.rlPoster = new RelativeLayout(this.mContext);
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f));
        this.rlPoster.setId(View.generateViewId());
        addView(this.rlPoster, layoutParams);
        this.ivPoster = new ImageView(this.mContext);
        this.ivPoster.setId(View.generateViewId());
        this.rlPoster.addView(this.ivPoster, new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f)));
        View imageView = new ImageView(this.mContext);
        imageView.setId(View.generateViewId());
        LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f));
        imageView.setImageResource(R$drawable.video_up_poster_cover);
        this.rlPoster.addView(imageView, layoutParams2);
        this.tvTitle = new TextView(this.mContext);
        layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        this.tvTitle.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), ArmsUtils.dip2px(this.mContext, 8.0f), ArmsUtils.dip2px(this.mContext, 12.0f), 0);
        TextViewCompat.setTextAppearance(this.tvTitle, R$style.text_white_16_bold_shadow);
        this.rlPoster.addView(this.tvTitle, layoutParams);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setEllipsize(TruncateAt.END);
        this.ivPlay = new ImageView(this.mContext);
        this.ivPlay.setId(View.generateViewId());
        layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 32.0f), ArmsUtils.dip2px(this.mContext, 32.0f));
        layoutParams.addRule(13, -1);
        this.ivPlay.setImageResource(R$mipmap.home_lv_ic_play);
        this.rlPoster.addView(this.ivPlay, layoutParams);
        this.tvPrice = new TextView(this.mContext);
        layoutParams = new RelativeLayout.LayoutParams(-2, ArmsUtils.dip2px(this.mContext, 28.0f));
        layoutParams.setMargins(0, ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0);
        layoutParams.addRule(3, this.ivPlay.getId());
        layoutParams.addRule(14, -1);
        this.tvPrice.setGravity(16);
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R$mipmap.iv_icon_complete_buy);
        if (drawable != null) {
            drawable.setBounds(0, 0, ArmsUtils.dip2px(this.mContext, 16.0f), ArmsUtils.dip2px(this.mContext, 16.0f));
        }
        this.tvPrice.setCompoundDrawablesWithIntrinsicBounds(drawable, null, null, null);
        TextViewCompat.setTextAppearance(this.tvPrice, R$style.text_theme2_14_bold);
        this.tvPrice.setBackgroundResource(R.drawable.bg_home_up_price);
        this.tvPrice.setCompoundDrawablePadding(ArmsUtils.dip2px(this.mContext, 4.0f));
        this.rlPoster.addView(this.tvPrice, layoutParams);
        this.tvPlayTimes = new TextView(this.mContext);
        layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12, -1);
        layoutParams.setMargins(ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0, ArmsUtils.dip2px(this.mContext, 8.0f));
        TextViewCompat.setTextAppearance(this.tvPlayTimes, R$style.text_white_10_bold_shadow);
        this.rlPoster.addView(this.tvPlayTimes, layoutParams);
        this.tvTimes = new TextView(this.mContext);
        layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12, -1);
        layoutParams.addRule(11, -1);
        layoutParams.setMargins(0, 0, ArmsUtils.dip2px(this.mContext, 12.0f), ArmsUtils.dip2px(this.mContext, 8.0f));
        TextViewCompat.setTextAppearance(this.tvTimes, R$style.text_white_10_regular);
        this.tvTimes.setBackgroundResource(R.drawable.bg_home_up_time);
        this.rlPoster.addView(this.tvTimes, layoutParams);
        this.rlInfoContainer = new RelativeLayout(this.mContext);
        layoutParams = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 50.0f));
        layoutParams.addRule(3, this.rlPoster.getId());
        this.rlInfoContainer.setGravity(16);
        this.rlInfoContainer.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), 0, ArmsUtils.dip2px(this.mContext, 12.0f), 0);
        addView(this.rlInfoContainer, layoutParams);
        this.rlUpHeader = new RelativeLayout(this.mContext);
        this.rlUpHeader.setId(View.generateViewId());
        layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 36.0f), ArmsUtils.dip2px(this.mContext, 54.0f));
        layoutParams.addRule(15);
        this.rlInfoContainer.addView(this.rlUpHeader, layoutParams);
        this.ivUp = new ImageView(this.mContext);
        this.ivUp.setId(View.generateViewId());
        layoutParams = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 32.0f), ArmsUtils.dip2px(this.mContext, 32.0f));
        layoutParams.addRule(13);
        this.rlUpHeader.addView(this.ivUp, layoutParams);
        this.ivUpVip = new ImageView(context);
        this.ivUpVip.setId(View.generateViewId());
        this.ivUpVip.setImageResource(R$mipmap.common_tag_svip);
        context = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 36.0f), ArmsUtils.dip2px(this.mContext, 20.0f));
        context.addRule(12, -1);
        context.addRule(14);
        this.rlUpHeader.addView(this.ivUpVip, context);
        this.tvUpName = new TextView(this.mContext);
        this.tvUpName.setId(View.generateViewId());
        context = new RelativeLayout.LayoutParams(-2, -2);
        context.addRule(1, this.rlUpHeader.getId());
        context.addRule(15);
        context.setMarginStart(ArmsUtils.dip2px(this.mContext, 6.0f));
        TextViewCompat.setTextAppearance(this.tvUpName, R$style.text_main_13_bold);
        this.rlInfoContainer.addView(this.tvUpName, context);
        this.ivUpOfficialFlag = new ImageView(this.mContext);
        this.ivUpOfficialFlag.setId(View.generateViewId());
        this.ivUpOfficialFlag.setImageResource(R$mipmap.common_tag_official);
        context = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 16.0f), ArmsUtils.dip2px(this.mContext, 16.0f));
        context.addRule(1, this.tvUpName.getId());
        context.addRule(15);
        context.setMarginStart(ArmsUtils.dip2px(this.mContext, 4.0f));
        this.rlInfoContainer.addView(this.ivUpOfficialFlag, context);
        this.ivUpOfficialFlag.setVisibility(8);
        this.ivCreatorFlag = new ImageView(this.mContext);
        this.ivCreatorFlag.setId(View.generateViewId());
        context = new RelativeLayout.LayoutParams(-2, -2);
        context.addRule(1, this.tvUpName.getId());
        context.addRule(15);
        context.setMarginStart(ArmsUtils.dip2px(this.mContext, 6.0f));
        this.rlInfoContainer.addView(this.ivCreatorFlag, context);
        this.ivCreatorFlag.setVisibility(8);
        this.tvFellow = new TextView(this.mContext);
        this.tvFellow.setId(View.generateViewId());
        context = new RelativeLayout.LayoutParams(-2, -2);
        context.setMarginStart(ArmsUtils.dip2px(this.mContext, 15.0f));
        context.addRule(1, this.ivUpOfficialFlag.getId());
        context.addRule(15);
        TextViewCompat.setTextAppearance(this.tvFellow, R$style.text_theme1_13_bold);
        this.tvFellow.setText("+关注");
        this.rlInfoContainer.addView(this.tvFellow, context);
        this.ivShare = new ImageView(this.mContext);
        this.ivShare.setId(View.generateViewId());
        context = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 24.0f), ArmsUtils.dip2px(this.mContext, 24.0f));
        context.addRule(11, -1);
        context.addRule(15);
        this.ivShare.setImageResource(R$mipmap.home_lv_ic_share);
        this.rlInfoContainer.addView(this.ivShare, context);
        this.tvComment = new TextView(this.mContext);
        this.tvComment.setId(View.generateViewId());
        context = new RelativeLayout.LayoutParams(-2, -2);
        context.setMarginEnd(ArmsUtils.dip2px(this.mContext, 8.0f));
        context.addRule(0, this.ivShare.getId());
        context.addRule(15);
        TextViewCompat.setTextAppearance(this.tvComment, R$style.text_66_11_regular);
        this.rlInfoContainer.addView(this.tvComment, context);
        this.ivComment = new ImageView(this.mContext);
        context = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 24.0f), ArmsUtils.dip2px(this.mContext, 24.0f));
        context.addRule(0, this.tvComment.getId());
        context.addRule(15);
        this.ivComment.setImageResource(R$mipmap.home_lv_ic_comment);
        this.rlInfoContainer.addView(this.ivComment, context);
        this.videoView = new UpPlayerVideoView(this.mContext, null, 2, null);
        this.videoView.setPlayerControl(this);
        this.videoView.setVisibility(8);
        this.rlPoster.addView(this.videoView, new RelativeLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ VideoPlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Nullable
    public final AttributeSet getAttr() {
        return this.attr;
    }

    @NotNull
    public final ImageView getIvPoster() {
        return this.ivPoster;
    }

    public final void setIvPoster(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivPoster = imageView;
    }

    @NotNull
    public final ImageView getIvCreatorFlag() {
        return this.ivCreatorFlag;
    }

    public final void setIvCreatorFlag(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivCreatorFlag = imageView;
    }

    @NotNull
    public final ImageView getIvUp() {
        return this.ivUp;
    }

    public final void setIvUp(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivUp = imageView;
    }

    @NotNull
    public final ImageView getIvUpVip() {
        return this.ivUpVip;
    }

    public final void setIvUpVip(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivUpVip = imageView;
    }

    @NotNull
    public final ImageView getIvUpOfficialFlag() {
        return this.ivUpOfficialFlag;
    }

    public final void setIvUpOfficialFlag(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivUpOfficialFlag = imageView;
    }

    @NotNull
    public final TextView getTvUpName() {
        return this.tvUpName;
    }

    public final void setTvUpName(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvUpName = textView;
    }

    @NotNull
    public final TextView getTvFellow() {
        return this.tvFellow;
    }

    public final void setTvFellow(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvFellow = textView;
    }

    @NotNull
    public final ImageView getIvShare() {
        return this.ivShare;
    }

    public final void setIvShare(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivShare = imageView;
    }

    @NotNull
    public final ImageView getIvComment() {
        return this.ivComment;
    }

    public final void setIvComment(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivComment = imageView;
    }

    @NotNull
    public final UpPlayerVideoView getVideoView() {
        return this.videoView;
    }

    public final void setVideoView(@NotNull UpPlayerVideoView upPlayerVideoView) {
        Intrinsics.checkNotNullParameter(upPlayerVideoView, "<set-?>");
        this.videoView = upPlayerVideoView;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void addPlayerView() {
        this.rlPoster.addView(this.videoView);
    }

    public final void setOperationListener(@NotNull VideoOperationListener videoOperationListener) {
        Intrinsics.checkNotNullParameter(videoOperationListener, "operationListener");
        this.operationListener = videoOperationListener;
    }

    public void fullScreen() {
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null) {
            VideoOperationListener videoOperationListener = this.operationListener;
            if (videoOperationListener != null) {
                videoOperationListener.onFullScreen(upPlayerVideoView);
            }
        }
    }

    public final void setStatusListener(@NotNull PlayerStatesListener playerStatesListener) {
        Intrinsics.checkNotNullParameter(playerStatesListener, "listener");
        HVideoView hVideoView = this.videoView;
        if (hVideoView != null) {
            hVideoView.setStatusListener(playerStatesListener);
        }
    }

    public void finishPlay() {
        FrameLayout frameLayout = this.videoView;
        if (frameLayout != null && Intrinsics.areEqual(frameLayout.getParent(), this.rlPoster)) {
            frameLayout.release();
            frameLayout.setVisibility(8);
        }
    }

    public final boolean checkParent() {
        FrameLayout frameLayout = this.videoView;
        return frameLayout != null ? Intrinsics.areEqual(frameLayout.getParent(), this.rlPoster) : false;
    }

    private final void resetPlay() {
        FrameLayout frameLayout = this.videoView;
        if (frameLayout != null && Intrinsics.areEqual(frameLayout.getParent(), this.rlPoster)) {
            frameLayout.setVisibility(8);
        }
    }

    public final void changeUrl() {
        this.isChangeUrl = true;
    }

    public final void changeBuyStatus() {
        if (getTag() != null) {
            Object tag = getTag();
            if (tag != null) {
                checkBuy((UpFilePoster) tag);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
        }
    }

    public void complete(long j) {
        if (!this.isChangeUrl) {
            resetPlay();
        }
        Object tag = getTag();
        if (tag != null) {
            UpFilePoster upFilePoster = (UpFilePoster) tag;
            VideoOperationListener videoOperationListener = this.operationListener;
            if (videoOperationListener != null) {
                videoOperationListener.onClosePlay(upFilePoster.getId(), j);
            }
            this.isChangeUrl = 0;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
    }

    public void buyComplete() {
        if (this.videoView != null) {
            VideoOperationListener videoOperationListener = this.operationListener;
            if (videoOperationListener != null) {
                videoOperationListener.buyComplete(this);
            }
        }
    }

    public final void doPlay(boolean z) {
        if (this.videoView != null) {
            Log.e("lifeCycle", String.valueOf(z));
            this.videoView.isFree(z);
            this.videoView.setVisibility(0);
        }
    }

    private final void startPlay(String str) {
        FrameLayout frameLayout = this.videoView;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            ProxyCacheDefaultManager instance = ProxyCacheDefaultManager.getInstance();
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            this.videoView.playUrl(instance.getProxyUrl(appManager.getApp(), str), true, null);
        }
    }

    public final void bindData(@NotNull UpFilePoster upFilePoster) {
        CharSequence upName;
        HImageConfig hImageConfig;
        ImageView imageView;
        UpIdInfoBean upIdInfo;
        String upAvatar;
        VodImgRsBean vodImgRs;
        ImageView imageView2;
        int i;
        Intrinsics.checkNotNullParameter(upFilePoster, "model");
        setTag(upFilePoster);
        this.tvTitle.setText(upFilePoster.getName());
        TextView textView = this.tvUpName;
        UpIdInfoBean upIdInfo2 = upFilePoster.getUpIdInfo();
        String str = "";
        if (upIdInfo2 != null) {
            upName = upIdInfo2.getUpName();
            if (upName != null) {
                textView.setText(upName);
                hImageConfig = new HImageConfig(this.mContext);
                imageView = this.ivUp;
                upIdInfo = upFilePoster.getUpIdInfo();
                if (upIdInfo != null) {
                    upAvatar = upIdInfo.getUpAvatar();
                    if (upAvatar != null) {
                        str = upAvatar;
                    }
                }
                hImageConfig.loadImg(imageView, str, R.drawable.bg_up_user, true);
                hImageConfig.useDefaultPlaceholder();
                imageView = this.ivPoster;
                vodImgRs = upFilePoster.getVodImgRs();
                Intrinsics.checkNotNullExpressionValue(vodImgRs, "model.vodImgRs");
                hImageConfig.loadImg(imageView, vodImgRs.getHorizontalLarge());
                checkFellow(upFilePoster);
                checkBuy(upFilePoster);
                imageView2 = this.ivUpOfficialFlag;
                upIdInfo2 = upFilePoster.getUpIdInfo();
                i = (upIdInfo2 == null && upIdInfo2.isCreateFlag()) ? 0 : 8;
                imageView2.setVisibility(i);
                this.tvTimes.setText(TimeUtils.stringForTime(upFilePoster.getDuration() * 1000));
                this.tvPlayTimes.setText(RankDataHelper.INSTANCE.checkPlayCount(upFilePoster.getTotalPlayNum()));
                this.tvComment.setText(String.valueOf(upFilePoster.getCommentCount()));
            }
        }
        upName = str;
        textView.setText(upName);
        hImageConfig = new HImageConfig(this.mContext);
        imageView = this.ivUp;
        upIdInfo = upFilePoster.getUpIdInfo();
        if (upIdInfo != null) {
            upAvatar = upIdInfo.getUpAvatar();
            if (upAvatar != null) {
                str = upAvatar;
            }
        }
        hImageConfig.loadImg(imageView, str, R.drawable.bg_up_user, true);
        hImageConfig.useDefaultPlaceholder();
        imageView = this.ivPoster;
        vodImgRs = upFilePoster.getVodImgRs();
        Intrinsics.checkNotNullExpressionValue(vodImgRs, "model.vodImgRs");
        hImageConfig.loadImg(imageView, vodImgRs.getHorizontalLarge());
        checkFellow(upFilePoster);
        checkBuy(upFilePoster);
        imageView2 = this.ivUpOfficialFlag;
        upIdInfo2 = upFilePoster.getUpIdInfo();
        if (upIdInfo2 == null) {
        }
        imageView2.setVisibility(i);
        this.tvTimes.setText(TimeUtils.stringForTime(upFilePoster.getDuration() * 1000));
        this.tvPlayTimes.setText(RankDataHelper.INSTANCE.checkPlayCount(upFilePoster.getTotalPlayNum()));
        this.tvComment.setText(String.valueOf(upFilePoster.getCommentCount()));
    }

    private final void checkBuy(UpFilePoster upFilePoster) {
        TextView textView;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "SessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Object obj = null;
        Object valueOf = sessionUser != null ? Integer.valueOf(sessionUser.getUserId()) : null;
        UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
        if (upIdInfo != null) {
            obj = Integer.valueOf(upIdInfo.getUpUid());
        }
        int i = 8;
        this.tvFellow.setVisibility(Intrinsics.areEqual(valueOf, obj) ? 8 : 0);
        String str = "java.lang.String.format(format, *args)";
        StringCompanionObject stringCompanionObject;
        CharSequence format;
        if (upFilePoster.getFreeDuration() == 0) {
            textView = this.tvPrice;
            stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[]{upFilePoster.getRealPrice()};
            format = String.format("购买完整版:%s元", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, str);
            textView.setText(format);
        } else {
            textView = this.tvPrice;
            stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr2 = new Object[]{upFilePoster.getRealPrice(), TimeUtils.stringForTime(upFilePoster.getFreeDuration() * 1000)};
            format = String.format("购买完整版:%s元(试看片长%s)", Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format, str);
            textView.setText(format);
        }
        textView = this.tvPrice;
        if (upFilePoster.getIsFree() == 2) {
            if (upFilePoster.isHasBuy() == null) {
                i = 0;
            }
        }
        textView.setVisibility(i);
    }

    private final void checkFellow(UpFilePoster upFilePoster) {
        UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
        if (upIdInfo == null || upIdInfo.getRelation() != 1) {
            upFilePoster = upFilePoster.getUpIdInfo();
            if (upFilePoster == null || upFilePoster.getRelation() != 3) {
                TextViewCompat.setTextAppearance(this.tvFellow, R$style.text_theme1_13_bold);
                this.tvFellow.setText("+关注");
                return;
            }
        }
        TextViewCompat.setTextAppearance(this.tvFellow, R$style.text_cc_13_bold);
        this.tvFellow.setText("已关注");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isFellow() {
        /*
        r3 = this;
        r0 = r3.getTag();
        if (r0 == 0) goto L_0x002d;
    L_0x0006:
        if (r0 == 0) goto L_0x0025;
    L_0x0008:
        r0 = (com.seven.movie.commondata.entity.rep.UpFilePoster) r0;
        r1 = r0.getUpIdInfo();
        r2 = 1;
        if (r1 == 0) goto L_0x0017;
    L_0x0011:
        r1 = r1.getRelation();
        if (r1 == r2) goto L_0x0024;
    L_0x0017:
        r0 = r0.getUpIdInfo();
        if (r0 == 0) goto L_0x002d;
    L_0x001d:
        r0 = r0.getRelation();
        r1 = 3;
        if (r0 != r1) goto L_0x002d;
    L_0x0024:
        return r2;
    L_0x0025:
        r0 = new java.lang.NullPointerException;
        r1 = "null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster";
        r0.<init>(r1);
        throw r0;
    L_0x002d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.ui.view.VideoPlayerView.isFellow():boolean");
    }

    public final int getPlayPosition() {
        return this.videoView.getCurPosition();
    }

    public final void changeFellow() {
        if (getTag() != null) {
            Object tag = getTag();
            if (tag != null) {
                checkFellow((UpFilePoster) tag);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
        }
    }

    @NotNull
    public final UpFilePoster getModel() {
        Object tag = getTag();
        if (tag != null) {
            return (UpFilePoster) tag;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
    }

    public final void setUserType(int i) {
        ImageView imageView = this.ivUpVip;
        if (imageView == null) {
            return;
        }
        if (i == 0) {
            imageView.setVisibility(4);
        } else if (i == 1) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(R$mipmap.common_tag_vip);
        } else if (i == 2) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(R$mipmap.common_tag_svip);
        } else if (i == 3) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(R$mipmap.common_tag_ssvip);
        }
    }
}
