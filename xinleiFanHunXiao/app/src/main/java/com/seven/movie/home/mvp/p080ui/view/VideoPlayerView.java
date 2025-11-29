package com.seven.movie.home.mvp.p080ui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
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
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.home.C4540R;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020KJ\b\u0010L\u001a\u00020HH\u0016J\u0006\u0010M\u001a\u00020HJ\u0006\u0010N\u001a\u00020HJ\u0006\u0010O\u001a\u00020HJ\u0010\u0010P\u001a\u00020H2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010Q\u001a\u00020H2\u0006\u0010J\u001a\u00020KH\u0002J\u0006\u0010R\u001a\u00020\u000bJ\u0010\u0010S\u001a\u00020H2\u0006\u0010*\u001a\u00020TH\u0016J\u000e\u0010U\u001a\u00020H2\u0006\u0010V\u001a\u00020\u000bJ\b\u0010W\u001a\u00020HH\u0016J\b\u0010X\u001a\u00020HH\u0016J\u0006\u0010Y\u001a\u00020KJ\u0006\u0010Z\u001a\u00020+J\u0006\u0010[\u001a\u00020\u000bJ\b\u0010\\\u001a\u00020HH\u0002J\u000e\u0010]\u001a\u00020H2\u0006\u0010(\u001a\u00020)J\u000e\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020`J\u000e\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020+J\u0010\u0010c\u001a\u00020H2\u0006\u0010d\u001a\u00020eH\u0002J\u000e\u0010f\u001a\u00020H2\u0006\u0010g\u001a\u00020eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\u001e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001a\u0010!\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u000e\u0010'\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010>\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00107\"\u0004\b@\u00109R\u001a\u0010A\u001a\u00020BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006h"}, m231d2 = {"Lcom/seven/movie/home/mvp/ui/view/VideoPlayerView;", "Landroid/widget/RelativeLayout;", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerControl;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttr", "()Landroid/util/AttributeSet;", "isChangeUrl", "", "ivComment", "Landroid/widget/ImageView;", "getIvComment", "()Landroid/widget/ImageView;", "setIvComment", "(Landroid/widget/ImageView;)V", "ivCreatorFlag", "getIvCreatorFlag$annotations", "()V", "getIvCreatorFlag", "setIvCreatorFlag", "ivPlay", "ivPoster", "getIvPoster", "setIvPoster", "ivShare", "getIvShare", "setIvShare", "ivUp", "getIvUp", "setIvUp", "ivUpOfficialFlag", "getIvUpOfficialFlag", "setIvUpOfficialFlag", "ivUpVip", "getIvUpVip", "setIvUpVip", "mContext", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "rlInfoContainer", "rlPoster", "rlUpHeader", "tvComment", "Landroid/widget/TextView;", "tvFellow", "getTvFellow", "()Landroid/widget/TextView;", "setTvFellow", "(Landroid/widget/TextView;)V", "tvPlayTimes", "tvPrice", "tvTimes", "tvTitle", "tvUpName", "getTvUpName", "setTvUpName", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "getVideoView", "()Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "setVideoView", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "addPlayerView", "", "bindData", "model", "Lcom/seven/movie/commondata/entity/rep/UpFilePoster;", "buyComplete", "changeBuyStatus", "changeFellow", "changeUrl", "checkBuy", "checkFellow", "checkParent", PlayRecord.FLOW_TAG_COMPLETE, "", "doPlay", "isFree", "finishPlay", "fullScreen", "getModel", "getPlayPosition", "isFellow", "resetPlay", "setOperationListener", "setStatusListener", "listener", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesListener;", "setUserType", "userType", "startPlay", "url", "", "stopAll", "msg", "module_home_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.view.VideoPlayerView */
/* loaded from: classes.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void stopAll(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attr = attributeSet;
        this.mContext = context;
        this.position = -1;
        this.rlPoster = new RelativeLayout(this.mContext);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f));
        this.rlPoster.setId(View.generateViewId());
        addView(this.rlPoster, layoutParams);
        this.ivPoster = new ImageView(this.mContext);
        this.ivPoster.setId(View.generateViewId());
        this.rlPoster.addView(this.ivPoster, new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f)));
        ImageView imageView = new ImageView(this.mContext);
        imageView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 211.0f));
        imageView.setImageResource(C4054R.C4058drawable.video_up_poster_cover);
        this.rlPoster.addView(imageView, layoutParams2);
        this.tvTitle = new TextView(this.mContext);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        this.tvTitle.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), ArmsUtils.dip2px(this.mContext, 8.0f), ArmsUtils.dip2px(this.mContext, 12.0f), 0);
        TextViewCompat.setTextAppearance(this.tvTitle, C4054R.C4062style.text_white_16_bold_shadow);
        this.rlPoster.addView(this.tvTitle, layoutParams3);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setEllipsize(TextUtils.TruncateAt.END);
        this.ivPlay = new ImageView(this.mContext);
        this.ivPlay.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 32.0f), ArmsUtils.dip2px(this.mContext, 32.0f));
        layoutParams4.addRule(13, -1);
        this.ivPlay.setImageResource(C4054R.mipmap.home_lv_ic_play);
        this.rlPoster.addView(this.ivPlay, layoutParams4);
        this.tvPrice = new TextView(this.mContext);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, ArmsUtils.dip2px(this.mContext, 28.0f));
        layoutParams5.setMargins(0, ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0);
        layoutParams5.addRule(3, this.ivPlay.getId());
        layoutParams5.addRule(14, -1);
        this.tvPrice.setGravity(16);
        Drawable drawable = ContextCompat.getDrawable(this.mContext, C4054R.mipmap.iv_icon_complete_buy);
        if (drawable != null) {
            drawable.setBounds(0, 0, ArmsUtils.dip2px(this.mContext, 16.0f), ArmsUtils.dip2px(this.mContext, 16.0f));
        }
        this.tvPrice.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        TextViewCompat.setTextAppearance(this.tvPrice, C4054R.C4062style.text_theme2_14_bold);
        this.tvPrice.setBackgroundResource(C4540R.C4544drawable.bg_home_up_price);
        this.tvPrice.setCompoundDrawablePadding(ArmsUtils.dip2px(this.mContext, 4.0f));
        this.rlPoster.addView(this.tvPrice, layoutParams5);
        this.tvPlayTimes = new TextView(this.mContext);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(12, -1);
        layoutParams6.setMargins(ArmsUtils.dip2px(this.mContext, 12.0f), 0, 0, ArmsUtils.dip2px(this.mContext, 8.0f));
        TextViewCompat.setTextAppearance(this.tvPlayTimes, C4054R.C4062style.text_white_10_bold_shadow);
        this.rlPoster.addView(this.tvPlayTimes, layoutParams6);
        this.tvTimes = new TextView(this.mContext);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(12, -1);
        layoutParams7.addRule(11, -1);
        layoutParams7.setMargins(0, 0, ArmsUtils.dip2px(this.mContext, 12.0f), ArmsUtils.dip2px(this.mContext, 8.0f));
        TextViewCompat.setTextAppearance(this.tvTimes, C4054R.C4062style.text_white_10_regular);
        this.tvTimes.setBackgroundResource(C4540R.C4544drawable.bg_home_up_time);
        this.rlPoster.addView(this.tvTimes, layoutParams7);
        this.rlInfoContainer = new RelativeLayout(this.mContext);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, ArmsUtils.dip2px(this.mContext, 50.0f));
        layoutParams8.addRule(3, this.rlPoster.getId());
        this.rlInfoContainer.setGravity(16);
        this.rlInfoContainer.setPadding(ArmsUtils.dip2px(this.mContext, 12.0f), 0, ArmsUtils.dip2px(this.mContext, 12.0f), 0);
        addView(this.rlInfoContainer, layoutParams8);
        this.rlUpHeader = new RelativeLayout(this.mContext);
        this.rlUpHeader.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 36.0f), ArmsUtils.dip2px(this.mContext, 54.0f));
        layoutParams9.addRule(15);
        this.rlInfoContainer.addView(this.rlUpHeader, layoutParams9);
        this.ivUp = new ImageView(this.mContext);
        this.ivUp.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 32.0f), ArmsUtils.dip2px(this.mContext, 32.0f));
        layoutParams10.addRule(13);
        this.rlUpHeader.addView(this.ivUp, layoutParams10);
        this.ivUpVip = new ImageView(context);
        this.ivUpVip.setId(View.generateViewId());
        this.ivUpVip.setImageResource(C4054R.mipmap.common_tag_svip);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 36.0f), ArmsUtils.dip2px(this.mContext, 20.0f));
        layoutParams11.addRule(12, -1);
        layoutParams11.addRule(14);
        this.rlUpHeader.addView(this.ivUpVip, layoutParams11);
        this.tvUpName = new TextView(this.mContext);
        this.tvUpName.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams12.addRule(1, this.rlUpHeader.getId());
        layoutParams12.addRule(15);
        layoutParams12.setMarginStart(ArmsUtils.dip2px(this.mContext, 6.0f));
        TextViewCompat.setTextAppearance(this.tvUpName, C4054R.C4062style.text_main_13_bold);
        this.rlInfoContainer.addView(this.tvUpName, layoutParams12);
        this.ivUpOfficialFlag = new ImageView(this.mContext);
        this.ivUpOfficialFlag.setId(View.generateViewId());
        this.ivUpOfficialFlag.setImageResource(C4054R.mipmap.common_tag_official);
        RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 16.0f), ArmsUtils.dip2px(this.mContext, 16.0f));
        layoutParams13.addRule(1, this.tvUpName.getId());
        layoutParams13.addRule(15);
        layoutParams13.setMarginStart(ArmsUtils.dip2px(this.mContext, 4.0f));
        this.rlInfoContainer.addView(this.ivUpOfficialFlag, layoutParams13);
        this.ivUpOfficialFlag.setVisibility(8);
        this.ivCreatorFlag = new ImageView(this.mContext);
        this.ivCreatorFlag.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams14.addRule(1, this.tvUpName.getId());
        layoutParams14.addRule(15);
        layoutParams14.setMarginStart(ArmsUtils.dip2px(this.mContext, 6.0f));
        this.rlInfoContainer.addView(this.ivCreatorFlag, layoutParams14);
        this.ivCreatorFlag.setVisibility(8);
        this.tvFellow = new TextView(this.mContext);
        this.tvFellow.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams15.setMarginStart(ArmsUtils.dip2px(this.mContext, 15.0f));
        layoutParams15.addRule(1, this.ivUpOfficialFlag.getId());
        layoutParams15.addRule(15);
        TextViewCompat.setTextAppearance(this.tvFellow, C4054R.C4062style.text_theme1_13_bold);
        this.tvFellow.setText("+关注");
        this.rlInfoContainer.addView(this.tvFellow, layoutParams15);
        this.ivShare = new ImageView(this.mContext);
        this.ivShare.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 24.0f), ArmsUtils.dip2px(this.mContext, 24.0f));
        layoutParams16.addRule(11, -1);
        layoutParams16.addRule(15);
        this.ivShare.setImageResource(C4054R.mipmap.home_lv_ic_share);
        this.rlInfoContainer.addView(this.ivShare, layoutParams16);
        this.tvComment = new TextView(this.mContext);
        this.tvComment.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams17 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams17.setMarginEnd(ArmsUtils.dip2px(this.mContext, 8.0f));
        layoutParams17.addRule(0, this.ivShare.getId());
        layoutParams17.addRule(15);
        TextViewCompat.setTextAppearance(this.tvComment, C4054R.C4062style.text_66_11_regular);
        this.rlInfoContainer.addView(this.tvComment, layoutParams17);
        this.ivComment = new ImageView(this.mContext);
        RelativeLayout.LayoutParams layoutParams18 = new RelativeLayout.LayoutParams(ArmsUtils.dip2px(this.mContext, 24.0f), ArmsUtils.dip2px(this.mContext, 24.0f));
        layoutParams18.addRule(0, this.tvComment.getId());
        layoutParams18.addRule(15);
        this.ivComment.setImageResource(C4054R.mipmap.home_lv_ic_comment);
        this.rlInfoContainer.addView(this.ivComment, layoutParams18);
        this.videoView = new UpPlayerVideoView(this.mContext, null, 2, null);
        this.videoView.setPlayerControl(this);
        this.videoView.setVisibility(8);
        this.rlPoster.addView(this.videoView, new RelativeLayout.LayoutParams(-1, -1));
    }

    public /* synthetic */ VideoPlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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

    public final void setOperationListener(@NotNull VideoOperationListener operationListener) {
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        this.operationListener = operationListener;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void fullScreen() {
        VideoOperationListener videoOperationListener;
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null && (videoOperationListener = this.operationListener) != null) {
            videoOperationListener.onFullScreen(upPlayerVideoView);
        }
    }

    public final void setStatusListener(@NotNull PlayerStatesListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null) {
            upPlayerVideoView.setStatusListener(listener);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void finishPlay() {
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null && Intrinsics.areEqual(upPlayerVideoView.getParent(), this.rlPoster)) {
            upPlayerVideoView.release();
            upPlayerVideoView.setVisibility(8);
        }
    }

    public final boolean checkParent() {
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null) {
            return Intrinsics.areEqual(upPlayerVideoView.getParent(), this.rlPoster);
        }
        return false;
    }

    private final void resetPlay() {
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null && Intrinsics.areEqual(upPlayerVideoView.getParent(), this.rlPoster)) {
            upPlayerVideoView.setVisibility(8);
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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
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
            this.isChangeUrl = false;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerControl
    public void buyComplete() {
        VideoOperationListener videoOperationListener;
        if (this.videoView != null && (videoOperationListener = this.operationListener) != null) {
            videoOperationListener.buyComplete(this);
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
        UpPlayerVideoView upPlayerVideoView = this.videoView;
        if (upPlayerVideoView != null) {
            upPlayerVideoView.setVisibility(0);
            ProxyCacheDefaultManager proxyCacheDefaultManager = ProxyCacheDefaultManager.getInstance();
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            this.videoView.playUrl(proxyCacheDefaultManager.getProxyUrl(appManager.getApp(), str), true, null);
        }
    }

    public final void bindData(@NotNull UpFilePoster model) {
        String str;
        String upAvatar;
        Intrinsics.checkNotNullParameter(model, "model");
        setTag(model);
        this.tvTitle.setText(model.getName());
        TextView textView = this.tvUpName;
        UpFilePoster.UpIdInfoBean upIdInfo = model.getUpIdInfo();
        String str2 = "";
        if (upIdInfo == null || (str = upIdInfo.getUpName()) == null) {
            str = str2;
        }
        textView.setText(str);
        HImageConfig hImageConfig = new HImageConfig(this.mContext);
        ImageView imageView = this.ivUp;
        UpFilePoster.UpIdInfoBean upIdInfo2 = model.getUpIdInfo();
        if (!(upIdInfo2 == null || (upAvatar = upIdInfo2.getUpAvatar()) == null)) {
            str2 = upAvatar;
        }
        hImageConfig.loadImg(imageView, str2, C4540R.C4544drawable.bg_up_user, true);
        hImageConfig.useDefaultPlaceholder();
        ImageView imageView2 = this.ivPoster;
        UpFilePoster.VodImgRsBean vodImgRs = model.getVodImgRs();
        Intrinsics.checkNotNullExpressionValue(vodImgRs, "model.vodImgRs");
        hImageConfig.loadImg(imageView2, vodImgRs.getHorizontalLarge());
        checkFellow(model);
        checkBuy(model);
        ImageView imageView3 = this.ivUpOfficialFlag;
        UpFilePoster.UpIdInfoBean upIdInfo3 = model.getUpIdInfo();
        imageView3.setVisibility((upIdInfo3 == null || !upIdInfo3.isCreateFlag()) ? 8 : 0);
        this.tvTimes.setText(TimeUtils.stringForTime(model.getDuration() * 1000));
        this.tvPlayTimes.setText(RankDataHelper.INSTANCE.checkPlayCount(model.getTotalPlayNum()));
        this.tvComment.setText(String.valueOf(model.getCommentCount()));
    }

    private final void checkBuy(UpFilePoster upFilePoster) {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        Integer num = null;
        Integer valueOf = sessionUser != null ? Integer.valueOf(sessionUser.getUserId()) : null;
        UpFilePoster.UpIdInfoBean upIdInfo = upFilePoster.getUpIdInfo();
        if (upIdInfo != null) {
            num = Integer.valueOf(upIdInfo.getUpUid());
        }
        int i = 8;
        this.tvFellow.setVisibility(Intrinsics.areEqual(valueOf, num) ? 8 : 0);
        if (upFilePoster.getFreeDuration() == 0) {
            TextView textView = this.tvPrice;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = {upFilePoster.getRealPrice()};
            String format = String.format("购买完整版:%s元", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            textView.setText(format);
        } else {
            TextView textView2 = this.tvPrice;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Object[] objArr2 = {upFilePoster.getRealPrice(), TimeUtils.stringForTime(upFilePoster.getFreeDuration() * 1000)};
            String format2 = String.format("购买完整版:%s元(试看片长%s)", Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
            textView2.setText(format2);
        }
        TextView textView3 = this.tvPrice;
        if (upFilePoster.getIsFree() == 2 && !upFilePoster.isHasBuy()) {
            i = 0;
        }
        textView3.setVisibility(i);
    }

    private final void checkFellow(UpFilePoster upFilePoster) {
        UpFilePoster.UpIdInfoBean upIdInfo;
        UpFilePoster.UpIdInfoBean upIdInfo2 = upFilePoster.getUpIdInfo();
        if ((upIdInfo2 == null || upIdInfo2.getRelation() != 1) && ((upIdInfo = upFilePoster.getUpIdInfo()) == null || upIdInfo.getRelation() != 3)) {
            TextViewCompat.setTextAppearance(this.tvFellow, C4054R.C4062style.text_theme1_13_bold);
            this.tvFellow.setText("+关注");
            return;
        }
        TextViewCompat.setTextAppearance(this.tvFellow, C4054R.C4062style.text_cc_13_bold);
        this.tvFellow.setText("已关注");
    }

    public final boolean isFellow() {
        UpFilePoster.UpIdInfoBean upIdInfo;
        Object tag = getTag();
        if (tag == null) {
            return false;
        }
        if (tag != null) {
            UpFilePoster upFilePoster = (UpFilePoster) tag;
            UpFilePoster.UpIdInfoBean upIdInfo2 = upFilePoster.getUpIdInfo();
            return (upIdInfo2 != null && upIdInfo2.getRelation() == 1) || ((upIdInfo = upFilePoster.getUpIdInfo()) != null && upIdInfo.getRelation() == 3);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commondata.entity.rep.UpFilePoster");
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
            this.ivUpVip.setImageResource(C4054R.mipmap.common_tag_vip);
        } else if (i == 2) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(C4054R.mipmap.common_tag_svip);
        } else if (i == 3) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(C4054R.mipmap.common_tag_ssvip);
        }
    }
}
