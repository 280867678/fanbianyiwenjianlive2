package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapps.unity.Unity;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.unity.ReadableStream */
public class ReadableStream extends Unity {
    Unity.Method read = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.ReadableStream.C15681 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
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
