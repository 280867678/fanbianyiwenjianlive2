package cd;

import android.support.annotation.RestrictTo;
import android.support.p022v7.view.menu.ListMenuItemView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22808 extends BaseAdapter {

    /* renamed from: ̗̙̙̗̙̖̖  reason: not valid java name and contains not printable characters */
    static final int f69027 = C22826.abc_popup_menu_item_layout;
    private final LayoutInflater mInflater;

    /* renamed from: ̗̖̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private int f69028 = -1;

    /* renamed from: ̗̖̙̙̗̗̙  reason: not valid java name and contains not printable characters */
    C22807 f69029;

    /* renamed from: ̗̙̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private final boolean f69030;

    /* renamed from: ̗̙̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f69031;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C22808(C22807 r2, LayoutInflater layoutInflater, boolean z) {
        this.f69030 = z;
        this.mInflater = layoutInflater;
        this.f69029 = r2;
        m73228();
    }

    /* renamed from: ̖̗̗̖̗  reason: not valid java name and contains not printable characters */
    public boolean m73226() {
        return this.f69031;
    }

    public void setForceShowIcon(boolean z) {
        this.f69031 = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C22817> arrayList = this.f69030 ? this.f69029.m73223() : this.f69029.m73216();
        if (this.f69028 < 0) {
            return arrayList.size();
        }
        return arrayList.size() - 1;
    }

    /* renamed from: ̙̗̗̖̙  reason: not valid java name and contains not printable characters */
    public C22807 m73227() {
        return this.f69029;
    }

    /* renamed from: ̖̖̖̗  reason: not valid java name and contains not printable characters */
    public C22817 getItem(int i) {
        ArrayList<C22817> arrayList = this.f69030 ? this.f69029.m73223() : this.f69029.m73216();
        int i2 = this.f69028;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.mInflater.inflate(f69027, viewGroup, false);
        }
        AbstractC22754 r6 = (AbstractC22754) view;
        if (this.f69031) {
            ((ListMenuItemView) view).setForceShowIcon(true);
        }
        r6.m69112(getItem(i), 0);
        return view;
    }

    /* renamed from: ̙̗̙̗̖  reason: not valid java name and contains not printable characters */
    void m73228() {
        C22817 r0 = this.f69029.m73220();
        if (r0 != null) {
            ArrayList<C22817> arrayList = this.f69029.m73223();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) == r0) {
                    this.f69028 = i;
                    return;
                }
            }
        }
        this.f69028 = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m73228();
        super.notifyDataSetChanged();
    }
}
