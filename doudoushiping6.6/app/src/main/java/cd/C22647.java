package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.ListView;

/* renamed from: cd.̖̙̙̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22647 {
    private final Context mContext;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    private final C22807 f68554;

    /* renamed from: ̗̗̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    AbstractC22657 f68555;

    /* renamed from: ̗̗̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    private View.OnTouchListener f68556;

    /* renamed from: ̗̗̗̙̖̖̖  reason: not valid java name and contains not printable characters */
    AbstractC22658 f68557;

    /* renamed from: ̗̗̗̙̖̖̗  reason: not valid java name and contains not printable characters */
    private final View f68558;

    /* renamed from: ̗̗̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    final C22752 f68559;

    public C22647(@AbstractC22905 Context context, @AbstractC22905 View view) {
        this(context, view, 0);
    }

    public C22647(@AbstractC22905 Context context, @AbstractC22905 View view, int i) {
        this(context, view, i, C22897.popupMenuStyle, 0);
    }

    public C22647(@AbstractC22905 Context context, @AbstractC22905 View view, int i, @AbstractC22377 int i2, @AbstractC22958 int i3) {
        this.mContext = context;
        this.f68558 = view;
        this.f68554 = new C22807(context);
        this.f68554.mo69059(new C22654(this));
        this.f68559 = new C22752(context, this.f68554, view, false, i2, i3);
        this.f68559.setGravity(i);
        this.f68559.setOnDismissListener(new C22653(this));
    }

    public void setGravity(int i) {
        this.f68559.setGravity(i);
    }

    public int getGravity() {
        return this.f68559.getGravity();
    }

    @AbstractC22905
    public View.OnTouchListener getDragToOpenListener() {
        if (this.f68556 == null) {
            this.f68556 = new C22652(this, this.f68558);
        }
        return this.f68556;
    }

    @AbstractC22905
    public Menu getMenu() {
        return this.f68554;
    }

    @AbstractC22905
    public MenuInflater getMenuInflater() {
        return new C22857(this.mContext);
    }

    public void inflate(@AbstractC22913 int i) {
        getMenuInflater().inflate(i, this.f68554);
    }

    public void show() {
        this.f68559.show();
    }

    public void dismiss() {
        this.f68559.dismiss();
    }

    /* renamed from: ̗ */
    public void m69263(@AbstractC22926 AbstractC22657 r1) {
        this.f68555 = r1;
    }

    /* renamed from: ̗ */
    public void m69262(@AbstractC22926 AbstractC22658 r1) {
        this.f68557 = r1;
    }

    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    ListView m72995() {
        if (!this.f68559.isShowing()) {
            return null;
        }
        return this.f68559.getListView();
    }
}
