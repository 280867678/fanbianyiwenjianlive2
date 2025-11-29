package com.amap.api.p213a.p214a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.ff */
/* loaded from: classes.dex */
public class OfflineDownloadedAdapter extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {

    /* renamed from: b */
    private boolean[] f9627b;

    /* renamed from: c */
    private Context f9628c;

    /* renamed from: d */
    private OfflineChild f9629d;

    /* renamed from: f */
    private OfflineMapPage f9631f;

    /* renamed from: g */
    private OfflineMapManager f9632g;

    /* renamed from: e */
    private List<OfflineMapProvince> f9630e = new ArrayList();

    /* renamed from: a */
    List<OfflineMapProvince> f9626a = new ArrayList();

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
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    public OfflineDownloadedAdapter(Context context, OfflineMapPage fnVar, OfflineMapManager offlineMapManager, List<OfflineMapProvince> list) {
        this.f9628c = context;
        this.f9631f = fnVar;
        this.f9632g = offlineMapManager;
        if (list != null && list.size() > 0) {
            this.f9630e.clear();
            this.f9630e.addAll(list);
            for (OfflineMapProvince offlineMapProvince : this.f9630e) {
                if (offlineMapProvince != null && offlineMapProvince.getDownloadedCityList().size() > 0) {
                    this.f9626a.add(offlineMapProvince);
                }
            }
        }
        this.f9627b = new boolean[this.f9626a.size()];
    }

    /* renamed from: a */
    public void m15167a() {
        for (OfflineMapProvince offlineMapProvince : this.f9630e) {
            if (offlineMapProvince.getDownloadedCityList().size() > 0 && !this.f9626a.contains(offlineMapProvince)) {
                this.f9626a.add(offlineMapProvince);
            }
        }
        this.f9627b = new boolean[this.f9626a.size()];
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m15165b() {
        try {
            for (int size = this.f9626a.size(); size > 0; size--) {
                OfflineMapProvince offlineMapProvince = this.f9626a.get(size - 1);
                if (offlineMapProvince.getDownloadedCityList().size() == 0) {
                    this.f9626a.remove(offlineMapProvince);
                }
            }
            this.f9627b = new boolean[this.f9626a.size()];
            notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f9626a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return this.f9626a.get(i).getDownloadedCityList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i) {
        return this.f9626a.get(i).getProvinceName();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i, int i2) {
        return this.f9626a.get(i).getDownloadedCityList().get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = (RelativeLayout) ServiceUtils.m15124a(this.f9628c, R.array.string_array_resolutions, null);
        }
        ImageView imageView = (ImageView) view.findViewById(R.dimen.abc_button_inset_horizontal_material);
        ((TextView) view.findViewById(R.dimen.abc_alert_dialog_button_dimen)).setText(this.f9626a.get(i).getProvinceName());
        if (this.f9627b[i]) {
            imageView.setImageDrawable(ServiceUtils.m15126a().getDrawable(R.animator.mtrl_chip_state_list_anim));
        } else {
            imageView.setImageDrawable(ServiceUtils.m15126a().getDrawable(R.animator.mtrl_fab_hide_motion_spec));
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C2073a aVar;
        if (view != null) {
            aVar = (C2073a) view.getTag();
        } else {
            aVar = new C2073a();
            this.f9629d = new OfflineChild(this.f9628c, this.f9632g);
            this.f9629d.m15155a(2);
            view = this.f9629d.m15156a();
            aVar.f9635a = this.f9629d;
            view.setTag(aVar);
        }
        OfflineMapProvince offlineMapProvince = this.f9626a.get(i);
        if (i2 < offlineMapProvince.getDownloadedCityList().size()) {
            final OfflineMapCity offlineMapCity = offlineMapProvince.getDownloadedCityList().get(i2);
            aVar.f9635a.m15151a(offlineMapCity);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.a.a.ff.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    OfflineDownloadedAdapter.this.f9631f.m15138a(offlineMapCity);
                }
            });
        }
        return view;
    }

    /* compiled from: OfflineDownloadedAdapter.java */
    /* renamed from: com.amap.api.a.a.ff$a */
    /* loaded from: classes.dex */
    public final class C2073a {

        /* renamed from: a */
        public OfflineChild f9635a;

        public C2073a() {
        }
    }

    @Override // android.widget.ExpandableListView.OnGroupCollapseListener
    public void onGroupCollapse(int i) {
        this.f9627b[i] = false;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public void onGroupExpand(int i) {
        this.f9627b[i] = true;
    }
}
