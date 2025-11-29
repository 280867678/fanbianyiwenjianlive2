package com.one.cucumber.receiver;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3669c;
import com.one.cucumber.entity.GridItem;
import com.one.cucumber.entity.PushEntity;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.classify.ClassifyActivity;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.xiaomi.mipush.sdk.C16770w;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import p026c.p027a.C1002b;

/* loaded from: classes4.dex */
public class XMPushReceiver extends PushMessageReceiver {

    /* renamed from: a */
    private static final String f30775a = "XMPushReceiver";

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /* renamed from: a */
    public void mo21885a(Context context, MiPushMessage miPushMessage) {
        C1002b.m70391a(f30775a).mo70355b("onReceivePassThroughMessage: %s", miPushMessage.toString());
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /* renamed from: b */
    public void mo21882b(Context context, MiPushMessage miPushMessage) {
        C1002b.m70391a(f30775a).mo70355b("onNotificationMessageClicked: %s", miPushMessage.toString());
        if (C3669c.m58764d()) {
            PushEntity pushEntity = new PushEntity(miPushMessage);
            if (pushEntity.getClassify() != null) {
                GridItem gridItem = new GridItem();
                gridItem.setClassId(Integer.parseInt(pushEntity.getClassify()));
                gridItem.setFilter(0);
                ClassifyActivity.m40173a(context, gridItem);
            } else if (pushEntity.getMovie() != null) {
                try {
                    VideoPlayActivity.m37182a(context, Integer.parseInt(pushEntity.getMovie()));
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            } else if (!TextUtils.isEmpty(pushEntity.getNavigation()) && !TextUtils.isEmpty(pushEntity.getCls())) {
                NavActivity.m40359a(context, Integer.parseInt(pushEntity.getNavigation()), Integer.parseInt(pushEntity.getCls()), pushEntity.getName());
            }
        } else {
            Intent intent = new Intent(context, MainActivity.class);
            intent.putExtra(C16770w.f52692j, miPushMessage);
            intent.setFlags(335544320);
            context.startActivity(intent);
        }
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /* renamed from: c */
    public void mo21881c(Context context, MiPushMessage miPushMessage) {
        C1002b.m70391a(f30775a).mo70355b("onNotificationMessageArrived: %s", miPushMessage.toString());
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /* renamed from: a */
    public void mo21886a(Context context, MiPushCommandMessage miPushCommandMessage) {
        C1002b.m70391a(f30775a).mo70355b("onCommandResult: %s", miPushCommandMessage.toString());
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    /* renamed from: b */
    public void mo21883b(Context context, MiPushCommandMessage miPushCommandMessage) {
        C1002b.m70391a(f30775a).mo70355b("onReceiveRegisterResult: %s", miPushCommandMessage.toString());
    }
}
