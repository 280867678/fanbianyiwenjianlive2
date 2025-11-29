package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.HorizontalRecyclerView;
import com.seven.movie.lvideo.C4717R;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding */
/* loaded from: classes14.dex */
public class LVHotHeaderView_ViewBinding implements Unbinder {
    private LVHotHeaderView target;
    private View view7f0b0144;
    private View view7f0b01eb;
    private View view7f0b01ef;
    private View view7f0b01f0;
    private View view7f0b01fc;
    private View view7f0b01fd;
    private View view7f0b01fe;

    @UiThread
    public LVHotHeaderView_ViewBinding(LVHotHeaderView lVHotHeaderView) {
        this(lVHotHeaderView, lVHotHeaderView);
    }

    @UiThread
    public LVHotHeaderView_ViewBinding(final LVHotHeaderView lVHotHeaderView, View view) {
        this.target = lVHotHeaderView;
        View findRequiredView = Utils.findRequiredView(view, C4717R.C4722id.img_banneer, "field 'imgBanneer' and method 'onClick'");
        lVHotHeaderView.imgBanneer = (ImageView) Utils.castView(findRequiredView, C4717R.C4722id.img_banneer, "field 'imgBanneer'", ImageView.class);
        this.view7f0b0144 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        lVHotHeaderView.textHotType1 = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_hot_type1, "field 'textHotType1'", TextView.class);
        lVHotHeaderView.civHotHead1 = (CircleImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.civ_hot_head1, "field 'civHotHead1'", CircleImageView.class);
        lVHotHeaderView.textHotName1 = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_hot_name1, "field 'textHotName1'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C4717R.C4722id.layout_hot1, "field 'layoutHot1' and method 'onClick'");
        lVHotHeaderView.layoutHot1 = (LinearLayout) Utils.castView(findRequiredView2, C4717R.C4722id.layout_hot1, "field 'layoutHot1'", LinearLayout.class);
        this.view7f0b01ef = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        lVHotHeaderView.textHotType2 = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_hot_type2, "field 'textHotType2'", TextView.class);
        lVHotHeaderView.civHotHead2 = (CircleImageView) Utils.findRequiredViewAsType(view, C4717R.C4722id.civ_hot_head2, "field 'civHotHead2'", CircleImageView.class);
        lVHotHeaderView.textHotName2 = (TextView) Utils.findRequiredViewAsType(view, C4717R.C4722id.text_hot_name2, "field 'textHotName2'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, C4717R.C4722id.layout_hot2, "field 'layoutHot2' and method 'onClick'");
        lVHotHeaderView.layoutHot2 = (LinearLayout) Utils.castView(findRequiredView3, C4717R.C4722id.layout_hot2, "field 'layoutHot2'", LinearLayout.class);
        this.view7f0b01f0 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        lVHotHeaderView.layoutHot = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_hot, "field 'layoutHot'", LinearLayout.class);
        lVHotHeaderView.recyclerRank = (HorizontalRecyclerView) Utils.findRequiredViewAsType(view, C4717R.C4722id.recycler_rank, "field 'recyclerRank'", HorizontalRecyclerView.class);
        View findRequiredView4 = Utils.findRequiredView(view, C4717R.C4722id.layout_full_rank, "field 'layoutFullRank' and method 'onClick'");
        lVHotHeaderView.layoutFullRank = (LinearLayout) Utils.castView(findRequiredView4, C4717R.C4722id.layout_full_rank, "field 'layoutFullRank'", LinearLayout.class);
        this.view7f0b01eb = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        lVHotHeaderView.layoutRank = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_rank, "field 'layoutRank'", LinearLayout.class);
        lVHotHeaderView.layoutTop = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_top, "field 'layoutTop'", LinearLayout.class);
        View findRequiredView5 = Utils.findRequiredView(view, C4717R.C4722id.layout_top1, "field 'layoutTop1' and method 'onClick'");
        lVHotHeaderView.layoutTop1 = (LinearLayout) Utils.castView(findRequiredView5, C4717R.C4722id.layout_top1, "field 'layoutTop1'", LinearLayout.class);
        this.view7f0b01fc = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        View findRequiredView6 = Utils.findRequiredView(view, C4717R.C4722id.layout_top2, "field 'layoutTop2' and method 'onClick'");
        lVHotHeaderView.layoutTop2 = (LinearLayout) Utils.castView(findRequiredView6, C4717R.C4722id.layout_top2, "field 'layoutTop2'", LinearLayout.class);
        this.view7f0b01fd = findRequiredView6;
        findRequiredView6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        View findRequiredView7 = Utils.findRequiredView(view, C4717R.C4722id.layout_top3, "field 'layoutTop3' and method 'onClick'");
        lVHotHeaderView.layoutTop3 = (LinearLayout) Utils.castView(findRequiredView7, C4717R.C4722id.layout_top3, "field 'layoutTop3'", LinearLayout.class);
        this.view7f0b01fe = findRequiredView7;
        findRequiredView7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVHotHeaderView_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVHotHeaderView.onClick(view2);
            }
        });
        lVHotHeaderView.layoutFound = (LinearLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.layout_found, "field 'layoutFound'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LVHotHeaderView lVHotHeaderView = this.target;
        if (lVHotHeaderView != null) {
            this.target = null;
            lVHotHeaderView.imgBanneer = null;
            lVHotHeaderView.textHotType1 = null;
            lVHotHeaderView.civHotHead1 = null;
            lVHotHeaderView.textHotName1 = null;
            lVHotHeaderView.layoutHot1 = null;
            lVHotHeaderView.textHotType2 = null;
            lVHotHeaderView.civHotHead2 = null;
            lVHotHeaderView.textHotName2 = null;
            lVHotHeaderView.layoutHot2 = null;
            lVHotHeaderView.layoutHot = null;
            lVHotHeaderView.recyclerRank = null;
            lVHotHeaderView.layoutFullRank = null;
            lVHotHeaderView.layoutRank = null;
            lVHotHeaderView.layoutTop = null;
            lVHotHeaderView.layoutTop1 = null;
            lVHotHeaderView.layoutTop2 = null;
            lVHotHeaderView.layoutTop3 = null;
            lVHotHeaderView.layoutFound = null;
            this.view7f0b0144.setOnClickListener(null);
            this.view7f0b0144 = null;
            this.view7f0b01ef.setOnClickListener(null);
            this.view7f0b01ef = null;
            this.view7f0b01f0.setOnClickListener(null);
            this.view7f0b01f0 = null;
            this.view7f0b01eb.setOnClickListener(null);
            this.view7f0b01eb = null;
            this.view7f0b01fc.setOnClickListener(null);
            this.view7f0b01fc = null;
            this.view7f0b01fd.setOnClickListener(null);
            this.view7f0b01fd = null;
            this.view7f0b01fe.setOnClickListener(null);
            this.view7f0b01fe = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
