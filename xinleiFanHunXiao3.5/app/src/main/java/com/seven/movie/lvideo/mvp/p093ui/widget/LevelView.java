package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.C4717R;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LevelView */
/* loaded from: classes14.dex */
public class LevelView extends LinearLayout {
    CircleImageView cvHead;
    View.OnClickListener onClickListener;
    SessionUser sessionUser;
    TextView tvLevelText;
    TextView tvTitle;
    TextView tvVipName;
    TextView tvWorksGoodNum;
    TextView tvWorksNum;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initState$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initState$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initState$3(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initState$4(View view) {
    }

    public LevelView(Context context) {
        this(context, null);
    }

    public LevelView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LevelView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.view_level, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(inflate);
        this.cvHead = (CircleImageView) inflate.findViewById(C4717R.C4722id.cv_head);
        this.tvTitle = (TextView) inflate.findViewById(C4717R.C4722id.tv_title);
        this.tvVipName = (TextView) inflate.findViewById(C4717R.C4722id.tv_vip_name);
        this.tvLevelText = (TextView) inflate.findViewById(C4717R.C4722id.tv_level_text);
        this.tvWorksNum = (TextView) inflate.findViewById(C4717R.C4722id.tv_works_num);
        this.tvWorksGoodNum = (TextView) inflate.findViewById(C4717R.C4722id.tv_works_good_num);
        initHead();
    }

    public void initHead() {
        this.sessionUser = SessionManager.getDefault().getSessionUser();
        if (this.sessionUser.getAvatarId() == -1 || TextUtils.isEmpty(this.sessionUser.getAvatarPath())) {
            this.cvHead.setImageResource(C4717R.mipmap.my_profile_nor);
        } else {
            new HImageConfig(getContext()).loadImg(this.cvHead, StringUtils.emptyString(this.sessionUser.getAvatarPath()));
        }
    }

    public void setData(LevelDataBean levelDataBean) {
        this.tvTitle.setText(StringUtils.emptyString(levelDataBean.getNickName()));
        initState(levelDataBean);
        initStateValue(levelDataBean);
    }

    public void initState(LevelDataBean levelDataBean) {
        if (levelDataBean.getApplicationState() == 0) {
            this.tvLevelText.setText("申请创作者");
            this.tvLevelText.setBackgroundResource(C4717R.C4721drawable.tv_level_creator_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), C4717R.C4720color.level_btn_text));
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
            this.tvLevelText.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$LevelView$JvKGTULLA7opw3nYlYGtCHW1t8U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LevelView.this.lambda$initState$0$LevelView(view);
                }
            });
        } else if (levelDataBean.getApplicationState() == 1) {
            this.tvLevelText.setText("申请中");
            this.tvLevelText.setBackgroundResource(C4717R.C4721drawable.tv_level_author_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), C4717R.C4720color.level_title_text_50));
            this.tvLevelText.setOnClickListener($$Lambda$LevelView$npKcc5f_0XiMek9G_BHzEHXmf4.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
        } else if (levelDataBean.getApplicationState() == 2) {
            if (levelDataBean.getUpLevel() == null) {
                this.tvLevelText.setText("创作者Lv 1");
            } else {
                TextView textView = this.tvLevelText;
                textView.setText("创作者Lv " + levelDataBean.getUpLevel());
            }
            this.tvLevelText.setBackgroundResource(C4717R.C4721drawable.tv_level_author_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), C4717R.C4720color.level_title_text));
            this.tvLevelText.setOnClickListener($$Lambda$LevelView$FtRNhho5e9Qrkwr0J_zkW8L7K4.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT_BOLD);
        } else if (levelDataBean.getApplicationState() == 3) {
            this.tvLevelText.setVisibility(8);
            this.tvLevelText.setOnClickListener($$Lambda$LevelView$QBAcx29pr7VQ7RuIhlaZrWq8s9g.INSTANCE);
        } else {
            this.tvLevelText.setText("申请创作者");
            this.tvLevelText.setBackgroundResource(C4717R.C4721drawable.tv_level_creator_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), C4717R.C4720color.level_btn_text));
            this.tvLevelText.setOnClickListener($$Lambda$LevelView$3YUqVDgx2GvRPJh1b_6HyLBJR6g.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
        }
    }

    public /* synthetic */ void lambda$initState$0$LevelView(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void initStateValue(LevelDataBean levelDataBean) {
        SpannableString spannableString;
        SpannableString spannableString2;
        if (levelDataBean.getApplicationState() != 2) {
            this.tvWorksGoodNum.setVisibility(0);
            if (levelDataBean.getWorksNum() == null || levelDataBean.getWorksNum().size() != 2 || levelDataBean.getLevelList() == null || levelDataBean.getLevelList().size() < 1) {
                spannableString = TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), "作品数量  0/0", "0", "/0", C4717R.C4720color.level_title_text, C4717R.C4720color.level_title_text_60, 24, 18);
            } else {
                Context context = getContext();
                spannableString = TextStyleUtils.setStyleLevelCenterLikeNum(context, "作品数量  " + levelDataBean.getWorksNum().get(0) + "/" + levelDataBean.getLevelList().get(1).getVodNum(), levelDataBean.getWorksNum().get(0) + "", "/" + levelDataBean.getLevelList().get(1).getVodNum(), C4717R.C4720color.level_title_text, C4717R.C4720color.level_title_text_60, 24, 18);
            }
            this.tvWorksNum.setText(spannableString);
            if (levelDataBean.getLikesNum() == null || levelDataBean.getLikesNum().size() != 2 || levelDataBean.getLevelList() == null || levelDataBean.getLevelList().size() < 1) {
                spannableString2 = TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), "被赞数  0/0", "0", "/0", C4717R.C4720color.level_title_text, C4717R.C4720color.level_title_text_60, 24, 18);
            } else {
                Context context2 = getContext();
                spannableString2 = TextStyleUtils.setStyleLevelCenterLikeNum(context2, "被赞数  " + MoneyUtils.getGoodsNum(Integer.parseInt(levelDataBean.getLikesNum().get(0))) + "/" + levelDataBean.getLevelList().get(1).getLikeNum(), MoneyUtils.getGoodsNum(Integer.parseInt(levelDataBean.getLikesNum().get(0))), "/" + levelDataBean.getLevelList().get(1).getLikeNum(), C4717R.C4720color.level_title_text, C4717R.C4720color.level_title_text_60, 24, 18);
            }
            this.tvWorksGoodNum.setText(spannableString2);
            return;
        }
        this.tvWorksNum.setText(TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), "作品总收益  " + MoneyUtils.getRealMoneyCent(levelDataBean.getIncome()), MoneyUtils.getRealMoneyCent(levelDataBean.getIncome()), "", C4717R.C4720color.level_title_text, C4717R.C4720color.level_title_text_60, 24, 18));
        this.tvWorksGoodNum.setVisibility(8);
    }

    public String getVipName(Integer num) {
        return num.intValue() == 0 ? "体验卡" : num.intValue() == 1 ? "月卡" : num.intValue() == 2 ? "半年卡" : num.intValue() == 3 ? "年卡" : num.intValue() == 4 ? "代理员" : num.intValue() == 5 ? "推广VIP" : num.intValue() == 6 ? "季卡" : "体验卡";
    }
}
