package com.toad.jccustomer.widgets.input;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.widgets.input.ChatInputViewCustomer;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.collection.MenuCollection;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.ViewUtil;

/* loaded from: classes5.dex */
public class MenuItemCollectionCustomer extends MenuCollection {
    public MenuItemCollectionCustomer(Context context, ChatInputViewCustomer.ChatInputModel chatInputModel) {
        super(context);
        if (chatInputModel == ChatInputViewCustomer.ChatInputModel.MODELA) {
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
        put(Menu.TAG_CAMERA, inflaterMenu(C14030R.C14034layout.jccore_menu_item_camera));
        put(Menu.TAG_GALLERY, inflaterMenu(C14030R.C14034layout.jccore_menu_item_photo));
        put(Menu.TAG_EMOJI, inflaterMenu(C14030R.C14034layout.jccore_menu_item_emoji));
    }

    private void initDefaultMenuB() {
        clear();
        put(Menu.TAG_CAMERA, inflaterMenu(C14030R.C14034layout.jccore_menu_item_camera_b));
        put(Menu.TAG_GALLERY, inflaterMenu(C14030R.C14034layout.jccore_menu_item_photo_b));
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
