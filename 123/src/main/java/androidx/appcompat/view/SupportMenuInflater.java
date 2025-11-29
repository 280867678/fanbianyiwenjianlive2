package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class SupportMenuInflater extends MenuInflater {
    static final Class<?>[] ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE = ACTION_VIEW_CONSTRUCTOR_SIGNATURE;
    static final Class<?>[] ACTION_VIEW_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class};
    static final String LOG_TAG = "SupportMenuInflater";
    static final int NO_ID = 0;
    private static final String XML_GROUP = "group";
    private static final String XML_ITEM = "item";
    private static final String XML_MENU = "menu";
    final Object[] mActionProviderConstructorArguments = this.mActionViewConstructorArguments;
    final Object[] mActionViewConstructorArguments;
    Context mContext;
    private Object mRealOwner;

    private static class InflatedOnMenuItemClickListener implements OnMenuItemClickListener {
        private static final Class<?>[] PARAM_TYPES = new Class[]{MenuItem.class};
        private Method mMethod;
        private Object mRealOwner;

        public InflatedOnMenuItemClickListener(Object obj, String str) {
            this.mRealOwner = obj;
            obj = obj.getClass();
            try {
                this.mMethod = obj.getMethod(str, PARAM_TYPES);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Couldn't resolve menu item onClick handler ");
                stringBuilder.append(str);
                stringBuilder.append(" in class ");
                stringBuilder.append(obj.getName());
                InflateException inflateException = new InflateException(stringBuilder.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.mMethod.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.mMethod.invoke(this.mRealOwner, new Object[]{menuItem})).booleanValue();
                }
                this.mMethod.invoke(this.mRealOwner, new Object[]{menuItem});
                return true;
            } catch (MenuItem menuItem2) {
                throw new RuntimeException(menuItem2);
            }
        }
    }

    private class MenuState {
        private static final int defaultGroupId = 0;
        private static final int defaultItemCategory = 0;
        private static final int defaultItemCheckable = 0;
        private static final boolean defaultItemChecked = false;
        private static final boolean defaultItemEnabled = true;
        private static final int defaultItemId = 0;
        private static final int defaultItemOrder = 0;
        private static final boolean defaultItemVisible = true;
        private int groupCategory;
        private int groupCheckable;
        private boolean groupEnabled;
        private int groupId;
        private int groupOrder;
        private boolean groupVisible;
        ActionProvider itemActionProvider;
        private String itemActionProviderClassName;
        private String itemActionViewClassName;
        private int itemActionViewLayout;
        private boolean itemAdded;
        private int itemAlphabeticModifiers;
        private char itemAlphabeticShortcut;
        private int itemCategoryOrder;
        private int itemCheckable;
        private boolean itemChecked;
        private CharSequence itemContentDescription;
        private boolean itemEnabled;
        private int itemIconResId;
        private ColorStateList itemIconTintList = null;
        private Mode itemIconTintMode = null;
        private int itemId;
        private String itemListenerMethodName;
        private int itemNumericModifiers;
        private char itemNumericShortcut;
        private int itemShowAsAction;
        private CharSequence itemTitle;
        private CharSequence itemTitleCondensed;
        private CharSequence itemTooltipText;
        private boolean itemVisible;
        private Menu menu;

        public MenuState(Menu menu) {
            this.menu = menu;
            resetGroup();
        }

        public void resetGroup() {
            this.groupId = 0;
            this.groupCategory = 0;
            this.groupOrder = 0;
            this.groupCheckable = 0;
            this.groupVisible = true;
            this.groupEnabled = true;
        }

        public void readGroup(AttributeSet attributeSet) {
            attributeSet = SupportMenuInflater.this.mContext.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
            this.groupId = attributeSet.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.groupCategory = attributeSet.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.groupOrder = attributeSet.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.groupCheckable = attributeSet.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.groupVisible = attributeSet.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.groupEnabled = attributeSet.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            attributeSet.recycle();
        }

        public void readItem(AttributeSet attributeSet) {
            attributeSet = TintTypedArray.obtainStyledAttributes(SupportMenuInflater.this.mContext, attributeSet, R.styleable.MenuItem);
            this.itemId = attributeSet.getResourceId(R.styleable.MenuItem_android_id, 0);
            this.itemCategoryOrder = (attributeSet.getInt(R.styleable.MenuItem_android_menuCategory, this.groupCategory) & SupportMenu.CATEGORY_MASK) | (attributeSet.getInt(R.styleable.MenuItem_android_orderInCategory, this.groupOrder) & 65535);
            this.itemTitle = attributeSet.getText(R.styleable.MenuItem_android_title);
            this.itemTitleCondensed = attributeSet.getText(R.styleable.MenuItem_android_titleCondensed);
            this.itemIconResId = attributeSet.getResourceId(R.styleable.MenuItem_android_icon, 0);
            this.itemAlphabeticShortcut = getShortcut(attributeSet.getString(R.styleable.MenuItem_android_alphabeticShortcut));
            this.itemAlphabeticModifiers = attributeSet.getInt(R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.itemNumericShortcut = getShortcut(attributeSet.getString(R.styleable.MenuItem_android_numericShortcut));
            this.itemNumericModifiers = attributeSet.getInt(R.styleable.MenuItem_numericModifiers, 4096);
            if (attributeSet.hasValue(R.styleable.MenuItem_android_checkable)) {
                this.itemCheckable = attributeSet.getBoolean(R.styleable.MenuItem_android_checkable, false);
            } else {
                this.itemCheckable = this.groupCheckable;
            }
            this.itemChecked = attributeSet.getBoolean(R.styleable.MenuItem_android_checked, false);
            this.itemVisible = attributeSet.getBoolean(R.styleable.MenuItem_android_visible, this.groupVisible);
            this.itemEnabled = attributeSet.getBoolean(R.styleable.MenuItem_android_enabled, this.groupEnabled);
            this.itemShowAsAction = attributeSet.getInt(R.styleable.MenuItem_showAsAction, -1);
            this.itemListenerMethodName = attributeSet.getString(R.styleable.MenuItem_android_onClick);
            this.itemActionViewLayout = attributeSet.getResourceId(R.styleable.MenuItem_actionLayout, 0);
            this.itemActionViewClassName = attributeSet.getString(R.styleable.MenuItem_actionViewClass);
            this.itemActionProviderClassName = attributeSet.getString(R.styleable.MenuItem_actionProviderClass);
            Object obj = this.itemActionProviderClassName != null ? 1 : null;
            if (obj != null && this.itemActionViewLayout == 0 && this.itemActionViewClassName == null) {
                this.itemActionProvider = (ActionProvider) newInstance(this.itemActionProviderClassName, SupportMenuInflater.ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE, SupportMenuInflater.this.mActionProviderConstructorArguments);
            } else {
                if (obj != null) {
                    Log.w(SupportMenuInflater.LOG_TAG, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.itemActionProvider = null;
            }
            this.itemContentDescription = attributeSet.getText(R.styleable.MenuItem_contentDescription);
            this.itemTooltipText = attributeSet.getText(R.styleable.MenuItem_tooltipText);
            if (attributeSet.hasValue(R.styleable.MenuItem_iconTintMode)) {
                this.itemIconTintMode = DrawableUtils.parseTintMode(attributeSet.getInt(R.styleable.MenuItem_iconTintMode, -1), this.itemIconTintMode);
            } else {
                this.itemIconTintMode = null;
            }
            if (attributeSet.hasValue(R.styleable.MenuItem_iconTint)) {
                this.itemIconTintList = attributeSet.getColorStateList(R.styleable.MenuItem_iconTint);
            } else {
                this.itemIconTintList = null;
            }
            attributeSet.recycle();
            this.itemAdded = false;
        }

        private char getShortcut(String str) {
            return str == null ? '\u0000' : str.charAt(0);
        }

        private void setItem(MenuItem menuItem) {
            Object obj = null;
            menuItem.setChecked(this.itemChecked).setVisible(this.itemVisible).setEnabled(this.itemEnabled).setCheckable(this.itemCheckable >= 1).setTitleCondensed(this.itemTitleCondensed).setIcon(this.itemIconResId);
            int i = this.itemShowAsAction;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.itemListenerMethodName != null) {
                if (SupportMenuInflater.this.mContext.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(SupportMenuInflater.this.getRealOwner(), this.itemListenerMethodName));
            }
            if (this.itemCheckable >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).setExclusiveCheckable(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).setExclusiveCheckable(true);
                }
            }
            String str = this.itemActionViewClassName;
            if (str != null) {
                menuItem.setActionView((View) newInstance(str, SupportMenuInflater.ACTION_VIEW_CONSTRUCTOR_SIGNATURE, SupportMenuInflater.this.mActionViewConstructorArguments));
                obj = 1;
            }
            i = this.itemActionViewLayout;
            if (i > 0) {
                if (obj == null) {
                    menuItem.setActionView(i);
                } else {
                    Log.w(SupportMenuInflater.LOG_TAG, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            ActionProvider actionProvider = this.itemActionProvider;
            if (actionProvider != null) {
                MenuItemCompat.setActionProvider(menuItem, actionProvider);
            }
            MenuItemCompat.setContentDescription(menuItem, this.itemContentDescription);
            MenuItemCompat.setTooltipText(menuItem, this.itemTooltipText);
            MenuItemCompat.setAlphabeticShortcut(menuItem, this.itemAlphabeticShortcut, this.itemAlphabeticModifiers);
            MenuItemCompat.setNumericShortcut(menuItem, this.itemNumericShortcut, this.itemNumericModifiers);
            Mode mode = this.itemIconTintMode;
            if (mode != null) {
                MenuItemCompat.setIconTintMode(menuItem, mode);
            }
            ColorStateList colorStateList = this.itemIconTintList;
            if (colorStateList != null) {
                MenuItemCompat.setIconTintList(menuItem, colorStateList);
            }
        }

        public void addItem() {
            this.itemAdded = true;
            setItem(this.menu.add(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle));
        }

        public SubMenu addSubMenuItem() {
            this.itemAdded = true;
            SubMenu addSubMenu = this.menu.addSubMenu(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle);
            setItem(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean hasAddedItem() {
            return this.itemAdded;
        }

        private <T> T newInstance(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                clsArr = Class.forName(str, false, SupportMenuInflater.this.mContext.getClassLoader()).getConstructor(clsArr);
                clsArr.setAccessible(true);
                str = clsArr.newInstance(objArr);
                return str;
            } catch (Class<?>[] clsArr2) {
                objArr = new StringBuilder();
                objArr.append("Cannot instantiate class: ");
                objArr.append(str);
                Log.w(SupportMenuInflater.LOG_TAG, objArr.toString(), clsArr2);
                return null;
            }
        }
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.mContext = context;
        this.mActionViewConstructorArguments = new Object[]{context};
    }

    public void inflate(@LayoutRes int i, Menu menu) {
        String str = "Error inflating menu XML";
        if (menu instanceof SupportMenu) {
            XmlResourceParser xmlResourceParser = null;
            try {
                xmlResourceParser = this.mContext.getResources().getLayout(i);
                parseMenu(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            } catch (int i2) {
                throw new InflateException(str, i2);
            } catch (int i22) {
                throw new InflateException(str, i22);
            } catch (Throwable th) {
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            }
        } else {
            super.inflate(i22, menu);
        }
    }

    private void parseMenu(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        Object obj;
        Object obj2;
        String str;
        MenuState menuState = new MenuState(menu);
        menu = xmlPullParser.getEventType();
        do {
            String str2 = XML_MENU;
            if (menu == 2) {
                menu = xmlPullParser.getName();
                if (menu.equals(str2)) {
                    menu = xmlPullParser.next();
                } else {
                    attributeSet = new StringBuilder();
                    attributeSet.append("Expecting menu, got ");
                    attributeSet.append(menu);
                    throw new RuntimeException(attributeSet.toString());
                }
            }
            menu = xmlPullParser.next();
            i = menu;
            obj = null;
            menu = null;
            obj2 = null;
            while (menu == null) {
                String str3;
                String name;
                ActionProvider actionProvider;
                if (i == 1) {
                    str3 = XML_ITEM;
                    str = XML_GROUP;
                    if (i == 2) {
                        if (i != 3) {
                            name = xmlPullParser.getName();
                            if (obj2 == null && name.equals(r8)) {
                                obj = null;
                                obj2 = null;
                            } else if (name.equals(str)) {
                                menuState.resetGroup();
                            } else if (name.equals(str3)) {
                                if (name.equals(str2)) {
                                    menu = true;
                                }
                            } else if (!menuState.hasAddedItem()) {
                                actionProvider = menuState.itemActionProvider;
                                if (actionProvider == null && actionProvider.hasSubMenu()) {
                                    menuState.addSubMenuItem();
                                } else {
                                    menuState.addItem();
                                }
                            }
                        }
                    } else if (obj2 != null) {
                        name = xmlPullParser.getName();
                        if (name.equals(str)) {
                            menuState.readGroup(attributeSet);
                        } else if (name.equals(str3)) {
                            menuState.readItem(attributeSet);
                        } else if (name.equals(str2)) {
                            obj = name;
                            obj2 = 1;
                        } else {
                            parseMenu(xmlPullParser, attributeSet, menuState.addSubMenuItem());
                        }
                    }
                    i = xmlPullParser.next();
                } else {
                    throw new RuntimeException("Unexpected end of document");
                }
            }
        } while (menu != 1);
        i = menu;
        obj = null;
        menu = null;
        obj2 = null;
        while (menu == null) {
            if (i == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            str3 = XML_ITEM;
            str = XML_GROUP;
            if (i == 2) {
                if (obj2 != null) {
                    name = xmlPullParser.getName();
                    if (name.equals(str)) {
                        menuState.readGroup(attributeSet);
                    } else if (name.equals(str3)) {
                        menuState.readItem(attributeSet);
                    } else if (name.equals(str2)) {
                        obj = name;
                        obj2 = 1;
                    } else {
                        parseMenu(xmlPullParser, attributeSet, menuState.addSubMenuItem());
                    }
                }
            } else if (i != 3) {
                name = xmlPullParser.getName();
                if (obj2 == null) {
                }
                if (name.equals(str)) {
                    menuState.resetGroup();
                } else if (name.equals(str3)) {
                    if (name.equals(str2)) {
                        menu = true;
                    }
                } else if (!menuState.hasAddedItem()) {
                    actionProvider = menuState.itemActionProvider;
                    if (actionProvider == null) {
                    }
                    menuState.addItem();
                }
            }
            i = xmlPullParser.next();
        }
    }

    Object getRealOwner() {
        if (this.mRealOwner == null) {
            this.mRealOwner = findRealOwner(this.mContext);
        }
        return this.mRealOwner;
    }

    private Object findRealOwner(Object obj) {
        if (obj instanceof Activity) {
            return obj;
        }
        if (obj instanceof ContextWrapper) {
            obj = findRealOwner(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }
}
