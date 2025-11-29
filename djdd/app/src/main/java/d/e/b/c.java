package d.e.b;

import android.os.Build;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.q;
import com.duoduo.util.b;
import com.duoduo.util.f0;
import com.duoduo.util.h;
import com.duoduo.util.k0;
import com.duoduo.util.t;
import com.duoduo.util.w0.f;
import com.duoduo.util.w0.n;
import com.duoduo.util.w0.o;
import d.e.b.g.m;
import g.s;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UrlManager.java */
/* loaded from: classes.dex */
public class c {
    public static final int DEFAULT_QUICK_DURATION = 1;
    public static final int DEFAULT_QUICK_TIME = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final String f7791a = "&ver=" + b.VERSION_CODE + "&qd=" + b.UMENG_CHANNEL + "&did=" + h.DEVICE_ID;

    /* renamed from: b  reason: collision with root package name */
    private static final int f7792b = 10;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7793c = 60;

    /* compiled from: UrlManager.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7794a = new int[q.c.values().length];

        static {
            try {
                f7794a[q.c.Latest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7794a[q.c.Hottest.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7794a[q.c.Soarest.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7794a[q.c.ULatest.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7794a[q.c.UHottest.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7794a[q.c.Recommend.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7794a[q.c.SelSongList.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7794a[q.c.Sex.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7794a[q.c.CatSQ.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7794a[q.c.CatOri.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7794a[q.c.Concern.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static String A() {
        return d.e.b.a.l() + "/v4/upload.php";
    }

    public static f B() {
        return b("taobao", b(new JSONObject()), 60, 10);
    }

    public static String C() {
        return d.e.b.a.l() + "/v4/user.php";
    }

    public static String D() {
        return d() + "user.php";
    }

    public static String E() {
        return d.e.b.a.l() + "/api/User.php";
    }

    public static String F() {
        return d() + "user.php";
    }

    public static f G() {
        return a("video_chnlist", 60, 10);
    }

    public static String H() {
        return d.e.b.a.l() + "/api/video_upload.php";
    }

    public static String I() {
        return d.e.b.a.g() + "/vip/h5/index.ar.php";
    }

    private static String J() {
        return d.e.b.a.g() + "/vip/pay.php";
    }

    public static f K() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("UserId", d.e.b.g.q.k().f8059c.f3717a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a(F() + "?act=", "withdraw_list", b(jSONObject), 1, 0);
    }

    public static String L() {
        return c(c());
    }

    public static f a(int i2, q qVar) {
        String str;
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Category) {
            str = "catlist";
        } else if (cVar == q.c.ChannelList) {
            str = "chnlist";
        } else {
            str = cVar == q.c.MVCategory ? "mvcatlist" : "mvlist";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b(str, b(jSONObject), 60, 10);
    }

    public static f b(q qVar, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("hot_v2", b(jSONObject), 60, 10);
    }

    public static f c(q qVar, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", qVar.f3681e);
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("mvlistdetail", b(jSONObject), 60, 10);
    }

    private static String d() {
        return d.e.b.a.g() + "/v4/";
    }

    private static String e() {
        return d.e.b.a.i() + "/v3/";
    }

    private static String f() {
        return d.e.b.a.i() + "/v4/";
    }

    public static f g(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("lyric_song", b(jSONObject), 1, 0);
    }

    private static String h() {
        return d() + "config.php?act=";
    }

    public static String i() {
        return d() + "favorite.php";
    }

    public static f j(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("UserId", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(z() + "?act=", "get_user_list", jSONObject.toString(), 60, 10);
    }

    public static String k() {
        return d() + "gift.php";
    }

    public static f l() {
        return b("coingoodslist", new JSONObject().toString(), 1, 0);
    }

    public static f m() {
        return b("goodslist", new JSONObject().toString(), 1, 0);
    }

    public static f n() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Size", 100);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(u(), "hot", b(jSONObject), 60, 10);
    }

    public static String o() {
        return d() + "task.php";
    }

    public static f p() {
        return b("mvlist", new JSONObject().toString(), 60, 10);
    }

    public static String q() {
        return d() + "message.php";
    }

    private static String r() {
        return d() + "message.php?act=";
    }

    public static f s() {
        return b("ranklist", new JSONObject().toString(), 60, 10);
    }

    public static String t() {
        return d() + "task.php";
    }

    private static String u() {
        return f() + "search.php?act=";
    }

    private static String v() {
        return d() + "getlist.php?act=";
    }

    public static f w() {
        return b("skin", new JSONObject().toString(), 60, 10);
    }

    private static String x() {
        return d() + "sms.php";
    }

    public static f y() {
        return b("chnlist", b(new JSONObject()), 60, 10);
    }

    public static String z() {
        return d() + "songlist.php";
    }

    public static f d(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("hot_songlist", b(jSONObject), 60, 10);
    }

    public static f e(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Sid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("scomment", b(jSONObject), 1, 0);
    }

    public static f f(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("UserId", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(z() + "?act=", "list_detail", jSONObject.toString(), 60, 10);
    }

    public static f h(q qVar, int i2) {
        int i3 = a.f7794a[qVar.f3679c.ordinal()];
        String str = i3 != 1 ? i3 != 2 ? i3 != 3 ? null : "Up" : "Hot" : "New";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", qVar.f3681e);
            jSONObject.put("PageNo", i2);
            jSONObject.put("Type", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("cat", b(jSONObject), 60, 10);
    }

    public static f i(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("usong", b(jSONObject), 1, 0);
    }

    public static f k(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("video", b(jSONObject), 1, 0);
    }

    public static f g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("AppId", 120);
            jSONObject.put("Encrypt", 1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(h(), LoginConstants.CONFIG, b(jSONObject), 1, 0);
    }

    public static String j() {
        return d.e.b.a.g() + "/tp/ctcc/flowpkg.php";
    }

    public static f b(int i2, q qVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("Type", qVar.f3681e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a(r(), "getlist", b(jSONObject), 1, 0);
    }

    public static f c(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Type", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("gift", b(jSONObject), 60, 10);
    }

    public static f d(q qVar, int i2) {
        int i3 = a.f7794a[qVar.f3679c.ordinal()];
        String str = i3 != 1 ? i3 != 2 ? i3 != 3 ? null : "Up" : "Hot" : "New";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", qVar.f3681e);
            jSONObject.put("PageNo", i2);
            jSONObject.put("Type", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("mvcat", b(jSONObject), 60, 10);
    }

    public static f j(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("uvideo", b(jSONObject), 1, 0);
    }

    public static f k(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Vid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("vcomment", b(jSONObject), 1, 0);
    }

    public static f e(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("hotuser", b(jSONObject), 1, 0);
    }

    public static f f(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("lyric", b(jSONObject), t.T_DAY, 1);
    }

    public static f i(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("song", b(jSONObject), 1, 0);
    }

    public static f a(int i2, int i3, q qVar) {
        JSONObject jSONObject = new JSONObject();
        q.c cVar = qVar.f3678b;
        if (cVar == q.c.Chat) {
            try {
                jSONObject.put("FUid", i2);
                jSONObject.put("TUid", i3);
                long a2 = f0.a("CleanMsg" + i2 + i3, 0L);
                if (a2 > 0) {
                    jSONObject.put("Timestamp", a2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return a(r(), "chat", b(jSONObject), 1, 0);
        } else if (cVar == q.c.AtMe) {
            try {
                jSONObject.put("FUid", i2);
                jSONObject.put("Type", i3);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return a(r(), "chat", b(jSONObject), 1, 0);
        } else {
            try {
                jSONObject.put("Uid", i2);
                jSONObject.put("Type", i3);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            return a(r(), "getlist", b(jSONObject), 1, 0);
        }
    }

    public static f h(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("ucomment", b(jSONObject), 1, 0);
    }

    public static f c(String str, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(k() + "?act=", str, b(jSONObject), 1, 0);
    }

    public static f g(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("songlistdetail", b(jSONObject), 60, 10);
    }

    public static f b(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("album", b(jSONObject), 60, 10);
    }

    public static f e(q qVar, int i2) {
        String str;
        JSONObject jSONObject = new JSONObject();
        switch (a.f7794a[qVar.f3679c.ordinal()]) {
            case 1:
                str = "new";
                break;
            case 2:
                str = "hot";
                break;
            case 3:
            default:
                try {
                    jSONObject.put("Id", qVar.f3681e);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                str = "homechn";
                break;
            case 4:
                try {
                    jSONObject.put("PageNo", i2);
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
                return b("unew", b(jSONObject), 1, 0);
            case 5:
                str = "uhot";
                break;
            case 6:
                str = "rcmd";
                break;
            case 7:
                str = "selsong";
                break;
            case 8:
                int i3 = -1;
                if (b.USER_SEX != -1) {
                    i3 = 1;
                }
                try {
                    jSONObject.put("Sex", i3);
                } catch (JSONException e4) {
                    e4.printStackTrace();
                }
                str = "sex";
                break;
            case 9:
                str = "sq";
                break;
            case 10:
                str = "ori";
                break;
            case 11:
                try {
                    jSONObject.put("PageNo", i2);
                    jSONObject.put("Uid", d.e.b.g.q.k().c());
                    jSONObject.put("LsId", 0);
                } catch (JSONException e5) {
                    e5.printStackTrace();
                }
                return b("update", b(jSONObject), 1, 0);
        }
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e6) {
            e6.printStackTrace();
        }
        return b(str, b(jSONObject), 60, 10);
    }

    public static f f(q qVar, int i2) {
        String str;
        JSONObject jSONObject = new JSONObject();
        int i3 = a.f7794a[qVar.f3679c.ordinal()];
        if (i3 == 1) {
            str = "newmv";
        } else if (i3 == 2) {
            str = "hotmv";
        } else if (i3 != 6) {
            try {
                jSONObject.put("Id", qVar.f3681e);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            str = "homemvcat";
        } else {
            str = "rcmdmv";
        }
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return b(str, b(jSONObject), 60, 10);
    }

    public static f d(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("rank_detail", b(jSONObject), 60, 10);
    }

    public static f c(String str, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Sid", i2);
            jSONObject.put("Uid", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(k() + "?act=", str, b(jSONObject), 1, 0);
    }

    public static f h(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("lyricuser", b(jSONObject), 1, 0);
    }

    public static f g(q qVar, int i2) {
        String str;
        JSONObject jSONObject = new JSONObject();
        int i3 = a.f7794a[qVar.f3679c.ordinal()];
        if (i3 == 1) {
            str = "new_svideo";
        } else if (i3 == 2) {
            str = "hot_svideo";
        } else if (i3 != 6) {
            try {
                jSONObject.put("Id", qVar.f3681e);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            str = "homesvideocat";
        } else {
            str = "rcmd_svideo";
        }
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return b(str, b(jSONObject), 60, 10);
    }

    public static f b(int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("ViewerId", i3);
            jSONObject.put("PageNo", i4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("user", b(jSONObject), 1, 0);
    }

    public static f d(String str) {
        return a(J(), "verify", str);
    }

    public static f c(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("Type", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(k() + "?act=", "song_gift_detail2", b(jSONObject), 60, 10);
    }

    public static f b(String str, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("PageNo", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b(str, b(jSONObject), 1, 0);
    }

    public static f c(int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
            jSONObject.put("ViewerId", i3);
            jSONObject.put("PageNo", i4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("vuser", b(jSONObject), 1, 0);
    }

    public static f a(int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("FUid", i2);
            jSONObject.put("TUid", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(r(), "forbid", b(jSONObject), 1, 0);
    }

    public static f b(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("cover", b(jSONObject), 60, 10);
    }

    public static f a() {
        return b("albumlist", new JSONObject().toString(), 60, 10);
    }

    public static f c(String str, String str2, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Query", str);
            jSONObject.put("From", str2);
            jSONObject.put("Uid", i2);
            jSONObject.put("PageNo", i3);
            jSONObject.put("AppId", 120);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(u(), "sch", b(jSONObject), 1, 0);
    }

    public static f b(String str, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a(i() + "?act=", str, b(jSONObject), 60, 10);
    }

    public static f a(int i2, int i3, int i4) {
        if (i2 > 90000000) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Id", i2);
                jSONObject.put("Uid", i3);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return b("formats_v2", b(jSONObject), 1, 0);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("Id", i2);
            jSONObject2.put("Uid", i3);
            jSONObject2.put("Status", i4);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return b("formats", b(jSONObject2), 60, 10);
    }

    public static f b(String str, String str2) {
        f fVar = new f();
        fVar.d(x());
        s.a aVar = new s.a();
        aVar.a("act", "send");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Phone", str);
            jSONObject.put("Code", str2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        aVar.a("data", c(jSONObject));
        aVar.a("extra", L());
        fVar.a(aVar);
        return fVar;
    }

    public static f c(String str) {
        f fVar = new f();
        fVar.a(a("RELATED_VIDEOS_" + str));
        fVar.a(60);
        fVar.b(60);
        fVar.d(e() + "thirdparty.php?act=yk_relatedvideo&id=" + str + f7791a + "&ts=" + d.e.b.a.j() + "&vts=" + d.e.b.a.b());
        return fVar;
    }

    public static void a(String str, String str2, o oVar) {
        a(D(), str, str2, oVar);
    }

    public static void a(String str, String str2, String str3, o oVar) {
        s.a aVar = new s.a();
        aVar.a("act", str2);
        aVar.a("data", com.duoduo.util.s0.c.h(str3));
        com.duoduo.util.q.a(str, aVar, oVar);
    }

    private static JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("VerCode", b.VERSION_CODE);
            jSONObject.put("Ver", b.VERSION_NAME);
            jSONObject.put("Channel", b.UMENG_CHANNEL);
            jSONObject.put("Platform", "Android");
            jSONObject.put("OSVer", Build.VERSION.SDK_INT);
            jSONObject.put("Did", h.DEVICE_ID);
            jSONObject.put("AppId", 120);
            jSONObject.put("Ts", d.e.b.a.k());
            jSONObject.put("VTs", d.e.b.a.c());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private static f b(String str, String str2, int i2, int i3) {
        f fVar = new f();
        fVar.a(a(str + str2));
        fVar.a(i2);
        fVar.b(i3);
        fVar.d(v() + str);
        fVar.b(str2);
        fVar.c(b());
        return fVar;
    }

    public static f a(q qVar, int i2) {
        int i3 = a.f7794a[qVar.f3679c.ordinal()];
        String str = i3 != 1 ? i3 != 2 ? null : "Hot" : "New";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", qVar.f3681e);
            jSONObject.put("PageNo", i2);
            jSONObject.put("Type", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b("chn", b(jSONObject), 1, 0);
    }

    private static String b(String str) {
        return a(v(), str);
    }

    public static String b() {
        return a(c());
    }

    private static String b(JSONObject jSONObject) {
        return jSONObject.toString();
    }

    private static String c(JSONObject jSONObject) {
        return com.duoduo.util.s0.c.h(jSONObject.toString());
    }

    public static f a(String str, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PageNo", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return b(str, b(jSONObject), 1, 0);
    }

    public static f a(m.k kVar, int i2, String str, long j2, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("Channel", kVar.toString());
        hashMap.put("Gid", Long.valueOf(j2));
        hashMap.put("Uid", Integer.valueOf(i2));
        hashMap.put("Did", str);
        hashMap.put("From", str3);
        hashMap.put("Buyer", str2);
        hashMap.put("Prod", b.INSTALL_SOURCE);
        try {
            return a(J(), "make_order", new JSONObject(hashMap).toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static f a(int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("Oid", Integer.valueOf(i2));
        try {
            return a(J(), "check_pay_order", new JSONObject(hashMap).toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static f a(m.k kVar, int i2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("Cid", Integer.valueOf(i2));
        hashMap.put("Force", Boolean.valueOf(z));
        hashMap.put("Channel", kVar.toString());
        try {
            return a(J(), "check_contract_order", new JSONObject(hashMap).toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static f a(String str, int i2, int i3) {
        f fVar = new f();
        fVar.a(a(str));
        fVar.a(i2);
        fVar.b(i3);
        fVar.d(b(str));
        return fVar;
    }

    private static f a(String str, String str2, String str3, int i2, int i3) {
        f fVar = new f();
        fVar.a(a(str2 + str3));
        fVar.a(i2);
        fVar.b(i3);
        fVar.d(str + str2);
        fVar.b(str3);
        fVar.c(b());
        return fVar;
    }

    private static f a(String str, String str2, int i2, int i3) {
        f fVar = new f();
        fVar.a(a(str2));
        fVar.a(i2);
        fVar.b(i3);
        fVar.d(a(str, str2));
        return fVar;
    }

    private static f a(String str, JSONObject jSONObject, int i2, int i3) {
        f fVar = new f();
        String a2 = a(jSONObject.toString());
        fVar.a(a2);
        fVar.a(i2);
        fVar.b(i3);
        String b2 = n.b(a2);
        if (!k0.e(b2)) {
            try {
                jSONObject.put("Sign", b2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        fVar.d(a(str, jSONObject));
        return fVar;
    }

    private static f a(String str, String str2, String str3) {
        f fVar = new f();
        fVar.d(str);
        s.a aVar = new s.a();
        aVar.a("act", str2);
        aVar.a("data", com.duoduo.util.s0.c.g(str3));
        aVar.a("DeviceId", h.DEVICE_ID);
        aVar.a("AppVersion", "" + b.VERSION_CODE);
        fVar.a(aVar);
        return fVar;
    }

    private static String a(String str, String str2) {
        return str + str2 + f7791a + "&ts=" + d.e.b.a.j() + "&vts=" + d.e.b.a.b();
    }

    public static String a(JSONObject jSONObject) {
        return URLEncoder.encode(com.duoduo.util.s0.c.h(jSONObject.toString()));
    }

    private static String a(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("Version", b.VERSION_NAME);
            jSONObject.put("VerCode", b.VERSION_CODE);
            jSONObject.put("Channel", b.UMENG_CHANNEL);
            jSONObject.put("Did", h.DEVICE_ID);
            jSONObject.put("OSVer", h.OS_VERSION);
            jSONObject.put("Time", System.currentTimeMillis());
            jSONObject.put("TS", d.e.b.a.j());
            jSONObject.put("VTS", d.e.b.a.b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String encode = URLEncoder.encode(com.duoduo.util.s0.c.g(jSONObject.toString()));
        return str + encode;
    }

    public static String a(String str) {
        if (!d.e.b.a.IsEncrypt) {
            return str;
        }
        return "ENCRYPT_" + str;
    }
}
