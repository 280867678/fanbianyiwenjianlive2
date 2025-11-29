package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ForwardingListener;
import androidx.appcompat.widget.TooltipCompat;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements MenuView.ItemView, View.OnClickListener, ActionMenuView.ActionMenuChildView {

    /* renamed from: f */
    public MenuItemImpl f586f;

    /* renamed from: g */
    public CharSequence f587g;

    /* renamed from: h */
    public Drawable f588h;

    /* renamed from: i */
    public MenuBuilder.ItemInvoker f589i;

    /* renamed from: j */
    public ForwardingListener f590j;

    /* renamed from: k */
    public PopupCallback f591k;

    /* renamed from: l */
    public boolean f592l;

    /* renamed from: m */
    public boolean f593m;

    /* renamed from: n */
    public int f594n;

    /* renamed from: o */
    public int f595o;

    /* renamed from: p */
    public int f596p;

    /* loaded from: classes.dex */
    private class ActionMenuItemForwardingListener extends ForwardingListener {
        public ActionMenuItemForwardingListener() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: b */
        public ShowableListMenu mo41832b() {
            PopupCallback popupCallback = ActionMenuItemView.this.f591k;
            if (popupCallback != null) {
                return popupCallback.mo42137a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* renamed from: c */
        public boolean mo41831c() {
            ShowableListMenu b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            MenuBuilder.ItemInvoker itemInvoker = actionMenuItemView.f589i;
            return itemInvoker != null && itemInvoker.mo42135a(actionMenuItemView.f586f) && (b = mo41832b()) != null && b.isShowing();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class PopupCallback {
        /* renamed from: a */
        public abstract ShowableListMenu mo42137a();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public void mo20458a(MenuItemImpl menuItemImpl, int i) {
        this.f586f = menuItemImpl;
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.m42256a(this));
        setId(menuItemImpl.getItemId());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setEnabled(menuItemImpl.isEnabled());
        if (menuItemImpl.hasSubMenu() && this.f590j == null) {
            this.f590j = new ActionMenuItemForwardingListener();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* renamed from: a */
    public boolean mo20464a() {
        return true;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    /* renamed from: b */
    public boolean mo42122b() {
        return m42343e();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    /* renamed from: c */
    public boolean mo42121c() {
        return m42343e() && this.f586f.getIcon() == null;
    }

    /* renamed from: e */
    public boolean m42343e() {
        return !TextUtils.isEmpty(getText());
    }

    /* renamed from: f */
    public final boolean m42342f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: g */
    public final void m42341g() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f587g);
        if (this.f588h != null && (!this.f586f.m42236n() || (!this.f592l && !this.f593m))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f587g : null);
        CharSequence contentDescription = this.f586f.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.f586f.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f586f.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z3) {
                charSequence = this.f586f.getTitle();
            }
            TooltipCompat.m41589a(this, charSequence);
            return;
        }
        TooltipCompat.m41589a(this, tooltipText);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f586f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.ItemInvoker itemInvoker = this.f589i;
        if (itemInvoker != null) {
            itemInvoker.mo42135a(this.f586f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f592l = m42342f();
        m42341g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean e = m42343e();
        if (e && (i4 = this.f595o) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(size, this.f594n);
        } else {
            i3 = this.f594n;
        }
        if (mode != 1073741824 && this.f594n > 0 && measuredWidth < i3) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), i2);
        }
        if (!e && this.f588h != null) {
            super.setPadding((getMeasuredWidth() - this.f588h.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener forwardingListener;
        if (!this.f586f.hasSubMenu() || (forwardingListener = this.f590j) == null || !forwardingListener.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f593m != z) {
            this.f593m = z;
            MenuItemImpl menuItemImpl = this.f586f;
            if (menuItemImpl != null) {
                menuItemImpl.m42252b();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f588h = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f596p;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            int i2 = this.f596p;
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
                intrinsicHeight = i2;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        setCompoundDrawables(drawable, null, null, null);
        m42341g();
    }

    public void setItemInvoker(MenuBuilder.ItemInvoker itemInvoker) {
        this.f589i = itemInvoker;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f595o = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(PopupCallback popupCallback) {
        this.f591k = popupCallback;
    }

    public void setTitle(CharSequence charSequence) {
        this.f587g = charSequence;
        m42341g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f592l = m42342f();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.ActionMenuItemView, i, 0);
        this.f594n = obtainStyledAttributes.getDimensionPixelSize(C0072R.styleable.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f596p = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f595o = -1;
        setSaveEnabled(false);
    }
}
