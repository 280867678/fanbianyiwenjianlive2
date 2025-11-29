package org.seamless.util.p597c;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Handler;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.seamless.util.c.a */
/* loaded from: classes.dex */
public class C21470a {

    /* renamed from: a */
    public static final String f66341a = "default-logging.properties";

    /* renamed from: a */
    public static void m1320a() throws Exception {
        m1319a((InputStream) null);
    }

    /* renamed from: a */
    public static void m1319a(InputStream inputStream) throws Exception {
        if (System.getProperty("java.util.logging.config.file") == null) {
            if (inputStream == null) {
                inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(f66341a);
            }
            if (inputStream != null) {
                ArrayList arrayList = new ArrayList();
                LogManager.getLogManager().readConfiguration(m1318a(inputStream, arrayList));
                m1316a(m1317a(arrayList));
            }
        }
    }

    /* renamed from: a */
    public static Handler[] m1317a(List<String> list) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            arrayList.add((Handler) Thread.currentThread().getContextClassLoader().loadClass(str).newInstance());
        }
        return (Handler[]) arrayList.toArray(new Handler[arrayList.size()]);
    }

    /* renamed from: a */
    public static InputStream m1318a(InputStream inputStream, List<String> list) throws IOException {
        Properties properties = new Properties();
        properties.load(inputStream);
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList();
        for (Map.Entry entry : properties.entrySet()) {
            if (entry.getKey().equals("handlers")) {
                arrayList.add(entry.getValue().toString());
            } else {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append("\n");
            }
        }
        for (String str : arrayList) {
            for (String str2 : str.trim().split(ConstantUtils.PLACEHOLDER_STR_ONE)) {
                list.add(str2.trim());
            }
        }
        return new ByteArrayInputStream(sb.toString().getBytes(C20975u.f65395d));
    }

    /* renamed from: a */
    public static void m1316a(Handler... handlerArr) {
        Logger logger = LogManager.getLogManager().getLogger("");
        for (Handler handler : logger.getHandlers()) {
            logger.removeHandler(handler);
        }
        for (Handler handler2 : handlerArr) {
            if (handler2 != null) {
                LogManager.getLogManager().getLogger("").addHandler(handler2);
            }
        }
    }
}
