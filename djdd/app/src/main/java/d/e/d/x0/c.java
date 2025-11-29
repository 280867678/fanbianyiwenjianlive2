package d.e.d.x0;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.duoduo.data.model.l;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.p;
import com.duoduo.util.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: LyricProject.java */
/* loaded from: classes.dex */
public class c {
    public static final int DEFAULT_INDEX = -1;
    public static final int EMPTY_COUNT = 4;

    /* renamed from: a  reason: collision with root package name */
    public int f9228a;

    /* renamed from: b  reason: collision with root package name */
    public String f9229b;

    /* renamed from: c  reason: collision with root package name */
    public int f9230c;

    /* renamed from: d  reason: collision with root package name */
    public String f9231d;

    /* renamed from: e  reason: collision with root package name */
    public List<l> f9232e;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9235h;

    /* renamed from: i  reason: collision with root package name */
    public String f9236i;

    /* renamed from: f  reason: collision with root package name */
    public int f9233f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f9234g = 0;

    /* renamed from: j  reason: collision with root package name */
    public boolean f9237j = false;

    public static String b(int i2) {
        return i.a(21) + "Lyric_" + i2 + ".proj";
    }

    private boolean m() {
        int i2 = 0;
        int i3 = 0;
        for (l lVar : this.f9232e) {
            if (lVar.f3653a != null) {
                i2++;
                if (lVar.f3654b != 0) {
                    i3++;
                }
            }
        }
        return i2 > 15 && i3 == i2;
    }

    public void a() {
        String[] split = this.f9231d.split("\n");
        int i2 = 0;
        for (String str : split) {
            if (str == null || str.trim().length() == 0) {
                i2++;
            }
        }
        if (i2 * 3 > split.length) {
            j();
        }
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        for (l lVar : this.f9232e) {
            if (lVar.f3653a != null) {
                sb.append(lVar.a());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    public String d() {
        return i.a(21) + "Res_" + this.f9228a + ".dat";
    }

    public int e() {
        List<l> list = this.f9232e;
        if (list == null || list.size() <= 8) {
            return 0;
        }
        return this.f9232e.size() - 8;
    }

    public boolean f() {
        return p.p(d());
    }

    public boolean g() {
        this.f9235h = m();
        return this.f9235h;
    }

    public boolean h() {
        return true;
    }

    public void i() {
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        for (String str : this.f9231d.split("\\\n")) {
            arrayList.add(a(str));
        }
        a(arrayList);
        if (arrayList.size() > 8 && ((l) arrayList.get(4)).f3654b == 0) {
            ((l) arrayList.get(4)).f3654b = 1L;
        }
        this.f9232e = arrayList;
    }

    public void j() {
        this.f9231d = this.f9231d.replaceAll("\n\n", "\n").replaceAll("\n\n", "\n");
    }

    public void k() {
        try {
            p.e(a(this.f9228a), b());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void l() {
        try {
            p.e(b(this.f9228a), JSON.toJSONString(this, new SimplePropertyPreFilter(c.class, new String[0]), new SerializerFeature[0]));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        for (l lVar : this.f9232e) {
            String str = lVar.f3653a;
            if (str != null) {
                if (hashMap.containsKey(str)) {
                    ((List) hashMap.get(lVar.f3653a)).add(Long.valueOf(lVar.f3654b));
                } else {
                    arrayList2.add(lVar.f3653a);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Long.valueOf(lVar.f3654b));
                    arrayList.add(arrayList3);
                    hashMap.put(lVar.f3653a, arrayList3);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            List list = (List) arrayList.get(i2);
            String str2 = (String) arrayList2.get(i2);
            if (!k0.e(str2) || list.size() < arrayList2.size() / 2) {
                sb.append(l.a(list, str2));
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    private l a(String str) {
        l lVar = new l();
        lVar.f3655c = false;
        String trim = str.trim();
        Matcher matcher = Pattern.compile("((\\[\\d\\d:\\d\\d\\.\\d\\d\\])+)(.*)").matcher(trim);
        if (!matcher.matches()) {
            matcher = Pattern.compile("((\\[\\d\\d:\\d\\d\\.\\d\\d\\d\\])+)(.*)").matcher(trim);
            if (!matcher.matches()) {
                lVar.f3653a = trim;
                return lVar;
            }
        }
        String group = matcher.group(1);
        lVar.f3653a = matcher.group(3);
        int i2 = 10;
        Matcher matcher2 = Pattern.compile("\\[(\\d\\d):(\\d\\d)\\.(\\d\\d)\\]").matcher(group);
        if (!matcher2.matches()) {
            matcher2 = Pattern.compile("\\[(\\d\\d):(\\d\\d)\\.(\\d\\d\\d)\\]").matcher(group);
            i2 = 1;
        }
        if (matcher2.find()) {
            lVar.f3654b = (Long.parseLong(matcher2.group(1)) * t.T_MS_MINUTE) + (Long.parseLong(matcher2.group(2)) * 1000) + (Long.parseLong(matcher2.group(3)) * i2);
        }
        return lVar;
    }

    private static void a(List<l> list) {
        for (int i2 = 4; i2 > 0; i2--) {
            list.add(new l());
        }
    }

    public static String a(int i2) {
        return i.a(4) + "Maker_" + i2 + ".lrc";
    }
}
