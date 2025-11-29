package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

public class IncomeDetailAdapter extends BaseQuickAdapter<IncomeEntity, BaseViewHolder> {
    private boolean isExpend = false;
    private int type;

    public IncomeDetailAdapter(int i, int i2) {
        super(i);
        this.type = i2;
    }

    public IncomeDetailAdapter(int i, int i2, boolean z) {
        super(i);
        this.type = i2;
        this.isExpend = z;
    }

    protected void convert(BaseViewHolder baseViewHolder, IncomeEntity incomeEntity) {
        Context context;
        int i;
        ImageView imageView;
        TextView textView;
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_reward_tips, incomeEntity.getFirstLine(this.mContext, this.isExpend)).setText(R.id.tv_reward_time, getTimeStr(incomeEntity)).setText(R.id.tv_count, formatCount(incomeEntity.getCount(this.isExpend)));
        int i2 = R.id.tv_reward_tips;
        if (!this.isExpend) {
            int i3 = this.type;
            if (!(i3 == 4 || i3 == 5 || i3 == 9)) {
                if (i3 != 10) {
                    context = this.mContext;
                    i = R.color.fq_colorRed;
                    text.setTextColor(i2, ContextCompat.getColor(context, i));
                    imageView = (ImageView) baseViewHolder.getView(R.id.iv_logo);
                    i2 = this.type;
                    if (i2 != 1) {
                        if (i2 == 6) {
                            if (i2 == 3) {
                                GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
                            } else if (i2 == 2) {
                                imageView.setImageResource(incomeEntity.getIconImg());
                            } else if (i2 == 5) {
                                imageView.setImageResource(incomeEntity.getIconImg());
                            } else if (i2 != 8) {
                                if (this.isExpend) {
                                    imageView.setImageResource(incomeEntity.getIconImg());
                                } else {
                                    GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
                                }
                            } else if (i2 == 9) {
                                GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
                            } else if (i2 != 10) {
                                GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(this.isExpend), R.drawable.fq_ic_placeholder_avatar);
                            } else {
                                imageView.setVisibility(8);
                            }
                            textView = (TextView) baseViewHolder.getView(R.id.tv_beneficiary);
                            if (incomeEntity.hasNobleExtraText(this.isExpend)) {
                                textView.setVisibility(8);
                                return;
                            }
                            textView.setVisibility(0);
                            textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
                        }
                    }
                    GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_gift_default);
                    textView = (TextView) baseViewHolder.getView(R.id.tv_beneficiary);
                    if (incomeEntity.hasNobleExtraText(this.isExpend)) {
                        textView.setVisibility(8);
                        return;
                    }
                    textView.setVisibility(0);
                    textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
                }
            }
        }
        context = this.mContext;
        i = R.color.fq_text_black;
        text.setTextColor(i2, ContextCompat.getColor(context, i));
        imageView = (ImageView) baseViewHolder.getView(R.id.iv_logo);
        i2 = this.type;
        if (i2 != 1) {
            if (i2 == 6) {
                if (i2 == 3) {
                    GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
                } else if (i2 == 2) {
                    imageView.setImageResource(incomeEntity.getIconImg());
                } else if (i2 == 5) {
                    imageView.setImageResource(incomeEntity.getIconImg());
                } else if (i2 != 8) {
                    if (i2 == 9) {
                        GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_placeholder_avatar);
                    } else if (i2 != 10) {
                        imageView.setVisibility(8);
                    } else {
                        GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl(this.isExpend), R.drawable.fq_ic_placeholder_avatar);
                    }
                } else if (this.isExpend) {
                    imageView.setImageResource(incomeEntity.getIconImg());
                } else {
                    GlideUtils.loadAvatar(this.mContext, imageView, incomeEntity.getImgUrl());
                }
                textView = (TextView) baseViewHolder.getView(R.id.tv_beneficiary);
                if (incomeEntity.hasNobleExtraText(this.isExpend)) {
                    textView.setVisibility(0);
                    textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
                }
                textView.setVisibility(8);
                return;
            }
        }
        GlideUtils.loadImage(this.mContext, imageView, incomeEntity.getImgUrl(), R.drawable.fq_ic_gift_default);
        textView = (TextView) baseViewHolder.getView(R.id.tv_beneficiary);
        if (incomeEntity.hasNobleExtraText(this.isExpend)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(incomeEntity.getNobleExtraText(this.mContext, this.isExpend));
    }

    private String formatCount(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = Marker.ANY_NON_NULL_MARKER;
        if (!isEmpty) {
            if (!TextUtils.equals(str, "0")) {
                StringBuilder stringBuilder;
                if (this.type != 7) {
                    str = AppUtils.formatDisplayPrice(str, true);
                } else if (this.isExpend) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    str = stringBuilder.toString();
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(this.mContext.getString(R.string.fq_popularity));
                    str = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                if (this.isExpend) {
                    str2 = HelpFormatter.DEFAULT_OPT_PREFIX;
                }
                stringBuilder.append(str2);
                stringBuilder.append(str);
                return stringBuilder.toString();
            }
        }
        str = new StringBuilder();
        if (this.isExpend) {
            str.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        } else {
            str.append(str2);
            str.append(0);
        }
        return str.toString();
    }

    private String getTimeStr(IncomeEntity incomeEntity) {
        if (this.type == 8 && (incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
            StringBuilder stringBuilder = new StringBuilder();
            PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
            if (TextUtils.equals(paidLiveIncomeExpenseEntity.getChargeType(), "1")) {
                stringBuilder.append(this.mContext.getResources().getStringArray(R.array.fq_charge_type_menu)[1]);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_TWO);
            }
            boolean z = this.isExpend;
            String str = DateUtils.C_DATE_PATTON_DATE_CHINA_11;
            if (z) {
                stringBuilder.append(TimeUtils.millis2String(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000, str));
            } else {
                stringBuilder.append(TimeUtils.millis2String(NumberUtils.string2long(paidLiveIncomeExpenseEntity.getBeginTime()) * 1000, str));
            }
            return stringBuilder.toString();
        }
        int i = this.type;
        if (!(i == 6 || i == 4 || i == 9)) {
            if (i != 10) {
                return TimeUtils.millis2String(NumberUtils.string2long(incomeEntity.getRecordTime()) * 1000);
            }
        }
        return incomeEntity.formatRecordTime(this.mContext, this.isExpend);
    }
}
