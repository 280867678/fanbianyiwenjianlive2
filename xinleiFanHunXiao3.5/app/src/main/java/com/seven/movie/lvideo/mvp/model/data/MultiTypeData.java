package com.seven.movie.lvideo.mvp.model.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData;", "", "()V", "data", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "posterType", "", "getPosterType", "()I", "setPosterType", "(I)V", "Companion", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class MultiTypeData {
    public static final Companion Companion = new Companion(null);
    public static final int MULTI_TYPE_DATA = 1;
    public static final int MULTI_TYPE_TEXT_AD = 2;
    public static final int MULTI_TYPE_VIDEO_AD = 3;
    @Nullable
    private Object data;
    private int posterType;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData$Companion;", "", "()V", "MULTI_TYPE_DATA", "", "MULTI_TYPE_TEXT_AD", "MULTI_TYPE_VIDEO_AD", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getPosterType() {
        return this.posterType;
    }

    public final void setPosterType(int i) {
        this.posterType = i;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }

    public final void setData(@Nullable Object obj) {
        this.data = obj;
    }
}
