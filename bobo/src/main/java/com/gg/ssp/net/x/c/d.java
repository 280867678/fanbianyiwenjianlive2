package com.gg.ssp.net.x.c;

import android.text.TextUtils;

/* compiled from: HttpException */
public class d extends a {
    private static final long serialVersionUID = 1;
    private int a;
    private String b;
    private String c;
    private String d;

    public d(int i, String str) {
        super(str);
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        String str = this.b;
        return str == null ? String.valueOf(this.a) : str;
    }

    public String getMessage() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        return super.getMessage();
    }

    public String c() {
        return this.d;
    }

    public void a(String str) {
        this.d = str;
    }

    public String toString() {
        return "errorCode: " + b() + ", msg: " + getMessage() + ", result: " + this.d;
    }
}
