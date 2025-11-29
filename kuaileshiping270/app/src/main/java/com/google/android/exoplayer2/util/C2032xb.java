package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1921u9;
import com.google.android.exoplayer2.util.C1996wb;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: com.google.android.exoplayer2.util.xb */
/* loaded from: classes6.dex */
public final class C2032xb extends C2106zb implements AbstractC1534jg {
    public PriorityQueue<String> OooOO0o;
    public AbstractC1316da OooOOO0 = new C1459ha();

    /* renamed from: com.google.android.exoplayer2.util.xb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ List OooO0o;

        public OooO00o(List list) {
            this.OooO0o = list;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C2032xb.this.OooOO0o.addAll(this.OooO0o);
            C2032xb.this.OooOo0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.xb$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1279ca {
        public OooO0O0(C2032xb xbVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1279ca
        public final void OooO0O0() {
            C2032xb.OooOOo(false);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1279ca
        /* renamed from: a */
        public final void mo942a() {
            C2032xb.OooOOo(true);
        }
    }

    public C2032xb() {
        super("FrameLogDataSender", C1996wb.OooO00o(C1996wb.OooO0O0.CORE));
        this.OooOO0o = null;
        this.OooOO0o = new PriorityQueue<>(4, new C1426gc());
    }

    public static /* synthetic */ void OooOOo(boolean z) {
        C1208ac.OooO00o().OooO0O0(new C1892tf(new C1927uf(z)));
    }

    public static byte[] OooOOoo(File file) throws IOException {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                int read = fileInputStream.read(bArr, 0, length);
                if (read < length) {
                    int i = length - read;
                    while (i > 0) {
                        int read2 = fileInputStream.read(bArr2, 0, i);
                        System.arraycopy(bArr2, 0, bArr, length - i, read2);
                        i -= read2;
                    }
                }
            } catch (IOException e) {
                C1779qa.OooO0OO(6, "FrameLogDataSender", "Error reading file. ".concat(String.valueOf(e)));
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    public final C1921u9.OooO0OO OooO0O0() {
        AbstractC1316da daVar = this.OooOOO0;
        C1921u9.OooO0OO oooO0OO = new C1921u9.OooO0OO();
        for (String str : daVar.OooOOOo.OooO00o()) {
            oooO0OO.OooO00o(daVar.OooOOOo.OooOO0O(str).size());
        }
        return oooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    public final void OooO0Oo(List<String> list) {
        if (list.size() == 0) {
            C1779qa.OooO0OO(6, "FrameLogDataSender", "File List is null or empty");
            return;
        }
        C1779qa.OooOO0o("FrameLogDataSender", "Number of files being added:" + list.toString());
        OooOO0O(new OooO00o(list));
    }

    public final void OooOo0() {
        C1779qa.OooOO0o("FrameLogDataSender", " Starting processNextFile " + this.OooOO0o.size());
        if (this.OooOO0o.peek() == null) {
            C1779qa.OooOO0o("FrameLogDataSender", "No file present to process.");
            return;
        }
        String poll = this.OooOO0o.poll();
        if (C1354ec.OooO0Oo(poll)) {
            C1779qa.OooOO0o("FrameLogDataSender", "Starting to upload file: ".concat(String.valueOf(poll)));
            byte[] bArr = new byte[0];
            try {
                bArr = OooOOoo(new File(poll));
            } catch (IOException e) {
                C1779qa.OooO0OO(6, "FrameLogDataSender", "Error in getting bytes form the file: " + e.getMessage());
            }
            String OooO0O02 = C2067y9.OooO00o().OooO0O0();
            StringBuilder sb = new StringBuilder();
            C1242ba.OooO00o();
            sb.append(TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE);
            this.OooOOO0.OooOo0(bArr, OooO0O02, sb.toString());
            this.OooOOO0.OooOo00(new OooO0O0(this));
            m943a(poll);
            C1779qa.OooOO0o("FrameLogDataSender", "File appended for upload: ".concat(String.valueOf(poll)));
            return;
        }
        C1779qa.OooO0OO(6, "FrameLogDataSender", "Something wrong with the file. File does not exist.");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    /* renamed from: a */
    public final void mo940a() {
        this.OooOOO0.m966a();
    }

    /* renamed from: a */
    public final synchronized void m943a(String str) {
        C1779qa.OooOO0o("FrameLogDataSender", "File upload status: ".concat(String.valueOf(str)));
        boolean OooO0O02 = C1354ec.OooO0O0(str);
        C1779qa.OooO0OO(2, "FrameLogDataSender", "Deleting file " + str + " deleted " + OooO0O02);
        OooOo0();
    }
}
