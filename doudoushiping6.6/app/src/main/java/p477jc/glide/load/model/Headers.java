package p477jc.glide.load.model;

import java.util.Collections;
import java.util.Map;
import p477jc.glide.load.model.LazyHeaders;

/* renamed from: jc.glide.load.model.Headers */
/* loaded from: classes3.dex */
public interface Headers {
    @Deprecated
    public static final Headers NONE = new Headers() { // from class: jc.glide.load.model.Headers.1
        @Override // p477jc.glide.load.model.Headers
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    };
    public static final Headers DEFAULT = new LazyHeaders.Builder().build();

    Map<String, String> getHeaders();
}
