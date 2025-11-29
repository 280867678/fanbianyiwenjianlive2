package com.niming.weipa.p274ui.focus_on;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.xsl.exvideolib.view.XVideoPlayer;

/* renamed from: com.niming.weipa.ui.focus_on.BaseVideoDetailActivity_ViewBinding */
/* loaded from: classes2.dex */
public class BaseVideoDetailActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseVideoDetailActivity f27430b;

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity) {
        this(baseVideoDetailActivity, baseVideoDetailActivity.getWindow().getDecorView());
    }

    @UiThread
    public BaseVideoDetailActivity_ViewBinding(BaseVideoDetailActivity baseVideoDetailActivity, View view) {
        this.f27430b = baseVideoDetailActivity;
        baseVideoDetailActivity.detailVideoPlayer = (XVideoPlayer) Utils.m30443b(view, R.id.detailVideoPlayer, "field 'detailVideoPlayer'", XVideoPlayer.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseVideoDetailActivity baseVideoDetailActivity = this.f27430b;
        if (baseVideoDetailActivity != null) {
            this.f27430b = null;
            baseVideoDetailActivity.detailVideoPlayer = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
