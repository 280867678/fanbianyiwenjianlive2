package b.c.a.a;

import android.app.Dialog;
import b.c.a.e.b;
import com.junge.algorithmAide.bean.DynamicClassData;
import com.junge.algorithmAide.bean.ParamData;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2581b;

    public o(p pVar) {
        this.f2581b = pVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        o.super.afterHookedMethod(methodHookParam);
        Dialog dialog = (Dialog) methodHookParam.thisObject;
        dialog.setCancelable(true);
        String name = dialog.getClass().getName();
        String a2 = this.f2581b.a(dialog.getWindow().getDecorView());
        ArrayList arrayList = new ArrayList();
        String e2 = Tools.e();
        Object[] objArr = {a2};
        arrayList.clear();
        if (objArr.length > 0) {
            for (Object obj : objArr) {
                if (obj != null) {
                    String name2 = obj.getClass().getName();
                    name2.substring(name2.lastIndexOf(".") + 1);
                    arrayList.add(new ParamData(name2, Tools.g(obj)));
                } else {
                    arrayList.add(new ParamData("null", "null"));
                }
            }
        }
        ParamData paramData = new ParamData("void", "void");
        if (b.f2628f != null) {
            b.f2628f.insert(new DynamicClassData(name, "Dialog", paramData, e2, arrayList));
        }
    }
}
