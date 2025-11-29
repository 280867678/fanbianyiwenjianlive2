package p067e.slzhibo.library.download;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.download.GiftConfig;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.p017db.GiftDownloadItemDBEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p067e.slzhibo.library.utils.C5970b0;
import p067e.slzhibo.library.utils.C6014k;
import p067e.slzhibo.library.utils.DBUtils;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;

/* renamed from: e.t.a.f.k */
/* loaded from: classes2.dex */
public class GiftDownLoadManager {

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$a */
    /* loaded from: classes2.dex */
    public class C4810a extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public C4810a() {
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            GiftDownLoadManager.this.m4393d(list);
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$b */
    /* loaded from: classes2.dex */
    public class C4811b extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public C4811b(GiftDownLoadManager kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$c */
    /* loaded from: classes2.dex */
    public class C4812c extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public C4812c(GiftDownLoadManager kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$d */
    /* loaded from: classes2.dex */
    public class C4813d extends SimpleRxObserver<Boolean> {

        /* renamed from: b */
        public final /* synthetic */ GiftItemEntity f17625b;

        public C4813d(GiftDownLoadManager kVar, GiftItemEntity giftItemEntity) {
            this.f17625b = giftItemEntity;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (bool.booleanValue()) {
                GiftDownLoaderImpl a = GiftDownLoaderImpl.m4384a();
                GiftItemEntity giftItemEntity = this.f17625b;
                a.m4380a(giftItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, C6014k.m1343d(giftItemEntity.getLocalDirName()), this.f17625b);
            }
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$e */
    /* loaded from: classes2.dex */
    public class C4814e implements Function<GiftDownloadItemDBEntity, Boolean> {
        public C4814e(GiftDownLoadManager kVar) {
        }

        /* renamed from: a */
        public Boolean apply(GiftDownloadItemDBEntity giftDownloadItemDBEntity) throws Exception {
            boolean z = true;
            if (giftDownloadItemDBEntity == null || giftDownloadItemDBEntity.downloadStatus == 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$f */
    /* loaded from: classes2.dex */
    public class C4815f extends TypeToken<List<GiftBatchItemEntity>> {
        public C4815f(GiftDownLoadManager kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* renamed from: e.t.a.f.k$g */
    /* loaded from: classes2.dex */
    public static class C4816g {

        /* renamed from: a */
        public static final GiftDownLoadManager f17626a = new GiftDownLoadManager(null);
    }

    public /* synthetic */ GiftDownLoadManager(C4810a aVar) {
        this();
    }

    /* renamed from: g */
    public static GiftDownLoadManager m4388g() {
        return C4816g.f17626a;
    }

    /* renamed from: b */
    public synchronized List<GiftDownloadItemEntity> m4404b() {
        try {
            List<GiftDownloadItemDBEntity> b = DBUtils.m1548b(GiftDownloadItemDBEntity.class);
            if (b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b) {
                if (!giftDownloadItemDBEntity.isLuckyGift()) {
                    arrayList.add(m4409a(giftDownloadItemDBEntity));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final void m4396c(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (m4391e(giftDownloadItemEntity.giftDirPath)) {
                arrayList.add(giftDownloadItemEntity);
            }
        }
        if (arrayList.size() > 0) {
            GiftDownLoaderImpl.m4384a().m4379a(arrayList);
        }
    }

    /* renamed from: d */
    public final void m4393d(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> a = m4412a();
        if (a != null && !a.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : a) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (C6014k.m1337i(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            a.clear();
            a.addAll(linkedHashMap2.values());
            list = a;
        }
        m4399b(list);
        m4396c(list);
    }

    /* renamed from: e */
    public synchronized void m4390e(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> a = m4412a();
        if (a != null && !a.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : a) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (C6014k.m1337i(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            a.clear();
            a.addAll(linkedHashMap2.values());
            list = a;
        }
        m4399b(list);
    }

    /* renamed from: f */
    public void m4389f() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).m484c(new C4812c(this)).m479d(new C4811b(this)).m472g(new RetryWithDelayUtils(3, 3)).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4810a());
        }
    }

    public GiftDownLoadManager() {
    }

    /* renamed from: a */
    public synchronized List<GiftDownloadItemEntity> m4412a() {
        try {
            List<GiftDownloadItemDBEntity> b = DBUtils.m1548b(GiftDownloadItemDBEntity.class);
            if (b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b) {
                arrayList.add(m4409a(giftDownloadItemDBEntity));
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public synchronized List<GiftDownloadItemEntity> m4398c() {
        try {
            List<GiftDownloadItemDBEntity> b = DBUtils.m1548b(GiftDownloadItemDBEntity.class);
            if (b == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b) {
                if (!giftDownloadItemDBEntity.isLuckyGift() && !giftDownloadItemDBEntity.isScoreGift()) {
                    arrayList.add(m4409a(giftDownloadItemDBEntity));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public synchronized void m4406a(String str, String str2, int i) {
        DBUtils.m1553a(str, str2, i);
    }

    /* renamed from: b */
    public synchronized void m4399b(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            arrayList.add(m4411a(giftDownloadItemEntity));
        }
        DBUtils.m1528e(arrayList);
    }

    /* renamed from: a */
    public GiftDownloadItemDBEntity m4411a(GiftDownloadItemEntity giftDownloadItemEntity) {
        GiftDownloadItemDBEntity giftDownloadItemDBEntity = new GiftDownloadItemDBEntity();
        giftDownloadItemDBEntity.markId = giftDownloadItemEntity.markId;
        giftDownloadItemDBEntity.giftDirPath = giftDownloadItemEntity.giftDirPath;
        giftDownloadItemDBEntity.name = giftDownloadItemEntity.name;
        giftDownloadItemDBEntity.imgurl = giftDownloadItemEntity.imgurl;
        giftDownloadItemDBEntity.price = giftDownloadItemEntity.price;
        giftDownloadItemDBEntity.num = NumberUtils.string2int(giftDownloadItemEntity.giftNum);
        giftDownloadItemDBEntity.duration = giftDownloadItemEntity.duration;
        giftDownloadItemDBEntity.active_time = giftDownloadItemEntity.active_time;
        giftDownloadItemDBEntity.effect_type = giftDownloadItemEntity.effect_type;
        giftDownloadItemDBEntity.animalUrl = giftDownloadItemEntity.animalUrl;
        giftDownloadItemDBEntity.broadcastRange = giftDownloadItemEntity.broadcastRange;
        giftDownloadItemDBEntity.boxType = giftDownloadItemEntity.boxType;
        giftDownloadItemDBEntity.boxId = giftDownloadItemEntity.boxId;
        giftDownloadItemDBEntity.boxName = giftDownloadItemEntity.boxName;
        giftDownloadItemDBEntity.isBroadcast = giftDownloadItemEntity.isBroadcast;
        giftDownloadItemDBEntity.giftCostType = giftDownloadItemEntity.giftCostType;
        giftDownloadItemDBEntity.giftBatchJson = m4405a(giftDownloadItemEntity.giftBatchItemList);
        giftDownloadItemDBEntity.avatar = giftDownloadItemEntity.avatar;
        giftDownloadItemDBEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftDownloadItemDBEntity.userName = giftDownloadItemEntity.userName;
        giftDownloadItemDBEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftDownloadItemDBEntity.caption = giftDownloadItemEntity.caption;
        giftDownloadItemDBEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftDownloadItemDBEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        return giftDownloadItemDBEntity;
    }

    /* renamed from: b */
    public GiftItemEntity m4400b(String str) {
        GiftDownloadItemDBEntity h = DBUtils.m1522h(str);
        if (h == null) {
            return null;
        }
        if (!C6014k.m1337i(AppUtils.getLocalGiftFilePath(h.giftDirPath))) {
            h.giftDirPath = "";
            DBUtils.m1553a(h.markId, h.giftDirPath, 0);
        }
        return m4401b(h);
    }

    /* renamed from: c */
    public String m4397c(String str) {
        GiftDownloadItemDBEntity h = DBUtils.m1522h(str);
        return h == null ? "" : h.imgurl;
    }

    /* renamed from: d */
    public GiftDownloadItemEntity m4394d(String str) {
        List<GiftDownloadItemEntity> a = m4412a();
        if (a == null || a.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a) {
            if (TextUtils.equals(str, giftDownloadItemEntity.markId)) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    /* renamed from: e */
    public GiftDownloadItemEntity m4392e() {
        List<GiftDownloadItemEntity> a = m4412a();
        if (a == null || a.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a) {
            if (giftDownloadItemEntity.isShakeGiftFlag()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    /* renamed from: b */
    public GiftItemEntity m4403b(GiftDownloadItemEntity giftDownloadItemEntity) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.markId = giftDownloadItemEntity.markId;
        giftItemEntity.giftDirPath = giftDownloadItemEntity.giftDirPath;
        giftItemEntity.name = giftDownloadItemEntity.name;
        giftItemEntity.imgurl = giftDownloadItemEntity.imgurl;
        giftItemEntity.price = giftDownloadItemEntity.price;
        giftItemEntity.giftNum = giftDownloadItemEntity.giftNum;
        giftItemEntity.duration = giftDownloadItemEntity.duration;
        giftItemEntity.active_time = giftDownloadItemEntity.active_time;
        giftItemEntity.effect_type = giftDownloadItemEntity.effect_type;
        giftItemEntity.animalUrl = giftDownloadItemEntity.animalUrl;
        giftItemEntity.broadcastRange = giftDownloadItemEntity.broadcastRange;
        giftItemEntity.boxType = giftDownloadItemEntity.boxType;
        giftItemEntity.boxId = giftDownloadItemEntity.boxId;
        giftItemEntity.boxName = giftDownloadItemEntity.boxName;
        giftItemEntity.isBroadcast = giftDownloadItemEntity.isBroadcast;
        giftItemEntity.isStayTuned = giftDownloadItemEntity.isStayTuned;
        giftItemEntity.giftCostType = giftDownloadItemEntity.giftCostType;
        giftItemEntity.giftBatchItemList = giftDownloadItemEntity.giftBatchItemList;
        giftItemEntity.avatar = giftDownloadItemEntity.avatar;
        giftItemEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftItemEntity.userName = giftDownloadItemEntity.userName;
        giftItemEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftItemEntity.caption = giftDownloadItemEntity.caption;
        giftItemEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftItemEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        giftItemEntity.currentSendTotalNum = giftDownloadItemEntity.currentSendTotalNum;
        return giftItemEntity;
    }

    /* renamed from: d */
    public GiftDownloadItemEntity m4395d() {
        List<GiftDownloadItemEntity> a = m4412a();
        if (a == null || a.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a) {
            if (giftDownloadItemEntity.isLuckyGift()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m4391e(String str) {
        return TextUtils.isEmpty(str);
    }

    /* renamed from: a */
    public GiftDownloadItemEntity m4409a(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = giftDownloadItemDBEntity.markId;
        giftDownloadItemEntity.giftDirPath = giftDownloadItemDBEntity.giftDirPath;
        giftDownloadItemEntity.name = giftDownloadItemDBEntity.name;
        giftDownloadItemEntity.imgurl = giftDownloadItemDBEntity.imgurl;
        giftDownloadItemEntity.price = giftDownloadItemDBEntity.price;
        giftDownloadItemEntity.giftNum = String.valueOf(giftDownloadItemDBEntity.num);
        giftDownloadItemEntity.duration = giftDownloadItemDBEntity.duration;
        giftDownloadItemEntity.active_time = giftDownloadItemDBEntity.active_time;
        giftDownloadItemEntity.effect_type = giftDownloadItemDBEntity.effect_type;
        giftDownloadItemEntity.animalUrl = giftDownloadItemDBEntity.animalUrl;
        giftDownloadItemEntity.broadcastRange = giftDownloadItemDBEntity.broadcastRange;
        giftDownloadItemEntity.boxType = giftDownloadItemDBEntity.boxType;
        giftDownloadItemEntity.boxId = giftDownloadItemDBEntity.boxId;
        giftDownloadItemEntity.boxName = giftDownloadItemDBEntity.boxName;
        giftDownloadItemEntity.isBroadcast = giftDownloadItemDBEntity.isBroadcast;
        giftDownloadItemEntity.giftCostType = giftDownloadItemDBEntity.giftCostType;
        giftDownloadItemEntity.giftBatchItemList = m4407a(giftDownloadItemDBEntity.giftBatchJson);
        giftDownloadItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftDownloadItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftDownloadItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftDownloadItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftDownloadItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftDownloadItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftDownloadItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftDownloadItemEntity;
    }

    /* renamed from: b */
    public GiftItemEntity m4401b(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.markId = giftDownloadItemDBEntity.markId;
        giftItemEntity.giftDirPath = giftDownloadItemDBEntity.giftDirPath;
        giftItemEntity.name = giftDownloadItemDBEntity.name;
        giftItemEntity.imgurl = giftDownloadItemDBEntity.imgurl;
        giftItemEntity.price = giftDownloadItemDBEntity.price;
        giftItemEntity.giftNum = String.valueOf(giftDownloadItemDBEntity.num);
        giftItemEntity.duration = giftDownloadItemDBEntity.duration;
        giftItemEntity.active_time = giftDownloadItemDBEntity.active_time;
        giftItemEntity.effect_type = giftDownloadItemDBEntity.effect_type;
        giftItemEntity.animalUrl = giftDownloadItemDBEntity.animalUrl;
        giftItemEntity.broadcastRange = giftDownloadItemDBEntity.broadcastRange;
        giftItemEntity.boxType = giftDownloadItemDBEntity.boxType;
        giftItemEntity.boxId = giftDownloadItemDBEntity.boxId;
        giftItemEntity.boxName = giftDownloadItemDBEntity.boxName;
        giftItemEntity.isBroadcast = giftDownloadItemDBEntity.isBroadcast;
        giftItemEntity.giftCostType = giftDownloadItemDBEntity.giftCostType;
        giftItemEntity.giftBatchItemList = m4407a(giftDownloadItemDBEntity.giftBatchJson);
        giftItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftItemEntity;
    }

    /* renamed from: a */
    public boolean m4410a(GiftItemEntity giftItemEntity) {
        return DBUtils.m1572a(giftItemEntity);
    }

    /* renamed from: a */
    public final List<GiftBatchItemEntity> m4407a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (List) GsonUtils.fromJson(EncryptUtil.DESDecrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", C5970b0.m1616d(str)), new C4815f(this).getType());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final String m4405a(List<GiftBatchItemEntity> list) {
        if (list != null && !list.isEmpty()) {
            try {
                return C5970b0.m1623a(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", GsonUtils.toJson(list)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    /* renamed from: b */
    public void m4402b(GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            Observable.m503a(DBUtils.m1522h(giftItemEntity.markId)).m484c(new C4814e(this)).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C4813d(this, giftItemEntity));
        }
    }
}
