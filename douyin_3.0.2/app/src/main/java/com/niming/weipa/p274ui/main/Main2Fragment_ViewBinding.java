package com.niming.weipa.p274ui.main;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.flyco.tablayout.CommonTabLayout;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.main.Main2Fragment_ViewBinding */
/* loaded from: classes2.dex */
public class Main2Fragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private Main2Fragment f28132b;

    @UiThread
    public Main2Fragment_ViewBinding(Main2Fragment main2Fragment, View view) {
        this.f28132b = main2Fragment;
        main2Fragment.container = (FrameLayout) Utils.m30443b(view, R.id.container, "field 'container'", FrameLayout.class);
        main2Fragment.tab = (CommonTabLayout) Utils.m30443b(view, R.id.tab, "field 'tab'", CommonTabLayout.class);
        main2Fragment.viewTop = Utils.m30447a(view, (int) R.id.viewTop, "field 'viewTop'");
        main2Fragment.viewBottom = Utils.m30447a(view, (int) R.id.viewBottom, "field 'viewBottom'");
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        Main2Fragment main2Fragment = this.f28132b;
        if (main2Fragment != null) {
            this.f28132b = null;
            main2Fragment.container = null;
            main2Fragment.tab = null;
            main2Fragment.viewTop = null;
            main2Fragment.viewBottom = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
