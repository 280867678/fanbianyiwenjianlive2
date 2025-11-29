package com.amap.api.p213a.p214a;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AutoCompleteTextView;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.amap.api.maps.offlinemap.DownLoadExpandListView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.amap.api.offlineservice.ServiceModule;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.amap.api.a.a.fn */
/* loaded from: classes.dex */
public class OfflineMapPage extends ServiceModule implements TextWatcher, View.OnTouchListener, AbsListView.OnScrollListener, OfflineMapManager.OfflineLoadedListener, OfflineMapManager.OfflineMapDownloadListener {

    /* renamed from: b */
    private ImageView f9681b;

    /* renamed from: c */
    private RelativeLayout f9682c;

    /* renamed from: d */
    private DownLoadExpandListView f9683d;

    /* renamed from: e */
    private ListView f9684e;

    /* renamed from: f */
    private ExpandableListView f9685f;

    /* renamed from: g */
    private ImageView f9686g;

    /* renamed from: h */
    private ImageView f9687h;

    /* renamed from: i */
    private AutoCompleteTextView f9688i;

    /* renamed from: j */
    private RelativeLayout f9689j;

    /* renamed from: k */
    private RelativeLayout f9690k;

    /* renamed from: l */
    private ImageView f9691l;

    /* renamed from: m */
    private ImageView f9692m;

    /* renamed from: n */
    private RelativeLayout f9693n;

    /* renamed from: p */
    private OfflineListAdapter f9695p;

    /* renamed from: r */
    private OfflineDownloadedAdapter f9697r;

    /* renamed from: s */
    private SearchListAdapter f9698s;

    /* renamed from: x */
    private BottomDialog f9703x;

    /* renamed from: o */
    private List<OfflineMapProvince> f9694o = new ArrayList();

    /* renamed from: q */
    private OfflineMapManager f9696q = null;

    /* renamed from: t */
    private boolean f9699t = true;

    /* renamed from: u */
    private boolean f9700u = true;

    /* renamed from: v */
    private int f9701v = -1;

    /* renamed from: w */
    private long f9702w = 0;

    /* renamed from: y */
    private boolean f9704y = true;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onCheckUpdate(boolean z, String str) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // com.amap.api.offlineservice.ServiceModule
    /* renamed from: a */
    public void mo12668a() {
        View a = ServiceUtils.m15124a(this.f12328a, R.array.emoji_filter, null);
        this.f9683d = (DownLoadExpandListView) a.findViewById(R.dimen.abc_action_bar_default_padding_end_material);
        this.f9683d.setOnTouchListener(this);
        this.f9689j = (RelativeLayout) a.findViewById(R.dimen.abc_action_bar_content_inset_material);
        this.f9686g = (ImageView) a.findViewById(R.dimen.abc_action_bar_default_height_material);
        this.f9689j.setOnClickListener(this.f12328a);
        this.f9690k = (RelativeLayout) a.findViewById(R.dimen.abc_action_bar_elevation_material);
        this.f9687h = (ImageView) a.findViewById(R.dimen.abc_action_bar_icon_vertical_padding_material);
        this.f9690k.setOnClickListener(this.f12328a);
        this.f9693n = (RelativeLayout) a.findViewById(R.dimen.abc_action_bar_default_padding_start_material);
        this.f9681b = (ImageView) this.f9682c.findViewById(R.dimen.abc_button_padding_vertical_material);
        this.f9681b.setOnClickListener(this.f12328a);
        this.f9692m = (ImageView) this.f9682c.findViewById(R.dimen.abc_config_prefDialogWidth);
        this.f9691l = (ImageView) this.f9682c.findViewById(R.dimen.abc_control_inset_material);
        this.f9691l.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.a.a.fn.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    OfflineMapPage.this.f9688i.setText("");
                    OfflineMapPage.this.f9691l.setVisibility(8);
                    OfflineMapPage.this.m15137a(false);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) OfflineMapPage.this.f9692m.getLayoutParams();
                    layoutParams.leftMargin = OfflineMapPage.this.m12667a(95.0f);
                    OfflineMapPage.this.f9692m.setLayoutParams(layoutParams);
                    OfflineMapPage.this.f9688i.setPadding(OfflineMapPage.this.m12667a(105.0f), 0, 0, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.f9682c.findViewById(R.dimen.abc_control_padding_material).setOnTouchListener(this);
        this.f9688i = (AutoCompleteTextView) this.f9682c.findViewById(R.dimen.abc_control_corner_material);
        this.f9688i.addTextChangedListener(this);
        this.f9688i.setOnTouchListener(this);
        this.f9684e = (ListView) this.f9682c.findViewById(R.dimen.abc_dialog_fixed_height_major);
        this.f9685f = (ExpandableListView) this.f9682c.findViewById(R.dimen.abc_dialog_corner_radius_material);
        this.f9685f.addHeaderView(a);
        this.f9685f.setOnTouchListener(this);
        this.f9685f.setOnScrollListener(this);
        this.f9696q = new OfflineMapManager(this.f12328a, this);
        this.f9696q.setOnOfflineLoadedListener(this);
        m15131l();
        this.f9695p = new OfflineListAdapter(this.f9694o, this.f9696q, this.f12328a);
        this.f9685f.setAdapter(this.f9695p);
        this.f9685f.setOnGroupCollapseListener(this.f9695p);
        this.f9685f.setOnGroupExpandListener(this.f9695p);
        this.f9685f.setGroupIndicator(null);
        if (this.f9699t) {
            this.f9687h.setBackgroundResource(R.animator.design_appbar_state_list_animator);
            this.f9685f.setVisibility(0);
        } else {
            this.f9687h.setBackgroundResource(R.animator.mtrl_btn_unelevated_state_list_anim);
            this.f9685f.setVisibility(8);
        }
        if (this.f9700u) {
            this.f9686g.setBackgroundResource(R.animator.design_appbar_state_list_animator);
            this.f9683d.setVisibility(0);
            return;
        }
        this.f9686g.setBackgroundResource(R.animator.mtrl_btn_unelevated_state_list_anim);
        this.f9683d.setVisibility(8);
    }

    /* renamed from: j */
    private void m15133j() {
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f9692m.getLayoutParams();
            layoutParams.leftMargin = m12667a(18.0f);
            this.f9692m.setLayoutParams(layoutParams);
            this.f9688i.setPadding(m12667a(30.0f), 0, 0, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.offlineservice.ServiceModule
    /* renamed from: a */
    public void mo12665a(View view) {
        try {
            int id = view.getId();
            if (id == R.dimen.abc_button_padding_vertical_material) {
                this.f12328a.closeScr();
            } else if (id == R.dimen.abc_action_bar_content_inset_material) {
                if (this.f9700u) {
                    this.f9683d.setVisibility(8);
                    this.f9686g.setBackgroundResource(R.animator.mtrl_btn_unelevated_state_list_anim);
                    this.f9700u = false;
                } else {
                    this.f9683d.setVisibility(0);
                    this.f9686g.setBackgroundResource(R.animator.design_appbar_state_list_animator);
                    this.f9700u = true;
                }
            } else if (id == R.dimen.abc_action_bar_elevation_material) {
                if (this.f9699t) {
                    this.f9695p.m15162b();
                    this.f9687h.setBackgroundResource(R.animator.mtrl_btn_unelevated_state_list_anim);
                    this.f9699t = false;
                } else {
                    this.f9695p.m15164a();
                    this.f9687h.setBackgroundResource(R.animator.design_appbar_state_list_animator);
                    this.f9699t = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.offlineservice.ServiceModule
    /* renamed from: b */
    public RelativeLayout mo12663b() {
        if (this.f9682c == null) {
            this.f9682c = (RelativeLayout) ServiceUtils.m15124a(this.f12328a, 2130903044, null);
        }
        return this.f9682c;
    }

    @Override // com.amap.api.offlineservice.ServiceModule
    /* renamed from: c */
    public void mo12662c() {
        this.f9696q.destroy();
    }

    /* renamed from: k */
    private void m15132k() {
        m15131l();
        this.f9698s = new SearchListAdapter(this.f9694o, this.f9696q, this.f12328a);
        this.f9684e.setAdapter((ListAdapter) this.f9698s);
    }

    /* renamed from: d */
    public void m15134d() {
        this.f9697r = new OfflineDownloadedAdapter(this.f12328a, this, this.f9696q, this.f9694o);
        this.f9683d.setAdapter(this.f9697r);
        this.f9697r.notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m15138a(OfflineMapCity offlineMapCity) {
        try {
            if (this.f9703x == null) {
                this.f9703x = new BottomDialog(this.f12328a, this.f9696q);
            }
            this.f9703x.m15159a(offlineMapCity.getState(), offlineMapCity.getCity());
            this.f9703x.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: l */
    private void m15131l() {
        ArrayList<OfflineMapProvince> offlineMapProvinceList = this.f9696q.getOfflineMapProvinceList();
        this.f9694o.clear();
        this.f9694o.add(null);
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList2 = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList3 = new ArrayList<>();
        for (int i = 0; i < offlineMapProvinceList.size(); i++) {
            OfflineMapProvince offlineMapProvince = offlineMapProvinceList.get(i);
            if (offlineMapProvince.getCityList().size() != 1) {
                this.f9694o.add(i + 1, offlineMapProvince);
            } else {
                String provinceName = offlineMapProvince.getProvinceName();
                if (provinceName.contains("香港")) {
                    arrayList2.addAll(offlineMapProvince.getCityList());
                } else if (provinceName.contains("澳门")) {
                    arrayList2.addAll(offlineMapProvince.getCityList());
                } else if (provinceName.contains("全国概要图")) {
                    arrayList3.addAll(0, offlineMapProvince.getCityList());
                } else {
                    arrayList3.addAll(offlineMapProvince.getCityList());
                }
            }
        }
        OfflineMapProvince offlineMapProvince2 = new OfflineMapProvince();
        offlineMapProvince2.setProvinceName("基本功能包+直辖市");
        offlineMapProvince2.setCityList(arrayList3);
        this.f9694o.set(0, offlineMapProvince2);
        OfflineMapProvince offlineMapProvince3 = new OfflineMapProvince();
        offlineMapProvince3.setProvinceName("直辖市");
        offlineMapProvince3.setCityList(arrayList);
        OfflineMapProvince offlineMapProvince4 = new OfflineMapProvince();
        offlineMapProvince4.setProvinceName("港澳");
        offlineMapProvince4.setCityList(arrayList2);
        this.f9694o.add(offlineMapProvince4);
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onDownload(int i, int i2, String str) {
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                break;
            default:
                switch (i) {
                    case 101:
                        try {
                            Toast.makeText(this.f12328a, "网络异常", 0).show();
                            this.f9696q.pause();
                            break;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                }
        }
        if (i == 2) {
            this.f9697r.m15167a();
        }
        if (this.f9701v != i) {
            if (this.f9695p != null) {
                this.f9695p.notifyDataSetChanged();
            }
            if (this.f9697r != null) {
                this.f9697r.notifyDataSetChanged();
            }
            if (this.f9698s != null) {
                this.f9698s.notifyDataSetChanged();
            }
            this.f9701v = i;
        } else if (System.currentTimeMillis() - this.f9702w > 1200) {
            Log.i("SHIXIN", "UPDATE_DOWNLOAD_LIST");
            if (this.f9704y) {
                this.f9697r.notifyDataSetChanged();
            }
            this.f9702w = System.currentTimeMillis();
        }
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener
    public void onRemove(boolean z, String str, String str2) {
        OfflineDownloadedAdapter ffVar = this.f9697r;
        if (ffVar != null) {
            ffVar.m15165b();
        }
    }

    @Override // com.amap.api.maps.offlinemap.OfflineMapManager.OfflineLoadedListener
    public void onVerifyComplete() {
        m15132k();
        m15134d();
    }

    @Override // com.amap.api.offlineservice.ServiceModule
    /* renamed from: e */
    public boolean mo12661e() {
        try {
            if (this.f9684e.getVisibility() == 0) {
                this.f9688i.setText("");
                this.f9691l.setVisibility(8);
                m15137a(false);
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.mo12661e();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        m15130m();
        if (view.getId() != R.dimen.abc_control_corner_material) {
            return false;
        }
        m15133j();
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (TextUtils.isEmpty(charSequence)) {
            m15137a(false);
            this.f9691l.setVisibility(8);
            return;
        }
        this.f9691l.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        List<OfflineMapProvince> list = this.f9694o;
        if (list != null && list.size() > 0) {
            ArrayList<OfflineMapCity> arrayList2 = new ArrayList();
            for (OfflineMapProvince offlineMapProvince : this.f9694o) {
                arrayList2.addAll(offlineMapProvince.getCityList());
            }
            for (OfflineMapCity offlineMapCity : arrayList2) {
                String city = offlineMapCity.getCity();
                String pinyin = offlineMapCity.getPinyin();
                String jianpin = offlineMapCity.getJianpin();
                if (charSequence.length() == 1) {
                    if (jianpin.startsWith(String.valueOf(charSequence))) {
                        arrayList.add(offlineMapCity);
                    }
                } else if (jianpin.startsWith(String.valueOf(charSequence)) || pinyin.startsWith(String.valueOf(charSequence)) || city.startsWith(String.valueOf(charSequence))) {
                    arrayList.add(offlineMapCity);
                }
            }
        }
        if (arrayList.size() > 0) {
            m15137a(true);
            Collections.sort(arrayList, new Comparator<OfflineMapCity>() { // from class: com.amap.api.a.a.fn.2
                /* renamed from: a */
                public int compare(OfflineMapCity offlineMapCity2, OfflineMapCity offlineMapCity3) {
                    char[] charArray = offlineMapCity2.getJianpin().toCharArray();
                    char[] charArray2 = offlineMapCity3.getJianpin().toCharArray();
                    return (charArray[0] >= charArray2[0] && charArray[1] >= charArray2[1]) ? 0 : 1;
                }
            });
            this.f9698s.m15160a(arrayList);
            this.f9698s.notifyDataSetChanged();
            return;
        }
        Toast.makeText(this.f12328a, "未找到相关城市", 0).show();
    }

    /* renamed from: a */
    public void m15137a(boolean z) {
        int i = 0;
        if (z) {
            this.f9689j.setVisibility(8);
            this.f9690k.setVisibility(8);
            this.f9683d.setVisibility(8);
            this.f9685f.setVisibility(8);
            this.f9693n.setVisibility(8);
            this.f9684e.setVisibility(0);
            return;
        }
        this.f9689j.setVisibility(0);
        this.f9690k.setVisibility(0);
        this.f9693n.setVisibility(0);
        this.f9683d.setVisibility(this.f9700u ? 0 : 8);
        ExpandableListView expandableListView = this.f9685f;
        if (!this.f9699t) {
            i = 8;
        }
        expandableListView.setVisibility(i);
        this.f9684e.setVisibility(8);
    }

    /* renamed from: m */
    private void m15130m() {
        AutoCompleteTextView autoCompleteTextView = this.f9688i;
        if (autoCompleteTextView != null && autoCompleteTextView.isFocused()) {
            this.f9688i.clearFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.f12328a.getSystemService("input_method");
            boolean z = false;
            if (inputMethodManager != null) {
                z = inputMethodManager.isActive();
            }
            if (z) {
                inputMethodManager.hideSoftInputFromWindow(this.f9688i.getWindowToken(), 2);
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 2) {
            this.f9704y = false;
        } else {
            this.f9704y = true;
        }
    }
}
