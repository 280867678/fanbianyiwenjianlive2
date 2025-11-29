package d.e.a.a;

import java.util.ArrayList;

/* compiled from: ProcessingNotifyStack.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static int f7778a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final int f7779b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static ArrayList<a> f7780c = new ArrayList<>(2);

    /* compiled from: ProcessingNotifyStack.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f7781a;

        /* renamed from: b  reason: collision with root package name */
        public int f7782b;

        /* renamed from: c  reason: collision with root package name */
        public int f7783c;
    }

    static {
        for (int i2 = 0; i2 < 2; i2++) {
            f7780c.add(new a());
        }
    }

    public static void a() {
        f7778a--;
    }

    public static a b(int i2, int i3) {
        a aVar;
        if (f7778a == f7780c.size()) {
            aVar = new a();
            f7780c.add(aVar);
            com.duoduo.util.v0.a.e("MessageManager", "同步通知嵌套达到" + (f7778a + 1) + "层");
        } else {
            aVar = f7780c.get(f7778a);
        }
        aVar.f7781a = i2;
        aVar.f7782b = 0;
        aVar.f7783c = i3;
        f7778a++;
        return aVar;
    }

    public static void a(int i2) {
        for (int i3 = 0; i3 < f7778a; i3++) {
            a aVar = f7780c.get(i3);
            if (aVar.f7781a == i2) {
                aVar.f7783c++;
            }
        }
    }

    public static void a(int i2, int i3) {
        for (int i4 = 0; i4 < f7778a; i4++) {
            a aVar = f7780c.get(i4);
            if (aVar.f7781a == i2) {
                aVar.f7783c--;
                int i5 = aVar.f7782b;
                if (i3 <= i5) {
                    aVar.f7782b = i5 - 1;
                }
            }
        }
    }
}
