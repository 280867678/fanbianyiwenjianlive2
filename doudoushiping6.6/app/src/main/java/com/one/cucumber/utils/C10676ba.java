package com.one.cucumber.utils;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.danikula.videocache.p150c.C4428d;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.SwitchVideoModel;
import com.one.cucumber.entity.UserInfoBean;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.one.cucumber.utils.ba */
/* loaded from: classes3.dex */
public class C10676ba {

    /* renamed from: a */
    private static int f36262a = 120;

    /* renamed from: b */
    private static int f36263b = 250;

    /* renamed from: c */
    private static int f36264c = 600;

    /* renamed from: d */
    private static int f36265d = 1200;

    /* renamed from: a */
    public static String m36375a(String str) {
        String e = C4428d.m55823e(str);
        File file = new File("/sdcard/Android/data/" + BaseApplication.application().getPackageName() + "/files/headVideo/" + e + "/decode/index.m3u8");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: b */
    public static long m36373b(String str) {
        try {
            File file = new File(str);
            if (!file.exists() || !file.isFile()) {
                return 0L;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(file.getPath());
            mediaPlayer.prepare();
            return mediaPlayer.getDuration() / 1000;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    public static void m36376a(long j) {
        try {
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                String myInviteCode = l.getMyInviteCode();
                if (!TextUtils.isEmpty(myInviteCode)) {
                    String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
                    Set<String> g = C10633an.m36595a().m36564g(C8911g.f29022aE);
                    if (g == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + j);
                        C10633an.m36595a().m36581a(C8911g.f29022aE, hashSet);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    for (String str : g) {
                        String[] split = str.split(C16737c.f52603s);
                        if (split.length == 3) {
                            if (TextUtils.equals(myInviteCode, split[0])) {
                                z = true;
                            }
                            arrayList.add(str);
                        } else {
                            return;
                        }
                    }
                    if (z) {
                        long j2 = j;
                        for (int i = 0; i < arrayList.size(); i++) {
                            String[] split2 = ((String) arrayList.get(i)).split(C16737c.f52603s);
                            if (TextUtils.equals(myInviteCode, split2[0])) {
                                if (TextUtils.equals(format, split2[1])) {
                                    j2 += Long.parseLong(split2[2]);
                                }
                                arrayList.set(i, myInviteCode + C16737c.f52603s + format + C16737c.f52603s + j2);
                            }
                        }
                    } else {
                        arrayList.add(myInviteCode + C16737c.f52603s + format + C16737c.f52603s + j);
                    }
                    C10633an.m36595a().m36581a(C8911g.f29022aE, new HashSet(arrayList));
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static long m36372c(String str) {
        UserInfoBean l;
        Set<String> g;
        try {
            l = C10633an.m36595a().m36558l();
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (l == null) {
            return -1L;
        }
        String myInviteCode = l.getMyInviteCode();
        if (!TextUtils.isEmpty(myInviteCode) && (g = C10633an.m36595a().m36564g(C8911g.f29022aE)) != null && g.size() > 0) {
            for (String str2 : g) {
                String[] split = str2.split(C16737c.f52603s);
                if (split.length != 3) {
                    return -1L;
                }
                if (TextUtils.equals(myInviteCode, split[0])) {
                    return Long.parseLong(split[2]);
                }
            }
            return -1L;
        }
        return -1L;
    }

    /* renamed from: a */
    public static int m36374a(ArrayList<SwitchVideoModel> arrayList, AddressBean addressBean, float f) {
        int b = C10633an.m36595a().m36576b(C8911g.f29020aC, -1);
        if (b > -1) {
            C10624ag.m36660a("ZZZZZTCTT", "网络选择用户主动切换的分辨率=======" + b);
            if (b == 0) {
                C10624ag.m36660a("ZZZZZTCTT", "自动userClarity=" + b + "，clarity=0");
                return 0;
            }
            if (TextUtils.isEmpty(addressBean.get_$1080P()) && b == 5) {
                C10624ag.m36660a("ZZZZZTCTT", "用户分辨率1clarity=======4");
                b = 4;
            }
            if (TextUtils.isEmpty(addressBean.get_$720P()) && b == 4) {
                C10624ag.m36660a("ZZZZZTCTT", "用户分辨率2clarity=======3");
                b = 3;
            }
            if (TextUtils.isEmpty(addressBean.get_$480P()) && b == 3) {
                C10624ag.m36660a("ZZZZZTCTT", "用户分辨率3clarity=======2");
                b = 2;
            }
            if (TextUtils.isEmpty(addressBean.get_$360P()) && b == 2) {
                C10624ag.m36660a("ZZZZZTCTT", "用户分辨率4clarity=======1");
                b = 1;
            }
            if (TextUtils.isEmpty(addressBean.get_$240P()) && b == 1) {
                C10624ag.m36660a("ZZZZZTCTT", "用户分辨率5clarity=======0");
                b = 0;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                int i2 = b + 1;
                if (arrayList.get(i).getType() == i2) {
                    C10624ag.m36660a("ZZZZZTCTT", "最终自动选择的用户分辨率clarity,playerAddress.get(i).getType() =" + arrayList.get(i).getType() + ",userClarity+1=" + i2);
                    return b;
                }
            }
            C10624ag.m36660a("ZZZZZTCTT", "breake最终自动选择的用户分辨率clarity=======" + (b + 1));
            return b;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C10624ag.m36660a("ZZZZZTCTT", "playerAddress.get(i).getName()=" + arrayList.get(i3).getName());
            if (arrayList.get(i3).getName().equals("标清") || arrayList.get(i3).getName().equals("Standard Definition")) {
                int i4 = i3 + 1;
                C10624ag.m36660a("ZZZZZTCTT", "clarity=" + i4);
                return i4;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m36377a() {
        return Integer.parseInt(C8915i.f29237c.replace("dd", "")) == 347 ? 60 : 300;
    }
}
