package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.cw */
/* loaded from: classes2.dex */
public abstract class AbstractC6392cw {

    /* renamed from: com.xiaomi.push.cw$a */
    /* loaded from: classes2.dex */
    public static class C6393a extends AbstractC6391cv {
        public C6393a() {
            super(1);
        }

        @Override // com.xiaomi.push.AbstractC6391cv
        /* renamed from: a */
        public String mo2321a(Context context, String str, List<AbstractC6336bf> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                for (AbstractC6336bf bfVar : list) {
                    buildUpon.appendQueryParameter(bfVar.mo2580a(), bfVar.mo2579b());
                }
                url = new URL(buildUpon.toString());
            }
            return C6337bg.m2572a(context, url);
        }
    }

    /* renamed from: a */
    static int m2328a(int i, int i2) {
        return (((i2 + 243) / 1448) * MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL) + 1080 + i + i2;
    }

    /* renamed from: a */
    static int m2327a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL) + 1011 + i2 + i + i3;
    }

    /* renamed from: a */
    private static int m2324a(AbstractC6391cv cvVar, String str, List<AbstractC6336bf> list, String str2) {
        if (cvVar.m2330a() == 1) {
            return m2328a(str.length(), m2323a(str2));
        }
        if (cvVar.m2330a() != 2) {
            return -1;
        }
        return m2327a(str.length(), m2322a(list), m2323a(str2));
    }

    /* renamed from: a */
    static int m2323a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* renamed from: a */
    static int m2322a(List<AbstractC6336bf> list) {
        int i = 0;
        for (AbstractC6336bf bfVar : list) {
            if (!TextUtils.isEmpty(bfVar.mo2580a())) {
                i += bfVar.mo2580a().length();
            }
            if (!TextUtils.isEmpty(bfVar.mo2579b())) {
                i += bfVar.mo2579b().length();
            }
        }
        return i * 2;
    }

    /* renamed from: a */
    public static String m2326a(Context context, String str, List<AbstractC6336bf> list) {
        return m2325a(context, str, list, new C6393a(), true);
    }

    /* renamed from: a */
    public static String m2325a(Context context, String str, List<AbstractC6336bf> list, AbstractC6391cv cvVar, boolean z) {
        C6382co coVar;
        String str2;
        IOException e;
        if (C6337bg.m2563b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    C6382co a = C6386cs.m2360a().m2353a(str);
                    if (a != null) {
                        arrayList = a.m2383a(str);
                    }
                    coVar = a;
                } else {
                    coVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                Iterator<String> it2 = arrayList.iterator();
                String str3 = null;
                while (it2.hasNext()) {
                    String next = it2.next();
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        str2 = str3;
                    }
                    if (!cvVar.m2329a(context, next, (List<AbstractC6336bf>) arrayList2)) {
                        break;
                    }
                    str2 = cvVar.mo2321a(context, next, (List<AbstractC6336bf>) arrayList2);
                    try {
                    } catch (IOException e3) {
                        e = e3;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (coVar == null) {
                            return str2;
                        }
                        try {
                            coVar.m2380a(next, System.currentTimeMillis() - currentTimeMillis, m2324a(cvVar, next, arrayList2, str2));
                            return str2;
                        } catch (IOException e4) {
                            e = e4;
                        }
                    } else if (coVar != null) {
                        str3 = str2;
                        try {
                            coVar.m2379a(next, System.currentTimeMillis() - currentTimeMillis, m2324a(cvVar, next, arrayList2, str2), null);
                        } catch (IOException e5) {
                            e = e5;
                            str2 = str3;
                        }
                    } else {
                        str3 = str2;
                    }
                    if (coVar != null) {
                        str3 = str2;
                        coVar.m2379a(next, System.currentTimeMillis() - currentTimeMillis, m2324a(cvVar, next, arrayList2, str2), e);
                    } else {
                        str3 = str2;
                    }
                    e.printStackTrace();
                }
                return str3;
            } catch (MalformedURLException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }
}
