package com.umeng.commonsdk.config;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.b */
/* loaded from: classes.dex */
public class CollectController implements IFieldWatcher {

    /* renamed from: a */
    private static FieldTable f3911a = new FieldTable();

    /* renamed from: b */
    private static Map<String, Boolean> f3912b = new HashMap();

    /* renamed from: c */
    private static Object f3913c = new Object();

    /* compiled from: CollectController.java */
    /* renamed from: com.umeng.commonsdk.config.b$a */
    /* loaded from: classes.dex */
    public static class C0660a {

        /* renamed from: a */
        private static final CollectController f3914a = new CollectController();

        private C0660a() {
        }
    }

    /* renamed from: a */
    public static CollectController m11002a() {
        return C0660a.f3914a;
    }

    private CollectController() {
    }

    /* renamed from: a */
    public static boolean m11001a(String str) {
        if (!FieldTable.m10999a(str)) {
            return false;
        }
        synchronized (f3913c) {
            if (!f3912b.containsKey(str)) {
                return true;
            }
            return f3912b.get(str).booleanValue();
        }
    }

    @Override // com.umeng.commonsdk.config.IFieldWatcher
    /* renamed from: a */
    public void mo10997a(String str, Boolean bool) {
        if (FieldTable.m10999a(str)) {
            PrintStream printStream = System.out;
            printStream.println("--->>> CollectController: setControlSwitcher: key : " + str + "; option : " + bool);
            synchronized (f3913c) {
                Map<String, Boolean> map = f3912b;
                if (map != null) {
                    map.put(str, bool);
                }
            }
        }
    }
}
