package com.seven.movie.home.mvp.p080ui.adapter.live;

import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper;", "Lcom/seven/movie/commonres/adapter/multihelper/BaseTypeItemHelper;", "()V", "check2Full", "", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper */
/* loaded from: classes12.dex */
public final class LiveTypeItemHelper extends BaseTypeItemHelper {
    public static final Companion Companion = new Companion(null);
    public static final int LIVE_ITEM_CONTENT = 1;
    public static final int LIVE_ITEM_MORE = 2;
    public static final int LIVE_ITEM_RANK = 0;
    public static final int LIVE_SPAN_COUNT = 12;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/live/LiveTypeItemHelper$Companion;", "", "()V", "LIVE_ITEM_CONTENT", "", "LIVE_ITEM_MORE", "LIVE_ITEM_RANK", "LIVE_SPAN_COUNT", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.live.LiveTypeItemHelper$Companion */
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
        if (currentType == 0) {
            calculateFull(groupCount, 1);
        } else if (currentType == 1) {
            calculateFull(groupCount, 2);
        }
    }
}
