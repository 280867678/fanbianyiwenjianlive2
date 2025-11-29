package com.fanchen.imovie.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseViewListAdapter<T> extends BaseAdapter {

    /* renamed from: a */
    public List<T> f12802a;

    /* renamed from: b */
    public LayoutInflater f12803b;

    /* loaded from: classes.dex */
    public static final class ViewExtraInfo {

        /* renamed from: a */
        public Object f12804a;
    }

    /* renamed from: a */
    public abstract View mo31583a(ViewGroup viewGroup);

    /* renamed from: a */
    public abstract void m31584a(View view, T t, int i);

    /* renamed from: a */
    public boolean m31585a() {
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<T> list = this.f12802a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        List<T> list = this.f12802a;
        if (list == null) {
            return null;
        }
        return list.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (this.f12802a == null) {
            return 0L;
        }
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = mo31583a(viewGroup);
        }
        T t = this.f12802a.get(i);
        if (t == null) {
            return view;
        }
        ViewExtraInfo viewExtraInfo = (ViewExtraInfo) view.getTag();
        if (viewExtraInfo == null) {
            new ViewExtraInfo().f12804a = t;
            m31584a(view, t, i);
        } else {
            Object obj = viewExtraInfo.f12804a;
            if (obj == null || obj != t) {
                viewExtraInfo.f12804a = t;
                m31584a(view, t, i);
            } else if (m31585a()) {
                m31584a(view, t, i);
            }
        }
        return view;
    }
}
