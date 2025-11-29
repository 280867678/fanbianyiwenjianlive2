package com.seven.movie.home.mvp.ui.adapter.live;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LiveTypeItemHelper extends BaseTypeItemHelper {
    public static final LiveTypeItemHelper$Companion Companion = new LiveTypeItemHelper$Companion(null);
    public static final int LIVE_ITEM_CONTENT = 1;
    public static final int LIVE_ITEM_MORE = 2;
    public static final int LIVE_ITEM_RANK = 0;
    public static final int LIVE_SPAN_COUNT = 12;

    public void check2Full() {
        int groupCount = getGroupCount();
        int currentType = getCurrentType();
        if (currentType == 0) {
            calculateFull(groupCount, 1);
        } else if (currentType == 1) {
            calculateFull(groupCount, 2);
        }
    }
}
