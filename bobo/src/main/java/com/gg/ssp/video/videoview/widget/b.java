package com.gg.ssp.video.videoview.widget;

import android.os.Bundle;
import com.gg.ssp.video.videoview.d.a;

/* access modifiers changed from: package-private */
/* compiled from: BaseVideoView */
public class b implements com.gg.ssp.video.videoview.c.b {
    final /* synthetic */ BaseVideoView a;

    b(BaseVideoView baseVideoView) {
        this.a = baseVideoView;
    }

    @Override // com.gg.ssp.video.videoview.c.b
    public void a(int i, Bundle bundle) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("onError : code = ");
        sb.append(i);
        sb.append(", Message = ");
        if (bundle == null) {
            str = "no message";
        } else {
            str = bundle.toString();
        }
        sb.append(str);
        a.c("BaseVideoView", sb.toString());
        if (this.a.f != null) {
            this.a.f.a(i, bundle);
        }
    }
}
