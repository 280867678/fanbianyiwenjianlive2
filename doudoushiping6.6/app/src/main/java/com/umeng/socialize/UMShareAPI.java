package com.umeng.socialize;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.net.dplus.C16402b;
import com.umeng.socialize.net.p430a.C16390c;
import com.umeng.socialize.p414a.C16277a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.p429g.C16337a;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16505d;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16509h;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class UMShareAPI {

    /* renamed from: a */
    private static UMShareAPI f50697a;

    /* renamed from: b */
    private C16277a f50698b;

    /* renamed from: c */
    private UMShareConfig f50699c = new UMShareConfig();

    /* renamed from: com.umeng.socialize.UMShareAPI$a */
    /* loaded from: classes5.dex */
    private static class C16274a extends C16302a.AbstractC16304b<Void> {

        /* renamed from: a */
        private Context f50716a;

        /* renamed from: b */
        private boolean f50717b;

        /* renamed from: c */
        private boolean f50718c;

        public C16274a(Context context) {
            this.f50717b = false;
            this.f50718c = false;
            this.f50716a = context;
            this.f50717b = C16506e.m22544a(C16505d.m22557b(context));
            this.f50718c = C16506e.m22545a();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void mo23287b() {
            C16504c.m22569e("----sdkversion:6.7.1---\n 如有任何错误，请开启debug模式:在设置各平台APPID的地方添加代码：Config.DEBUG = true\n所有编译问题或者设置问题，请参考文档：https://at.umeng.com/0fqeCy?cid=476");
            if (!this.f50717b) {
                C16505d.m22550e(this.f50716a);
            } else if (!this.f50718c) {
                return null;
            }
            C16402b.m22930a(C16502a.m22599a());
            C16390c.m22989a(this.f50716a, true);
            return null;
        }
    }

    private UMShareAPI(Context context) {
        C16502a.m22598a(context.getApplicationContext());
        this.f50698b = new C16277a(context.getApplicationContext());
        if (m23370a(context).equals(C16502a.m22597b())) {
            new C16274a(context.getApplicationContext()).m23285d();
        }
    }

    /* renamed from: a */
    private String m23370a(Context context) {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m23371a(Activity activity, SHARE_MEDIA share_media) {
        String checkFBByself;
        String str;
        boolean z = false;
        for (Method method : activity.getClass().getDeclaredMethods()) {
            if (method.getName().equals("onActivityResult")) {
                z = true;
            }
        }
        if (!z) {
            C16504c.m22565f("您的activity中没有重写onActivityResult方法", C16509h.f51831z);
        }
        if (share_media == SHARE_MEDIA.QQ) {
            String checkQQByself = UmengTool.checkQQByself(activity);
            if (checkQQByself.contains("没有")) {
                if (checkQQByself.contains("没有在AndroidManifest.xml中检测到")) {
                    str = C16509h.f51806a;
                } else if (checkQQByself.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    str = C16509h.f51817l;
                } else if (checkQQByself.contains("qq应用id")) {
                    str = C16509h.f51814i;
                } else if (checkQQByself.contains("qq的id配置")) {
                    str = C16509h.f51801H;
                } else {
                    UmengTool.showDialog(activity, checkQQByself);
                    return false;
                }
                UmengTool.showDialogWithURl(activity, checkQQByself, str);
                return false;
            }
            checkFBByself = UmengTool.checkQQByself(activity);
        } else if (share_media == SHARE_MEDIA.WEIXIN) {
            String checkWxBySelf = UmengTool.checkWxBySelf(activity);
            if (checkWxBySelf.contains("不正确")) {
                if (checkWxBySelf.contains("WXEntryActivity配置不正确")) {
                    UmengTool.showDialogWithURl(activity, checkWxBySelf, C16509h.f51795B);
                } else {
                    UmengTool.showDialog(activity, checkWxBySelf);
                }
                UmengTool.checkWx(activity);
                return false;
            }
            checkFBByself = UmengTool.checkWxBySelf(activity);
        } else if (share_media == SHARE_MEDIA.SINA) {
            if (UmengTool.checkSinaBySelf(activity).contains("不正确")) {
                UmengTool.checkSina(activity);
                return false;
            }
            checkFBByself = UmengTool.checkSinaBySelf(activity);
        } else if (share_media != SHARE_MEDIA.FACEBOOK) {
            if (share_media == SHARE_MEDIA.VKONTAKTE) {
                C16504c.m22575c(UmengTool.checkVKByself(activity));
            }
            if (share_media == SHARE_MEDIA.LINKEDIN) {
                C16504c.m22575c(UmengTool.checkLinkin(activity));
            }
            if (share_media == SHARE_MEDIA.KAKAO) {
                C16504c.m22575c(UmengTool.checkKakao(activity));
            }
            return true;
        } else if (UmengTool.checkFBByself(activity).contains("没有")) {
            UmengTool.checkFacebook(activity);
            return false;
        } else {
            checkFBByself = UmengTool.checkFBByself(activity);
        }
        C16504c.m22575c(checkFBByself);
        return true;
    }

    public static UMShareAPI get(Context context) {
        UMShareAPI uMShareAPI = f50697a;
        if (uMShareAPI == null || uMShareAPI.f50698b == null) {
            f50697a = new UMShareAPI(context);
        }
        f50697a.f50698b.m23349a(context);
        return f50697a;
    }

    public static void init(Context context, String str) {
        C16310c.f50900n = str;
        get(context);
    }

    public void deleteOauth(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (activity != null) {
            f50697a.f50698b.m23349a(activity);
            new C16302a.AbstractC16303a<Void>(activity) { // from class: com.umeng.socialize.UMShareAPI.2
                @Override // com.umeng.socialize.p418c.C16302a.AbstractC16304b
                /* renamed from: b */
                protected Object mo23287b() {
                    if (UMShareAPI.this.f50698b == null) {
                        return null;
                    }
                    UMShareAPI.this.f50698b.m23351a(activity, share_media, uMAuthListener);
                    return null;
                }
            }.m23285d();
            return;
        }
        C16504c.m22574c("UMerror", "deleteOauth activity is null");
    }

    public void doOauthVerify(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        C16337a.m23172b();
        f50697a.f50698b.m23349a(activity);
        if (Config.DEBUG && !m23371a(activity, share_media)) {
            return;
        }
        if (activity != null) {
            new C16302a.AbstractC16303a<Void>(activity) { // from class: com.umeng.socialize.UMShareAPI.1
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public Void mo23287b() {
                    if (UMShareAPI.this.f50698b == null) {
                        UMShareAPI.this.f50698b = new C16277a(activity);
                    }
                    UMShareAPI.this.f50698b.m23329c(activity, share_media, uMAuthListener);
                    return null;
                }
            }.m23285d();
        } else {
            C16504c.m22574c("UMerror", "doOauthVerify activity is null");
        }
    }

    public void doShare(Activity activity, final ShareAction shareAction, final UMShareListener uMShareListener) {
        C16337a.m23174a();
        final WeakReference weakReference = new WeakReference(activity);
        if (Config.DEBUG) {
            if (m23371a(activity, shareAction.getPlatform())) {
                C16509h.m22505a(shareAction.getPlatform());
            } else {
                return;
            }
        }
        if (weakReference.get() == null || ((Activity) weakReference.get()).isFinishing()) {
            C16504c.m22574c("UMerror", "Share activity is null");
            return;
        }
        f50697a.f50698b.m23349a(activity);
        new C16302a.AbstractC16303a<Void>((Context) weakReference.get()) { // from class: com.umeng.socialize.UMShareAPI.4
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public Void mo23287b() {
                if (weakReference.get() != null && !((Activity) weakReference.get()).isFinishing()) {
                    if (UMShareAPI.this.f50698b == null) {
                        UMShareAPI.this.f50698b = new C16277a((Context) weakReference.get());
                    }
                    UMShareAPI.this.f50698b.m23353a((Activity) weakReference.get(), shareAction, uMShareListener);
                }
                return null;
            }
        }.m23285d();
    }

    public void fetchAuthResultWithBundle(Activity activity, Bundle bundle, UMAuthListener uMAuthListener) {
        this.f50698b.m23354a(activity, bundle, uMAuthListener);
    }

    public UMSSOHandler getHandler(SHARE_MEDIA share_media) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            return aVar.m23343a(share_media);
        }
        return null;
    }

    public void getPlatformInfo(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (activity != null) {
            C16337a.m23172b();
            if (Config.DEBUG) {
                if (m23371a(activity, share_media)) {
                    C16509h.m22504b(share_media);
                } else {
                    return;
                }
            }
            f50697a.f50698b.m23349a(activity);
            new C16302a.AbstractC16303a<Void>(activity) { // from class: com.umeng.socialize.UMShareAPI.3
                @Override // com.umeng.socialize.p418c.C16302a.AbstractC16304b
                /* renamed from: b */
                protected Object mo23287b() {
                    if (UMShareAPI.this.f50698b == null) {
                        return null;
                    }
                    UMShareAPI.this.f50698b.m23335b(activity, share_media, uMAuthListener);
                    return null;
                }
            }.m23285d();
            return;
        }
        C16504c.m22574c("UMerror", "getPlatformInfo activity argument is null");
    }

    public String getversion(Activity activity, SHARE_MEDIA share_media) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            return aVar.m23330c(activity, share_media);
        }
        this.f50698b = new C16277a(activity);
        return this.f50698b.m23330c(activity, share_media);
    }

    public boolean isAuthorize(Activity activity, SHARE_MEDIA share_media) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            return aVar.m23326d(activity, share_media);
        }
        this.f50698b = new C16277a(activity);
        return this.f50698b.m23326d(activity, share_media);
    }

    public boolean isInstall(Activity activity, SHARE_MEDIA share_media) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            return aVar.m23352a(activity, share_media);
        }
        this.f50698b = new C16277a(activity);
        return this.f50698b.m23352a(activity, share_media);
    }

    public boolean isSupport(Activity activity, SHARE_MEDIA share_media) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            return aVar.m23336b(activity, share_media);
        }
        this.f50698b = new C16277a(activity);
        return this.f50698b.m23336b(activity, share_media);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        C16277a aVar = this.f50698b;
        if (aVar != null) {
            aVar.m23359a(i, i2, intent);
        } else {
            C16504c.m22571d("auth fail", "router=null");
        }
        C16504c.m22575c("onActivityResult =" + i + "  resultCode=" + i2);
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.f50698b.m23348a(bundle);
    }

    public void release() {
        this.f50698b.m23361a();
    }

    public void setShareConfig(UMShareConfig uMShareConfig) {
        this.f50698b.m23346a(uMShareConfig);
    }
}
