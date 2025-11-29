package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.AwardsHistoryAdapter */
/* loaded from: classes2.dex */
public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5665a;

    public AwardsHistoryAdapter(boolean z, int i) {
        super(i);
        this.f5665a = true;
        this.f5665a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        baseViewHolder.setText(R$id.tv_nickname, this.f5665a ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName()).setText(R$id.tv_award, this.f5665a ? awardHistoryEntity.getPrizeName() : C5991i.m1491a(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setText(R$id.tv_status, m17072b(awardHistoryEntity)).setText(R$id.tv_time, C5991i.m1491a(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setGone(R$id.tv_time, this.f5665a);
        baseViewHolder.setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, m17074a(awardHistoryEntity)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public final String m17072b(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_given_award_status);
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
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
            return stringArray[0];
        }
        if (c == 1) {
            return this.f5665a ? stringArray[1] : this.mContext.getString(R$string.fq_ly_to_be_delivered);
        }
        if (c != 2) {
            return c != 3 ? "" : stringArray[3];
        }
        return stringArray[2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    /* renamed from: a */
    public final int m17074a(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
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
            return R$color.statusColorRed;
        }
        if (c == 1) {
            return R$color.statusColorYellow;
        }
        if (c == 2) {
            return R$color.statusColorGreen;
        }
        if (c != 3) {
            return R$color.fq_text_black;
        }
        return R$color.statusColorGrey;
    }
}
