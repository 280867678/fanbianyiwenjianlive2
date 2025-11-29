package com.flurry.sdk;

import com.flurry.sdk.C1050be;
import com.flurry.sdk.C1222ex;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: com.flurry.sdk.ey */
/* loaded from: classes.dex */
public final class C1227ey extends C1232f implements AbstractC1398jr {

    /* renamed from: a */
    public PriorityQueue<String> f2791a;

    /* renamed from: b */
    public AbstractC1068bn f2792b = new C1092bs();

    /* renamed from: d */
    public AbstractC1068bn f2793d = new C1091br();

    public C1227ey() {
        super("FrameLogDataSender", C1222ex.m19477a(C1222ex.EnumC1224a.CORE));
        this.f2791a = null;
        this.f2791a = new PriorityQueue<>(4, new C1245fh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19471c() {
        C1150cy.m19597c("FrameLogDataSender", " Starting processNextFile " + this.f2791a.size());
        if (this.f2791a.peek() == null) {
            C1150cy.m19597c("FrameLogDataSender", "No file present to process.");
            return;
        }
        String poll = this.f2791a.poll();
        if (C1242ff.m19445b(poll)) {
            C1150cy.m19597c("FrameLogDataSender", "Starting to upload file: ".concat(String.valueOf(poll)));
            byte[] bArr = new byte[0];
            try {
                bArr = m19475a(new File(poll));
            } catch (IOException e) {
                C1150cy.m19609a(6, "FrameLogDataSender", "Error in getting bytes form the file: " + e.getMessage());
            }
            String b = C1063bi.m19795a().m19794b();
            StringBuilder sb = new StringBuilder();
            C1066bl.m19789a();
            sb.append(TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02);
            this.f2792b.m19780a(bArr, b, sb.toString());
            this.f2792b.m19783a(new AbstractC1067bm() { // from class: com.flurry.sdk.ey.2
                @Override // com.flurry.sdk.AbstractC1067bm
                /* renamed from: a */
                public final void mo19470a() {
                    C1227ey.m19473a(true);
                }

                @Override // com.flurry.sdk.AbstractC1067bm
                /* renamed from: b */
                public final void mo19469b() {
                    C1227ey.m19473a(false);
                }
            });
            m19474a(poll);
            C1150cy.m19597c("FrameLogDataSender", "File appended for upload: ".concat(String.valueOf(poll)));
            return;
        }
        C1150cy.m19609a(6, "FrameLogDataSender", "Something wrong with the file. File does not exist.");
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: a */
    public final void mo19318a() {
        this.f2792b.m19784a();
        this.f2793d.m19784a();
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: b */
    public final C1050be.C1053c mo19316b() {
        AbstractC1068bn bnVar = this.f2792b;
        C1050be.C1053c cVar = new C1050be.C1053c();
        for (String str : bnVar.f2427f.m19772a()) {
            cVar.f2396a += bnVar.f2427f.m19762f(str).size();
        }
        return cVar;
    }

    @Override // com.flurry.sdk.AbstractC1398jr
    /* renamed from: a */
    public final void mo19317a(final List<String> list) {
        if (list.size() == 0) {
            C1150cy.m19609a(6, "FrameLogDataSender", "File List is null or empty");
            return;
        }
        C1150cy.m19597c("FrameLogDataSender", "Number of files being added:" + list.toString());
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ey.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1227ey.this.f2791a.addAll(list);
                C1227ey.this.m19471c();
            }
        });
    }

    /* renamed from: a */
    public static byte[] m19475a(File file) throws IOException {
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
                C1150cy.m19609a(6, "FrameLogDataSender", "Error reading file. ".concat(String.valueOf(e)));
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    /* renamed from: a */
    private synchronized void m19474a(String str) {
        C1150cy.m19597c("FrameLogDataSender", "File upload status: ".concat(String.valueOf(str)));
        boolean a = C1242ff.m19447a(str);
        C1150cy.m19609a(2, "FrameLogDataSender", "Deleting file " + str + " deleted " + a);
        m19471c();
    }

    /* renamed from: a */
    public static /* synthetic */ void m19473a(boolean z) {
        C1237fb.m19463a().m19462a(new C1380ja(new C1381jb(z)));
    }
}
