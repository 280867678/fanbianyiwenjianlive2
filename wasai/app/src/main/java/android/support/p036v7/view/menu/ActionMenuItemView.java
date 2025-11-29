package android.support.p036v7.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.widget.ActionMenuView;
import android.support.p036v7.widget.AppCompatTextView;
import android.support.p036v7.widget.ForwardingListener;
import android.support.p036v7.widget.TooltipCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.v7.view.menu.ActionMenuItemView */
/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements MenuView.AbstractC0615a, ActionMenuView.AbstractC0624a, View.OnClickListener {

    /* renamed from: b */
    MenuItemImpl f3107b;

    /* renamed from: c */
    MenuBuilder.AbstractC0606b f3108c;

    /* renamed from: d */
    AbstractC0598b f3109d;

    /* renamed from: e */
    private CharSequence f3110e;

    /* renamed from: f */
    private Drawable f3111f;

    /* renamed from: g */
    private ForwardingListener f3112g;

    /* renamed from: h */
    private boolean f3113h;

    /* renamed from: i */
    private boolean f3114i;

    /* renamed from: j */
    private int f3115j;

    /* renamed from: k */
    private int f3116k;

    /* renamed from: l */
    private int f3117l;

    /* renamed from: android.support.v7.view.menu.ActionMenuItemView$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0598b {
        /* renamed from: a */
        public abstract ShowableListMenu mo21859a();
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public boolean mo22908a() {
        return true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.f3113h = m23055e();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.ActionMenuItemView, i, 0);
        this.f3115j = obtainStyledAttributes.getDimensionPixelSize(C0512a.C0522j.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f3117l = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f3116k = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3113h = m23055e();
        m23054f();
    }

    /* renamed from: e */
    private boolean m23055e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.f3116k = i;
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    public MenuItemImpl getItemData() {
        return this.f3107b;
    }

    @Override // android.support.p036v7.view.menu.MenuView.AbstractC0615a
    /* renamed from: a */
    public void mo22907a(MenuItemImpl jVar, int i) {
        this.f3107b = jVar;
        setIcon(jVar.getIcon());
        setTitle(jVar.m22965a((MenuView.AbstractC0615a) this));
        setId(jVar.getItemId());
        setVisibility(jVar.isVisible() ? 0 : 8);
        setEnabled(jVar.isEnabled());
        if (jVar.hasSubMenu() && this.f3112g == null) {
            this.f3112g = new C0597a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener apVar;
        if (!this.f3107b.hasSubMenu() || (apVar = this.f3112g) == null || !apVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.AbstractC0606b bVar = this.f3108c;
        if (bVar != null) {
            bVar.mo22854a(this.f3107b);
        }
    }

    public void setItemInvoker(MenuBuilder.AbstractC0606b bVar) {
        this.f3108c = bVar;
    }

    public void setPopupCallback(AbstractC0598b bVar) {
        this.f3109d = bVar;
    }

    public void setExpandedFormat(boolean z) {
        if (this.f3114i != z) {
            this.f3114i = z;
            MenuItemImpl jVar = this.f3107b;
            if (jVar != null) {
                jVar.m22946h();
            }
        }
    }

    /* renamed from: f */
    private void m23054f() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f3110e);
        if (this.f3111f != null && (!this.f3107b.m22941m() || (!this.f3113h && !this.f3114i))) {
            z = false;
        }
        boolean z3 = z2 & z;
        CharSequence charSequence = null;
        setText(z3 ? this.f3110e : null);
        CharSequence contentDescription = this.f3107b.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.f3107b.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f3107b.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z3) {
                charSequence = this.f3107b.getTitle();
            }
            TooltipCompat.m21946a(this, charSequence);
            return;
        }
        TooltipCompat.m21946a(this, tooltipText);
    }

    public void setIcon(Drawable drawable) {
        this.f3111f = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f3117l;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            int i2 = this.f3117l;
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (intrinsicWidth * (i2 / intrinsicHeight));
                intrinsicHeight = i2;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        setCompoundDrawables(drawable, null, null, null);
        m23054f();
    }

    /* renamed from: b */
    public boolean m23056b() {
        return !TextUtils.isEmpty(getText());
    }

    public void setTitle(CharSequence charSequence) {
        this.f3110e = charSequence;
        m23054f();
    }

    @Override // android.support.p036v7.widget.ActionMenuView.AbstractC0624a
    /* renamed from: c */
    public boolean mo21858c() {
        return m23056b() && this.f3107b.getIcon() == null;
    }

    @Override // android.support.p036v7.widget.ActionMenuView.AbstractC0624a
    /* renamed from: d */
    public boolean mo21857d() {
        return m23056b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean b = m23056b();
        if (b && (i3 = this.f3116k) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f3115j) : this.f3115j;
        if (mode != 1073741824 && this.f3115j > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), i2);
        }
        if (!b && this.f3111f != null) {
            super.setPadding((getMeasuredWidth() - this.f3111f.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    /* renamed from: android.support.v7.view.menu.ActionMenuItemView$a */
    /* loaded from: classes.dex */
    private class C0597a extends ForwardingListener {
        public C0597a() {
            super(ActionMenuItemView.this);
        }

        @Override // android.support.p036v7.widget.ForwardingListener
        /* renamed from: a */
        public ShowableListMenu mo21722a() {
            if (ActionMenuItemView.this.f3109d != null) {
                return ActionMenuItemView.this.f3109d.mo21859a();
            }
            return null;
        }

        @Override // android.support.p036v7.widget.ForwardingListener
        /* renamed from: b */
        protected boolean mo21721b() {
            ShowableListMenu a;
            return ActionMenuItemView.this.f3108c != null && ActionMenuItemView.this.f3108c.mo22854a(ActionMenuItemView.this.f3107b) && (a = mo21722a()) != null && a.mo22188d();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }
}
