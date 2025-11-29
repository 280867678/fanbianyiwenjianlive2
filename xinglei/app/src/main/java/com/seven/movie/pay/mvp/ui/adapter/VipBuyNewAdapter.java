package com.seven.movie.pay.mvp.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\b¨\u0006!"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/adapter/VipBuyNewAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "HALF_YEAR_ID", "", "getHALF_YEAR_ID", "()I", "MONTH_ID", "getMONTH_ID", "PROMOTION_ID", "getPROMOTION_ID", "QUARTER_ID", "getQUARTER_ID", "SVIP_HALF_YEAR_ID", "getSVIP_HALF_YEAR_ID", "setSVIP_HALF_YEAR_ID", "(I)V", "SVIP_YEAR_ID", "getSVIP_YEAR_ID", "setSVIP_YEAR_ID", "YEAR_ID", "getYEAR_ID", "convert", "", "holder", "data", "getBgId", "level", "getSvipIcon", "isSvip", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class VipBuyNewAdapter extends BaseQuickAdapter<VIPInfop, HLWBaseViewHolder> {
    private final int PROMOTION_ID = 900;
    private final int MONTH_ID = 600;
    private final int QUARTER_ID = 650;
    private final int HALF_YEAR_ID = 700;
    private final int YEAR_ID = 800;
    private int SVIP_YEAR_ID = 820;
    private int SVIP_HALF_YEAR_ID = 810;

    public VipBuyNewAdapter() {
        super(R.layout.item_vip_buy_new);
    }

    public final int getPROMOTION_ID() {
        return this.PROMOTION_ID;
    }

    public final int getMONTH_ID() {
        return this.MONTH_ID;
    }

    public final int getQUARTER_ID() {
        return this.QUARTER_ID;
    }

    public final int getHALF_YEAR_ID() {
        return this.HALF_YEAR_ID;
    }

    public final int getYEAR_ID() {
        return this.YEAR_ID;
    }

    public final int getSVIP_YEAR_ID() {
        return this.SVIP_YEAR_ID;
    }

    public final void setSVIP_YEAR_ID(int i) {
        this.SVIP_YEAR_ID = i;
    }

    public final int getSVIP_HALF_YEAR_ID() {
        return this.SVIP_HALF_YEAR_ID;
    }

    public final void setSVIP_HALF_YEAR_ID(int i) {
        this.SVIP_HALF_YEAR_ID = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
        if ((r6 != null ? r6.getGiveAwayQuantity() : 0) > 0) goto L_0x0018;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void convert(@org.jetbrains.annotations.Nullable com.seven.movie.commonres.recyclerview.HLWBaseViewHolder r5, @org.jetbrains.annotations.Nullable com.seven.movie.commonservice.pay.bean.rep.VIPInfop r6) {
        /*
            r4 = this;
            r0 = 1
            if (r6 == 0) goto L_0x0008
            boolean r1 = r6.isHasFirstPay()
            goto L_0x0009
        L_0x0008:
            r1 = 1
        L_0x0009:
            r2 = 0
            if (r1 != 0) goto L_0x0017
            if (r6 == 0) goto L_0x0013
            int r1 = r6.getGiveAwayQuantity()
            goto L_0x0014
        L_0x0013:
            r1 = 0
        L_0x0014:
            if (r1 <= 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r0 = 0
        L_0x0018:
            if (r5 == 0) goto L_0x001f
            int r1 = com.seven.movie.pay.R.id.iv_first_charge
            r5.setGone(r1, r0)
        L_0x001f:
            r0 = 0
            if (r5 == 0) goto L_0x002f
            int r1 = com.seven.movie.pay.R.id.tv_name
            if (r6 == 0) goto L_0x002b
            java.lang.String r3 = r6.getName()
            goto L_0x002c
        L_0x002b:
            r3 = r0
        L_0x002c:
            r5.setText(r1, r3)
        L_0x002f:
            if (r5 == 0) goto L_0x003e
            int r1 = com.seven.movie.pay.R.id.tv_vip_name
            if (r6 == 0) goto L_0x003a
            java.lang.String r3 = r6.getSubtitle()
            goto L_0x003b
        L_0x003a:
            r3 = r0
        L_0x003b:
            r5.setText(r1, r3)
        L_0x003e:
            if (r5 == 0) goto L_0x004d
            int r1 = com.seven.movie.pay.R.id.tv_activity
            if (r6 == 0) goto L_0x0049
            java.lang.String r3 = r6.getVipRemark()
            goto L_0x004a
        L_0x0049:
            r3 = r0
        L_0x004a:
            r5.setText(r1, r3)
        L_0x004d:
            if (r5 == 0) goto L_0x0061
            int r1 = com.seven.movie.pay.R.id.ll_bg
            if (r6 == 0) goto L_0x0058
            int r3 = r6.getLevel()
            goto L_0x005a
        L_0x0058:
            int r3 = r4.MONTH_ID
        L_0x005a:
            int r3 = r4.getBgId(r3)
            r5.setBackgroundRes(r1, r3)
        L_0x0061:
            if (r5 == 0) goto L_0x0075
            int r1 = com.seven.movie.pay.R.id.iv_svip
            if (r6 == 0) goto L_0x006c
            int r3 = r6.getLevel()
            goto L_0x006e
        L_0x006c:
            int r3 = r4.MONTH_ID
        L_0x006e:
            int r3 = r4.getSvipIcon(r3)
            r5.setImageResource(r1, r3)
        L_0x0075:
            if (r5 == 0) goto L_0x008c
            int r1 = com.seven.movie.pay.R.id.tv_price
            if (r6 == 0) goto L_0x0084
            int r3 = r6.getSalePrice()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0085
        L_0x0084:
            r3 = r0
        L_0x0085:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r5.setText(r1, r3)
        L_0x008c:
            if (r6 == 0) goto L_0x009d
            int r6 = r6.getBuyPrice()
            if (r5 == 0) goto L_0x009d
            int r1 = com.seven.movie.pay.R.id.tv_old_price
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r5.setText(r1, r6)
        L_0x009d:
            if (r5 == 0) goto L_0x00a8
            int r6 = com.seven.movie.pay.R.id.tv_old_price
            android.view.View r6 = r5.getView(r6)
            r0 = r6
            com.seven.movie.commonres.widget.MiddleLineTextView r0 = (com.seven.movie.commonres.widget.MiddleLineTextView) r0
        L_0x00a8:
            if (r0 == 0) goto L_0x00b5
            android.content.Context r6 = r4.mContext
            int r1 = com.seven.movie.pay.R.color.white_transparent_50
            int r6 = androidx.core.content.ContextCompat.getColor(r6, r1)
            r0.setColor(r6)
        L_0x00b5:
            if (r5 == 0) goto L_0x00bc
            int r6 = com.seven.movie.pay.R.id.tv_time
            r5.setGone(r6, r2)
        L_0x00bc:
            if (r5 == 0) goto L_0x00c3
            int r6 = com.seven.movie.pay.R.id.fl_discount_price
            r5.setGone(r6, r2)
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.pay.mvp.ui.adapter.VipBuyNewAdapter.convert(com.seven.movie.commonres.recyclerview.HLWBaseViewHolder, com.seven.movie.commonservice.pay.bean.rep.VIPInfop):void");
    }

    private final int getBgId(int i) {
        if (i == this.SVIP_YEAR_ID) {
            return R.mipmap.rchg_vip_card_bg_svip;
        }
        if (i == this.SVIP_HALF_YEAR_ID) {
            return R.mipmap.rchg_vip_card_bg_svip;
        }
        if (i == this.YEAR_ID) {
            return R.mipmap.rchg_vip_card_bg_vip;
        }
        if (i == this.HALF_YEAR_ID) {
            return R.mipmap.rchg_vip_card_bg_vip;
        }
        if (i == this.QUARTER_ID) {
            return R.mipmap.rchg_vip_card_bg_vip;
        }
        if (i == this.MONTH_ID) {
            return R.mipmap.rchg_vip_card_bg_vip;
        }
        return R.mipmap.rchg_vip_card_bg_vip;
    }

    private final boolean isSvip(int i) {
        if (i == this.SVIP_YEAR_ID || i == this.SVIP_HALF_YEAR_ID) {
            return true;
        }
        if (!(i == this.YEAR_ID || i == this.HALF_YEAR_ID || i == this.QUARTER_ID || i != this.MONTH_ID)) {
        }
        return false;
    }

    public final int getSvipIcon(int i) {
        if (isSvip(i)) {
            return R.mipmap.rchg_vip_tag_svip;
        }
        return R.mipmap.rchg_vip_tag_vip;
    }
}
