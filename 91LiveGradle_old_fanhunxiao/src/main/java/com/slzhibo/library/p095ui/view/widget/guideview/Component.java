package com.slzhibo.library.p095ui.view.widget.guideview;

import android.view.LayoutInflater;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.guideview.Component */
public interface Component {
    int getAnchor();

    int getFitPosition();

    View getView(LayoutInflater layoutInflater);

    int getXOffset();

    int getYOffset();
}
