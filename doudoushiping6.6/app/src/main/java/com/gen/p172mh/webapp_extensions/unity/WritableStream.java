package com.gen.p172mh.webapp_extensions.unity;

import android.util.Base64;
import com.gen.p172mh.webapps.unity.Unity;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapp_extensions.unity.WritableStream */
/* loaded from: classes4.dex */
public class WritableStream extends Unity {
    Unity.Method write = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.WritableStream.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            int onWriteData = WritableStream.this.onWriteData(Base64.decode(((ArrayList) objArr[0]).get(0).toString(), 0));
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            hashMap.put("ret", Integer.valueOf(onWriteData));
            methodCallback.run(hashMap);
        }
    };
    Unity.Method finish = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.WritableStream.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            WritableStream.this.onFinish();
            methodCallback.run(C16398a.f51290X);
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
