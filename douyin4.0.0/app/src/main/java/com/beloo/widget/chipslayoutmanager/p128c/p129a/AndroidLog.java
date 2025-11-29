package com.beloo.widget.chipslayoutmanager.p128c.p129a;

import android.util.Log;

/* renamed from: com.beloo.widget.chipslayoutmanager.c.a.a */
/* loaded from: classes.dex */
class AndroidLog implements LogWrapper {
    AndroidLog() {
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.LogWrapper
    /* renamed from: a */
    public int mo32026a(String str, String str2) {
        return Log.d(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.LogWrapper
    /* renamed from: b */
    public int mo32025b(String str, String str2) {
        return Log.v(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.LogWrapper
    /* renamed from: c */
    public int mo32024c(String str, String str2) {
        return Log.w(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.LogWrapper
    /* renamed from: d */
    public int mo32023d(String str, String str2) {
        return Log.i(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.p128c.p129a.LogWrapper
    /* renamed from: e */
    public int mo32022e(String str, String str2) {
        return Log.e(str, str2);
    }
}
