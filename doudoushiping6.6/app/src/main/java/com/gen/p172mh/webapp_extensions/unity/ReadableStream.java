package com.gen.p172mh.webapp_extensions.unity;

import com.gen.p172mh.webapps.unity.Unity;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.unity.ReadableStream */
/* loaded from: classes4.dex */
public class ReadableStream extends Unity {
    Unity.Method read = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.ReadableStream.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            methodCallback.run(ReadableStream.this.inputData());
        }
    };

    public void complete() {
    }

    public Map inputData() {
        return null;
    }

    public ReadableStream() {
        registerMethod("read", this.read);
    }
}
