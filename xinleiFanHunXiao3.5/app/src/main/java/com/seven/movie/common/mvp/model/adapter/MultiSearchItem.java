package com.seven.movie.common.mvp.model.adapter;

import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "", "itemType", "", "data", "groupCount", "(ILjava/lang/Object;I)V", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "getGroupCount", "()I", "setGroupCount", "(I)V", "getItemType", "setItemType", "getTitle", "getUserInfo", "Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "getVideoData", "Lcom/seven/movie/commonservice/content/bean/VideoDataBean;", "getVideoPage", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "Companion", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class MultiSearchItem {
    public static final Companion Companion = new Companion(null);
    public static final int HOME_GRIDLAYOUT_SPAN = 12;
    public static final int ITEM_TYPE_EMPTY_TITLE = 0;
    public static final int ITEM_TYPE_LONG_VIDEO = 1;
    public static final int ITEM_TYPE_SHORT_VIDEO = 2;
    public static final int ITEM_TYPE_USER_INFO = 3;
    @Nullable
    private Object data;
    private int groupCount;
    private int itemType;

    public MultiSearchItem() {
        this(0, null, 0, 7, null);
    }

    public MultiSearchItem(int i, @Nullable Object obj, int i2) {
        this.itemType = i;
        this.data = obj;
        this.groupCount = i2;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }

    public final void setData(@Nullable Object obj) {
        this.data = obj;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem$Companion;", "", "()V", "HOME_GRIDLAYOUT_SPAN", "", "ITEM_TYPE_EMPTY_TITLE", "ITEM_TYPE_LONG_VIDEO", "ITEM_TYPE_SHORT_VIDEO", "ITEM_TYPE_USER_INFO", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MultiSearchItem(int i, Object obj, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? null : obj, (i3 & 4) != 0 ? 0 : i2);
    }

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final void setGroupCount(int i) {
        this.groupCount = i;
    }

    @Nullable
    public final Object getTitle() {
        return this.data;
    }

    @Nullable
    public final LVideoPage getVideoPage() {
        Object obj = this.data;
        if (obj != null) {
            return (LVideoPage) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.content.bean.LVideoPage");
    }

    @Nullable
    public final VideoDataBean getVideoData() {
        Object obj = this.data;
        if (obj != null) {
            return (VideoDataBean) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.content.bean.VideoDataBean");
    }

    @Nullable
    public final SearchResultUserInfop getUserInfo() {
        Object obj = this.data;
        if (obj != null) {
            return (SearchResultUserInfop) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.user.bean.SearchResultUserInfop");
    }
}
