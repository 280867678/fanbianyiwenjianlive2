package tencent.p740x3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.s7 */
/* loaded from: classes.dex */
public final class C6593s7 {

    /* renamed from: d */
    public static final char[] f24636d;

    /* renamed from: e */
    public static final String f24637e;

    /* renamed from: f */
    public static final int f24638f;

    /* renamed from: g */
    public static final int f24639g;

    /* renamed from: h */
    public static final int f24640h;

    /* renamed from: i */
    public static final int f24641i;

    /* renamed from: a */
    public short f24642a;

    /* renamed from: b */
    public boolean f24643b;

    /* renamed from: c */
    public ByteBuffer f24644c;

    static {
        char[] cArr = {'F', 'C', 'B', 'M'};
        f24636d = cArr;
        f24637e = new String(cArr);
        f24638f = (cArr.length * 2) + 2 + 1 + 105984;
        int length = cArr.length * 2;
        f24639g = length;
        int i = length + 2;
        f24640h = i;
        f24641i = i + 1;
    }

    public C6593s7() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(f24638f);
        this.f24644c = allocateDirect;
        allocateDirect.asCharBuffer().put(f24636d);
    }

    /* renamed from: a */
    public final C6578r7 m1518a(int i) {
        this.f24644c.position((i * 512) + f24641i);
        return new C6578r7(this.f24644c.asCharBuffer().limit(this.f24644c.getInt()).toString(), this.f24644c.getLong());
    }

    /* renamed from: b */
    public final List<C6578r7> m1517b() {
        ArrayList arrayList = new ArrayList();
        if (this.f24644c == null) {
            return arrayList;
        }
        if (this.f24643b) {
            for (int i = this.f24642a; i < 207; i++) {
                arrayList.add(m1518a(i));
            }
        }
        for (int i2 = 0; i2 < this.f24642a; i2++) {
            arrayList.add(m1518a(i2));
        }
        return arrayList;
    }

    public final synchronized String toString() {
        short s;
        StringBuilder sb;
        if (this.f24644c == null) {
            s = 0;
        } else {
            s = this.f24643b ? (short) 207 : this.f24642a;
        }
        sb = new StringBuilder();
        sb.append("Total number of breadcrumbs: " + ((int) s) + "\n");
        Iterator it = ((ArrayList) m1517b()).iterator();
        while (it.hasNext()) {
            sb.append(((C6578r7) it.next()).toString());
        }
        return sb.toString();
    }

    public C6593s7(File file) {
        int i;
        boolean z = true;
        String.format(Locale.getDefault(), "YCrashBreadcrumbs from %s", file.getAbsolutePath());
        this.f24644c = ByteBuffer.allocate(f24638f);
        if (file.length() != this.f24644c.capacity()) {
            String.format(Locale.getDefault(), "Crash breadcrumbs invalid file length %s != %s", Long.valueOf(file.length()), Integer.valueOf(this.f24644c.capacity()));
            this.f24644c = null;
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            try {
                i = channel.read(this.f24644c);
            } catch (IOException unused) {
                i = 0;
            }
            C5708a.m2891i(channel);
            C5708a.m2891i(fileInputStream);
            if (i != this.f24644c.capacity()) {
                String.format(Locale.getDefault(), "YCrashBreadcrumbs unexpected read size %s != %s", Integer.valueOf(i), Integer.valueOf(this.f24644c.capacity()));
                this.f24644c = null;
                return;
            }
            this.f24644c.position(0);
            String obj = this.f24644c.asCharBuffer().limit(f24636d.length).toString();
            if (!obj.equals(f24637e)) {
                String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid magic string: '%s'", obj);
                this.f24644c = null;
                return;
            }
            short s = this.f24644c.getShort(f24639g);
            this.f24642a = s;
            if (s < 0 || s >= 207) {
                String.format(Locale.getDefault(), "YCrashBreadcrumbs invalid index: '%s'", Short.valueOf(this.f24642a));
                this.f24644c = null;
                return;
            }
            this.f24643b = this.f24644c.get(f24640h) != 1 ? false : z;
        } catch (FileNotFoundException unused2) {
            this.f24644c = null;
        }
    }
}
