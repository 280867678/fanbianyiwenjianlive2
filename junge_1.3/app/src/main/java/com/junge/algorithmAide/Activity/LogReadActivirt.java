package com.junge.algorithmAide.Activity;

import a.b.c.j;
import android.os.Bundle;
import android.util.Base64;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import b.a.a.a.a;
import b.b.b.i;
import b.b.b.w.r;
import com.junge.algorithmAide.R;
import com.junge.algorithmAide.bean.CipherData;
import com.junge.algorithmAide.bean.DynamicClassData;
import com.junge.algorithmAide.bean.LogData;
import com.junge.algorithmAide.bean.MessageDigestData;
import com.junge.algorithmAide.bean.ParamData;
import com.junge.algorithmAide.hook.Tools;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class LogReadActivirt extends j {
    public static LogData q;
    public TextView p;

    @Override // a.b.c.j, a.l.a.e, androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_log_read_activirt);
        try {
            x();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void x() {
        String stringExtra = getIntent().getStringExtra("appName");
        ((Toolbar) findViewById(R.id.toolbar)).setTitle(stringExtra + "- " + q.getMethodName());
        this.p = (TextView) findViewById(R.id.logData);
        int type = q.getType();
        if (type == 0) {
            int i = 1;
            String i2 = Tools.i(q.getTime(), new String[0]);
            DynamicClassData dynamicClassData = (DynamicClassData) q.getData();
            Iterator it = ((ArrayList) new i().b(dynamicClassData.getParam(), ArrayList.class)).iterator();
            String str = "";
            while (it.hasNext()) {
                r rVar = (r) it.next();
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("参数");
                sb.append(i);
                sb.append("\n参数类型:");
                r.e c2 = rVar.c("paramType");
                Object obj = null;
                sb.append(c2 != null ? c2.h : null);
                sb.append("\n参数值：");
                r.e c3 = rVar.c("paramvalue");
                if (c3 != null) {
                    obj = c3.h;
                }
                sb.append(obj);
                sb.append("\n");
                str = sb.toString();
                i++;
            }
            ParamData paramData = (ParamData) new i().b(dynamicClassData.getResults(), ParamData.class);
            StringBuilder i3 = a.i("返回结果类型:");
            i3.append(paramData.getParamType());
            i3.append("\n返回结果值：");
            i3.append(paramData.getParamvalue());
            i3.append("\n\n");
            String sb2 = i3.toString();
            TextView textView = this.p;
            textView.setText("时间：" + i2 + "\n\n算法类名：" + dynamicClassData.getClassName() + "\n\n算法方法名：" + dynamicClassData.getMethodName() + "\n\n" + str + "\n\n" + sb2 + "\n\n调用堆栈：" + dynamicClassData.getCallStack());
        } else if (type == 1) {
            String i4 = Tools.i(q.getTime(), new String[0]);
            MessageDigestData messageDigestData = (MessageDigestData) q.getData();
            TextView textView2 = this.p;
            textView2.setText("时间：" + i4 + "\n\n算法名称：" + messageDigestData.getMethodName() + "\n\n算法数据（文本）：" + messageDigestData.getParamText() + "\n\n算法数据（Base64）：" + messageDigestData.getParamBase64() + "\n\n算法结果：" + messageDigestData.getResults() + "\n\n调用堆栈：" + messageDigestData.getCallStack());
        } else if (type == 2 || type == 3 || type == 4) {
            String i5 = Tools.i(q.getTime(), new String[0]);
            CipherData cipherData = (CipherData) q.getData();
            String paramBase64 = cipherData.getParamBase64();
            String str2 = new String(Base64.decode(paramBase64, 0));
            String resultsBase64 = cipherData.getResultsBase64();
            String str3 = new String(Base64.decode(resultsBase64, 0));
            String keyBase64 = cipherData.getKeyBase64();
            String str4 = new String(Base64.decode(keyBase64, 0));
            String ivBase64 = cipherData.getIvBase64();
            String keyType = cipherData.getKeyType();
            String str5 = new String(Base64.decode(ivBase64, 0));
            String methodName = cipherData.getMethodName();
            String str6 = cipherData.getType() == 1 ? "加密算法" : "解密算法";
            TextView textView3 = this.p;
            textView3.setText("时间：" + i5 + "\n\n算法方法名：" + methodName + "\n\n算法类型：" + str6 + "\n\n算法Key类型：" + keyType + "\n\n算法Key（文本）：" + str4 + "\n算法Key（Base64）：" + keyBase64 + "\n\n算法Iv（文本）：" + str5 + "\n算法Iv（Base64）：" + ivBase64 + "\n\n算法内容（文本）：" + str2 + "\n算法内容（Base64）：" + paramBase64 + "\n\n算法结果（文本）：" + str3 + "\n算法结果（Base64）：" + resultsBase64 + "\n\n调用堆栈：" + cipherData.getCallStack());
        }
    }
}
