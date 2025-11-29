package p477jc.chatinput.menu.collection;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tinodesdk.C1908R;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.ViewUtil;

/* renamed from: jc.chatinput.menu.collection.MenuItemCollection */
/* loaded from: classes.dex */
public class MenuItemCollection extends MenuCollection {
    public MenuItemCollection(Context context) {
        super(context);
        initDefaultMenu();
    }

    private void initDefaultMenu() {
        put(Menu.TAG_VOICE, inflaterMenu(C1908R.C1912layout.jccore_menu_item_voice));
        put(Menu.TAG_GALLERY, inflaterMenu(C1908R.C1912layout.jccore_menu_item_photo));
        put(Menu.TAG_CAMERA, inflaterMenu(C1908R.C1912layout.jccore_menu_item_camera));
        put(Menu.TAG_EMOJI, inflaterMenu(C1908R.C1912layout.jccore_menu_item_emoji));
        put(Menu.TAG_SEND, inflaterMenu(C1908R.C1912layout.jccore_menu_item_send));
    }

    private View inflaterMenu(int i) {
        return ViewUtil.formatViewWeight(this.mInflater.inflate(i, (ViewGroup) null), 1.0f);
    }

    public void addCustomMenuItem(String str, int i) {
        addCustomMenuItem(str, this.mInflater.inflate(i, (ViewGroup) null));
    }

    public void addCustomMenuItem(String str, View view) {
        if (view instanceof MenuItem) {
            view.setClickable(true);
            addMenu(str, ViewUtil.formatViewWeight(view, 1.0f));
            return;
        }
        Log.e(TAG, "Collection menu item failed !");
    }
}
