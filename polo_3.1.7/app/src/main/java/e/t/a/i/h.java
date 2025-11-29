package e.t.a.i;

import android.content.ContentValues;
import android.support.v4.app.NotificationCompatJellybean;
import android.text.TextUtils;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.db.ActivityBagDBEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.AttentionAnchorDBEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.model.db.GiftDownloadItemDBEntity;
import com.slzhibo.library.model.db.LightImpressionDBEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.MsgStatusEntity;
import com.slzhibo.library.model.db.PayLiveDBEntity;
import com.slzhibo.library.model.db.SearchKeywordEntity;
import com.slzhibo.library.model.db.ShieldUserDBEntity;
import com.slzhibo.library.model.db.ShortcutItemEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.LitePal;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: DBUtils.java */
/* loaded from: classes2.dex */
public class h {
    public static <T extends LitePalSupport> List<T> a(Class<T> cls, String str, String... strArr) {
        return LitePal.where(strArr).order(str).find(cls);
    }

    public static <T extends LitePalSupport> List<T> b(Class<T> cls) {
        return LitePal.findAll(cls, new long[0]);
    }

    public static <T extends LitePalSupport> T c(Class<T> cls, String... strArr) {
        List find = LitePal.where(strArr).limit(1).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return (T) ((LitePalSupport) find.get(0));
    }

    public static List<MsgListEntity> d() {
        return a(MsgListEntity.class, "time desc", "userId = ? and appId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
    }

    public static List<ShortcutItemEntity> e() {
        return b(ShortcutItemEntity.class, "userId = ? ", UserInfoManager.getInstance().getUserId());
    }

    public static AnchorLiveDataEntity f() {
        return (AnchorLiveDataEntity) c(AnchorLiveDataEntity.class, new String[0]);
    }

    public static LiveDataEntity g() {
        return (LiveDataEntity) c(LiveDataEntity.class, new String[0]);
    }

    public static GiftDownloadItemDBEntity h(String str) {
        try {
            return (GiftDownloadItemDBEntity) c(GiftDownloadItemDBEntity.class, "markId = ?", str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean i() {
        List<MsgListEntity> d2 = d();
        return d2 != null && !d2.isEmpty();
    }

    public static void j(String str) {
        if (((SearchKeywordEntity) c(SearchKeywordEntity.class, "keyword = ?", str)) == null) {
            new SearchKeywordEntity(System.currentTimeMillis(), str).save();
        } else {
            a(SearchKeywordEntity.class, "insertTime", System.currentTimeMillis(), "keyword = ?", str);
        }
    }

    public static <T extends LitePalSupport> List<T> a(Class<T> cls, String str) {
        return LitePal.order(str).find(cls);
    }

    public static <T extends LitePalSupport> List<T> b(Class<T> cls, String... strArr) {
        return LitePal.where(strArr).find(cls);
    }

    public static void e(List<GiftDownloadItemDBEntity> list) {
        try {
            a(GiftDownloadItemDBEntity.class);
            b(list);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static ActivityDBEntity f(String str) {
        return (ActivityDBEntity) c(ActivityDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    public static List<String> g(String str) {
        ArrayList arrayList = new ArrayList();
        for (GiftBoxEntity giftBoxEntity : b(GiftBoxEntity.class, "userId = ? and liveId = ?", UserInfoManager.getInstance().getUserId(), str)) {
            arrayList.add(giftBoxEntity.giftBoxUniqueCode);
        }
        return arrayList;
    }

    public static List<String> h() {
        ArrayList arrayList = new ArrayList();
        List<ShieldUserDBEntity> b2 = b(ShieldUserDBEntity.class, "userId = ?", UserInfoManager.getInstance().getUserId());
        if (b2 != null && !b2.isEmpty()) {
            for (ShieldUserDBEntity shieldUserDBEntity : b2) {
                arrayList.add(shieldUserDBEntity.targetId);
            }
        }
        return arrayList;
    }

    public static <T extends LitePalSupport> boolean a(T t) {
        return t.save();
    }

    public static <T extends LitePalSupport> void b(List<T> list) {
        LitePal.saveAll(list);
    }

    public static boolean i(String str) {
        return ((AttentionAnchorDBEntity) c(AttentionAnchorDBEntity.class, "userId = ? and anchorId = ?", UserInfoManager.getInstance().getUserId(), str)) != null;
    }

    public static <T extends LitePalSupport> int a(Class<T> cls) {
        return LitePal.deleteAll((Class<?>) cls, new String[0]);
    }

    public static <T extends LitePalSupport> T b(Class<T> cls, String str, String... strArr) {
        List find = LitePal.where(strArr).order(str).limit(1).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return (T) ((LitePalSupport) find.get(0));
    }

    public static void c(String str) {
        a(GiftBoxEntity.class, "userId = ? and liveId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    public static void d(String str) {
        for (MsgDetailListEntity msgDetailListEntity : a(MsgDetailListEntity.class, 50, "userId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), str)) {
            msgDetailListEntity.delete();
        }
    }

    public static <T extends LitePalSupport> int a(Class<T> cls, String... strArr) {
        return LitePal.deleteAll((Class<?>) cls, strArr);
    }

    public static List<MsgDetailListEntity> c(String str, String str2) {
        return b(MsgDetailListEntity.class, "userId = ? and targetId = ?", str, str2);
    }

    public static boolean e(String str, String str2) {
        return ((PayLiveDBEntity) c(PayLiveDBEntity.class, "appId = ? and userId = ? and liveId = ? and liveCount = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2)) != null;
    }

    public static boolean j() {
        MsgStatusEntity msgStatusEntity = (MsgStatusEntity) c(MsgStatusEntity.class, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
        return msgStatusEntity != null && TextUtils.equals(msgStatusEntity.readStatus, "0");
    }

    public static <T extends LitePalSupport> int a(Class<T> cls, String str, String str2, String... strArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str, str2);
        return LitePal.updateAll((Class<?>) cls, contentValues, strArr);
    }

    public static void c(List<String> list) {
        if (!(list == null || list.isEmpty())) {
            a(AttentionAnchorDBEntity.class);
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    AttentionAnchorDBEntity attentionAnchorDBEntity = new AttentionAnchorDBEntity();
                    attentionAnchorDBEntity.userId = UserInfoManager.getInstance().getUserId();
                    attentionAnchorDBEntity.anchorId = str;
                    arrayList.add(attentionAnchorDBEntity);
                }
            }
            b(arrayList);
        }
    }

    public static void d(List<String> list) {
        if (!(list == null || list.isEmpty())) {
            a(ShieldUserDBEntity.class);
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    ShieldUserDBEntity shieldUserDBEntity = new ShieldUserDBEntity();
                    shieldUserDBEntity.userId = UserInfoManager.getInstance().getUserId();
                    shieldUserDBEntity.targetId = str;
                    arrayList.add(shieldUserDBEntity);
                }
            }
            b(arrayList);
        }
    }

    public static void b(String str, String str2, String str3) {
        if (((MsgDetailListEntity) c(MsgDetailListEntity.class, "userId = ? and messageId = ? ", str, str2)) != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("status", str3);
            LitePal.updateAll(MsgDetailListEntity.class, contentValues, "userId = ? and messageId = ? ", str, str2);
        }
    }

    public static List<ActivityBagDBEntity> e(String str) {
        return b(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    public static <T extends LitePalSupport> int a(Class<T> cls, String str, long j, String... strArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str, Long.valueOf(j));
        return LitePal.updateAll((Class<?>) cls, contentValues, strArr);
    }

    public static <T extends LitePalSupport> List<T> a(Class<T> cls, int i2, String... strArr) {
        List<T> find = LitePal.where(strArr).limit(i2).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return find;
    }

    public static void b() {
        a(MsgListEntity.class, "userId = ? and appId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
        a(MsgDetailListEntity.class, "userId = ?", UserInfoManager.getInstance().getUserId());
    }

    public static void a(WatchRecordEntity watchRecordEntity) {
        if (((WatchRecordEntity) c(WatchRecordEntity.class, "liveId = ? and userId = ?", watchRecordEntity.liveId, UserInfoManager.getInstance().getUserId())) == null) {
            watchRecordEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("userId", watchRecordEntity.userId);
        contentValues.put("liveId", watchRecordEntity.liveId);
        contentValues.put("title", watchRecordEntity.title);
        contentValues.put(NotificationCompatJellybean.KEY_LABEL, watchRecordEntity.label);
        contentValues.put("anchorNickname", watchRecordEntity.anchorNickname);
        contentValues.put("liveTime", Long.valueOf(watchRecordEntity.liveTime));
        LitePal.updateAll(WatchRecordEntity.class, contentValues, "liveId = ? and userId = ?", watchRecordEntity.liveId, UserInfoManager.getInstance().getUserId());
    }

    public static void b(String str, boolean z) {
        if (z) {
            ShieldUserDBEntity shieldUserDBEntity = new ShieldUserDBEntity();
            shieldUserDBEntity.userId = UserInfoManager.getInstance().getUserId();
            shieldUserDBEntity.targetId = str;
            a(shieldUserDBEntity);
            return;
        }
        a(ShieldUserDBEntity.class, "userId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    public static List<ActivityDBEntity> c() {
        return b(ActivityDBEntity.class, "appId = ? and userId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId());
    }

    public static List<String> d(String str, String str2) {
        LightImpressionDBEntity lightImpressionDBEntity = (LightImpressionDBEntity) c(LightImpressionDBEntity.class, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
        if (lightImpressionDBEntity == null) {
            return null;
        }
        return b0.c(lightImpressionDBEntity.impressionIds);
    }

    public static int b(String str) {
        return a(ActivityDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    public static void a(LiveDataEntity liveDataEntity) {
        if (((LiveDataEntity) c(LiveDataEntity.class, "liveId = ? ", liveDataEntity.liveId)) == null) {
            liveDataEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("anchorId", liveDataEntity.anchorId);
        contentValues.put("appId", liveDataEntity.appId);
        contentValues.put("liveId", liveDataEntity.liveId);
        contentValues.put(Progress.TAG, liveDataEntity.tag);
        contentValues.put(ConstantUtils.EXP_GRADE_ICON_KEY, liveDataEntity.expGrade);
        contentValues.put("nickname", liveDataEntity.nickname);
        contentValues.put("viewerLevel", liveDataEntity.viewerLevel);
        contentValues.put("endTime", Long.valueOf(liveDataEntity.endTime));
        contentValues.put("startTime", Long.valueOf(liveDataEntity.startTime));
        LitePal.updateAll(LiveDataEntity.class, contentValues, "liveId = ? ", liveDataEntity.liveId);
    }

    public static ActivityBagDBEntity b(String str, String str2) {
        return (ActivityBagDBEntity) c(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ? and bagId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
    }

    public static void a(GiftBoxEntity giftBoxEntity) {
        if (giftBoxEntity != null) {
            giftBoxEntity.save();
        }
    }

    public static void a(MsgDetailListEntity msgDetailListEntity) {
        if (msgDetailListEntity != null) {
            msgDetailListEntity.save();
        }
    }

    public static boolean a(List<UserPrivateMessageEntity> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<UserPrivateMessageEntity> it = list.iterator();
        while (it.hasNext()) {
            if (((MsgDetailListEntity) c(MsgDetailListEntity.class, "messageId = ? ", it.next().messageId)) != null) {
                return true;
            }
        }
        return false;
    }

    public static void a(MsgListEntity msgListEntity) {
        if (((MsgListEntity) c(MsgListEntity.class, "userId = ? and appId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId(), msgListEntity.targetId)) == null) {
            msgListEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", msgListEntity.appId);
        contentValues.put("userId", msgListEntity.userId);
        contentValues.put("targetId", msgListEntity.targetId);
        contentValues.put("time", msgListEntity.time);
        LitePal.updateAll(MsgListEntity.class, contentValues, "userId = ? and appId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId(), msgListEntity.targetId);
    }

    public static void a(MsgStatusEntity msgStatusEntity) {
        if (((MsgStatusEntity) c(MsgStatusEntity.class, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId())) == null) {
            msgStatusEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", msgStatusEntity.appId);
        contentValues.put("userId", msgStatusEntity.userId);
        contentValues.put("readStatus", msgStatusEntity.readStatus);
        LitePal.updateAll(MsgStatusEntity.class, contentValues, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
    }

    public static void a(ShortcutItemEntity shortcutItemEntity) {
        if (shortcutItemEntity != null) {
            shortcutItemEntity.save();
        }
    }

    public static void a(String str, String str2, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("giftDirPath", str2);
            contentValues.put("downloadStatus", Integer.valueOf(i2));
            LitePal.updateAll(GiftDownloadItemDBEntity.class, contentValues, "markId = ? ", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean a(GiftItemEntity giftItemEntity) {
        try {
            return ((GiftDownloadItemDBEntity) c(GiftDownloadItemDBEntity.class, "markId = ?", giftItemEntity.markId)) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void a(String str, boolean z) {
        if (z) {
            AttentionAnchorDBEntity attentionAnchorDBEntity = new AttentionAnchorDBEntity();
            attentionAnchorDBEntity.userId = UserInfoManager.getInstance().getUserId();
            attentionAnchorDBEntity.anchorId = str;
            a(attentionAnchorDBEntity);
            return;
        }
        a(AttentionAnchorDBEntity.class, "userId = ? and anchorId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    public static void a(LightImpressionDBEntity lightImpressionDBEntity) {
        if (((LightImpressionDBEntity) c(LightImpressionDBEntity.class, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), lightImpressionDBEntity.anchorId, lightImpressionDBEntity.anchorAppId)) == null) {
            lightImpressionDBEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", lightImpressionDBEntity.appId);
        contentValues.put("userId", lightImpressionDBEntity.userId);
        contentValues.put("anchorId", lightImpressionDBEntity.anchorId);
        contentValues.put("anchorAppId", lightImpressionDBEntity.anchorAppId);
        contentValues.put("impressionIds", lightImpressionDBEntity.impressionIds);
        LitePal.updateAll(LightImpressionDBEntity.class, contentValues, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), lightImpressionDBEntity.anchorId, lightImpressionDBEntity.anchorAppId);
    }

    public static void a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !e(str, str2)) {
            PayLiveDBEntity payLiveDBEntity = new PayLiveDBEntity();
            payLiveDBEntity.appId = UserInfoManager.getInstance().getAppId();
            payLiveDBEntity.userId = UserInfoManager.getInstance().getUserId();
            payLiveDBEntity.liveId = str;
            payLiveDBEntity.liveCount = str2;
            payLiveDBEntity.createTime = str3;
            payLiveDBEntity.save();
        }
    }

    public static void a(String str, String str2) {
        a(PayLiveDBEntity.class, "appId = ? and userId = ? and liveId = ? and liveCount = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
    }

    public static void a(ActivityListEntity activityListEntity) {
        if (activityListEntity != null) {
            ActivityDBEntity f2 = f(activityListEntity.id);
            long currentTimeMillis = System.currentTimeMillis();
            String appId = UserInfoManager.getInstance().getAppId();
            String userId = UserInfoManager.getInstance().getUserId();
            String str = activityListEntity.id;
            if (f2 != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", appId);
                contentValues.put("userId", userId);
                contentValues.put("activityId", str);
                contentValues.put("activityName", activityListEntity.name);
                contentValues.put("startTime", Long.valueOf(activityListEntity.startTime));
                contentValues.put("endTime", Long.valueOf(activityListEntity.endTime));
                contentValues.put("createTime", Long.valueOf(currentTimeMillis));
                contentValues.put("frequency", activityListEntity.frequency);
                contentValues.put("todayRemindStatus", f2.todayRemindStatus);
                LitePal.updateAll(ActivityDBEntity.class, contentValues, "appId = ? and userId = ? and activityId = ?", appId, userId, str);
                return;
            }
            ActivityDBEntity activityDBEntity = new ActivityDBEntity();
            activityDBEntity.appId = appId;
            activityDBEntity.userId = userId;
            activityDBEntity.activityId = str;
            activityDBEntity.activityName = activityListEntity.name;
            activityDBEntity.startTime = activityListEntity.startTime;
            activityDBEntity.endTime = activityListEntity.endTime;
            activityDBEntity.createTime = currentTimeMillis;
            activityDBEntity.frequency = activityListEntity.frequency;
            activityDBEntity.todayRemindStatus = "0";
            activityDBEntity.save();
        }
    }

    public static int a(ActivityListEntity activityListEntity, String str) {
        if (activityListEntity == null) {
            return -1;
        }
        return a(ActivityDBEntity.class, "todayRemindStatus", str, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), activityListEntity.id);
    }

    public static void a(ActivityListEntity activityListEntity, String str, String str2) {
        if (activityListEntity != null) {
            ActivityBagDBEntity b2 = b(activityListEntity.id, str);
            long currentTimeMillis = System.currentTimeMillis();
            String appId = UserInfoManager.getInstance().getAppId();
            String userId = UserInfoManager.getInstance().getUserId();
            String str3 = activityListEntity.id;
            if (b2 != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", appId);
                contentValues.put("userId", userId);
                contentValues.put("activityId", str3);
                contentValues.put("bagId", str);
                contentValues.put("createTime", Long.valueOf(currentTimeMillis));
                contentValues.put("buyStatus", str2);
                LitePal.updateAll(ActivityBagDBEntity.class, contentValues, "appId = ? and userId = ? and activityId = ? and bagId = ?", appId, userId, str3, str);
                return;
            }
            ActivityBagDBEntity activityBagDBEntity = new ActivityBagDBEntity();
            activityBagDBEntity.appId = appId;
            activityBagDBEntity.userId = userId;
            activityBagDBEntity.activityId = str3;
            activityBagDBEntity.bagId = str;
            activityBagDBEntity.createTime = currentTimeMillis;
            activityBagDBEntity.buyStatus = str2;
            activityBagDBEntity.save();
        }
    }

    public static int a(String str) {
        return a(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    public static void a() {
        List<ActivityDBEntity> c2 = c();
        if (!(c2 == null || c2.isEmpty())) {
            for (ActivityDBEntity activityDBEntity : c2) {
                if (System.currentTimeMillis() > activityDBEntity.endTime * 1000) {
                    b(activityDBEntity.activityId);
                    a(activityDBEntity.activityId);
                }
            }
        }
    }
}
