package com.wasai.apk.p435im;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.support.p025v4.app.NotificationCompat;
import android.support.p025v4.app.NotificationManagerCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.p237e.p238a.SimpleTarget;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.p168a.p169a.JSON;
import com.tencent.imsdk.TIMConversationType;
import com.tencent.imsdk.TIMCustomElem;
import com.tencent.imsdk.TIMElem;
import com.tencent.imsdk.TIMElemType;
import com.tencent.imsdk.TIMFriendshipManager;
import com.tencent.imsdk.TIMMessage;
import com.tencent.imsdk.TIMMessageListener;
import com.tencent.imsdk.TIMTextElem;
import com.tencent.imsdk.TIMUserProfile;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.qcloud.tim.uikit.modules.chat.base.ChatInfo;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p429d.ActivityRegister;
import com.wasai.apk.p431f.OnCommonListener;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.wasai.apk.im.c */
/* loaded from: classes2.dex */
public class ImNotifyManager implements TIMMessageListener, OnCommonListener<Boolean> {

    /* renamed from: a */
    private static ImNotifyManager f23024a;

    /* renamed from: b */
    private boolean f23025b;

    /* renamed from: c */
    private NotificationManager f23026c;

    /* renamed from: d */
    private final SparseArray f23027d = new SparseArray();

    /* renamed from: f */
    private final String f23029f = "IM消息";

    /* renamed from: e */
    private final String f23028e = AppManager.m4489h().getPackageName() + ".im";

    private ImNotifyManager() {
        m3933d();
    }

    /* renamed from: a */
    public static ImNotifyManager m3947a() {
        if (f23024a == null) {
            f23024a = new ImNotifyManager();
        }
        return f23024a;
    }

    /* renamed from: a */
    public final void m3939a(boolean z) {
        this.f23025b = z;
        if (!z) {
            m3938b();
        }
    }

    @Override // com.tencent.imsdk.TIMMessageListener
    public boolean onNewMessages(List<TIMMessage> list) {
        if (!this.f23025b || list == null || list.size() <= 0) {
            return false;
        }
        for (TIMMessage tIMMessage : list) {
            m3937b(tIMMessage);
        }
        return false;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo3663a(Boolean bool) {
        m3939a(bool.booleanValue());
    }

    /* renamed from: d */
    private void m3933d() {
        if (this.f23026c == null) {
            this.f23026c = (NotificationManager) AppManager.m4489h().getSystemService("notification");
            ActivityRegister.m4468a().m4467a(this);
        }
    }

    /* renamed from: a */
    private void m3940a(String str, final OnCommonListener<Bitmap> aVar) {
        TIMFriendshipManager.getInstance().getUsersProfile(Arrays.asList(str), false, new TIMValueCallBack<List<TIMUserProfile>>() { // from class: com.wasai.apk.im.c.1
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str2) {
                aVar.mo3663a(null);
            }

            /* renamed from: a */
            public void onSuccess(List<TIMUserProfile> list) {
                if (list != null && list.size() > 0) {
                    String faceUrl = list.get(0).getFaceUrl();
                    if (TextUtils.isEmpty(faceUrl)) {
                        aVar.mo3663a(null);
                    } else {
                        Glide.m11470b(AppManager.m4489h()).m11127f().m11154a(faceUrl).m11166a((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.wasai.apk.im.c.1.1
                            @Override // com.bumptech.glide.p237e.p238a.Target
                            /* renamed from: a */
                            public /* bridge */ /* synthetic */ void mo3930a(Object obj, AbstractC2705d dVar) {
                                m3931a((Bitmap) obj, (AbstractC2705d<? super Bitmap>) dVar);
                            }

                            /* renamed from: a */
                            public void m3931a(Bitmap bitmap, AbstractC2705d<? super Bitmap> dVar) {
                                aVar.mo3663a(bitmap);
                            }

                            @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
                            /* renamed from: c */
                            public void mo3929c(Drawable drawable) {
                                aVar.mo3663a(null);
                            }
                        });
                    }
                }
            }
        });
    }

    /* renamed from: b */
    private void m3937b(final TIMMessage tIMMessage) {
        int i = AppManager.m4489h().m4491f().t_id;
        if (i != 0 && !String.valueOf(i).equals(tIMMessage.getSender())) {
            m3933d();
            synchronized (this.f23027d) {
                final int i2 = 101;
                try {
                    i2 = Integer.parseInt(tIMMessage.getSender());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f23027d.put(i2, null);
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f23026c.createNotificationChannel(new NotificationChannel(this.f23028e, this.f23029f, 4));
                }
                m3940a(tIMMessage.getSender(), new OnCommonListener<Bitmap>() { // from class: com.wasai.apk.im.c.2
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo3663a(Bitmap bitmap) {
                        NotificationCompat.C0298b b = new NotificationCompat.C0298b(AppManager.m4489h()).m24510a((CharSequence) tIMMessage.getSenderNickname()).m24504b(ImNotifyManager.m3944a(tIMMessage)).m24512a(ImNotifyManager.this.m3934c(tIMMessage)).m24509a(ImNotifyManager.this.f23028e).m24508a(true).m24503c(AppManager.m4489h().getApplicationInfo().name).m24506b(1);
                        if (bitmap == null) {
                            bitmap = BitmapFactory.decodeResource(AppManager.m4489h().getResources(), R.drawable.default_head_img);
                        }
                        ImNotifyManager.this.f23026c.notify(i2, b.m24511a(bitmap).m24514a(R.drawable.detail_text).m24507b());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public PendingIntent m3934c(TIMMessage tIMMessage) {
        if (AppManager.m4489h().m4491f().t_id == 0) {
            this.f23026c.cancelAll();
            return null;
        }
        ChatInfo chatInfo = new ChatInfo();
        chatInfo.setType(TIMConversationType.C2C);
        chatInfo.setId(tIMMessage.getSender());
        chatInfo.setChatName(tIMMessage.getSenderNickname());
        Intent intent = new Intent(AppManager.m4489h(), ChatActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("chatInfo", chatInfo);
        return PendingIntent.getActivity(AppManager.m4489h(), 0, intent, 134217728);
    }

    /* renamed from: b */
    public final void m3938b() {
        m3933d();
        synchronized (this.f23027d) {
            for (int i = 0; i < this.f23027d.size(); i++) {
                this.f23026c.cancel(this.f23027d.keyAt(i));
            }
            this.f23027d.clear();
        }
    }

    /* renamed from: a */
    public static String m3944a(TIMMessage tIMMessage) {
        if (tIMMessage == null || tIMMessage.getElementCount() <= 0) {
            return "";
        }
        TIMElem element = tIMMessage.getElement(0);
        if (element.getType() == TIMElemType.Text) {
            return ((TIMTextElem) element).getText();
        }
        if (element.getType() == TIMElemType.Custom) {
            return m3945a((TIMCustomElem) element);
        }
        return element.getType() == TIMElemType.Image ? "[图片]" : element.getType() == TIMElemType.Sound ? "[语音]" : element.getType() == TIMElemType.Video ? "[视频]" : element.getType() == TIMElemType.File ? "[文件]" : "";
    }

    /* renamed from: a */
    private static String m3945a(TIMCustomElem tIMCustomElem) {
        try {
            ImCustomMessage imCustomMessage = (ImCustomMessage) JSON.m17440a(new String(tIMCustomElem.getData()).replace("serverSend&&", "{"), ImCustomMessage.class);
            return imCustomMessage != null ? imCustomMessage.getImType() : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public final void m3946a(Activity activity, OnCommonListener<String> aVar) {
        boolean a = NotificationManagerCompat.m24849a(activity).m24850a();
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = this.f23026c.getNotificationChannel(this.f23028e);
            if (notificationChannel == null) {
                this.f23026c.createNotificationChannel(new NotificationChannel(this.f23028e, this.f23029f, 4));
                notificationChannel = this.f23026c.getNotificationChannel(this.f23028e);
            }
            if (notificationChannel.getImportance() == 0) {
                z = false;
            }
        }
        if (aVar != null) {
            String str = null;
            if (!a) {
                str = "打开通知，及时接收消息";
            } else if (!z) {
                str = "打开" + this.f23029f + "通知，及时接收消息";
            }
            aVar.mo3663a(str);
        }
    }

    /* renamed from: c */
    public final void m3935c() {
        AppManager h = AppManager.m4489h();
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", h.getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", h.getPackageName());
            intent.putExtra("app_uid", h.getApplicationInfo().uid);
        } else {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("package:" + h.getPackageName()));
        }
        intent.addFlags(268435456);
        h.startActivity(intent);
    }
}
