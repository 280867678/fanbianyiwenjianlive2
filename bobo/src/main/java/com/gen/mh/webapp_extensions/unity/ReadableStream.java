package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapps.unity.Unity;
import java.util.Map;

public class ReadableStream extends Unity {
    Unity.Method read = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.ReadableStream.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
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
