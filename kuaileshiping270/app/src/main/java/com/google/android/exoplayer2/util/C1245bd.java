package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.AbstractC1355ed;
import com.google.android.exoplayer2.util.C1921u9;
import com.google.android.exoplayer2.util.C1996wb;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.google.android.exoplayer2.util.bd */
/* loaded from: classes6.dex */
public final class C1245bd extends C2106zb implements AbstractC1355ed {
    public static BufferedOutputStream OooOOO;
    public static int OooOOOO;
    public C1319dd OooOO0o;
    public ReentrantLock OooOOO0 = new ReentrantLock(true);

    /* renamed from: com.google.android.exoplayer2.util.bd$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;
        public final /* synthetic */ AbstractC1355ed.OooO00o OooO0oO;

        public OooO00o(AbstractC1499ig igVar, AbstractC1355ed.OooO00o oooO00o) {
            this.OooO0o = igVar;
            this.OooO0oO = oooO00o;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1245bd.this.OooOOO0.lock();
            try {
                C1245bd.OooOOo(C1245bd.this, this.OooO0o);
                if (this.OooO0oO != null) {
                    this.OooO0oO.mo959a();
                }
            } finally {
                C1245bd.this.OooOOO0.unlock();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bd$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        public OooO0O0(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            C1245bd.this.OooOOO0.lock();
            try {
                C1245bd.OooOOo(C1245bd.this, this.OooO0o);
            } finally {
                C1245bd.this.OooOOO0.unlock();
            }
        }
    }

    public C1245bd() {
        super("BufferedFrameAppender", C1996wb.OooO00o(C1996wb.OooO0O0.CORE));
        this.OooOO0o = null;
        this.OooOO0o = new C1319dd();
    }

    public static /* synthetic */ void OooOOo(C1245bd bdVar, AbstractC1499ig igVar) {
        boolean z = true;
        OooOOOO++;
        byte[] OooO00o2 = bdVar.OooOO0o.OooO00o(igVar);
        if (OooO00o2 != null) {
            try {
                OooOOO.write(OooO00o2);
                OooOOO.flush();
            } catch (IOException e) {
                C1779qa.OooO0OO(2, "BufferedFrameAppender", "Error appending frame:" + e.getMessage());
            }
            C1779qa.OooO0OO(2, "BufferedFrameAppender", "Appending Frame " + igVar.mo938a() + " frameSaved:" + z + " frameCount:" + OooOOOO);
        }
        z = false;
        C1779qa.OooO0OO(2, "BufferedFrameAppender", "Appending Frame " + igVar.mo938a() + " frameSaved:" + z + " frameCount:" + OooOOOO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    public final void OooO00o(AbstractC1499ig igVar) {
        C1779qa.OooO0OO(2, "BufferedFrameAppender", "Appending Frame:" + igVar.mo938a());
        OooOO0o(new OooO0O0(igVar));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    public final void OooO0O0() {
        this.OooOOO0.lock();
        try {
            if (mo963c()) {
                mo964a();
            }
            C1570kg kgVar = new C1570kg(C1354ec.OooO0o0(), "currentFile");
            File file = new File(kgVar.OooO00o, kgVar.OooO0O0);
            C1921u9.OooO0O0 OooO00o2 = C1282cd.OooO00o(file);
            if (OooO00o2 != C1921u9.OooO0O0.SUCCEED) {
                C1921u9.OooO00o().OooO0O0(OooO00o2);
                boolean delete = file.delete();
                C1779qa.OooO0OO(5, "BufferedFrameAppender", "File deleted status: " + delete + " InProgress.");
            } else {
                boolean z = false;
                C1570kg kgVar2 = new C1570kg(C1354ec.OooO0OO(), String.format(Locale.US, "completed-%d", Long.valueOf(System.currentTimeMillis())));
                if (C1391fc.OooO00o(kgVar, kgVar2) && C1391fc.OooO0O0(kgVar.OooO00o, kgVar.OooO0O0, kgVar2.OooO00o, kgVar2.OooO0O0)) {
                    boolean OooO0O02 = C1605lg.OooO0O0(kgVar, kgVar2);
                    z = OooO0O02 ? C1605lg.OooO00o(kgVar) : OooO0O02;
                }
                C1779qa.OooO0OO(4, "BufferedFrameAppender", "File moved status: " + z + " InProgress to Completed.");
            }
        } finally {
            this.OooOOO0.unlock();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    public final void OooO0o0(AbstractC1499ig igVar, @Nullable AbstractC1355ed.OooO00o oooO00o) {
        C1779qa.OooO0OO(2, "BufferedFrameAppender", "Appending Frame:" + igVar.mo938a());
        OooOO0O(new OooO00o(igVar, oooO00o));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    public final boolean OooO0oO(String str, String str2) {
        IOException e;
        C1779qa.OooO0OO(2, "BufferedFrameAppender", "Open");
        this.OooOOO0.lock();
        boolean z = true;
        try {
            try {
                File file = new File(str, str2);
                if (!file.exists() && !C1744pb.OooO0O0(file)) {
                    throw new IOException("Frame file: Error creating directory for :" + file.getAbsolutePath());
                }
                OooOOO = new BufferedOutputStream(new FileOutputStream(file, true));
                try {
                    OooOOOO = 0;
                } catch (IOException e2) {
                    e = e2;
                    C1779qa.OooO0OO(6, "BufferedFrameAppender", "Error in opening file:" + str2 + " Message:" + e.getMessage());
                    return z;
                }
            } finally {
                this.OooOOO0.unlock();
            }
        } catch (IOException e3) {
            e = e3;
            z = false;
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    /* renamed from: a */
    public final void mo964a() {
        C1779qa.OooO0OO(2, "BufferedFrameAppender", "Close");
        this.OooOOO0.lock();
        try {
            OooOOOO = 0;
            C1780qb.OooO0o(OooOOO);
            OooOOO = null;
        } finally {
            this.OooOOO0.unlock();
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1355ed
    /* renamed from: c */
    public final boolean mo963c() {
        return OooOOO != null;
    }
}
