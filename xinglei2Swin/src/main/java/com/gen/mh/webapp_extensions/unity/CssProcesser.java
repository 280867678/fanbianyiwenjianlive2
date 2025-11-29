package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CssProcesser extends Unity {
    Method process = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = ((List) objArr[0]).get(0);
            String str = null;
            objArr = objArr instanceof Map ? (Map) objArr : objArr instanceof ArrayList ? (Map) ((ArrayList) objArr).get(0) : null;
            String str2 = "n";
            if (objArr.containsKey(str2)) {
                str = (String) objArr.get(str2);
            }
            String str3 = str;
            str2 = "p";
            if (objArr.containsKey(str2)) {
                String str4 = (String) objArr.get(str2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("http://");
                stringBuilder.append(ResourcesLoader.WORK_HOST);
                stringBuilder.append("/index.html");
                try {
                    URL url = new URL(Utils.getRealPath(stringBuilder.toString(), str4));
                    objArr = new StringBuilder();
                    objArr.append(CssProcesser.this.getWebViewFragment().getWorkPath());
                    objArr.append(url.getPath().replace(CssProcesser.this.getWebViewFragment().getWorkHost(), ""));
                    String stringBuilder2 = objArr.toString();
                    objArr = Utils.processWithFilePath(str3, new String(Utils.loadData(stringBuilder2, ENCODE_TYPE.WORK, CssProcesser.this.getWebViewFragment().getWACrypto())), CssProcesser.this.getWebViewFragment().getWACrypto().getWorkCrypto(), CssProcesser.this.getWebViewFragment().getWorkPath(), stringBuilder2);
                    Logger.i(objArr);
                    methodCallback.run(objArr);
                } catch (MethodCallback methodCallback2) {
                    methodCallback2.printStackTrace();
                }
                return;
            }
            methodCallback2.run("fail");
        }
    };

    public CssProcesser() {
        registerMethod(Application.process, this.process);
    }
}
