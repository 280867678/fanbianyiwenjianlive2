package com.coloros.ocs.mediaunit;

import android.content.Context;
import android.os.Looper;
import com.coloros.ocs.base.common.api.BaseClient;

public class MediaClient extends BaseClient {
    @Override // com.coloros.ocs.base.common.api.BaseClient
    public String getClientName() {
        return "MEDIA_CLIENT";
    }

    protected MediaClient(Context context, Looper looper) {
        super(context, looper);
    }
}
