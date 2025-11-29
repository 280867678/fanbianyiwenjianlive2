package com.gen.mh.webapp_extensions.unity;

import android.util.Base64;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class WritableStream extends Unity {
    Method finish = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            WritableStream.this.onFinish();
            methodCallback.run("success");
        }
    };
    Method write = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = WritableStream.this.onWriteData(Base64.decode(((ArrayList) objArr[0]).get(0).toString(), 0));
            Map hashMap = new HashMap();
            hashMap.put("success", Boolean.valueOf(true));
            hashMap.put("ret", Integer.valueOf(objArr));
            methodCallback.run(hashMap);
        }
    };

    public void onFinish() {
    }

    public int onWriteData(byte[] bArr) {
        return -1;
    }

    public WritableStream() {
        registerMethod("write", this.write);
        registerMethod("finish", this.finish);
    }
}
