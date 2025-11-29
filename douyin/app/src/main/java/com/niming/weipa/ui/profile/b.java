package com.niming.weipa.ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment;
import com.niming.weipa.utils.q;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: ProfileBuyLongVideoFragment.java */
/* loaded from: classes2.dex */
public class b extends BaseLongVideoFragment {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileBuyLongVideoFragment.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (a2 != null && ((BaseLongVideoFragment) b.this).B0 != null) {
                    if (((com.niming.weipa.base.a) b.this).w0 == 1) {
                        ((BaseLongVideoFragment) b.this).B0.replaceAll(a2);
                    } else {
                        ((BaseLongVideoFragment) b.this).B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            b.e(b.this);
                        }
                    }
                } else {
                    return;
                }
            }
            b.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = b.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                b.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int e(b bVar) {
        int i = bVar.w0;
        bVar.w0 = i - 1;
        return i;
    }

    public static b z() {
        Bundle bundle = new Bundle();
        b bVar = new b();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void u() {
        c.b().D(this.w0, new a());
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    public void y() {
        setStatusLoading(this.refreshLayout);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void a(int i, int i2, int i3) {
        q.b().c("我的-点击 购买-长视频 进入长视频播放界面");
        VideoDetailActivity.C0.a(getContext(), (VideoInfo2) this.B0.getData().get(i), 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 1 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            u();
        }
    }
}
