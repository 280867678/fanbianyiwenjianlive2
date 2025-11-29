package co.tinode.tinodesdk.databinding;

import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.SparseIntArray;
import android.view.View;
import co.tinode.tinodesdk.BR;
import p477jc.baseadapter.BGABindingViewHolder;

/* loaded from: classes2.dex */
public class JccoreBgaBaseadapterItemDatabindingDummyBindingImpl extends JccoreBgaBaseadapterItemDatabindingDummyBinding {
    @AbstractC0209ag
    private static final ViewDataBinding.C0076b sIncludes = null;
    @AbstractC0209ag
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    @AbstractC0208af
    private final View mboundView0;

    @Override // android.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public JccoreBgaBaseadapterItemDatabindingDummyBindingImpl(@AbstractC0209ag DataBindingComponent dataBindingComponent, @AbstractC0208af View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, sIncludes, sViewsWithIds));
    }

    private JccoreBgaBaseadapterItemDatabindingDummyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.mDirtyFlags = -1L;
        this.mboundView0 = (View) objArr[0];
        this.mboundView0.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // android.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // android.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // android.databinding.ViewDataBinding
    public boolean setVariable(int i, @AbstractC0209ag Object obj) {
        if (BR.model == i) {
            setModel(obj);
        } else if (BR.itemEventHandler == i) {
            setItemEventHandler(obj);
        } else if (BR.viewHolder != i) {
            return false;
        } else {
            setViewHolder((BGABindingViewHolder) obj);
        }
        return true;
    }

    @Override // co.tinode.tinodesdk.databinding.JccoreBgaBaseadapterItemDatabindingDummyBinding
    public void setModel(@AbstractC0209ag Object obj) {
        this.mModel = obj;
    }

    @Override // co.tinode.tinodesdk.databinding.JccoreBgaBaseadapterItemDatabindingDummyBinding
    public void setItemEventHandler(@AbstractC0209ag Object obj) {
        this.mItemEventHandler = obj;
    }

    @Override // co.tinode.tinodesdk.databinding.JccoreBgaBaseadapterItemDatabindingDummyBinding
    public void setViewHolder(@AbstractC0209ag BGABindingViewHolder bGABindingViewHolder) {
        this.mViewHolder = bGABindingViewHolder;
    }

    @Override // android.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            long j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
    }
}
