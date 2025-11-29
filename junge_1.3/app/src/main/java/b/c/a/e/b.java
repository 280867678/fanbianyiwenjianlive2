package b.c.a.e;

import com.junge.algorithmAide.bean.DynamicClassData;
import com.junge.algorithmAide.bean.ParamData;
import com.junge.algorithmAide.db.DynamicClassDataDao;
import com.junge.algorithmAide.hook.Tools;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b {

    /* renamed from: f  reason: collision with root package name */
    public static DynamicClassDataDao f2628f;

    /* renamed from: a  reason: collision with root package name */
    public String f2629a;

    /* renamed from: b  reason: collision with root package name */
    public String f2630b;

    /* renamed from: c  reason: collision with root package name */
    public String f2631c;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<ParamData> f2632d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public ParamData f2633e;

    public void a() {
        if (f2628f != null) {
            f2628f.insert(new DynamicClassData(this.f2629a, this.f2630b, this.f2633e, this.f2631c, this.f2632d));
        }
    }

    public void b(Object... objArr) {
        this.f2632d.clear();
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                if (obj != null) {
                    String name = obj.getClass().getName();
                    name.substring(name.lastIndexOf(".") + 1);
                    this.f2632d.add(new ParamData(name, Tools.g(obj)));
                } else {
                    this.f2632d.add(new ParamData("null", "null"));
                }
            }
        }
    }

    public void c(Object obj) {
        String str;
        String str2 = "void";
        if (obj == null) {
            str = str2;
        } else {
            str2 = obj.getClass().getName();
            str = Tools.g(obj);
        }
        this.f2633e = new ParamData(str2, str);
    }
}
