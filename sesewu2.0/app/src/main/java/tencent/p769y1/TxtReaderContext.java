package tencent.p769y1;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;
import tencent.p707w1.Page;
import tencent.p707w1.TxtFileMsg;
import tencent.p738x1.IChapter;
import tencent.p738x1.IPageDataPipeline;

/* renamed from: tencent.y1.s */
/* loaded from: classes.dex */
public class TxtReaderContext {

    /* renamed from: a */
    public Context f26233a;

    /* renamed from: b */
    public ParagraphData f26234b;

    /* renamed from: c */
    public PageParam f26235c;

    /* renamed from: d */
    public TxtFileMsg f26236d;

    /* renamed from: e */
    public List<IChapter> f26237e;

    /* renamed from: f */
    public IPageDataPipeline f26238f;

    /* renamed from: g */
    public PaintContext f26239g;

    /* renamed from: h */
    public TxtConfig f26240h;

    /* renamed from: i */
    public Boolean f26241i = Boolean.FALSE;

    /* renamed from: j */
    public final BitmapData f26242j = new BitmapData();

    /* renamed from: k */
    public final PageData f26243k = new PageData();

    public TxtReaderContext(Context context) {
        this.f26233a = context;
    }

    /* renamed from: a */
    public void m767a() {
        ParagraphData mVar = this.f26234b;
        if (mVar != null) {
            mVar.f26210c.clear();
            mVar.f26209b.clear();
            mVar.f26208a = 0;
            this.f26234b = null;
        }
        PaintContext lVar = this.f26239g;
        if (lVar != null) {
            lVar.f26204a = null;
            lVar.f26205b = null;
            lVar.f26207d = null;
            lVar.f26206c = null;
            this.f26239g = null;
        }
        List<IChapter> list = this.f26237e;
        if (list != null) {
            list.clear();
            this.f26237e = null;
        }
        BitmapData dVar = this.f26242j;
        Bitmap bitmap = dVar.f26180b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap a = dVar.m809a();
        if (a != null) {
            a.recycle();
        }
        Bitmap c = dVar.m807c();
        if (c != null) {
            c.recycle();
        }
        Bitmap b = dVar.m808b();
        if (b != null) {
            b.recycle();
        }
        Page[] gVarArr = this.f26243k.f26186a;
        gVarArr[0] = null;
        gVarArr[1] = null;
        gVarArr[2] = null;
    }

    /* renamed from: b */
    public IPageDataPipeline m766b() {
        if (this.f26238f == null) {
            if (m764d().f26225h.booleanValue()) {
                this.f26238f = new VerticalPageDataPipeline(this);
            } else {
                this.f26238f = new PageDataPipeline(this);
            }
        }
        return this.f26238f;
    }

    /* renamed from: c */
    public PaintContext m765c() {
        if (this.f26239g == null) {
            this.f26239g = new PaintContext();
        }
        return this.f26239g;
    }

    /* renamed from: d */
    public TxtConfig m764d() {
        if (this.f26240h == null) {
            this.f26240h = new TxtConfig();
        }
        return this.f26240h;
    }
}
