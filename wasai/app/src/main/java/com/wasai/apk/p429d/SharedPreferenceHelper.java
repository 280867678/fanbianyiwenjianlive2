package com.wasai.apk.p429d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;

/* renamed from: com.wasai.apk.d.p */
/* loaded from: classes2.dex */
public class SharedPreferenceHelper {
    /* renamed from: a */
    public static void m4352a(Context context, ChatUserInfo chatUserInfo) {
        AppManager.m4489h().m4502a(chatUserInfo.t_token);
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putString("phone", chatUserInfo.phone);
        edit.putInt("t_id", chatUserInfo.t_id);
        edit.putInt("t_is_vip", chatUserInfo.t_is_vip);
        edit.putInt("t_is_svip", chatUserInfo.t_is_svip);
        edit.putInt("t_role", chatUserInfo.t_role);
        edit.putInt("t_sex", chatUserInfo.t_sex);
        edit.putString("nickName", chatUserInfo.nickName);
        edit.putString("headUrl", chatUserInfo.headUrl);
        edit.putString("t_token", chatUserInfo.t_token);
        edit.apply();
        AppManager.m4489h().m4502a(chatUserInfo.t_token);
    }

    /* renamed from: a */
    public static String m4356a() {
        return AppManager.m4489h().getSharedPreferences("login", 0).getString("t_token", "");
    }

    /* renamed from: b */
    public static int m4347b() {
        return AppManager.m4489h().getSharedPreferences("login", 0).getInt("t_id", 0);
    }

    /* renamed from: a */
    public static void m4351a(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putString("phone_num", str);
        edit.apply();
    }

    /* renamed from: c */
    public static String m4342c() {
        return AppManager.m4489h().getSharedPreferences("login", 0).getString("phone_num", "");
    }

    /* renamed from: b */
    public static void m4344b(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putString("password", str);
        edit.apply();
    }

    /* renamed from: d */
    public static String m4337d() {
        return AppManager.m4489h().getSharedPreferences("login", 0).getString("password", "");
    }

    /* renamed from: a */
    public static void m4354a(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putInt("t_sex", i);
        edit.apply();
    }

    /* renamed from: b */
    public static void m4345b(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putInt("t_role", i);
        edit.apply();
    }

    /* renamed from: a */
    public static ChatUserInfo m4355a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("login", 0);
        ChatUserInfo chatUserInfo = new ChatUserInfo();
        chatUserInfo.t_id = sharedPreferences.getInt("t_id", 0);
        chatUserInfo.phone = sharedPreferences.getString("phone", "");
        chatUserInfo.t_is_vip = sharedPreferences.getInt("t_is_vip", 1);
        chatUserInfo.t_is_svip = sharedPreferences.getInt("t_is_svip", 1);
        chatUserInfo.t_sex = sharedPreferences.getInt("t_sex", 2);
        chatUserInfo.t_role = sharedPreferences.getInt("t_role", 2);
        chatUserInfo.nickName = sharedPreferences.getString("nickName", "");
        chatUserInfo.headUrl = sharedPreferences.getString("headUrl", "");
        chatUserInfo.t_token = sharedPreferences.getString("t_token", "");
        if (TextUtils.isEmpty(AppManager.m4489h().m4490g())) {
            AppManager.m4489h().m4502a(sharedPreferences.getString("t_token", ""));
        }
        return chatUserInfo;
    }

    /* renamed from: a */
    public static void m4353a(Context context, int i, int i2) {
        AppManager.m4489h().m4491f().t_is_vip = i;
        AppManager.m4489h().m4491f().t_is_svip = i2;
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putInt("t_is_vip", i);
        edit.putInt("t_is_svip", i2);
        edit.apply();
    }

    /* renamed from: c */
    public static void m4339c(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putString("headUrl", str);
        edit.apply();
    }

    /* renamed from: d */
    public static void m4335d(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putString("nickName", str);
        edit.apply();
    }

    /* renamed from: e */
    public static void m4331e(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("jpush", 0).edit();
        edit.putString("alias", str);
        edit.apply();
    }

    /* renamed from: b */
    public static String m4346b(Context context) {
        return context.getSharedPreferences("jpush", 0).getString("alias", "");
    }

    /* renamed from: a */
    public static void m4349a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences(JThirdPlatFormInterface.KEY_CODE, 0).edit();
        edit.putString("code_lat", str);
        edit.putString("code_lng", str2);
        edit.apply();
    }

    /* renamed from: c */
    public static String m4341c(Context context) {
        return context.getSharedPreferences(JThirdPlatFormInterface.KEY_CODE, 0).getString("code_lat", "");
    }

    /* renamed from: d */
    public static String m4336d(Context context) {
        return context.getSharedPreferences(JThirdPlatFormInterface.KEY_CODE, 0).getString("code_lng", "");
    }

    /* renamed from: a */
    public static void m4348a(Context context, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mute", 0).edit();
        edit.putBoolean("mute_mute", z);
        edit.apply();
    }

    /* renamed from: e */
    public static boolean m4332e(Context context) {
        return context.getSharedPreferences("mute", 0).getBoolean("mute_mute", false);
    }

    /* renamed from: b */
    public static void m4343b(Context context, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_tip", 0).edit();
        edit.putBoolean("tip_sound", z);
        edit.apply();
    }

    /* renamed from: c */
    public static void m4338c(Context context, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_tip", 0).edit();
        edit.putBoolean("tip_vibrate", z);
        edit.apply();
    }

    /* renamed from: f */
    public static boolean m4329f(Context context) {
        return context.getSharedPreferences("key_tip", 0).getBoolean("tip_sound", true);
    }

    /* renamed from: g */
    public static boolean m4327g(Context context) {
        return context.getSharedPreferences("key_tip", 0).getBoolean("tip_vibrate", true);
    }

    /* renamed from: f */
    public static void m4328f(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_qq", 0).edit();
        edit.putString("qq", str);
        edit.apply();
    }

    /* renamed from: h */
    public static String m4325h(Context context) {
        return context.getSharedPreferences("key_qq", 0).getString("qq", "");
    }

    /* renamed from: g */
    public static void m4326g(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_share", 0).edit();
        edit.putString("share_url", str);
        edit.apply();
    }

    /* renamed from: i */
    public static String m4323i(Context context) {
        return context.getSharedPreferences("key_share", 0).getString("share_url", "");
    }

    /* renamed from: h */
    public static void m4324h(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_share", 0).edit();
        edit.putString("share_image", str);
        edit.apply();
    }

    /* renamed from: j */
    public static String m4321j(Context context) {
        return context.getSharedPreferences("key_share", 0).getString("share_image", "");
    }

    /* renamed from: k */
    public static void m4319k(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("young_mode", 0).edit();
        edit.putBoolean("have_show", true);
        edit.apply();
    }

    /* renamed from: l */
    public static boolean m4317l(Context context) {
        return context.getSharedPreferences("young_mode", 0).getBoolean("have_show", false);
    }

    /* renamed from: i */
    public static void m4322i(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("young_mode", 0).edit();
        edit.putString("young_mode_password", str);
        edit.apply();
    }

    /* renamed from: m */
    public static String m4315m(Context context) {
        return context.getSharedPreferences("young_mode", 0).getString("young_mode_password", "");
    }

    /* renamed from: j */
    public static void m4320j(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("key_share_id", 0).edit();
        edit.putString("share_user_id", str);
        edit.apply();
    }

    /* renamed from: n */
    public static String m4313n(Context context) {
        return context.getSharedPreferences("key_share_id", 0).getString("share_user_id", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static void m4318k(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("im_filter", 0).edit();
        edit.putString("filter_word", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public static String m4312o(Context context) {
        return context.getSharedPreferences("im_filter", 0).getString("filter_word", "");
    }

    /* renamed from: d */
    public static void m4334d(Context context, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("beauty_mode", 0).edit();
        edit.putBoolean("is_open", z);
        edit.apply();
    }

    /* renamed from: p */
    public static boolean m4311p(Context context) {
        return context.getSharedPreferences("beauty_mode", 0).getBoolean("is_open", false);
    }

    /* renamed from: a */
    public static void m4350a(Context context, String str, float f) {
        SharedPreferences.Editor edit = context.getSharedPreferences("beauty_Constants", 0).edit();
        edit.putFloat(str, f);
        edit.apply();
    }

    /* renamed from: l */
    public static float m4316l(Context context, String str) {
        return context.getSharedPreferences("beauty_Constants", 0).getFloat(str, 0.5f);
    }

    /* renamed from: c */
    public static void m4340c(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("beauty_Constants", 0).edit();
        edit.putInt("lighteningContrastLevel", i);
        edit.apply();
    }

    /* renamed from: q */
    public static int m4310q(Context context) {
        return context.getSharedPreferences("beauty_Constants", 0).getInt("lighteningContrastLevel", 1);
    }

    /* renamed from: e */
    public static void m4330e(Context context, boolean z) {
        SharedPreferences.Editor edit = context.getSharedPreferences("login", 0).edit();
        edit.putBoolean("init_login", z);
        edit.apply();
    }

    /* renamed from: e */
    public static boolean m4333e() {
        return AppManager.m4489h().getSharedPreferences("login", 0).getBoolean("init_login", true);
    }

    /* renamed from: m */
    public static void m4314m(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("im_filter", 0).edit();
        edit.putString("tcp_ip", str);
        edit.apply();
    }

    /* renamed from: r */
    public static String m4309r(Context context) {
        return !TextUtils.isEmpty(ChatApi.f21831b) ? ChatApi.f21831b : context.getSharedPreferences("im_filter", 0).getString("tcp_ip", "");
    }
}
