package cd;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.support.p022v7.widget.MenuPopupWindow;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̖̙̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class View$OnKeyListenerC22765 extends AbstractC22746 implements View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener, AbstractC22750 {
    private final Context mContext;

    /* renamed from: ̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private View f68882;

    /* renamed from: ̖̗̙̗̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68883;

    /* renamed from: ̗̖̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private final int f68885;

    /* renamed from: ̗̖̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private PopupWindow.OnDismissListener f68886;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private final C22807 f68888;

    /* renamed from: ̗̖̙̗̗̙̖  reason: not valid java name and contains not printable characters */
    final MenuPopupWindow f68889;

    /* renamed from: ̗̖̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    private final C22808 f68890;

    /* renamed from: ̗̖̙̗̙̗̖  reason: not valid java name and contains not printable characters */
    private final int f68891;

    /* renamed from: ̗̙̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private final int f68892;

    /* renamed from: ̗̙̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private ViewTreeObserver f68893;

    /* renamed from: ̗̙̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    private boolean f68894;

    /* renamed from: ̗̙̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private final boolean f68895;

    /* renamed from: ̗̙̖̗̙̙̖  reason: not valid java name and contains not printable characters */
    View f68896;

    /* renamed from: ̗̙̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68898;

    /* renamed from: ̗̙̗̖̙̙̙  reason: not valid java name and contains not printable characters */
    private boolean f68899;

    /* renamed from: ̗̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f68900;

    /* renamed from: ̗̖̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private final ViewTreeObserver.OnGlobalLayoutListener f68884 = new ViewTreeObserver$OnGlobalLayoutListenerC22764(this);

    /* renamed from: ̗̙̖̗̙̙̗  reason: not valid java name and contains not printable characters */
    private final View.OnAttachStateChangeListener f68897 = new View$OnAttachStateChangeListenerC22763(this);

    /* renamed from: ̗̖̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private int f68887 = 0;

    @Override // cd.AbstractC22750
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // cd.AbstractC22750
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // cd.AbstractC22746
    /* renamed from: ̗̖ */
    public void mo69085(C22807 r1) {
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̙̗̖̖̖ */
    public boolean mo72932() {
        return false;
    }

    public View$OnKeyListenerC22765(Context context, C22807 r4, View view, int i, int i2, boolean z) {
        this.mContext = context;
        this.f68888 = r4;
        this.f68895 = z;
        this.f68890 = new C22808(r4, LayoutInflater.from(context), this.f68895);
        this.f68885 = i;
        this.f68892 = i2;
        Resources resources = context.getResources();
        this.f68891 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C22901.abc_config_prefDialogWidth));
        this.f68882 = view;
        this.f68889 = new MenuPopupWindow(this.mContext, null, this.f68885, this.f68892);
        r4.m69061(this, context);
    }

    @Override // cd.AbstractC22746
    public void setForceShowIcon(boolean z) {
        this.f68890.setForceShowIcon(z);
    }

    @Override // cd.AbstractC22746
    public void setGravity(int i) {
        this.f68887 = i;
    }

    /* renamed from: ̗̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private boolean m73167() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f68899 || (view = this.f68882) == null) {
            return false;
        }
        this.f68896 = view;
        this.f68889.setOnDismissListener(this);
        this.f68889.setOnItemClickListener(this);
        this.f68889.setModal(true);
        View view2 = this.f68896;
        boolean z = this.f68893 == null;
        this.f68893 = view2.getViewTreeObserver();
        if (z) {
            this.f68893.addOnGlobalLayoutListener(this.f68884);
        }
        view2.addOnAttachStateChangeListener(this.f68897);
        this.f68889.setAnchorView(view2);
        this.f68889.setDropDownGravity(this.f68887);
        if (!this.f68894) {
            this.f68898 = m69122(this.f68890, null, this.mContext, this.f68891);
            this.f68894 = true;
        }
        this.f68889.setContentWidth(this.f68898);
        this.f68889.setInputMethodMode(2);
        this.f68889.̗̗(m73150());
        this.f68889.show();
        ListView listView = this.f68889.getListView();
        listView.setOnKeyListener(this);
        if (this.f68883 && this.f68888.m73222() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.mContext).inflate(C22826.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f68888.m73222());
            }
            frameLayout.setEnabled(false);
            listView.addHeaderView(frameLayout, null, false);
        }
        this.f68889.setAdapter(this.f68890);
        this.f68889.show();
        return true;
    }

    @Override // cd.AbstractC22759
    public void show() {
        if (!m73167()) {
            throw new IllegalStateException(CryptoBox.decrypt("40368BD6ABB03940814F80EA1C3160662B7EA8C67F99F0FD279EB481ACBBC0D2CF59850504DAAAD29EC05687109F1B5F586811C24D1E26B7"));
        }
    }

    @Override // cd.AbstractC22759
    public void dismiss() {
        if (isShowing()) {
            this.f68889.dismiss();
        }
    }

    @Override // cd.AbstractC22759
    public boolean isShowing() {
        return !this.f68899 && this.f68889.isShowing();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f68899 = true;
        this.f68888.close();
        ViewTreeObserver viewTreeObserver = this.f68893;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f68893 = this.f68896.getViewTreeObserver();
            }
            this.f68893.removeGlobalOnLayoutListener(this.f68884);
            this.f68893 = null;
        }
        this.f68896.removeOnAttachStateChangeListener(this.f68897);
        PopupWindow.OnDismissListener onDismissListener = this.f68886;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̖̙ */
    public void mo72931(boolean z) {
        this.f68894 = false;
        C22808 r1 = this.f68890;
        if (r1 != null) {
            r1.notifyDataSetChanged();
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69081(AbstractC22756 r1) {
        this.f68900 = r1;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69076(SubMenuC22769 r10) {
        if (r10.hasVisibleItems()) {
            C22752 r0 = new C22752(this.mContext, r10, this.f68896, this.f68895, this.f68885, this.f68892);
            r0.mo68981(this.f68900);
            r0.setForceShowIcon(AbstractC22746.m69124(r10));
            r0.setGravity(this.f68887);
            r0.setOnDismissListener(this.f68886);
            this.f68886 = null;
            this.f68888.m73214(false);
            if (r0.m73161(this.f68889.getHorizontalOffset(), this.f68889.getVerticalOffset())) {
                AbstractC22756 r02 = this.f68900;
                if (r02 == null) {
                    return true;
                }
                r02.mo68777(r10);
                return true;
            }
        }
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69079(C22807 r2, boolean z) {
        if (r2 == this.f68888) {
            dismiss();
            AbstractC22756 r0 = this.f68900;
            if (r0 != null) {
                r0.mo68778(r2, z);
            }
        }
    }

    @Override // cd.AbstractC22746
    public void setAnchorView(View view) {
        this.f68882 = view;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // cd.AbstractC22746
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f68886 = onDismissListener;
    }

    @Override // cd.AbstractC22759
    public ListView getListView() {
        return this.f68889.getListView();
    }

    @Override // cd.AbstractC22746
    public void setHorizontalOffset(int i) {
        this.f68889.setHorizontalOffset(i);
    }

    @Override // cd.AbstractC22746
    public void setVerticalOffset(int i) {
        this.f68889.setVerticalOffset(i);
    }

    @Override // cd.AbstractC22746
    /* renamed from: ̙̗̗ */
    public void mo73151(boolean z) {
        this.f68883 = z;
    }
}
