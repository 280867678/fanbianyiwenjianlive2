package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ReceiveGiftRecordEntity;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;
import p067e.p099b.p100a.p102b.TimeUtils;

/* renamed from: com.slzhibo.library.ui.adapter.GiftRecordAdapter */
/* loaded from: classes2.dex */
public class GiftRecordAdapter extends BaseQuickAdapter<ReceiveGiftRecordEntity, BaseViewHolder> {
    public GiftRecordAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReceiveGiftRecordEntity receiveGiftRecordEntity) {
        String str = receiveGiftRecordEntity.name + "  " + receiveGiftRecordEntity.description;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_colorPrimary)), 0, receiveGiftRecordEntity.name.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite)), receiveGiftRecordEntity.name.length() + 1, str.length(), 33);
        baseViewHolder.setText(R$id.tv_gift_time, m17042a(receiveGiftRecordEntity.createTime, "yyyy-MM-dd HH:mm")).setText(R$id.tv_gift_desc, spannableString);
    }

    /* renamed from: a */
    public final String m17042a(String str, String str2) {
        return TimeUtils.m10219a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}
