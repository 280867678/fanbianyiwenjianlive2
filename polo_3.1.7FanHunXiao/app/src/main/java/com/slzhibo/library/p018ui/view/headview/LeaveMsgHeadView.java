package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AwardDetailEntity;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.view.headview.LeaveMsgHeadView */
/* loaded from: classes2.dex */
public class LeaveMsgHeadView extends LinearLayout {

    /* renamed from: b */
    public TextView f7851b;

    /* renamed from: c */
    public TextView f7852c;

    /* renamed from: d */
    public TextView f7853d;

    /* renamed from: e */
    public TextView f7854e;

    /* renamed from: f */
    public TextView f7855f;

    /* renamed from: g */
    public TextView f7856g;

    /* renamed from: h */
    public Context f7857h;

    public LeaveMsgHeadView(Context context) {
        super(context);
        m14525a(context);
    }

    /* renamed from: a */
    public final void m14525a(Context context) {
        this.f7857h = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_leave_msg, this);
        this.f7852c = (TextView) findViewById(R$id.tv_prize_name);
        this.f7853d = (TextView) findViewById(R$id.tv_first_line);
        this.f7854e = (TextView) findViewById(R$id.tv_second_line);
        this.f7851b = (TextView) findViewById(R$id.tv_add_receive_address);
        this.f7855f = (TextView) findViewById(R$id.tv_tips);
        this.f7856g = (TextView) findViewById(R$id.tv_time);
    }

    public void setAddressOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.f7851b.setOnClickListener(onClickListener);
        }
    }

    public LeaveMsgHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14525a(context);
    }

    /* renamed from: a */
    public void m14523a(boolean z, AwardDetailEntity awardDetailEntity) {
        String[] stringArray = getContext().getResources().getStringArray(R$array.fq_write_address_award_tips);
        this.f7855f.setText(z ? stringArray[0] : stringArray[1]);
        m14522a(z, awardDetailEntity.getWinningStatus());
        this.f7856g.setText(m14524a(awardDetailEntity));
        if (z) {
            this.f7852c.setText(awardDetailEntity.getPrizeName());
            this.f7853d.setText(this.f7857h.getString(R$string.fq_hd_room_id, awardDetailEntity.getAnchorName(), awardDetailEntity.getLiveId()));
            this.f7854e.setText(R$string.fq_hd_receive_award_type);
            return;
        }
        this.f7852c.setText(awardDetailEntity.getPrizeName());
        this.f7853d.setText(this.f7857h.getString(R$string.fq_hd_award_detail, awardDetailEntity.getPartDetail()));
        this.f7854e.setText(this.f7857h.getString(R$string.fq_hd_award_type, awardDetailEntity.getDrawTypeDesc()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public void m14522a(boolean z, String str) {
        char c;
        String[] stringArray = getContext().getResources().getStringArray(R$array.fq_write_address_tips);
        String[] stringArray2 = getContext().getResources().getStringArray(R$array.fq_write_address_tips_2);
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (str.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            this.f7851b.setBackgroundResource(z ? R$drawable.fq_hd_award_detail_address_bg : R$drawable.fq_hd_award_detail_address_bg2);
            this.f7851b.setTextColor(getResources().getColor(z ? R$color.fq_hd_lottery_primary : R$color.fq_add_address_color));
            this.f7851b.setText(z ? stringArray[0] : stringArray2[0]);
            this.f7851b.setEnabled(true);
        } else if (c == 1) {
            this.f7851b.setBackgroundResource(R$drawable.fq_hd_award_detail_address_bg2);
            this.f7851b.setTextColor(getResources().getColor(R$color.fq_add_address_color));
            this.f7851b.setText(z ? stringArray[1] : stringArray2[1]);
            this.f7851b.setEnabled(!z);
        } else if (c == 2) {
            this.f7851b.setBackgroundResource(z ? R$drawable.fq_hd_award_detail_address_bg2 : R$drawable.fq_hd_award_detail_address_bg3);
            this.f7851b.setTextColor(getResources().getColor(z ? R$color.fq_add_address_color : R$color.fq_add_address_color_gray));
            this.f7851b.setText(z ? stringArray[2] : stringArray2[2]);
            this.f7851b.setEnabled(false);
        } else if (c == 3) {
            this.f7851b.setBackgroundResource(R$drawable.fq_hd_award_detail_address_bg3);
            this.f7851b.setTextColor(getResources().getColor(R$color.fq_add_address_color_gray));
            this.f7851b.setText(z ? stringArray[3] : stringArray2[3]);
            this.f7851b.setEnabled(false);
        }
    }

    /* renamed from: a */
    public final String m14524a(AwardDetailEntity awardDetailEntity) {
        return C5991i.m1491a(awardDetailEntity.getWinningTime(), "MM月dd日 HH:mm");
    }
}
