package com.niming.weipa.ui.focus_on;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.weipa.widget.XVideoPlayer;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class BaseVideoDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private BaseVideoDetailActivity f8559b;

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity) {
        this(baseVideoDetailActivity, baseVideoDetailActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseVideoDetailActivity baseVideoDetailActivity = this.f8559b;
        if (baseVideoDetailActivity != null) {
            this.f8559b = null;
            baseVideoDetailActivity.detailVideoPlayer2 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity, View view) {
        this.f8559b = baseVideoDetailActivity;
        baseVideoDetailActivity.detailVideoPlayer2 = (XVideoPlayer) e.c(view, R.id.detailVideoPlayer, "field 'detailVideoPlayer2'", XVideoPlayer.class);
    }
}
