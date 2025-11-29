package com.monter.scrollpiker;

import com.monter.scrollpiker.PickerView;
import java.util.List;

/* renamed from: com.monter.scrollpiker.c */
/* loaded from: classes2.dex */
public interface Division extends PickerView.AbstractC5086d {
    /* renamed from: b */
    String m12358b();

    /* renamed from: c */
    List<Division> m12357c();

    /* renamed from: d */
    Division m12356d();

    /* compiled from: Division.java */
    /* renamed from: com.monter.scrollpiker.c$a */
    /* loaded from: classes2.dex */
    public static class C5092a {
        /* renamed from: a */
        public static String m12355a(Division cVar) {
            StringBuilder sb = new StringBuilder(cVar.mo12362a());
            while (cVar.m12356d() != null) {
                cVar = cVar.m12356d();
                sb.insert(0, cVar.mo12362a());
            }
            return sb.toString();
        }
    }
}
