package co.tinode.tindroid.widgets.input;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.widgets.input.ChatInputViewAgent;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.collection.MenuCollection;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.ViewUtil;

/* loaded from: classes2.dex */
public class MenuItemCollectionAgent extends MenuCollection {
    public MenuItemCollectionAgent(Context context, ChatInputViewAgent.ChatInputModel chatInputModel) {
        super(context);
        if (chatInputModel == ChatInputViewAgent.ChatInputModel.MODELA) {
            initDefaultMenuA();
        } else {
            initDefaultMenuB();
        }
    }

    private View inflaterMenu(int i) {
        return ViewUtil.formatViewWeight(this.mInflater.inflate(i, (ViewGroup) null), 1.0f);
    }

    private void initDefaultMenuA() {
        clear();
        put(Menu.TAG_CAMERA, inflaterMenu(C1528R.C1532layout.jccore_menu_item_camera));
        put(Menu.TAG_GALLERY, inflaterMenu(C1528R.C1532layout.jccore_menu_item_photo));
        put(Menu.TAG_EMOJI, inflaterMenu(C1528R.C1532layout.jccore_menu_item_emoji));
        put(Menu.TAG_PAY, inflaterMenu(C1528R.C1532layout.jccore_menu_item_pay));
    }

    private void initDefaultMenuB() {
        clear();
        put(Menu.TAG_CAMERA, inflaterMenu(C1528R.C1532layout.jccore_menu_item_camera_b));
        put(Menu.TAG_GALLERY, inflaterMenu(C1528R.C1532layout.jccore_menu_item_photo_b));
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
        Log.e(MenuCollection.TAG, "Collection menu item failed !");
    }
}
