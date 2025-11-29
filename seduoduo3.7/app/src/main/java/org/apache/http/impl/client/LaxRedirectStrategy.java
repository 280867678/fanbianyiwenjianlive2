package org.apache.http.impl.client;

/* loaded from: classes3.dex */
public class LaxRedirectStrategy extends DefaultRedirectStrategy {

    /* renamed from: d */
    public static final LaxRedirectStrategy f43378d = new LaxRedirectStrategy();

    public LaxRedirectStrategy() {
        super(new String[]{"GET", "POST", "HEAD", "DELETE"});
    }
}
