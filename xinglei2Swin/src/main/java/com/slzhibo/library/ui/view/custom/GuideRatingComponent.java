package com.slzhibo.library.ui.view.custom;

import android.view.LayoutInflater;
import android.view.View;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.guideview.Component;

public class GuideRatingComponent implements Component {
    public int getAnchor() {
        return 4;
    }

    public int getFitPosition() {
        return 48;
    }

    public int getXOffset() {
        return -10;
    }

    public int getYOffset() {
        return 20;
    }

    public View getView(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R.layout.fq_view_guide_rate, null);
    }
}
