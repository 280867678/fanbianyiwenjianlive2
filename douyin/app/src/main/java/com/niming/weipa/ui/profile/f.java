package com.niming.weipa.ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment;
import com.niming.weipa.utils.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: ProfileBuyShortVideoFragment.java */
/* loaded from: classes2.dex */
public class f extends BaseShortVideoFragment {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileBuyShortVideoFragment.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (a2 != null && ((BaseShortVideoFragment) f.this).B0 != null) {
                    if (((com.niming.weipa.base.a) f.this).w0 == 1) {
                        ((BaseShortVideoFragment) f.this).B0.replaceAll(a2);
                    } else {
                        ((BaseShortVideoFragment) f.this).B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            f.e(f.this);
                        }
                    }
                } else {
                    return;
                }
            }
            f.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = f.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                f.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int e(f fVar) {
        int i = fVar.w0;
        fVar.w0 = i - 1;
        return i;
    }

    public static f x() {
        Bundle bundle = new Bundle();
        f fVar = new f();
        fVar.setArguments(bundle);
        return fVar;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void u() {
        c.b().E(this.w0, new a());
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void a(int i, int i2, int i3) {
        q.b().c("我的-点击 购买-短视频 进入次级播放界面");
        VideoListActivity.f(this.q0, (ArrayList) this.B0.getData(), i, this.w0 + 1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && !profileAdapterChangeEvent.getLike().booleanValue()) {
            u();
        }
    }
}
