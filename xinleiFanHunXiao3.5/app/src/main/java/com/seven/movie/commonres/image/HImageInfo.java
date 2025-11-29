package com.seven.movie.commonres.image;

import android.content.Context;
import com.jess.arms.utils.ArmsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001f\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001c\u0010\b\u001a\u00020\t8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR$\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001c\u0010\u0015\u001a\u00020\t8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\rR\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR\u001a\u0010\u001b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR$\u0010\u001e\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\rR$\u0010!\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\rR\u001c\u0010$\u001a\u00020\t8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\r¨\u0006("}, m104d2 = {"Lcom/seven/movie/commonres/image/HImageInfo;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "height", "", "getHeight", "()I", "setHeight", "(I)V", "value", "horizontalHeight", "getHorizontalHeight", "setHorizontalHeight", "horizontalWidth", "getHorizontalWidth", "setHorizontalWidth", "imgSizeType", "getImgSizeType", "setImgSizeType", "originHeight", "getOriginHeight", "setOriginHeight", "originWidth", "getOriginWidth", "setOriginWidth", "verticalHeight", "getVerticalHeight", "setVerticalHeight", "verticalWidth", "getVerticalWidth", "setVerticalWidth", "width", "getWidth", "setWidth", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class HImageInfo {
    public static final Companion Companion = new Companion(null);
    public static final int IMG_SIZE_HORIZONTAL = 2;
    public static final int IMG_SIZE_SQUARE = 3;
    public static final int IMG_SIZE_VERTICAL = 1;
    @NotNull
    private Context context;
    private int height;
    private int originHeight;
    private int originWidth;
    private int width;
    private int horizontalHeight = 82;
    private int horizontalWidth = 136;
    private int verticalHeight = 136;
    private int verticalWidth = 77;
    private int imgSizeType = 3;

    public HImageInfo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonres/image/HImageInfo$Companion;", "", "()V", "IMG_SIZE_HORIZONTAL", "", "IMG_SIZE_SQUARE", "IMG_SIZE_VERTICAL", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getHorizontalHeight() {
        return this.horizontalHeight;
    }

    public final void setHorizontalHeight(int i) {
        this.horizontalHeight = ArmsUtils.dip2px(this.context, i);
    }

    public final int getHorizontalWidth() {
        return this.horizontalWidth;
    }

    public final void setHorizontalWidth(int i) {
        this.horizontalWidth = ArmsUtils.dip2px(this.context, i);
    }

    public final int getVerticalHeight() {
        return this.verticalHeight;
    }

    public final void setVerticalHeight(int i) {
        this.verticalHeight = ArmsUtils.dip2px(this.context, i);
    }

    public final int getVerticalWidth() {
        return this.verticalWidth;
    }

    public final void setVerticalWidth(int i) {
        this.verticalWidth = ArmsUtils.dip2px(this.context, i);
    }

    public final int getOriginHeight() {
        return this.originHeight;
    }

    public final void setOriginHeight(int i) {
        this.originHeight = i;
    }

    public final int getOriginWidth() {
        return this.originWidth;
    }

    public final void setOriginWidth(int i) {
        this.originWidth = i;
    }

    public final void setImgSizeType(int i) {
        this.imgSizeType = i;
    }

    public final int getImgSizeType() {
        int i = this.originWidth;
        int i2 = this.originHeight;
        if (i > i2) {
            return 2;
        }
        return i < i2 ? 1 : 3;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final int getHeight() {
        int imgSizeType = getImgSizeType();
        if (imgSizeType == 1) {
            return this.verticalHeight;
        }
        if (imgSizeType != 2) {
            return this.horizontalWidth;
        }
        return this.horizontalHeight;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final int getWidth() {
        int imgSizeType = getImgSizeType();
        if (imgSizeType == 1) {
            return this.verticalWidth;
        }
        if (imgSizeType != 2) {
            return this.horizontalWidth;
        }
        return this.horizontalWidth;
    }
}
