package tencent.p769y1;

import com.bifan.txtreaderlib.main.TxtReaderBaseView;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p676v1.C5708a;
import tencent.p738x1.ILoadListener;
import tencent.p800z1.DestroyableTask;
import tencent.p800z1.TextLoader;
import tencent.p800z1.TxtConfigInitTask;

/* compiled from: TxtReaderBaseView.java */
/* renamed from: tencent.y1.r */
/* loaded from: classes.dex */
public class RunnableC6933r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f26231a;

    /* renamed from: b */
    public final /* synthetic */ ILoadListener f26232b;
    public final /* synthetic */ TxtReaderBaseView this$0;

    public RunnableC6933r(TxtReaderBaseView txtReaderBaseView, String str, ILoadListener cVar) {
        this.this$0 = txtReaderBaseView;
        this.f26231a = str;
        this.f26232b = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        TxtReaderBaseView.m12092b(this.this$0);
        final TxtReaderBaseView txtReaderBaseView = this.this$0;
        final String str = this.f26231a;
        final ILoadListener cVar = this.f26232b;
        DestroyableTask bVar = txtReaderBaseView.f1317t;
        if (bVar != null) {
            bVar.m441a();
        }
        final TextLoader eVar = new TextLoader();
        DestroyableTask bVar2 = new DestroyableTask(null);
        bVar2.f26837a.submit(new Runnable() { // from class: tencent.y1.b
            @Override // java.lang.Runnable
            public final void run() {
                TxtReaderBaseView txtReaderBaseView2 = TxtReaderBaseView.this;
                TextLoader eVar2 = eVar;
                String str2 = str;
                ILoadListener cVar2 = cVar;
                TxtReaderContext sVar = txtReaderBaseView2.f1299b;
                TxtReaderBaseView.C0257a aVar = new TxtReaderBaseView.C0257a(cVar2);
                Objects.requireNonNull(eVar2);
                ParagraphData mVar = new ParagraphData();
                ArrayList arrayList = new ArrayList();
                aVar.mo801c("start read text");
                C5708a.m2888j0("FileDataLoadTask", "start read text");
                mVar.m786a(str2 + "");
                sVar.f26234b = mVar;
                sVar.f26237e = arrayList;
                new TxtConfigInitTask().mo437a(aVar, sVar);
            }
        });
        txtReaderBaseView.f1317t = bVar2;
    }
}
