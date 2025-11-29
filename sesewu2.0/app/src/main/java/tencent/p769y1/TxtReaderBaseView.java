package tencent.p769y1;

import tencent.p738x1.ILoadListener;
import tencent.p800z1.DestroyableTask;
import tencent.p800z1.TxtFileLoader;

/* renamed from: tencent.y1.q */
/* loaded from: classes.dex */
public class TxtReaderBaseView implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f26229a;

    /* renamed from: b */
    public final /* synthetic */ ILoadListener f26230b;
    public final /* synthetic */ com.bifan.txtreaderlib.main.TxtReaderBaseView this$0;

    public TxtReaderBaseView(com.bifan.txtreaderlib.main.TxtReaderBaseView txtReaderBaseView, String str, ILoadListener cVar) {
        this.this$0 = txtReaderBaseView;
        this.f26229a = str;
        this.f26230b = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bifan.txtreaderlib.main.TxtReaderBaseView.m12092b(this.this$0);
        final com.bifan.txtreaderlib.main.TxtReaderBaseView txtReaderBaseView = this.this$0;
        final String str = this.f26229a;
        final ILoadListener cVar = this.f26230b;
        DestroyableTask bVar = txtReaderBaseView.f1316s;
        if (bVar != null) {
            bVar.m441a();
        }
        final TxtFileLoader gVar = new TxtFileLoader();
        DestroyableTask bVar2 = new DestroyableTask(new C6930a(gVar));
        bVar2.f26837a.submit(new Runnable() { // from class: tencent.y1.c
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
                if (r11.equals("Big5") != false) goto L43;
             */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00f2 A[Catch: Exception -> 0x00fb, TRY_LEAVE, TryCatch #1 {Exception -> 0x00fb, blocks: (B:47:0x00e8, B:49:0x00f2), top: B:56:0x00e8 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: tencent.p769y1.RunnableC6932c.run():void");
            }
        });
        txtReaderBaseView.f1316s = bVar2;
    }
}
