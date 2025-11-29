package d.e.d.h1;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: HotKeyManager.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static List<String> f8673a = new ArrayList();

    public static List<String> a() {
        if (f8673a.size() == 0) {
            f8673a.add("伤感");
            f8673a.add("英文");
            f8673a.add("社会摇");
            f8673a.add("喊麦");
            f8673a.add("小苹果");
            f8673a.add("江南style");
            f8673a.add("夜店");
            f8673a.add("爸爸去哪儿");
            f8673a.add("哥想找老婆");
            f8673a.add("犯错");
            f8673a.add("爱情买卖");
            f8673a.add("伤不起");
            f8673a.add("最炫民族风");
            f8673a.add("男人就是累");
            f8673a.add("超嗨");
            f8673a.add("车载");
        }
        return f8673a;
    }

    public static ArrayList<String> a(JSONObject jSONObject) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("List");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add(jSONArray.opt(i2).toString());
            }
            return arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
