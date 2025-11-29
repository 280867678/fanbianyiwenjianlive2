package org.apache.http.client.methods;

import java.io.IOException;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionReleaseTrigger;

@Deprecated
/* loaded from: classes3.dex */
public interface AbortableHttpRequest {
    /* renamed from: a */
    void mo2007a(ClientConnectionRequest clientConnectionRequest) throws IOException;

    /* renamed from: a */
    void mo2006a(ConnectionReleaseTrigger connectionReleaseTrigger) throws IOException;
}
