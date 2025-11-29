package cd;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̖̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22809 extends BaseAdapter {

    /* renamed from: ̗̖̖̗̙̖̗  reason: not valid java name and contains not printable characters */
    private int f69032 = -1;

    /* renamed from: ̗̙̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22803 f69033;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C22809(C22803 r1) {
        this.f69033 = r1;
        m73230();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size = this.f69033.f68993.m73223().size() - this.f69033.f68995;
        return this.f69032 < 0 ? size : size - 1;
    }

    /* renamed from: ̖̖̖̗  reason: not valid java name and contains not printable characters */
    public C22817 getItem(int i) {
        ArrayList<C22817> arrayList = this.f69033.f68993.m73223();
        int i2 = i + this.f69033.f68995;
        int i3 = this.f69032;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return arrayList.get(i2);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f69033.mInflater.inflate(this.f69033.f68991, viewGroup, false);
        }
        ((AbstractC22754) view).m69112(getItem(i), 0);
        return view;
    }

    /* renamed from: ̙̗̙̗̖  reason: not valid java name and contains not printable characters */
    void m73230() {
        C22817 r0 = this.f69033.f68993.m73220();
        if (r0 != null) {
            ArrayList<C22817> arrayList = this.f69033.f68993.m73223();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) == r0) {
                    this.f69032 = i;
                    return;
                }
            }
        }
        this.f69032 = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m73230();
        super.notifyDataSetChanged();
    }
}
