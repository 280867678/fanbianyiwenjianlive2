package com.wilbur.clingdemo.p438c;

import java.util.HashMap;
import org.fourthline.cling.support.model.WriteStatus;
import org.fourthline.cling.support.model.container.Container;

/* renamed from: com.wilbur.clingdemo.c.c */
/* loaded from: classes5.dex */
public class C16613c {

    /* renamed from: a */
    public static final String f52201a = "0";

    /* renamed from: b */
    public static final String f52202b = "1";

    /* renamed from: c */
    public static final String f52203c = "2";

    /* renamed from: d */
    public static final String f52204d = "3";

    /* renamed from: e */
    public static final String f52205e = "4";

    /* renamed from: f */
    public static final String f52206f = "video-item-";

    /* renamed from: g */
    public static final String f52207g = "audio-item-";

    /* renamed from: h */
    public static final String f52208h = "image-item-";

    /* renamed from: i */
    private static HashMap<String, C16612b> f52209i = new HashMap<>();

    /* renamed from: j */
    private static C16612b f52210j = m22219a();

    /* renamed from: a */
    protected static C16612b m22219a() {
        Container container = new Container();
        container.setId("0");
        container.setParentID("-1");
        container.setTitle("GNaP MediaServer root directory");
        container.setCreator("GNaP Media Server");
        container.setRestricted(true);
        container.setSearchable(true);
        container.setWriteStatus(WriteStatus.NOT_WRITABLE);
        container.setChildCount(0);
        C16612b bVar = new C16612b("0", container);
        f52209i.put("0", bVar);
        return bVar;
    }

    /* renamed from: b */
    public static C16612b m22216b() {
        return f52210j;
    }

    /* renamed from: a */
    public static C16612b m22218a(String str) {
        if (f52209i.containsKey(str)) {
            return f52209i.get(str);
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m22215b(String str) {
        return f52209i.containsKey(str);
    }

    /* renamed from: a */
    public static void m22217a(String str, C16612b bVar) {
        f52209i.put(str, bVar);
    }
}
