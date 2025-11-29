package cn.jpush.android.cache;

/* loaded from: classes.dex */
public class Key<T> {

    /* renamed from: a */
    String f6607a;

    /* renamed from: b */
    String f6608b;

    /* renamed from: c */
    T f6609c;

    /* renamed from: d */
    boolean f6610d;

    private Key(String str, String str2, T t) {
        this.f6607a = str;
        this.f6608b = str2;
        if (t != null) {
            this.f6609c = t;
            return;
        }
        throw new IllegalArgumentException("default value can not be null");
    }

    public static Key<Integer> BadgeCurNum() {
        return new Key("cn.jpush.config", "badgeCurNum", 0).m18492a();
    }

    public static Key<Long> BlackPagesInternalTime() {
        return new Key("cn.jpush.config", "BInternalTime", 21600L).m18492a();
    }

    public static Key<Long> BlackPagesLastReqTime() {
        return new Key("cn.jpush.config", "BLastReqTime", 0L).m18492a();
    }

    public static Key<String> FCM_ClearFlag() {
        return new Key("cn.jpush.config", "fcm_clear_flag", "").m18492a();
    }

    public static Key<Integer> IsNotificationEnabledLastTime() {
        return new Key("cn.jpush.config", "isNotificationEnabledLastTime", -1).m18492a();
    }

    public static Key<String> NotiCancel() {
        return new Key("cn.jpush.config", "NotiCancel", "").m18492a();
    }

    public static Key<String> NotiSchedule() {
        return new Key("cn.jpush.config", "NotiSchedule", "").m18492a();
    }

    public static Key<String> NotiShow() {
        return new Key("cn.jpush.config", "NotiShow", "").m18492a();
    }

    public static Key<Integer> PushVerCode() {
        return new Key("cn.jpush.config", "versionCode", 0).m18492a();
    }

    public static Key<String> ThirdPush_ClearFlag() {
        return new Key("cn.jpush.config", "third_push_clear_flag", "").m18492a();
    }

    public static Key<String> ThirdPush_RegID(byte b) {
        return new Key("cn.jpush.config", "pluginPlatformRegid_v2" + ((int) b), "").m18492a();
    }

    public static Key<Boolean> ThirdPush_RegUpload(byte b) {
        return new Key("cn.jpush.config", "pluginPlatformRegidupload" + ((int) b), false).m18492a();
    }

    public static Key<Boolean> UPSRegister() {
        return new Key<>("cn.jpush.config", "upsRegister", true);
    }

    /* renamed from: a */
    private Key<T> m18492a() {
        this.f6610d = true;
        return this;
    }

    public Key<T> file(String str) {
        this.f6607a = str;
        return this;
    }

    public Key<T> name(String str) {
        this.f6608b = str;
        return this;
    }

    public Key<T> set(T t) {
        this.f6609c = t;
        return this;
    }
}
