package android.support.design.internal;

import android.content.Context;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class NavigationMenuView extends RecyclerView implements MenuView {
    @Override // android.support.p036v7.view.menu.MenuView
    /* renamed from: a */
    public void mo22855a(MenuBuilder hVar) {
    }

    public int getWindowAnimations() {
        return 0;
    }

    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }
}
