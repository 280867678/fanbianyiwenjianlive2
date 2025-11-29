package org.eclipse.jetty.client.security;

/* loaded from: classes12.dex */
public interface Realm {
    String getCredentials();

    String getId();

    String getPrincipal();
}
