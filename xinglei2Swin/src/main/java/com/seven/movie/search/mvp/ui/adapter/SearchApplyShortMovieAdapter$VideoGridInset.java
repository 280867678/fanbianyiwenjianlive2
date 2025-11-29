package com.seven.movie.search.mvp.ui.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.jess.arms.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter$VideoGridInset;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "space", "", "showType", "context", "Landroid/content/Context;", "(IILandroid/content/Context;)V", "height", "getHeight", "()I", "setHeight", "(I)V", "getShowType", "setShowType", "getSpace", "setSpace", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchApplyShortMovieAdapter$VideoGridInset extends ItemDecoration {
    private int height;
    private int showType;
    private int space;

    public SearchApplyShortMovieAdapter$VideoGridInset(int i, int i2, @Nullable Context context) {
        this.space = (int) DeviceUtils.dpToPixel(context, (float) i);
        this.showType = i2;
        context = (((int) DeviceUtils.getScreenWidth(context)) - (i * (i2 - 1))) / i2;
        if (i2 == 2) {
            this.height = (context * 300) / 187;
        } else if (i2 == 3) {
            this.height = (context * 165) / 124;
        }
    }

    public final int getSpace() {
        return this.space;
    }

    public final void setSpace(int i) {
        this.space = i;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final int getHeight() {
        return this.height;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, TransferTable.COLUMN_STATE);
        state = this.showType;
        if (state == 3) {
            if (recyclerView.getChildLayoutPosition(view) % 3 == null) {
                rect.right = (this.space / 3) * 2;
            } else if (recyclerView.getChildLayoutPosition(view) % 3 == 1) {
                recyclerView = this.space;
                rect.left = recyclerView / 3;
                rect.right = recyclerView / 3;
            } else if (recyclerView.getChildLayoutPosition(view) % 3 == 2) {
                rect.left = (this.space / 3) * 2;
            }
        } else if (state == 2) {
            if (recyclerView.getChildLayoutPosition(view) % 2 == null) {
                rect.right = this.space / 2;
            } else if (recyclerView.getChildLayoutPosition(view) % 2 == 1) {
                rect.left = this.space / 2;
            }
        }
        rect = view.getLayoutParams();
        rect.height = this.height;
        view.setLayoutParams(rect);
    }
}
