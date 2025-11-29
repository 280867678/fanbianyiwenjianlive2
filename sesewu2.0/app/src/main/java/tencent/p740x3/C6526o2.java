package tencent.p740x3;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import tencent.p676v1.C5708a;
import tencent.p740x3.AbstractC6654y0;
import tencent.p740x3.C6506n2;

/* renamed from: tencent.x3.o2 */
/* loaded from: classes.dex */
public final class C6526o2 extends C6543p2 implements AbstractC6652x6 {

    /* renamed from: i */
    public PriorityQueue<String> f24489i;

    /* renamed from: j */
    public AbstractC6654y0 f24490j = new C6379d1();

    /* renamed from: tencent.x3.o2$a */
    /* loaded from: classes.dex */
    public class C6527a extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ List f24491a;

        public C6527a(List list) {
            this.f24491a = list;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6526o2.this.f24489i.addAll(this.f24491a);
            C6526o2.this.m1546j();
        }
    }

    /* renamed from: tencent.x3.o2$b */
    /* loaded from: classes.dex */
    public class C6528b implements AbstractC6644x0 {
        public C6528b(C6526o2 o2Var) {
        }
    }

    public C6526o2() {
        super("FrameLogDataSender", C6506n2.m1565a(C6506n2.EnumC6508b.CORE));
        this.f24489i = null;
        this.f24489i = new PriorityQueue<>(4, new C6597t2());
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00dd A[SYNTHETIC] */
    @Override // tencent.p740x3.AbstractC6652x6
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo1483a() {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6526o2.mo1483a():void");
    }

    @Override // tencent.p740x3.AbstractC6652x6
    /* renamed from: b */
    public final void mo1482b(List<String> list) {
        if (list.size() != 0) {
            C6483l1.m1574a(4, "FrameLogDataSender", "Number of files being added:" + list.toString());
            mo1542e(new C6527a(list));
        }
    }

    /* renamed from: j */
    public final void m1546j() {
        C6483l1.m1574a(4, "FrameLogDataSender", " Starting processNextFile " + this.f24489i.size());
        if (this.f24489i.peek() == null) {
            C6483l1.m1574a(4, "FrameLogDataSender", "No file present to process.");
            return;
        }
        String poll = this.f24489i.poll();
        if (C5708a.m2859y(poll)) {
            C6483l1.m1574a(4, "FrameLogDataSender", "Starting to upload file: ".concat(String.valueOf(poll)));
            File file = new File(poll);
            byte[] bArr = new byte[0];
            try {
                int length = (int) file.length();
                byte[] bArr2 = new byte[length];
                byte[] bArr3 = new byte[length];
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    int read = fileInputStream.read(bArr2, 0, length);
                    if (read < length) {
                        int i = length - read;
                        while (i > 0) {
                            int read2 = fileInputStream.read(bArr3, 0, i);
                            System.arraycopy(bArr3, 0, bArr2, length - i, read2);
                            i -= read2;
                        }
                    }
                } catch (IOException e) {
                    "Error reading file. ".concat(String.valueOf(e));
                }
                fileInputStream.close();
                bArr = bArr2;
            } catch (IOException e2) {
                e2.getMessage();
            }
            String b = C6595t0.m1516a().m1515b();
            C6633w0.m1499a();
            AbstractC6654y0 y0Var = this.f24490j;
            Objects.requireNonNull(y0Var);
            if (bArr.length != 0) {
                y0Var.mo1542e(new AbstractC6654y0.C6656b(bArr, b, "330"));
                y0Var.m1480k();
            }
            this.f24490j.f24822k = new C6528b(this);
            synchronized (this) {
                C6483l1.m1574a(4, "FrameLogDataSender", "File upload status: ".concat(String.valueOf(poll)));
                File file2 = new File(poll);
                if (file2.exists()) {
                    file2.delete();
                }
                m1546j();
            }
            C6483l1.m1574a(4, "FrameLogDataSender", "File appended for upload: ".concat(String.valueOf(poll)));
        }
    }
}
