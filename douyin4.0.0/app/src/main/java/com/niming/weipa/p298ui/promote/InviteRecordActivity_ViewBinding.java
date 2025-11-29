package com.niming.weipa.p298ui.promote;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.promote.InviteRecordActivity_ViewBinding */
/* loaded from: classes2.dex */
public class InviteRecordActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InviteRecordActivity f31660b;

    /* renamed from: c */
    private View f31661c;

    @UiThread
    public InviteRecordActivity_ViewBinding(InviteRecordActivity inviteRecordActivity) {
        this(inviteRecordActivity, inviteRecordActivity.getWindow().getDecorView());
    }

    @UiThread
    public InviteRecordActivity_ViewBinding(final InviteRecordActivity inviteRecordActivity, View view) {
        this.f31660b = inviteRecordActivity;
        inviteRecordActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        inviteRecordActivity.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        inviteRecordActivity.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        inviteRecordActivity.llContainer = (LinearLayout) Utils.m34300b(view, R.id.ll_container, "field 'llContainer'", LinearLayout.class);
        View a = Utils.m34304a(view, (int) R.id.tv_invite, "field 'tvInvite' and method 'onViewClicked'");
        inviteRecordActivity.tvInvite = (TextView) Utils.m34298c(a, R.id.tv_invite, "field 'tvInvite'", TextView.class);
        this.f31661c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.promote.InviteRecordActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                inviteRecordActivity.onViewClicked();
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        InviteRecordActivity inviteRecordActivity = this.f31660b;
        if (inviteRecordActivity != null) {
            this.f31660b = null;
            inviteRecordActivity.titleView = null;
            inviteRecordActivity.recyclerView = null;
            inviteRecordActivity.refreshLayout = null;
            inviteRecordActivity.llContainer = null;
            inviteRecordActivity.tvInvite = null;
            this.f31661c.setOnClickListener(null);
            this.f31661c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
