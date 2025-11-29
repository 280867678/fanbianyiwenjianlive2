package org.apache.http.impl.conn;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpConnection;

@Deprecated
/* loaded from: classes3.dex */
public class IdleConnectionHandler {

    /* renamed from: a */
    public final Log f43703a = LogFactory.m2191c(IdleConnectionHandler.class);

    /* renamed from: b */
    public final Map<HttpConnection, TimeValues> f43704b = new HashMap();

    /* loaded from: classes3.dex */
    private static class TimeValues {
    }
}
