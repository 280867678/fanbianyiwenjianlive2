package cd;

import android.content.Context;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.internal.view.SupportMenuItem;
import android.support.p019v4.util.SimpleArrayMap;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22858 implements AbstractC22848 {
    final Context mContext;

    /* renamed from: ̗̙̙̙̖̙̗  reason: not valid java name and contains not printable characters */
    final ActionMode.Callback f69345;

    /* renamed from: ̗̙̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    final ArrayList<C22852> f69344 = new ArrayList<>();

    /* renamed from: ̗̖̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    final SimpleArrayMap<Menu, Menu> f69343 = new SimpleArrayMap<>();

    public C22858(Context context, ActionMode.Callback callback) {
        this.mContext = context;
        this.f69345 = callback;
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗ */
    public boolean mo68781(AbstractC22849 r2, Menu menu) {
        return this.f69345.onCreateActionMode(m68926(r2), m68927(menu));
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̖ */
    public boolean mo68782(AbstractC22849 r2, Menu menu) {
        return this.f69345.onPrepareActionMode(m68926(r2), m68927(menu));
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗ */
    public boolean mo68780(AbstractC22849 r3, MenuItem menuItem) {
        return this.f69345.onActionItemClicked(m68926(r3), C22761.m69107(this.mContext, (SupportMenuItem) menuItem));
    }

    @Override // cd.AbstractC22848
    /* renamed from: ̗̙ */
    public void mo68779(AbstractC22849 r2) {
        this.f69345.onDestroyActionMode(m68926(r2));
    }

    /* renamed from: ̖ */
    private Menu m68927(Menu menu) {
        Menu menu2 = this.f69343.get(menu);
        if (menu2 != null) {
            return menu2;
        }
        Menu menu3 = C22761.m69108(this.mContext, (SupportMenu) menu);
        this.f69343.put(menu, menu3);
        return menu3;
    }

    /* renamed from: ̗̗ */
    public ActionMode m68926(AbstractC22849 r5) {
        int size = this.f69344.size();
        for (int i = 0; i < size; i++) {
            C22852 r2 = this.f69344.get(i);
            if (r2 != null && r2.f69319 == r5) {
                return r2;
            }
        }
        C22852 r0 = new C22852(this.mContext, r5);
        this.f69344.add(r0);
        return r0;
    }
}
