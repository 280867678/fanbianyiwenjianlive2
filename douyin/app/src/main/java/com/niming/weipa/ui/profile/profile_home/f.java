package com.niming.weipa.ui.profile.profile_home;

import android.os.Bundle;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: PersonalHomePageShortFragment.java */
/* loaded from: classes2.dex */
public class f extends BaseShortVideoFragment {

    /* compiled from: PersonalHomePageShortFragment.java */
    /* loaded from: classes2.dex */
    class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List<VideoInfo2> a2 = g.a(result.getDataStr("data"), VideoInfo2.class);
                if (a2 != null) {
                    for (VideoInfo2 videoInfo2 : a2) {
                        videoInfo2.setHiddenAvatar(true);
                    }
                    if (((com.niming.weipa.base.a) f.this).w0 == 1) {
                        f.this.B0.replaceAll(a2);
                    } else {
                        f.this.B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            f.b(f.this);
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

    static /* synthetic */ int b(f fVar) {
        int i = fVar.w0;
        fVar.w0 = i - 1;
        return i;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void u() {
        c.b().j(this.w0, this.C0, new a());
    }

    public static f b(String str) {
        Bundle bundle = new Bundle();
        f fVar = new f();
        bundle.putString("targetId", str);
        fVar.setArguments(bundle);
        return fVar;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment
    protected void a(int i, int i2, int i3) {
        VideoListActivity.d(this.q0, (ArrayList) this.B0.getData(), i, this.w0 + 1);
    }
}
