package co.tinode.tinodesdk.databinding;

import android.databinding.AbstractC0169c;
import android.databinding.C0178k;
import android.databinding.ViewDataBinding;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tinodesdk.C1908R;
import p477jc.baseadapter.BGABindingViewHolder;

/* loaded from: classes2.dex */
public abstract class JccoreBgaBaseadapterItemDatabindingDummyBinding extends ViewDataBinding {
    @AbstractC0169c
    protected Object mItemEventHandler;
    @AbstractC0169c
    protected Object mModel;
    @AbstractC0169c
    protected BGABindingViewHolder mViewHolder;

    public abstract void setItemEventHandler(@AbstractC0209ag Object obj);

    public abstract void setModel(@AbstractC0209ag Object obj);

    public abstract void setViewHolder(@AbstractC0209ag BGABindingViewHolder bGABindingViewHolder);

    /* JADX INFO: Access modifiers changed from: protected */
    public JccoreBgaBaseadapterItemDatabindingDummyBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    @AbstractC0209ag
    public BGABindingViewHolder getViewHolder() {
        return this.mViewHolder;
    }

    @AbstractC0209ag
    public Object getModel() {
        return this.mModel;
    }

    @AbstractC0209ag
    public Object getItemEventHandler() {
        return this.mItemEventHandler;
    }

    @AbstractC0208af
    public static JccoreBgaBaseadapterItemDatabindingDummyBinding inflate(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, C0178k.m72293a());
    }

    @AbstractC0208af
    @Deprecated
    public static JccoreBgaBaseadapterItemDatabindingDummyBinding inflate(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, boolean z, @AbstractC0209ag Object obj) {
        return (JccoreBgaBaseadapterItemDatabindingDummyBinding) ViewDataBinding.inflateInternal(layoutInflater, C1908R.C1912layout.jccore_bga_baseadapter_item_databinding_dummy, viewGroup, z, obj);
    }

    @AbstractC0208af
    public static JccoreBgaBaseadapterItemDatabindingDummyBinding inflate(@AbstractC0208af LayoutInflater layoutInflater) {
        return inflate(layoutInflater, C0178k.m72293a());
    }

    @AbstractC0208af
    @Deprecated
    public static JccoreBgaBaseadapterItemDatabindingDummyBinding inflate(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag Object obj) {
        return (JccoreBgaBaseadapterItemDatabindingDummyBinding) ViewDataBinding.inflateInternal(layoutInflater, C1908R.C1912layout.jccore_bga_baseadapter_item_databinding_dummy, null, false, obj);
    }

    public static JccoreBgaBaseadapterItemDatabindingDummyBinding bind(@AbstractC0208af View view) {
        return bind(view, C0178k.m72293a());
    }

    @Deprecated
    public static JccoreBgaBaseadapterItemDatabindingDummyBinding bind(@AbstractC0208af View view, @AbstractC0209ag Object obj) {
        return (JccoreBgaBaseadapterItemDatabindingDummyBinding) bind(obj, view, C1908R.C1912layout.jccore_bga_baseadapter_item_databinding_dummy);
    }
}
