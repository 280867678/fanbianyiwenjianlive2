package com.gg.ssp.video.videoview.widget;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.gg.ssp.video.videoview.d.a;

public class SuperContainer extends FrameLayout {
    final String a = "SuperContainer";
    private FrameLayout b;

    public SuperContainer(@NonNull Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        b(context);
    }

    private void b(Context context) {
        this.b = new FrameLayout(context);
        addView(this.b, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void setRenderView(View view) {
        c();
        this.b.addView(view, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    public void a() {
        c();
        b();
    }

    private void c() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
        a.a("SuperContainer", "detach all covers");
    }
}
