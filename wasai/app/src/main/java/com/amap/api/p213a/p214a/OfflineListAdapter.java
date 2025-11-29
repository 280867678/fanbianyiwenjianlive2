package com.amap.api.p213a.p214a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.wasai.apk.R;
import java.util.List;

/* renamed from: com.amap.api.a.a.fh */
/* loaded from: classes.dex */
public class OfflineListAdapter extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {

    /* renamed from: a */
    private boolean[] f9639a;

    /* renamed from: b */
    private int f9640b = -1;

    /* renamed from: c */
    private List<OfflineMapProvince> f9641c;

    /* renamed from: d */
    private OfflineMapManager f9642d;

    /* renamed from: e */
    private Context f9643e;

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    public OfflineListAdapter(List<OfflineMapProvince> list, OfflineMapManager offlineMapManager, Context context) {
        this.f9641c = null;
        this.f9641c = list;
        this.f9642d = offlineMapManager;
        this.f9643e = context;
        this.f9639a = new boolean[list.size()];
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        int i = this.f9640b;
        return i == -1 ? this.f9641c.size() : i;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.f9641c.get(i).getProvinceName();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        if (m15163a(i)) {
            return this.f9641c.get(i).getCityList().size();
        }
        return this.f9641c.get(i).getCityList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = (RelativeLayout) ServiceUtils.m15124a(this.f9643e, R.array.string_array_resolutions, null);
        }
        ImageView imageView = (ImageView) view.findViewById(R.dimen.abc_button_inset_horizontal_material);
        ((TextView) view.findViewById(R.dimen.abc_alert_dialog_button_dimen)).setText(this.f9641c.get(i).getProvinceName());
        if (this.f9639a[i]) {
            imageView.setImageDrawable(ServiceUtils.m15126a().getDrawable(R.animator.mtrl_chip_state_list_anim));
        } else {
            imageView.setImageDrawable(ServiceUtils.m15126a().getDrawable(R.animator.mtrl_fab_hide_motion_spec));
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C2074a aVar;
        if (view != null) {
            aVar = (C2074a) view.getTag();
        } else {
            aVar = new C2074a();
            OfflineChild flVar = new OfflineChild(this.f9643e, this.f9642d);
            flVar.m15155a(1);
            View a = flVar.m15156a();
            aVar.f9644a = flVar;
            a.setTag(aVar);
            view = a;
        }
        aVar.f9644a.m15151a(this.f9641c.get(i).getCityList().get(i2));
        return view;
    }

    /* renamed from: a */
    private boolean m15163a(int i) {
        return (i == 0 || i == getGroupCount() - 1) ? false : true;
    }

    /* renamed from: a */
    public void m15164a() {
        this.f9640b = -1;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m15162b() {
        this.f9640b = 0;
        notifyDataSetChanged();
    }

    /* compiled from: OfflineListAdapter.java */
    /* renamed from: com.amap.api.a.a.fh$a */
    /* loaded from: classes.dex */
    public final class C2074a {

        /* renamed from: a */
        public OfflineChild f9644a;

        public C2074a() {
        }
    }

    @Override // android.widget.ExpandableListView.OnGroupCollapseListener
    public void onGroupCollapse(int i) {
        this.f9639a[i] = false;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public void onGroupExpand(int i) {
        this.f9639a[i] = true;
    }
}
