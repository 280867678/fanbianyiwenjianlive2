package com.seven.movie.commonres.widget.floatView.refresh;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshView;", "", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "canDrag", "", "canRefresh", "isLoading", "isRestore", "reset", "", "restore", "startLoading", "updateDragging", "fraction", "", "updateVisibleHeight", "height", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface RefreshView {
    boolean canDrag();

    boolean canRefresh();

    @NotNull
    View getView();

    boolean isLoading();

    boolean isRestore();

    void reset();

    void restore();

    void startLoading();

    void updateDragging(float f);

    void updateVisibleHeight(int i);
}
