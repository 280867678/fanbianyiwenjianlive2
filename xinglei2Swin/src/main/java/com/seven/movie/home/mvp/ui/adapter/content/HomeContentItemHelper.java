package com.seven.movie.home.mvp.ui.adapter.content;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HomeContentItemHelper extends BaseTypeItemHelper {
    public static final int CONTENT_ITEM_SIZE_BIG = 3;
    public static final int CONTENT_ITEM_SIZE_FULL = 1;
    public static final int CONTENT_ITEM_SIZE_HALF = 2;
    public static final int CONTENT_ITEM_SIZE_MEDIUM = 4;
    public static final int CONTENT_ITEM_SIZE_SMALL = 5;
    public static final int CONTENT_ITEM_SIZE_VIDEO = 6;
    public static final int CONTENT_ITEM_SIZE_VIDEO_TITLE = 7;
    public static final int CONTENT_ITEM_TEMPLATE_IMAGE = 1;
    public static final int CONTENT_ITEM_TEMPLATE_LIVE = 3;
    public static final int CONTENT_ITEM_TEMPLATE_MODULE = 2;
    public static final int CONTENT_SPAN_SIZE = 12;
    public static final HomeContentItemHelper$Companion Companion = new HomeContentItemHelper$Companion(null);

    public void check2Full() {
        int groupCount = getGroupCount();
        switch (getCurrentType()) {
            case 1:
            case 2:
            case 3:
            case 7:
                return;
            case 4:
            case 6:
                calculateFull(groupCount, 2);
                return;
            case 5:
                calculateFull(groupCount, 3);
                return;
            default:
                return;
        }
    }
}
