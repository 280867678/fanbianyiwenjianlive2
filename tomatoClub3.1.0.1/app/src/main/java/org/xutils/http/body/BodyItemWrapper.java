package org.xutils.http.body;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class BodyItemWrapper {
    private final Object a;
    private final String b;
    private final String c;

    public BodyItemWrapper(Object obj, String str) {
        this(obj, str, null);
    }

    public String getContentType() {
        return this.c;
    }

    public String getFileName() {
        return this.b;
    }

    public Object getValue() {
        return this.a;
    }

    public BodyItemWrapper(Object obj, String str, String str2) {
        this.a = obj;
        if (TextUtils.isEmpty(str)) {
            this.c = "application/octet-stream";
        } else {
            this.c = str;
        }
        this.b = str2;
    }
}
