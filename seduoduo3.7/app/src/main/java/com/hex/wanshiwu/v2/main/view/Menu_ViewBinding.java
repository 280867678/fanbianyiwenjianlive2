package com.hex.wanshiwu.v2.main.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* renamed from: com.hex.wanshiwu.v2.main.view.Menu_ViewBinding */
/* loaded from: classes2.dex */
public class Menu_ViewBinding implements Unbinder {

    /* renamed from: a */
    public Menu f29266a;

    @UiThread
    public Menu_ViewBinding(Menu menu, View view) {
        this.f29266a = menu;
        menu.menuTitle = (TextView) Utils.m36106b(view, R.id.menu_title, "field 'menuTitle'", TextView.class);
        menu.menuIcon = (ImageView) Utils.m36106b(view, R.id.menu_icon, "field 'menuIcon'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        Menu menu = this.f29266a;
        if (menu != null) {
            this.f29266a = null;
            menu.menuTitle = null;
            menu.menuIcon = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
