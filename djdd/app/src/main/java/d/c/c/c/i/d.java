package d.c.c.c.i;

import d.c.c.c.i.j;

/* compiled from: CpuInfo.java */
/* loaded from: classes.dex */
public class d {
    public static long a(int i2) {
        String[] d2 = d.c.c.c.m.d.d("/proc/self/task/" + i2 + "/stat");
        if (d2 == null) {
            return -1L;
        }
        return (Long.parseLong(d2[11]) * j.a.a()) + (Long.parseLong(d2[12]) * j.a.a());
    }
}
