package com.gg.ssp.config;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.gg.ssp.SspGG;
import com.gg.ssp.a.l;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.entity.SspVideoPreload;
import com.gg.ssp.ggs.entity.SspVideoRecord;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.e;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.f.b;
import com.gg.ssp.net.x.n.db.sqlite.WhereBuilder;
import com.gg.ssp.video.a.f;
import com.gg.ssp.video.a.h;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SspControl */
public class d {
    private static d a;
    private f b;
    private SspSimpleCallback c;
    private a d;

    public static d a() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    public void a(Context context, SspEntity.BidsBean bidsBean, String str, String str2, String str3, String str4, String str5, String str6) {
        a(context, bidsBean, str, str2, str3, str4, str5, str6, null, null, null, null);
    }

    public void a(Context context, SspEntity.BidsBean bidsBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        com.gg.ssp.a.d.a("click:1");
        SspEntity.BidsBean.NativeBean nativeX = bidsBean.getNativeX();
        if (nativeX != null) {
            com.gg.ssp.a.d.a("click:2");
            SspEntity.BidsBean.NativeBean.LinkBean link = nativeX.getLink();
            if (link != null) {
                com.gg.ssp.a.d.a("click:3");
                String d2 = d(nativeX.getAssets());
                int landingtype = link.getLandingtype();
                String url = link.getUrl();
                List<String> clicktrackers = link.getClicktrackers();
                com.gg.ssp.a.d.a("click:" + landingtype + "$" + url);
                if (landingtype == 0) {
                    l.a(context, url, bidsBean, false);
                } else if (landingtype == 1) {
                    l.a(context, url, bidsBean, true);
                } else if (landingtype == 2) {
                    com.gg.ssp.net.a.a().a(context, url, d2, bidsBean);
                } else if (landingtype != 4) {
                    if (landingtype == 5) {
                        a(context, url, link.getBackupurl(), bidsBean);
                    } else if (landingtype == 6) {
                        l.a(context, url);
                    } else if (landingtype == 21) {
                        e.a(context, url, d2, bidsBean);
                    }
                } else if (l.b("com.android.vending")) {
                    String str11 = null;
                    try {
                        str11 = url.substring(url.lastIndexOf("id="), url.length());
                        if (!TextUtils.isEmpty(str11)) {
                            str11 = str11.replace("id=", "");
                        }
                        if (TextUtils.isEmpty(str11)) {
                            str11 = l.a();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    l.a(context, "com.android.vending", str11);
                } else {
                    l.a(context, url, bidsBean, false);
                }
                if (clicktrackers != null && clicktrackers.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    String valueOf = String.valueOf(System.currentTimeMillis());
                    for (String str12 : clicktrackers) {
                        String replace = str12.replace("__TIMESTAMP__", valueOf).replace("__STARTTIME__", valueOf).replace("__ENDTIME__", valueOf).replace("__WIDTH__", str).replace("__HEIGHT__", str2).replace("__DOWN_X__", str3).replace("__DOWN_Y__", str4).replace("__UP_X__", str5).replace("__UP_Y__", str6);
                        if (!TextUtils.isEmpty(str7)) {
                            replace = replace.replace("__ORIGIN_DOWN_X__", str7).replace("__ORIGIN_DOWN_Y__", str8).replace("__ORIGIN_UP_X__", str9).replace("__ORIGIN_UP_Y__", str10);
                        }
                        arrayList.add(replace);
                    }
                    h.a().a(arrayList);
                }
            }
        }
    }

    private static boolean a(Context context, String str, String str2, SspEntity.BidsBean bidsBean) {
        try {
            Map<String, List<String>> a2 = a(bidsBean, false);
            if (str.startsWith("https") || str.startsWith("http")) {
                if (str.endsWith("?linkforwardtype=sysbrowser") || str.endsWith("&linkforwardtype=sysbrowser")) {
                    l.a(context, str.replace("?linkforwardtype=sysbrowser", "").replace("&linkforwardtype=sysbrowser", ""), bidsBean, false);
                    return true;
                }
                return false;
            }
            try {
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                context.startActivity(intent);
                if (a2 != null) {
                    h.a().a(a2.get("dp_check_installed"));
                }
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                if (!TextUtils.isEmpty(str2)) {
                    str = str2;
                }
                l.a(context, str, bidsBean, false);
                if (a2 != null) {
                    h.a().a(a2.get("dp_check_uninstall"));
                }
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public f b() {
        f fVar = this.b;
        if (fVar != null) {
            return fVar;
        }
        f c2 = c();
        this.b = c2;
        return c2;
    }

    public f c() {
        return new h(com.gg.ssp.net.x.a.b()).a(15).a();
    }

    public void a(SspSimpleCallback sspSimpleCallback) {
        this.c = sspSimpleCallback;
    }

    public void a(int i) {
        a(i, (String) null);
    }

    public void a(int i, String str) {
        a(i, 0, str);
    }

    public void a(int i, int i2, String str) {
        SspSimpleCallback sspSimpleCallback = this.c;
        if (sspSimpleCallback != null) {
            switch (i) {
                case 1:
                    sspSimpleCallback.onVideoStart();
                    return;
                case 2:
                    sspSimpleCallback.onVideoError(i2, str);
                    this.c = null;
                    return;
                case 3:
                    sspSimpleCallback.onVideoComplete();
                    return;
                case 4:
                    sspSimpleCallback.onVideoReward();
                    return;
                case 5:
                    sspSimpleCallback.onVideoClose();
                    this.c = null;
                    return;
                case 6:
                    sspSimpleCallback.onVideoSkip();
                    return;
                case 7:
                    sspSimpleCallback.onVideoVolumeMute();
                    return;
                case 8:
                    sspSimpleCallback.onVideoVolumeUnMute();
                    return;
                case 9:
                    sspSimpleCallback.onClicked();
                    return;
                default:
                    return;
            }
        }
    }

    public static Map<String, List<String>> a(SspEntity.BidsBean bidsBean, boolean z) {
        List<SspEntity.BidsBean.TrackersBean> trackers;
        if (bidsBean == null || (trackers = bidsBean.getTrackers()) == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (SspEntity.BidsBean.TrackersBean trackersBean : trackers) {
            String event = trackersBean.getEvent();
            List<String> urls = trackersBean.getUrls();
            if (z) {
                urls = a(event, urls);
            }
            hashMap.put(event, urls);
        }
        return hashMap;
    }

    public static List<String> a(SspEntity.BidsBean bidsBean, String str, boolean z) {
        List<SspEntity.BidsBean.TrackersBean> trackers;
        if (bidsBean == null || (trackers = bidsBean.getTrackers()) == null) {
            return null;
        }
        for (SspEntity.BidsBean.TrackersBean trackersBean : trackers) {
            String event = trackersBean.getEvent();
            List<String> urls = trackersBean.getUrls();
            if (z) {
                urls = a(event, urls);
            }
            if (event.equals(str)) {
                return urls;
            }
        }
        return null;
    }

    private static List<String> a(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(System.currentTimeMillis());
        if ("download_start".equals(str)) {
            for (String str2 : list) {
                arrayList.add(str2.replace("__TIMESTAMP__", valueOf).replace("__STARTTIME__", valueOf).replace("__ENDTIME__", String.valueOf(System.currentTimeMillis() + ((long) new Random().nextInt(5)))));
            }
        } else if ("download_finish".equals(str)) {
            for (String str3 : list) {
                arrayList.add(str3.replace("__TIMESTAMP__", valueOf).replace("__ENDTIME__", valueOf).replace("__STARTTIME__", String.valueOf(System.currentTimeMillis() - ((long) new Random().nextInt(5)))));
            }
        } else if ("install_finish".equals(str)) {
            for (String str4 : list) {
                arrayList.add(str4.replace("__TIMESTAMP__", valueOf).replace("__ENDTIME__", valueOf).replace("__STARTTIME__", String.valueOf(System.currentTimeMillis() - ((long) new Random().nextInt(5)))));
            }
        } else {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean m;
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0 || (m = m(list)) == null) {
                return null;
            }
            return m.getVideo();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int b(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean m;
        if (list == null) {
            return 0;
        }
        try {
            if (list.size() <= 0 || (m = m(list)) == null) {
                return 0;
            }
            return m.getVideo().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean h(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if ("100".equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean i(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if (ConstantUtils.QM_TASK_STATUS_101.equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean j(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if (ConstantUtils.QM_TASK_STATUS_201.equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean k(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if ("301".equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean l(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if ("401".equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    private static SspEntity.BidsBean.NativeBean.AssetsBean m(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        for (SspEntity.BidsBean.NativeBean.AssetsBean assetsBean : list) {
            if ("501".equals(assetsBean.getId())) {
                return assetsBean;
            }
        }
        return null;
    }

    public static String c(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean h;
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0 || (h = h(list)) == null) {
                return "";
            }
            return h.getData().getValue();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String d(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean i;
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0 || (i = i(list)) == null) {
                return "";
            }
            return i.getTitle().getText();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String e(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean j;
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0 || (j = j(list)) == null) {
                return "";
            }
            return j.getData().getValue();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String f(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean k;
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0 || (k = k(list)) == null) {
                return "";
            }
            return k.getImg().getUrl();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String g(List<SspEntity.BidsBean.NativeBean.AssetsBean> list) {
        SspEntity.BidsBean.NativeBean.AssetsBean l;
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0 || (l = l(list)) == null) {
                return "";
            }
            return l.getImg().getUrl();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private void d() {
        if (this.d == null) {
            try {
                this.d = com.gg.ssp.net.x.a.a(new b().a("ssp_video_record.db").a(2));
            } catch (com.gg.ssp.net.x.c.b e) {
                e.printStackTrace();
            }
        }
    }

    public boolean a(String str) {
        d();
        a aVar = this.d;
        if (aVar != null) {
            try {
                if (((SspVideoRecord) aVar.selector(SspVideoRecord.class).where("crid", "=", str).findFirst()) != null) {
                    return true;
                }
                return false;
            } catch (com.gg.ssp.net.x.c.b e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public void b(String str) {
        d();
        try {
            SspVideoRecord sspVideoRecord = new SspVideoRecord();
            sspVideoRecord.setCrid(str);
            if (this.d != null) {
                this.d.save(sspVideoRecord);
            }
        } catch (com.gg.ssp.net.x.c.b e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private SspVideoPreload c(String str, boolean z) {
        d();
        try {
            return (SspVideoPreload) this.d.selector(SspVideoPreload.class).where("videoType", "=", str).and("isLandscape", "=", Boolean.valueOf(z)).findFirst();
        } catch (com.gg.ssp.net.x.c.b e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private SspVideoPreload a(String str, boolean z, String str2, String str3) {
        d();
        try {
            SspVideoPreload sspVideoPreload = new SspVideoPreload();
            sspVideoPreload.setData(str);
            sspVideoPreload.setLandscape(z);
            sspVideoPreload.setSavePath(str2);
            sspVideoPreload.setSaveTime(System.currentTimeMillis());
            sspVideoPreload.setVideoType(str3);
            this.d.save(sspVideoPreload);
            return sspVideoPreload;
        } catch (com.gg.ssp.net.x.c.b e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(String str, boolean z) {
        d();
        try {
            this.d.delete(SspVideoPreload.class, WhereBuilder.b("videoType", "=", str).and("isLandscape", "=", Boolean.valueOf(z)));
        } catch (com.gg.ssp.net.x.c.b e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String b2 = com.gg.ssp.net.a.a().b(str);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        return a.g() + "/" + b2;
    }

    public SspEntity b(String str, boolean z) {
        SspVideoPreload c2;
        SspEntity b2;
        List<SspEntity.BidsBean> bids;
        SspEntity.BidsBean bidsBean;
        SspEntity.BidsBean.NativeBean nativeX;
        SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a2;
        try {
            if (SspGG.getSspConfiguration().preloadVideoCache && (c2 = c(str, z)) != null) {
                if (b(c2.getSaveTime(), SspGG.getSspConfiguration().preloadVideoCacheValidity)) {
                    a(str, z);
                    return null;
                }
                String data = c2.getData();
                if (!(TextUtils.isEmpty(data) || (b2 = b(new JSONObject(data))) == null || (bids = b2.getBids()) == null || bids.size() <= 0 || (bidsBean = bids.get(0)) == null || (nativeX = bidsBean.getNativeX()) == null || (a2 = a(nativeX.getAssets())) == null)) {
                    File file = new File(c(a2.getUrl()));
                    if (!file.exists() || file.length() != a2.getSize()) {
                        return null;
                    }
                    return b2;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public void a(String str, String str2, boolean z) {
        if (SspGG.getSspConfiguration().preloadVideoCache) {
            com.gg.ssp.net.x.a.c().a(new e(this, str2, z, str));
        }
    }

    /* access modifiers changed from: private */
    public static SspEntity b(JSONObject jSONObject) {
        try {
            return (SspEntity) com.gg.ssp.a.a.a().fromJson(jSONObject.toString(), new f().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static String b(SspEntity sspEntity) {
        try {
            return com.gg.ssp.a.a.a().toJson(sspEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static boolean b(long j, long j2) {
        return j != 0 && System.currentTimeMillis() - j > j2;
    }
}
