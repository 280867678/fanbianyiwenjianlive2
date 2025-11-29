package b.b.a.a.a0;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public class a implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f1964a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.i f1965b;

    public a(TabLayout.i iVar, View view) {
        this.f1965b = iVar;
        this.f1964a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f1964a.getVisibility() == 0) {
            TabLayout.i iVar = this.f1965b;
            View view2 = this.f1964a;
            int i9 = TabLayout.i.m;
            iVar.g(view2);
        }
    }
}
