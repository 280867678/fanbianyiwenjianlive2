package com.niming.weipa.p274ui.promote;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.promote.InviteRecordActivity_ViewBinding */
/* loaded from: classes2.dex */
public class InviteRecordActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private InviteRecordActivity f28480b;

    /* renamed from: c */
    private View f28481c;

    @UiThread
    public InviteRecordActivity_ViewBinding(InviteRecordActivity inviteRecordActivity) {
        this(inviteRecordActivity, inviteRecordActivity.getWindow().getDecorView());
    }

    @UiThread
    public InviteRecordActivity_ViewBinding(final InviteRecordActivity inviteRecordActivity, View view) {
        this.f28480b = inviteRecordActivity;
        inviteRecordActivity.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        inviteRecordActivity.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        inviteRecordActivity.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        inviteRecordActivity.llContainer = (LinearLayout) Utils.m30443b(view, R.id.ll_container, "field 'llContainer'", LinearLayout.class);
        View a = Utils.m30447a(view, (int) R.id.tv_invite, "field 'tvInvite' and method 'onViewClicked'");
        inviteRecordActivity.tvInvite = (TextView) Utils.m30441c(a, R.id.tv_invite, "field 'tvInvite'", TextView.class);
        this.f28481c = a;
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
        InviteRecordActivity inviteRecordActivity = this.f28480b;
        if (inviteRecordActivity != null) {
            this.f28480b = null;
            inviteRecordActivity.titleView = null;
            inviteRecordActivity.recyclerView = null;
            inviteRecordActivity.refreshLayout = null;
            inviteRecordActivity.llContainer = null;
            inviteRecordActivity.tvInvite = null;
            this.f28481c.setOnClickListener(null);
            this.f28481c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
