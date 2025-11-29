package com.gen.mh.webapp_extensions.unity;

import android.util.Base64;
import com.gen.mh.webapps.unity.Unity;
import java.util.ArrayList;
import java.util.HashMap;

public class WritableStream extends Unity {
    Unity.Method finish = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.WritableStream.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            WritableStream.this.onFinish();
            methodCallback.run("success");
        }
    };
    Unity.Method write = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.WritableStream.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            int onWriteData = WritableStream.this.onWriteData(Base64.decode(((ArrayList) objArr[0]).get(0).toString(), 0));
            HashMap hashMap = new HashMap();
            hashMap.put("success", true);
            hashMap.put("ret", Integer.valueOf(onWriteData));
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
