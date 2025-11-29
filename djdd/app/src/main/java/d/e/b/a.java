package d.e.b;

import android.os.Build;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.d;
import com.duoduo.data.model.g;
import com.duoduo.data.model.m;
import com.duoduo.data.model.q;
import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.service.DDService;
import com.duoduo.util.b;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.b.g.f;
import d.e.d.x0.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: GlobalData.java */
/* loaded from: classes.dex */
public class a {
    public static boolean ActivityHasStart = false;
    public static int CLOCK_EXIT_MODE = 0;
    public static int CLOCK_EXIT_VALUE = 0;
    public static m CUR_MV = null;
    public static List<d> ChnList = null;
    public static int CurChnId = 0;
    public static String CurChnName = null;
    public static int CurCoverType = 0;
    public static g CurSelCover = null;
    public static r CurSelUploadSong = null;
    public static Video CurSelUploadVideo = null;
    public static String CurSelVideoInfo = null;
    public static TTDrawFeedAd CurShowFeedAD = null;
    public static String CurSongDesc = null;
    public static String CurSongName = null;
    public static int CurUploadType = 0;
    public static boolean HasTipsNetwork = false;
    public static boolean IsEncrypt = true;
    public static boolean IsUploading = false;
    public static boolean MainActivityHasStart = false;
    public static boolean PlayOnStartCalled = false;
    public static int PlayingVideoPosition = 0;
    public static c Project = null;
    public static boolean SEND_HEADSET_MSG = false;
    public static Map<String, Integer> SongChnMap = null;
    public static Map<String, Integer> VideoChnMap = null;
    public static int VideoIndex = 0;
    public static List<Video> VideoList = null;

    /* renamed from: a  reason: collision with root package name */
    private static final String f7786a = "https://www.djduoduo.com";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7787b = "http://share.dianyinduoduo.cn";

    /* renamed from: c  reason: collision with root package name */
    private static final String f7788c = "http://ugc.djduoduo.com";

    /* renamed from: d  reason: collision with root package name */
    private static final String f7789d = "http://log.djduoduo.com";

    /* renamed from: e  reason: collision with root package name */
    private static final String f7790e = "http://tp.djduoduo.com";
    public static q.c CUR_SRC_TYPE = q.c.Recommend;
    public static String CUR_SRC = "";
    public static String CUR_SONG_TYPE = "";
    public static String CUR_SONG_SUBTYPE = "";
    public static int CUR_SONG_LIST_ID = 0;
    public static HashSet<Integer> SET_PLAY_LOG_SENT = new HashSet<>();
    public static int CurTabIdx = 0;
    public static boolean IsFirstPlay = true;
    public static long LastNotifyTime = 0;
    public static boolean IsNeedRefreshUserInfo = false;
    public static SparseArray<Object> IntMap = new SparseArray<>();
    public static HashMap<Integer, Object> StrMap = new HashMap<>();
    public static SparseArray<Object> UserMap = new SparseArray<>();
    public static HashSet<Integer> sTempVideoFavNumSet = new HashSet<>();
    public static HashSet<Integer> sTempVideoCommentNumSet = new HashSet<>();
    public static HashSet<String> CommentSet = new HashSet<>();
    public static boolean UseHttps = false;

    static {
        m();
    }

    public static void a(SHARE_MEDIA share_media) {
        if (share_media == SHARE_MEDIA.QQ) {
            f0.b("login_src_key", 1);
        } else if (share_media == SHARE_MEDIA.WEIXIN) {
            f0.b("login_src_key", 2);
        }
    }

    public static long b() {
        long i2 = DDService.i();
        return i2 + f0.a("TotalUseTime" + b.VERSION_CODE, 0L);
    }

    public static long c() {
        return b() / 1000;
    }

    public static String d() {
        return f.b().b("ServiceKeeper", "Home_HOST", f7786a);
    }

    public static String e() {
        String b2 = f.b().b("ServiceKeeper", "LOG_HOST", f7789d);
        return Build.VERSION.SDK_INT < f.b().a("ServiceKeeper", "HttpsMinOSVer", 21) ? b2.replace("https:", "http:") : b2;
    }

    public static int f() {
        return f0.a("login_src_key", 0);
    }

    public static String g() {
        if (UseHttps) {
            return com.duoduo.util.w0.m.i().c().replace("http:", "https:");
        }
        if (Build.VERSION.SDK_INT >= f.b().a("ServiceKeeper", "HttpsMinOSVer", 21)) {
            return com.duoduo.util.w0.m.i().c();
        }
        return com.duoduo.util.w0.m.i().c().replace("https:", "http:");
    }

    public static String h() {
        return f.b().b("ServiceKeeper", "SHARE_HOST", f7787b);
    }

    public static String i() {
        String b2 = f.b().b("ServiceKeeper", "THIRDPARTY_HOST", f7790e);
        return Build.VERSION.SDK_INT < f.b().a("ServiceKeeper", "HttpsMinOSVer", 21) ? b2.replace("https:", "http:") : b2;
    }

    public static long j() {
        return DDService.i() + f0.a("TotalUseTime", 0L);
    }

    public static long k() {
        return j() / 1000;
    }

    public static String l() {
        return com.duoduo.util.w0.m.i().f();
    }

    public static void m() {
        ChnList = new ArrayList();
        ChnList.add(new d(108, k0.b((int) R.string.chn_golden_oldies)));
        ChnList.add(new d(109, k0.b((int) R.string.chn_ringtone)));
        ChnList.add(new d(105, k0.b((int) R.string.chn_electronic_music)));
        ChnList.add(new d(104, k0.b((int) R.string.chn_luxury_car)));
        ChnList.add(new d(107, k0.b((int) R.string.chn_high_song)));
        ChnList.add(new d(103, k0.b((int) R.string.chn_hurt)));
        ChnList.add(new d(100, k0.b((int) R.string.chn_3d)));
        ChnList.add(new d(101, k0.b((int) R.string.chn_to_be_a_dj)));
        ChnList.add(new d(110, k0.b((int) R.string.chn_english)));
        VideoChnMap = new HashMap();
        VideoChnMap.put("歌曲", Integer.valueOf((int) com.duoduo.util.g.REPORT_POLITICS_ID));
        VideoChnMap.put("动漫", Integer.valueOf((int) com.duoduo.util.g.REPORT_ILLEGAL_ID));
        VideoChnMap.put("情感", Integer.valueOf((int) com.duoduo.util.g.REPORT_ABUSE_ID));
        VideoChnMap.put("搞笑", 1005);
        VideoChnMap.put("正能量", 1006);
        VideoChnMap.put("美女", 1007);
        VideoChnMap.put("游戏", 1008);
        VideoChnMap.put("沙雕", 1009);
        VideoChnMap.put("电音", 1010);
        SongChnMap = new HashMap();
        SongChnMap.put("老歌", 108);
        SongChnMap.put("铃声", 109);
        SongChnMap.put("电音", 105);
        SongChnMap.put("车载", 104);
        SongChnMap.put("中文", 107);
        SongChnMap.put("伤感", 103);
        SongChnMap.put("3D", 100);
        SongChnMap.put("DJ", 101);
        SongChnMap.put("喊麦", 102);
        SongChnMap.put("社会摇", 106);
    }

    public static boolean n() {
        return !f0.a("sendAppList", false);
    }

    public static String a() {
        return com.duoduo.util.w0.m.i().d();
    }

    public static t a(int i2) {
        return new t(i2, 0);
    }
}
