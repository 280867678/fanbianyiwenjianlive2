package d.e.d.a1;

import a.b.a.h0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.c;
import d.e.d.o;

/* compiled from: CailingSetFragment.java */
/* loaded from: classes.dex */
public class b extends c {
    private FrameLayout v0;
    private WebView w0;

    private void d(View view) {
        this.v0 = (FrameLayout) view.findViewById(R.id.web_view_contain);
        this.w0 = d.getInstance().getWebView(this);
        if (this.w0 == null) {
            o.b(b());
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup viewGroup = (ViewGroup) this.w0.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.w0);
        }
        this.v0.addView(this.w0, layoutParams);
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_cailing_set, viewGroup, false);
    }

    public void c0() {
        d.getInstance().reset();
        b.super.c0();
    }

    public void a(View view, @h0 Bundle bundle) {
        b.super.a(view, bundle);
        d(view);
    }
}
