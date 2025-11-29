package com.liulishuo.filedownloader.p244a;

import com.liulishuo.filedownloader.p246c.CustomComponentHolder;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.a.d */
/* loaded from: classes2.dex */
public class RedirectHandler {

    /* renamed from: a */
    private static final int f24958a = 10;

    /* renamed from: b */
    private static final int f24959b = 307;

    /* renamed from: c */
    private static final int f24960c = 308;

    /* renamed from: a */
    private static boolean m11741a(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    /* renamed from: a */
    public static FileDownloadConnection m11740a(Map<String, List<String>> map, FileDownloadConnection bVar, List<String> list) throws IOException, IllegalAccessException {
        int e = bVar.mo6378e();
        String a = bVar.mo6385a(HttpHeaders.HEAD_KEY_LOCATION);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (m11741a(e)) {
            if (a != null) {
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(RedirectHandler.class, "redirect to %s with %d, %s", a, Integer.valueOf(e), arrayList);
                }
                bVar.mo6377f();
                bVar = m11739a(map, a);
                arrayList.add(a);
                bVar.mo6379d();
                e = bVar.mo6378e();
                a = bVar.mo6385a(HttpHeaders.HEAD_KEY_LOCATION);
                i++;
                if (i >= 10) {
                    throw new IllegalAccessException(FileDownloadUtils.m11304a("redirect too many times! %s", arrayList));
                }
            } else {
                throw new IllegalAccessException(FileDownloadUtils.m11304a("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(e), bVar.mo6380c()));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return bVar;
    }

    /* renamed from: a */
    private static FileDownloadConnection m11739a(Map<String, List<String>> map, String str) throws IOException {
        FileDownloadConnection a = CustomComponentHolder.m11647a().m11642a(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                for (String str2 : value) {
                    a.mo6383a(key, str2);
                }
            }
        }
        return a;
    }
}
