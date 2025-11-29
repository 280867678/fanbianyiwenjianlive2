package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.NumberUtils;

/* renamed from: com.tomatolive.library.ui.view.custom.UserGradeView */
/* loaded from: classes5.dex */
public class UserGradeView extends RelativeLayout {
    private boolean isSmallIcon;
    private boolean isWhiteStroke;
    private Context mContext;
    private TextView tvGrade;

    public UserGradeView(Context context) {
        this(context, null);
    }

    public UserGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isWhiteStroke = false;
        this.isSmallIcon = false;
        this.mContext = context;
        initView();
    }

    private void initView() {
        inflate(this.mContext, C14375R.C14379layout.fq_layout_user_grade, this);
        this.tvGrade = (TextView) findViewById(C14375R.C14378id.tv_grade);
        AppUtils.formatTvNumTypeface(this.mContext, this.tvGrade, "");
    }

    public void initUserGrade(String str) {
        initUserGrade(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    public void initUserGradeMsg(String str, boolean z) {
        this.isWhiteStroke = z;
        initUserGrade(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    public void initUserGrade(int i) {
        this.tvGrade.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(this.isWhiteStroke, i));
        setTextViewDrawable(AppUtils.getUserGradeIconResource(this.isSmallIcon, i));
        this.tvGrade.setText(String.valueOf(i));
    }

    private void setTextViewDrawable(@AbstractC0242p int i) {
        this.tvGrade.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.mContext, i), (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
