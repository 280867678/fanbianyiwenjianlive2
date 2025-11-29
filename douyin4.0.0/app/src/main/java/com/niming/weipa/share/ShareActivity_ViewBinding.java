package com.niming.weipa.share;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class ShareActivity_ViewBinding implements Unbinder {
    private ShareActivity target;
    private View view7f0900bf;

    @UiThread
    public ShareActivity_ViewBinding(ShareActivity shareActivity) {
        this(shareActivity, shareActivity.getWindow().getDecorView());
    }

    @UiThread
    public ShareActivity_ViewBinding(final ShareActivity shareActivity, View view) {
        this.target = shareActivity;
        shareActivity.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        shareActivity.recyclerViewShare = (RecyclerView) Utils.m34300b(view, R.id.recyclerViewShare, "field 'recyclerViewShare'", RecyclerView.class);
        shareActivity.titleView = (TitleView) Utils.m34300b(view, R.id.titleView, "field 'titleView'", TitleView.class);
        shareActivity.tvText1 = (TextView) Utils.m34300b(view, R.id.tvText1, "field 'tvText1'", TextView.class);
        shareActivity.tvText2 = (TextView) Utils.m34300b(view, R.id.tvText2, "field 'tvText2'", TextView.class);
        shareActivity.tvText3 = (TextView) Utils.m34300b(view, R.id.tvText3, "field 'tvText3'", TextView.class);
        shareActivity.tvText4 = (TextView) Utils.m34300b(view, R.id.tvText4, "field 'tvText4'", TextView.class);
        shareActivity.tvText5 = (TextView) Utils.m34300b(view, R.id.tvText5, "field 'tvText5'", TextView.class);
        shareActivity.tvTuiGuanScore = (TextView) Utils.m34300b(view, R.id.tvTuiGuanScore, "field 'tvTuiGuanScore'", TextView.class);
        shareActivity.tvEarnScore = (TextView) Utils.m34300b(view, R.id.tvEarnScore, "field 'tvEarnScore'", TextView.class);
        View a = Utils.m34304a(view, (int) R.id.clGetMoneyContainer, "method 'onMyClick'");
        this.view7f0900bf = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.share.ShareActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                shareActivity.onMyClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ShareActivity shareActivity = this.target;
        if (shareActivity != null) {
            this.target = null;
            shareActivity.recyclerView = null;
            shareActivity.recyclerViewShare = null;
            shareActivity.titleView = null;
            shareActivity.tvText1 = null;
            shareActivity.tvText2 = null;
            shareActivity.tvText3 = null;
            shareActivity.tvText4 = null;
            shareActivity.tvText5 = null;
            shareActivity.tvTuiGuanScore = null;
            shareActivity.tvEarnScore = null;
            this.view7f0900bf.setOnClickListener(null);
            this.view7f0900bf = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
