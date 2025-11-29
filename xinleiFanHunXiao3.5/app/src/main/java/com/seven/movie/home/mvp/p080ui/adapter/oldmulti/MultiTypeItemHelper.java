package com.seven.movie.home.mvp.p080ui.adapter.oldmulti;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "CountOfColumn", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper */
/* loaded from: classes12.dex */
public final class MultiTypeItemHelper extends BaseTypeItemHelper {
    public static final Companion Companion = new Companion(null);
    public static final int HOME_GRIDLAYOUT_SPAN = 12;
    public static final int ITEM_TYPE_BASE_TITLE = 99999;
    public static final int ITEM_TYPE_GAME = 11;
    public static final int ITEM_TYPE_HOT_MOVIE = 3;
    public static final int ITEM_TYPE_NEW_MOVIE = 2;
    public static final int ITEM_TYPE_RECOMMEND_MOVIE = 1;
    public static final int ITEM_TYPE_UP_AD = 23;
    public static final int ITEM_TYPE_UP_BANNER = 22;
    public static final int ITEM_TYPE_UP_VIDEO = 21;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper$Companion;", "", "()V", "HOME_GRIDLAYOUT_SPAN", "", "ITEM_TYPE_BASE_TITLE", "ITEM_TYPE_GAME", "ITEM_TYPE_HOT_MOVIE", "ITEM_TYPE_NEW_MOVIE", "ITEM_TYPE_RECOMMEND_MOVIE", "ITEM_TYPE_UP_AD", "ITEM_TYPE_UP_BANNER", "ITEM_TYPE_UP_VIDEO", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper$Companion */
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
        int currentType = getCurrentType();
        if (currentType == 1) {
            calculateFull(getGroupCount() - 1, 3);
        } else if (currentType == 11) {
            calculateFull(groupCount, 3);
        } else if (currentType != 99999) {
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper$CountOfColumn;", "", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper$CountOfColumn */
    /* loaded from: classes12.dex */
    public interface CountOfColumn {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int ITEM_TYPE_BASE_TITLE = 1;
        public static final int ITEM_TYPE_GAME = 3;
        public static final int ITEM_TYPE_NORMAL = 2;
        public static final int ITEM_TYPE_RECOMMEND_FIRST = 1;
        public static final int ITEM_TYPE_RECOMMEND_MOVIE = 3;
        public static final int ITEM_TYPE_UP = 1;

        @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/oldmulti/MultiTypeItemHelper$CountOfColumn$Companion;", "", "()V", "ITEM_TYPE_BASE_TITLE", "", "ITEM_TYPE_GAME", "ITEM_TYPE_NORMAL", "ITEM_TYPE_RECOMMEND_FIRST", "ITEM_TYPE_RECOMMEND_MOVIE", "ITEM_TYPE_UP", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
        /* renamed from: com.seven.movie.home.mvp.ui.adapter.oldmulti.MultiTypeItemHelper$CountOfColumn$Companion */
        /* loaded from: classes12.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int ITEM_TYPE_BASE_TITLE = 1;
            public static final int ITEM_TYPE_GAME = 3;
            public static final int ITEM_TYPE_NORMAL = 2;
            public static final int ITEM_TYPE_RECOMMEND_FIRST = 1;
            public static final int ITEM_TYPE_RECOMMEND_MOVIE = 3;
            public static final int ITEM_TYPE_UP = 1;

            private Companion() {
            }
        }
    }
}
