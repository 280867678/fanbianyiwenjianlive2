package com.bifan.txtreaderlib.p001ui;

import android.content.ClipboardManager;
import android.graphics.Color;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.bifan.txtreaderlib.main.TxtReaderBaseView;
import com.bifan.txtreaderlib.main.TxtReaderView;
import com.qq.ssw6.R;
import java.io.File;
import java.util.List;
import tencent.p022a2.ChapterList;
import tencent.p302j.ActivityC2501f;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p707w1.Page;
import tencent.p707w1.TxtFileMsg;
import tencent.p738x1.IChapter;
import tencent.p769y1.FileReadRecordDB;
import tencent.p769y1.TxtConfig;
import tencent.p800z1.DestroyableTask;

/* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity */
/* loaded from: classes.dex */
public class HwTxtPlayActivity extends ActivityC2501f {

    /* renamed from: X */
    public static final /* synthetic */ int f1343X = 0;

    /* renamed from: A */
    public View f1344A;

    /* renamed from: B */
    public View f1345B;

    /* renamed from: C */
    public View f1346C;

    /* renamed from: D */
    public View f1347D;

    /* renamed from: O */
    public String f1348O;

    /* renamed from: P */
    public ChapterList f1349P;

    /* renamed from: V */
    public Toast f1355V;

    /* renamed from: n */
    public Handler f1357n;

    /* renamed from: p */
    public View f1359p;

    /* renamed from: q */
    public View f1360q;

    /* renamed from: r */
    public View f1361r;

    /* renamed from: s */
    public TextView f1362s;

    /* renamed from: t */
    public TextView f1363t;

    /* renamed from: u */
    public TextView f1364u;

    /* renamed from: v */
    public TextView f1365v;

    /* renamed from: w */
    public TextView f1366w;

    /* renamed from: x */
    public TextView f1367x;

    /* renamed from: y */
    public TextView f1368y;

    /* renamed from: z */
    public TxtReaderView f1369z;

    /* renamed from: o */
    public boolean f1358o = false;

    /* renamed from: Q */
    public C0272b f1350Q = new C0272b();

    /* renamed from: R */
    public final int[] f1351R = {Color.parseColor("#4a453a"), Color.parseColor("#505550"), Color.parseColor("#453e33"), Color.parseColor("#8f8e88"), Color.parseColor("#27576c")};

    /* renamed from: S */
    public String f1352S = null;

    /* renamed from: T */
    public String f1353T = null;

    /* renamed from: U */
    public String f1354U = null;

    /* renamed from: W */
    public boolean f1356W = false;

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0271a implements View.OnClickListener {

        /* renamed from: a */
        public final Boolean f1370a;

        public View$OnClickListenerC0271a(Boolean bool) {
            this.f1370a = bool;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f1370a.booleanValue()) {
                TxtReaderView txtReaderView = HwTxtPlayActivity.this.f1369z;
                IChapter currentChapter = txtReaderView.getCurrentChapter();
                List<IChapter> chapters = txtReaderView.getChapters();
                if (chapters == null || currentChapter == null) {
                    C5708a.m2888j0(txtReaderView.f1334B, "jumpToPreChapter false chapters == null or currentChapter == null");
                    return;
                }
                int b = currentChapter.mo1644b();
                if (b == 0 || chapters.size() == 0) {
                    C5708a.m2888j0(txtReaderView.f1334B, "jumpToPreChapter false index == 0 or chapters.size() == 0");
                    return;
                }
                txtReaderView.m12078v(1, 1, 1);
                txtReaderView.m12076C(chapters.get(b - 1).mo1643c(), 0);
                return;
            }
            TxtReaderView txtReaderView2 = HwTxtPlayActivity.this.f1369z;
            IChapter currentChapter2 = txtReaderView2.getCurrentChapter();
            List<IChapter> chapters2 = txtReaderView2.getChapters();
            if (chapters2 == null || currentChapter2 == null) {
                C5708a.m2888j0(txtReaderView2.f1334B, "jumpToNextChapter false chapters == null or currentChapter == null");
                return;
            }
            int b2 = currentChapter2.mo1644b();
            if (b2 >= chapters2.size() - 1 || chapters2.size() == 0) {
                C5708a.m2888j0(txtReaderView2.f1334B, "jumpToNextChapter false  < chapters.size() - 1 or chapters.size() == 0");
                return;
            }
            txtReaderView2.m12078v(1, 1, 1);
            txtReaderView2.m12076C(chapters2.get(b2 + 1).mo1643c(), 0);
        }
    }

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$b */
    /* loaded from: classes.dex */
    public static class C0272b {

        /* renamed from: a */
        public TextView f1371a;

        /* renamed from: b */
        public TextView f1372b;

        /* renamed from: c */
        public TextView f1373c;

        /* renamed from: d */
        public SeekBar f1374d;

        /* renamed from: e */
        public View f1375e;

        /* renamed from: f */
        public View f1376f;

        /* renamed from: g */
        public TextView f1377g;

        /* renamed from: h */
        public View f1378h;

        /* renamed from: i */
        public View f1379i;

        /* renamed from: j */
        public View f1380j;

        /* renamed from: k */
        public View f1381k;

        /* renamed from: l */
        public View f1382l;

        /* renamed from: m */
        public View f1383m;

        /* renamed from: n */
        public View f1384n;

        /* renamed from: o */
        public View f1385o;

        /* renamed from: p */
        public View f1386p;
    }

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0273c implements View.OnClickListener {

        /* renamed from: a */
        public final int f1387a;

        /* renamed from: b */
        public final int f1388b;

        public View$OnClickListenerC0273c(int i, int i2) {
            this.f1387a = i;
            this.f1388b = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
            if (hwTxtPlayActivity.f1358o) {
                hwTxtPlayActivity.f1369z.m12070I(this.f1387a, this.f1388b);
                HwTxtPlayActivity.this.f1359p.setBackgroundColor(this.f1387a);
                HwTxtPlayActivity.this.f1360q.setBackgroundColor(this.f1387a);
            }
        }
    }

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$d */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0274d implements View.OnClickListener {

        /* renamed from: a */
        public final int f1389a;

        public View$OnClickListenerC0274d(int i) {
            this.f1389a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
            if (hwTxtPlayActivity.f1358o) {
                int i = this.f1389a;
                if (i == 1) {
                    hwTxtPlayActivity.f1369z.m12073F();
                } else if (i == 2) {
                    hwTxtPlayActivity.f1369z.m12071H();
                }
                if (this.f1389a == 3) {
                    HwTxtPlayActivity.this.f1369z.m12072G();
                }
                HwTxtPlayActivity.this.m12055D(this.f1389a);
            }
        }
    }

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$e */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0275e implements View.OnClickListener {

        /* renamed from: a */
        public final Boolean f1390a;

        public View$OnClickListenerC0275e(Boolean bool) {
            this.f1390a = bool;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
            if (hwTxtPlayActivity.f1358o) {
                int textSize = hwTxtPlayActivity.f1369z.getTextSize();
                if (this.f1390a.booleanValue()) {
                    int i = textSize + 2;
                    int i2 = TxtConfig.f26215l;
                    if (i <= 150) {
                        HwTxtPlayActivity.this.f1369z.setTextSize(i);
                        HwTxtPlayActivity.this.f1350Q.f1377g.setText(i + "");
                        return;
                    }
                    return;
                }
                int i3 = textSize - 2;
                int i4 = TxtConfig.f26215l;
                if (i3 >= 50) {
                    HwTxtPlayActivity.this.f1369z.setTextSize(i3);
                    HwTxtPlayActivity.this.f1350Q.f1377g.setText(i3 + "");
                }
            }
        }
    }

    /* renamed from: com.bifan.txtreaderlib.ui.HwTxtPlayActivity$f */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0276f implements View.OnClickListener {
        public View$OnClickListenerC0276f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
            if (hwTxtPlayActivity.f1358o) {
                Boolean bool = hwTxtPlayActivity.f1369z.getTxtReaderContext().m764d().f26226i;
                HwTxtPlayActivity.this.f1369z.setTextBold(!bool.booleanValue());
                HwTxtPlayActivity.this.m12054E(Boolean.valueOf(!bool.booleanValue()));
            }
        }
    }

    /* renamed from: A */
    public void m12058A() {
        String str;
        if (!this.f1356W) {
            this.f1352S = null;
            this.f1356W = true;
            Handler handler = this.f1357n;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f1357n = null;
            }
            TxtReaderView txtReaderView = this.f1369z;
            if (txtReaderView != null) {
                TxtFileMsg jVar = txtReaderView.getTxtReaderContext().f26236d;
                if (txtReaderView.getTxtReaderContext().f26241i.booleanValue() && jVar != null && (str = jVar.f23196a) != null && new File(str).exists()) {
                    Page c = txtReaderView.getTxtReaderContext().f26243k.m796c();
                    if (c == null || !c.m1941b().booleanValue()) {
                        C5708a.m2888j0(txtReaderView.f1334B, "saveCurrentProgress midPage is false empty");
                    } else {
                        FileReadRecordDB eVar = new FileReadRecordDB(txtReaderView.f1299b.f26233a);
                        eVar.m804q();
                        String str2 = jVar.f23197b;
                        String str3 = jVar.f23196a;
                        try {
                            String V = C5708a.m2912V(str);
                            int i = c.m1938e().f23189b;
                            int i2 = c.m1938e().f23191d;
                            if (!TextUtils.isEmpty("fileHashName")) {
                                if (eVar.m805b("fileHashName", V).booleanValue()) {
                                    if (eVar.m805b("fileHashName", V + "").booleanValue()) {
                                        String D = outline.m3662D(V, "");
                                        StringBuilder T = outline.m3646T("delete from ");
                                        outline.m3602s0(T, eVar.f26181a, " where ", "fileHashName", " = '");
                                        eVar.getWritableDatabase().execSQL(outline.m3653M(T, D, "'"));
                                    }
                                }
                                StringBuilder T2 = outline.m3646T(" insert into ");
                                outline.m3602s0(T2, eVar.f26181a, " (", "fileHashName", ",");
                                outline.m3602s0(T2, "filePath", ",", "fileName", ",");
                                outline.m3602s0(T2, "paragraphIndex", ",", "chartIndex", ") values ('");
                                outline.m3602s0(T2, V, "','", str3, "','");
                                T2.append(str2);
                                T2.append("','");
                                T2.append(i);
                                T2.append("','");
                                eVar.getWritableDatabase().execSQL(outline.m3656J(T2, i2, "')"));
                            }
                            eVar.close();
                        } catch (Exception e) {
                            String str4 = txtReaderView.f1334B;
                            StringBuilder T3 = outline.m3646T("saveCurrentProgress Exception:");
                            T3.append(e.toString());
                            C5708a.m2888j0(str4, T3.toString());
                            eVar.close();
                        }
                    }
                }
                TxtReaderView txtReaderView2 = this.f1369z;
                DestroyableTask bVar = txtReaderView2.f1316s;
                if (bVar != null) {
                    bVar.m441a();
                }
                DestroyableTask bVar2 = txtReaderView2.f1317t;
                if (bVar2 != null) {
                    bVar2.m441a();
                }
            }
            TxtReaderView txtReaderView3 = this.f1369z;
            if (txtReaderView3 != null) {
                txtReaderView3.getTxtReaderContext().m767a();
                this.f1369z = null;
            }
            ChapterList oVar = this.f1349P;
            if (oVar != null) {
                if (oVar.isShowing()) {
                    this.f1349P.dismiss();
                }
                ChapterList oVar2 = this.f1349P;
                oVar2.f5309a = null;
                oVar2.f5310b = null;
                oVar2.f5311c = null;
                List<IChapter> list = oVar2.f5312d;
                if (list != null) {
                    list.clear();
                    oVar2.f5312d = null;
                }
                this.f1349P = null;
            }
            this.f1350Q = null;
        }
    }

    /* renamed from: B */
    public void m12057B() {
        if (this.f1369z.getTxtReaderContext().f26236d != null) {
            this.f1354U = this.f1369z.getTxtReaderContext().f26236d.f23197b;
        }
        this.f1350Q.f1377g.setText(String.valueOf(this.f1369z.getTextSize()));
        this.f1359p.setBackgroundColor(this.f1369z.getBackgroundColor());
        this.f1360q.setBackgroundColor(this.f1369z.getBackgroundColor());
        m12054E(this.f1369z.getTxtReaderContext().m764d().f26226i);
        m12055D(this.f1369z.getTxtReaderContext().m764d().f26218a);
        int i = this.f1369z.getTxtReaderContext().m764d().f26218a;
        if (i == 2) {
            this.f1369z.m12071H();
        } else if (i == 1) {
            this.f1369z.m12073F();
        } else if (i == 3) {
            this.f1369z.m12072G();
        }
        if (this.f1369z.getChapters() == null || this.f1369z.getChapters().size() <= 0) {
            m12051z(this.f1365v);
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        ChapterList oVar = new ChapterList(this, displayMetrics.heightPixels - this.f1359p.getHeight(), this.f1369z.getChapters(), this.f1369z.getTxtReaderContext().f26234b.f26208a);
        this.f1349P = oVar;
        oVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: tencent.a2.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
                int i2 = HwTxtPlayActivity.f1343X;
                hwTxtPlayActivity.getWindow().getDecorView().setSystemUiVisibility(5894);
            }
        });
        this.f1349P.f5310b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: tencent.a2.k
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                HwTxtPlayActivity hwTxtPlayActivity = HwTxtPlayActivity.this;
                hwTxtPlayActivity.f1349P.dismiss();
                hwTxtPlayActivity.f1369z.m12076C(ChapterList.this.f5312d.get(i2).mo1643c(), 0);
            }
        });
    }

    public void BackClick(View view) {
        finish();
    }

    /* renamed from: C */
    public final void m12056C(String str) {
        String string = getString(R.string.select_char_num);
        this.f1368y.setText(String.format(string, Integer.valueOf((str + "").length())));
        this.f1348O = str;
    }

    /* renamed from: D */
    public final void m12055D(int i) {
        if (i == 2) {
            this.f1350Q.f1381k.setBackgroundResource(R.drawable.shape_menu_textsetting_selected);
            this.f1350Q.f1379i.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
            this.f1350Q.f1380j.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
        } else if (i == 1) {
            this.f1350Q.f1381k.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
            this.f1350Q.f1379i.setBackgroundResource(R.drawable.shape_menu_textsetting_selected);
            this.f1350Q.f1380j.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
        } else if (i == 3) {
            this.f1350Q.f1381k.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
            this.f1350Q.f1379i.setBackgroundResource(R.drawable.shape_menu_textsetting_unselected);
            this.f1350Q.f1380j.setBackgroundResource(R.drawable.shape_menu_textsetting_selected);
        }
    }

    /* renamed from: E */
    public final void m12054E(Boolean bool) {
        this.f1350Q.f1378h.setBackgroundDrawable(getResources().getDrawable(bool.booleanValue() ? R.drawable.ic_bold_selected : R.drawable.ic_bold_normal, null));
    }

    /* renamed from: F */
    public void m12053F(String str) {
        TextView textView = this.f1350Q.f1371a;
        textView.setText(str + "");
    }

    /* renamed from: G */
    public void m12052G(String str) {
        Toast toast = this.f1355V;
        if (toast != null) {
            toast.cancel();
        }
        Toast makeText = Toast.makeText(this, str, 0);
        this.f1355V = makeText;
        makeText.show();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        m12058A();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f45f.m12547a();
        finish();
    }

    public void onCopyText(View view) {
        if (!TextUtils.isEmpty(this.f1348O)) {
            m12052G("已经复制到粘贴板");
            ((ClipboardManager) getSystemService("clipboard")).setText(this.f1348O + "");
        }
        m12056C("");
        TxtReaderView txtReaderView = this.f1369z;
        txtReaderView.f1310m = TxtReaderBaseView.EnumC0259b.Normal;
        txtReaderView.postInvalidate();
        m12051z(this.f1347D);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b5, code lost:
        if (new java.io.File(r7.f1353T).exists() == false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x021d  */
    @Override // tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bifan.txtreaderlib.p001ui.HwTxtPlayActivity.onCreate(android.os.Bundle):void");
    }

    @Override // tencent.p302j.ActivityC2501f, tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m12058A();
    }

    @Override // tencent.p768y0.ActivityC6903p, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    /* renamed from: z */
    public void m12051z(View... viewArr) {
        for (View view : viewArr) {
            view.setVisibility(8);
        }
    }
}
