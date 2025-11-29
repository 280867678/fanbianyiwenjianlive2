package com.niming.weipa.ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.k0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.e.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import java.util.Collection;
import java.util.List;

/* compiled from: PersonalHomePageLongFragment.java */
/* loaded from: classes2.dex */
public class e extends BaseLongVideoFragment {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PersonalHomePageLongFragment.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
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
                    if (((com.niming.weipa.base.a) e.this).w0 == 1) {
                        e.this.B0.replaceAll(a2);
                    } else {
                        e.this.B0.addAll(a2);
                        if (k0.a((Collection) a2)) {
                            e.b(e.this);
                        }
                    }
                } else {
                    return;
                }
            }
            e.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = e.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
                e.this.refreshLayout.b();
            }
        }
    }

    static /* synthetic */ int b(e eVar) {
        int i = eVar.w0;
        eVar.w0 = i - 1;
        return i;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void u() {
        c.b().d(this.w0, this.C0, new a());
    }

    public static e b(String str) {
        Bundle bundle = new Bundle();
        e eVar = new e();
        bundle.putString("targetId", str);
        eVar.setArguments(bundle);
        return eVar;
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment, com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        u();
    }

    @Override // com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment
    protected void a(int i, int i2, int i3) {
        VideoDetailActivity.C0.a(getContext(), (VideoInfo2) this.B0.getData().get(i), 0);
    }
}
