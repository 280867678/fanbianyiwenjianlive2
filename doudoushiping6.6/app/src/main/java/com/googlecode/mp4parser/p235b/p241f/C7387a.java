package com.googlecode.mp4parser.p235b.p241f;

import com.alipay.sdk.util.C2794j;
import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.AbstractC7231a;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.googlecode.mp4parser.b.f.a */
/* loaded from: classes4.dex */
public class C7387a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24559a = "Xtra";

    /* renamed from: b */
    public static final int f24560b = 8;

    /* renamed from: c */
    public static final int f24561c = 19;

    /* renamed from: d */
    public static final int f24562d = 21;

    /* renamed from: e */
    public static final int f24563e = 72;

    /* renamed from: q */
    private static final long f24564q = 11644473600000L;

    /* renamed from: r */
    private static final long f24565r = 10000;

    /* renamed from: o */
    ByteBuffer f24567o;

    /* renamed from: p */
    private boolean f24568p = false;

    /* renamed from: f */
    Vector<C7389a> f24566f = new Vector<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static long m45456d(long j) {
        return (j + f24564q) * f24565r;
    }

    public C7387a() {
        super(f24559a);
    }

    public C7387a(String str) {
        super(str);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int limit;
        if (this.f24568p) {
            limit = m45465b();
        } else {
            limit = this.f24567o.limit();
        }
        return limit;
    }

    /* renamed from: b */
    private int m45465b() {
        int i = 0;
        for (int i2 = 0; i2 < this.f24566f.size(); i2++) {
            i += this.f24566f.elementAt(i2).m45450a();
        }
        return i;
    }

    public String toString() {
        if (!m45971x()) {
            m45972v();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("XtraBox[");
        Iterator<C7389a> it2 = this.f24566f.iterator();
        while (it2.hasNext()) {
            C7389a next = it2.next();
            Iterator it3 = next.f24571c.iterator();
            while (it3.hasNext()) {
                stringBuffer.append(next.f24570b);
                stringBuffer.append("=");
                stringBuffer.append(((C7390b) it3.next()).toString());
                stringBuffer.append(C2794j.f5764b);
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        int b;
        int remaining = byteBuffer.remaining();
        this.f24567o = byteBuffer.slice();
        this.f24568p = false;
        try {
            try {
                this.f24566f.clear();
                while (byteBuffer.remaining() > 0) {
                    C7389a aVar = new C7389a();
                    aVar.m45447a(byteBuffer);
                    this.f24566f.addElement(aVar);
                }
                b = m45465b();
            } catch (Exception e) {
                this.f24568p = false;
                PrintStream printStream = System.err;
                printStream.println("Malformed Xtra Tag detected: " + e.toString());
                e.printStackTrace();
                byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
            }
            if (remaining == b) {
                this.f24568p = true;
                return;
            }
            throw new RuntimeException("Improperly handled Xtra tag: Calculated sizes don't match ( " + remaining + "/" + b + ")");
        } finally {
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        if (this.f24568p) {
            for (int i = 0; i < this.f24566f.size(); i++) {
                this.f24566f.elementAt(i).m45444b(byteBuffer);
            }
            return;
        }
        this.f24567o.rewind();
        byteBuffer.put(this.f24567o);
    }

    /* renamed from: a */
    public String[] m45474a() {
        String[] strArr = new String[this.f24566f.size()];
        for (int i = 0; i < this.f24566f.size(); i++) {
            strArr[i] = this.f24566f.elementAt(i).f24570b;
        }
        return strArr;
    }

    /* renamed from: a */
    public String m45472a(String str) {
        Object[] d;
        for (Object obj : m45455d(str)) {
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return null;
    }

    /* renamed from: b */
    public Date m45463b(String str) {
        Object[] d;
        for (Object obj : m45455d(str)) {
            if (obj instanceof Date) {
                return (Date) obj;
            }
        }
        return null;
    }

    /* renamed from: c */
    public Long m45459c(String str) {
        Object[] d;
        for (Object obj : m45455d(str)) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
        }
        return null;
    }

    /* renamed from: d */
    public Object[] m45455d(String str) {
        C7389a f = m45451f(str);
        if (f == null) {
            return new Object[0];
        }
        Object[] objArr = new Object[f.f24571c.size()];
        for (int i = 0; i < f.f24571c.size(); i++) {
            objArr[i] = ((C7390b) f.f24571c.elementAt(i)).m45442a();
        }
        return objArr;
    }

    /* renamed from: e */
    public void m45452e(String str) {
        C7389a f = m45451f(str);
        if (f != null) {
            this.f24566f.remove(f);
        }
    }

    /* renamed from: a */
    public void m45468a(String str, String[] strArr) {
        m45452e(str);
        C7389a aVar = new C7389a(str);
        for (String str2 : strArr) {
            aVar.f24571c.addElement(new C7390b(str2));
        }
        this.f24566f.addElement(aVar);
    }

    /* renamed from: a */
    public void m45470a(String str, String str2) {
        m45468a(str, new String[]{str2});
    }

    /* renamed from: a */
    public void m45469a(String str, Date date) {
        m45452e(str);
        C7389a aVar = new C7389a(str);
        aVar.f24571c.addElement(new C7390b(date));
        this.f24566f.addElement(aVar);
    }

    /* renamed from: a */
    public void m45471a(String str, long j) {
        m45452e(str);
        C7389a aVar = new C7389a(str);
        aVar.f24571c.addElement(new C7390b(j));
        this.f24566f.addElement(aVar);
    }

    /* renamed from: f */
    private C7389a m45451f(String str) {
        Iterator<C7389a> it2 = this.f24566f.iterator();
        while (it2.hasNext()) {
            C7389a next = it2.next();
            if (next.f24570b.equals(str)) {
                return next;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.googlecode.mp4parser.b.f.a$a */
    /* loaded from: classes4.dex */
    public static class C7389a {

        /* renamed from: a */
        private int f24569a;

        /* renamed from: b */
        private String f24570b;

        /* renamed from: c */
        private Vector<C7390b> f24571c;

        private C7389a() {
            this.f24571c = new Vector<>();
        }

        private C7389a(String str) {
            this();
            this.f24570b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m45447a(ByteBuffer byteBuffer) {
            this.f24569a = byteBuffer.getInt();
            this.f24570b = C7387a.m45458c(byteBuffer, byteBuffer.getInt());
            int i = byteBuffer.getInt();
            for (int i2 = 0; i2 < i; i2++) {
                C7390b bVar = new C7390b();
                bVar.m45439a(byteBuffer);
                this.f24571c.addElement(bVar);
            }
            if (this.f24569a != m45450a()) {
                throw new RuntimeException("Improperly handled Xtra tag: Sizes don't match ( " + this.f24569a + "/" + m45450a() + ") on " + this.f24570b);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m45444b(ByteBuffer byteBuffer) {
            byteBuffer.putInt(m45450a());
            byteBuffer.putInt(this.f24570b.length());
            C7387a.m45457c(byteBuffer, this.f24570b);
            byteBuffer.putInt(this.f24571c.size());
            for (int i = 0; i < this.f24571c.size(); i++) {
                this.f24571c.elementAt(i).m45435b(byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public int m45450a() {
            int length = this.f24570b.length() + 12;
            for (int i = 0; i < this.f24571c.size(); i++) {
                length += this.f24571c.elementAt(i).m45438b();
            }
            return length;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f24570b);
            stringBuffer.append(" [");
            stringBuffer.append(this.f24569a);
            stringBuffer.append("/");
            stringBuffer.append(this.f24571c.size());
            stringBuffer.append("]:\n");
            for (int i = 0; i < this.f24571c.size(); i++) {
                stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                stringBuffer.append(this.f24571c.elementAt(i).toString());
                stringBuffer.append("\n");
            }
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.googlecode.mp4parser.b.f.a$b */
    /* loaded from: classes4.dex */
    public static class C7390b {

        /* renamed from: a */
        public int f24572a;

        /* renamed from: b */
        public String f24573b;

        /* renamed from: c */
        public long f24574c;

        /* renamed from: d */
        public byte[] f24575d;

        /* renamed from: e */
        public Date f24576e;

        private C7390b() {
        }

        private C7390b(String str) {
            this.f24572a = 8;
            this.f24573b = str;
        }

        private C7390b(long j) {
            this.f24572a = 19;
            this.f24574c = j;
        }

        private C7390b(Date date) {
            this.f24572a = 21;
            this.f24576e = date;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Object m45442a() {
            int i = this.f24572a;
            if (i == 8) {
                return this.f24573b;
            }
            if (i == 19) {
                return new Long(this.f24574c);
            }
            if (i != 21) {
                return this.f24575d;
            }
            return this.f24576e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m45439a(ByteBuffer byteBuffer) {
            int i = byteBuffer.getInt() - 6;
            this.f24572a = byteBuffer.getShort();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            int i2 = this.f24572a;
            if (i2 == 8) {
                this.f24573b = C7387a.m45454d(byteBuffer, i);
            } else if (i2 == 19) {
                this.f24574c = byteBuffer.getLong();
            } else if (i2 != 21) {
                this.f24575d = new byte[i];
                byteBuffer.get(this.f24575d);
            } else {
                this.f24576e = new Date(C7387a.m45460c(byteBuffer.getLong()));
            }
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m45435b(ByteBuffer byteBuffer) {
            try {
                byteBuffer.putInt(m45438b());
                byteBuffer.putShort((short) this.f24572a);
                byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                int i = this.f24572a;
                if (i == 8) {
                    C7387a.m45453d(byteBuffer, this.f24573b);
                } else if (i == 19) {
                    byteBuffer.putLong(this.f24574c);
                } else if (i != 21) {
                    byteBuffer.put(this.f24575d);
                } else {
                    byteBuffer.putLong(C7387a.m45456d(this.f24576e.getTime()));
                }
            } finally {
                byteBuffer.order(ByteOrder.BIG_ENDIAN);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public int m45438b() {
            int length;
            int i = this.f24572a;
            if (i == 8) {
                length = (this.f24573b.length() * 2) + 2;
            } else if (i == 19 || i == 21) {
                return 14;
            } else {
                length = this.f24575d.length;
            }
            return length + 6;
        }

        public String toString() {
            int i = this.f24572a;
            if (i == 8) {
                return "[string]" + this.f24573b;
            } else if (i == 19) {
                return "[long]" + String.valueOf(this.f24574c);
            } else if (i != 21) {
                return "[GUID](nonParsed)";
            } else {
                return "[filetime]" + this.f24576e.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static long m45460c(long j) {
        return (j / f24565r) - f24564q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m45457c(ByteBuffer byteBuffer, String str) {
        try {
            byteBuffer.put(str.getBytes(C6011c.f17781i));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Shouldn't happen", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m45458c(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, C6011c.f17781i);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Shouldn't happen", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m45454d(ByteBuffer byteBuffer, int i) {
        int i2 = (i / 2) - 1;
        char[] cArr = new char[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            cArr[i3] = byteBuffer.getChar();
        }
        byteBuffer.getChar();
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m45453d(ByteBuffer byteBuffer, String str) {
        for (char c : str.toCharArray()) {
            byteBuffer.putChar(c);
        }
        byteBuffer.putChar((char) 0);
    }
}
