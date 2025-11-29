package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.amap.api.a.a.al */
/* loaded from: classes.dex */
public class OfflineMapDownloadList {

    /* renamed from: a */
    public ArrayList<OfflineMapProvince> f8663a = new ArrayList<>();

    /* renamed from: b */
    private OfflineDBOperation f8664b;

    /* renamed from: c */
    private Context f8665c;

    /* renamed from: a */
    private boolean m16105a(int i, int i2) {
        return i2 != 1 || i <= 2 || i >= 98;
    }

    /* renamed from: b */
    private boolean m16094b(int i) {
        return i == 4;
    }

    /* renamed from: a */
    public boolean m16106a(int i) {
        return i == 0 || i == 2 || i == 3 || i == 1 || i == 102 || i == 101 || i == 103 || i == -1;
    }

    public OfflineMapDownloadList(Context context, Handler handler) {
        this.f8665c = context;
        this.f8664b = OfflineDBOperation.m16043a(context);
    }

    /* renamed from: a */
    private void m16101a(UpdateItem arVar) {
        OfflineDBOperation awVar = this.f8664b;
        if (awVar != null && arVar != null) {
            awVar.m16042a(arVar);
        }
    }

    /* renamed from: b */
    private void m16092b(UpdateItem arVar) {
        OfflineDBOperation awVar = this.f8664b;
        if (awVar != null) {
            awVar.m16034b(arVar);
        }
    }

    /* renamed from: a */
    private boolean m16099a(OfflineMapProvince offlineMapProvince) {
        if (offlineMapProvince == null) {
            return false;
        }
        Iterator<OfflineMapCity> it2 = offlineMapProvince.getCityList().iterator();
        while (it2.hasNext()) {
            if (it2.next().getState() != 4) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public ArrayList<OfflineMapProvince> m16107a() {
        ArrayList<OfflineMapProvince> arrayList = new ArrayList<>();
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public OfflineMapCity m16097a(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                Iterator<OfflineMapCity> it3 = it2.next().getCityList().iterator();
                while (it3.hasNext()) {
                    OfflineMapCity next = it3.next();
                    if (next.getCode().equals(str)) {
                        return next;
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public OfflineMapCity m16091b(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                Iterator<OfflineMapCity> it3 = it2.next().getCityList().iterator();
                while (it3.hasNext()) {
                    OfflineMapCity next = it3.next();
                    if (next.getCity().trim().equalsIgnoreCase(str.trim())) {
                        return next;
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: c */
    public OfflineMapProvince m16089c(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                OfflineMapProvince next = it2.next();
                if (next.getProvinceName().trim().equalsIgnoreCase(str.trim())) {
                    return next;
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public ArrayList<OfflineMapCity> m16095b() {
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                Iterator<OfflineMapCity> it3 = it2.next().getCityList().iterator();
                while (it3.hasNext()) {
                    arrayList.add(it3.next());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m16096a(List<OfflineMapProvince> list) {
        OfflineMapProvince offlineMapProvince;
        OfflineMapCity offlineMapCity;
        synchronized (this.f8663a) {
            if (this.f8663a.size() > 0) {
                for (int i = 0; i < this.f8663a.size(); i++) {
                    OfflineMapProvince offlineMapProvince2 = this.f8663a.get(i);
                    Iterator<OfflineMapProvince> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            offlineMapProvince = null;
                            break;
                        }
                        offlineMapProvince = it2.next();
                        if (offlineMapProvince2.getPinyin().equals(offlineMapProvince.getPinyin())) {
                            break;
                        } else if (offlineMapProvince2.getPinyin().equals("quanguogaiyaotu") || offlineMapProvince2.getProvinceCode().equals("000001") || offlineMapProvince2.getProvinceCode().equals("100000")) {
                            if (offlineMapProvince.getPinyin().equals("quanguogaiyaotu")) {
                                break;
                            }
                        }
                    }
                    if (offlineMapProvince != null) {
                        m16098a(offlineMapProvince2, offlineMapProvince);
                        ArrayList<OfflineMapCity> cityList = offlineMapProvince2.getCityList();
                        ArrayList<OfflineMapCity> cityList2 = offlineMapProvince.getCityList();
                        for (int i2 = 0; i2 < cityList.size(); i2++) {
                            OfflineMapCity offlineMapCity2 = cityList.get(i2);
                            Iterator<OfflineMapCity> it3 = cityList2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    offlineMapCity = null;
                                    break;
                                }
                                offlineMapCity = it3.next();
                                if (offlineMapCity2.getPinyin().equals(offlineMapCity.getPinyin())) {
                                    break;
                                }
                            }
                            if (offlineMapCity != null) {
                                m16100a(offlineMapCity2, offlineMapCity);
                            }
                        }
                    }
                }
            } else {
                for (OfflineMapProvince offlineMapProvince3 : list) {
                    this.f8663a.add(offlineMapProvince3);
                }
            }
        }
    }

    /* renamed from: a */
    private void m16100a(OfflineMapCity offlineMapCity, OfflineMapCity offlineMapCity2) {
        offlineMapCity.setUrl(offlineMapCity2.getUrl());
        offlineMapCity.setVersion(offlineMapCity2.getVersion());
        offlineMapCity.setSize(offlineMapCity2.getSize());
        offlineMapCity.setCode(offlineMapCity2.getCode());
        offlineMapCity.setPinyin(offlineMapCity2.getPinyin());
        offlineMapCity.setJianpin(offlineMapCity2.getJianpin());
    }

    /* renamed from: a */
    private void m16098a(OfflineMapProvince offlineMapProvince, OfflineMapProvince offlineMapProvince2) {
        offlineMapProvince.setUrl(offlineMapProvince2.getUrl());
        offlineMapProvince.setVersion(offlineMapProvince2.getVersion());
        offlineMapProvince.setSize(offlineMapProvince2.getSize());
        offlineMapProvince.setPinyin(offlineMapProvince2.getPinyin());
        offlineMapProvince.setJianpin(offlineMapProvince2.getJianpin());
    }

    /* renamed from: c */
    public ArrayList<OfflineMapCity> m16090c() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f8663a) {
            arrayList = new ArrayList<>();
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                OfflineMapProvince next = it2.next();
                if (next != null) {
                    for (OfflineMapCity offlineMapCity : next.getCityList()) {
                        if (offlineMapCity.getState() == 4 || offlineMapCity.getState() == 7) {
                            arrayList.add(offlineMapCity);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public ArrayList<OfflineMapProvince> m16088d() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f8663a) {
            arrayList = new ArrayList<>();
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                OfflineMapProvince next = it2.next();
                if (next != null && (next.getState() == 4 || next.getState() == 7)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public ArrayList<OfflineMapCity> m16087e() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f8663a) {
            arrayList = new ArrayList<>();
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                OfflineMapProvince next = it2.next();
                if (next != null) {
                    for (OfflineMapCity offlineMapCity : next.getCityList()) {
                        if (m16106a(offlineMapCity.getState())) {
                            arrayList.add(offlineMapCity);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public ArrayList<OfflineMapProvince> m16086f() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f8663a) {
            arrayList = new ArrayList<>();
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            while (it2.hasNext()) {
                OfflineMapProvince next = it2.next();
                if (next != null && m16106a(next.getState())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m16104a(CityObject agVar) {
        String pinyin = agVar.getPinyin();
        synchronized (this.f8663a) {
            Iterator<OfflineMapProvince> it2 = this.f8663a.iterator();
            loop0: while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                OfflineMapProvince next = it2.next();
                if (next != null) {
                    for (OfflineMapCity offlineMapCity : next.getCityList()) {
                        if (offlineMapCity.getPinyin().trim().equals(pinyin.trim())) {
                            m16103a(agVar, offlineMapCity);
                            m16102a(agVar, next);
                            break loop0;
                        }
                    }
                    continue;
                }
            }
        }
    }

    /* renamed from: a */
    private void m16103a(CityObject agVar, OfflineMapCity offlineMapCity) {
        int b = agVar.m16176c().m15944b();
        if (agVar.m16176c().equals(agVar.f8612a)) {
            m16092b(agVar.m16161x());
        } else {
            if (agVar.m16176c().equals(agVar.f8617f)) {
                Utility.m15975a("saveJSONObjectToFile  CITY " + agVar.getCity());
                m16093b(agVar);
                agVar.m16161x().m16059c();
            }
            if (m16105a(agVar.getcompleteCode(), agVar.m16176c().m15944b())) {
                m16101a(agVar.m16161x());
            }
        }
        offlineMapCity.setState(b);
        offlineMapCity.setCompleteCode(agVar.getcompleteCode());
    }

    /* renamed from: b */
    private void m16093b(CityObject agVar) {
        File[] listFiles = new File(C2044en.m15379c(this.f8665c)).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.isFile() && file.exists() && file.getName().contains(agVar.getAdcode()) && file.getName().endsWith(".zip.tmp.dt")) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    private void m16102a(CityObject agVar, OfflineMapProvince offlineMapProvince) {
        UpdateItem arVar;
        int b = agVar.m16176c().m15944b();
        if (b == 6) {
            offlineMapProvince.setState(b);
            offlineMapProvince.setCompleteCode(0);
            m16092b(new UpdateItem(offlineMapProvince, this.f8665c));
            try {
                Utility.m15968b(offlineMapProvince.getProvinceCode(), this.f8665c);
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (m16094b(b) && m16099a(offlineMapProvince)) {
            if (agVar.getPinyin().equals(offlineMapProvince.getPinyin())) {
                offlineMapProvince.setState(b);
                offlineMapProvince.setCompleteCode(agVar.getcompleteCode());
                offlineMapProvince.setVersion(agVar.getVersion());
                offlineMapProvince.setUrl(agVar.getUrl());
                arVar = new UpdateItem(offlineMapProvince, this.f8665c);
                arVar.m16063a(agVar.m16184a());
                arVar.m16053d(agVar.getCode());
            } else {
                offlineMapProvince.setState(b);
                offlineMapProvince.setCompleteCode(100);
                arVar = new UpdateItem(offlineMapProvince, this.f8665c);
            }
            arVar.m16059c();
            m16101a(arVar);
            Utility.m15975a("saveJSONObjectToFile  province " + arVar.m16054d());
        }
    }

    /* renamed from: g */
    public void m16085g() {
        m16084h();
        this.f8664b = null;
        this.f8665c = null;
    }

    /* renamed from: h */
    public void m16084h() {
        ArrayList<OfflineMapProvince> arrayList = this.f8663a;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f8663a.clear();
            }
        }
    }
}
