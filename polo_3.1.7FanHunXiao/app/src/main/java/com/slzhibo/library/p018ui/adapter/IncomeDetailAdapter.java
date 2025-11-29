package com.slzhibo.library.p018ui.adapter;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p099b.p100a.p102b.TimeUtils;

/* renamed from: com.slzhibo.library.ui.adapter.IncomeDetailAdapter */
/* loaded from: classes2.dex */
public class IncomeDetailAdapter extends BaseQuickAdapter<IncomeEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f5683a;

    /* renamed from: b */
    public boolean f5684b;

    public IncomeDetailAdapter(int i, int i2, boolean z) {
        super(i);
        this.f5684b = false;
        this.f5683a = i2;
        this.f5684b = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, IncomeEntity incomeEntity) {
        int i;
        Context context;
        int i2;
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_reward_tips, incomeEntity.getFirstLine(this.mContext, this.f5684b)).setText(R$id.tv_reward_time, m16996a(incomeEntity)).setText(R$id.tv_count, m16994a(incomeEntity.getCount(this.f5684b)));
        int i3 = R$id.tv_reward_tips;
        if (this.f5684b || (i2 = this.f5683a) == 4 || i2 == 5 || i2 == 9) {
            context = this.mContext;
            i = R$color.fq_text_black;
        } else {
            context = this.mContext;
            i = R$color.fq_colorPrimary;
        }
        text.setTextColor(i3, ContextCompat.getColor(context, i));
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_logo);
        int i4 = this.f5683a;
        if (i4 == 1 || i4 == 6) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_gift_default);
        } else if (i4 == 3) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_placeholder_avatar);
        } else if (i4 == 2) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 == 5) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 == 8) {
            if (this.f5684b) {
                GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
            } else {
                imageView.setImageResource(incomeEntity.getIconImg());
            }
        } else if (i4 == 9) {
            GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(), R$drawable.fq_ic_placeholder_avatar);
        } else {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_beneficiary);
        if (incomeEntity.hasNobleExtraText(this.f5684b)) {
            textView.setVisibility(0);
            textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.f5684b));
            return;
        }
        textView.setVisibility(8);
    }

    /* renamed from: a */
    public final String m16994a(String str) {
        String str2;
        String str3 = "+";
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            StringBuilder sb = new StringBuilder();
            if (this.f5684b) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            } else {
                sb.append(str3);
                sb.append(0);
            }
            return sb.toString();
        }
        if (this.f5683a != 7) {
            str2 = AppUtils.formatDisplayPrice(str, true);
        } else if (this.f5684b) {
            str2 = str;
        } else {
            str2 = str + this.mContext.getString(R$string.fq_popularity);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f5684b) {
            str3 = "-";
        }
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: a */
    public final String m16996a(IncomeEntity incomeEntity) {
        if (this.f5683a != 8 || !(incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
            int i = this.f5683a;
            if (i == 6 || i == 4 || i == 9) {
                return incomeEntity.formatRecordTime(this.mContext, this.f5684b);
            }
            return TimeUtils.m10214c(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000);
        }
        StringBuilder sb = new StringBuilder();
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
        if (TextUtils.equals(paidLiveIncomeExpenseEntity.getChargeType(), "1")) {
            sb.append(this.mContext.getResources().getStringArray(R$array.fq_charge_type_menu)[1]);
            sb.append("  ");
        }
        if (this.f5684b) {
            sb.append(TimeUtils.m10220a(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000, "MM-dd HH:mm"));
        } else {
            sb.append(TimeUtils.m10220a(NumberUtils.string2long(paidLiveIncomeExpenseEntity.getBeginTime()) * 1000, "MM-dd HH:mm"));
        }
        return sb.toString();
    }
}
