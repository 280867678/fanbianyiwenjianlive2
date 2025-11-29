package com.paginate.abslistview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.paginate.R;

class LoadingListItemCreator$1 implements LoadingListItemCreator {
    public void bindView(int i, View view) {
    }

    LoadingListItemCreator$1() {
    }

    public View newView(int i, ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_row, viewGroup, false);
    }
}
