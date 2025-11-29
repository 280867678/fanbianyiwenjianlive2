package com.coloros.ocs.mediaunit;

import android.content.Context;
import android.os.Looper;
import com.coloros.ocs.base.common.api.Api.AbstractClientBuilder;
import com.coloros.ocs.base.common.api.Api.Client;
import com.coloros.ocs.base.internal.ClientSettings;

public class MediaClientBuilder extends AbstractClientBuilder {
    public Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj) {
        return new MediaClient(context, looper);
    }
}
