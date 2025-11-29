package com.gg.ssp.net.x.c;

import java.io.IOException;

/* compiled from: BaseException */
public class a extends IOException {
    private static final long serialVersionUID = 1;

    public a() {
    }

    public a(String str) {
        super(str);
    }

    public a(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public a(Throwable th) {
        super(th.getMessage());
        initCause(th);
    }
}
