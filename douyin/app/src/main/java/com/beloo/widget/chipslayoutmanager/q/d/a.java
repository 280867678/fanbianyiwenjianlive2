package com.beloo.widget.chipslayoutmanager.q.d;

import android.util.Log;

/* compiled from: AndroidLog.java */
/* loaded from: classes.dex */
class a implements f {
    a() {
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.f
    public int a(String str, String str2) {
        return Log.w(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.f
    public int b(String str, String str2) {
        return Log.e(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.f
    public int c(String str, String str2) {
        return Log.v(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.f
    public int d(String str, String str2) {
        return Log.d(str, str2);
    }

    @Override // com.beloo.widget.chipslayoutmanager.q.d.f
    public int e(String str, String str2) {
        return Log.i(str, str2);
    }
}
