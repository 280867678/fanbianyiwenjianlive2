package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.p115ui.interfaces.MLCommonCallback;
import com.slzhibo.library.p115ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.MLFriendsHeadView */
/* loaded from: classes6.dex */
public class MLFriendsHeadView extends LinearLayout {
    private BGABanner bannerView;
    private MLCommonCallback commonCallback;
    private ImageView ivDefaultCover;
    private View ll_ws_disconnect_bg;
    private Context mContext;
    private View rl_banner_view_bg;
    private TextView tvConfidant;
    private TextView tvVideoChat;
    private TextView tv_disconnect_status;

    public MLFriendsHeadView(Context context) {
        super(context);
        initView(context);
    }

    public MLFriendsHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, C6134R.C6141layout.fq_ml_layout_head_view_friends, this);
        this.mContext = context;
        this.rl_banner_view_bg = findViewById(C6134R.C6139id.rl_banner_view_bg);
        this.bannerView = (BGABanner) findViewById(C6134R.C6139id.banner);
        this.ivDefaultCover = (ImageView) findViewById(C6134R.C6139id.iv_default_cover);
        this.tvVideoChat = (TextView) findViewById(C6134R.C6139id.tv_video_chat);
        this.tvConfidant = (TextView) findViewById(C6134R.C6139id.tv_confidant);
        this.tv_disconnect_status = (TextView) findViewById(C6134R.C6139id.tv_disconnect_status);
        this.ll_ws_disconnect_bg = findViewById(C6134R.C6139id.ll_ws_disconnect_bg);
        RxViewUtils.getInstance().throttleFirst(this.tvVideoChat, 500, new RxViewUtils.RxViewAction() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$pbrCdETekE94Tf6ShryMfAaY2bw
            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                MLFriendsHeadView.this.lambda$initView$0$MLFriendsHeadView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvConfidant, 500, new RxViewUtils.RxViewAction() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$t1PzIFossvTsWZgeiJvQNrfZ6q0
            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                MLFriendsHeadView.this.lambda$initView$1$MLFriendsHeadView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(findViewById(C6134R.C6139id.iv_rank), 500, new RxViewUtils.RxViewAction() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$8YwnsV8f2Hz510KjnJmkiW__m3Q
            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                MLFriendsHeadView.this.lambda$initView$2$MLFriendsHeadView(obj);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.ll_ws_disconnect_bg, 500, new RxViewUtils.RxViewAction() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$f6wOfjv6-mBW4t2E974FMCF0duo
            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                MLFriendsHeadView.this.lambda$initView$3$MLFriendsHeadView(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$MLFriendsHeadView(Object obj) {
        if (this.commonCallback != null) {
            showContentView(1);
            this.commonCallback.onFriendsFragmentChangeCallback(1);
        }
    }

    public /* synthetic */ void lambda$initView$1$MLFriendsHeadView(Object obj) {
        if (this.commonCallback != null) {
            showContentView(2);
            this.commonCallback.onFriendsFragmentChangeCallback(2);
        }
    }

    public /* synthetic */ void lambda$initView$2$MLFriendsHeadView(Object obj) {
        MLCommonCallback mLCommonCallback = this.commonCallback;
        if (mLCommonCallback != null) {
            mLCommonCallback.onRankingCallback();
        }
    }

    public /* synthetic */ void lambda$initView$3$MLFriendsHeadView(Object obj) {
        if (this.commonCallback != null) {
            updateWSConnectionStatus(WsStatus.CONNECTING);
            this.commonCallback.onWSConnectionCallback();
        }
    }

    public void initBannerData(List<BannerEntity> list) {
        List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
        boolean z = false;
        if (imgBannerItem == null || imgBannerItem.isEmpty()) {
            this.rl_banner_view_bg.setVisibility(8);
            this.bannerView.setVisibility(4);
            this.ivDefaultCover.setVisibility(0);
            GlideUtils.loadRoundCornersImage(this.mContext, this.ivDefaultCover, C6134R.C6138drawable.fq_shape_default_banner_cover_bg, 6, RoundedCornersTransformation.CornerType.ALL);
            return;
        }
        this.rl_banner_view_bg.setVisibility(0);
        this.bannerView.setVisibility(0);
        this.ivDefaultCover.setVisibility(4);
        this.bannerView.setAdapter(new BGABanner.Adapter() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$whXLDHuHnHTRXRccqKgrrfoC9N4
            @Override // com.slzhibo.library.p115ui.view.widget.bgabanner.BGABanner.Adapter
            public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i) {
                MLFriendsHeadView.this.lambda$initBannerData$4$MLFriendsHeadView(bGABanner, (ImageView) view, (BannerEntity) obj, i);
            }
        });
        BGABanner bGABanner = this.bannerView;
        if (imgBannerItem.size() > 1) {
            z = true;
        }
        bGABanner.setAutoPlayAble(z);
        this.bannerView.setData(imgBannerItem, null);
        this.bannerView.setDelegate(new BGABanner.Delegate() { // from class: com.slzhibo.library.ui.view.headview.-$$Lambda$MLFriendsHeadView$DgOzMSfppwPrgJqfkrnWse4pLXU
            @Override // com.slzhibo.library.p115ui.view.widget.bgabanner.BGABanner.Delegate
            public final void onBannerItemClick(BGABanner bGABanner2, View view, Object obj, int i) {
                MLFriendsHeadView.this.lambda$initBannerData$5$MLFriendsHeadView(bGABanner2, (ImageView) view, (BannerEntity) obj, i);
            }
        });
    }

    public /* synthetic */ void lambda$initBannerData$4$MLFriendsHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        GlideUtils.loadImageForAllFormat(this.mContext, imageView, bannerEntity.img, C6134R.C6138drawable.fq_shape_default_banner_cover_bg);
    }

    public /* synthetic */ void lambda$initBannerData$5$MLFriendsHeadView(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.headview.MLFriendsHeadView$1 */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class C77361 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$websocket$nvwebsocket$WsStatus = new int[WsStatus.values().length];

        static {
            try {
                $SwitchMap$com$slzhibo$library$websocket$nvwebsocket$WsStatus[WsStatus.CONNECT_FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$slzhibo$library$websocket$nvwebsocket$WsStatus[WsStatus.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$slzhibo$library$websocket$nvwebsocket$WsStatus[WsStatus.CONNECT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void updateWSConnectionStatus(WsStatus wsStatus) {
        int i = C77361.$SwitchMap$com$slzhibo$library$websocket$nvwebsocket$WsStatus[wsStatus.ordinal()];
        if (i == 1) {
            this.ll_ws_disconnect_bg.setVisibility(0);
            this.tv_disconnect_status.setText(C6134R.string.fq_ml_ws_im_disconnect_tips);
        } else if (i == 2) {
            this.ll_ws_disconnect_bg.setVisibility(0);
            this.tv_disconnect_status.setText(C6134R.string.fq_ml_ws_im_connect_tips);
        } else if (i != 3) {
            this.ll_ws_disconnect_bg.setVisibility(8);
        } else {
            this.ll_ws_disconnect_bg.setVisibility(8);
        }
    }

    public boolean isWSConnectionStatus() {
        return this.ll_ws_disconnect_bg.getVisibility() != 0;
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }

    private void showContentView(int i) {
        boolean z = false;
        selectTextViewLabel(this.tvVideoChat, i == 1);
        TextView textView = this.tvConfidant;
        if (i == 2) {
            z = true;
        }
        selectTextViewLabel(textView, z);
    }

    private void selectTextViewLabel(TextView textView, boolean z) {
        Drawable drawable;
        if (z) {
            drawable = ContextCompat.getDrawable(this.mContext, C6134R.C6138drawable.fq_shape_top_tag_red_divider);
        } else {
            drawable = ContextCompat.getDrawable(this.mContext, C6134R.C6138drawable.fq_shape_top_tag_white_divider);
        }
        drawable.setBounds(0, 0, ConvertUtils.dp2px(10.0f), ConvertUtils.dp2px(3.0f));
        textView.setCompoundDrawables(null, null, null, drawable);
        textView.setTextSize(2, z ? 16.0f : 14.0f);
        textView.setTextColor(ContextCompat.getColor(this.mContext, z ? C6134R.C6137color.fq_colorRed : C6134R.C6137color.fq_ml_text_gray_AE));
    }
}
