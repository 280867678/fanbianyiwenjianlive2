package b.c.a.a;

import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import b.c.a.g.f;
import com.junge.algorithmAide.Activity.AddDynamicClass;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.HookData;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AddDynamicClass f2567b;

    public c(AddDynamicClass addDynamicClass) {
        this.f2567b = addDynamicClass;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String obj = ((EditText) this.f2567b.findViewById(R.id.className)).getText().toString();
        String obj2 = ((EditText) this.f2567b.findViewById(R.id.methodName)).getText().toString();
        String obj3 = ((EditText) this.f2567b.findViewById(R.id.result)).getText().toString();
        String obj4 = ((EditText) this.f2567b.findViewById(R.id.parameterSign)).getText().toString();
        if (obj.equals("")) {
            Toast.makeText(this.f2567b, "Hook了个寂寞", 0).show();
            return;
        }
        if (obj2.equals("") && !this.f2567b.r.isChecked()) {
            Toast.makeText(this.f2567b, "非构造函数函数名不能为空", 0).show();
        }
        if (this.f2567b.r.isChecked()) {
            obj2 = obj.substring(obj.lastIndexOf(".") + 1);
        }
        AddDynamicClass addDynamicClass = this.f2567b;
        boolean isChecked = addDynamicClass.r.isChecked();
        boolean isChecked2 = this.f2567b.s.isChecked();
        Iterator<HookData> it = addDynamicClass.t.iterator();
        boolean z = false;
        while (it.hasNext()) {
            HookData next = it.next();
            if (isChecked) {
                if (next.getClassName().equals(obj) && next.isConstructor()) {
                    z = true;
                }
            } else if (next.getMethodName().equals(obj2) && next.getClassName().equals(obj) && next.getParameterSign().equals(obj4)) {
                z = true;
            }
        }
        if (z) {
            Toast.makeText(addDynamicClass, "该hook信息已添加", 0).show();
            return;
        }
        HookData hookData = new HookData();
        hookData.setParameterSign(obj4);
        hookData.setConstructor(isChecked);
        hookData.setClassName(obj);
        hookData.setMethodName(obj2);
        hookData.setResult(obj3);
        hookData.setIntercept(isChecked2);
        addDynamicClass.t.add(hookData);
        f.c(addDynamicClass.p, addDynamicClass.t);
        addDynamicClass.x();
    }
}
