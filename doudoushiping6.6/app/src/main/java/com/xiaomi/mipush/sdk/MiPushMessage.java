package com.xiaomi.mipush.sdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MiPushMessage implements PushMessageHandler.AbstractC16689a {
    public static final int MESSAGE_TYPE_ACCOUNT = 3;
    public static final int MESSAGE_TYPE_ALIAS = 1;
    public static final int MESSAGE_TYPE_REG = 0;
    public static final int MESSAGE_TYPE_TOPIC = 2;

    /* renamed from: a */
    private static final String f52455a = "messageId";

    /* renamed from: b */
    private static final String f52456b = "messageType";

    /* renamed from: c */
    private static final String f52457c = "content";

    /* renamed from: d */
    private static final String f52458d = "alias";

    /* renamed from: e */
    private static final String f52459e = "topic";

    /* renamed from: f */
    private static final String f52460f = "user_account";

    /* renamed from: g */
    private static final String f52461g = "passThrough";

    /* renamed from: h */
    private static final String f52462h = "notifyType";

    /* renamed from: i */
    private static final String f52463i = "notifyId";

    /* renamed from: j */
    private static final String f52464j = "isNotified";

    /* renamed from: k */
    private static final String f52465k = "description";

    /* renamed from: l */
    private static final String f52466l = "title";

    /* renamed from: m */
    private static final String f52467m = "category";

    /* renamed from: n */
    private static final String f52468n = "extra";
    private static final long serialVersionUID = 1;
    private String alias;
    private String category;
    private String content;
    private String description;
    private boolean isNotified;
    private String messageId;
    private int messageType;
    private int notifyId;
    private int notifyType;
    private int passThrough;
    private String title;
    private String topic;
    private String userAccount;
    private boolean arrived = false;
    private HashMap<String, String> extra = new HashMap<>();

    public static MiPushMessage fromBundle(Bundle bundle) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.messageId = bundle.getString(f52455a);
        miPushMessage.messageType = bundle.getInt("messageType");
        miPushMessage.passThrough = bundle.getInt(f52461g);
        miPushMessage.alias = bundle.getString(f52458d);
        miPushMessage.userAccount = bundle.getString(f52460f);
        miPushMessage.topic = bundle.getString(f52459e);
        miPushMessage.content = bundle.getString("content");
        miPushMessage.description = bundle.getString(f52465k);
        miPushMessage.title = bundle.getString("title");
        miPushMessage.isNotified = bundle.getBoolean(f52464j);
        miPushMessage.notifyId = bundle.getInt(f52463i);
        miPushMessage.notifyType = bundle.getInt(f52462h);
        miPushMessage.category = bundle.getString(f52467m);
        miPushMessage.extra = (HashMap) bundle.getSerializable(f52468n);
        return miPushMessage;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getCategory() {
        return this.category;
    }

    public String getContent() {
        return this.content;
    }

    public String getDescription() {
        return this.description;
    }

    public Map<String, String> getExtra() {
        return this.extra;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public int getNotifyId() {
        return this.notifyId;
    }

    public int getNotifyType() {
        return this.notifyType;
    }

    public int getPassThrough() {
        return this.passThrough;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTopic() {
        return this.topic;
    }

    public String getUserAccount() {
        return this.userAccount;
    }

    public boolean isArrivedMessage() {
        return this.arrived;
    }

    public boolean isNotified() {
        return this.isNotified;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setArrivedMessage(boolean z) {
        this.arrived = z;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setExtra(Map<String, String> map) {
        this.extra.clear();
        if (map != null) {
            this.extra.putAll(map);
        }
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public void setNotified(boolean z) {
        this.isNotified = z;
    }

    public void setNotifyId(int i) {
        this.notifyId = i;
    }

    public void setNotifyType(int i) {
        this.notifyType = i;
    }

    public void setPassThrough(int i) {
        this.passThrough = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public void setUserAccount(String str) {
        this.userAccount = str;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(f52455a, this.messageId);
        bundle.putInt(f52461g, this.passThrough);
        bundle.putInt("messageType", this.messageType);
        if (!TextUtils.isEmpty(this.alias)) {
            bundle.putString(f52458d, this.alias);
        }
        if (!TextUtils.isEmpty(this.userAccount)) {
            bundle.putString(f52460f, this.userAccount);
        }
        if (!TextUtils.isEmpty(this.topic)) {
            bundle.putString(f52459e, this.topic);
        }
        bundle.putString("content", this.content);
        if (!TextUtils.isEmpty(this.description)) {
            bundle.putString(f52465k, this.description);
        }
        if (!TextUtils.isEmpty(this.title)) {
            bundle.putString("title", this.title);
        }
        bundle.putBoolean(f52464j, this.isNotified);
        bundle.putInt(f52463i, this.notifyId);
        bundle.putInt(f52462h, this.notifyType);
        if (!TextUtils.isEmpty(this.category)) {
            bundle.putString(f52467m, this.category);
        }
        HashMap<String, String> hashMap = this.extra;
        if (hashMap != null) {
            bundle.putSerializable(f52468n, hashMap);
        }
        return bundle;
    }

    public String toString() {
        return "messageId={" + this.messageId + "},passThrough={" + this.passThrough + "},alias={" + this.alias + "},topic={" + this.topic + "},userAccount={" + this.userAccount + "},content={" + this.content + "},description={" + this.description + "},title={" + this.title + "},isNotified={" + this.isNotified + "},notifyId={" + this.notifyId + "},notifyType={" + this.notifyType + "}, category={" + this.category + "}, extra={" + this.extra + C2794j.f5766d;
    }
}
