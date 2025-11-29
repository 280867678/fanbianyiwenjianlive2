package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.analytics.data.PersistentLoader;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;

public class PersistentSessionIntervalTime extends PersistentIdentity<Integer> {
    public PersistentSessionIntervalTime(Future<SharedPreferences> future) {
        super(future, PersistentLoader.PersistentName.APP_SESSION_TIME, new PersistentIdentity.PersistentSerializer<Integer>() {
            /* class com.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime.AnonymousClass1 */

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Integer load(String str) {
                return Integer.valueOf(str);
            }

            public String save(Integer num) {
                return num == null ? "" : num.toString();
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Integer create() {
                return Integer.valueOf((int) HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT);
            }
        });
    }
}
