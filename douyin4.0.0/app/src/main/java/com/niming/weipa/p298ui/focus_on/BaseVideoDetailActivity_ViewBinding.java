package com.niming.weipa.p298ui.focus_on;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.weipa.widget.XVideoPlayer;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity_ViewBinding */
/* loaded from: classes2.dex */
public class BaseVideoDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseVideoDetailActivity f29827b;

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity) {
        this(baseVideoDetailActivity, baseVideoDetailActivity.getWindow().getDecorView());
    }

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity, View view) {
        this.f29827b = baseVideoDetailActivity;
        baseVideoDetailActivity.detailVideoPlayer2 = (XVideoPlayer) Utils.m34300b(view, R.id.detailVideoPlayer, "field 'detailVideoPlayer2'", XVideoPlayer.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseVideoDetailActivity baseVideoDetailActivity = this.f29827b;
        if (baseVideoDetailActivity != null) {
            this.f29827b = null;
            baseVideoDetailActivity.detailVideoPlayer2 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
