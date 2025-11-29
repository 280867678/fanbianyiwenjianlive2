package tencent.p683v8;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* renamed from: tencent.v8.c */
/* loaded from: classes.dex */
public class TabLayout implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ View f22500a;
    public final /* synthetic */ TabLayout.TabView this$1;

    public TabLayout(TabLayout.TabView tabView, View view) {
        this.this$1 = tabView;
        this.f22500a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f22500a.getVisibility() == 0) {
            TabLayout.TabView tabView = this.this$1;
            View view2 = this.f22500a;
            int i9 = TabLayout.TabView.f2429k;
            tabView.m11710e(view2);
        }
    }
}
