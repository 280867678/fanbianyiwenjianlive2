package com.toad.jcchat.widgets.input;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.widgets.input.ChatInputViewChat;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.collection.MenuCollection;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.ViewUtil;

/* loaded from: classes5.dex */
public class MenuItemCollectionChat extends MenuCollection {
    public MenuItemCollectionChat(Context context, ChatInputViewChat.ChatInputModel chatInputModel) {
        super(context);
        if (chatInputModel == ChatInputViewChat.ChatInputModel.MODELA) {
            m25385a();
        } else {
            m25383b();
        }
    }

    /* renamed from: a */
    private View m25384a(int i) {
        return ViewUtil.formatViewWeight(this.mInflater.inflate(i, (ViewGroup) null), 1.0f);
    }

    /* renamed from: a */
    private void m25385a() {
        clear();
        put(Menu.TAG_CAMERA, m25384a(C13465R.C13469layout.jccore_menu_item_camera));
        put(Menu.TAG_GALLERY, m25384a(C13465R.C13469layout.jccore_menu_item_photo));
        put(Menu.TAG_EMOJI, m25384a(C13465R.C13469layout.jccore_menu_item_emoji));
    }

    /* renamed from: b */
    private void m25383b() {
        clear();
        put(Menu.TAG_CAMERA, m25384a(C13465R.C13469layout.jccore_menu_item_camera_b));
        put(Menu.TAG_GALLERY, m25384a(C13465R.C13469layout.jccore_menu_item_photo_b));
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
