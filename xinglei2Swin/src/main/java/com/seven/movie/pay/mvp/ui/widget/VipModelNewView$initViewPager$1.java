package com.seven.movie.pay.mvp.ui.widget;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/pay/mvp/ui/widget/VipModelNewView$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VipModelNewView$initViewPager$1 implements OnPageChangeListener {
    final /* synthetic */ VipModelNewView this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    VipModelNewView$initViewPager$1(VipModelNewView vipModelNewView) {
        this.this$0 = vipModelNewView;
    }

    public void onPageSelected(int i) {
        VIPListInfop access$getVipListInfop$p = this.this$0.vipListInfop;
        VIPInfop vIPInfop = null;
        if ((access$getVipListInfop$p != null ? access$getVipListInfop$p.getVipDTOList() : null) != null) {
            List vipDTOList;
            access$getVipListInfop$p = this.this$0.vipListInfop;
            if (access$getVipListInfop$p != null) {
                vipDTOList = access$getVipListInfop$p.getVipDTOList();
                if (vipDTOList != null && vipDTOList.size() == 0) {
                    return;
                }
            }
            access$getVipListInfop$p = this.this$0.vipListInfop;
            if (access$getVipListInfop$p != null) {
                vipDTOList = access$getVipListInfop$p.getVipDTOList();
                if (vipDTOList != null) {
                    vIPInfop = (VIPInfop) vipDTOList.get(i);
                }
            }
            this.this$0.setSvipTipsData(vIPInfop);
            i = this.this$0.onVipListener;
            if (i != 0) {
                Intrinsics.checkNotNull(vIPInfop);
                i.onVipSelectData(vIPInfop);
            }
        }
    }
}
