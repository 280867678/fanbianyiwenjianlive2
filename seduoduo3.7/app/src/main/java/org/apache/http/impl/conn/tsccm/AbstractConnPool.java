package org.apache.http.impl.conn.tsccm;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.impl.conn.IdleConnectionHandler;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractConnPool {

    /* renamed from: a */
    public final Log f43773a = LogFactory.m2191c(getClass());

    /* renamed from: c */
    public Set<BasicPoolEntry> f43775c = new HashSet();

    /* renamed from: d */
    public IdleConnectionHandler f43776d = new IdleConnectionHandler();

    /* renamed from: b */
    public final Lock f43774b = new ReentrantLock();
}
