package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.C5252R;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;

/* renamed from: com.seven.movie.player.mvp.ui.widget.VideoSettingView */
/* loaded from: classes2.dex */
public class VideoSettingView extends BasePlayerDialogView {
    public static String SETTING_CONTINUE = "settingContinue";
    public static String SETTING_SKIP = "settingSkip";
    SwitchButton continueBtn;
    ImageView imgCollect;
    boolean isLike;
    boolean isLocal;
    RelativeLayout layoutContinue;
    RelativeLayout layoutSkip;
    LinearLayout llCollect;
    LinearLayout llCollectClick;
    TextView[] sizeViews;
    SwitchButton skipBtn;
    TextView textCollect;
    int videoType;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.VideoSettingView$VideoSettingCallback */
    /* loaded from: classes2.dex */
    public interface VideoSettingCallback extends PlayerDialogCallback {
        void isNotLoading();

        void onChangeSize(int i);

        void onCollect();
    }

    public VideoSettingView(Context context, boolean z, boolean z2, int i) {
        super(context);
        this.isLike = z;
        this.isLocal = z2;
        this.videoType = i;
        setCollectVisible();
        updateCollectState(z);
        checkSetting();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return C5252R.C5259layout.view_video_setting;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.layoutSkip = (RelativeLayout) this.contentView.findViewById(C5252R.C5257id.layout_skip);
        this.skipBtn = (SwitchButton) this.contentView.findViewById(C5252R.C5257id.iv_video_land_skip_head_and_tail);
        this.skipBtn.setOnClickListener(this);
        this.layoutContinue = (RelativeLayout) this.contentView.findViewById(C5252R.C5257id.layout_continuous);
        this.continueBtn = (SwitchButton) this.contentView.findViewById(C5252R.C5257id.iv_video_land_continuous_play);
        this.continueBtn.setOnClickListener(this);
        this.llCollect = (LinearLayout) this.contentView.findViewById(C5252R.C5257id.ll_collect);
        this.llCollectClick = (LinearLayout) this.contentView.findViewById(C5252R.C5257id.ll_collect_click);
        this.imgCollect = (ImageView) this.contentView.findViewById(C5252R.C5257id.img_collect);
        this.llCollectClick.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.VideoSettingView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (!SessionManager.getDefault().getSessionUser().isLogin()) {
                    ((VideoSettingCallback) VideoSettingView.this.playerDialogCallback).isNotLoading();
                    return;
                }
                VideoSettingView.this.collectChange();
                ((VideoSettingCallback) VideoSettingView.this.playerDialogCallback).onCollect();
            }
        });
        this.textCollect = (TextView) this.contentView.findViewById(C5252R.C5257id.text_collect);
        this.sizeViews = new TextView[3];
        int i = 0;
        this.sizeViews[0] = (TextView) this.contentView.findViewById(C5252R.C5257id.text_type1);
        this.sizeViews[0].setOnClickListener(this);
        this.sizeViews[1] = (TextView) this.contentView.findViewById(C5252R.C5257id.text_type2);
        this.sizeViews[1].setOnClickListener(this);
        this.sizeViews[2] = (TextView) this.contentView.findViewById(C5252R.C5257id.text_type3);
        this.sizeViews[2].setOnClickListener(this);
        if (GSYVideoType.getShowType() == -4) {
            i = 1;
        } else if (GSYVideoType.getShowType() == 4) {
            i = 2;
        }
        checkSelect(this.sizeViews, i);
    }

    public void checkSetting() {
        String commonCache = SessionManager.getDefault().getCommonCache(SETTING_SKIP);
        String commonCache2 = SessionManager.getDefault().getCommonCache(SETTING_CONTINUE);
        this.skipBtn.setChecked("1".equals(commonCache));
        this.continueBtn.setChecked("1".equals(commonCache2));
        this.skipBtn.setOnCheckedChangeListener($$Lambda$VideoSettingView$fCgi4MYD1qtMChCwTFW_zeHag.INSTANCE);
        this.continueBtn.setOnCheckedChangeListener($$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0.INSTANCE);
        if (!CommonUtils.isEpisode(this.videoType)) {
            this.layoutSkip.setVisibility(8);
            this.layoutContinue.setVisibility(8);
        }
        if (this.videoType == 25) {
            this.llCollect.setVisibility(4);
        }
    }

    public void collectChange() {
        this.isLike = !this.isLike;
        updateCollectState(this.isLike);
    }

    public void updateCollectState(boolean z) {
        this.imgCollect.setImageResource(z ? C5252R.mipmap.iv_ic_like_red : C5252R.mipmap.iv_ic_like_gray);
        this.textCollect.setText(z ? "已收藏" : "收藏");
        this.textCollect.setTextColor(ContextCompat.getColor(this.mContext, z ? C5252R.C5255color.theme : C5252R.C5255color.white));
    }

    public void setCollectVisible() {
        this.llCollect.setVisibility(this.isLocal ? 8 : 0);
    }

    public void checkSelect(TextView[] textViewArr, int i) {
        int i2 = 0;
        int max = Math.max(0, i);
        while (i2 < textViewArr.length) {
            textViewArr[i2].setTextColor(this.mContext.getResources().getColor(max == i2 ? C5252R.C5255color.theme : C5252R.C5255color.white));
            i2++;
        }
        PlayerDialogCallback playerDialogCallback = this.playerDialogCallback;
        if (playerDialogCallback != null) {
            ((VideoSettingCallback) playerDialogCallback).onChangeSize(max);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5252R.C5257id.text_type1) {
            checkSelect(this.sizeViews, 0);
        } else if (id == C5252R.C5257id.text_type2) {
            checkSelect(this.sizeViews, 1);
        } else if (id == C5252R.C5257id.text_type3) {
            checkSelect(this.sizeViews, 2);
        } else {
            String str = "1";
            if (id == C5252R.C5257id.iv_video_land_skip_head_and_tail) {
                SessionManager sessionManager = SessionManager.getDefault();
                String str2 = SETTING_SKIP;
                if (!this.skipBtn.isChecked()) {
                    str = "0";
                }
                sessionManager.putCommonCache(str2, str);
            } else if (id == C5252R.C5257id.iv_video_land_continuous_play) {
                SessionManager sessionManager2 = SessionManager.getDefault();
                String str3 = SETTING_CONTINUE;
                if (!this.continueBtn.isChecked()) {
                    str = "0";
                }
                sessionManager2.putCommonCache(str3, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.p099ui.widget.BasePlayerDialogView
    public void initData() {
        super.initData();
    }
}
