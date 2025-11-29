package com.tomatolive.library.p400ui.adapter;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import com.blankj.utilcode.util.C3652az;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.IncomeEntity;
import com.tomatolive.library.model.PaidLiveIncomeExpenseEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.xiaomi.mipush.sdk.C16737c;
import org.slf4j.Marker;

/* renamed from: com.tomatolive.library.ui.adapter.IncomeDetailAdapter */
/* loaded from: classes5.dex */
public class IncomeDetailAdapter extends BaseQuickAdapter<IncomeEntity, BaseViewHolder> {
    private boolean isExpend;
    private int type;

    public IncomeDetailAdapter(int i, int i2) {
        super(i);
        this.isExpend = false;
        this.type = i2;
    }

    public IncomeDetailAdapter(int i, int i2, boolean z) {
        super(i);
        this.isExpend = false;
        this.type = i2;
        this.isExpend = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, IncomeEntity incomeEntity) {
        int i;
        Context context;
        int i2;
        BaseViewHolder text = baseViewHolder.setText(C14375R.C14378id.tv_reward_tips, incomeEntity.getFirstLine(this.mContext, this.isExpend)).setText(C14375R.C14378id.tv_reward_time, getTimeStr(incomeEntity)).setText(C14375R.C14378id.tv_count, formatCount(incomeEntity.getCount(this.isExpend)));
        int i3 = C14375R.C14378id.tv_reward_tips;
        if (this.isExpend || (i2 = this.type) == 4 || i2 == 5) {
            context = this.mContext;
            i = C14375R.color.fq_text_black;
        } else {
            context = this.mContext;
            i = C14375R.color.fq_colorPrimary;
        }
        text.setTextColor(i3, ContextCompat.getColor(context, i));
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_logo);
        int i4 = this.type;
        if (i4 == 1 || i4 == 6) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), C14375R.C14377drawable.fq_ic_gift_default);
        } else if (i4 == 3) {
            GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), C14375R.C14377drawable.fq_ic_placeholder_avatar);
        } else if (i4 == 2) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 == 5) {
            imageView.setImageResource(incomeEntity.getIconImg());
        } else if (i4 != 8) {
            imageView.setVisibility(8);
        } else if (this.isExpend) {
            GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
        } else {
            imageView.setImageResource(incomeEntity.getIconImg());
        }
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_beneficiary);
        if (incomeEntity.hasNobleExtraText(this.isExpend)) {
            textView.setVisibility(0);
            textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
            return;
        }
        textView.setVisibility(8);
    }

    private String formatCount(String str) {
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        String str3 = Marker.ANY_NON_NULL_MARKER;
        if (isEmpty || TextUtils.equals(str, "0")) {
            StringBuilder sb = new StringBuilder();
            if (this.isExpend) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            } else {
                sb.append(str3);
                sb.append(0);
            }
            return sb.toString();
        }
        if (this.type != 7) {
            str2 = AppUtils.formatDisplayPrice(str, false);
        } else if (this.isExpend) {
            str2 = str;
        } else {
            str2 = str + this.mContext.getString(C14375R.string.fq_popularity);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.isExpend) {
            str3 = C16737c.f52603s;
        }
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    private String getTimeStr(IncomeEntity incomeEntity) {
        if (this.type != 8 || !(incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
            int i = this.type;
            if (i == 6 || i == 4) {
                return incomeEntity.formatRecordTime(this.mContext, this.isExpend);
            }
            return C3652az.m58968a(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000);
        }
        StringBuilder sb = new StringBuilder();
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
        if (TextUtils.equals(paidLiveIncomeExpenseEntity.getChargeType(), "1")) {
            sb.append(this.mContext.getResources().getStringArray(C14375R.array.fq_charge_type_menu)[1]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_TWO);
        }
        if (this.isExpend) {
            sb.append(C3652az.m58965a(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000, JCCoreInterface.TIME_FORMAT_MMddHHmm));
        } else {
            sb.append(C3652az.m58965a(NumberUtils.string2long(paidLiveIncomeExpenseEntity.getBeginTime()) * 1000, JCCoreInterface.TIME_FORMAT_MMddHHmm));
        }
        return sb.toString();
    }
}
