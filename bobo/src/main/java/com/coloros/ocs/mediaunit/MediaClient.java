package com.coloros.ocs.mediaunit;

import android.content.Context;
import android.os.Looper;
import com.coloros.ocs.base.common.api.BaseClient;
import com.coloros.ocs.base.common.constant.CapabilityConstants;

public class MediaClient extends BaseClient {
    @Override // com.coloros.ocs.base.common.api.BaseClient
    public String getClientName() {
        return CapabilityConstants.MEDIA_CLIENT;
    }

    @Override // com.coloros.ocs.base.common.api.Api.Client
    public boolean requiresColorService() {
        return false;
    }

    protected MediaClient(Context context, Looper looper) {
        super(context, looper);
    }
}
