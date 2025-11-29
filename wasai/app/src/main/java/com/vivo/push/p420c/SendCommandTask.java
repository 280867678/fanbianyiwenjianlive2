package com.vivo.push.p420c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p418a.CommandBridge;
import com.vivo.push.p419b.BaseAppCommand;
import com.vivo.push.p419b.ConnectConfigUpdateCommand;
import com.vivo.push.p419b.PushModeCommand;
import com.vivo.push.p421d.ClientConfigManagerImpl;
import com.vivo.push.p423f.PushPackageInfo;
import com.vivo.push.p424g.BaseSharePreference;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.OperateUtil;
import com.vivo.push.p424g.PushPackageUtils;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.vivo.push.c.h */
/* loaded from: classes2.dex */
public final class SendCommandTask extends PushClientTask {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SendCommandTask(PushCommand mVar) {
        super(mVar);
    }

    @Override // com.vivo.push.PushClientTask
    /* renamed from: a */
    protected final void mo5073a(PushCommand mVar) {
        if (this.f19297b == null) {
            C4598s.m5122d("SendCommandTask", "SendCommandTask " + mVar + " ; mContext is Null");
        } else if (mVar == null) {
            C4598s.m5122d("SendCommandTask", "SendCommandTask pushCommand is Null");
        } else {
            PushPackageInfo a = PushPackageUtils.m5116a(this.f19297b);
            int h = mVar.m5061h();
            if (h != 0) {
                if (h == 2009) {
                    C4598s.m5129a(ClientConfigManagerImpl.m5316a(this.f19297b).m5312e());
                    if (C4598s.m5135a()) {
                        PushClientManager.m5098a().m5080g();
                        BaseSharePreference gVar = new BaseSharePreference();
                        gVar.m5183a(this.f19297b, "com.vivo.push_preferences.hybridapptoken_v1");
                        gVar.m5184a();
                        BaseSharePreference gVar2 = new BaseSharePreference();
                        gVar2.m5183a(this.f19297b, "com.vivo.push_preferences.appconfig_v1");
                        gVar2.m5184a();
                        if (!PushClientManager.m5098a().m5087c()) {
                            ClientConfigManagerImpl.m5316a(this.f19297b).m5315b();
                        }
                    }
                } else if (h != 2011) {
                    switch (h) {
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                            if (a == null || a.m5228c()) {
                                PushClientManager.m5098a().m5093a(((BaseAppCommand) mVar).m5394i_(), 1005);
                                break;
                            } else {
                                BaseAppCommand aVar = (BaseAppCommand) mVar;
                                int a2 = OperateUtil.m5117a(aVar);
                                if (a2 != 0) {
                                    PushClientManager.m5098a().m5093a(aVar.m5394i_(), a2);
                                    return;
                                }
                            }
                            break;
                    }
                } else {
                    C4598s.m5129a(ClientConfigManagerImpl.m5316a(this.f19297b).m5317a(((PushModeCommand) mVar).m5366a()));
                }
            } else if (PushClientManager.m5098a().m5087c()) {
                Context context = this.f19297b;
                Intent intent = new Intent();
                intent.setPackage(context.getPackageName());
                intent.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
                List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
                if (queryIntentServices == null || queryIntentServices.size() <= 0) {
                    C4598s.m5122d("ModuleUtil", "disableDeprecatedService is null");
                } else {
                    PackageManager packageManager = context.getPackageManager();
                    ComponentName componentName = new ComponentName(context, queryIntentServices.get(0).serviceInfo.name);
                    if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                        packageManager.setComponentEnabledSetting(componentName, 2, 1);
                    }
                }
                Context context2 = this.f19297b;
                Intent intent2 = new Intent();
                intent2.setPackage(context2.getPackageName());
                intent2.setClassName(context2.getPackageName(), "com.vivo.push.sdk.service.LinkProxyActivity");
                List<ResolveInfo> queryIntentActivities = context2.getPackageManager().queryIntentActivities(intent2, 128);
                if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
                    C4598s.m5122d("ModuleUtil", "disableDeprecatedActivity is null");
                } else {
                    PackageManager packageManager2 = context2.getPackageManager();
                    ComponentName componentName2 = new ComponentName(context2, queryIntentActivities.get(0).activityInfo.name);
                    if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                        packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                    }
                }
            }
            if (a == null) {
                C4598s.m5122d("SendCommandTask", "SendCommandTask " + mVar + " ; pushPkgInfo is Null");
                return;
            }
            String a3 = a.m5235a();
            if (a.m5228c()) {
                PushClientManager.m5098a().m5093a(((BaseAppCommand) mVar).m5394i_(), 1004);
                mVar = new ConnectConfigUpdateCommand();
                C4598s.m5122d("SendCommandTask", "SendCommandTask " + mVar + " ; pkgName is InBlackList ");
            }
            CommandBridge.m5397a(this.f19297b, a3, mVar);
        }
    }
}
