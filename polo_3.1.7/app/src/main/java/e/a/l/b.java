package e.a.l;

import com.amazonaws.AmazonClientException;
import com.amazonaws.util.ClassLoaderHelper;
import e.a.w.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HandlerChainFactory.java */
/* loaded from: classes.dex */
public class b {
    public List<c> a(String str) {
        return a(str, c.class);
    }

    public List<c> b(String str) {
        return a(str, e.class);
    }

    public final List<c> a(String str, Class<?> cls) {
        Throwable th;
        Exception e2;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                InputStream resourceAsStream = getClass().getResourceAsStream(str);
                if (resourceAsStream == null) {
                    return arrayList;
                }
                bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, m.f7853a));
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
                            } else if (cls == c.class) {
                                arrayList.add((c) newInstance);
                            } else if (cls == e.class) {
                                arrayList.add(c.a((e) newInstance));
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        throw new AmazonClientException("Unable to instantiate request handler chain for client: " + e2.getMessage(), e2);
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
        } catch (Exception e4) {
            e2 = e4;
        }
    }
}
