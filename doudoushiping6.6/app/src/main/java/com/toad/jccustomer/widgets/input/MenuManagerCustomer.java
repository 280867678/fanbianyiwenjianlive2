package com.toad.jccustomer.widgets.input;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.toad.jccustomer.widgets.input.ChatInputViewCustomer;
import p477jc.chatinput.emoji.EmoticonsKeyboardUtils;
import p477jc.chatinput.listener.CustomMenuEventListener;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.collection.MenuCollection;
import p477jc.chatinput.menu.collection.MenuFeatureCollection;
import p477jc.chatinput.menu.view.MenuFeature;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.SimpleCommonUtils;

/* loaded from: classes5.dex */
public class MenuManagerCustomer {
    public static final String TAG = SimpleCommonUtils.formatTag(MenuManagerCustomer.class.getSimpleName());
    public View lastMenuFeature;
    public LinearLayout mChatInputContainer;
    public ChatInputViewCustomer mChatInputView;
    public Context mContext;
    public CustomMenuEventListener mCustomMenuEventListener;
    public FrameLayout mMenuContainer;
    public MenuFeatureCollection mMenuFeatureCollection;
    public MenuItemCollectionCustomer mMenuItemCollection;
    public LinearLayout mMenuItemContainer;
    public ChatInputViewCustomer.ChatInputModel model;

    public MenuManagerCustomer(ChatInputViewCustomer chatInputViewCustomer, ChatInputViewCustomer.ChatInputModel chatInputModel) {
        this.model = ChatInputViewCustomer.ChatInputModel.MODELA;
        this.model = chatInputModel;
        this.mChatInputView = chatInputViewCustomer;
        this.mContext = chatInputViewCustomer.getContext();
        this.mChatInputContainer = chatInputViewCustomer.getChatInputContainer();
        this.mMenuItemContainer = chatInputViewCustomer.getMenuItemContainer();
        this.mMenuContainer = chatInputViewCustomer.getMenuContainer();
        initCollection();
        initDefaultMenu();
    }

    private void addBottomByTag(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            this.mChatInputView.setShowBottomMenu(Boolean.FALSE);
            return;
        }
        this.mChatInputView.setShowBottomMenu(Boolean.TRUE);
        addViews(this.mMenuItemContainer, -1, strArr);
    }

    private void addViews(LinearLayout linearLayout, int i, String... strArr) {
        if (!(linearLayout == null || strArr == null)) {
            for (String str : strArr) {
                View view = this.mMenuItemCollection.get(str);
                if (view == null) {
                    Log.e(TAG, "Can't find view by tag " + str + ".");
                } else {
                    linearLayout.addView(view, i);
                }
            }
        }
    }

    private void initCollection() {
        MenuItemCollectionCustomer menuItemCollectionCustomer = new MenuItemCollectionCustomer(this.mContext, this.model);
        this.mMenuItemCollection = menuItemCollectionCustomer;
        menuItemCollectionCustomer.setMenuCollectionChangedListener(new MenuCollection.MenuCollectionChangedListener() { // from class: com.toad.jccustomer.widgets.input.MenuManagerCustomer.1
            @Override // p477jc.chatinput.menu.collection.MenuCollection.MenuCollectionChangedListener
            public void addMenu(String str, View view) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.widgets.input.MenuManagerCustomer.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        MenuManagerCustomer.this.mChatInputView.getInputView().clearFocus();
                        String str2 = (String) view2.getTag();
                        if (MenuManagerCustomer.this.mCustomMenuEventListener != null && MenuManagerCustomer.this.mCustomMenuEventListener.onMenuItemClick(str2, (MenuItem) view2)) {
                            MenuManagerCustomer.this.showMenuFeatureByTag(str2);
                        }
                    }
                });
            }
        });
        MenuFeatureCollection menuFeatureCollection = new MenuFeatureCollection(this.mContext);
        this.mMenuFeatureCollection = menuFeatureCollection;
        menuFeatureCollection.setMenuCollectionChangedListener(new MenuCollection.MenuCollectionChangedListener() { // from class: com.toad.jccustomer.widgets.input.MenuManagerCustomer.2
            @Override // p477jc.chatinput.menu.collection.MenuCollection.MenuCollectionChangedListener
            public void addMenu(String str, View view) {
                view.setVisibility(8);
                MenuManagerCustomer.this.mMenuContainer.addView(view);
            }
        });
    }

    private void initDefaultMenu() {
        addBottomByTag(Menu.TAG_CAMERA, Menu.TAG_GALLERY, Menu.TAG_EMOJI, Menu.TAG_PAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMenuFeatureByTag(String str) {
        View view = (View) this.mMenuFeatureCollection.get(str);
        if (view == null) {
            String str2 = TAG;
            Log.i(str2, "Can't find MenuFeature to show by tag:" + str);
        } else if (view.getVisibility() == 0 && this.mMenuContainer.getVisibility() == 0) {
            this.mChatInputView.dismissMenuLayout();
        } else {
            if (this.mChatInputView.isKeyboardVisible()) {
                this.mChatInputView.setPendingShowMenu(true);
                EmoticonsKeyboardUtils.closeSoftKeyboard(this.mChatInputView.getInputView());
            } else {
                this.mChatInputView.showMenuLayout();
            }
            this.mChatInputView.hideDefaultMenuLayout();
            hideCustomMenu();
            view.setVisibility(0);
            CustomMenuEventListener customMenuEventListener = this.mCustomMenuEventListener;
            if (customMenuEventListener != null) {
                customMenuEventListener.onMenuFeatureVisibilityChanged(0, str, (MenuFeature) view);
            }
            this.lastMenuFeature = view;
        }
    }

    public void addCustomMenu(String str, int i, int i2) {
        this.mMenuItemCollection.addCustomMenuItem(str, i);
        this.mMenuFeatureCollection.addMenuFeature(str, i2);
    }

    public void addCustomMenu(String str, MenuItem menuItem, MenuFeature menuFeature) {
        this.mMenuItemCollection.addCustomMenuItem(str, menuItem);
        this.mMenuFeatureCollection.addMenuFeature(str, menuFeature);
    }

    public MenuFeatureCollection getMenuFeatureCollection() {
        return this.mMenuFeatureCollection;
    }

    public MenuItemCollectionCustomer getMenuItemCollection() {
        return this.mMenuItemCollection;
    }

    public void hideCustomMenu() {
        View view = this.lastMenuFeature;
        if (view != null && view.getVisibility() != 8) {
            this.lastMenuFeature.setVisibility(8);
            CustomMenuEventListener customMenuEventListener = this.mCustomMenuEventListener;
            if (customMenuEventListener != null) {
                customMenuEventListener.onMenuFeatureVisibilityChanged(8, (String) this.lastMenuFeature.getTag(), (MenuFeature) this.lastMenuFeature);
            }
        }
    }

    public void setCustomMenuClickListener(CustomMenuEventListener customMenuEventListener) {
        this.mCustomMenuEventListener = customMenuEventListener;
    }

    public void setMenu(Menu menu) {
        if (menu.isCustomize()) {
            this.mMenuItemContainer.removeAllViews();
            addViews(this.mChatInputContainer, 1, menu.getLeft());
            LinearLayout linearLayout = this.mChatInputContainer;
            addViews(linearLayout, linearLayout.getChildCount() - 1, menu.getRight());
            addBottomByTag(menu.getBottom());
        }
    }
}
