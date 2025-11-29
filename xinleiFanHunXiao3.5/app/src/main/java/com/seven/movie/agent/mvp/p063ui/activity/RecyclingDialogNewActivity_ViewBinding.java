package com.seven.movie.agent.mvp.p063ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.agent.C3715R;
import com.seven.movie.commonres.widget.KeyBoardView;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding */
/* loaded from: classes9.dex */
public class RecyclingDialogNewActivity_ViewBinding implements Unbinder {
    private RecyclingDialogNewActivity target;
    private View view7f0b017d;
    private View view7f0b0222;
    private View view7f0b022b;
    private View view7f0b02e4;
    private View view7f0b0323;
    private View view7f0b035f;

    @UiThread
    public RecyclingDialogNewActivity_ViewBinding(RecyclingDialogNewActivity recyclingDialogNewActivity) {
        this(recyclingDialogNewActivity, recyclingDialogNewActivity.getWindow().getDecorView());
    }

    @UiThread
    public RecyclingDialogNewActivity_ViewBinding(final RecyclingDialogNewActivity recyclingDialogNewActivity, View view) {
        this.target = recyclingDialogNewActivity;
        recyclingDialogNewActivity.tvTitle = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_title, "field 'tvTitle'", TextView.class);
        recyclingDialogNewActivity.tvInput = (TextView) Utils.findRequiredViewAsType(view, C3715R.C3720id.tv_input, "field 'tvInput'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C3715R.C3720id.rl_input, "field 'rlInput' and method 'onClick'");
        recyclingDialogNewActivity.rlInput = (RelativeLayout) Utils.castView(findRequiredView, C3715R.C3720id.rl_input, "field 'rlInput'", RelativeLayout.class);
        this.view7f0b022b = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
        View findRequiredView2 = Utils.findRequiredView(view, C3715R.C3720id.tv_all, "field 'tvAll' and method 'onClick'");
        recyclingDialogNewActivity.tvAll = (TextView) Utils.castView(findRequiredView2, C3715R.C3720id.tv_all, "field 'tvAll'", TextView.class);
        this.view7f0b02e4 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
        View findRequiredView3 = Utils.findRequiredView(view, C3715R.C3720id.tv_left, "field 'tvLeft' and method 'onClick'");
        recyclingDialogNewActivity.tvLeft = (TextView) Utils.castView(findRequiredView3, C3715R.C3720id.tv_left, "field 'tvLeft'", TextView.class);
        this.view7f0b0323 = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
        View findRequiredView4 = Utils.findRequiredView(view, C3715R.C3720id.tv_right, "field 'tvRight' and method 'onClick'");
        recyclingDialogNewActivity.tvRight = (TextView) Utils.castView(findRequiredView4, C3715R.C3720id.tv_right, "field 'tvRight'", TextView.class);
        this.view7f0b035f = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
        recyclingDialogNewActivity.llTwoBtn = (RelativeLayout) Utils.findRequiredViewAsType(view, C3715R.C3720id.ll_two_btn, "field 'llTwoBtn'", RelativeLayout.class);
        recyclingDialogNewActivity.kvView = (KeyBoardView) Utils.findRequiredViewAsType(view, C3715R.C3720id.kv_view, "field 'kvView'", KeyBoardView.class);
        View findRequiredView5 = Utils.findRequiredView(view, C3715R.C3720id.rl_bg, "field 'rlBg' and method 'onClick'");
        recyclingDialogNewActivity.rlBg = (RelativeLayout) Utils.castView(findRequiredView5, C3715R.C3720id.rl_bg, "field 'rlBg'", RelativeLayout.class);
        this.view7f0b0222 = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
        View findRequiredView6 = Utils.findRequiredView(view, C3715R.C3720id.ll_dialog, "field 'mLlDialog' and method 'onClick'");
        recyclingDialogNewActivity.mLlDialog = (LinearLayout) Utils.castView(findRequiredView6, C3715R.C3720id.ll_dialog, "field 'mLlDialog'", LinearLayout.class);
        this.view7f0b017d = findRequiredView6;
        findRequiredView6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.agent.mvp.ui.activity.RecyclingDialogNewActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                recyclingDialogNewActivity.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        RecyclingDialogNewActivity recyclingDialogNewActivity = this.target;
        if (recyclingDialogNewActivity != null) {
            this.target = null;
            recyclingDialogNewActivity.tvTitle = null;
            recyclingDialogNewActivity.tvInput = null;
            recyclingDialogNewActivity.rlInput = null;
            recyclingDialogNewActivity.tvAll = null;
            recyclingDialogNewActivity.tvLeft = null;
            recyclingDialogNewActivity.tvRight = null;
            recyclingDialogNewActivity.llTwoBtn = null;
            recyclingDialogNewActivity.kvView = null;
            recyclingDialogNewActivity.rlBg = null;
            recyclingDialogNewActivity.mLlDialog = null;
            this.view7f0b022b.setOnClickListener(null);
            this.view7f0b022b = null;
            this.view7f0b02e4.setOnClickListener(null);
            this.view7f0b02e4 = null;
            this.view7f0b0323.setOnClickListener(null);
            this.view7f0b0323 = null;
            this.view7f0b035f.setOnClickListener(null);
            this.view7f0b035f = null;
            this.view7f0b0222.setOnClickListener(null);
            this.view7f0b0222 = null;
            this.view7f0b017d.setOnClickListener(null);
            this.view7f0b017d = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
