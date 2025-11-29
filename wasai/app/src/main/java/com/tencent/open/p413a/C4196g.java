package com.tencent.open.p413a;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.g */
/* loaded from: classes.dex */
public class C4196g implements Iterable<String> {

    /* renamed from: a */
    private ConcurrentLinkedQueue<String> f18901a;

    /* renamed from: b */
    private AtomicInteger f18902b;

    public C4196g() {
        this.f18901a = null;
        this.f18902b = null;
        this.f18901a = new ConcurrentLinkedQueue<>();
        this.f18902b = new AtomicInteger(0);
    }

    /* renamed from: a */
    public int m5585a(String str) {
        int length = str.length();
        this.f18901a.add(str);
        return this.f18902b.addAndGet(length);
    }

    /* renamed from: a */
    public void m5586a(Writer writer, char[] cArr) throws IOException {
        if (writer != null && cArr != null && cArr.length != 0) {
            int length = cArr.length;
            Iterator<String> it2 = iterator();
            int i = length;
            int i2 = 0;
            while (it2.hasNext()) {
                String next = it2.next();
                int length2 = next.length();
                int i3 = 0;
                while (length2 > 0) {
                    int i4 = i > length2 ? length2 : i;
                    int i5 = i3 + i4;
                    next.getChars(i3, i5, cArr, i2);
                    i -= i4;
                    i2 += i4;
                    length2 -= i4;
                    if (i == 0) {
                        writer.write(cArr, 0, length);
                        i = length;
                        i3 = i5;
                        i2 = 0;
                    } else {
                        i3 = i5;
                    }
                }
            }
            if (i2 > 0) {
                writer.write(cArr, 0, i2);
            }
            writer.flush();
        }
    }

    /* renamed from: a */
    public int m5587a() {
        return this.f18902b.get();
    }

    /* renamed from: b */
    public void m5584b() {
        this.f18901a.clear();
        this.f18902b.set(0);
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return this.f18901a.iterator();
    }
}
