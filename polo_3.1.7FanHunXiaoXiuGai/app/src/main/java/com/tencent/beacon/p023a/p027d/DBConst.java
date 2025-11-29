package com.tencent.beacon.p023a.p027d;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.beacon.a.d.b */
/* loaded from: classes2.dex */
public final class DBConst {

    /* renamed from: a */
    public static final List<String> f9873a = new ArrayList();

    static {
        f9873a.add("CREATE TABLE t_r_e ( _id INTEGER PRIMARY KEY AUTOINCREMENT, _appKey text ,_time int ,_length int ,_data  blob)");
        f9873a.add("CREATE TABLE t_n_e ( _id INTEGER PRIMARY KEY AUTOINCREMENT, _appKey text ,_time int ,_length int ,_data  blob)");
    }
}
