package com.seven.movie.pay.mvp.ui.adapter;

import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u0006XD¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\b¨\u0006!"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/adapter/VipBuyNewAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "HALF_YEAR_ID", "", "getHALF_YEAR_ID", "()I", "MONTH_ID", "getMONTH_ID", "PROMOTION_ID", "getPROMOTION_ID", "QUARTER_ID", "getQUARTER_ID", "SVIP_HALF_YEAR_ID", "getSVIP_HALF_YEAR_ID", "setSVIP_HALF_YEAR_ID", "(I)V", "SVIP_YEAR_ID", "getSVIP_YEAR_ID", "setSVIP_YEAR_ID", "YEAR_ID", "getYEAR_ID", "convert", "", "holder", "data", "getBgId", "level", "getSvipIcon", "isSvip", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VipBuyNewAdapter extends BaseQuickAdapter<VIPInfop, HLWBaseViewHolder> {
    private final int HALF_YEAR_ID = 700;
    private final int MONTH_ID = 600;
    private final int PROMOTION_ID = 900;
    private final int QUARTER_ID = 650;
    private int SVIP_HALF_YEAR_ID = 810;
    private int SVIP_YEAR_ID = 820;
    private final int YEAR_ID = 800;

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

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable VIPInfop vIPInfop) {
        MiddleLineTextView middleLineTextView;
        boolean z = true;
        if (!(vIPInfop != null ? vIPInfop.isHasFirstPay() : true)) {
            if ((vIPInfop != null ? vIPInfop.getGiveAwayQuantity() : 0) > 0) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.iv_first_charge, z);
                }
                middleLineTextView = null;
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_name, vIPInfop == null ? vIPInfop.getName() : null);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_vip_name, vIPInfop == null ? vIPInfop.getSubtitle() : null);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_activity, vIPInfop == null ? vIPInfop.getVipRemark() : null);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setBackgroundRes(R.id.ll_bg, getBgId(vIPInfop == null ? vIPInfop.getLevel() : this.MONTH_ID));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setImageResource(R.id.iv_svip, getSvipIcon(vIPInfop == null ? vIPInfop.getLevel() : this.MONTH_ID));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_price, String.valueOf(vIPInfop == null ? Integer.valueOf(vIPInfop.getSalePrice()) : null));
                }
                if (vIPInfop != null) {
                    vIPInfop = vIPInfop.getBuyPrice();
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setText(R.id.tv_old_price, String.valueOf(vIPInfop));
                    }
                }
                if (hLWBaseViewHolder != null) {
                    middleLineTextView = (MiddleLineTextView) hLWBaseViewHolder.getView(R.id.tv_old_price);
                }
                if (middleLineTextView != null) {
                    middleLineTextView.setColor(ContextCompat.getColor(this.mContext, R.color.white_transparent_50));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.tv_time, false);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.fl_discount_price, false);
                }
            }
        }
        z = false;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.iv_first_charge, z);
        }
        middleLineTextView = null;
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_name, vIPInfop == null ? vIPInfop.getName() : null);
        }
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_vip_name, vIPInfop == null ? vIPInfop.getSubtitle() : null);
        }
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_activity, vIPInfop == null ? vIPInfop.getVipRemark() : null);
        }
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setBackgroundRes(R.id.ll_bg, getBgId(vIPInfop == null ? vIPInfop.getLevel() : this.MONTH_ID));
        }
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setImageResource(R.id.iv_svip, getSvipIcon(vIPInfop == null ? vIPInfop.getLevel() : this.MONTH_ID));
        }
        if (hLWBaseViewHolder != null) {
            if (vIPInfop == null) {
            }
            hLWBaseViewHolder.setText(R.id.tv_price, String.valueOf(vIPInfop == null ? Integer.valueOf(vIPInfop.getSalePrice()) : null));
        }
        if (vIPInfop != null) {
            vIPInfop = vIPInfop.getBuyPrice();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(R.id.tv_old_price, String.valueOf(vIPInfop));
            }
        }
        if (hLWBaseViewHolder != null) {
            middleLineTextView = (MiddleLineTextView) hLWBaseViewHolder.getView(R.id.tv_old_price);
        }
        if (middleLineTextView != null) {
            middleLineTextView.setColor(ContextCompat.getColor(this.mContext, R.color.white_transparent_50));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_time, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.fl_discount_price, false);
        }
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
        return (i == this.YEAR_ID || i == this.HALF_YEAR_ID || i == this.QUARTER_ID || i != this.MONTH_ID) ? false : false;
    }

    public final int getSvipIcon(int i) {
        if (isSvip(i) != 0) {
            return R.mipmap.rchg_vip_tag_svip;
        }
        return R.mipmap.rchg_vip_tag_vip;
    }
}
