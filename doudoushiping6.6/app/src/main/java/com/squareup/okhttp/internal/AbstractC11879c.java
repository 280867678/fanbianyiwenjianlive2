package com.squareup.okhttp.internal;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* renamed from: com.squareup.okhttp.internal.c */
/* loaded from: classes5.dex */
public interface AbstractC11879c {

    /* renamed from: a */
    public static final AbstractC11879c f40369a = new AbstractC11879c() { // from class: com.squareup.okhttp.internal.c.1
        @Override // com.squareup.okhttp.internal.AbstractC11879c
        /* renamed from: a */
        public InetAddress[] mo32407a(String str) throws UnknownHostException {
            if (str != null) {
                return InetAddress.getAllByName(str);
            }
            throw new UnknownHostException("host == null");
        }
    };

    /* renamed from: a */
    InetAddress[] mo32407a(String str) throws UnknownHostException;
}
