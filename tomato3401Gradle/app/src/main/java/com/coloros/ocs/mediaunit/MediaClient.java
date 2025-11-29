package com.coloros.ocs.mediaunit;

import android.content.Context;
import android.os.Looper;
import com.coloros.ocs.base.common.api.BaseClient;

/* loaded from: classes2.dex */
public class MediaClient extends BaseClient {
    @Override // com.coloros.ocs.base.common.api.BaseClient
    public String getClientName() {
        return "MEDIA_CLIENT";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaClient(Context context, Looper looper) {
        super(context, looper);
    }
}
