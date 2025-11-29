package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.picker.ImageSet;

/* renamed from: com.slzhibo.library.ui.view.custom.NobilityOpenTopNoticeView */
/* loaded from: classes2.dex */
public class NobilityOpenTopNoticeView extends LinearLayout {

    /* renamed from: b */
    public ImageView f6310b;

    /* renamed from: c */
    public ImageView f6311c;

    /* renamed from: d */
    public TextView f6312d;

    /* renamed from: e */
    public Context f6313e;

    public NobilityOpenTopNoticeView(Context context) {
        super(context);
        m16165a(context);
    }

    /* renamed from: a */
    public final void m16165a(Context context) {
        this.f6313e = context;
        LinearLayout.inflate(context, R$layout.fq_layout_nobility_open_top_notice, this);
        this.f6310b = (ImageView) findViewById(R$id.iv_badge_left);
        this.f6311c = (ImageView) findViewById(R$id.iv_badge_right);
        this.f6312d = (TextView) findViewById(R$id.tv_notice_tips);
    }

    @DrawableRes
    /* renamed from: b */
    public final int m16163b(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_open_roll_1_right;
            case 2:
                return R$drawable.fq_ic_nobility_open_roll_2_right;
            case 3:
                return R$drawable.fq_ic_nobility_open_roll_3_right;
            case 4:
                return R$drawable.fq_ic_nobility_open_roll_4_right;
            case 5:
                return R$drawable.fq_ic_nobility_open_roll_5_right;
            case 6:
                return R$drawable.fq_ic_nobility_open_roll_6_right;
            case 7:
                return R$drawable.fq_ic_nobility_open_roll_7_right;
            default:
                return R$drawable.fq_ic_nobility_open_roll_1_right;
        }
    }

    @DrawableRes
    /* renamed from: c */
    public final int m16162c(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_shape_nobility_open_notice_bg_1;
            case 2:
                return R$drawable.fq_shape_nobility_open_notice_bg_2;
            case 3:
                return R$drawable.fq_shape_nobility_open_notice_bg_3;
            case 4:
                return R$drawable.fq_shape_nobility_open_notice_bg_4;
            case 5:
                return R$drawable.fq_shape_nobility_open_notice_bg_5;
            case 6:
                return R$drawable.fq_shape_nobility_open_notice_bg_6;
            case 7:
                return R$drawable.fq_shape_nobility_open_notice_bg_7;
            default:
                return R$drawable.fq_shape_nobility_open_notice_bg_1;
        }
    }

    public NobilityOpenTopNoticeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m16165a(context);
    }

    /* renamed from: a */
    public void m16164a(SocketMessageEvent.ResultData resultData, String str) {
        int i = resultData.nobilityType;
        this.f6310b.setImageResource(m16166a(i));
        this.f6311c.setImageResource(m16163b(i));
        this.f6312d.setBackgroundResource(m16162c(i));
        String nobilityBadgeName = AppUtils.getNobilityBadgeName(this.f6313e, i);
        String string = TextUtils.equals(resultData.type, "2") ? this.f6313e.getString(R$string.fq_nobility_renewal, nobilityBadgeName) : this.f6313e.getString(R$string.fq_nobility_opened, nobilityBadgeName);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.userName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.anchorName);
        if (i == 7) {
            this.f6312d.setTextColor(ContextCompat.getColor(this.f6313e, R$color.fq_nobility_badge_7_open_tips));
            if (TextUtils.equals(resultData.forwardLiveId, ImageSet.ID_ALL_MEDIA)) {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_2_3, formatUserNickName, string)));
            } else if (TextUtils.equals(resultData.forwardLiveId, str)) {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_2_2, formatUserNickName, string)));
            } else {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_2, formatUserNickName, formatUserNickName2, string)));
            }
        } else {
            this.f6312d.setTextColor(ContextCompat.getColor(this.f6313e, R$color.fq_text_white_color));
            if (TextUtils.equals(resultData.forwardLiveId, ImageSet.ID_ALL_MEDIA)) {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_1_3, formatUserNickName, string)));
            } else if (TextUtils.equals(resultData.forwardLiveId, str)) {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_1_2, formatUserNickName, string)));
            } else {
                this.f6312d.setText(Html.fromHtml(this.f6313e.getString(R$string.fq_nobility_open_notice_tips_1, formatUserNickName, formatUserNickName2, string)));
            }
        }
    }

    @DrawableRes
    /* renamed from: a */
    public final int m16166a(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_open_roll_1_left;
            case 2:
                return R$drawable.fq_ic_nobility_open_roll_2_left;
            case 3:
                return R$drawable.fq_ic_nobility_open_roll_3_left;
            case 4:
                return R$drawable.fq_ic_nobility_open_roll_4_left;
            case 5:
                return R$drawable.fq_ic_nobility_open_roll_5_left;
            case 6:
                return R$drawable.fq_ic_nobility_open_roll_6_left;
            case 7:
                return R$drawable.fq_ic_nobility_open_roll_7_left;
            default:
                return R$drawable.fq_ic_nobility_open_roll_1_left;
        }
    }
}
