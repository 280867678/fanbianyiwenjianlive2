package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.blankj.utilcode.util.C3652az;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.ReceiveGiftRecordEntity;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.NumberUtils;
import java.text.SimpleDateFormat;

/* renamed from: com.tomatolive.library.ui.adapter.GiftRecordAdapter */
/* loaded from: classes5.dex */
public class GiftRecordAdapter extends BaseQuickAdapter<ReceiveGiftRecordEntity, BaseViewHolder> {
    public GiftRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ReceiveGiftRecordEntity receiveGiftRecordEntity) {
        String str = receiveGiftRecordEntity.name + ConstantUtils.PLACEHOLDER_STR_TWO + receiveGiftRecordEntity.description;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)), 0, receiveGiftRecordEntity.name.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)), receiveGiftRecordEntity.name.length() + 1, str.length(), 33);
        baseViewHolder.setText(C14375R.C14378id.tv_gift_time, getOpenTime(receiveGiftRecordEntity.createTime, "yyyy-MM-dd HH:mm")).setText(C14375R.C14378id.tv_gift_desc, spannableString);
    }

    private String getOpenTime(String str, String str2) {
        return C3652az.m58964a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}
