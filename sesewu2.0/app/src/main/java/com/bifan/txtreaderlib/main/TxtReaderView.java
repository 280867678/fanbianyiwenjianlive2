package com.bifan.txtreaderlib.main;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bifan.txtreaderlib.main.TxtReaderBaseView;
import com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity;
import java.util.List;
import java.util.Objects;
import tencent.p022a2.C0840r;
import tencent.p676v1.C5708a;
import tencent.p707w1.Page;
import tencent.p707w1.TxtChar;
import tencent.p707w1.TxtFileMsg;
import tencent.p738x1.IChapter;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.IReaderViewDrawer;
import tencent.p738x1.ITextSelectListener;
import tencent.p769y1.LoadListenerAdapter;
import tencent.p769y1.NormalPageDrawer;
import tencent.p769y1.PageParam;
import tencent.p769y1.SerialPageDrawer;
import tencent.p769y1.ShearPageDrawer;
import tencent.p769y1.TxtConfig;
import tencent.p769y1.TxtReaderContext;
import tencent.p800z1.BitmapProduceTask;
import tencent.p800z1.TxtConfigInitTask;
import tencent.p800z1.TxtPageLoadTask;

/* loaded from: classes.dex */
public class TxtReaderView extends TxtReaderBaseView {

    /* renamed from: D */
    public ITextSelectListener f1336D;

    /* renamed from: B */
    public String f1334B = "TxtReaderView";

    /* renamed from: C */
    public IReaderViewDrawer f1335C = null;

    /* renamed from: O */
    public ILoadListener f1337O = new C0269b();

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderView$a */
    /* loaded from: classes.dex */
    public class C0267a extends LoadListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f1338a;

        /* renamed from: b */
        public final /* synthetic */ int f1339b;

        /* renamed from: com.bifan.txtreaderlib.main.TxtReaderView$a$a */
        /* loaded from: classes.dex */
        public class RunnableC0268a implements Runnable {
            public RunnableC0268a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0267a aVar = C0267a.this;
                TxtReaderView txtReaderView = TxtReaderView.this;
                txtReaderView.m12079s(txtReaderView.m12085j(aVar.f1338a, aVar.f1339b));
                TxtReaderView txtReaderView2 = TxtReaderView.this;
                Page c = txtReaderView2.f1299b.f26243k.m796c();
                Page gVar = null;
                txtReaderView2.m12080r(c);
                if (!(c == null || !c.m1941b().booleanValue() || (c.m1938e().f23189b == 0 && c.m1938e().f23191d == 0))) {
                    gVar = txtReaderView2.f1299b.m766b().mo763a(c.m1938e().f23189b, c.m1938e().f23191d);
                }
                if (gVar != null && gVar.m1941b().booleanValue()) {
                    if (!gVar.f23182c) {
                        txtReaderView2.m12078v(1, 1, 1);
                        txtReaderView2.m12076C(0, 0);
                        return;
                    }
                    txtReaderView2.m12078v(1, 0, 0);
                    TxtReaderContext sVar = txtReaderView2.f1299b;
                    sVar.f26243k.f26186a[0] = gVar;
                    ILoadListener cVar = txtReaderView2.f1337O;
                    cVar.mo801c("start do DrawPrepare");
                    C5708a.m2888j0("DrawPrepareTask", "do DrawPrepare");
                    TxtConfigInitTask.m438b(sVar.m765c(), sVar.m764d());
                    sVar.m765c().f26204a.setColor(-1);
                    new BitmapProduceTask().mo437a(cVar, sVar);
                }
            }
        }

        public C0267a(int i, int i2) {
            this.f1338a = i;
            this.f1339b = i2;
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: b */
        public void mo1640b() {
            TxtReaderView txtReaderView = TxtReaderView.this;
            if (txtReaderView.f1299b != null) {
                txtReaderView.m12091c();
                TxtReaderView.this.postInvalidate();
                TxtReaderView.this.post(new RunnableC0268a());
            }
        }
    }

    /* renamed from: com.bifan.txtreaderlib.main.TxtReaderView$b */
    /* loaded from: classes.dex */
    public class C0269b extends LoadListenerAdapter {

        /* renamed from: com.bifan.txtreaderlib.main.TxtReaderView$b$a */
        /* loaded from: classes.dex */
        public class RunnableC0270a implements Runnable {
            public RunnableC0270a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TxtReaderView txtReaderView = TxtReaderView.this;
                txtReaderView.m12080r(txtReaderView.f1299b.f26243k.m796c());
            }
        }

        public C0269b() {
        }

        @Override // tencent.p738x1.ILoadListener
        /* renamed from: b */
        public void mo1640b() {
            TxtReaderView.this.m12091c();
            TxtReaderView.this.postInvalidate();
            TxtReaderView.this.post(new RunnableC0270a());
        }
    }

    public TxtReaderView(Context context) {
        super(context);
    }

    private IReaderViewDrawer getDrawer() {
        if (this.f1335C == null) {
            int i = this.f1299b.m764d().f26218a;
            if (i == 2) {
                this.f1335C = new SerialPageDrawer(this, this.f1299b, this.f1300c);
            } else if (i != 3) {
                this.f1335C = new NormalPageDrawer(this, this.f1299b, this.f1300c);
            } else {
                this.f1335C = new ShearPageDrawer(this, this.f1299b, this.f1300c);
            }
        }
        return this.f1335C;
    }

    /* renamed from: C */
    public void m12076C(int i, int i2) {
        m12078v(1, 1, 1);
        new TxtPageLoadTask(i, i2).mo437a(new C0267a(i, i2), this.f1299b);
    }

    /* renamed from: D */
    public final void m12075D() {
        if (getWidth() > 0) {
            m12078v(1, 1, 1);
            ILoadListener cVar = this.f1337O;
            TxtReaderContext sVar = this.f1299b;
            cVar.mo801c("start do DrawPrepare");
            C5708a.m2888j0("DrawPrepareTask", "do DrawPrepare");
            Context context = sVar.f26233a;
            TxtConfigInitTask.m438b(sVar.m765c(), sVar.m764d());
            sVar.m765c().f26204a.setColor(-1);
            new BitmapProduceTask().mo437a(cVar, sVar);
        }
    }

    /* renamed from: E */
    public void m12074E() {
        Page c = this.f1299b.f26243k.m796c();
        if (c != null && c.m1941b().booleanValue() && this.f1299b.f26236d != null) {
            TxtChar e = c.m1938e();
            TxtFileMsg jVar = this.f1299b.f26236d;
            jVar.f23198c = e.f23189b;
            jVar.f23199d = e.f23191d;
            Objects.requireNonNull(jVar);
            Objects.requireNonNull(this.f1299b.f26236d);
        }
    }

    /* renamed from: F */
    public void m12073F() {
        TxtConfig.m768b(getContext(), 1);
        getTxtReaderContext().m764d().f26218a = 1;
        this.f1335C = new NormalPageDrawer(this, this.f1299b, this.f1300c);
    }

    /* renamed from: G */
    public void m12072G() {
        TxtConfig.m768b(getContext(), 3);
        getTxtReaderContext().m764d().f26218a = 3;
        this.f1335C = new ShearPageDrawer(this, this.f1299b, this.f1300c);
    }

    /* renamed from: H */
    public void m12071H() {
        TxtConfig.m768b(getContext(), 2);
        getTxtReaderContext().m764d().f26218a = 2;
        this.f1335C = new SerialPageDrawer(this, this.f1299b, this.f1300c);
    }

    /* renamed from: I */
    public void m12070I(int i, int i2) {
        m12074E();
        Context context = getContext();
        int i3 = TxtConfig.f26215l;
        SharedPreferences.Editor edit = context.getSharedPreferences("TxtConfig", 0).edit();
        edit.putInt("TEXT_COLOR", i2);
        edit.apply();
        edit.commit();
        SharedPreferences.Editor edit2 = getContext().getSharedPreferences("TxtConfig", 0).edit();
        edit2.putInt("BACKGROUND_COLOR", i);
        edit2.apply();
        edit2.commit();
        if (getWidth() > 0) {
            this.f1299b.m764d().f26220c = i2;
            this.f1299b.m764d().f26221d = i;
            Bitmap bitmap = this.f1299b.f26242j.f26180b;
            if (bitmap != null) {
                bitmap.recycle();
            }
            TxtReaderContext sVar = this.f1299b;
            PageParam kVar = sVar.f26235c;
            int i4 = kVar.f26202j;
            int i5 = kVar.f26203k;
            sVar.f26242j.f26180b = C5708a.m2924J(i, i4, i5);
            m12075D();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        getDrawer().mo782b();
    }

    public int getBackgroundColor() {
        this.f1299b.m764d();
        Context context = getContext();
        int i = TxtConfig.f26215l;
        return context.getSharedPreferences("TxtConfig", 0).getInt("BACKGROUND_COLOR", -1);
    }

    public List<IChapter> getChapters() {
        return this.f1299b.f26237e;
    }

    public IChapter getCurrentChapter() {
        TxtReaderContext sVar = this.f1299b;
        List<IChapter> list = sVar.f26237e;
        Page c = sVar.f26243k.m796c();
        if (list == null || list.size() == 0 || c == null || !c.m1941b().booleanValue()) {
            return null;
        }
        List<IChapter> list2 = this.f1299b.f26237e;
        IChapter bVar = list2.get(list2.size() - 1);
        int i = c.m1938e().f23189b;
        int c2 = bVar.mo1643c();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= list.size()) {
                i2 = 1;
                break;
            }
            int c3 = list.get(i2).mo1643c();
            if (i2 != 0 && i >= i3 && i < c3) {
                break;
            }
            i2++;
            i3 = c3;
        }
        return i >= c2 ? bVar : list.get(i2 - 1);
    }

    public int getTextSize() {
        this.f1299b.m764d();
        Context context = getContext();
        int i = TxtConfig.f26215l;
        return context.getSharedPreferences("TxtConfig", 0).getInt("TEXT_SIZE ", 50);
    }

    public TxtReaderContext getTxtReaderContext() {
        return this.f1299b;
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: h */
    public void mo12069h(Canvas canvas) {
        if (m12081o().booleanValue() || m12082n().booleanValue()) {
            if (!m12081o().booleanValue()) {
                if (getTopPage() != null) {
                    getDrawer().mo775i(canvas);
                }
                if (getBottomPage() != null) {
                    getDrawer().mo776h(canvas);
                }
                getDrawer().mo772l(canvas);
            } else if (!m12084l().booleanValue()) {
                if (getTopPage() != null) {
                    getDrawer().mo780d(canvas);
                }
                if (getBottomPage() != null) {
                    getDrawer().mo773k(canvas);
                }
                getDrawer().mo783a(canvas);
            } else if (getTopPage() != null) {
                canvas.drawBitmap(getTopPage(), 0.0f, 0.0f, (Paint) null);
            }
        } else if (getTopPage() != null) {
            canvas.drawBitmap(getTopPage(), 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: k */
    public void mo12068k() {
        super.mo12068k();
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: p */
    public void mo12067p(MotionEvent motionEvent) {
        ITextSelectListener iVar;
        if (this.f1310m == TxtReaderBaseView.EnumC0259b.Normal) {
            m12095A();
        }
        TxtReaderBaseView.EnumC0259b bVar = this.f1310m;
        if (bVar == TxtReaderBaseView.EnumC0259b.SelectMoveBack) {
            ITextSelectListener iVar2 = this.f1336D;
            if (iVar2 != null) {
                String currentSelectedText = getCurrentSelectedText();
                HwTxtPlayActivity hwTxtPlayActivity = ((C0840r) iVar2).this$0;
                int i = HwTxtPlayActivity.f1343X;
                hwTxtPlayActivity.m12056C(currentSelectedText);
            }
        } else if (bVar == TxtReaderBaseView.EnumC0259b.SelectMoveForward && (iVar = this.f1336D) != null) {
            String currentSelectedText2 = getCurrentSelectedText();
            HwTxtPlayActivity hwTxtPlayActivity2 = ((C0840r) iVar).this$0;
            int i2 = HwTxtPlayActivity.f1343X;
            hwTxtPlayActivity2.m12056C(currentSelectedText2);
        }
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: q */
    public void mo12066q(MotionEvent motionEvent) {
        this.f1302e.x = motionEvent.getX();
        this.f1302e.y = motionEvent.getY();
        m12091c();
        if (getMoveDistance() > 0.0f && m12084l().booleanValue()) {
            C5708a.m2888j0(this.f1334B, "是第一页了");
        } else if (getMoveDistance() >= 0.0f || !m12083m().booleanValue()) {
            invalidate();
        } else {
            C5708a.m2888j0(this.f1334B, "是最后一页了");
        }
    }

    public void setOnTextSelectListener(ITextSelectListener iVar) {
        this.f1336D = iVar;
    }

    public void setTextBold(boolean z) {
        Context context = getContext();
        Boolean valueOf = Boolean.valueOf(z);
        int i = TxtConfig.f26215l;
        SharedPreferences.Editor edit = context.getSharedPreferences("TxtConfig", 0).edit();
        edit.putBoolean("BOLD ", valueOf.booleanValue());
        edit.apply();
        edit.commit();
        getTxtReaderContext().m764d().f26226i = Boolean.valueOf(z);
        m12075D();
    }

    public void setTextSize(int i) {
        this.f1299b.m764d();
        Context context = getContext();
        int i2 = TxtConfig.f26215l;
        int min = Math.min(Math.max(i, 50), 150);
        SharedPreferences.Editor edit = context.getSharedPreferences("TxtConfig", 0).edit();
        edit.putInt("TEXT_SIZE ", min);
        edit.apply();
        if (getWidth() > 0) {
            m12074E();
            TxtReaderContext sVar = this.f1299b;
            int[] iArr = sVar.f26243k.f26187b;
            iArr[0] = 1;
            iArr[1] = 1;
            iArr[2] = 1;
            new TxtConfigInitTask().mo437a(this.f1337O, sVar);
        }
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: t */
    public void mo12065t(MotionEvent motionEvent) {
        getDrawer().mo778f(motionEvent);
        ITextSelectListener iVar = this.f1336D;
        if (iVar != null) {
            C0840r rVar = (C0840r) iVar;
            String currentSelectedText = getCurrentSelectedText();
            HwTxtPlayActivity hwTxtPlayActivity = ((C0840r) iVar).this$0;
            int i = HwTxtPlayActivity.f1343X;
            hwTxtPlayActivity.m12056C(currentSelectedText);
        }
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: u */
    public void mo12064u(MotionEvent motionEvent) {
        getDrawer().mo774j(motionEvent);
        ITextSelectListener iVar = this.f1336D;
        if (iVar != null) {
            C0840r rVar = (C0840r) iVar;
            String currentSelectedText = getCurrentSelectedText();
            HwTxtPlayActivity hwTxtPlayActivity = ((C0840r) iVar).this$0;
            int i = HwTxtPlayActivity.f1343X;
            hwTxtPlayActivity.m12056C(currentSelectedText);
        }
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: x */
    public void mo12063x() {
        getDrawer().mo777g();
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: y */
    public void mo12062y() {
        getDrawer().mo781c();
    }

    @Override // com.bifan.txtreaderlib.main.TxtReaderBaseView
    /* renamed from: z */
    public void mo12061z() {
        getDrawer().mo779e();
    }

    public TxtReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
