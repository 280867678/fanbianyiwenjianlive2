package com.android.p331dx.command.dexer;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.file.ClassDefItem;
import com.android.p331dx.dex.file.DexFile;
import com.android.p331dx.dex.file.EncodedMethod;
import com.android.p331dx.dex.p333cf.CfOptions;
import com.android.p331dx.dex.p333cf.CfTranslator;
import com.android.p331dx.p332cf.direct.AttributeFactory;
import com.android.p331dx.p332cf.direct.ClassPathOpener;
import com.android.p331dx.p332cf.direct.DirectClassFile;
import com.android.p331dx.p332cf.direct.StdAttributeFactory;
import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.cst.CstString;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.jar.Attributes;

/* renamed from: com.android.dx.command.dexer.Main */
/* loaded from: classes.dex */
public class Main {

    /* renamed from: a */
    public static final Attributes.Name f9493a = new Attributes.Name("Created-By");

    /* renamed from: b */
    public static final String[] f9494b = {"accessibility", "crypto", "imageio", "management", "naming", "net", "print", "rmi", "security", "sip", "sound", "sql", "swing", "transaction", "xml"};

    /* renamed from: c */
    public AtomicInteger f9495c;

    /* renamed from: d */
    public Arguments f9496d;

    /* renamed from: e */
    public DexFile f9497e;

    /* renamed from: f */
    public ExecutorService f9498f;

    /* renamed from: g */
    public ExecutorService f9499g;

    /* renamed from: h */
    public List<Future<Boolean>> f9500h;

    /* renamed from: i */
    public ExecutorService f9501i;

    /* renamed from: j */
    public List<Future<byte[]>> f9502j;

    /* renamed from: k */
    public Object f9503k;

    /* renamed from: l */
    public int f9504l;

    /* renamed from: m */
    public int f9505m;

    /* renamed from: n */
    public volatile boolean f9506n;

    /* renamed from: o */
    public List<byte[]> f9507o;

    /* renamed from: p */
    public OutputStreamWriter f9508p;

    /* renamed from: q */
    public final DxContext f9509q;

    /* renamed from: com.android.dx.command.dexer.Main$BestEffortMainDexListFilter */
    /* loaded from: classes.dex */
    private class BestEffortMainDexListFilter implements ClassPathOpener.FileNameFilter {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.command.dexer.Main$ClassDefItemConsumer */
    /* loaded from: classes.dex */
    public class ClassDefItemConsumer implements Callable<Boolean> {

        /* renamed from: a */
        public String f9544a;

        /* renamed from: b */
        public Future<ClassDefItem> f9545b;

        /* renamed from: c */
        public int f9546c;

        /* renamed from: d */
        public int f9547d;

        public ClassDefItemConsumer(String str, Future<ClassDefItem> future, int i, int i2) {
            this.f9544a = str;
            this.f9545b = future;
            this.f9546c = i;
            this.f9547d = i2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            try {
                try {
                    ClassDefItem classDefItem = this.f9545b.get();
                    if (classDefItem != null) {
                        Main.this.m34631a(classDefItem);
                        Main.this.m34627a(true);
                    }
                    if (Main.this.f9496d.f9511B) {
                        synchronized (Main.this.f9503k) {
                            Main.this.f9504l -= this.f9546c;
                            Main.this.f9505m -= this.f9547d;
                            Main.this.f9503k.notifyAll();
                        }
                    }
                    return true;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (!(cause instanceof Exception)) {
                        throw e;
                    }
                    throw ((Exception) cause);
                }
            } catch (Throwable th) {
                if (Main.this.f9496d.f9511B) {
                    synchronized (Main.this.f9503k) {
                        Main.this.f9504l -= this.f9546c;
                        Main.this.f9505m -= this.f9547d;
                        Main.this.f9503k.notifyAll();
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: com.android.dx.command.dexer.Main$ClassParserTask */
    /* loaded from: classes.dex */
    private class ClassParserTask implements Callable<DirectClassFile> {

        /* renamed from: a */
        public String f9548a;

        /* renamed from: b */
        public byte[] f9549b;
        public final /* synthetic */ Main this$0;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public DirectClassFile call() throws Exception {
            return this.this$0.m34628a(this.f9548a, this.f9549b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.command.dexer.Main$ClassTranslatorTask */
    /* loaded from: classes.dex */
    public class ClassTranslatorTask implements Callable<ClassDefItem> {

        /* renamed from: a */
        public String f9550a;

        /* renamed from: b */
        public byte[] f9551b;

        /* renamed from: c */
        public DirectClassFile f9552c;

        public ClassTranslatorTask(String str, byte[] bArr, DirectClassFile directClassFile) {
            this.f9550a = str;
            this.f9551b = bArr;
            this.f9552c = directClassFile;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public ClassDefItem call() {
            return Main.this.m34626a(this.f9551b, this.f9552c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.command.dexer.Main$DexWriter */
    /* loaded from: classes.dex */
    public class DexWriter implements Callable<byte[]> {

        /* renamed from: a */
        public final DexFile f9553a;

        public DexWriter(DexFile dexFile) {
            this.f9553a = dexFile;
        }

        @Override // java.util.concurrent.Callable
        public byte[] call() throws IOException {
            return Main.this.m34630a(this.f9553a);
        }
    }

    /* renamed from: com.android.dx.command.dexer.Main$DirectClassFileConsumer */
    /* loaded from: classes.dex */
    private class DirectClassFileConsumer implements Callable<Boolean> {

        /* renamed from: a */
        public String f9554a;

        /* renamed from: b */
        public byte[] f9555b;

        /* renamed from: c */
        public Future<DirectClassFile> f9556c;
        public final /* synthetic */ Main this$0;

        /* JADX WARN: Can't wrap try/catch for region: R(6:15|(2:20|(4:22|27|d6|31)(1:43))|39|26|27|d6) */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00d7 A[Catch: all -> 0x00fe, TRY_ENTER, TryCatch #3 {, blocks: (B:6:0x0030, B:7:0x0036, B:11:0x005d, B:13:0x006e, B:15:0x0080, B:17:0x0088, B:20:0x0091, B:22:0x00a5, B:23:0x00ab, B:24:0x00c3, B:26:0x00c7, B:27:0x00d0, B:28:0x00d6, B:8:0x0037, B:9:0x005b, B:29:0x00d7, B:30:0x00fb), top: B:41:0x0030 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Boolean m34615a(com.android.p331dx.p332cf.direct.DirectClassFile r11) {
            /*
                Method dump skipped, instructions count: 325
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.command.dexer.Main.DirectClassFileConsumer.m34615a(com.android.dx.cf.direct.DirectClassFile):java.lang.Boolean");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            return m34615a(this.f9556c.get());
        }
    }

    /* renamed from: com.android.dx.command.dexer.Main$FileBytesConsumer */
    /* loaded from: classes.dex */
    private class FileBytesConsumer implements ClassPathOpener.Consumer {
    }

    /* renamed from: com.android.dx.command.dexer.Main$MainDexListFilter */
    /* loaded from: classes.dex */
    private class MainDexListFilter implements ClassPathOpener.FileNameFilter {
    }

    /* renamed from: com.android.dx.command.dexer.Main$NotFilter */
    /* loaded from: classes.dex */
    private static class NotFilter implements ClassPathOpener.FileNameFilter {
    }

    /* renamed from: com.android.dx.command.dexer.Main$RemoveModuleInfoFilter */
    /* loaded from: classes.dex */
    private static class RemoveModuleInfoFilter implements ClassPathOpener.FileNameFilter {
    }

    /* renamed from: com.android.dx.command.dexer.Main$StopProcessing */
    /* loaded from: classes.dex */
    private static class StopProcessing extends RuntimeException {
    }

    /* renamed from: b */
    public final void m34625b() {
        DexFile dexFile = this.f9497e;
        if (dexFile != null) {
            ExecutorService executorService = this.f9501i;
            if (executorService != null) {
                this.f9502j.add(executorService.submit(new DexWriter(dexFile)));
            } else {
                this.f9507o.add(m34630a(dexFile));
            }
        }
        m34639a();
    }

    /* renamed from: a */
    public final void m34639a() {
        this.f9497e = new DexFile(this.f9496d.f9543z);
        int i = this.f9496d.f9525h;
        if (i != 0) {
            this.f9497e.m34247a(i);
        }
    }

    /* renamed from: a */
    public final void m34627a(boolean z) {
        this.f9506n = z | this.f9506n;
    }

    /* renamed from: a */
    public final DirectClassFile m34628a(String str, byte[] bArr) {
        DirectClassFile directClassFile = new DirectClassFile(bArr, str, this.f9496d.f9542y.f9595c);
        directClassFile.m34713a((AttributeFactory) StdAttributeFactory.f9474a);
        directClassFile.m34703j();
        return directClassFile;
    }

    /* renamed from: a */
    public final ClassDefItem m34626a(byte[] bArr, DirectClassFile directClassFile) {
        try {
            return CfTranslator.m34584a(this.f9509q, directClassFile, bArr, this.f9496d.f9542y, this.f9496d.f9543z, this.f9497e);
        } catch (ParseException e) {
            this.f9509q.f9491d.println("\ntrouble processing:");
            if (this.f9496d.f9519b) {
                e.printStackTrace(this.f9509q.f9491d);
            } else {
                e.m35149a(this.f9509q.f9491d);
            }
            this.f9495c.incrementAndGet();
            return null;
        }
    }

    /* renamed from: a */
    public final boolean m34631a(ClassDefItem classDefItem) {
        synchronized (this.f9497e) {
            this.f9497e.m34246a(classDefItem);
        }
        return true;
    }

    /* renamed from: a */
    public final byte[] m34630a(DexFile dexFile) {
        byte[] bArr;
        try {
            if (this.f9496d.f9524g != null) {
                dexFile.m34244a((Writer) null, false);
                m34629a(dexFile, this.f9496d.f9524g, this.f9508p);
                bArr = null;
            } else {
                bArr = dexFile.m34244a(this.f9508p, this.f9496d.f9522e);
            }
            if (this.f9496d.f9541x) {
                this.f9509q.f9490c.println(dexFile.m34226n().m34140a());
            }
            if (this.f9508p != null) {
                this.f9508p.flush();
            }
            return bArr;
        } catch (Exception e) {
            if (this.f9496d.f9519b) {
                this.f9509q.f9491d.println("\ntrouble writing output:");
                e.printStackTrace(this.f9509q.f9491d);
            } else {
                this.f9509q.f9491d.println("\ntrouble writing output: " + e.getMessage());
            }
            return null;
        }
    }

    /* renamed from: com.android.dx.command.dexer.Main$Arguments */
    /* loaded from: classes.dex */
    public static class Arguments {

        /* renamed from: A */
        public int f9510A;

        /* renamed from: B */
        public boolean f9511B;

        /* renamed from: C */
        public String f9512C;

        /* renamed from: D */
        public boolean f9513D;

        /* renamed from: E */
        public int f9514E;

        /* renamed from: F */
        public List<String> f9515F;

        /* renamed from: G */
        public boolean f9516G;

        /* renamed from: H */
        public boolean f9517H;

        /* renamed from: a */
        public final DxContext f9518a;

        /* renamed from: b */
        public boolean f9519b;

        /* renamed from: c */
        public boolean f9520c;

        /* renamed from: d */
        public boolean f9521d;

        /* renamed from: e */
        public boolean f9522e;

        /* renamed from: f */
        public boolean f9523f;

        /* renamed from: g */
        public String f9524g;

        /* renamed from: h */
        public int f9525h;

        /* renamed from: i */
        public String f9526i;

        /* renamed from: j */
        public String f9527j;

        /* renamed from: k */
        public boolean f9528k;

        /* renamed from: l */
        public boolean f9529l;

        /* renamed from: m */
        public boolean f9530m;

        /* renamed from: n */
        public boolean f9531n;

        /* renamed from: o */
        public int f9532o;

        /* renamed from: p */
        public int f9533p;

        /* renamed from: q */
        public boolean f9534q;

        /* renamed from: r */
        public boolean f9535r;

        /* renamed from: s */
        public boolean f9536s;

        /* renamed from: t */
        public boolean f9537t;

        /* renamed from: u */
        public boolean f9538u;

        /* renamed from: v */
        public String f9539v;

        /* renamed from: w */
        public String f9540w;

        /* renamed from: x */
        public boolean f9541x;

        /* renamed from: y */
        public CfOptions f9542y;

        /* renamed from: z */
        public DexOptions f9543z;

        /* renamed from: com.android.dx.command.dexer.Main$Arguments$ArgumentsParser */
        /* loaded from: classes.dex */
        private static class ArgumentsParser {
        }

        public Arguments(DxContext dxContext) {
            this.f9519b = false;
            this.f9520c = true;
            this.f9521d = false;
            this.f9522e = false;
            this.f9523f = false;
            this.f9524g = null;
            this.f9525h = 0;
            this.f9526i = null;
            this.f9527j = null;
            this.f9528k = true;
            this.f9529l = false;
            this.f9530m = false;
            this.f9531n = false;
            this.f9532o = 13;
            this.f9533p = 2;
            this.f9534q = true;
            this.f9535r = false;
            this.f9536s = false;
            this.f9537t = false;
            this.f9538u = true;
            this.f9539v = null;
            this.f9540w = null;
            this.f9510A = 1;
            this.f9511B = false;
            this.f9512C = null;
            this.f9513D = false;
            this.f9514E = 65536;
            this.f9515F = null;
            this.f9516G = false;
            this.f9517H = false;
            this.f9518a = dxContext;
        }

        public Arguments() {
            this(new DxContext());
        }
    }

    /* renamed from: a */
    public final void m34629a(DexFile dexFile, String str, OutputStreamWriter outputStreamWriter) {
        boolean endsWith = str.endsWith("*");
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf <= 0 || lastIndexOf == str.length() - 1) {
            PrintStream printStream = this.f9509q.f9491d;
            printStream.println("bogus fully-qualified method name: " + str);
            return;
        }
        String replace = str.substring(0, lastIndexOf).replace('.', '/');
        String substring = str.substring(lastIndexOf + 1);
        ClassDefItem a = dexFile.m34243a(replace);
        if (a == null) {
            PrintStream printStream2 = this.f9509q.f9491d;
            printStream2.println("no such class: " + replace);
            return;
        }
        if (endsWith) {
            substring = substring.substring(0, substring.length() - 1);
        }
        ArrayList<EncodedMethod> i = a.m34291i();
        TreeMap treeMap = new TreeMap();
        Iterator<EncodedMethod> it = i.iterator();
        while (it.hasNext()) {
            EncodedMethod next = it.next();
            String j = next.m34211h().m33772j();
            if ((endsWith && j.startsWith(substring)) || (!endsWith && j.equals(substring))) {
                treeMap.put(next.m34210i().m33795j(), next);
            }
        }
        if (treeMap.size() == 0) {
            PrintStream printStream3 = this.f9509q.f9491d;
            printStream3.println("no such method: " + str);
            return;
        }
        PrintWriter printWriter = new PrintWriter(outputStreamWriter);
        for (EncodedMethod encodedMethod : treeMap.values()) {
            encodedMethod.m34212a(printWriter, this.f9496d.f9522e);
            CstString j2 = a.m34290j();
            if (j2 != null) {
                printWriter.println("  source file: " + j2.m33769q());
            }
            Annotations a2 = a.m34297a(encodedMethod.m34210i());
            AnnotationsList b = a.m34293b(encodedMethod.m34210i());
            if (a2 != null) {
                printWriter.println("  method annotations:");
                Iterator<Annotation> it2 = a2.m34066q().iterator();
                while (it2.hasNext()) {
                    printWriter.println("    " + it2.next());
                }
            }
            if (b != null) {
                printWriter.println("  parameter annotations:");
                int size = b.size();
                for (int i2 = 0; i2 < size; i2++) {
                    printWriter.println("    parameter " + i2);
                    Iterator<Annotation> it3 = b.get(i2).m34066q().iterator();
                    while (it3.hasNext()) {
                        printWriter.println("      " + it3.next());
                    }
                }
            }
        }
        printWriter.flush();
    }
}
