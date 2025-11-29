package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean.LevelListBean;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.lvideo.R;
import de.hdodenhof.circleimageview.CircleImageView;

public class LevelView extends LinearLayout {
    CircleImageView cvHead;
    OnClickListener onClickListener;
    SessionUser sessionUser;
    TextView tvLevelText;
    TextView tvTitle;
    TextView tvVipName;
    TextView tvWorksGoodNum;
    TextView tvWorksNum;

    static /* synthetic */ void lambda$initState$1(View view) {
    }

    static /* synthetic */ void lambda$initState$2(View view) {
    }

    static /* synthetic */ void lambda$initState$3(View view) {
    }

    static /* synthetic */ void lambda$initState$4(View view) {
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
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_level, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -2));
        addView(inflate);
        this.cvHead = (CircleImageView) inflate.findViewById(R.id.cv_head);
        this.tvTitle = (TextView) inflate.findViewById(R.id.tv_title);
        this.tvVipName = (TextView) inflate.findViewById(R.id.tv_vip_name);
        this.tvLevelText = (TextView) inflate.findViewById(R.id.tv_level_text);
        this.tvWorksNum = (TextView) inflate.findViewById(R.id.tv_works_num);
        this.tvWorksGoodNum = (TextView) inflate.findViewById(R.id.tv_works_good_num);
        initHead();
    }

    public void initHead() {
        this.sessionUser = SessionManager.getDefault().getSessionUser();
        if (this.sessionUser.getAvatarId() == -1 || TextUtils.isEmpty(this.sessionUser.getAvatarPath())) {
            this.cvHead.setImageResource(R.mipmap.my_profile_nor);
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
        CharSequence charSequence = "申请创作者";
        if (levelDataBean.getApplicationState() == 0) {
            this.tvLevelText.setText(charSequence);
            this.tvLevelText.setBackgroundResource(R.drawable.tv_level_creator_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), R.color.level_btn_text));
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
            this.tvLevelText.setOnClickListener(new -$$Lambda$LevelView$JvKGTULLA7opw3nYlYGtCHW1t8U());
        } else if (levelDataBean.getApplicationState() == 1) {
            this.tvLevelText.setText("申请中");
            this.tvLevelText.setBackgroundResource(R.drawable.tv_level_author_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), R.color.level_title_text_50));
            this.tvLevelText.setOnClickListener(-$$Lambda$LevelView$n-pKcc5f_0XiMek9G_BHzEHXmf4.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
        } else if (levelDataBean.getApplicationState() == 2) {
            if (levelDataBean.getUpLevel() == null) {
                this.tvLevelText.setText("创作者Lv 1");
            } else {
                TextView textView = this.tvLevelText;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("创作者Lv ");
                stringBuilder.append(levelDataBean.getUpLevel());
                textView.setText(stringBuilder.toString());
            }
            this.tvLevelText.setBackgroundResource(R.drawable.tv_level_author_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), R.color.level_title_text));
            this.tvLevelText.setOnClickListener(-$$Lambda$LevelView$FtRNhho5e9Qrkwr0-J_zkW8L7K4.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT_BOLD);
        } else if (levelDataBean.getApplicationState() == 3) {
            this.tvLevelText.setVisibility(8);
            this.tvLevelText.setOnClickListener(-$$Lambda$LevelView$QBAcx29pr7VQ7RuIhlaZrWq8s9g.INSTANCE);
        } else {
            this.tvLevelText.setText(charSequence);
            this.tvLevelText.setBackgroundResource(R.drawable.tv_level_creator_bg);
            this.tvLevelText.setTextColor(ContextCompat.getColor(getContext(), R.color.level_btn_text));
            this.tvLevelText.setOnClickListener(-$$Lambda$LevelView$3YUqVDgx2GvRPJh1b_6HyLBJR6g.INSTANCE);
            this.tvLevelText.setTypeface(Typeface.DEFAULT);
        }
    }

    public /* synthetic */ void lambda$initState$0$LevelView(View view) {
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void initStateValue(LevelDataBean levelDataBean) {
        StringBuilder stringBuilder;
        if (levelDataBean.getApplicationState() != 2) {
            CharSequence styleLevelCenterLikeNum;
            String stringBuilder2;
            this.tvWorksGoodNum.setVisibility(0);
            String str = "/";
            if (levelDataBean.getWorksNum() == null || levelDataBean.getWorksNum().size() != 2 || levelDataBean.getLevelList() == null || levelDataBean.getLevelList().size() < 1) {
                styleLevelCenterLikeNum = TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), "作品数量  0/0", "0", "/0", R.color.level_title_text, R.color.level_title_text_60, 24, 18);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("作品数量  ");
                stringBuilder.append(levelDataBean.getWorksNum().get(0));
                stringBuilder.append(str);
                stringBuilder.append(((LevelListBean) levelDataBean.getLevelList().get(1)).getVodNum());
                stringBuilder2 = stringBuilder.toString();
                Context context = getContext();
                stringBuilder = new StringBuilder();
                stringBuilder.append(levelDataBean.getWorksNum().get(0));
                stringBuilder.append("");
                String stringBuilder3 = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(((LevelListBean) levelDataBean.getLevelList().get(1)).getVodNum());
                styleLevelCenterLikeNum = TextStyleUtils.setStyleLevelCenterLikeNum(context, stringBuilder2, stringBuilder3, stringBuilder.toString(), R.color.level_title_text, R.color.level_title_text_60, 24, 18);
            }
            this.tvWorksNum.setText(styleLevelCenterLikeNum);
            if (levelDataBean.getLikesNum() == null || levelDataBean.getLikesNum().size() != 2 || levelDataBean.getLevelList() == null || levelDataBean.getLevelList().size() < 1) {
                levelDataBean = TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), "被赞数  0/0", "0", "/0", R.color.level_title_text, R.color.level_title_text_60, 24, 18);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("被赞数  ");
                stringBuilder.append(MoneyUtils.getGoodsNum(Integer.parseInt((String) levelDataBean.getLikesNum().get(0))));
                stringBuilder.append(str);
                stringBuilder.append(((LevelListBean) levelDataBean.getLevelList().get(1)).getLikeNum());
                String stringBuilder4 = stringBuilder.toString();
                Context context2 = getContext();
                stringBuilder2 = MoneyUtils.getGoodsNum(Integer.parseInt((String) levelDataBean.getLikesNum().get(0)));
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(((LevelListBean) levelDataBean.getLevelList().get(1)).getLikeNum());
                levelDataBean = TextStyleUtils.setStyleLevelCenterLikeNum(context2, stringBuilder4, stringBuilder2, stringBuilder.toString(), R.color.level_title_text, R.color.level_title_text_60, 24, 18);
            }
            this.tvWorksGoodNum.setText(levelDataBean);
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("作品总收益  ");
        stringBuilder.append(MoneyUtils.getRealMoneyCent((long) levelDataBean.getIncome()));
        this.tvWorksNum.setText(TextStyleUtils.setStyleLevelCenterLikeNum(getContext(), stringBuilder.toString(), MoneyUtils.getRealMoneyCent((long) levelDataBean.getIncome()), "", R.color.level_title_text, R.color.level_title_text_60, 24, 18));
        this.tvWorksGoodNum.setVisibility(8);
    }

    public String getVipName(Integer num) {
        String str = "体验卡";
        if (num.intValue() == 0) {
            return str;
        }
        if (num.intValue() == 1) {
            return "月卡";
        }
        if (num.intValue() == 2) {
            return "半年卡";
        }
        if (num.intValue() == 3) {
            return "年卡";
        }
        if (num.intValue() == 4) {
            return "代理员";
        }
        if (num.intValue() == 5) {
            return "推广VIP";
        }
        return num.intValue() == 6 ? "季卡" : str;
    }
}
