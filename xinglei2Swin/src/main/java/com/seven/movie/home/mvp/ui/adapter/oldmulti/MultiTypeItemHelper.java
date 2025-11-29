package com.seven.movie.home.mvp.ui.adapter.oldmulti;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "CountOfColumn", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MultiTypeItemHelper extends BaseTypeItemHelper {
    public static final MultiTypeItemHelper$Companion Companion = new MultiTypeItemHelper$Companion(null);
    public static final int HOME_GRIDLAYOUT_SPAN = 12;
    public static final int ITEM_TYPE_BASE_TITLE = 99999;
    public static final int ITEM_TYPE_GAME = 11;
    public static final int ITEM_TYPE_HOT_MOVIE = 3;
    public static final int ITEM_TYPE_NEW_MOVIE = 2;
    public static final int ITEM_TYPE_RECOMMEND_MOVIE = 1;
    public static final int ITEM_TYPE_UP_AD = 23;
    public static final int ITEM_TYPE_UP_BANNER = 22;
    public static final int ITEM_TYPE_UP_VIDEO = 21;

    public void check2Full() {
        int groupCount = getGroupCount();
        int currentType = getCurrentType();
        if (currentType == 1) {
            calculateFull(getGroupCount() - 1, 3);
        } else if (currentType == 11) {
            calculateFull(groupCount, 3);
        } else if (currentType != ITEM_TYPE_BASE_TITLE) {
            switch (currentType) {
                case 21:
                case 22:
                case 23:
                    calculateFull(groupCount, 1);
                    return;
                default:
                    calculateFull(groupCount, 2);
                    return;
            }
        }
    }
}
