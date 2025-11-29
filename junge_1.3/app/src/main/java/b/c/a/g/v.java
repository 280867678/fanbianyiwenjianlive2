package b.c.a.g;

import android.app.Activity;
import b.c.a.e.b;
import com.junge.algorithmAide.bean.DynamicClassData;
import com.junge.algorithmAide.bean.ParamData;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class v extends XC_MethodHook {
    public v(t tVar) {
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Activity activity = (Activity) methodHookParam.thisObject;
        if (activity.isTaskRoot()) {
            ArrayList arrayList = new ArrayList();
            String name = activity.getClass().getName();
            arrayList.clear();
            ParamData paramData = new ParamData("void", "void");
            String e2 = Tools.e();
            if (b.f2628f != null) {
                b.f2628f.insert(new DynamicClassData(name, "已拦截-结束程序-finish", paramData, e2, arrayList));
            }
            methodHookParam.setResult((Object) null);
        }
    }
}
