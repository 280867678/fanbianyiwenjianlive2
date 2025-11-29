package cd;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.support.p022v7.view.menu.ExpandedMenuView;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22803 implements AdapterView.OnItemClickListener, AbstractC22750 {
    private static final String TAG = "ListMenuPresenter";

    /* renamed from: ̗̙̙̗̙̖̗  reason: not valid java name and contains not printable characters */
    public static final String f68990 = "android:menu:list";
    Context mContext;
    private int mId;
    LayoutInflater mInflater;

    /* renamed from: ̗̖̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    int f68991;

    /* renamed from: ̗̖̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    int f68992;

    /* renamed from: ̗̖̙̖̖̖̗  reason: not valid java name and contains not printable characters */
    C22807 f68993;

    /* renamed from: ̗̖̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    C22809 f68994;

    /* renamed from: ̗̖̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    int f68995;

    /* renamed from: ̗̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private AbstractC22756 f68996;

    /* renamed from: ̗̙̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    ExpandedMenuView f68997;

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public boolean mo69080(C22807 r1, C22817 r2) {
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69075(C22807 r1, C22817 r2) {
        return false;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̙̗̖̖̖ */
    public boolean mo72932() {
        return false;
    }

    public C22803(Context context, int i) {
        this(i, 0);
        this.mContext = context;
        this.mInflater = LayoutInflater.from(this.mContext);
    }

    public C22803(int i, int i2) {
        this.f68991 = i;
        this.f68992 = i2;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public void mo69077(Context context, C22807 r4) {
        int i = this.f68992;
        if (i != 0) {
            this.mContext = new ContextThemeWrapper(context, i);
            this.mInflater = LayoutInflater.from(this.mContext);
        } else if (this.mContext != null) {
            this.mContext = context;
            if (this.mInflater == null) {
                this.mInflater = LayoutInflater.from(this.mContext);
            }
        }
        this.f68993 = r4;
        C22809 r3 = this.f68994;
        if (r3 != null) {
            r3.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [android.support.v7.view.menu.ExpandedMenuView, cd.̗̖̙̖̙̗] */
    @Override // cd.AbstractC22750
    /* renamed from: ̖̙ */
    public AbstractC22755 mo69078(ViewGroup viewGroup) {
        if (this.f68997 == null) {
            this.f68997 = (ExpandedMenuView) this.mInflater.inflate(C22826.abc_expanded_menu_layout, viewGroup, false);
            if (this.f68994 == null) {
                this.f68994 = new C22809(this);
            }
            this.f68997.setAdapter((ListAdapter) this.f68994);
            this.f68997.setOnItemClickListener(this);
        }
        return this.f68997;
    }

    public ListAdapter getAdapter() {
        if (this.f68994 == null) {
            this.f68994 = new C22809(this);
        }
        return this.f68994;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖̖̙ */
    public void mo72931(boolean z) {
        C22809 r1 = this.f68994;
        if (r1 != null) {
            r1.notifyDataSetChanged();
        }
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69081(AbstractC22756 r1) {
        this.f68996 = r1;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̗ */
    public boolean mo69076(SubMenuC22769 r3) {
        if (!r3.hasVisibleItems()) {
            return false;
        }
        new DialogInterface$OnClickListenerC22812(r3).m69046(null);
        AbstractC22756 r0 = this.f68996;
        if (r0 == null) {
            return true;
        }
        r0.mo68777(r3);
        return true;
    }

    @Override // cd.AbstractC22750
    /* renamed from: ̖ */
    public void mo69079(C22807 r2, boolean z) {
        AbstractC22756 r0 = this.f68996;
        if (r0 != null) {
            r0.mo68778(r2, z);
        }
    }

    /* renamed from: ̙̗̙̗̗  reason: not valid java name and contains not printable characters */
    int m73198() {
        return this.f68995;
    }

    /* renamed from: ̖̙̙̖  reason: not valid java name and contains not printable characters */
    public void m73197(int i) {
        this.f68995 = i;
        if (this.f68997 != null) {
            mo72931(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f68993.m69063(this.f68994.getItem(i), this, 0);
    }

    public void saveHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f68997;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(CryptoBox.decrypt("CC122F0436878C5062616BC763C1D458BDCD70C370F7B4CA"), sparseArray);
    }

    public void restoreHierarchyState(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(CryptoBox.decrypt("CC122F0436878C5062616BC763C1D458BDCD70C370F7B4CA"));
        if (sparseParcelableArray != null) {
            this.f68997.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void setId(int i) {
        this.mId = i;
    }

    @Override // cd.AbstractC22750
    public int getId() {
        return this.mId;
    }

    @Override // cd.AbstractC22750
    public Parcelable onSaveInstanceState() {
        if (this.f68997 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        saveHierarchyState(bundle);
        return bundle;
    }

    @Override // cd.AbstractC22750
    public void onRestoreInstanceState(Parcelable parcelable) {
        restoreHierarchyState((Bundle) parcelable);
    }
}
