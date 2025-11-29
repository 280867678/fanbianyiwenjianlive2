package org.greenrobot.eventbus.p581a;

import org.greenrobot.eventbus.ThreadMode;

/* renamed from: org.greenrobot.eventbus.a.e */
/* loaded from: classes.dex */
public class C21092e {

    /* renamed from: a */
    final String f65477a;

    /* renamed from: b */
    final ThreadMode f65478b;

    /* renamed from: c */
    final Class<?> f65479c;

    /* renamed from: d */
    final int f65480d;

    /* renamed from: e */
    final boolean f65481e;

    public C21092e(String str, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f65477a = str;
        this.f65478b = threadMode;
        this.f65479c = cls;
        this.f65480d = i;
        this.f65481e = z;
    }

    public C21092e(String str, Class<?> cls) {
        this(str, cls, ThreadMode.POSTING, 0, false);
    }

    public C21092e(String str, Class<?> cls, ThreadMode threadMode) {
        this(str, cls, threadMode, 0, false);
    }
}
