package com.facebook.stetho.inspector.network;

import java.io.IOException;
import javax.annotation.Nullable;

public interface NetworkEventReporter$InspectorRequest extends NetworkEventReporter$InspectorRequestCommon {
    @Nullable
    byte[] body() throws IOException;

    @Nullable
    Integer friendlyNameExtra();

    String method();

    String url();
}
