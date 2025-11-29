package d.e.d.d1;

import android.app.Activity;
import android.content.Context;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.util.d0;
import com.duoduo.util.g;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import com.umeng.socialize.media.UMusic;
import d.e.d.u0.c;

/* compiled from: UMengSocialUtils.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static UMShareListener f8316a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static UMShareListener f8317b = new C0218b();

    /* compiled from: UMengSocialUtils.java */
    /* loaded from: classes.dex */
    static class a implements UMShareListener {
        a() {
        }

        public void onCancel(SHARE_MEDIA share_media) {
            n0.a(share_media + k0.b((int) R.string.share_cancle));
        }

        public void onError(SHARE_MEDIA share_media, Throwable th) {
            n0.a(share_media + k0.b((int) R.string.share_fail));
        }

        public void onResult(SHARE_MEDIA share_media) {
            b.b(share_media, 2);
        }

        public void onStart(SHARE_MEDIA share_media) {
        }
    }

    /* compiled from: UMengSocialUtils.java */
    /* renamed from: d.e.d.d1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0218b implements UMShareListener {
        C0218b() {
        }

        public void onCancel(SHARE_MEDIA share_media) {
            n0.a(share_media + k0.b((int) R.string.share_cancle));
        }

        public void onError(SHARE_MEDIA share_media, Throwable th) {
            n0.a(share_media + k0.b((int) R.string.share_fail));
        }

        public void onResult(SHARE_MEDIA share_media) {
            b.b(share_media, 1);
        }

        public void onStart(SHARE_MEDIA share_media) {
        }
    }

    public static void b(Activity activity, String str, String str2, String str3) {
        String b2 = k0.b((int) R.string.share_duiba_content);
        UMWeb uMWeb = new UMWeb(str);
        uMWeb.setDescription(b2);
        uMWeb.setTitle(str2);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(b2).withMedia(uMWeb).open();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.duoduo.dj.App] */
    public static void a(Activity activity, r rVar) {
        String format = String.format(k0.b((int) R.string.share_song_content), rVar.f3688b, g.APP_NAME);
        String str = d.e.b.a.h() + "/share/index.php?id=" + rVar.f3687a + "&token=" + h.DEVICE_ID + "&pl=ar&dsrc=" + com.duoduo.util.b.UMENG_CHANNEL;
        UMusic uMusic = new UMusic(rVar.i());
        uMusic.setTitle("“" + rVar.f3688b + "” - " + g.APP_NAME);
        if (d0.a(activity)) {
            uMusic.setThumb(new UMImage((Context) App.d(), (int) R.drawable.ic_launcher));
        }
        uMusic.setDescription(format);
        uMusic.setmTargetUrl(str);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(format).withMedia(uMusic).setCallback(f8317b).open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(SHARE_MEDIA share_media, int i2) {
        c.a(share_media, i2);
    }

    public static void a(Activity activity, int i2, String str, SHARE_MEDIA share_media) {
        String str2 = "“" + str + "” - " + g.APP_NAME;
        String format = String.format(k0.b((int) R.string.share_mysong_content), str, g.APP_NAME);
        UMWeb uMWeb = new UMWeb(d.e.b.a.h() + "/share/usong.php?id=" + i2 + "&token=" + h.DEVICE_ID + "&pl=ar&dsrc=" + com.duoduo.util.b.UMENG_CHANNEL);
        uMWeb.setTitle(str2);
        uMWeb.setDescription(format);
        new ShareAction(activity).setPlatform(share_media).withMedia(uMWeb).setCallback(f8317b).withText(format).share();
    }

    public static void a(Activity activity, int i2, String str, String str2) {
        String str3 = "“" + str2 + "” - " + g.APP_NAME;
        String format = String.format(k0.b((int) R.string.share_song_content), str2, g.APP_NAME);
        String str4 = d.e.b.a.h() + "/share/usong.php?id=" + i2 + "&token=" + h.DEVICE_ID + "&pl=ar&dsrc=" + com.duoduo.util.b.UMENG_CHANNEL;
        UMusic uMusic = new UMusic(str);
        uMusic.setTitle(str3);
        if (d0.a(activity)) {
            uMusic.setThumb(new UMImage(activity, (int) R.drawable.ic_launcher));
        }
        uMusic.setDescription(format);
        uMusic.setmTargetUrl(str4);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(format).withMedia(uMusic).setCallback(f8317b).open();
    }

    public static void a(Activity activity, String str, String str2) {
        String str3 = "“" + str2 + "” - " + g.APP_NAME;
        String format = String.format(k0.b((int) R.string.share_mv_content), str2, g.APP_NAME);
        UMWeb uMWeb = new UMWeb(d.e.b.a.h() + "/share/mv.php?ykvid=" + str + "&pl=ar&dsrc=" + com.duoduo.util.b.UMENG_CHANNEL);
        uMWeb.setDescription(format);
        uMWeb.setTitle(str3);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(format).withMedia(uMWeb).setCallback(f8316a).open();
    }

    public static void a(Activity activity, int i2, String str) {
        String format = String.format(k0.b((int) R.string.share_video_content), str, g.APP_NAME);
        UMWeb uMWeb = new UMWeb(d.e.b.a.h() + "/share/video.php?vid=" + i2 + "&pl=ar&dsrc=");
        uMWeb.setDescription(format);
        uMWeb.setTitle(k0.b((int) R.string.hot_video) + g.APP_NAME);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(format).withMedia(uMWeb).setCallback(f8316a).open();
    }

    public static void a(Activity activity, String str, String str2, String str3) {
        String b2 = k0.b((int) R.string.share_duiba_content);
        UMWeb uMWeb = new UMWeb(str);
        uMWeb.setDescription(b2);
        uMWeb.setTitle(str2);
        new ShareAction(activity).setDisplayList(new SHARE_MEDIA[]{SHARE_MEDIA.WEIXIN, SHARE_MEDIA.WEIXIN_CIRCLE, SHARE_MEDIA.QQ, SHARE_MEDIA.QZONE}).withText(b2).withMedia(uMWeb).open();
    }
}
