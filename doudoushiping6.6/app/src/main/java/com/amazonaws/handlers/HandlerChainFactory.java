package com.amazonaws.handlers;

import com.amazonaws.AmazonClientException;
import com.amazonaws.util.ClassLoaderHelper;
import com.amazonaws.util.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HandlerChainFactory {
    /* renamed from: a */
    public List<RequestHandler2> m66017a(String str) {
        return m66016a(str, RequestHandler.class);
    }

    /* renamed from: b */
    public List<RequestHandler2> m66015b(String str) {
        return m66016a(str, RequestHandler2.class);
    }

    /* renamed from: a */
    private List<RequestHandler2> m66016a(String str, Class<?> cls) {
        Throwable th;
        Exception e;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                InputStream resourceAsStream = getClass().getResourceAsStream(str);
                if (resourceAsStream == null) {
                    return arrayList;
                }
                bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, StringUtils.f9201a));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                            return arrayList;
                        }
                        String trim = readLine.trim();
                        if (!"".equals(trim)) {
                            Object newInstance = ClassLoaderHelper.loadClass(trim, cls, getClass()).newInstance();
                            if (!cls.isInstance(newInstance)) {
                                throw new AmazonClientException("Unable to instantiate request handler chain for client.  Listed request handler ('" + trim + "') does not implement the " + cls + " API.");
                            } else if (cls == RequestHandler2.class) {
                                arrayList.add((RequestHandler2) newInstance);
                            } else if (cls == RequestHandler.class) {
                                arrayList.add(RequestHandler2.m66011a((RequestHandler) newInstance));
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        throw new AmazonClientException("Unable to instantiate request handler chain for client: " + e.getMessage(), e);
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
