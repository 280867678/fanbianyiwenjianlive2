package org.xutils.http.body;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class BodyItemWrapper {

    /* renamed from: a */
    private final Object f66941a;

    /* renamed from: b */
    private final String f66942b;

    /* renamed from: c */
    private final String f66943c;

    public BodyItemWrapper(Object obj, String str) {
        this(obj, str, null);
    }

    public BodyItemWrapper(Object obj, String str, String str2) {
        this.f66941a = obj;
        if (TextUtils.isEmpty(str)) {
            this.f66943c = "application/octet-stream";
        } else {
            this.f66943c = str;
        }
        this.f66942b = str2;
    }

    public Object getValue() {
        return this.f66941a;
    }

    public String getFileName() {
        return this.f66942b;
    }

    public String getContentType() {
        return this.f66943c;
    }
}
