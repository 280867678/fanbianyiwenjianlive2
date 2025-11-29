package com.niming.weipa.ui.profile;

import android.os.Bundle;
import com.blankj.utilcode.util.k0;
import com.niming.baseadapter.b;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment;
import com.niming.weipa.utils.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: ProfileLikeShortVideoFragment.java */
/* loaded from: classes2.dex */
public class m extends BaseShortVideoFragment {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeShortVideoFragment.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = g.a(result.getData(), VideoInfo2.class);
                if (a2 != null && ((BaseShortVideoFragment) m.this).B0 != null) {
                    if (((com.niming.weipa.base.a) m.this).w0 == 1) {
                        ((BaseShortVideoFragment) m.this).B0.replaceAll(a2);
                    } else {
                        ((BaseShortVideoFragment) m.this).B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            m.e(m.this);
                        }
                    }
                } else {
                    return;
                }
            }
            m.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = m.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                m.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int e(m mVar) {
        int i = mVar.w0;
        mVar.w0 = i - 1;
        return i;
    }

    public static m x() {
        Bundle bundle = new Bundle();
        m mVar = new m();
        mVar.setArguments(bundle);
        return mVar;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void u() {
        c.b().I(this.w0, new a());
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void a(int i, int i2, int i3) {
        q.b().c("我的-点击 喜欢-短视频 进入次级视频");
        VideoListActivity.h(this.q0, (ArrayList) this.B0.getData(), i, this.w0 + 1);
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(6)) {
            if (this.B0 != null) {
                VideoInfo2 videoInfo2 = (VideoInfo2) refreshEvent.getData();
                VideoInfo2 videoInfo22 = null;
                for (T t : this.B0.getData()) {
                    if (t.getId() == videoInfo2.getId()) {
                        videoInfo22 = t;
                    }
                }
                this.B0.remove((b) videoInfo22);
                b bVar = this.B0;
                bVar.replaceAll(bVar.getData());
            }
        } else if (refreshEvent.isCode(7) && this.B0 != null) {
            VideoInfo2 videoInfo23 = (VideoInfo2) refreshEvent.getData();
            for (T t2 : this.B0.getData()) {
                if (t2.getId() == videoInfo23.getId()) {
                    return;
                }
            }
            this.B0.insert(0, videoInfo23);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(ProfileAdapterChangeEvent profileAdapterChangeEvent) {
        if (profileAdapterChangeEvent.getIndex() == 0 && profileAdapterChangeEvent.getLike().booleanValue()) {
            u();
        }
    }
}
