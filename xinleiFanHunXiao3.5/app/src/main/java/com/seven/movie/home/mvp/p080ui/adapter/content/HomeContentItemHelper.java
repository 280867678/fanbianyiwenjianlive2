package com.seven.movie.home.mvp.p080ui.adapter.content;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.content.HomeContentItemHelper */
/* loaded from: classes12.dex */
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
    public static final Companion Companion = new Companion(null);

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper$Companion;", "", "()V", "CONTENT_ITEM_SIZE_BIG", "", "CONTENT_ITEM_SIZE_FULL", "CONTENT_ITEM_SIZE_HALF", "CONTENT_ITEM_SIZE_MEDIUM", "CONTENT_ITEM_SIZE_SMALL", "CONTENT_ITEM_SIZE_VIDEO", "CONTENT_ITEM_SIZE_VIDEO_TITLE", "CONTENT_ITEM_TEMPLATE_IMAGE", "CONTENT_ITEM_TEMPLATE_LIVE", "CONTENT_ITEM_TEMPLATE_MODULE", "CONTENT_SPAN_SIZE", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.content.HomeContentItemHelper$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper
    public void check2Full() {
        int groupCount = getGroupCount();
        switch (getCurrentType()) {
            case 1:
            case 2:
            case 3:
            case 7:
            default:
                return;
            case 4:
            case 6:
                calculateFull(groupCount, 2);
                return;
            case 5:
                calculateFull(groupCount, 3);
                return;
        }
    }
}
