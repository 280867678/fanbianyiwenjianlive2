package com.seven.movie.home.mvp.ui.fragment;

import com.common.use.util.ArrayUtils;
import com.ms.banner.holder.BannerData;
import com.ms.banner.listener.OnBannerClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import java.util.List;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012 \u0010\u0002\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0006*\u000b\u0012\u0002\b\u0003\u0018\u00010\u0005¨\u0006\u00010\u0003¨\u0006\u00012\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "mutableList", "", "", "", "kotlin.jvm.PlatformType", "position", "", "onBannerClick"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes12.dex */
final class NewerHomeFragment$setBannerData$1 implements OnBannerClickListener {
    public static final NewerHomeFragment$setBannerData$1 INSTANCE = new NewerHomeFragment$setBannerData$1();

    NewerHomeFragment$setBannerData$1() {
    }

    @Override // com.ms.banner.listener.OnBannerClickListener
    public final void onBannerClick(List<Object> list, int i) {
        if (!ArrayUtils.hasNotItem(list, i)) {
            Object obj = list.get(i);
            if (obj != null) {
                EventBus.getDefault().post(((BannerData) obj).getData(), EventBusHub.AD.CLICK_BOOT_ADS);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ms.banner.holder.BannerData<*>");
        }
    }
}
