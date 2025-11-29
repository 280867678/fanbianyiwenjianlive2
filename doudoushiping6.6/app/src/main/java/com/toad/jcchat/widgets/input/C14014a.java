package com.toad.jcchat.widgets.input;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.toad.jcchat.widgets.input.ChatInputViewChat;
import p477jc.chatinput.emoji.EmoticonsKeyboardUtils;
import p477jc.chatinput.listener.CustomMenuEventListener;
import p477jc.chatinput.menu.Menu;
import p477jc.chatinput.menu.collection.MenuCollection;
import p477jc.chatinput.menu.collection.MenuFeatureCollection;
import p477jc.chatinput.menu.view.MenuFeature;
import p477jc.chatinput.menu.view.MenuItem;
import p477jc.chatinput.utils.SimpleCommonUtils;

/* renamed from: com.toad.jcchat.widgets.input.a */
/* loaded from: classes5.dex */
public class C14014a {

    /* renamed from: a */
    public static final String f48619a = SimpleCommonUtils.formatTag(C14014a.class.getSimpleName());

    /* renamed from: b */
    private ChatInputViewChat.ChatInputModel f48620b;

    /* renamed from: c */
    private ChatInputViewChat f48621c;

    /* renamed from: d */
    private LinearLayout f48622d;

    /* renamed from: e */
    private LinearLayout f48623e;

    /* renamed from: f */
    private FrameLayout f48624f;

    /* renamed from: g */
    private Context f48625g;

    /* renamed from: h */
    private MenuItemCollectionChat f48626h;

    /* renamed from: i */
    private MenuFeatureCollection f48627i;

    /* renamed from: j */
    private CustomMenuEventListener f48628j;

    /* renamed from: k */
    private View f48629k;

    public C14014a(ChatInputViewChat chatInputViewChat, ChatInputViewChat.ChatInputModel chatInputModel) {
        this.f48620b = ChatInputViewChat.ChatInputModel.MODELA;
        this.f48620b = chatInputModel;
        this.f48621c = chatInputViewChat;
        this.f48625g = chatInputViewChat.getContext();
        this.f48622d = chatInputViewChat.getChatInputContainer();
        this.f48623e = chatInputViewChat.getMenuItemContainer();
        this.f48624f = chatInputViewChat.getMenuContainer();
        m25368d();
        m25367e();
    }

    /* renamed from: a */
    private void m25381a(LinearLayout linearLayout, int i, String... strArr) {
        if (!(linearLayout == null || strArr == null)) {
            for (String str : strArr) {
                View view = this.f48626h.get(str);
                if (view == null) {
                    Log.e(f48619a, "Can't find view by tag " + str + ".");
                } else {
                    linearLayout.addView(view, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25378a(String str) {
        View view = (View) this.f48627i.get(str);
        if (view == null) {
            String str2 = f48619a;
            Log.i(str2, "Can't find MenuFeature to show by tag:" + str);
        } else if (view.getVisibility() == 0 && this.f48624f.getVisibility() == 0) {
            this.f48621c.m25436c();
        } else {
            if (this.f48621c.m25406p()) {
                this.f48621c.setPendingShowMenu(true);
                EmoticonsKeyboardUtils.closeSoftKeyboard(this.f48621c.getInputView());
            } else {
                this.f48621c.m25430e();
            }
            this.f48621c.m25410n();
            m25382a();
            view.setVisibility(0);
            CustomMenuEventListener customMenuEventListener = this.f48628j;
            if (customMenuEventListener != null) {
                customMenuEventListener.onMenuFeatureVisibilityChanged(0, str, (MenuFeature) view);
            }
            this.f48629k = view;
        }
    }

    /* renamed from: a */
    private void m25373a(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            this.f48621c.setShowBottomMenu(Boolean.FALSE);
            return;
        }
        this.f48621c.setShowBottomMenu(Boolean.TRUE);
        m25381a(this.f48623e, -1, strArr);
    }

    /* renamed from: d */
    private void m25368d() {
        MenuItemCollectionChat menuItemCollectionChat = new MenuItemCollectionChat(this.f48625g, this.f48620b);
        this.f48626h = menuItemCollectionChat;
        menuItemCollectionChat.setMenuCollectionChangedListener(new MenuCollection.MenuCollectionChangedListener() { // from class: com.toad.jcchat.widgets.input.a.1
            @Override // p477jc.chatinput.menu.collection.MenuCollection.MenuCollectionChangedListener
            public void addMenu(String str, View view) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.input.a.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        C14014a.this.f48621c.getInputView().clearFocus();
                        String str2 = (String) view2.getTag();
                        if (C14014a.this.f48628j != null && C14014a.this.f48628j.onMenuItemClick(str2, (MenuItem) view2)) {
                            C14014a.this.m25378a(str2);
                        }
                    }
                });
            }
        });
        MenuFeatureCollection menuFeatureCollection = new MenuFeatureCollection(this.f48625g);
        this.f48627i = menuFeatureCollection;
        menuFeatureCollection.setMenuCollectionChangedListener(new MenuCollection.MenuCollectionChangedListener() { // from class: com.toad.jcchat.widgets.input.a.2
            @Override // p477jc.chatinput.menu.collection.MenuCollection.MenuCollectionChangedListener
            public void addMenu(String str, View view) {
                view.setVisibility(8);
                C14014a.this.f48624f.addView(view);
            }
        });
    }

    /* renamed from: e */
    private void m25367e() {
        m25373a(Menu.TAG_CAMERA, Menu.TAG_GALLERY, Menu.TAG_EMOJI, Menu.TAG_PAY);
    }

    /* renamed from: a */
    public void m25382a() {
        View view = this.f48629k;
        if (view != null && view.getVisibility() != 8) {
            this.f48629k.setVisibility(8);
            CustomMenuEventListener customMenuEventListener = this.f48628j;
            if (customMenuEventListener != null) {
                customMenuEventListener.onMenuFeatureVisibilityChanged(8, (String) this.f48629k.getTag(), (MenuFeature) this.f48629k);
            }
        }
    }

    /* renamed from: a */
    public void m25377a(String str, int i, int i2) {
        this.f48626h.addCustomMenuItem(str, i);
        this.f48627i.addMenuFeature(str, i2);
    }

    /* renamed from: a */
    public void m25376a(String str, MenuItem menuItem, MenuFeature menuFeature) {
        this.f48626h.addCustomMenuItem(str, menuItem);
        this.f48627i.addMenuFeature(str, menuFeature);
    }

    /* renamed from: a */
    public void m25375a(CustomMenuEventListener customMenuEventListener) {
        this.f48628j = customMenuEventListener;
    }

    /* renamed from: a */
    public void m25374a(Menu menu) {
        if (menu.isCustomize()) {
            this.f48623e.removeAllViews();
            m25381a(this.f48622d, 1, menu.getLeft());
            LinearLayout linearLayout = this.f48622d;
            m25381a(linearLayout, linearLayout.getChildCount() - 1, menu.getRight());
            m25373a(menu.getBottom());
        }
    }

    /* renamed from: b */
    public MenuItemCollectionChat m25372b() {
        return this.f48626h;
    }

    /* renamed from: c */
    public MenuFeatureCollection m25370c() {
        return this.f48627i;
    }
}
