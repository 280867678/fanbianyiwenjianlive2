package com.liulishuo.filedownloader.p268a;

import com.liulishuo.filedownloader.p270c.CustomComponentHolder;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.a.d */
/* loaded from: classes2.dex */
public class RedirectHandler {

    /* renamed from: a */
    private static final int f27142a = 10;

    /* renamed from: b */
    private static final int f27143b = 307;

    /* renamed from: c */
    private static final int f27144c = 308;

    /* renamed from: a */
    private static boolean m14143a(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    /* renamed from: a */
    public static FileDownloadConnection m14142a(Map<String, List<String>> map, FileDownloadConnection bVar, List<String> list) throws IOException, IllegalAccessException {
        int e = bVar.mo6415e();
        String a = bVar.mo6422a(HttpHeaders.HEAD_KEY_LOCATION);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (m14143a(e)) {
            if (a != null) {
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(RedirectHandler.class, "redirect to %s with %d, %s", a, Integer.valueOf(e), arrayList);
                }
                bVar.mo6414f();
                bVar = m14141a(map, a);
                arrayList.add(a);
                bVar.mo6416d();
                e = bVar.mo6415e();
                a = bVar.mo6422a(HttpHeaders.HEAD_KEY_LOCATION);
                i++;
                if (i >= 10) {
                    throw new IllegalAccessException(FileDownloadUtils.m13706a("redirect too many times! %s", arrayList));
                }
            } else {
                throw new IllegalAccessException(FileDownloadUtils.m13706a("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(e), bVar.mo6417c()));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return bVar;
    }

    /* renamed from: a */
    private static FileDownloadConnection m14141a(Map<String, List<String>> map, String str) throws IOException {
        FileDownloadConnection a = CustomComponentHolder.m14049a().m14044a(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                for (String str2 : value) {
                    a.mo6420a(key, str2);
                }
            }
        }
        return a;
    }
}
