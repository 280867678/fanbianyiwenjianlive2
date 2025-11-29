package com.android.p331dx.dex.file;

import com.android.p331dx.dex.code.CatchHandlerList;
import com.android.p331dx.dex.code.CatchTable;
import com.android.p331dx.dex.code.DalvCode;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.io.PrintWriter;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.CatchStructs */
/* loaded from: classes.dex */
public final class CatchStructs {

    /* renamed from: a */
    public final DalvCode f9992a;

    /* renamed from: b */
    public CatchTable f9993b = null;

    /* renamed from: c */
    public byte[] f9994c = null;

    /* renamed from: d */
    public int f9995d = 0;

    /* renamed from: e */
    public TreeMap<CatchHandlerList, Integer> f9996e = null;

    public CatchStructs(DalvCode dalvCode) {
        this.f9992a = dalvCode;
    }

    /* renamed from: a */
    public final void m34321a() {
        if (this.f9993b == null) {
            this.f9993b = this.f9992a.m34547c();
        }
    }

    /* renamed from: b */
    public int m34315b() {
        m34321a();
        return this.f9993b.size();
    }

    /* renamed from: c */
    public int m34314c() {
        return (m34315b() * 8) + this.f9994c.length;
    }

    /* renamed from: a */
    public void m34317a(PrintWriter printWriter, String str) {
        m34316a(str, printWriter, null);
    }

    /* renamed from: a */
    public void m34319a(DexFile dexFile) {
        m34321a();
        TypeIdsSection q = dexFile.m34223q();
        int size = this.f9993b.size();
        this.f9996e = new TreeMap<>();
        for (int i = 0; i < size; i++) {
            this.f9996e.put(this.f9993b.get(i).m34558c(), null);
        }
        if (this.f9996e.size() <= 65535) {
            ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput();
            this.f9995d = byteArrayAnnotatedOutput.mo33267b(this.f9996e.size());
            for (Map.Entry<CatchHandlerList, Integer> entry : this.f9996e.entrySet()) {
                CatchHandlerList key = entry.getKey();
                int size2 = key.size();
                boolean r = key.m34566r();
                entry.setValue(Integer.valueOf(byteArrayAnnotatedOutput.mo33270a()));
                if (r) {
                    byteArrayAnnotatedOutput.m33331f(-(size2 - 1));
                    size2--;
                } else {
                    byteArrayAnnotatedOutput.m33331f(size2);
                }
                for (int i2 = 0; i2 < size2; i2++) {
                    CatchHandlerList.Entry entry2 = key.get(i2);
                    byteArrayAnnotatedOutput.mo33267b(q.m34122a(entry2.m34565a()));
                    byteArrayAnnotatedOutput.mo33267b(entry2.m34563c());
                }
                if (r) {
                    byteArrayAnnotatedOutput.mo33267b(key.get(size2).m34563c());
                }
            }
            this.f9994c = byteArrayAnnotatedOutput.m33328i();
            return;
        }
        throw new UnsupportedOperationException("too many catch handlers");
    }

    /* renamed from: a */
    public void m34318a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        m34321a();
        if (annotatedOutput.mo33334e()) {
            m34316a("  ", null, annotatedOutput);
        }
        int size = this.f9993b.size();
        for (int i = 0; i < size; i++) {
            CatchTable.Entry entry = this.f9993b.get(i);
            int d = entry.m34557d();
            int a = entry.m34560a();
            int i2 = a - d;
            if (i2 < 65536) {
                annotatedOutput.writeInt(d);
                annotatedOutput.writeShort(i2);
                annotatedOutput.writeShort(this.f9996e.get(entry.m34558c()).intValue());
            } else {
                throw new UnsupportedOperationException("bogus exception range: " + Hex.m33305h(d) + ".." + Hex.m33305h(a));
            }
        }
        annotatedOutput.write(this.f9994c);
    }

    /* renamed from: a */
    public final void m34316a(String str, PrintWriter printWriter, AnnotatedOutput annotatedOutput) {
        CatchTable.Entry entry;
        m34321a();
        int i = 0;
        boolean z = annotatedOutput != null;
        int i2 = z ? 6 : 0;
        int i3 = z ? 2 : 0;
        int size = this.f9993b.size();
        String str2 = str + "  ";
        if (z) {
            annotatedOutput.mo33342a(0, str + "tries:");
        } else {
            printWriter.println(str + "tries:");
        }
        for (int i4 = 0; i4 < size; i4++) {
            CatchHandlerList c = this.f9993b.get(i4).m34558c();
            String str3 = str2 + "try " + Hex.m33307f(entry.m34557d()) + ".." + Hex.m33307f(entry.m34560a());
            String a = c.m34567a(str2, "");
            if (z) {
                annotatedOutput.mo33342a(i2, str3);
                annotatedOutput.mo33342a(i3, a);
            } else {
                printWriter.println(str3);
                printWriter.println(a);
            }
        }
        if (z) {
            annotatedOutput.mo33342a(0, str + "handlers:");
            annotatedOutput.mo33342a(this.f9995d, str2 + "size: " + Hex.m33308e(this.f9996e.size()));
            CatchHandlerList catchHandlerList = null;
            for (Map.Entry<CatchHandlerList, Integer> entry2 : this.f9996e.entrySet()) {
                catchHandlerList = entry2.getKey();
                int intValue = entry2.getValue().intValue();
                if (catchHandlerList != null) {
                    m34320a(catchHandlerList, i, intValue - i, str2, printWriter, annotatedOutput);
                }
                i = intValue;
            }
            m34320a(catchHandlerList, i, this.f9994c.length - i, str2, printWriter, annotatedOutput);
        }
    }

    /* renamed from: a */
    public static void m34320a(CatchHandlerList catchHandlerList, int i, int i2, String str, PrintWriter printWriter, AnnotatedOutput annotatedOutput) {
        String a = catchHandlerList.m34567a(str, Hex.m33308e(i) + ": ");
        if (printWriter != null) {
            printWriter.println(a);
        }
        annotatedOutput.mo33342a(i2, a);
    }
}
