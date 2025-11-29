package e.t.a.f;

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
import com.slzhibo.library.model.db.GiftDownloadItemDBEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.b0;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: GiftDownLoadManager.java */
/* loaded from: classes2.dex */
public class k {

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<List<GiftDownloadItemEntity>> {
        public a() {
        }

        public void accept(List<GiftDownloadItemEntity> list) {
            k.this.d(list);
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class b extends HttpResultFunction<List<GiftDownloadItemEntity>> {
        public b(k kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<GiftDownloadItemEntity>> {
        public c(k kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftItemEntity f11833b;

        public d(k kVar, GiftItemEntity giftItemEntity) {
            this.f11833b = giftItemEntity;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (bool.booleanValue()) {
                l a2 = l.a();
                GiftItemEntity giftItemEntity = this.f11833b;
                a2.a(giftItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, e.t.a.i.k.d(giftItemEntity.getLocalDirName()), this.f11833b);
            }
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public class e implements h<GiftDownloadItemDBEntity, Boolean> {
        public e(k kVar) {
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
    /* loaded from: classes2.dex */
    public class f extends TypeToken<List<GiftBatchItemEntity>> {
        public f(k kVar) {
        }
    }

    /* compiled from: GiftDownLoadManager.java */
    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public static final k f11834a = new k(null);
    }

    public /* synthetic */ k(a aVar) {
        this();
    }

    public static k g() {
        return g.f11834a;
    }

    public synchronized List<GiftDownloadItemEntity> b() {
        try {
            List<GiftDownloadItemDBEntity> b2 = e.t.a.i.h.b(GiftDownloadItemDBEntity.class);
            if (b2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b2) {
                if (!giftDownloadItemDBEntity.isLuckyGift()) {
                    arrayList.add(a(giftDownloadItemDBEntity));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (e(giftDownloadItemEntity.giftDirPath)) {
                arrayList.add(giftDownloadItemEntity);
            }
        }
        if (arrayList.size() > 0) {
            l.a().a(arrayList);
        }
    }

    public final void d(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> a2 = a();
        if (a2 != null && !a2.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : a2) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (e.t.a.i.k.i(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            a2.clear();
            a2.addAll(linkedHashMap2.values());
            list = a2;
        }
        b(list);
        c(list);
    }

    public synchronized void e(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> a2 = a();
        if (a2 != null && !a2.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : a2) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (e.t.a.i.k.i(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            a2.clear();
            a2.addAll(linkedHashMap2.values());
            list = a2;
        }
        b(list);
    }

    public void f() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).c(new c(this)).d(new b(this)).g(new RetryWithDelayUtils(3, 3)).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new a());
        }
    }

    public k() {
    }

    public synchronized List<GiftDownloadItemEntity> a() {
        try {
            List<GiftDownloadItemDBEntity> b2 = e.t.a.i.h.b(GiftDownloadItemDBEntity.class);
            if (b2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b2) {
                arrayList.add(a(giftDownloadItemDBEntity));
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public synchronized List<GiftDownloadItemEntity> c() {
        try {
            List<GiftDownloadItemDBEntity> b2 = e.t.a.i.h.b(GiftDownloadItemDBEntity.class);
            if (b2 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : b2) {
                if (!giftDownloadItemDBEntity.isLuckyGift() && !giftDownloadItemDBEntity.isScoreGift()) {
                    arrayList.add(a(giftDownloadItemDBEntity));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    public synchronized void a(String str, String str2, int i2) {
        e.t.a.i.h.a(str, str2, i2);
    }

    public synchronized void b(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            arrayList.add(a(giftDownloadItemEntity));
        }
        e.t.a.i.h.e(arrayList);
    }

    public GiftDownloadItemDBEntity a(GiftDownloadItemEntity giftDownloadItemEntity) {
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
        giftDownloadItemDBEntity.giftBatchJson = a(giftDownloadItemEntity.giftBatchItemList);
        giftDownloadItemDBEntity.avatar = giftDownloadItemEntity.avatar;
        giftDownloadItemDBEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftDownloadItemDBEntity.userName = giftDownloadItemEntity.userName;
        giftDownloadItemDBEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftDownloadItemDBEntity.caption = giftDownloadItemEntity.caption;
        giftDownloadItemDBEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftDownloadItemDBEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        return giftDownloadItemDBEntity;
    }

    public GiftItemEntity b(String str) {
        GiftDownloadItemDBEntity h2 = e.t.a.i.h.h(str);
        if (h2 == null) {
            return null;
        }
        if (!e.t.a.i.k.i(AppUtils.getLocalGiftFilePath(h2.giftDirPath))) {
            h2.giftDirPath = "";
            e.t.a.i.h.a(h2.markId, h2.giftDirPath, 0);
        }
        return b(h2);
    }

    public String c(String str) {
        GiftDownloadItemDBEntity h2 = e.t.a.i.h.h(str);
        return h2 == null ? "" : h2.imgurl;
    }

    public GiftDownloadItemEntity d(String str) {
        List<GiftDownloadItemEntity> a2 = a();
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a2) {
            if (TextUtils.equals(str, giftDownloadItemEntity.markId)) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public GiftDownloadItemEntity e() {
        List<GiftDownloadItemEntity> a2 = a();
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a2) {
            if (giftDownloadItemEntity.isShakeGiftFlag()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public GiftItemEntity b(GiftDownloadItemEntity giftDownloadItemEntity) {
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

    public GiftDownloadItemEntity d() {
        List<GiftDownloadItemEntity> a2 = a();
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : a2) {
            if (giftDownloadItemEntity.isLuckyGift()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public final boolean e(String str) {
        return TextUtils.isEmpty(str);
    }

    public GiftDownloadItemEntity a(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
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
        giftDownloadItemEntity.giftBatchItemList = a(giftDownloadItemDBEntity.giftBatchJson);
        giftDownloadItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftDownloadItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftDownloadItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftDownloadItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftDownloadItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftDownloadItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftDownloadItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftDownloadItemEntity;
    }

    public GiftItemEntity b(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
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
        giftItemEntity.giftBatchItemList = a(giftDownloadItemDBEntity.giftBatchJson);
        giftItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftItemEntity;
    }

    public boolean a(GiftItemEntity giftItemEntity) {
        return e.t.a.i.h.a(giftItemEntity);
    }

    public final List<GiftBatchItemEntity> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (List) GsonUtils.fromJson(EncryptUtil.DESDecrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", b0.d(str)), new f(this).getType());
        } catch (Exception unused) {
            return null;
        }
    }

    public final String a(List<GiftBatchItemEntity> list) {
        if (list != null && !list.isEmpty()) {
            try {
                return b0.a(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", GsonUtils.toJson(list)));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    public void b(GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            m.a(e.t.a.i.h.h(giftItemEntity.markId)).c(new e(this)).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new d(this, giftItemEntity));
        }
    }
}
