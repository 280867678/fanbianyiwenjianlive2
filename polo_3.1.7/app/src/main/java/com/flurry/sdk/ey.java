package com.flurry.sdk;

import com.flurry.sdk.be;
import com.flurry.sdk.ex;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public final class ey extends f implements jr {

    /* renamed from: a  reason: collision with root package name */
    public PriorityQueue<String> f1989a;

    /* renamed from: b  reason: collision with root package name */
    public bn f1990b = new bs();

    /* renamed from: d  reason: collision with root package name */
    public bn f1991d = new br();

    public ey() {
        super("FrameLogDataSender", ex.a(ex.a.CORE));
        this.f1989a = null;
        this.f1989a = new PriorityQueue<>(4, new fh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        cy.c("FrameLogDataSender", " Starting processNextFile " + this.f1989a.size());
        if (this.f1989a.peek() == null) {
            cy.c("FrameLogDataSender", "No file present to process.");
            return;
        }
        String poll = this.f1989a.poll();
        if (ff.b(poll)) {
            cy.c("FrameLogDataSender", "Starting to upload file: ".concat(String.valueOf(poll)));
            byte[] bArr = new byte[0];
            try {
                bArr = a(new File(poll));
            } catch (IOException e2) {
                cy.a(6, "FrameLogDataSender", "Error in getting bytes form the file: " + e2.getMessage());
            }
            String b2 = bi.a().b();
            StringBuilder sb = new StringBuilder();
            bl.a();
            sb.append(TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02);
            this.f1990b.a(bArr, b2, sb.toString());
            this.f1990b.a(new bm() { // from class: com.flurry.sdk.ey.2
                @Override // com.flurry.sdk.bm
                public final void a() {
                    ey.a(true);
                }

                @Override // com.flurry.sdk.bm
                public final void b() {
                    ey.a(false);
                }
            });
            a(poll);
            cy.c("FrameLogDataSender", "File appended for upload: ".concat(String.valueOf(poll)));
            return;
        }
        cy.a(6, "FrameLogDataSender", "Something wrong with the file. File does not exist.");
    }

    @Override // com.flurry.sdk.jr
    public final void a() {
        this.f1990b.a();
        this.f1991d.a();
    }

    @Override // com.flurry.sdk.jr
    public final be.c b() {
        bn bnVar = this.f1990b;
        be.c cVar = new be.c();
        for (String str : bnVar.f1655f.a()) {
            cVar.f1624a += bnVar.f1655f.f(str).size();
        }
        return cVar;
    }

    @Override // com.flurry.sdk.jr
    public final void a(final List<String> list) {
        if (list.size() == 0) {
            cy.a(6, "FrameLogDataSender", "File List is null or empty");
            return;
        }
        cy.c("FrameLogDataSender", "Number of files being added:" + list.toString());
        runAsync(new eb() { // from class: com.flurry.sdk.ey.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                ey.this.f1989a.addAll(list);
                ey.this.c();
            }
        });
    }

    public static byte[] a(File file) throws IOException {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                int read = fileInputStream.read(bArr, 0, length);
                if (read < length) {
                    int i2 = length - read;
                    while (i2 > 0) {
                        int read2 = fileInputStream.read(bArr2, 0, i2);
                        System.arraycopy(bArr2, 0, bArr, length - i2, read2);
                        i2 -= read2;
                    }
                }
            } catch (IOException e2) {
                cy.a(6, "FrameLogDataSender", "Error reading file. ".concat(String.valueOf(e2)));
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    private synchronized void a(String str) {
        cy.c("FrameLogDataSender", "File upload status: ".concat(String.valueOf(str)));
        boolean a2 = ff.a(str);
        cy.a(2, "FrameLogDataSender", "Deleting file " + str + " deleted " + a2);
        c();
    }

    public static /* synthetic */ void a(boolean z) {
        fb.a().a(new ja(new jb(z)));
    }
}
