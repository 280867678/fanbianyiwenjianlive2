package com.amap.api.p213a.p214a;

import android.app.Activity;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapActivity;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.fi */
/* loaded from: classes.dex */
public class SearchListAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<OfflineMapCity> f9646a = new ArrayList();

    /* renamed from: b */
    private OfflineMapManager f9647b;

    /* renamed from: c */
    private Activity f9648c;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public SearchListAdapter(List<OfflineMapProvince> list, OfflineMapManager offlineMapManager, OfflineMapActivity offlineMapActivity) {
        this.f9647b = offlineMapManager;
        this.f9648c = offlineMapActivity;
    }

    /* renamed from: a */
    public void m15160a(List<OfflineMapCity> list) {
        this.f9646a = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f9646a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f9646a.get(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d6 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:2:0x0000, B:4:0x000a, B:5:0x0049, B:6:0x004f, B:8:0x009b, B:9:0x009e, B:11:0x00a2, B:12:0x00af, B:13:0x00bc, B:14:0x00c9, B:15:0x00d6, B:16:0x00e3), top: B:20:0x0000 }] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r7, android.view.View r8, android.view.ViewGroup r9) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.SearchListAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    /* compiled from: SearchListAdapter.java */
    /* renamed from: com.amap.api.a.a.fi$a */
    /* loaded from: classes.dex */
    public final class C2076a {

        /* renamed from: a */
        public TextView f9652a;

        /* renamed from: b */
        public TextView f9653b;

        /* renamed from: c */
        public TextView f9654c;

        /* renamed from: d */
        public ImageView f9655d;

        public C2076a() {
        }
    }
}
