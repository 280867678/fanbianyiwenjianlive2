package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p115ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.GuardListHeadView */
/* loaded from: classes11.dex */
public class GuardListHeadView extends LinearLayout {
    private ImageView ivAvatar;
    private ImageView ivGender;
    private Context mContext;
    private TextView tvMoney;
    private TextView tvName;
    private UserGradeView userGrade;

    public GuardListHeadView(Context context) {
        super(context);
        initView(context);
    }

    public GuardListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        this.mContext = context;
        LinearLayout.inflate(context, C6128R.C6135layout.fq_layout_head_view_guard_list, this);
        this.ivAvatar = (ImageView) findViewById(C6128R.C6133id.iv_avatar);
        this.tvName = (TextView) findViewById(C6128R.C6133id.tv_name);
        this.tvMoney = (TextView) findViewById(C6128R.C6133id.tv_money);
        this.ivGender = (ImageView) findViewById(C6128R.C6133id.iv_gender);
        this.userGrade = (UserGradeView) findViewById(C6128R.C6133id.user_grade);
    }

    public void initData(List<AnchorEntity> list) {
        if (list != null && list.size() > 0) {
            AnchorEntity anchorEntity = list.get(0);
            if (NumberUtils.string2int(anchorEntity.contribution, 0) == 0) {
                this.tvName.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_gray));
                this.tvName.setText(C6128R.string.fq_text_list_empty_waiting);
                this.ivAvatar.setImageResource(C6128R.C6132drawable.fq_ic_guard_sofa);
                this.tvMoney.setText("");
                this.ivGender.setVisibility(4);
                this.userGrade.setVisibility(4);
                return;
            }
            this.ivGender.setVisibility(0);
            this.userGrade.setVisibility(0);
            this.tvName.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_black));
            GlideUtils.loadAvatar(this.mContext, this.ivAvatar, anchorEntity.avatar, C6128R.C6132drawable.fq_ic_placeholder_avatar);
            this.tvName.setText(anchorEntity.nickname);
            this.ivGender.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
            this.tvMoney.setText(this.mContext.getString(C6128R.string.fq_sl_money_reward, anchorEntity.contribution));
            this.userGrade.initUserGrade(anchorEntity.expGrade);
        }
    }
}
