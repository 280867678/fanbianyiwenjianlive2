package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;

/* loaded from: classes10.dex */
public class LittleVideoView extends LinearLayout {
    private LinearLayout llFansCount;
    private LinearLayout llFollowerCount;
    private LinearLayout llLVideoTime;
    private LinearLayout llLikeCount;
    private LinearLayout llMyIncome;
    private LinearLayout llMyInteractive;
    private LinearLayout llMyLike;
    private LinearLayout llMyWorks;
    private TextView tvFansCount;
    private TextView tvFollowerCount;
    private TextView tvLVideoTime;
    private TextView tvLikeCount;

    public LittleVideoView(Context context) {
        this(context, null);
    }

    public LittleVideoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LittleVideoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C4053R.C4060layout.widget_little_video, this);
        initView();
        initOnClick();
    }

    private void initView() {
        this.llLikeCount = (LinearLayout) findViewById(C4053R.C4058id.ll_like_count);
        this.tvLikeCount = (TextView) findViewById(C4053R.C4058id.tv_like_count);
        this.llFollowerCount = (LinearLayout) findViewById(C4053R.C4058id.ll_follower_count);
        this.tvFollowerCount = (TextView) findViewById(C4053R.C4058id.tv_follower_count);
        this.llFansCount = (LinearLayout) findViewById(C4053R.C4058id.ll_fans_count);
        this.tvFansCount = (TextView) findViewById(C4053R.C4058id.tv_fans_count);
        this.llLVideoTime = (LinearLayout) findViewById(C4053R.C4058id.ll_lvideo_time);
        this.tvLVideoTime = (TextView) findViewById(C4053R.C4058id.tv_lvideo_time);
        this.llMyLike = (LinearLayout) findViewById(C4053R.C4058id.ll_my_like);
        this.llMyWorks = (LinearLayout) findViewById(C4053R.C4058id.ll_my_works);
        this.llMyIncome = (LinearLayout) findViewById(C4053R.C4058id.ll_my_income);
        this.llMyInteractive = (LinearLayout) findViewById(C4053R.C4058id.ll_my_interactive);
    }

    private void initOnClick() {
        this.llFollowerCount.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
            }
        });
        this.llFansCount.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
            }
        });
        this.llMyLike.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.MY_LIKE_LVIDEO);
            }
        });
        this.llMyWorks.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
            }
        });
        this.llMyIncome.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MAKE_MONEY);
            }
        });
        this.llMyInteractive.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.LittleVideoView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ToastUtils.showShort("功能尚未开放，敬请期待！");
            }
        });
    }

    public void setUpData(UpUserStat upUserStat) {
        if (upUserStat != null) {
            this.tvLikeCount.setText(NumberUtils.formatNumberToW(upUserStat.getBeLikedCount()));
            this.tvFollowerCount.setText(NumberUtils.formatNumberToW(upUserStat.getFollowerCount()));
            this.tvFansCount.setText(NumberUtils.formatNumberToW(upUserStat.getFansCount()));
            return;
        }
        this.tvLikeCount.setText("0");
        this.tvFollowerCount.setText("0");
        this.tvFansCount.setText("0");
    }

    public void setTimes(int i) {
        if (i == -1) {
            this.tvLVideoTime.setText("无限");
            return;
        }
        TextView textView = this.tvLVideoTime;
        textView.setText(i + "次");
    }
}
