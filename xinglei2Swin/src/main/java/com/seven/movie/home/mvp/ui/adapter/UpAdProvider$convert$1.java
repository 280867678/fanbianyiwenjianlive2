package com.seven.movie.home.mvp.ui.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/home/mvp/ui/adapter/UpAdProvider$convert$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpAdProvider$convert$1 extends HOnClickListener {
    final /* synthetic */ PBootADs $adItem;

    UpAdProvider$convert$1(PBootADs pBootADs, int i) {
        this.$adItem = pBootADs;
        super(i);
    }

    public void onMultiClick(@Nullable View view) {
        EventBus.getDefault().post(this.$adItem, AD.CLICK_BOOT_ADS);
    }
}
