package com.paginate.abslistview;

import android.view.View;
import android.view.ViewGroup;

public interface LoadingListItemCreator {
    public static final LoadingListItemCreator DEFAULT = new LoadingListItemCreator$1();

    void bindView(int i, View view);

    View newView(int i, ViewGroup viewGroup);
}
