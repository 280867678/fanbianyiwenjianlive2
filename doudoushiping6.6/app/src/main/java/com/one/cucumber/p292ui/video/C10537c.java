package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.blankj.utilcode.util.C3607a;
import com.blankj.utilcode.util.C3652az;
import com.blankj.utilcode.util.C3702s;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.agent.agencyPayment.AgentOrderList;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.constants.C8917j;
import com.one.cucumber.constants.ShareVideoType;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.DownloadMove;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.p284b.C8942a;
import com.one.cucumber.p282e.p284b.C8943b;
import com.one.cucumber.p282e.p284b.C8944c;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10714r;
import com.one.cucumber.widget.C11117u;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.shareboard.C16455b;
import com.umeng.socialize.shareboard.C16458d;
import com.umeng.socialize.utils.ShareBoardlistener;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhihu.matisse.p451a.C17380d;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;

/* renamed from: com.one.cucumber.ui.video.c */
/* loaded from: classes3.dex */
public class C10537c {

    /* renamed from: a */
    public static final int f35801a = 1;

    /* renamed from: b */
    public static final int f35802b = 2;

    /* renamed from: c */
    private static long f35803c;

    /* renamed from: d */
    private static ShareAction f35804d;

    /* renamed from: a */
    public static void m36889a(int i, ResponseObserver responseObserver) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29107C);
        cucumberParams.addParameter("movId", Integer.valueOf(i));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(responseObserver, 3));
    }

    /* renamed from: a */
    public static void m36883a(Context context, int i, ResponseObserver responseObserver, int i2, String str, String str2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29109E);
        cucumberParams.addParameter("playResult", Integer.valueOf(i2));
        cucumberParams.addParameter("browId", Integer.valueOf(i));
        cucumberParams.addParameter("movUrl", str2);
        cucumberParams.addParameter("movId", str);
        cucumberParams.addParameter("netInfo", Integer.valueOf(NetUtils.getNetworkState(context)));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(responseObserver, 96));
    }

    /* renamed from: a */
    public static void m36888a(int i, ResponseObserver responseObserver, int i2) {
        m36887a(i, "", responseObserver, i2);
    }

    /* renamed from: a */
    public static void m36887a(int i, String str, ResponseObserver responseObserver, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29108D);
        cucumberParams.addParameter("movId", Integer.valueOf(i));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(responseObserver, i2, new TypeToken<ArrayList<DownloadMove>>() { // from class: com.one.cucumber.ui.video.c.1
        }.getType()));
    }

    /* renamed from: a */
    public static void m36882a(Context context, int i, String str, String str2, int i2) {
        m36881a(context, i, str, str2, i2, ShareVideoType.OTHER);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m36881a(android.content.Context r14, int r15, java.lang.String r16, java.lang.String r17, int r18, com.one.cucumber.constants.ShareVideoType r19) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.video.C10537c.m36881a(android.content.Context, int, java.lang.String, java.lang.String, int, com.one.cucumber.constants.ShareVideoType):void");
    }

    /* renamed from: a */
    public static void m36871a(Context context, boolean z, Bitmap bitmap, ShareVideoType shareVideoType) {
        String str;
        String str2;
        if (System.currentTimeMillis() - f35803c < 1000) {
            f35803c = System.currentTimeMillis();
            return;
        }
        f35803c = System.currentTimeMillis();
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        String f = C10633an.m36595a().m36566f(C8911g.f29041ab);
        if (C17380d.m18554a((CharSequence) f)) {
            C10650ay.m36467a("未获取到文本，请重启应用后再试");
            return;
        }
        String str3 = C8915i.f29237c;
        String a = C8915i.m41417a(1007);
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l != null) {
            str3 = l.getPkg();
            str = l.getMyInviteCode();
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(C10633an.m36595a().m36566f(C8911g.f29030aM))) {
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(C10633an.m36595a().m36566f(C8911g.f29042ac));
            sb.append("?t=");
            sb.append(C10680c.m36274o(str + "||" + str3));
            str2 = sb.toString();
        } else {
            str2 = C10633an.m36595a().m36566f(C8911g.f29030aM);
        }
        C10624ag.m36660a("TCT", "替换前的分享文案，QR=" + f);
        C10624ag.m36660a("TCT", "分享按钮的文案，replace=" + str2);
        String replace = f.replace("${shareUri}$", str2);
        C10624ag.m36660a("TCT", "分享按钮的文案，shareDomin=" + a + "，PreferencesUtil.getInstance().getString(PreferencesConstant.SHARE_URI_RESULT)=" + C10633an.m36595a().m36566f(C8911g.f29030aM));
        clipboardManager.setText(replace);
        Activity activity = (Activity) context;
        m36885a(activity, new C10551a(activity), z, replace, bitmap, shareVideoType, -1);
        ShareAction shareAction = f35804d;
        if (shareAction != null) {
            shareAction.close();
            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.c.7
                @Override // java.lang.Runnable
                public void run() {
                    C16455b bVar = new C16455b();
                    bVar.m22745f(C16455b.f51568d);
                    C8932e.m41311a("视频详情", C9025c.C9044an.f29826f, C9025c.C9044an.f29826f);
                    C10624ag.m36660a("TCTT", "SHARE_SHOW_NUMBER");
                    C10537c.f35804d.open(bVar);
                }
            }, 700L);
        }
    }

    /* renamed from: a */
    public static void m36876a(Context context, VideoDetail videoDetail) {
        m36875a(context, videoDetail, ShareVideoType.HOT_VIDEO);
    }

    /* renamed from: a */
    public static void m36878a(Context context, CommunityBean communityBean) {
        m36877a(context, communityBean, ShareVideoType.HOT_VIDEO);
    }

    /* renamed from: a */
    public static void m36874a(Context context, VideoRemainPlayCntBean videoRemainPlayCntBean) {
        m36873a(context, videoRemainPlayCntBean, ShareVideoType.HOT_VIDEO);
    }

    /* renamed from: b */
    public static void m36865b(Context context, VideoDetail videoDetail) {
        m36875a(context, videoDetail, ShareVideoType.LIMIT_VIDEO);
    }

    /* renamed from: b */
    public static void m36866b(Context context, CommunityBean communityBean) {
        m36877a(context, communityBean, ShareVideoType.LIMIT_VIDEO);
    }

    /* renamed from: b */
    public static void m36864b(Context context, VideoRemainPlayCntBean videoRemainPlayCntBean) {
        m36873a(context, videoRemainPlayCntBean, ShareVideoType.LIMIT_VIDEO);
    }

    /* renamed from: c */
    public static void m36860c(Context context, VideoDetail videoDetail) {
        m36875a(context, videoDetail, ShareVideoType.FREE_VIDEO);
    }

    /* renamed from: c */
    public static void m36861c(Context context, CommunityBean communityBean) {
        m36877a(context, communityBean, ShareVideoType.FREE_VIDEO);
    }

    /* renamed from: c */
    public static void m36859c(Context context, VideoRemainPlayCntBean videoRemainPlayCntBean) {
        m36873a(context, videoRemainPlayCntBean, ShareVideoType.FREE_VIDEO);
    }

    /* renamed from: a */
    public static void m36884a(Context context) {
        m36871a(context, false, (Bitmap) null, ShareVideoType.OTHER);
    }

    /* renamed from: a */
    private static void m36877a(Context context, CommunityBean communityBean, ShareVideoType shareVideoType) {
        m36881a(context, communityBean.getId(), communityBean.getMovName(), communityBean.getAddress().getShareUrl(), 1, shareVideoType);
    }

    /* renamed from: a */
    private static void m36875a(Context context, VideoDetail videoDetail, ShareVideoType shareVideoType) {
        m36881a(context, videoDetail.getId(), videoDetail.getMovName(), videoDetail.getAddress().getShareUrl(), 1, shareVideoType);
    }

    /* renamed from: a */
    private static void m36873a(Context context, VideoRemainPlayCntBean videoRemainPlayCntBean, ShareVideoType shareVideoType) {
        m36881a(context, videoRemainPlayCntBean.getMovId(), videoRemainPlayCntBean.getMovName(), videoRemainPlayCntBean.getPlayUrl(), 2, shareVideoType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.video.c$a */
    /* loaded from: classes4.dex */
    public static class C10551a implements UMShareListener {

        /* renamed from: a */
        private WeakReference<Activity> f35819a;

        private C10551a(Activity activity) {
            this.f35819a = new WeakReference<>(activity);
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onStart(SHARE_MEDIA share_media) {
            C10624ag.m36660a("TCTT", "showUMShare,onStart1");
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onResult(SHARE_MEDIA share_media) {
            C10624ag.m36660a("TCTT", "showUMShare,platform1");
            if (share_media.name().equals("WEIXIN_FAVORITE")) {
                Toast.makeText(this.f35819a.get(), share_media + " 收藏成功啦", 0).show();
            } else if (share_media != SHARE_MEDIA.MORE && share_media != SHARE_MEDIA.SMS && share_media != SHARE_MEDIA.EMAIL && share_media != SHARE_MEDIA.FLICKR && share_media != SHARE_MEDIA.FOURSQUARE && share_media != SHARE_MEDIA.TUMBLR && share_media != SHARE_MEDIA.POCKET && share_media != SHARE_MEDIA.PINTEREST && share_media != SHARE_MEDIA.INSTAGRAM && share_media != SHARE_MEDIA.GOOGLEPLUS && share_media != SHARE_MEDIA.YNOTE && share_media != SHARE_MEDIA.EVERNOTE) {
                C10537c.m36890a(5);
                C10624ag.m36660a("TADDD", share_media + " 分享成功啦");
                Toast.makeText(this.f35819a.get(), share_media + " 分享成功啦", 0).show();
            }
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onError(SHARE_MEDIA share_media, Throwable th) {
            C10624ag.m36660a("TCTT", "showUMShare,onError1");
            if (share_media != SHARE_MEDIA.MORE && share_media != SHARE_MEDIA.SMS && share_media != SHARE_MEDIA.EMAIL && share_media != SHARE_MEDIA.FLICKR && share_media != SHARE_MEDIA.FOURSQUARE && share_media != SHARE_MEDIA.TUMBLR && share_media != SHARE_MEDIA.POCKET && share_media != SHARE_MEDIA.PINTEREST && share_media != SHARE_MEDIA.INSTAGRAM && share_media != SHARE_MEDIA.GOOGLEPLUS && share_media != SHARE_MEDIA.YNOTE && share_media != SHARE_MEDIA.EVERNOTE) {
                Toast.makeText(this.f35819a.get(), share_media + " 分享失败啦", 0).show();
                if (th != null) {
                    C10624ag.m36657b("throw", "throw:" + th.getMessage());
                }
            }
        }

        @Override // com.umeng.socialize.UMShareListener
        public void onCancel(SHARE_MEDIA share_media) {
            C10624ag.m36660a("TCTT", "showUMShare,onCancel1");
            Toast.makeText(this.f35819a.get(), share_media + " 分享取消了", 0).show();
        }
    }

    /* renamed from: a */
    public static ShareAction m36885a(final Activity activity, UMShareListener uMShareListener, boolean z, final String str, Bitmap bitmap, final ShareVideoType shareVideoType, final int i) {
        if (C10633an.m36595a().m36577b(C8911g.f29027aJ) == 1) {
            if (!z || bitmap == null) {
                new ShareAction(activity).withText(str).setCallback(new UMShareListener() { // from class: com.one.cucumber.ui.video.c.11
                    @Override // com.umeng.socialize.UMShareListener
                    public void onStart(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,withText,onStart");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onResult(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,withText,onResult");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onError(SHARE_MEDIA share_media, Throwable th) {
                        C10624ag.m36660a("TCTT", "showUMShare,withText,onError");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onCancel(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,withText,onCancel");
                    }
                }).setShareboardclickCallback(new ShareBoardlistener() { // from class: com.one.cucumber.ui.video.c.10
                    @Override // com.umeng.socialize.utils.ShareBoardlistener
                    /* renamed from: a */
                    public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "setShareboardclickCallback,showUMShare,UMImage,share_media=" + share_media.toString());
                    }
                }).setPlatform(SHARE_MEDIA.MORE).setCallback(uMShareListener).share();
            } else {
                new ShareAction(activity).withMedia(new UMImage(activity, bitmap)).setCallback(new UMShareListener() { // from class: com.one.cucumber.ui.video.c.9
                    @Override // com.umeng.socialize.UMShareListener
                    public void onStart(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,UMImage,onStart");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onResult(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,UMImage,onResult");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onError(SHARE_MEDIA share_media, Throwable th) {
                        C10624ag.m36660a("TCTT", "showUMShare,UMImage,onError");
                    }

                    @Override // com.umeng.socialize.UMShareListener
                    public void onCancel(SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "showUMShare,UMImage,onCancel");
                    }
                }).setShareboardclickCallback(new ShareBoardlistener() { // from class: com.one.cucumber.ui.video.c.8
                    @Override // com.umeng.socialize.utils.ShareBoardlistener
                    /* renamed from: a */
                    public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
                        C10624ag.m36660a("TCTT", "setShareboardclickCallback,showUMShare,UMImage,share_media=" + share_media.toString());
                    }
                }).setPlatform(SHARE_MEDIA.MORE).setCallback(uMShareListener).share();
            }
            m36890a(5);
            if (shareVideoType != null) {
                int i2 = C105465.f35818a[shareVideoType.ordinal()];
                if (i2 == 1) {
                    C8944c.m41285a(i);
                    C10624ag.m36658b("share video success LIMIT_VIDEO movId" + i);
                } else if (i2 == 2) {
                    C8943b.m41293a(i);
                    C10624ag.m36658b("share video success HOT_VIDEO movId" + i);
                } else if (i2 == 3) {
                    C8942a.m41300a(i);
                    C10624ag.m36658b("share video success FREE_VIDEO movId" + i);
                }
            }
        } else {
            f35804d = new ShareAction(activity).setDisplayList(SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.SINA, SHARE_MEDIA.QQ).addButton("链接分享", "链接分享", "umeng_socialize_copy", "umeng_socialize_copy").setShareboardclickCallback(new ShareBoardlistener() { // from class: com.one.cucumber.ui.video.c.12
                @Override // com.umeng.socialize.utils.ShareBoardlistener
                /* renamed from: a */
                public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
                    C8932e.m41311a("视频详情", C9025c.C9044an.f29827g, C9025c.C9044an.f29827g, dVar.f51602b);
                    if (dVar.f51602b.equals("链接分享")) {
                        C10650ay.m36467a("已经复制，快去分享吧！");
                    } else if (dVar.f51602b.equals("复制链接")) {
                        C10650ay.m36467a("已经复制，快去分享吧！");
                    } else {
                        C10624ag.m36660a("ADDDD", "startShareSuccess2,snsPlatform.mShowWord=" + dVar.f51602b + ",SHARE_MEDIA.SINA=" + SHARE_MEDIA.SINA);
                        C11117u.m34589a(activity, dVar.f51602b, str, shareVideoType, i);
                    }
                }
            });
        }
        return f35804d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.video.c$5 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C105465 {

        /* renamed from: a */
        static final /* synthetic */ int[] f35818a = new int[ShareVideoType.values().length];

        static {
            try {
                f35818a[ShareVideoType.LIMIT_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35818a[ShareVideoType.HOT_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35818a[ShareVideoType.FREE_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m36867b(Context context) {
        return m36863b(context, true);
    }

    /* renamed from: a */
    public static boolean m36891a() {
        return m36863b((Context) null, false);
    }

    /* renamed from: a */
    public static boolean m36886a(Activity activity, int i) {
        if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
            return true;
        }
        activity.startActivityForResult(new Intent(activity, LoginActivity.class), i);
        return false;
    }

    /* renamed from: b */
    private static boolean m36863b(Context context, boolean z) {
        if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
            return true;
        }
        if (!z || context == null) {
            return false;
        }
        LoginActivity.m39795a(context);
        return false;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m36872a(Context context, boolean z) {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null) {
            C3607a.m59693a(LoginActivity.class);
            return false;
        }
        int userCls = l.getUserCls();
        if (userCls == 1) {
            if (z) {
                C3607a.m59693a(LoginActivity.class);
            }
            return false;
        } else if (userCls == 2) {
            return true;
        } else {
            if (z) {
                C3607a.m59693a(LoginActivity.class);
            }
            return false;
        }
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m36868b() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        return l != null && l.getUserCls() == 2;
    }

    /* renamed from: a */
    public static void m36870a(ResponseObserver responseObserver) {
        long parseLong = Long.parseLong(C10633an.m36595a().m36566f(C8911g.f29002L));
        long currentTimeMillis = System.currentTimeMillis();
        String a = C3652az.m58968a(parseLong);
        String a2 = C3652az.m58968a(currentTimeMillis);
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29365k);
        cucumberParams.addParameter("openApp", a);
        cucumberParams.addParameter("leaveApp", a2);
        cucumberParams.addParameter("lastMovId", C10633an.m36595a().m36575b(C8911g.f29059at, ""));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(responseObserver, 1));
    }

    /* renamed from: a */
    public static void m36880a(Context context, int i, String str, boolean z, int i2, int i3) {
        String string = context.getSharedPreferences("USERID", 0).getString("USERID", null);
        String string2 = context.getSharedPreferences(C8917j.C8921d.f29406c, 0).getString(C8917j.C8921d.f29406c, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        linkedHashMap.put("APP", C10680c.m36346a(C8607R.string.app_name));
        if (!TextUtils.isEmpty(string)) {
            linkedHashMap.put(C8911g.f28996F, string);
        }
        if (!TextUtils.isEmpty(string2)) {
            linkedHashMap.put("inviteCode", string2);
        }
        linkedHashMap.put(C8911g.f29066b, C10633an.m36595a().m36566f(C8911g.f29066b));
        linkedHashMap.put(C8911g.f29069e, "" + C10680c.m36267s());
        linkedHashMap.put(C8911g.f29070f, C10680c.m36265t());
        linkedHashMap.put("channel", C10680c.m36277n());
        linkedHashMap.put(C8911g.f29080p, C3702s.m58242f());
        linkedHashMap.put(C8911g.f29081q, "client_android");
        linkedHashMap.put(C8911g.f29082r, "android");
        linkedHashMap.put(C8911g.f29083s, C10680c.m36287i());
        linkedHashMap.put(C8911g.f29085u, C10680c.m36283k());
        linkedHashMap.put(C8911g.f29086v, C10714r.m36100d());
        linkedHashMap.put("Data", simpleDateFormat.format(new Date()));
        linkedHashMap.put("NetworkState", NetUtils.getNetworkState(context) + "");
        linkedHashMap.put("OperatorName", NetUtils.getOperatorName(context));
        linkedHashMap.put("MovId", i + "");
        linkedHashMap.put("MovName", str);
        linkedHashMap.put("what", i2 + "");
        linkedHashMap.put("extra", i3 + "");
    }

    /* renamed from: a */
    public static void m36869a(String str, int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29154aW);
        cucumberParams.addParameter(TransferTable.f7661e, Integer.valueOf(i));
        cucumberParams.addParameter("movHash", str);
        cucumberParams.get(new CucumberCallback(new ResponseObserver() { // from class: com.one.cucumber.ui.video.c.13
            @Override // com.one.cucumber.net.ResponseObserver
            public boolean handleRequestCancel(Message message) {
                return false;
            }

            @Override // com.one.cucumber.net.ResponseObserver
            public void handleResponse(Message message) {
            }

            @Override // com.one.cucumber.net.ResponseObserver
            public boolean handleResponseError(Message message) {
                return false;
            }

            @Override // com.one.cucumber.net.ResponseObserver
            public boolean handleTokenTimeOut(Message message) {
                return false;
            }
        }, 12345678));
    }

    /* renamed from: a */
    public static void m36879a(Context context, AgentOrderList.DataBean dataBean) {
        ((ClipboardManager) context.getSystemService("clipboard")).setText(dataBean.getOrderid() + ConstantUtils.PLACEHOLDER_STR_ONE + dataBean.getMoney() + ConstantUtils.PLACEHOLDER_STR_ONE + dataBean.getAgent_nickname() + ConstantUtils.PLACEHOLDER_STR_ONE + dataBean.getStatus() + ConstantUtils.PLACEHOLDER_STR_ONE + dataBean.getParseCreate_time());
        C10650ay.m36467a("已经复制订单信息成功！");
    }

    /* renamed from: a */
    public static void m36890a(final int i) {
        try {
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                final String myInviteCode = l.getMyInviteCode();
                if (!TextUtils.isEmpty(myInviteCode)) {
                    final String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
                    Set<String> g = C10633an.m36595a().m36564g(C8911g.f29025aH);
                    if (g == null) {
                        C8940b.m41306a(C8915i.f29240cC, String.class).m41245c(2).m41250a("taskType", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.c.2
                            @Override // com.one.cucumber.net.net2.RequestCallback
                            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                                Set<String> g2 = C10633an.m36595a().m36564g(C8911g.f29025aH);
                                if (g2 == null) {
                                    HashSet hashSet = new HashSet();
                                    hashSet.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                    C10633an.m36595a().m36581a(C8911g.f29025aH, hashSet);
                                    C10624ag.m36653d("aljshdoquewhud", "onSuccess: 数据保存成功: " + myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                    return;
                                }
                                boolean z2 = false;
                                Iterator<String> it2 = g2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    if (it2.next().contains(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                                if (!z2) {
                                    HashSet hashSet2 = new HashSet();
                                    hashSet2.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                    C10633an.m36595a().m36581a(C8911g.f29025aH, hashSet2);
                                    C10624ag.m36653d("aljshdoquewhud", "onSuccess: 数据保存成功: " + myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                }
                            }
                        });
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    for (String str : g) {
                        String[] split = str.split(C16737c.f52603s);
                        if (split.length == 3) {
                            arrayList.add(str);
                            if (TextUtils.equals(myInviteCode, split[0]) && TextUtils.equals(String.valueOf(i), split[2])) {
                                z = true;
                            }
                        } else {
                            return;
                        }
                    }
                    if (z) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            String[] split2 = ((String) arrayList.get(i2)).split(C16737c.f52603s);
                            if (TextUtils.equals(myInviteCode, split2[0]) && TextUtils.equals(String.valueOf(i), split2[2]) && !TextUtils.equals(format, split2[1])) {
                                arrayList.set(i2, myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                C8940b.m41306a(C8915i.f29240cC, String.class).m41245c(2).m41250a("taskType", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.c.3
                                    @Override // com.one.cucumber.net.net2.RequestCallback
                                    public void onSuccess(BaseModel2<String> baseModel2, boolean z2) {
                                        boolean z3;
                                        Iterator<String> it2 = C10633an.m36595a().m36564g(C8911g.f29025aH).iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z3 = false;
                                                break;
                                            }
                                            if (it2.next().contains(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i)) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                        if (!z3) {
                                            HashSet hashSet = new HashSet();
                                            hashSet.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                            C10633an.m36595a().m36581a(C8911g.f29025aH, hashSet);
                                            C10624ag.m36653d("aljshdoquewhud", "onSuccess: 数据保存成功: " + myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                        }
                                    }
                                });
                            }
                        }
                        return;
                    }
                    arrayList.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                    C8940b.m41306a(C8915i.f29240cC, String.class).m41245c(2).m41250a("taskType", Integer.valueOf(i)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.c.4
                        @Override // com.one.cucumber.net.net2.RequestCallback
                        public void onSuccess(BaseModel2<String> baseModel2, boolean z2) {
                            boolean z3;
                            Iterator<String> it2 = C10633an.m36595a().m36564g(C8911g.f29025aH).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z3 = false;
                                    break;
                                }
                                if (it2.next().contains(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i)) {
                                    z3 = true;
                                    break;
                                }
                            }
                            if (!z3) {
                                HashSet hashSet = new HashSet();
                                hashSet.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                                C10633an.m36595a().m36581a(C8911g.f29025aH, hashSet);
                                C10624ag.m36653d("aljshdoquewhud", "onSuccess: 数据保存成功: " + myInviteCode + C16737c.f52603s + format + C16737c.f52603s + i);
                            }
                        }
                    });
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
}
