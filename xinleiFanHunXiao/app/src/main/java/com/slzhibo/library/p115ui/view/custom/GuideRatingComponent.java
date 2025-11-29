package com.slzhibo.library.p115ui.view.custom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.guideview.Component;

/* renamed from: com.slzhibo.library.ui.view.custom.GuideRatingComponent */
/* loaded from: classes11.dex */
public class GuideRatingComponent implements Component {
    @Override // com.slzhibo.library.p115ui.view.widget.guideview.Component
    public int getAnchor() {
        return 4;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.guideview.Component
    public int getFitPosition() {
        return 48;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.guideview.Component
    public int getXOffset() {
        return -10;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.guideview.Component
    public int getYOffset() {
        return 20;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.guideview.Component
    public View getView(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(C6128R.C6135layout.fq_view_guide_rate, (ViewGroup) null);
    }
}
