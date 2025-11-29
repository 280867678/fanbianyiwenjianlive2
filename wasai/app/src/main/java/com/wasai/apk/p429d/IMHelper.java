package com.wasai.apk.p429d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMConnListener;
import com.tencent.imsdk.TIMConversation;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMFriendshipManager;
import com.tencent.imsdk.TIMGroupEventListener;
import com.tencent.imsdk.TIMGroupTipsElem;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMRefreshListener;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMUserConfig;
import com.tencent.imsdk.TIMUserProfile;
import com.tencent.imsdk.TIMUserStatusListener;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.qcloud.tim.uikit.modules.chat.base.ChatInfo;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p435im.ChatActivity;
import com.wasai.apk.p435im.ImNotifyManager;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* renamed from: com.wasai.apk.d.h */
/* loaded from: classes2.dex */
public class IMHelper {

    /* renamed from: a */
    private static OnCommonListener<Boolean> f22094a;

    /* renamed from: a */
    public static void m4425a(int i) {
        ChatUserInfo a;
        if (Arrays.asList(Integer.valueOf((int) BaseConstants.ERR_SDK_NOT_LOGGED_IN), Integer.valueOf((int) BaseConstants.ERR_USER_SIG_EXPIRED), Integer.valueOf((int) BaseConstants.ERR_USER_SIG_EXPIRED), Integer.valueOf((int) BaseConstants.ERR_INVALID_CONVERSATION), Integer.valueOf((int) BaseConstants.ERR_AUTOLOGIN_NEED_USERSIG), Integer.valueOf((int) BaseConstants.ERR_LOGIN_SIG_EXPIRE)).contains(Integer.valueOf(i)) && (a = SharedPreferenceHelper.m4355a(AppManager.m4489h())) != null) {
            m4414b(a, AppManager.m4489h());
        }
    }

    /* renamed from: a */
    public static void m4418a(OnCommonListener<Boolean> aVar) {
        f22094a = aVar;
    }

    /* renamed from: a */
    public static boolean m4426a() {
        String loginUser = TIMManager.getInstance().getLoginUser();
        C6047k.m3851a("isLoginIM: " + loginUser);
        return !TextUtils.isEmpty(loginUser);
    }

    /* renamed from: b */
    public static void m4416b() {
        if (!m4426a()) {
            m4411c();
        }
    }

    /* renamed from: c */
    public static void m4411c() {
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f.t_id != 0) {
            C6047k.m3851a("login IM");
            m4414b(f, AppManager.m4489h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4414b(final ChatUserInfo chatUserInfo, final Context context) {
        final HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(chatUserInfo.t_id));
        Log.v("ltl", "userId is " + String.valueOf(chatUserInfo.t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21926cp).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.d.h.1
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                C6047k.m3849b("获取IM签名错误==--", eVar.mo20906a().m21196a().toString() + "   Exception:  " + exc.getMessage());
            }

            /* renamed from: a */
            public void onResponse(String str, int i) {
                boolean z;
                Exception e;
                C6047k.m3851a("获取IM签名: " + str);
                Log.d("pp", "onResponse: " + JSON.m17447a(hashMap));
                if (!TextUtils.isEmpty(str)) {
                    z = true;
                    try {
                        JSONObject b = JSON.m17434b(str);
                        if (b.containsKey("m_istatus") && b.m16960g("m_istatus") == 1) {
                            String a = GenerateTestUserSig.m4434a(String.valueOf(chatUserInfo.t_id));
                            C6047k.m3851a("获取本地IM签名: " + a);
                            if (!TextUtils.isEmpty(a)) {
                                try {
                                    IMHelper.m4413b(chatUserInfo, a, context);
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    ToastUtil.m3821a(context, "获取签名失败 签名异常");
                                    if (!z) {
                                        return;
                                    }
                                }
                            } else {
                                ToastUtil.m3821a(context, "获取签名失败 签名为空");
                            }
                        }
                        z = false;
                    } catch (Exception e3) {
                        e = e3;
                        z = false;
                    }
                } else {
                    ToastUtil.m3821a(context, "获取签名失败 response为空");
                    z = false;
                }
                if (!z && IMHelper.f22094a != null) {
                    IMHelper.f22094a.mo3663a(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4413b(final ChatUserInfo chatUserInfo, String str, Context context) {
        m4410c(chatUserInfo, context);
        TIMManager.getInstance().login(String.valueOf(chatUserInfo.t_id), str, new TIMCallBack() { // from class: com.wasai.apk.d.h.2
            @Override // com.tencent.imsdk.TIMCallBack
            public void onError(int i, String str2) {
                C6047k.m3851a("TIM login failed. code: " + i + " errmsg: " + str2);
                if (IMHelper.f22094a != null) {
                    IMHelper.f22094a.mo3663a(false);
                }
            }

            @Override // com.tencent.imsdk.TIMCallBack
            public void onSuccess() {
                C6047k.m3851a("TIM login succ");
                TIMManager.getInstance().addMessageListener(ImNotifyManager.m3947a());
                if (IMHelper.f22094a != null) {
                    IMHelper.f22094a.mo3663a(true);
                }
                IMHelper.m4417a(ChatUserInfo.this.nickName, ChatUserInfo.this.headUrl);
            }
        });
    }

    /* renamed from: c */
    private static void m4410c(final ChatUserInfo chatUserInfo, final Context context) {
        TIMManager.getInstance().setUserConfig(new TIMUserConfig().setUserStatusListener(new TIMUserStatusListener() { // from class: com.wasai.apk.d.h.6
            @Override // com.tencent.imsdk.TIMUserStatusListener
            public void onForceOffline() {
                C6047k.m3851a("腾讯TIM onForceOffline");
                IMHelper.m4415b(context);
            }

            @Override // com.tencent.imsdk.TIMUserStatusListener
            public void onUserSigExpired() {
                C6047k.m3851a("腾讯TIM  onUserSigExpired");
                IMHelper.m4414b(chatUserInfo, context);
            }
        }).setConnectionListener(new TIMConnListener() { // from class: com.wasai.apk.d.h.5
            @Override // com.tencent.imsdk.TIMConnListener
            public void onConnected() {
                C6047k.m3851a("腾讯TIM  onConnected");
            }

            @Override // com.tencent.imsdk.TIMConnListener
            public void onDisconnected(int i, String str) {
                C6047k.m3851a("腾讯TIM onDisconnected");
                IMHelper.m4414b(ChatUserInfo.this, context);
            }

            @Override // com.tencent.imsdk.TIMConnListener
            public void onWifiNeedAuth(String str) {
                C6047k.m3851a("腾讯TIM  onWifiNeedAuth");
            }
        }).setGroupEventListener(new TIMGroupEventListener() { // from class: com.wasai.apk.d.h.4
            @Override // com.tencent.imsdk.TIMGroupEventListener
            public void onGroupTipsEvent(TIMGroupTipsElem tIMGroupTipsElem) {
                C6047k.m3851a("腾讯TIM  onGroupTipsEvent, type: " + tIMGroupTipsElem.getTipsType());
            }
        }).setRefreshListener(new TIMRefreshListener() { // from class: com.wasai.apk.d.h.3
            @Override // com.tencent.imsdk.TIMRefreshListener
            public void onRefresh() {
                C6047k.m3851a("腾讯TIM  onRefresh");
            }

            @Override // com.tencent.imsdk.TIMRefreshListener
            public void onRefreshConversation(List<TIMConversation> list) {
                C6047k.m3851a("腾讯TIM  onRefreshConversation, conversation size: " + list.size());
            }
        }));
    }

    /* renamed from: a */
    public static void m4417a(final String str, final String str2) {
        TIMFriendshipManager.getInstance().getSelfProfile(new TIMValueCallBack<TIMUserProfile>() { // from class: com.wasai.apk.d.h.7
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str3) {
                C6047k.m3851a("TIM获取信息失败: " + i + "  des: " + str3);
            }

            /* renamed from: a */
            public void onSuccess(TIMUserProfile tIMUserProfile) {
                if (tIMUserProfile != null) {
                    String nickName = tIMUserProfile.getNickName();
                    String faceUrl = tIMUserProfile.getFaceUrl();
                    if (!nickName.equals(str) || !faceUrl.equals(str2)) {
                        IMHelper.m4409c(str, str2);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m4409c(String str, String str2) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put(TIMUserProfile.TIM_PROFILE_TYPE_KEY_NICK, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(TIMUserProfile.TIM_PROFILE_TYPE_KEY_FACEURL, str2);
        }
        if (!hashMap.isEmpty()) {
            TIMFriendshipManager.getInstance().modifySelfProfile(hashMap, new TIMCallBack() { // from class: com.wasai.apk.d.h.8
                @Override // com.tencent.imsdk.TIMCallBack
                public void onError(int i, String str3) {
                    C6047k.m3851a("TIM修改资料  failed: " + i + " desc" + str3);
                }

                @Override // com.tencent.imsdk.TIMCallBack
                public void onSuccess() {
                    C6047k.m3851a("TIM修改资料 success");
                }
            });
        }
    }

    /* renamed from: a */
    public static void m4424a(int i, String str, final TIMValueCallBack<TIMMessage> tIMValueCallBack) {
        TIMConversation conversation;
        String valueOf = String.valueOf(i);
        TIMTextElem tIMTextElem = new TIMTextElem();
        tIMTextElem.setText(str);
        TIMMessage tIMMessage = new TIMMessage();
        if (tIMMessage.addElement(tIMTextElem) == 0 && (conversation = TIMManager.getInstance().getConversation(TIMConversationType.C2C, valueOf)) != null) {
            conversation.sendMessage(tIMMessage, new TIMValueCallBack<TIMMessage>() { // from class: com.wasai.apk.d.h.9
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str2) {
                    TIMValueCallBack tIMValueCallBack2 = TIMValueCallBack.this;
                    if (tIMValueCallBack2 != null) {
                        tIMValueCallBack2.onError(i2, str2);
                    }
                }

                /* renamed from: a */
                public void onSuccess(TIMMessage tIMMessage2) {
                    TIMValueCallBack tIMValueCallBack2 = TIMValueCallBack.this;
                    if (tIMValueCallBack2 != null) {
                        tIMValueCallBack2.onSuccess(tIMMessage2);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m4422a(Context context, String str, int i) {
        if (AppManager.m4489h().m4491f().t_id != i) {
            ChatInfo chatInfo = new ChatInfo();
            chatInfo.setType(TIMConversationType.C2C);
            chatInfo.setId(String.valueOf(i));
            chatInfo.setChatName(str);
            Intent intent = new Intent(context, ChatActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("chatInfo", chatInfo);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m4421a(Context context, String str, int i, boolean z) {
        if (AppManager.m4489h().m4491f().t_id != i) {
            ChatInfo chatInfo = new ChatInfo();
            chatInfo.setType(TIMConversationType.C2C);
            chatInfo.setId(String.valueOf(i));
            chatInfo.setChatName(str);
            Intent intent = new Intent(context, ChatActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("chatInfo", chatInfo);
            intent.putExtra("isKefu", z);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4415b(Context context) {
        AppManager.m4489h().m4501a(context.getString(R.string.login_other), true);
    }
}
