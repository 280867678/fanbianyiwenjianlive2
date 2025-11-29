package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMapException;

/* renamed from: com.amap.api.a.a.fr */
/* loaded from: classes.dex */
public abstract class AbstractBasicHandler<T, V> extends AbstractAMapRequest {

    /* renamed from: d */
    protected T f9738d;

    /* renamed from: e */
    protected int f9739e = 1;

    /* renamed from: f */
    protected Context f9740f;

    /* renamed from: g */
    protected String f9741g;

    /* renamed from: c */
    protected abstract V mo14724c(String str) throws AMapException;

    /* renamed from: d */
    protected V mo15105d() {
        return null;
    }

    public AbstractBasicHandler(Context context, T t) {
        m15109a(context, t);
    }

    /* renamed from: a */
    private void m15109a(Context context, T t) {
        this.f9740f = context;
        this.f9738d = t;
        this.f9739e = 1;
        setSoTimeout(30000);
        setConnectionTimeout(30000);
    }

    /* renamed from: b */
    protected V mo15107b(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str == null || "".equals(str)) {
            return null;
        }
        CoreUtil.m15103a(str, this.f9741g);
        return mo14724c(str);
    }

    /* renamed from: a */
    public V m15110a() throws AMapException {
        if (this.f9738d != null) {
            return m15106e();
        }
        return null;
    }

    /* renamed from: e */
    private V m15106e() throws AMapException {
        V v = null;
        int i = 0;
        while (i < this.f9739e) {
            try {
                setProxy(ProxyUtil.m14924a(this.f9740f));
                v = m15108a(makeHttpRequest());
                i = this.f9739e;
            } catch (AMapException e) {
                i++;
                if (i >= this.f9739e) {
                    throw new AMapException(e.m15112a());
                }
            } catch (AMapCoreException e2) {
                i++;
                if (i < this.f9739e) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                        if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                            throw new AMapException("http或socket连接失败 - ConnectionException");
                        }
                        throw new AMapException(e2.m15068a());
                    }
                } else {
                    mo15105d();
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOWN.equals(e2.m15068a()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new AMapException("http或socket连接失败 - ConnectionException");
                    }
                    throw new AMapException(e2.m15068a());
                }
            }
        }
        return v;
    }

    /* renamed from: a */
    private V m15108a(byte[] bArr) throws AMapException {
        return mo15107b(bArr);
    }
}
