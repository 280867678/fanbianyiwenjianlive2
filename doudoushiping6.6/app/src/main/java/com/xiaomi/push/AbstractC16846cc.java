package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.cc */
/* loaded from: classes5.dex */
public abstract class AbstractC16846cc {

    /* renamed from: com.xiaomi.push.cc$a */
    /* loaded from: classes5.dex */
    public static class C16847a extends AbstractC16845cb {
        public C16847a() {
            super(1);
        }

        @Override // com.xiaomi.push.AbstractC16845cb
        /* renamed from: b */
        public String mo21148b(Context context, String str, List<AbstractC16789al> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                for (AbstractC16789al alVar : list) {
                    buildUpon.appendQueryParameter(alVar.mo21413a(), alVar.mo21412b());
                }
                url = new URL(buildUpon.toString());
            }
            return C16790am.m21408a(context, url);
        }
    }

    /* renamed from: a */
    static int m21155a(int i, int i2) {
        return (((i2 + 243) / 1448) * Opcodes.LONG_TO_INT) + 1080 + i + i2;
    }

    /* renamed from: a */
    static int m21154a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * Opcodes.LONG_TO_INT) + 1011 + i2 + i + i3;
    }

    /* renamed from: a */
    private static int m21151a(AbstractC16845cb cbVar, String str, List<AbstractC16789al> list, String str2) {
        if (cbVar.m21157a() == 1) {
            return m21155a(str.length(), m21150a(str2));
        }
        if (cbVar.m21157a() != 2) {
            return -1;
        }
        return m21154a(str.length(), m21149a(list), m21150a(str2));
    }

    /* renamed from: a */
    static int m21150a(String str) {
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
    static int m21149a(List<AbstractC16789al> list) {
        int i = 0;
        for (AbstractC16789al alVar : list) {
            if (!TextUtils.isEmpty(alVar.mo21413a())) {
                i += alVar.mo21413a().length();
            }
            if (!TextUtils.isEmpty(alVar.mo21412b())) {
                i += alVar.mo21412b().length();
            }
        }
        return i * 2;
    }

    /* renamed from: a */
    public static String m21153a(Context context, String str, List<AbstractC16789al> list) {
        return m21152a(context, str, list, new C16847a(), true);
    }

    /* renamed from: a */
    public static String m21152a(Context context, String str, List<AbstractC16789al> list, AbstractC16845cb cbVar, boolean z) {
        C16834bu buVar;
        String str2;
        String str3;
        IOException e;
        if (C16790am.m21398c(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    C16834bu a = C16838by.m21236a().m21233a(str);
                    if (a != null) {
                        arrayList = a.m21262a(str);
                    }
                    buVar = a;
                } else {
                    buVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                Iterator<String> it2 = arrayList.iterator();
                String str4 = null;
                while (it2.hasNext()) {
                    String next = it2.next();
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                    } catch (IOException e2) {
                        e = e2;
                        str3 = str4;
                    }
                    if (!cbVar.m21156a(context, next, arrayList2)) {
                        break;
                    }
                    str3 = cbVar.mo21148b(context, next, arrayList2);
                    try {
                    } catch (IOException e3) {
                        e = e3;
                    }
                    if (TextUtils.isEmpty(str3)) {
                        if (buVar != null) {
                            str2 = str3;
                            try {
                                buVar.m21259a(next, System.currentTimeMillis() - currentTimeMillis, m21151a(cbVar, next, arrayList2, str3), null);
                            } catch (IOException e4) {
                                e = e4;
                                str3 = str2;
                            }
                        } else {
                            str2 = str3;
                        }
                        str4 = str2;
                    } else if (buVar == null) {
                        return str3;
                    } else {
                        try {
                            buVar.m21260a(next, System.currentTimeMillis() - currentTimeMillis, m21151a(cbVar, next, arrayList2, str3));
                            return str3;
                        } catch (IOException e5) {
                            e = e5;
                        }
                    }
                    if (buVar != null) {
                        str2 = str3;
                        buVar.m21259a(next, System.currentTimeMillis() - currentTimeMillis, m21151a(cbVar, next, arrayList2, str3), e);
                    } else {
                        str2 = str3;
                    }
                    e.printStackTrace();
                    str4 = str2;
                }
                return str4;
            } catch (MalformedURLException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }
}
