package cd;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewCompat;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̙̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22752 implements AbstractC22818 {

    /* renamed from: ̗̙̖̗̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f68862 = 48;
    private final Context mContext;

    /* renamed from: ̖̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private View f68863;

    /* renamed from: ̗̖̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private final int f68864;

    /* renamed from: ̗̖̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private PopupWindow.OnDismissListener f68865;

    /* renamed from: ̗̖̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    private int f68866;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private final C22807 f68867;

    /* renamed from: ̗̖̙̗̗̙̙  reason: not valid java name and contains not printable characters */
    private final PopupWindow.OnDismissListener f68868;

    /* renamed from: ̗̙̖̖̗̗̖  reason: not valid java name and contains not printable characters */
    private final int f68869;

    /* renamed from: ̗̙̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    private AbstractC22746 f68870;

    /* renamed from: ̗̙̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private final boolean f68871;

    /* renamed from: ̗̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f68872;

    /* renamed from: ̗̙̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68873;

    public C22752(@AbstractC22905 Context context, @AbstractC22905 C22807 r9) {
        this(context, r9, null, false, C22897.popupMenuStyle, 0);
    }

    public C22752(@AbstractC22905 Context context, @AbstractC22905 C22807 r9, @AbstractC22905 View view) {
        this(context, r9, view, false, C22897.popupMenuStyle, 0);
    }

    public C22752(@AbstractC22905 Context context, @AbstractC22905 C22807 r9, @AbstractC22905 View view, boolean z, @AbstractC22377 int i) {
        this(context, r9, view, z, i, 0);
    }

    public C22752(@AbstractC22905 Context context, @AbstractC22905 C22807 r3, @AbstractC22905 View view, boolean z, @AbstractC22377 int i, @AbstractC22958 int i2) {
        this.f68866 = GravityCompat.START;
        this.f68868 = new C22751(this);
        this.mContext = context;
        this.f68867 = r3;
        this.f68863 = view;
        this.f68871 = z;
        this.f68864 = i;
        this.f68869 = i2;
    }

    public void setOnDismissListener(@AbstractC22926 PopupWindow.OnDismissListener onDismissListener) {
        this.f68865 = onDismissListener;
    }

    public void setAnchorView(@AbstractC22905 View view) {
        this.f68863 = view;
    }

    public void setForceShowIcon(boolean z) {
        this.f68873 = z;
        AbstractC22746 r0 = this.f68870;
        if (r0 != null) {
            r0.setForceShowIcon(z);
        }
    }

    public void setGravity(int i) {
        this.f68866 = i;
    }

    public int getGravity() {
        return this.f68866;
    }

    public void show() {
        if (!m73160()) {
            throw new IllegalStateException(CryptoBox.decrypt("356E0E0818E99571794B85D47756919A8FF701889ACC6659047C2F8DA5123A6D0A64117DAE9B521326EC3F047E88600758DD0B23D3C1B57A"));
        }
    }

    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73162(int i, int i2) {
        if (!m73161(i, i2)) {
            throw new IllegalStateException(CryptoBox.decrypt("356E0E0818E99571794B85D47756919A8FF701889ACC6659047C2F8DA5123A6D0A64117DAE9B521326EC3F047E88600758DD0B23D3C1B57A"));
        }
    }

    @AbstractC22905
    /* renamed from: ̗̙̙̙̙̖  reason: not valid java name and contains not printable characters */
    public AbstractC22746 m73163() {
        if (this.f68870 == null) {
            this.f68870 = m73159();
        }
        return this.f68870;
    }

    /* renamed from: ̗̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73160() {
        if (isShowing()) {
            return true;
        }
        if (this.f68863 == null) {
            return false;
        }
        m69114(0, 0, false, false);
        return true;
    }

    /* renamed from: ̗̙̖̙  reason: not valid java name and contains not printable characters */
    public boolean m73161(int i, int i2) {
        if (isShowing()) {
            return true;
        }
        if (this.f68863 == null) {
            return false;
        }
        m69114(i, i2, true, true);
        return true;
    }

    @AbstractC22905
    /* renamed from: ̗̙̖̖̙̙  reason: not valid java name and contains not printable characters */
    private AbstractC22746 m73159() {
        AbstractC22746 r0;
        Display defaultDisplay = ((WindowManager) this.mContext.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"))).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        if (Math.min(point.x, point.y) >= this.mContext.getResources().getDimensionPixelSize(C22901.abc_cascading_menus_min_smallest_width)) {
            r0 = new View$OnKeyListenerC22795(this.mContext, this.f68863, this.f68864, this.f68869, this.f68871);
        } else {
            r0 = new View$OnKeyListenerC22765(this.mContext, this.f68867, this.f68863, this.f68864, this.f68869, this.f68871);
        }
        r0.mo69085(this.f68867);
        r0.setOnDismissListener(this.f68868);
        r0.setAnchorView(this.f68863);
        r0.mo69081(this.f68872);
        r0.setForceShowIcon(this.f68873);
        r0.setGravity(this.f68866);
        return r0;
    }

    /* renamed from: ̗ */
    private void m69114(int i, int i2, boolean z, boolean z2) {
        AbstractC22746 r0 = m73163();
        r0.mo73151(z2);
        if (z) {
            if ((GravityCompat.getAbsoluteGravity(this.f68866, ViewCompat.getLayoutDirection(this.f68863)) & 7) == 5) {
                i += this.f68863.getWidth();
            }
            r0.setHorizontalOffset(i);
            r0.setVerticalOffset(i2);
            int i3 = (int) ((this.mContext.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            r0.m69121(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        r0.show();
    }

    @Override // cd.AbstractC22818
    public void dismiss() {
        if (isShowing()) {
            this.f68870.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDismiss() {
        this.f68870 = null;
        PopupWindow.OnDismissListener onDismissListener = this.f68865;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public boolean isShowing() {
        AbstractC22746 r0 = this.f68870;
        return r0 != null && r0.isShowing();
    }

    @Override // cd.AbstractC22818
    /* renamed from: ̗̙ */
    public void mo68981(@AbstractC22926 AbstractC22756 r2) {
        this.f68872 = r2;
        AbstractC22746 r0 = this.f68870;
        if (r0 != null) {
            r0.mo69081(r2);
        }
    }

    public ListView getListView() {
        return m73163().getListView();
    }
}
