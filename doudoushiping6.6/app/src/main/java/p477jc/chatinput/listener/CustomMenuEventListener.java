package p477jc.chatinput.listener;

import p477jc.chatinput.menu.view.MenuFeature;
import p477jc.chatinput.menu.view.MenuItem;

/* renamed from: jc.chatinput.listener.CustomMenuEventListener */
/* loaded from: classes.dex */
public interface CustomMenuEventListener {
    void onMenuFeatureVisibilityChanged(int i, String str, MenuFeature menuFeature);

    boolean onMenuItemClick(String str, MenuItem menuItem);
}
