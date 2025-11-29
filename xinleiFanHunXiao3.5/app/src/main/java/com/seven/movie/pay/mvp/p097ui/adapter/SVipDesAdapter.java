package com.seven.movie.pay.mvp.p097ui.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.SVipDesp;
import com.seven.movie.pay.C5080R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/SVipDesp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "type", "", "(I)V", "getType", "()Ljava/lang/Integer;", "setType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "convert", "", "holder", "vipDes", "Companion", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.adapter.SVipDesAdapter */
/* loaded from: classes2.dex */
public final class SVipDesAdapter extends HLWBaseAdapter<SVipDesp, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    private static int from_vip = 1;
    private static int from_wallet = 2;
    @Nullable
    private Integer type;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter$Companion;", "", "()V", "from_vip", "", "getFrom_vip", "()I", "setFrom_vip", "(I)V", "from_wallet", "getFrom_wallet", "setFrom_wallet", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.pay.mvp.ui.adapter.SVipDesAdapter$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getFrom_vip() {
            return SVipDesAdapter.from_vip;
        }

        public final void setFrom_vip(int i) {
            SVipDesAdapter.from_vip = i;
        }

        public final int getFrom_wallet() {
            return SVipDesAdapter.from_wallet;
        }

        public final void setFrom_wallet(int i) {
            SVipDesAdapter.from_wallet = i;
        }
    }

    @Nullable
    public final Integer getType() {
        return this.type;
    }

    public final void setType(@Nullable Integer num) {
        this.type = num;
    }

    public SVipDesAdapter(int i) {
        super(C5080R.C5087layout.item_svip_des);
        this.type = 0;
        this.type = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable SVipDesp sVipDesp) {
        String str;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageResource(C5080R.C5085id.iv_label, sVipDesp != null ? sVipDesp.getIconResId() : C5080R.mipmap.rchg_vip_privil_profile);
        }
        if (hLWBaseViewHolder != null) {
            int i = C5080R.C5085id.tv_name;
            if (sVipDesp == null || (str = sVipDesp.getName()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setText(i, str);
        }
        RoundTextView roundTextView = hLWBaseViewHolder != null ? (RoundTextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_svip) : null;
        boolean z = false;
        if (sVipDesp != null && sVipDesp.isLouFeng()) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C5080R.C5085id.tv_svip, true);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C5080R.C5085id.tv_svip, "楼凤");
            }
            if (roundTextView != null) {
                roundTextView.changeStyle(C5080R.C5088style.gradient_rchg_tag_lf);
            }
        } else if (sVipDesp != null && sVipDesp.isSSvip()) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C5080R.C5085id.tv_svip, true);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C5080R.C5085id.tv_svip, "SSVIP");
            }
            if (roundTextView != null) {
                roundTextView.changeStyle(C5080R.C5088style.gradient_rchg_tag);
            }
        } else if (sVipDesp != null && sVipDesp.isSvip()) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C5080R.C5085id.tv_svip, true);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C5080R.C5085id.tv_svip, "SVIP");
            }
            if (roundTextView != null) {
                roundTextView.changeStyle(C5080R.C5088style.gradient_rchg_tag);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_svip, false);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_open_soon, sVipDesp != null && sVipDesp.isOpenSoon());
        }
        Integer num = this.type;
        int i2 = from_vip;
        if (num != null && num.intValue() == i2) {
            z = true;
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_name, ContextCompat.getColor(this.mContext, z ? C5080R.C5083color.white_transparent_50 : C5080R.C5083color.text_title));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setBackgroundRes(C5080R.C5085id.tv_open_soon, z ? C5080R.C5084drawable.tv_vip_open_soon_bg : C5080R.C5084drawable.tv_vip_open_soon_bg_2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_open_soon, ContextCompat.getColor(this.mContext, z ? C5080R.C5083color.white_transparent_70 : C5080R.C5083color.public_white));
        }
    }
}
