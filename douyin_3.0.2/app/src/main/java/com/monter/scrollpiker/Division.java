package com.monter.scrollpiker;

import com.monter.scrollpiker.PickerView;
import java.util.List;

/* renamed from: com.monter.scrollpiker.c */
/* loaded from: classes2.dex */
public interface Division extends PickerView.AbstractC4697d {
    /* renamed from: b */
    String m9948b();

    /* renamed from: c */
    List<Division> m9947c();

    /* renamed from: d */
    Division m9946d();

    /* compiled from: Division.java */
    /* renamed from: com.monter.scrollpiker.c$a */
    /* loaded from: classes2.dex */
    public static class C4703a {
        /* renamed from: a */
        public static String m9945a(Division cVar) {
            StringBuilder sb = new StringBuilder(cVar.mo9952a());
            while (cVar.m9946d() != null) {
                cVar = cVar.m9946d();
                sb.insert(0, cVar.mo9952a());
            }
            return sb.toString();
        }
    }
}
