package com.umeng.commonsdk.config;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: classes2.dex */
public class CollectController implements IFieldWatcher {

    /* renamed from: a */
    public static FieldTable f34305a = new FieldTable();

    /* renamed from: b */
    public static Map<String, Boolean> f34306b = new HashMap();

    /* renamed from: c */
    public static Object f34307c = new Object();

    /* compiled from: CollectController.java */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    /* loaded from: classes2.dex */
    private static class C4995a {

        /* renamed from: a */
        public static final CollectController f34308a = new CollectController();
    }

    /* renamed from: a */
    public static CollectController m7125a() {
        return C4995a.f34308a;
    }

    public CollectController() {
    }

    /* renamed from: a */
    public static boolean m7124a(String str) {
        if (!FieldTable.m7121a(str)) {
            return false;
        }
        synchronized (f34307c) {
            if (!f34306b.containsKey(str)) {
                return true;
            }
            return f34306b.get(str).booleanValue();
        }
    }

    /* renamed from: a */
    public void m7123a(String str, Boolean bool) {
        if (FieldTable.m7121a(str)) {
            PrintStream printStream = System.out;
            printStream.println("--->>> CollectController: setControlSwitcher: key : " + str + "; option : " + bool);
            synchronized (f34307c) {
                if (f34306b != null) {
                    f34306b.put(str, bool);
                }
            }
        }
    }
}
