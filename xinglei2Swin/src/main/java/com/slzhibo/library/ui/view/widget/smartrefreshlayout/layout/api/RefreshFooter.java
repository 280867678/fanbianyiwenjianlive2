package com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;

public interface RefreshFooter extends RefreshInternal {
    @RestrictTo({Scope.LIBRARY, Scope.LIBRARY_GROUP, Scope.SUBCLASSES})
    boolean setNoMoreData(boolean z);
}
